package kotlin.jvm.internal;

import X.AbstractC382840Esx;
import X.C0EYM;
import X.C0F1O;
import X.C0F24;
import X.C0F2Q;
import X.C0F3W;
import X.C0F47;
import X.C0F4Z;
import X.C0F5M;
import X.C0F5S;
import X.C0FAH;
import X.C0FB9;
import X.C0FBA;
import X.C0FD6;
import X.C0FH2;
import X.C0FI9;
import X.C0FIA;
import X.C0FIC;
import X.C0FIR;
import X.C0FIV;
import X.C0FIX;
import X.C0FIZ;
import X.C0FJK;
import X.C0FJU;
import X.C0FKW;
import X.C0FLM;
import X.C0FLQ;
import X.C318850CVc;
import X.C369730EUu;
import X.C370530EXw;
import X.C378670EmE;
import X.C382570EsW;
import X.C382590EsY;
import X.C382600EsZ;
import X.C382980EtB;
import X.C384960EwN;
import X.C386030Ey6;
import X.C386310EyY;
import X.C386400Eyh;
import X.C386550Eyw;
import X.C387540F1h;
import X.C387630F1q;
import X.C388840F6h;
import X.C391850FHw;
import X.C391860FHx;
import X.C391890FIa;
import X.C391900FIb;
import X.C391960FIh;
import X.C391970FIi;
import X.C392010FIm;
import X.C392090FIu;
import X.C393320FNn;
import X.C844080Wx9;
import X.InterfaceC371120Ea3;
import X.InterfaceC371430EaY;
import X.InterfaceC387150Ezu;
import X.InterfaceC387190Ezy;
import X.InterfaceC388160F3r;
import X.InterfaceC392920FLz;
import X.InterfaceC595802Dx;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Matrix;
import android.view.View;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import androidx.compose.material.SurfaceKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.AnnotationType;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt;
import com.bytedance.kmp.live.commonui.feed.FlexStatusViewKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.play_feedback.ui.PlayerFeedbackDialogKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feedback.ComposableSingletons$PlayerFeedbackKmpDialogFragmentKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public class AFLambdaS421S0000000_8 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(99);
    public final int $t;

    public static AFLambdaS421S0000000_8 get$arr$(int i) {
        AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = (AFLambdaS421S0000000_8) arr$.get(i);
        if (aFLambdaS421S0000000_8 != null) {
            return aFLambdaS421S0000000_8;
        }
        arr$.compareAndSet(i, null, new AFLambdaS421S0000000_8(i));
        return (AFLambdaS421S0000000_8) arr$.get(i);
    }

    public static final Object invoke$51(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return obj == null ? obj2 : obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            default:
                return null;
        }
    }

    /* renamed from: invoke-qtA-w6s$2, reason: not valid java name */
    public final C393320FNn m3116invokeqtAw6s$2(C393320FNn c393320FNn, int i) {
        return c393320FNn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS421S0000000_8(int i) {
        super(2);
        this.$t = i;
    }

    /* renamed from: invoke-8a2Sb4w$3, reason: not valid java name */
    public final Object m3110invoke8a2Sb4w$3(InterfaceC595802Dx interfaceC595802Dx, float f) {
        return Float.valueOf(f);
    }

    /* renamed from: invoke-_-orMbw$1, reason: not valid java name */
    public final long m3114invoke_orMbw$1(InterfaceC388160F3r interfaceC388160F3r, int i) {
        return C0F2Q.LIZ(1);
    }

    /* renamed from: invoke-4WTKRHQ$4, reason: not valid java name */
    public final Object m3109invoke4WTKRHQ$4(InterfaceC595802Dx interfaceC595802Dx, long j) {
        int i = C0FBA.LJIIIIZZ;
        if (j == C0FBA.LJII) {
            return Boolean.FALSE;
        }
        return Integer.valueOf(C0FB9.LJII(j));
    }

    /* renamed from: invoke-TemP2vQ$0, reason: not valid java name */
    public final C386310EyY<C0F47> m3112invokeTemP2vQ$0(long j, long j2) {
        C370530EXw c370530EXw = C386550Eyw.LIZ;
        return C386030Ey6.LIZIZ(0.0f, 400.0f, new C0F47(C386400Eyh.LIZ(1, 1)), 1);
    }

    /* renamed from: invoke-FDrldGo$6, reason: not valid java name */
    public final Object m3111invokeFDrldGo$6(InterfaceC595802Dx interfaceC595802Dx, long j) {
        int i = C0FJU.LIZJ;
        return CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) (j >> 32)), Integer.valueOf(C0FJU.LIZ(j)));
    }

    /* renamed from: invoke-Uv8p0NA$5, reason: not valid java name */
    public final Object m3113invokeUv8p0NA$5(InterfaceC595802Dx interfaceC595802Dx, long j) {
        int i = C0EYM.LJ;
        if (C0EYM.LIZIZ(j, C0EYM.LIZLLL)) {
            return Boolean.FALSE;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(C0EYM.LIZLLL(j)), Float.valueOf(C0EYM.LJ(j)));
    }

    /* renamed from: invoke-mpE4wyQ$7, reason: not valid java name */
    public final Object m3115invokempE4wyQ$7(InterfaceC595802Dx interfaceC595802Dx, long j) {
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        if (C0FIR.LIZ(j, C0FIR.LIZJ)) {
            return Boolean.FALSE;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(C0FIR.LIZJ(j)), new C392090FIu(C0FIR.LIZIZ(j)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return (Unit) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        Float f = (Float) obj;
        ((Number) obj2).floatValue();
        return f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        ((Boolean) obj2).booleanValue();
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return ((C318850CVc) obj2).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return ((C391960FIh) obj2).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$0(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return aFLambdaS421S0000000_8.m3112invokeTemP2vQ$0(((C0F47) obj).LIZ, ((C0F47) obj2).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((ScrollState) obj2).LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        Map<String, List<Object>> mapLJFF = ((LazySaveableStateHolder) obj2).LJFF();
        if (mapLJFF.isEmpty()) {
            return null;
        }
        return mapLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((ComposeUiNode) obj).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((ComposeUiNode) obj).LIZLLL((InterfaceC371120Ea3) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((ComposeUiNode) obj).LIZ((LayoutDirection) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((ComposeUiNode) obj).LIZJ((C0FH2) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((ComposeUiNode) obj).LJI((InterfaceC387190Ezy) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((ComposeUiNode) obj).LJII((C0FKW) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((ComposeUiNode) obj).LJIIJ((InterfaceC371430EaY) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((InterfaceC392920FLz) obj).LIZLLL((Matrix) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((Matrix) obj2).set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix((View) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
    }

    public static /* synthetic */ Object invoke$45(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C393320FNn c393320FNn = (C393320FNn) obj;
        aFLambdaS421S0000000_8.m3116invokeqtAw6s$2(c393320FNn, ((C393320FNn) obj2).LIZ);
        return c393320FNn;
    }

    public static /* synthetic */ Object invoke$55(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return aFLambdaS421S0000000_8.m3110invoke8a2Sb4w$3((InterfaceC595802Dx) obj, ((C369730EUu) obj2).LIZ);
    }

    public static /* synthetic */ Object invoke$56(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return aFLambdaS421S0000000_8.m3109invoke4WTKRHQ$4((InterfaceC595802Dx) obj, ((C0FBA) obj2).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C387540F1h) obj2).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return ((C392010FIm) obj2).LIZ.LIZ();
    }

    public static /* synthetic */ Object invoke$60(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return aFLambdaS421S0000000_8.m3113invokeUv8p0NA$5((InterfaceC595802Dx) obj, ((C0EYM) obj2).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0FIX) obj2).LIZ);
    }

    public static /* synthetic */ Object invoke$67(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return aFLambdaS421S0000000_8.m3111invokeFDrldGo$6((InterfaceC595802Dx) obj, ((C0FJU) obj2).LIZ);
    }

    public static /* synthetic */ Object invoke$68(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return aFLambdaS421S0000000_8.m3115invokempE4wyQ$7((InterfaceC595802Dx) obj, ((C0FIR) obj2).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Throwable) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C384960EwN item = (C384960EwN) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        return item.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Unit) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Unit) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILJJIL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F24.LIZ.getClass();
        return Integer.valueOf(C0F1O.LJIIL.LIZ(0, ((Number) obj).intValue(), (LayoutDirection) obj2));
    }

    public static /* synthetic */ Object invoke$20(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return new C387630F1q(aFLambdaS421S0000000_8.m3114invoke_orMbw$1((InterfaceC388160F3r) obj, ((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        List mutableList;
        List list = (List) obj;
        List list2 = (List) obj2;
        if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            mutableList.addAll(list2);
            return mutableList;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        List mutableList;
        List list = (List) obj;
        List list2 = (List) obj2;
        if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            mutableList.addAll(list2);
            return mutableList;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj2).intValue()));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014 A[PHI: r1
      0x0014: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000e, B:9:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010 A[PHI: r1
      0x0010: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:7:0x000e, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$50(kotlin.jvm.internal.AFLambdaS421S0000000_8 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            X.0FLi r3 = (X.C392750FLi) r3
            X.0FLi r4 = (X.C392750FLi) r4
            X.0FLi r2 = new X.0FLi
            if (r3 == 0) goto Lc
            java.lang.String r1 = r3.LIZ
            if (r1 != 0) goto L10
        Lc:
            java.lang.String r1 = r4.LIZ
            if (r3 == 0) goto L14
        L10:
            T extends kotlin.Function<? extends java.lang.Boolean> r0 = r3.LIZIZ
            if (r0 != 0) goto L16
        L14:
            T extends kotlin.Function<? extends java.lang.Boolean> r0 = r4.LIZIZ
        L16:
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS421S0000000_8.invoke$50(kotlin.jvm.internal.AFLambdaS421S0000000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIIIIZZ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0FIZ c0fiz = (C0FIZ) obj2;
        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(c0fiz.LIZ), Float.valueOf(c0fiz.LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILJJIL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            DuxListFooterLayoutKt.LJ(0, 1, c0f5s, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            DuxListFooterLayoutKt.LIZIZ(0, 1, c0f5s, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            FlexStatusViewKt.LIZIZ(0, 1, c0f5s, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        long j;
        ((Number) obj).intValue();
        FeedItem item = (FeedItem) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        Room room = item.LIZJ;
        if (room != null) {
            j = room.LIZ;
        } else {
            j = 0;
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SkyLightHistoryViewModel item = (SkyLightHistoryViewModel) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJIILL(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            PlayerFeedbackDialogKt.LIZ(c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        IMContact iMContact = (IMContact) obj;
        String str = (String) obj2;
        if (iMContact instanceof RecommendFans.IMUserWithTag) {
            List<String> tagInfo = ((RecommendFans.IMUserWithTag) iMContact).getTagInfo();
            if (tagInfo != null) {
                return tagInfo.get(0);
            }
            return null;
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        IMLog2.LJIIJ(IMModuleTag.CLEAR_MSG, "group onClick", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        return Integer.valueOf(((C0F4Z) obj).LJ(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        String effectId;
        Effect effect = (Effect) obj;
        Effect itemInList = (Effect) obj2;
        Intrinsics.checkNotNullParameter(itemInList, "itemInList");
        String effectId2 = itemInList.getEffectId();
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        return Boolean.valueOf(!Intrinsics.areEqual(effectId2, effectId));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        DialogInterface alertDialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
        C378670EmE.LJI("");
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        DialogInterface alertDialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        DialogInterface alertDialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
        C378670EmE.LIZ().storeString("last_report_params", "");
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        DialogInterface alertDialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        LazyListState lazyListState = (LazyListState) obj2;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(lazyListState.LJI()), Integer.valueOf(lazyListState.LJII())});
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        LazyGridState lazyGridState = (LazyGridState) obj2;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(lazyGridState.LJI()), Integer.valueOf(lazyGridState.LIZ.LIZIZ.LJFF())});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        LazyStaggeredGridState lazyStaggeredGridState = (LazyStaggeredGridState) obj2;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new int[][]{lazyStaggeredGridState.LIZ.LIZIZ.getValue(), lazyStaggeredGridState.LIZ.LIZLLL.getValue()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        String str = (String) obj;
        InterfaceC387150Ezu interfaceC387150Ezu = (InterfaceC387150Ezu) obj2;
        if (str.length() == 0) {
            return interfaceC387150Ezu.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", ");
        sb.append(interfaceC387150Ezu);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0FLM c0flmLJII = ((SemanticsNode) obj).LJII();
        SemanticsProperties semanticsProperties = SemanticsProperties.LIZ;
        C0FLQ<Float> c0flq = SemanticsProperties.LJIILJJIL;
        AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(29);
        return Integer.valueOf(Float.compare(((Number) c0flmLJII.LJI(c0flq, aFLambdaS304S0000000_8)).floatValue(), ((Number) ((SemanticsNode) obj2).LJII().LJI(c0flq, aFLambdaS304S0000000_8)).floatValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        C391850FHw c391850FHw = (C391850FHw) obj2;
        Object[] objArr = new Object[4];
        objArr[0] = c391850FHw.a;
        List<C391860FHx<C0FI9>> listEmptyList = c391850FHw.b;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C0FAH c0fah = SaversKt.LIZIZ;
        objArr[1] = SaversKt.LIZ(listEmptyList, c0fah, interfaceC595802Dx);
        List<C391860FHx<C0FIA>> listEmptyList2 = c391850FHw.c;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        objArr[2] = SaversKt.LIZ(listEmptyList2, c0fah, interfaceC595802Dx);
        objArr[3] = SaversKt.LIZ(c391850FHw.d, c0fah, interfaceC595802Dx);
        return CollectionsKt__CollectionsKt.arrayListOf(objArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        List list = (List) obj2;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(SaversKt.LIZ(list.get(i), SaversKt.LIZJ, interfaceC595802Dx));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        List<C392010FIm> list = ((C0FIV) obj2).a;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(SaversKt.LIZ(list.get(i), SaversKt.LJIJ, interfaceC595802Dx));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        C0FIA c0fia = (C0FIA) obj2;
        C0FIC c0fic = c0fia.LIZLLL;
        C0FIC c0fic2 = C0FIC.LIZJ;
        return CollectionsKt__CollectionsKt.arrayListOf(new C0FJK(c0fia.LIZ), new C391970FIi(c0fia.LIZIZ), SaversKt.LIZ(new C0FIR(c0fia.LIZJ), SaversKt.LJIILL, interfaceC595802Dx), SaversKt.LIZ(c0fic, SaversKt.LJIIIZ, interfaceC595802Dx));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        C0FD6 c0fd6 = (C0FD6) obj2;
        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.LIZ(new C0FBA(c0fd6.LIZ), SaversKt.LJIILJJIL, interfaceC595802Dx), SaversKt.LIZ(new C0EYM(c0fd6.LIZIZ), SaversKt.LJIILLIIL, interfaceC595802Dx), Float.valueOf(c0fd6.LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        C0FIC c0fic = (C0FIC) obj2;
        C0FIR c0fir = new C0FIR(c0fic.LIZ);
        C391890FIa c391890FIa = SaversKt.LJIILL;
        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.LIZ(c0fir, c391890FIa, interfaceC595802Dx), SaversKt.LIZ(new C0FIR(c0fic.LIZIZ), c391890FIa, interfaceC595802Dx));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        TextFieldValue textFieldValue = (TextFieldValue) obj2;
        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.LIZ(textFieldValue.LIZ, SaversKt.LIZ, interfaceC595802Dx), SaversKt.LIZ(new C0FJU(textFieldValue.LIZIZ), SaversKt.LJIIL, interfaceC595802Dx));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message == null) {
            message = "";
        }
        C844080Wx9.LIZIZ("launchSafely", message);
        C844080Wx9.LIZIZ("launchSafely", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object param1, Object param2) {
        Activity activity;
        Intent intent;
        Intrinsics.checkNotNullParameter(param1, "param1");
        Intrinsics.checkNotNullParameter(param2, "param2");
        if ((param1 instanceof Activity) && (activity = (Activity) param1) != null && (param2 instanceof Intent) && (intent = (Intent) param2) != null) {
            intent.putExtra("need_finish_from_avatar_story_preview", true);
            activity.setResult(-1, intent);
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        String acc = (String) obj;
        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
        Intrinsics.checkNotNullParameter(acc, "acc");
        Intrinsics.checkNotNullParameter(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(acc);
        sb.append(", ");
        sb.append(element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        CoroutineContext acc = (CoroutineContext) obj;
        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
        Intrinsics.checkNotNullParameter(acc, "acc");
        Intrinsics.checkNotNullParameter(element, "element");
        CoroutineContext coroutineContextMinusKey = acc.minusKey(element.getKey());
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (coroutineContextMinusKey != emptyCoroutineContext) {
            ContinuationInterceptor.Key key = ContinuationInterceptor.Key;
            CoroutineContext.Element element2 = coroutineContextMinusKey.get(key);
            if (element2 == null) {
                return new CombinedContext(coroutineContextMinusKey, element);
            }
            CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(key);
            if (coroutineContextMinusKey2 == emptyCoroutineContext) {
                return new CombinedContext(element, element2);
            }
            return new CombinedContext(new CombinedContext(coroutineContextMinusKey2, element), element2);
        }
        return element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        CharSequence s = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(s, "s");
        BreakIterator sentenceInstance = BreakIterator.getSentenceInstance(Locale.CHINA);
        sentenceInstance.setText(s.toString());
        int iPreceding = sentenceInstance.preceding(iIntValue);
        int iFollowing = sentenceInstance.following(iIntValue);
        if (StringsKt__StringsKt.isBlank(s.subSequence(iPreceding, iPreceding + 1))) {
            int i = iPreceding;
            while (true) {
                int i2 = i + 1;
                if (!StringsKt__StringsKt.isBlank(s.subSequence(iPreceding, i2))) {
                    break;
                }
                i = i2;
            }
            iPreceding = i;
        }
        return TuplesKt.to(Integer.valueOf(iPreceding), Integer.valueOf(iFollowing));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            float f = 20;
            SurfaceKt.LIZ(C0F3W.LJ(C0F3W.LIZLLL(InterfaceC387190Ezy.LIZ), 357), C388840F6h.LIZJ(f, f, 0.0f, 0.0f, 12), C0F5M.LIZ(c0f5s).LIZIZ(), 0L, null, 0.0f, ComposableSingletons$PlayerFeedbackKmpDialogFragmentKt.LIZ, c0f5s, 1572870, 56);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.AFLambdaS421S0000000_8 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r4
            com.ss.android.ugc.aweme.im.service.model.IMUser r5 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r5
            java.lang.String r0 = "imUser1"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "imUser2"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r4 = r4.getInitialLetter()
            java.lang.String r3 = r5.getInitialLetter()
            r2 = 0
            if (r4 != 0) goto L20
            if (r3 != 0) goto L42
        L1b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L20:
            if (r3 == 0) goto L44
            java.lang.String r1 = "#"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 == 0) goto L31
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L31
            goto L1b
        L31:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 != 0) goto L44
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 != 0) goto L42
            int r2 = r4.compareTo(r3)
            goto L1b
        L42:
            r2 = -1
            goto L1b
        L44:
            r2 = 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS421S0000000_8.invoke$86(kotlin.jvm.internal.AFLambdaS421S0000000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        AnnotationType annotationType;
        Object objLIZ;
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        C391860FHx c391860FHx = (C391860FHx) obj2;
        T t2 = c391860FHx.LIZ;
        if (t2 instanceof C0FIA) {
            annotationType = AnnotationType.Paragraph;
        } else if (t2 instanceof C0FI9) {
            annotationType = AnnotationType.Span;
        } else if (t2 instanceof C391960FIh) {
            annotationType = AnnotationType.VerbatimTts;
        } else if (t2 instanceof C318850CVc) {
            annotationType = AnnotationType.Url;
        } else {
            annotationType = AnnotationType.String;
        }
        int i = C391900FIb.LIZ[annotationType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            objLIZ = c391860FHx.LIZ;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        T t3 = c391860FHx.LIZ;
                        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objLIZ = SaversKt.LIZ(t3, SaversKt.LJ, interfaceC595802Dx);
                    }
                } else {
                    T t4 = c391860FHx.LIZ;
                    Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                    objLIZ = SaversKt.LIZ(t4, SaversKt.LIZLLL, interfaceC595802Dx);
                }
            } else {
                T t5 = c391860FHx.LIZ;
                Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                objLIZ = SaversKt.LIZ(t5, SaversKt.LJI, interfaceC595802Dx);
            }
        } else {
            T t6 = c391860FHx.LIZ;
            Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
            objLIZ = SaversKt.LIZ(t6, SaversKt.LJFF, interfaceC595802Dx);
        }
        return CollectionsKt__CollectionsKt.arrayListOf(annotationType, objLIZ, Integer.valueOf(c391860FHx.LIZIZ), Integer.valueOf(c391860FHx.LIZJ), c391860FHx.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        InterfaceC595802Dx interfaceC595802Dx = (InterfaceC595802Dx) obj;
        C0FI9 c0fi9 = (C0FI9) obj2;
        C0FBA c0fba = new C0FBA(c0fi9.LIZ());
        C391890FIa c391890FIa = SaversKt.LJIILJJIL;
        C0FIR c0fir = new C0FIR(c0fi9.LIZIZ);
        C391890FIa c391890FIa2 = SaversKt.LJIILL;
        C387540F1h c387540F1h = c0fi9.LIZJ;
        C387540F1h c387540F1h2 = C387540F1h.b;
        C0FD6 c0fd6 = c0fi9.LJIILIIL;
        C0FD6 c0fd62 = C0FD6.LIZLLL;
        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.LIZ(c0fba, c391890FIa, interfaceC595802Dx), SaversKt.LIZ(c0fir, c391890FIa2, interfaceC595802Dx), SaversKt.LIZ(c387540F1h, SaversKt.LJIIJ, interfaceC595802Dx), c0fi9.LIZLLL, c0fi9.LJ, -1, c0fi9.LJI, SaversKt.LIZ(new C0FIR(c0fi9.LJII), c391890FIa2, interfaceC595802Dx), SaversKt.LIZ(c0fi9.LJIIIIZZ, SaversKt.LJIIJJI, interfaceC595802Dx), SaversKt.LIZ(c0fi9.LJIIIZ, SaversKt.LJIIIIZZ, interfaceC595802Dx), SaversKt.LIZ(c0fi9.LJIIJ, SaversKt.LJIIZILJ, interfaceC595802Dx), SaversKt.LIZ(new C0FBA(c0fi9.LJIIJJI), c391890FIa, interfaceC595802Dx), SaversKt.LIZ(c0fi9.LJIIL, SaversKt.LJII, interfaceC595802Dx), SaversKt.LIZ(c0fd6, SaversKt.LJIILIIL, interfaceC595802Dx));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS421S0000000_8 aFLambdaS421S0000000_8, Object obj, Object obj2) {
        List mutableList;
        List listEmptyList;
        List<User> p1 = (List) obj;
        C382600EsZ p2 = (C382600EsZ) obj2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        C382980EtB.LIZ.getClass();
        if (p2.LIZ instanceof C382590EsY) {
            return C382570EsW.LIZIZ(p2.LIZ(), new AbstractC382840Esx() { // from class: X.0Et2
            });
        }
        if (p1.isEmpty() && CloseFriendsRelationService.LIZIZ.LIZJ() > 0) {
            return C382570EsW.LIZIZ(new RuntimeException("cf table sync failed"), new AbstractC382840Esx() { // from class: X.0Et2
            });
        }
        List list = (List) p2.LIZIZ();
        ArrayList arrayList = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (mutableList != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it = mutableList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((User) it.next()).getUid());
                }
            }
        } else {
            mutableList = null;
        }
        for (User user : p1) {
            if (arrayList == null || !arrayList.contains(user.getUid())) {
                if (mutableList != null) {
                    mutableList.add(user);
                }
            }
        }
        if (mutableList == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(mutableList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return C382570EsW.LIZJ(listEmptyList, new AbstractC382840Esx() { // from class: X.0Et2
        });
    }
}
