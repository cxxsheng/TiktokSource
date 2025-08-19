package kotlin.jvm.internal;

import X.C20641115j4;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.quick.presenter.poi.FeedTradeInnerCardPresenter;
import com.ss.android.ugc.aweme.setting.ui.csr.EyeProtectionSettingActivity;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public class ALambdaS153S0110000_42 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS153S0110000_42 aLambdaS153S0110000_42) {
        if (aLambdaS153S0110000_42.z1) {
            FeedTradeInnerCardPresenter feedTradeInnerCardPresenter = (FeedTradeInnerCardPresenter) aLambdaS153S0110000_42.l0;
            feedTradeInnerCardPresenter.getQuery().LJJ(new ALambdaS873S0100000_42(feedTradeInnerCardPresenter, 208));
        } else {
            ConstraintLayout constraintLayout = ((FeedTradeInnerCardPresenter) aLambdaS153S0110000_42.l0).s;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poiLynxContainer");
                constraintLayout = null;
            }
            constraintLayout.setAlpha(0.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS153S0110000_42 aLambdaS153S0110000_42) {
        if (aLambdaS153S0110000_42.z1) {
            EyeProtectionSettingActivity eyeProtectionSettingActivity = (EyeProtectionSettingActivity) aLambdaS153S0110000_42.l0;
            ViewExtensionsKt.LJIIIIZZ(eyeProtectionSettingActivity.h4());
            ColorEffectManager colorEffectManagerD4 = eyeProtectionSettingActivity.d4();
            ColorEffectType colorEffectType = ColorEffectType.EFFECT_EYE_PROTECTION;
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(eyeProtectionSettingActivity, 541);
            ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(eyeProtectionSettingActivity, 249);
            colorEffectManagerD4.getClass();
            ColorEffectManager.LIZLLL(colorEffectType, 0, aLambdaS873S0100000_42, aLambdaS871S0100000_40);
        } else {
            EyeProtectionSettingActivity eyeProtectionSettingActivity2 = (EyeProtectionSettingActivity) aLambdaS153S0110000_42.l0;
            ViewExtensionsKt.LJIIIIZZ(eyeProtectionSettingActivity2.h4());
            ColorEffectManager colorEffectManagerD42 = eyeProtectionSettingActivity2.d4();
            ColorEffectType colorEffectType2 = ColorEffectType.EFFECT_EYE_PROTECTION;
            int i = eyeProtectionSettingActivity2.k;
            ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(eyeProtectionSettingActivity2, 542);
            ALambdaS871S0100000_40 aLambdaS871S0100000_402 = new ALambdaS871S0100000_40(eyeProtectionSettingActivity2, 250);
            colorEffectManagerD42.getClass();
            ColorEffectManager.LIZLLL(colorEffectType2, i, aLambdaS873S0100000_422, aLambdaS871S0100000_402);
        }
        boolean z = aLambdaS153S0110000_42.z1;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("eye_care_mode_status_confirmed", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "eye_care_mode_settings_page"), TuplesKt.to("status", C20641115j4.LIZIZ(z)), TuplesKt.to("to_status", C20641115j4.LIZIZ(!z))), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onConfirmOpenEyeProtectMode", "(ZZ)V", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0110000_42(boolean z, EyeProtectionSettingActivity eyeProtectionSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = eyeProtectionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0110000_42(boolean z, FeedTradeInnerCardPresenter feedTradeInnerCardPresenter, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = feedTradeInnerCardPresenter;
    }
}
