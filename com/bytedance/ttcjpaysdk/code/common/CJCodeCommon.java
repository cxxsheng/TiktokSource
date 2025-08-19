package com.bytedance.ttcjpaysdk.code.common;

import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.ttcjpaysdk.code.common.api.IActivityStackAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IAppAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IByteSyncAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IGeckoAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ILoginAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IMainAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IMiniAppAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPermissionAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPluginAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPolarisAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ISchemeAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IStorageAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ui.IUIAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ui.IUIHostAbility;
import com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJCodeCommon implements CJCodeCommonHostService, CJCodeCommonService, CJCodeCommonInnerService {
    public static final CJCodeCommon INSTANCE = new CJCodeCommon();
    public static final Lazy a;
    public static final Lazy b;
    public static final Lazy c;
    public static final Lazy d;
    public static final Lazy e;

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public void addSplashCustomInterceptor() {
        LIZ().addSplashCustomInterceptor();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public void removeSplashCustomInterceptor() {
        LIZ().removeSplashCustomInterceptor();
    }

    public static CJCodeCommonHostService LIZ() {
        return (CJCodeCommonHostService) c.getValue();
    }

    public static CJCodeCommonService LIZIZ() {
        return (CJCodeCommonService) d.getValue();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IActivityStackAbility getActivityStackAbility() {
        return LIZ().getActivityStackAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IAppAbility getAppAbility() {
        return LIZ().getAppAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IByteSyncAbility getByteSyncAbility() {
        return LIZ().getByteSyncAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IGeckoAbility getGeckoAbility() {
        return LIZ().getGeckoAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IMainAbility getMainAbility() {
        return LIZ().getMainAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IMiniAppAbility getMiniAppAbility() {
        return LIZ().getMiniAppAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IPluginAbility getPluginAbility() {
        return LIZ().getPluginAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IPolarisAbility getPolarisAbility() {
        return LIZ().getPolarisAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public ISchemeAbility getSchemeAbility() {
        return LIZ().getSchemeAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IStorageAbility getStorageAbility() {
        return LIZ().getStorageAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public IUIHostAbility getUIAbility() {
        return LIZ().getUIAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public boolean isUserAgreePrivacyPolicy() {
        return LIZ().isUserAgreePrivacyPolicy();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService
    public ILoginAbility loginAbility() {
        return LIZIZ().loginAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService
    public CJCodeNfcService nfcService() {
        return LIZIZ().nfcService();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService
    public IPermissionAbility permissionAbility() {
        return LIZIZ().permissionAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService
    public final boolean stopDeepLinkActivityFinish() {
        return LIZIZ().stopDeepLinkActivityFinish();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService
    public IUIAbility uiAbility() {
        return LIZIZ().uiAbility();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService
    public final void preloadConfigFromAB() {
        AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = AFLambdaS337S0000000_39.get$arr$(299);
        IHostEnvController envController = ((CJHostService) b.getValue()).getEnvController();
        if (envController != null) {
            envController.ensureCJPluginEnvReady("CJCodeCommon", new CJCodeCommon$ensureCJPluginReady$1(aFLambdaS337S0000000_39));
        }
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(212));
        a = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(298));
        b = lazy2;
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(295));
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(297));
        e = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(296));
        ((ALogService) lazy.getValue()).i("CJCodeCommon", "init: ensurePluginReady");
        IHostEnvController envController = ((CJHostService) lazy2.getValue()).getEnvController();
        if (envController != null) {
            envController.ensureCJPluginEnvReady("CJCodeCommon", new CJCodeCommon$ensureCJPluginReady$1(null));
        }
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService
    public final String getReferrer(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((CJCodeCommonInnerService) e.getValue()).getReferrer(activity);
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public void hostShowPrivacyPolicyDialog(Activity activity, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        LIZ().hostShowPrivacyPolicyDialog(activity, dismissListener);
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService
    public final void refreshHomeSideBar(String businessId, String scene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ().refreshHomeSideBar(businessId, scene);
    }
}
