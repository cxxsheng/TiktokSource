package kotlin.jvm.internal;

import X.AbstractC396590Fa2;
import X.C0EYM;
import X.C0F45;
import X.C0FCX;
import X.C1IOV;
import X.InterfaceC371550Eak;
import androidx.collection.MutableObjectIntMap;
import androidx.compose.foundation.ScrollingLayoutNode;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public class ALambdaS62S0201000_8 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    /* renamed from: invoke-MK-Hz9U$0, reason: not valid java name */
    public final long m3142invokeMKHz9U$0(long j) {
        long jLJJLIIIJL;
        int i;
        float fLJ;
        long jLJJLIIIJLLLLLLLZ;
        NestedScrollDispatcher nestedScrollDispatcher = ((ScrollingLogic) this.l1).LJFF;
        int i2 = this.i2;
        NestedScrollNode nestedScrollNodeLIZJ = nestedScrollDispatcher.LIZJ();
        if (nestedScrollNodeLIZJ != null) {
            jLJJLIIIJL = nestedScrollNodeLIZJ.LJJLIIIJL(i2, j);
        } else {
            jLJJLIIIJL = C0EYM.LIZIZ;
        }
        long jLJI = C0EYM.LJI(j, jLJJLIIIJL);
        ScrollingLogic scrollingLogic = (ScrollingLogic) this.l1;
        Orientation orientation = scrollingLogic.LIZIZ;
        Orientation orientation2 = Orientation.Horizontal;
        if (orientation == orientation2) {
            i = 1;
        } else {
            i = 2;
        }
        long jLIZ = C0EYM.LIZ(jLJI, i);
        if (scrollingLogic.LIZLLL) {
            jLIZ = C0EYM.LJIIIIZZ(-1.0f, jLIZ);
        }
        if (scrollingLogic.LIZIZ == orientation2) {
            fLJ = C0EYM.LIZLLL(jLIZ);
        } else {
            fLJ = C0EYM.LJ(jLIZ);
        }
        ScrollingLogic scrollingLogic2 = (ScrollingLogic) this.l1;
        long jLIZLLL = scrollingLogic2.LIZLLL(((InterfaceC371550Eak) this.l0).LIZ(fLJ));
        if (scrollingLogic2.LIZLLL) {
            jLIZLLL = C0EYM.LJIIIIZZ(-1.0f, jLIZLLL);
        }
        long jLJI2 = C0EYM.LJI(jLJI, jLIZLLL);
        NestedScrollDispatcher nestedScrollDispatcher2 = ((ScrollingLogic) this.l1).LJFF;
        int i3 = this.i2;
        NestedScrollNode nestedScrollNodeLIZJ2 = nestedScrollDispatcher2.LIZJ();
        if (nestedScrollNodeLIZJ2 != null) {
            jLJJLIIIJLLLLLLLZ = nestedScrollNodeLIZJ2.LJJLIIIJLLLLLLLZ(i3, jLIZLLL, jLJI2);
        } else {
            jLJJLIIIJLLLLLLLZ = C0EYM.LIZIZ;
        }
        return C0EYM.LJII(C0EYM.LJII(jLJJLIIIJL, jLIZLLL), jLJJLIIIJLLLLLLLZ);
    }

    public static /* synthetic */ Object invoke$1(ALambdaS62S0201000_8 aLambdaS62S0201000_8, Object obj) {
        return new C0EYM(aLambdaS62S0201000_8.m3142invokeMKHz9U$0(((C0EYM) obj).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0201000_8 aLambdaS62S0201000_8, Object obj) {
        int i;
        int i2;
        C0F45 c0f45 = (C0F45) obj;
        int i3 = 0;
        int iCoerceIn = RangesKt___RangesKt.coerceIn(((ScrollingLayoutNode) aLambdaS62S0201000_8.l1).n.LJFF(), 0, aLambdaS62S0201000_8.i2);
        ScrollingLayoutNode scrollingLayoutNode = (ScrollingLayoutNode) aLambdaS62S0201000_8.l1;
        if (scrollingLayoutNode.o) {
            i = iCoerceIn - aLambdaS62S0201000_8.i2;
        } else {
            i = -iCoerceIn;
        }
        if (scrollingLayoutNode.p) {
            i2 = 0;
            i3 = i;
        } else {
            i2 = i;
        }
        C0F45.LJII(c0f45, (C0FCX) aLambdaS62S0201000_8.l0, i2, i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S0201000_8 aLambdaS62S0201000_8, Object obj) {
        IMMember iMMember;
        IMMember iMMember2 = (IMMember) obj;
        if (iMMember2 != null) {
            ITEM item = ((AbstractC396590Fa2) aLambdaS62S0201000_8.l1).q;
            if ((item instanceof IMMember) && (iMMember = (IMMember) item) != null && iMMember.getUid() == iMMember2.getUid()) {
                ((AbstractC396590Fa2) aLambdaS62S0201000_8.l1).h2(aLambdaS62S0201000_8.i2, iMMember2, aLambdaS62S0201000_8.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS62S0201000_8 aLambdaS62S0201000_8, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int length = aLambdaS62S0201000_8.i2 + iIntValue;
        if (length < 0 || length > ((CharSequence) aLambdaS62S0201000_8.l0).length()) {
            length = ((CharSequence) aLambdaS62S0201000_8.l0).length();
        }
        return ((Function1) aLambdaS62S0201000_8.l1).invoke(((CharSequence) aLambdaS62S0201000_8.l0).subSequence(iIntValue, length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS62S0201000_8 r15, java.lang.Object r16) {
        /*
            r11 = r16
            X.0FGt r11 = (X.InterfaceC391560FGt) r11
            r9 = r15
            java.lang.Object r2 = r9.l1
            X.1IOV r2 = (X.C1IOV) r2
            int r1 = r2.LJ
            int r0 = r9.i2
            if (r1 != r0) goto Lb4
            java.lang.Object r1 = r9.l0
            androidx.collection.MutableObjectIntMap r1 = (androidx.collection.MutableObjectIntMap) r1
            androidx.collection.MutableObjectIntMap<java.lang.Object> r0 = r2.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb4
            boolean r0 = r11 instanceof X.C1IOU
            if (r0 == 0) goto Lb4
            java.lang.Object r10 = r9.l0
            androidx.collection.MutableObjectIntMap r10 = (androidx.collection.MutableObjectIntMap) r10
            int r8 = r9.i2
            java.lang.Object r7 = r9.l1
            X.1IOV r7 = (X.C1IOV) r7
            long[] r6 = r10.metadata
            int r0 = r6.length
            int r5 = r0 + (-2)
            if (r5 < 0) goto La3
            r4 = 0
        L31:
            r2 = r6[r4]
            long r0 = ~r2
            r12 = 7
            long r0 = r0 << r12
            long r0 = r0 & r2
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r13
            int r12 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r12 == 0) goto L9e
            int r0 = r4 - r5
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r12 = 8 - r1
            r1 = 0
        L4b:
            if (r1 >= r12) goto L9c
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L99
            int r13 = r4 << 3
            int r13 = r13 + r1
            java.lang.Object[] r0 = r10.keys
            r14 = r0[r13]
            int[] r0 = r10.values
            r0 = r0[r13]
            if (r0 == r8) goto L91
            r15 = r11
            X.1IOU r15 = (X.C1IOU) r15
            X.0FOL<X.1IOV> r0 = r15.g
            r0.LIZJ(r14, r7)
            boolean r0 = r14 instanceof X.C0FOM
            if (r0 == 0) goto L8e
            if (r14 == 0) goto L8e
            X.0FOL<X.1IOV> r0 = r15.g
            boolean r0 = r0.LIZIZ(r14)
            if (r0 != 0) goto L7e
            X.0FOL<X.0FOM<?>> r0 = r15.i
            r0.LIZLLL(r14)
        L7e:
            androidx.collection.MutableScatterMap<X.0FOM<?>, java.lang.Object> r0 = r7.LJI
            if (r0 == 0) goto L8e
            r0.remove(r14)
            int r0 = r0.getSize()
            if (r0 != 0) goto L8e
            r0 = 0
            r7.LJI = r0
        L8e:
            r10.removeValueAt(r13)
        L91:
            r0 = 8
        L93:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L4b
        L99:
            r0 = 8
            goto L93
        L9c:
            if (r12 != r0) goto La3
        L9e:
            if (r4 == r5) goto La3
            int r4 = r4 + 1
            goto L31
        La3:
            java.lang.Object r0 = r9.l0
            androidx.collection.MutableObjectIntMap r0 = (androidx.collection.MutableObjectIntMap) r0
            int r0 = r0.getSize()
            if (r0 != 0) goto Lb4
            java.lang.Object r1 = r9.l1
            X.1IOV r1 = (X.C1IOV) r1
            r0 = 0
            r1.LJFF = r0
        Lb4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS62S0201000_8.invoke$2(kotlin.jvm.internal.ALambdaS62S0201000_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0201000_8(ScrollingLogic scrollingLogic, int i, InterfaceC371550Eak interfaceC371550Eak, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = scrollingLogic;
        this.i2 = i;
        this.l0 = interfaceC371550Eak;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0201000_8(C1IOV c1iov, C1IOV c1iov2, int i, MutableObjectIntMap<Object> mutableObjectIntMap) {
        super(1);
        this.$t = mutableObjectIntMap;
        this.l1 = c1iov;
        this.i2 = c1iov2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0201000_8(ScrollingLayoutNode scrollingLayoutNode, int i, C0FCX c0fcx, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = scrollingLayoutNode;
        this.i2 = i;
        this.l0 = c0fcx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0201000_8(AbstractC396590Fa2 abstractC396590Fa2, AbstractC396590Fa2<Object> abstractC396590Fa22, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC396590Fa2;
        this.l0 = abstractC396590Fa22;
        this.i2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0201000_8(int i, int i2, CharSequence charSequence, Function1<? super CharSequence, ? extends R> function1) {
        super(1);
        this.$t = function1;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = charSequence;
    }
}
