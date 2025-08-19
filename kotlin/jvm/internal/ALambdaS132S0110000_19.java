package kotlin.jvm.internal;

import X.C793650Uy0;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS132S0110000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS132S0110000_19 aLambdaS132S0110000_19) {
        View view_$_findCachedViewById;
        View view_$_findCachedViewById2;
        if ((!aLambdaS132S0110000_19.z1 || ((BaseSmsLoginInputPhoneLogic) aLambdaS132S0110000_19.l0).MV()) && (((view_$_findCachedViewById = ((BaseSmsLoginInputPhoneLogic) aLambdaS132S0110000_19.l0)._$_findCachedViewById(R.id._3u5_res_0x7f0ac1b1)) == null || view_$_findCachedViewById.getVisibility() != 0) && (view_$_findCachedViewById2 = ((BaseSmsLoginInputPhoneLogic) aLambdaS132S0110000_19.l0)._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)) != null)) {
            view_$_findCachedViewById2.requestFocus();
            KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S0110000_19 aLambdaS132S0110000_19) {
        LottieAnimationView lottieAnimationView;
        if (aLambdaS132S0110000_19.z1) {
            EnhanceViewBlock enhanceViewBlock = (EnhanceViewBlock) aLambdaS132S0110000_19.l0;
            ViewGroup viewGroup = enhanceViewBlock.c;
            enhanceViewBlock.getClass();
            GoldBoosterKtxKt.LIZ(new ALambdaS847S0100000_16(viewGroup, 1293));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS132S0110000_19.l0).c, R.id.p9e);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setProgress(0.0f);
            lottieAnimationView.playAnimation();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS132S0110000_19 aLambdaS132S0110000_19) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!aLambdaS132S0110000_19.z1) {
            ((Function0) aLambdaS132S0110000_19.l0).invoke();
            z = false;
        } else {
            AccountProxyService.get().tryInitAccountSDK();
            ((Function0) aLambdaS132S0110000_19.l0).invoke();
            z = true;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(ObjectExtKt.toInt(z), "hit_wait");
        c793650Uy0.LIZIZ(jCurrentTimeMillis2, "duration");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_request_wait_sdk", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountCommonUtils", "com.ss.android.ugc.aweme.account.utils.AccountCommonUtils$waitForAccountSdkInitRunner$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0110000_19(boolean z, EnhanceViewBlock enhanceViewBlock, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = enhanceViewBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0110000_19(boolean z, boolean z2, Function0<? extends Object> function0) {
        super(0);
        this.$t = function0;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0110000_19(boolean z, BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = baseSmsLoginInputPhoneLogic;
    }
}
