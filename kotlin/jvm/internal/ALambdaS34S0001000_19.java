package kotlin.jvm.internal;

import X.C0UU5;
import X.C0VGH;
import X.C21062086v;
import X.C799900VJh;
import X.C807200Vel;
import X.C807250Veq;
import X.C821320W3r;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public class ALambdaS34S0001000_19 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0001000_19(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPhoneNumberInputView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPrivacyView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountVoiceCodeView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountCountDownView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPhoneNumberInputView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPrivacyView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPrivacyProtocolComponent)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPrivacyProtocolComponent)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPhoneNumberInputView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountPhoneSmsView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof AccountVoiceCodeView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        C0UU5 setState = (C0UU5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS34S0001000_19.i0;
        setState.getClass();
        return new C0UU5(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("change_count", String.valueOf(aLambdaS34S0001000_19.i0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof DuxAvatar)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof DuxButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof DuxVacantView)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof DuxNormalTitleBar)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof DuxButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS34S0001000_19.i0 && (it instanceof DuxButton)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.network.NetworkException");
        NetworkException networkException = (NetworkException) th;
        C21062086v.LIZ(1, aLambdaS34S0001000_19.i0, networkException.getErrorCode(), networkException.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCardView[");
        sb.append(aLambdaS34S0001000_19.i0);
        sb.append("] failed.");
        ALog.e("PlayletGoldCoinWidget42Action", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCardView[");
        sb.append(aLambdaS34S0001000_19.i0);
        sb.append("] failed.");
        ALog.e("PlayletRankWidget42Action", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        int iRoundToInt;
        C0VGH it = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS34S0001000_19.i0 == 1) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return C0VGH.LIZ(it, null, false, iRoundToInt, null, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        Float fValueOf;
        C799900VJh it = (C799900VJh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = aLambdaS34S0001000_19.i0;
        if (i == 2) {
            fValueOf = Float.valueOf(0.44f);
        } else if (i == 1) {
            fValueOf = Float.valueOf(0.33f);
        } else {
            fValueOf = null;
        }
        return C799900VJh.LIZ(it, fValueOf, null, null, null, null, 53);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        Object objCreateFailure;
        C807250Veq safeArea = (C807250Veq) obj;
        Intrinsics.checkNotNullParameter(safeArea, "safeArea");
        try {
            C807200Vel.LIZIZ(aLambdaS34S0001000_19.i0, safeArea);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.fol1.FoldFeedRightAreaSizeHelper$changeMenuUiSize$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            CrashlyticsWrapper.log("changeViewSize fail by crash");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        Object objCreateFailure;
        C807250Veq safeArea = (C807250Veq) obj;
        Intrinsics.checkNotNullParameter(safeArea, "safeArea");
        try {
            PadFeedRightAreaSizeHelper.LIZJ(aLambdaS34S0001000_19.i0, safeArea);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.PadFeedRightAreaSizeHelper$changeMenuUiSize$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            CrashlyticsWrapper.log("changeViewSize fail by crash");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS34S0001000_19 aLambdaS34S0001000_19, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        int i = aLambdaS34S0001000_19.i0;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_change_result", 0, "private_account");
        c821320W3r.LIZLLL = i;
        c821320W3r.LJ = -1;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        c821320W3r.LJFF = message;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
        return Unit.INSTANCE;
    }
}
