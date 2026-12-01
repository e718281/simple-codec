package net.scalax.simple.coproduct.core

import net.scalax.simple.adt.nat.support.NatNext1

trait CoProductSupport1[CoProLike, CoProApp[_, _ <: CoProLike] <: CoProLike, HListLike, AppendLike[_, _ <: HListLike] <: HListLike] {
  AppenderSupport2Self =>

  def abcGen: net.scalax.simple.adt.nat.support.HListFunc[HListLike, AppendLike]
  def coproGen: net.scalax.simple.adt.nat.support.CoProductFunc[CoProLike, CoProApp]

  class Support1Context[
    M[_],
    T1[_]
  ](
    simpleAppender: SimpleCoProductX.Simple1.Appender[M, T1]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike
    ](override val current: M[HCollection1])
        extends NatNext1.Support1[
          M,
          CoProLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          HCollection1
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],

          SupportSelf.current
        )
      )
    }
  }

  class Support2Context[
    M[_, _],
    T1[_],
    T2[_]
  ](
    simpleAppender: SimpleCoProductX.Simple2.Appender[M, T1, T2]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike,
      HCollection2 <: HListLike
    ](override val current: M[HCollection1, HCollection2])
        extends NatNext1.Support2[
          M,
          CoProLike,
          HListLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T2[X12], Tail] })#XUAPPendEach,
          HCollection1,
          HCollection2
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],
          AppenderSupport2Self.abcGen.toABCFunc[T2[XPoint], HCollection2],
          SupportSelf.current
        )
      )
    }
  }

  class Support3Context[
    M[_, _, _],
    T1[_],
    T2[_],
    T3[_]
  ](
    simpleAppender: SimpleCoProductX.Simple3.Appender[M, T1, T2, T3]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike,
      HCollection2 <: HListLike,
      HCollection3 <: HListLike
    ](override val current: M[HCollection1, HCollection2, HCollection3])
        extends NatNext1.Support3[
          M,
          CoProLike,
          HListLike,
          HListLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T2[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T3[X12], Tail] })#XUAPPendEach,
          HCollection1,
          HCollection2,
          HCollection3
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],
          AppenderSupport2Self.abcGen.toABCFunc[T2[XPoint], HCollection2],
          AppenderSupport2Self.abcGen.toABCFunc[T3[XPoint], HCollection3],
          SupportSelf.current
        )
      )
    }
  }

  class Support4Context[
    M[_, _, _, _],
    T1[_],
    T2[_],
    T3[_],
    T4[_]
  ](
    simpleAppender: SimpleCoProductX.Simple4.Appender[M, T1, T2, T3, T4]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike,
      HCollection2 <: HListLike,
      HCollection3 <: HListLike,
      HCollection4 <: HListLike
    ](override val current: M[HCollection1, HCollection2, HCollection3, HCollection4])
        extends NatNext1.Support4[
          M,
          CoProLike,
          HListLike,
          HListLike,
          HListLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T2[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T3[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T4[X12], Tail] })#XUAPPendEach,
          HCollection1,
          HCollection2,
          HCollection3,
          HCollection4
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],
          AppenderSupport2Self.abcGen.toABCFunc[T2[XPoint], HCollection2],
          AppenderSupport2Self.abcGen.toABCFunc[T3[XPoint], HCollection3],
          AppenderSupport2Self.abcGen.toABCFunc[T4[XPoint], HCollection4],
          SupportSelf.current
        )
      )
    }
  }

  class Support5Context[
    M[_, _, _, _, _],
    T1[_],
    T2[_],
    T3[_],
    T4[_],
    T5[_]
  ](
    simpleAppender: SimpleCoProductX.Simple5.Appender[M, T1, T2, T3, T4, T5]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike,
      HCollection2 <: HListLike,
      HCollection3 <: HListLike,
      HCollection4 <: HListLike,
      HCollection5 <: HListLike
    ](override val current: M[HCollection1, HCollection2, HCollection3, HCollection4, HCollection5])
        extends NatNext1.Support5[
          M,
          CoProLike,
          HListLike,
          HListLike,
          HListLike,
          HListLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T2[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T3[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T4[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T5[X12], Tail] })#XUAPPendEach,
          HCollection1,
          HCollection2,
          HCollection3,
          HCollection4,
          HCollection5
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4],
        AppendLike[T5[XPoint], HCollection5]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4],
        AppendLike[T5[XPoint], HCollection5]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],
          AppenderSupport2Self.abcGen.toABCFunc[T2[XPoint], HCollection2],
          AppenderSupport2Self.abcGen.toABCFunc[T3[XPoint], HCollection3],
          AppenderSupport2Self.abcGen.toABCFunc[T4[XPoint], HCollection4],
          AppenderSupport2Self.abcGen.toABCFunc[T5[XPoint], HCollection5],
          SupportSelf.current
        )
      )
    }
  }

  class Support6Context[
    M[_, _, _, _, _, _],
    T1[_],
    T2[_],
    T3[_],
    T4[_],
    T5[_],
    T6[_]
  ](
    simpleAppender: SimpleCoProductX.Simple6.Appender[M, T1, T2, T3, T4, T5, T6]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike,
      HCollection2 <: HListLike,
      HCollection3 <: HListLike,
      HCollection4 <: HListLike,
      HCollection5 <: HListLike,
      HCollection6 <: HListLike
    ](override val current: M[HCollection1, HCollection2, HCollection3, HCollection4, HCollection5, HCollection6])
        extends NatNext1.Support6[
          M,
          CoProLike,
          HListLike,
          HListLike,
          HListLike,
          HListLike,
          HListLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T2[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T3[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T4[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T5[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T6[X12], Tail] })#XUAPPendEach,
          HCollection1,
          HCollection2,
          HCollection3,
          HCollection4,
          HCollection5,
          HCollection6
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4],
        AppendLike[T5[XPoint], HCollection5],
        AppendLike[T6[XPoint], HCollection6]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4],
        AppendLike[T5[XPoint], HCollection5],
        AppendLike[T6[XPoint], HCollection6]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],
          AppenderSupport2Self.abcGen.toABCFunc[T2[XPoint], HCollection2],
          AppenderSupport2Self.abcGen.toABCFunc[T3[XPoint], HCollection3],
          AppenderSupport2Self.abcGen.toABCFunc[T4[XPoint], HCollection4],
          AppenderSupport2Self.abcGen.toABCFunc[T5[XPoint], HCollection5],
          AppenderSupport2Self.abcGen.toABCFunc[T6[XPoint], HCollection6],
          SupportSelf.current
        )
      )
    }
  }

  class Support7Context[
    M[_, _, _, _, _, _, _],
    T1[_],
    T2[_],
    T3[_],
    T4[_],
    T5[_],
    T6[_],
    T7[_]
  ](
    simpleAppender: SimpleCoProductX.Simple7.Appender[M, T1, T2, T3, T4, T5, T6, T7]
  ) {
    class SupportInstance[
      HCollection1 <: CoProLike,
      HCollection2 <: HListLike,
      HCollection3 <: HListLike,
      HCollection4 <: HListLike,
      HCollection5 <: HListLike,
      HCollection6 <: HListLike,
      HCollection7 <: HListLike
    ](override val current: M[HCollection1, HCollection2, HCollection3, HCollection4, HCollection5, HCollection6, HCollection7])
        extends NatNext1.Support7[
          M,
          CoProLike,
          HListLike,
          HListLike,
          HListLike,
          HListLike,
          HListLike,
          HListLike,
          ({ type XUAPPendEach[X12, Tail <: CoProLike] = CoProApp[T1[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T2[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T3[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T4[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T5[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T6[X12], Tail] })#XUAPPendEach,
          ({ type XUAPPendEach[X12, Tail <: HListLike] = AppendLike[T7[X12], Tail] })#XUAPPendEach,
          HCollection1,
          HCollection2,
          HCollection3,
          HCollection4,
          HCollection5,
          HCollection6,
          HCollection7
        ] {
      SupportSelf =>
      override def next[XPoint, X1, X2, X3, X4]: SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4],
        AppendLike[T5[XPoint], HCollection5],
        AppendLike[T6[XPoint], HCollection6],
        AppendLike[T7[XPoint], HCollection7]
      ] = new SupportInstance[
        CoProApp[T1[XPoint], HCollection1],
        AppendLike[T2[XPoint], HCollection2],
        AppendLike[T3[XPoint], HCollection3],
        AppendLike[T4[XPoint], HCollection4],
        AppendLike[T5[XPoint], HCollection5],
        AppendLike[T6[XPoint], HCollection6],
        AppendLike[T7[XPoint], HCollection7]
      ](current =
        simpleAppender.append(
          AppenderSupport2Self.coproGen.toABCFunc[T1[XPoint], HCollection1],
          AppenderSupport2Self.abcGen.toABCFunc[T2[XPoint], HCollection2],
          AppenderSupport2Self.abcGen.toABCFunc[T3[XPoint], HCollection3],
          AppenderSupport2Self.abcGen.toABCFunc[T4[XPoint], HCollection4],
          AppenderSupport2Self.abcGen.toABCFunc[T5[XPoint], HCollection5],
          AppenderSupport2Self.abcGen.toABCFunc[T6[XPoint], HCollection6],
          AppenderSupport2Self.abcGen.toABCFunc[T7[XPoint], HCollection7],
          SupportSelf.current
        )
      )
    }
  }

}
