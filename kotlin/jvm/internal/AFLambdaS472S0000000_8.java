package kotlin.jvm.internal;

import X.C0F3U;
import X.C0F3V;
import X.C0F3W;
import X.C0F43;
import X.C0F4Z;
import X.C0F5S;
import X.C0F6P;
import X.C0FBA;
import X.C0FCX;
import X.C0FI8;
import X.C0FIE;
import X.C387540F1h;
import X.C388200F3v;
import X.C388810F6e;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC387730F2a;
import androidx.compose.foundation.layout.LayoutOrientation;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.live.room.media.MediaTopAreaElementKt;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public class AFLambdaS472S0000000_8 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(22);
    public final int $t;

    public static AFLambdaS472S0000000_8 get$arr$(int i) {
        AFLambdaS472S0000000_8 aFLambdaS472S0000000_8 = (AFLambdaS472S0000000_8) arr$.get(i);
        if (aFLambdaS472S0000000_8 != null) {
            return aFLambdaS472S0000000_8;
        }
        arr$.compareAndSet(i, null, new AFLambdaS472S0000000_8(i));
        return (AFLambdaS472S0000000_8) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS472S0000000_8(int i) {
        super(3);
        this.$t = i;
    }

    /* renamed from: invoke-3p2s80s$0, reason: not valid java name */
    public final InterfaceC387300F0j m3117invoke3p2s80s$0(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        int iLJJIJIIJIL = interfaceC387420F0v.LJJIJIIJIL(C388200F3v.LIZ * 2);
        return interfaceC387420F0v.LJJIL(RangesKt___RangesKt.coerceAtLeast(c0fcxLJJI.LJJJJL() - iLJJIJIIJIL, 0), RangesKt___RangesKt.coerceAtLeast(c0fcxLJJI.LJJJJJL() - iLJJIJIIJIL, 0), MapsKt__MapsKt.emptyMap(), new ALambdaS113S0101000_8(c0fcxLJJI, iLJJIJIIJIL, 0));
    }

    /* renamed from: invoke-3p2s80s$1, reason: not valid java name */
    public final InterfaceC387300F0j m3118invoke3p2s80s$1(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        int iLJJIJIIJIL = interfaceC387420F0v.LJJIJIIJIL(C388200F3v.LIZ * 2);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a + iLJJIJIIJIL, c0fcxLJJI.b + iLJJIJIIJIL, MapsKt__MapsKt.emptyMap(), new ALambdaS113S0101000_8(c0fcxLJJI, iLJJIJIIJIL, 1));
    }

    public static /* synthetic */ Object invoke$0(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        return aFLambdaS472S0000000_8.m3117invoke3p2s80s$0((InterfaceC387420F0v) obj, (C0F3U) obj2, ((C0F43) obj3).LIZ);
    }

    public static /* synthetic */ Object invoke$1(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        return aFLambdaS472S0000000_8.m3118invoke3p2s80s$1((InterfaceC387420F0v) obj, (C0F3U) obj2, ((C0F43) obj3).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJIILJJIL(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJ(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJ(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        return Integer.valueOf(((C0F4Z) obj).LJIILJJIL(((Number) obj3).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(C0F6P.LIZJ((List) obj, AFLambdaS421S0000000_8.get$arr$(3), AFLambdaS421S0000000_8.get$arr$(4), ((Number) obj2).intValue(), ((Number) obj3).intValue(), LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(5);
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_82 = AFLambdaS421S0000000_8.get$arr$(6);
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        return Integer.valueOf(C0F6P.LIZJ(list, aFLambdaS421S0000000_8, aFLambdaS421S0000000_82, iIntValue, iIntValue2, layoutOrientation, layoutOrientation));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(C0F6P.LIZJ((List) obj, AFLambdaS421S0000000_8.get$arr$(7), AFLambdaS421S0000000_8.get$arr$(8), ((Number) obj2).intValue(), ((Number) obj3).intValue(), LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(9);
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_82 = AFLambdaS421S0000000_8.get$arr$(10);
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        return Integer.valueOf(C0F6P.LIZJ(list, aFLambdaS421S0000000_8, aFLambdaS421S0000000_82, iIntValue, iIntValue2, layoutOrientation, layoutOrientation));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(11);
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_82 = AFLambdaS421S0000000_8.get$arr$(12);
        LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
        return Integer.valueOf(C0F6P.LIZJ(list, aFLambdaS421S0000000_8, aFLambdaS421S0000000_82, iIntValue, iIntValue2, layoutOrientation, layoutOrientation));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(C0F6P.LIZJ((List) obj, AFLambdaS421S0000000_8.get$arr$(13), AFLambdaS421S0000000_8.get$arr$(14), ((Number) obj2).intValue(), ((Number) obj3).intValue(), LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(15);
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_82 = AFLambdaS421S0000000_8.get$arr$(16);
        LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
        return Integer.valueOf(C0F6P.LIZJ(list, aFLambdaS421S0000000_8, aFLambdaS421S0000000_82, iIntValue, iIntValue2, layoutOrientation, layoutOrientation));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(C0F6P.LIZJ((List) obj, AFLambdaS421S0000000_8.get$arr$(17), AFLambdaS421S0000000_8.get$arr$(18), ((Number) obj2).intValue(), ((Number) obj3).intValue(), LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387730F2a Klay = (InterfaceC387730F2a) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            MediaTopAreaElementKt.LIZLLL(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387730F2a Klay = (InterfaceC387730F2a) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            MediaTopAreaElementKt.LIZJ(C0F3W.LJ(InterfaceC387190Ezy.LIZ, 24), c0f5s, 6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387730F2a Klay = (InterfaceC387730F2a) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            int i = C0FBA.LJIIIIZZ;
            ProgressIndicatorKt.LIZ(C0F3W.LJII(InterfaceC387190Ezy.LIZ, 14), C0FBA.LIZJ, 2, 0L, 0, c0f5s, 438, 24);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS472S0000000_8 aFLambdaS472S0000000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387730F2a Klay = (InterfaceC387730F2a) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C0F3V c0f3v = new C0F3V();
            c0f5s.LJIILJJIL(953113748);
            c0f5s.LJIILLIIL(KlayModuleKt.LIZ);
            c0f5s.LJIILJJIL(-801674517);
            Lazy lazyLIZ = C388810F6e.LIZ(Reflection.getOrCreateKotlinClass(MediaTopAreaViewModel.class), c0f3v, null, c0f5s);
            c0f5s.LJJIJIIJI();
            c0f5s.LJJIJIIJI();
            TextKt.LIZ((String) ((MediaTopAreaViewModel) lazyLIZ.getValue()).l.getValue(), null, C0FBA.LIZLLL, C0FIE.LIZJ(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new C0FI8(0L, 0L, C387540F1h.k, 0L, 16777211), c0f5s, 3456, 1572864, 65522);
        }
        return Unit.INSTANCE;
    }
}
