package com.tt.miniapp.util;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.phonecall.PhoneCallHelper;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class WebviewSchemaUtil extends ContextService<MiniAppContext> {

    public interface OpenSchemaCallback {
        void onResult(boolean z);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public WebviewSchemaUtil(MiniAppContext miniAppContext) {
        super(miniAppContext);
    }

    public static String getSchema(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return "";
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return "";
        }
        return scheme;
    }

    private void onOtherSchemaActFinish(String str) {
        BdpMiniAppModuleService bdpMiniAppModuleService = (BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class);
        if (bdpMiniAppModuleService == null) {
            return;
        }
        bdpMiniAppModuleService.onWebViewActCommonSchemaFinish(getAppContext(), str);
    }

    public static boolean isDefaultBusinessSchema(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.equals("tel") && !lowerCase.equals("mailto") && !lowerCase.equals("sms")) {
            return false;
        }
        return true;
    }

    private boolean sendMail(String str) {
        try {
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(str));
            intent.setFlags(268435456);
            FragmentActivity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.web48", "senmai2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("WebviewSchemaUtil", e);
            return false;
        }
    }

    public boolean isDefaultSchema(String str) {
        boolean z;
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        boolean zEquals = lowerCase.equals("https");
        if (zEquals) {
            return true;
        }
        if (SettingsDAO.getInt(getAppContext().getApplicationContext(), 0, Settings.BDP_DOMAIN_CHECK_CONFIG, Settings.BdpDomainCheckConfig.CheckSupportWebviewWss) == 1) {
            zEquals = lowerCase.equals("wss");
        }
        AppInfo appInfo = getAppContext().getAppInfo();
        Set<String> apiWhiteList = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getApiWhiteList();
        if (apiWhiteList != null && apiWhiteList.contains("webview_error")) {
            z = true;
        } else {
            z = false;
        }
        if (appInfo.isLocalTest() && !appInfo.isAudit() && ((MiniProgramAppService) getAppContext().getService(MiniProgramAppService.class)).getIdeConfig().getSkipDomainCheck()) {
            z2 = true;
        }
        if (z || z2) {
            return zEquals | lowerCase.equals("http");
        }
        return zEquals;
    }

    private void makePhoneCall(final String str, final OpenSchemaCallback openSchemaCallback) {
        ((UserPrivacyAgreementService) getAppContext().getService(UserPrivacyAgreementService.class)).weakPrivacyScopeAuthorize(Collections.singletonList(3), new PrivacyScopeAuthorizeCallback() { // from class: com.tt.miniapp.util.WebviewSchemaUtil.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
            public void onSuccess() {
                String strReplace = str.replace("tel:", "");
                if (TextUtils.isEmpty(strReplace)) {
                    openSchemaCallback.onResult(false);
                } else {
                    PhoneCallHelper.makePhoneCall(WebviewSchemaUtil.this.getAppContext(), strReplace, true, new ExtendOperateListener<ICallManager.CallPhoneError>() { // from class: com.tt.miniapp.util.WebviewSchemaUtil.1.1
                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public void onSuccess() {
                            openSchemaCallback.onResult(true);
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public void onCommonError(ExtendOperateResult<ICallManager.CallPhoneError> extendOperateResult) {
                            openSchemaCallback.onResult(false);
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                            onBusinessError((ICallManager.CallPhoneError) r1, (ExtendOperateResult<ICallManager.CallPhoneError>) extendOperateResult);
                        }

                        public void onBusinessError(ICallManager.CallPhoneError callPhoneError, ExtendOperateResult<ICallManager.CallPhoneError> extendOperateResult) {
                            openSchemaCallback.onResult(false);
                        }
                    });
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback
            public void onFailed(PrivacyScopeAuthorizeCallback.FailType failType) {
                openSchemaCallback.onResult(false);
            }
        });
    }

    private void actOtherSchema(String str, final OpenSchemaCallback openSchemaCallback) {
        try {
            ((RouterService) getAppContext().getService(RouterService.class)).openSchema(new RouterService.OpenSchemaEntity(Uri.parse(str), false, false), new ExtendOperateListener<OpenSchemaError>() { // from class: com.tt.miniapp.util.WebviewSchemaUtil.2
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onSuccess() {
                    openSchemaCallback.onResult(true);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onCommonError(ExtendOperateResult<OpenSchemaError> extendOperateResult) {
                    BdpLogger.e("WebviewSchemaUtil", "actOtherSchema onCommonError: ", extendOperateResult.getFailureDescription());
                    openSchemaCallback.onResult(false);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                    onBusinessError((OpenSchemaError) r1, (ExtendOperateResult<OpenSchemaError>) extendOperateResult);
                }

                public void onBusinessError(OpenSchemaError openSchemaError, ExtendOperateResult<OpenSchemaError> extendOperateResult) {
                    BdpLogger.e("WebviewSchemaUtil", "actOtherSchema onBusinessError: ", extendOperateResult.getFailureDescription());
                    openSchemaCallback.onResult(false);
                }
            });
            onOtherSchemaActFinish(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.web48", "act1otsc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("WebviewSchemaUtil", e);
            openSchemaCallback.onResult(false);
        }
    }

    public boolean isWhiteList(String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebviewSchemaUtil", "isWhiteList =  url ", str2);
        }
        if (isDefaultBusinessSchema(str2)) {
            return true;
        }
        Map<String, List<String>> domainMap = ((DomainService) getAppContext().getService(DomainService.class)).getDomainMap();
        if (domainMap != null && !domainMap.isEmpty() && domainMap.containsKey(str) && domainMap.get(str) != null && domainMap.get(str).contains(str2)) {
            return true;
        }
        return false;
    }

    public void openSchema(String str, String str2, OpenSchemaCallback openSchemaCallback) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (lowerCase.startsWith("tel")) {
            makePhoneCall(str2, openSchemaCallback);
        } else if (lowerCase.startsWith("mailto")) {
            openSchemaCallback.onResult(sendMail(str2));
        } else {
            actOtherSchema(str2, openSchemaCallback);
        }
    }
}
