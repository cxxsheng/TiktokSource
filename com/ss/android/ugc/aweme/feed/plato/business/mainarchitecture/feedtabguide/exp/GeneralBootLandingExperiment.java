package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp;

import X.C1275550jBm;
import X.C1BSE;
import X.C1BSH;
import X.C260580A2z;
import X.C319730CYm;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

@NoCache
@ABKey("hp_landing_config")
/* loaded from: classes44.dex */
public final class GeneralBootLandingExperiment {

    @Group(isDefault = true, value = "默认不使用新框架")
    public static final C319730CYm LIZ;
    public static C319730CYm LIZIZ;
    public static final Lazy LIZJ;

    public static C319730CYm LIZ() {
        C319730CYm c319730CYm = LIZIZ;
        if (c319730CYm == null) {
            return (C319730CYm) LIZJ.getValue();
        }
        return c319730CYm;
    }

    static {
        GeneralBootLandingExperiment generalBootLandingExperiment = new GeneralBootLandingExperiment();
        LIZ = new C319730CYm(Boolean.FALSE, null);
        EventBusWrapper.register(generalBootLandingExperiment);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(168));
    }

    public static boolean LIZIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null || curUserId.length() == 0) {
            C1BSE.LIZ("GeneralBootLandingExperiment", "isEnableNewGeneralLanding uid is null or empty");
        }
        Boolean boolLIZ = LIZ().LIZ();
        if (boolLIZ == null) {
            return false;
        }
        return boolLIZ.booleanValue();
    }

    @Subscribe
    public final void onABRequestReturnEvent(C1275550jBm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BSH c1bsh = C1BSH.LIZIZ;
        c1bsh.LIZLLL("GeneralBootLandingExperiment", "onABRequestReturnEvent start");
        ABManager aBManager = ABManager.getInstance();
        C319730CYm c319730CYm = LIZ;
        C319730CYm c319730CYm2 = (C319730CYm) aBManager.getValueSafely(false, "hp_landing_config", 31744, C319730CYm.class, c319730CYm);
        if (c319730CYm2 != null) {
            c319730CYm = c319730CYm2;
        }
        if (c319730CYm.hashCode() == LIZ().hashCode()) {
            c1bsh.LIZLLL("GeneralBootLandingExperiment", "onABRequestReturnEvent newConfig not change");
            return;
        }
        LIZIZ = c319730CYm;
        C1BSE.LIZ("GeneralBootLandingPitayaManager", "notifyLandingConfigChanged");
        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask("cold_launch_landing_strategy", new PTYTaskData(FormatExtensionKtKt.toJSONObject(new C260580A2z("hp_notify_landing_config_changed"))), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.main.landing.newgenerallanding.GeneralBootLandingPitayaManager$notifyLandingConfigChanged$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                C1BSE.LIZ("GeneralBootLandingPitayaManager", "notifyLandingConfigChanged onResult");
            }
        });
    }
}
