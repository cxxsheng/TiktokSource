package kotlin.jvm.internal;

import X.C0UU6;
import X.C0UU7;
import X.C0VGH;
import X.C0VGI;
import X.C0VGK;
import X.C0VGM;
import X.C0VJV;
import X.C0VUT;
import X.C19391710n2;
import X.C2397761Imx;
import X.C800140VKf;
import X.C800460VLl;
import X.C801730VQi;
import X.C820840W1v;
import X.C821320W3r;
import X.C821330W3s;
import X.C855730Xaq;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.account.share.data.write.SecShareDataWriteManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.business.ui.KeyboardAction;
import com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction;
import com.ss.android.ugc.aweme.account.shared.ChainLoginSettings;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriter;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.setting.privacy.browserecord.BrowseRecordSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.profilevisitor.ProfileVisitorSettingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS29S0010000_19 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0010000_19(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put("bst_is_force_upload", aLambdaS29S0010000_19.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(aLambdaS29S0010000_19.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0VGK state = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGK.LIZ(state, null, aLambdaS29S0010000_19.z0, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        boolean z;
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS29S0010000_19.z0 && HadesEmojiResManager.LIZJ.contains(it.getKey())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0UU7 setState = (C0UU7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS29S0010000_19.z0;
        setState.getClass();
        return new C0UU7(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0UU6 setState = (C0UU6) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS29S0010000_19.z0;
        setState.getClass();
        return new C0UU6(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            EventBusWrapper.postUseMainThread(new C820840W1v(aLambdaS29S0010000_19.z0 ? 1 : 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        ALog.i("PrivacyNotFriendsSwitchDialogShower", "open success");
        C19391710n2.LIZIZ.LJII();
        C855730Xaq.LIZJ.LIZLLL(ObjectExtKt.toInt(aLambdaS29S0010000_19.z0), "not_mate_can_see");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        BaseResponse rsp = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        C2397761Imx.LIZIZ.setIMOfflinePushValue(aLambdaS29S0010000_19.z0);
        CrashlyticsWrapper.log("IMOfflinePushShowDetailAb", rsp.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0VGK state = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGK.LIZ(state, null, aLambdaS29S0010000_19.z0, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        ALog.i("PrivacyNotFriendShowStoryItemAction", "open success");
        C855730Xaq.LIZJ.LIZLLL(ObjectExtKt.toInt(aLambdaS29S0010000_19.z0), "not_mate_can_see");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0VGK state = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGK.LIZ(state, null, aLambdaS29S0010000_19.z0, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        KeyboardAction keyboardAction;
        C0VGH state = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = aLambdaS29S0010000_19.z0;
        if (z) {
            keyboardAction = KeyboardAction.SHOW;
        } else {
            keyboardAction = KeyboardAction.NONE;
        }
        return C0VGH.LIZ(state, null, z, 0, keyboardAction, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0VJV it = (C0VJV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VJV.LIZ(it, null, null, null, null, null, null, Boolean.valueOf(aLambdaS29S0010000_19.z0), null, 191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        OverseasKeyboardAction overseasKeyboardAction;
        C0VGK state = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = aLambdaS29S0010000_19.z0;
        if (z) {
            overseasKeyboardAction = OverseasKeyboardAction.SHOW;
        } else {
            overseasKeyboardAction = OverseasKeyboardAction.NONE;
        }
        return C0VGK.LIZ(state, null, z, overseasKeyboardAction, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        KeyboardAction keyboardAction;
        C0VGI state = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = aLambdaS29S0010000_19.z0;
        if (z) {
            keyboardAction = KeyboardAction.SHOW;
        } else {
            keyboardAction = KeyboardAction.NONE;
        }
        return C0VGI.LIZ(state, false, null, z, keyboardAction, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0VGI state = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGI.LIZ(state, false, null, aLambdaS29S0010000_19.z0, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C0VGM state = (C0VGM) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = aLambdaS29S0010000_19.z0;
        String smsCode = state.LIZ;
        state.getClass();
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        return new C0VGM(smsCode, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        boolean z = aLambdaS29S0010000_19.z0;
        if (z != -1) {
            BrowseRecordSettingManager.LIZJ().storeInt("agree_video_store_view", z ? 1 : 0);
        }
        if (BrowseRecordSettingManager.LIZLLL() == 0) {
            BrowseRecordSettingManager.LIZJ().storeBoolean("has_switch_off", true);
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_change_result", 1, "agree_video_store_view");
        c821320W3r.LIZLLL = BrowseRecordSettingManager.LIZLLL();
        privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        C800140VKf c800140VKf;
        C0VUT it = (C0VUT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C800460VLl.LJI()) {
            C0VUT.h.LJIIJ();
            SecShareDataWriteManager.LIZLLL(SecShareDataWriteManager.LJFF, AppContextManager.INSTANCE.getApplicationContext(), "");
        } else if (!aLambdaS29S0010000_19.z0 && ((c800140VKf = (C800140VKf) ChainLoginSettings.LIZIZ.getValue()) == null || c800140VKf.LIZLLL() == 2)) {
            it.LIZIZ(C800460VLl.LIZJ().getNickname());
            AccountWriter.LIZLLL(new C801730VQi(2, null, AFLambdaS417S0000000_4.get$arr$(43), 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS29S0010000_19 aLambdaS29S0010000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeHomepageVisitorSettingTo doOnNext() ");
        sb.append(aLambdaS29S0010000_19.z0);
        CrashlyticsWrapper.logExcludePoorDevice(6, "ProfileVisitor", StringBuilderCache.release(sb));
        ProfileVisitorSettingManager.LIZJ().storeInt("profile_visitor_permission", aLambdaS29S0010000_19.z0 ? 1 : 0);
        ProfileVisitorSettingManager.LIZJ().storeBoolean("has_init", true);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_change_result", 1, "profile_visitor_permission");
        c821320W3r.LIZLLL = ProfileVisitorSettingManager.LIZJ().getInt("profile_visitor_permission", 0);
        privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
        return Unit.INSTANCE;
    }
}
