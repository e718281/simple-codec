package net.scalax.simple.adt.codegen

import java.nio.file.Paths

object CodegenAction {
  def main(arr: Array[String]): Unit = {
    val pathImpl = Paths.get("").toAbsolutePath
    val pathRoot = os.Path(pathImpl) / "nat" / "src" / "main" / "scala" / "codegen" / "net" / "scalax" / "simple" / "codec"

    locally {
      val natRoot = pathRoot / "nat" / "support"
      val v5Root  = natRoot / "v5"

      os.write.over(target = v5Root / "NatAppender1Support.scala", data = net.scalax.txt.NatAppender1Support(7).body, createFolders = true)
      os.write.over(target = v5Root / "NatAppender4Support.scala", data = net.scalax.txt.NatAppender4Support(7).body, createFolders = true)
      os.write.over(target = v5Root / "NatAppender3Support.scala", data = net.scalax.txt.NatAppender3Support(7).body, createFolders = true)
      os.write.over(target = v5Root / "NatAppender5Support.scala", data = net.scalax.txt.NatAppender5Support(7).body, createFolders = true)
      os.write.over(
        target = v5Root / "NatAppender7Support.scala",
        data = net.scalax.txt.NatAppender7Support(7, 5).body,
        createFolders = true
      )
      os.write.over(
        target = v5Root / "NatAppender2Support.scala",
        data = net.scalax.txt.NatAppender2Support(7).body,
        createFolders = true
      )
    }

    locally {
      val coproductRoot = pathRoot / "coproduct" / "core"

      os.write.over(
        target = coproductRoot / "SimpleCoProductX.scala",
        data = net.scalax.coproduct.txt.SimpleCoProduct(7).body,
        createFolders = true
      )
      os.write.over(
        target = coproductRoot / "CoProductSupport1.scala",
        data = net.scalax.coproduct.txt.CoProductSupport1(7).body,
        createFolders = true
      )
    }
  }
}
