package kotlin.jvm.internal;

import X.AbstractC386260EyT;
import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F1L;
import X.C0F45;
import X.C0F5S;
import X.C0F7B;
import X.C0F7D;
import X.C371620Ear;
import X.C385460ExB;
import X.C385640ExT;
import X.C385680ExX;
import X.C385720Exb;
import X.C385750Exe;
import X.C385980Ey1;
import X.C386010Ey4;
import X.C386420Eyj;
import X.C386430Eyk;
import X.C388920F6p;
import X.C392820FLp;
import X.InterfaceC371550Eak;
import X.InterfaceC377530EkO;
import X.InterfaceC377570EkS;
import X.InterfaceC385710Exa;
import X.InterfaceC385740Exd;
import X.InterfaceC385770Exg;
import X.InterfaceC386460Eyn;
import X.InterfaceC387420F0v;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.FlexListFeedTypeConfigKt;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;
import com.bytedance.kmp.live.commonui.feed.SpanStyle;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class ALambdaS88S0400000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS88S0400000_8 aLambdaS88S0400000_8, Object obj) {
        C0F45 c0f45 = (C0F45) obj;
        C392820FLp<C0F7D> c392820FLp = ((C0F7B) aLambdaS88S0400000_8.l0).LIZJ;
        C388920F6p c388920F6p = (C388920F6p) aLambdaS88S0400000_8.l1;
        int[] iArr = (int[]) aLambdaS88S0400000_8.l2;
        InterfaceC387420F0v interfaceC387420F0v = (InterfaceC387420F0v) aLambdaS88S0400000_8.l3;
        int i = c392820FLp.c;
        if (i > 0) {
            C0F7D[] c0f7dArr = c392820FLp.a;
            int i2 = 0;
            do {
                c388920F6p.LIZIZ(c0f45, c0f7dArr[i2], iArr[i2], interfaceC387420F0v.getLayoutDirection());
                i2++;
            } while (i2 < i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S0400000_8 aLambdaS88S0400000_8, Object obj) {
        C386430Eyk c386430Eyk = (C386430Eyk) obj;
        SuspendAnimationKt.LJII(c386430Eyk, ((Animatable) aLambdaS88S0400000_8.l3).LIZJ);
        Object objLIZIZ = ((Animatable) aLambdaS88S0400000_8.l3).LIZIZ(c386430Eyk.LIZIZ());
        if (!Intrinsics.areEqual(objLIZIZ, c386430Eyk.LIZIZ())) {
            ((Animatable) aLambdaS88S0400000_8.l3).LIZJ.b.setValue(objLIZIZ);
            ((C386420Eyj) aLambdaS88S0400000_8.l2).b.setValue(objLIZIZ);
            Function1 function1 = (Function1) aLambdaS88S0400000_8.l0;
            if (function1 != null) {
                function1.invoke((Animatable) aLambdaS88S0400000_8.l3);
            }
            c386430Eyk.LIZ();
            ((Ref.BooleanRef) aLambdaS88S0400000_8.l1).element = true;
        } else {
            Function1 function12 = (Function1) aLambdaS88S0400000_8.l0;
            if (function12 != null) {
                function12.invoke((Animatable) aLambdaS88S0400000_8.l3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS88S0400000_8 aLambdaS88S0400000_8, Object obj) {
        C386430Eyk c386430Eyk = (C386430Eyk) obj;
        float fFloatValue = ((Number) c386430Eyk.LIZIZ()).floatValue() - ((Ref.FloatRef) aLambdaS88S0400000_8.l0).element;
        float fLIZ = ((InterfaceC371550Eak) aLambdaS88S0400000_8.l1).LIZ(fFloatValue);
        ((Ref.FloatRef) aLambdaS88S0400000_8.l0).element = ((Number) c386430Eyk.LIZIZ()).floatValue();
        ((Ref.FloatRef) aLambdaS88S0400000_8.l2).element = ((Number) c386430Eyk.LIZ.LIZIZ().invoke(c386430Eyk.LJFF)).floatValue();
        if (Math.abs(fFloatValue - fLIZ) > 0.5f) {
            c386430Eyk.LIZ();
        }
        ((C371620Ear) aLambdaS88S0400000_8.l3).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S0400000_8 aLambdaS88S0400000_8, Object obj) {
        long jLongValue;
        boolean z;
        long jLongValue2 = ((Number) obj).longValue();
        C0EV9 c0ev9 = (C0EV9) ((AnonymousClass0974) aLambdaS88S0400000_8.l2).getValue();
        if (c0ev9 != null) {
            jLongValue = ((Number) c0ev9.getValue()).longValue();
        } else {
            jLongValue = jLongValue2;
        }
        int i = 0;
        if (((InfiniteTransition) aLambdaS88S0400000_8.l3).LIZJ == Long.MIN_VALUE || ((Ref.FloatRef) aLambdaS88S0400000_8.l1).element != SuspendAnimationKt.LJI(((CoroutineScope) aLambdaS88S0400000_8.l0).getCoroutineContext())) {
            InfiniteTransition infiniteTransition = (InfiniteTransition) aLambdaS88S0400000_8.l3;
            infiniteTransition.LIZJ = jLongValue2;
            C392820FLp<C385980Ey1<?, ?>> c392820FLp = infiniteTransition.LIZ;
            int i2 = c392820FLp.c;
            if (i2 > 0) {
                C385980Ey1<?, ?>[] c385980Ey1Arr = c392820FLp.a;
                int i3 = 0;
                do {
                    c385980Ey1Arr[i3].h = true;
                    i3++;
                } while (i3 < i2);
            }
            ((Ref.FloatRef) aLambdaS88S0400000_8.l1).element = SuspendAnimationKt.LJI(((CoroutineScope) aLambdaS88S0400000_8.l0).getCoroutineContext());
        }
        float f = ((Ref.FloatRef) aLambdaS88S0400000_8.l1).element;
        if (f == 0.0f) {
            C392820FLp<C385980Ey1<?, ?>> c392820FLp2 = ((InfiniteTransition) aLambdaS88S0400000_8.l3).LIZ;
            int i4 = c392820FLp2.c;
            if (i4 > 0) {
                C385980Ey1<?, ?>[] c385980Ey1Arr2 = c392820FLp2.a;
                do {
                    C385980Ey1<?, ?> c385980Ey1 = c385980Ey1Arr2[i];
                    c385980Ey1.d.setValue(c385980Ey1.f.LIZLLL);
                    c385980Ey1.h = true;
                    i++;
                } while (i < i4);
            }
        } else {
            InfiniteTransition infiniteTransition2 = (InfiniteTransition) aLambdaS88S0400000_8.l3;
            long j = (long) ((jLongValue - infiniteTransition2.LIZJ) / f);
            C392820FLp<C385980Ey1<?, ?>> c392820FLp3 = infiniteTransition2.LIZ;
            int i5 = c392820FLp3.c;
            if (i5 > 0) {
                C385980Ey1<?, ?>[] c385980Ey1Arr3 = c392820FLp3.a;
                z = true;
                int i6 = 0;
                do {
                    C385980Ey1<?, ?> c385980Ey12 = c385980Ey1Arr3[i6];
                    if (!c385980Ey12.g) {
                        c385980Ey12.j.LIZIZ.setValue(Boolean.FALSE);
                        if (c385980Ey12.h) {
                            c385980Ey12.h = false;
                            c385980Ey12.i = j;
                        }
                        long j2 = j - c385980Ey12.i;
                        c385980Ey12.d.setValue(c385980Ey12.f.LJ(j2));
                        InterfaceC386460Eyn interfaceC386460Eyn = c385980Ey12.f;
                        interfaceC386460Eyn.getClass();
                        c385980Ey12.g = C386010Ey4.LIZ(interfaceC386460Eyn, j2);
                    }
                    if (!c385980Ey12.g) {
                        z = false;
                    }
                    i6++;
                } while (i6 < i5);
            } else {
                z = true;
            }
            infiniteTransition2.LIZLLL.setValue(Boolean.valueOf(!z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS88S0400000_8 aLambdaS88S0400000_8, Object obj) {
        Object next;
        SpanStyle spanStyleLIZ;
        C385750Exe c385750Exe;
        InterfaceC385740Exd LazyVerticalStaggeredGrid = (InterfaceC385740Exd) obj;
        Intrinsics.checkNotNullParameter(LazyVerticalStaggeredGrid, "$this$LazyVerticalStaggeredGrid");
        Collection collection = ((C385640ExT) ((C0EV9) aLambdaS88S0400000_8.l3).getValue()).LIZ;
        DuxListFooterStatusEnum duxListFooterStatusEnum = ((C385640ExT) ((C0EV9) aLambdaS88S0400000_8.l3).getValue()).LIZJ;
        C385460ExB c385460ExB = (C385460ExB) aLambdaS88S0400000_8.l0;
        final List<InterfaceC385710Exa<R>> list = c385460ExB.LIZIZ;
        C385750Exe c385750Exe2 = ((C385720Exb) ((C0F1L) aLambdaS88S0400000_8.l2)).LJ;
        FlexListFooterStatusInfo flexListFooterStatusInfo = c385460ExB.LIZLLL.LIZJ;
        final C385680ExX c385680ExX = (C385680ExX) ((C0EV9) aLambdaS88S0400000_8.l1).getValue();
        if (!collection.isEmpty()) {
            final int i = 0;
            for (final Object obj2 : collection) {
                int i2 = i + 1;
                Object objLIZJ = FlexListFeedTypeConfigKt.LIZJ(i, obj2, list);
                Object objLIZIZ = FlexListFeedTypeConfigKt.LIZIZ(obj2, list);
                Intrinsics.checkNotNullParameter(list, "<this>");
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((InterfaceC385710Exa) next).LIZIZ(obj2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC385710Exa interfaceC385710Exa = (InterfaceC385710Exa) next;
                if (interfaceC385710Exa == null || (spanStyleLIZ = interfaceC385710Exa.LIZ(obj2)) == null) {
                    spanStyleLIZ = SpanStyle.DEFAULT;
                }
                if (spanStyleLIZ == SpanStyle.FULL_LINE) {
                    c385750Exe = C385750Exe.LIZ;
                } else {
                    c385750Exe = c385750Exe2;
                }
                LazyVerticalStaggeredGrid.LIZJ(objLIZJ, objLIZIZ, c385750Exe, new ComposableLambdaImpl(-339386507, new Function3<InterfaceC385770Exg, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.commonui.feed.FlexListFeedKt$buildListItem$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385770Exg interfaceC385770Exg, C0F5S c0f5s, Integer num) {
                        InterfaceC385770Exg item = interfaceC385770Exg;
                        C0F5S c0f5s2 = c0f5s;
                        int iIntValue = num.intValue();
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((iIntValue & 17) == 16 && c0f5s2.LJIIZILJ()) {
                            c0f5s2.LJIJ();
                        } else {
                            FlexListFeedTypeConfigKt.LIZ(list, obj2, i, c385680ExX, c0f5s2, 0);
                        }
                        return Unit.INSTANCE;
                    }
                }, true));
                i = i2;
            }
            LazyVerticalStaggeredGrid.LIZJ(null, null, C385750Exe.LIZ, new ComposableLambdaImpl(104262752, new ALambdaS630S0200000_8(duxListFooterStatusEnum, flexListFooterStatusInfo, 3), true));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS88S0400000_8 r5, java.lang.Object r6) {
        /*
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "pageItems"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            r4.<init>(r0)
            java.util.Iterator r1 = r6.iterator()
        L16:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r1.next()
            X.0EkO r0 = (X.InterfaceC377530EkO) r0
            java.lang.String r0 = r0.getPrimaryKey()
            r4.add(r0)
            goto L16
        L2a:
            java.lang.Object r3 = r5.l3
            com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy r3 = (com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy) r3
            java.lang.Object r2 = r5.l1
            java.util.List r2 = (java.util.List) r2
            X.0EiQ r1 = new X.0EiQ
            r1.<init>(r4)
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam r0 = (com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam) r0
            X.0Ekc r3 = r3.LJIIJ(r2, r1, r0)
            boolean r0 = r3.LIZJ()
            if (r0 == 0) goto L8f
            V r0 = r3.LIZ
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L92
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0Ekn r0 = (X.C377780Ekn) r0
            if (r0 == 0) goto L92
            java.util.List<X.0ElT> r0 = r0.LIZ
            int r0 = r0.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L5d:
            V r0 = r3.LIZ
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L79
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L79
            java.lang.Object r0 = r5.l1
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            if (r2 == 0) goto L8f
            int r0 = r2.intValue()
            if (r0 != r1) goto L8f
        L79:
            X.0EkT r1 = new X.0EkT
            V r0 = r3.LIZ
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L85
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L85:
            r1.<init>(r0, r6)
            java.lang.Object r0 = r5.l0
            X.0EkS r0 = (X.InterfaceC377570EkS) r0
            r0.LIZIZ(r1)
        L8f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L92:
            r2 = 0
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S0400000_8.invoke$5(kotlin.jvm.internal.ALambdaS88S0400000_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0400000_8(DbTableOperateProxy dbTableOperateProxy, DbTableOperateProxy<InterfaceC377530EkO> dbTableOperateProxy2, List<String> list, StorageOperateParam storageOperateParam, InterfaceC377570EkS interfaceC377570EkS) {
        super(1);
        this.$t = interfaceC377570EkS;
        this.l3 = dbTableOperateProxy;
        this.l1 = dbTableOperateProxy2;
        this.l2 = list;
        this.l0 = storageOperateParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0400000_8(Ref.FloatRef floatRef, InterfaceC371550Eak interfaceC371550Eak, Ref.FloatRef floatRef2, C371620Ear c371620Ear, int i) {
        super(1);
        this.$t = i;
        this.l0 = floatRef;
        this.l1 = interfaceC371550Eak;
        this.l2 = floatRef2;
        this.l3 = c371620Ear;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0400000_8(AnonymousClass0974 anonymousClass0974, AnonymousClass0974<C0EV9<Long>> anonymousClass09742, InfiniteTransition infiniteTransition, Ref.FloatRef floatRef, CoroutineScope coroutineScope) {
        super(1);
        this.$t = coroutineScope;
        this.l2 = anonymousClass0974;
        this.l3 = anonymousClass09742;
        this.l1 = infiniteTransition;
        this.l0 = floatRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0400000_8(Animatable animatable, Animatable<Object, AbstractC386260EyT> animatable2, C386420Eyj<Object, AbstractC386260EyT> c386420Eyj, Function1<? super Animatable<Object, AbstractC386260EyT>, Unit> function1, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l3 = animatable;
        this.l2 = animatable2;
        this.l0 = c386420Eyj;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0400000_8(C0F7B c0f7b, C388920F6p c388920F6p, int[] iArr, InterfaceC387420F0v interfaceC387420F0v, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0f7b;
        this.l1 = c388920F6p;
        this.l2 = iArr;
        this.l3 = interfaceC387420F0v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S0400000_8(C0EV9 c0ev9, C0EV9<C385640ExT<P, R>> c0ev92, C385460ExB<P, R> c385460ExB, C0F1L c0f1l, C0EV9<C385680ExX> c0ev93) {
        super(1);
        this.$t = c0ev93;
        this.l3 = c0ev9;
        this.l0 = c0ev92;
        this.l2 = c385460ExB;
        this.l1 = c0f1l;
    }
}
