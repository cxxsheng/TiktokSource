package com.bytedance.bdp.app.miniapp.se.permission;

import X.C1798530wnI;
import X.C1800380wqH;
import X.C1800390wqI;
import X.C602702Go;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.se.permission.PrivacyAgreementActivity;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.PrivacyInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.PrivacyScopeConstant;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UserPrivacyAgreementServiceImpl extends UserPrivacyAgreementService {
    public static final C1800390wqI Companion = new Object() { // from class: X.0wqI
    };
    public Boolean a;
    public boolean isOfficialPrivacyAuthorizeDialogShow;
    public final List<PrivacyAgreementAuthorizeCallback> privacyAuthorizeCallbacks;

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public String getPrivacyAgreementName() {
        String string = ResUtils.getString(R.string.__res_0x7f115b05, getAppContext().getAppInfo().getAppName());
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.micro…ext.appInfo.getAppName())");
        return string;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public Set<Integer> getScopesInPrivacyAgreement() {
        PrivacyInfo privacyInfo;
        Set<Integer> scopes;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo == null || (privacyInfo = metaInfo.privacyInfo) == null || (scopes = privacyInfo.getScopes()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return scopes;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public boolean needAuthorization() {
        AppConfig appConfigCache;
        PrivacyInfo privacyInfo;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo == null || (privacyInfo = metaInfo.privacyInfo) == null || !privacyInfo.getNeedAuthorization()) && ((appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache()) == null || !((Boolean) appConfigCache.LJJIJLIJ.getValue()).booleanValue())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public boolean isUserAuthorize() {
        boolean zAreEqual;
        String version;
        PrivacyInfo privacyInfo;
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        String string = KVUtil.getSharedPreferences(getAppContext().getApplicationContext(), "privacy_contract_version").getString(getAppContext().getAppInfo().getAppId(), "");
        if (string != null && string.length() != 0) {
            MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
            if (metaInfo != null && (privacyInfo = metaInfo.privacyInfo) != null) {
                version = privacyInfo.getVersion();
            } else {
                version = null;
            }
            zAreEqual = Intrinsics.areEqual(string, version);
        } else {
            zAreEqual = false;
        }
        this.a = Boolean.valueOf(zAreEqual);
        return zAreEqual;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void resetUserAuthorize() {
        Boolean bool = Boolean.FALSE;
        this.a = bool;
        KVUtil.getSharedPreferences(getAppContext().getApplicationContext(), "privacy_contract_version").edit().putString(getAppContext().getAppInfo().getAppId(), "").apply();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntime apiRuntime = ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
        C1800380wqH c1800380wqH = new C1800380wqH();
        c1800380wqH.LIZ.put("isAuthorized", bool);
        jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onPrivacyContractAuthorize", new BdpCpApiInvokeParam(c1800380wqH.LIZ)).build());
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void userAuthorize() {
        String version;
        PrivacyInfo privacyInfo;
        if (needAuthorization() && !isUserAuthorize()) {
            Boolean bool = Boolean.TRUE;
            this.a = bool;
            SharedPreferences.Editor editorEdit = KVUtil.getSharedPreferences(getAppContext().getApplicationContext(), "privacy_contract_version").edit();
            String appId = getAppContext().getAppInfo().getAppId();
            MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
            if (metaInfo == null || (privacyInfo = metaInfo.privacyInfo) == null || (version = privacyInfo.getVersion()) == null) {
                version = "";
            }
            editorEdit.putString(appId, version).apply();
            JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntime apiRuntime = ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
            C1800380wqH c1800380wqH = new C1800380wqH();
            c1800380wqH.LIZ.put("isAuthorized", bool);
            jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onPrivacyContractAuthorize", new BdpCpApiInvokeParam(c1800380wqH.LIZ)).build());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPrivacyAgreementServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.privacyAuthorizeCallbacks = new ArrayList();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void tryShowOfficialPrivacyAuthorizeDialog(PrivacyAgreementAuthorizeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (needAuthorization() && !isUserAuthorize()) {
            BdpPool.runOnMain(new ALambdaS560S0200000_35(this, callback, 14));
        } else {
            callback.onGranted();
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public PrivacyScopeAuthorizeStatus checkPrivacyScopesAuthorizeStatus(List<Integer> scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        if (needAuthorization() && (!scopes.isEmpty())) {
            if (getScopesInPrivacyAgreement().containsAll(scopes)) {
                if (isUserAuthorize()) {
                    return PrivacyScopeAuthorizeStatus.ALREADY_AUTHORIZE;
                }
                return PrivacyScopeAuthorizeStatus.NEED_AUTHORIZE;
            }
            return PrivacyScopeAuthorizeStatus.SCOPE_NOT_IN_PRIVACY_AGREEMENT;
        }
        return PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public PrivacyScopeAuthorizeStatus checkPrivacyDouyinOpenScopeAuthorizeStatus(Set<String> scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        if (needAuthorization() && (!scopes.isEmpty())) {
            PrivacyScopeConstant privacyScopeConstant = PrivacyScopeConstant.INSTANCE;
            if (!CollectionsKt___CollectionsKt.intersect(scopes, privacyScopeConstant.getACCOUNT_SCOPES()).isEmpty()) {
                getScopesInPrivacyAgreement().contains(16);
            }
            if (!CollectionsKt___CollectionsKt.intersect(scopes, privacyScopeConstant.getWALLET_SCOPES()).isEmpty()) {
                getScopesInPrivacyAgreement().contains(17);
            }
            if (isUserAuthorize()) {
                return PrivacyScopeAuthorizeStatus.ALREADY_AUTHORIZE;
            }
            return PrivacyScopeAuthorizeStatus.NEED_AUTHORIZE;
        }
        return PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public SpannableStringBuilder createDocketNumberSpan(final BdpAppContext appContext, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        final Activity injectActivity = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity();
        if (injectActivity == null && (injectActivity = appContext.getCurrentActivity()) == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0J7b
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(ResUtils.getColor(R.color.__res_0x7f060439));
                textPaint.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                String strOptString = SettingsDAO.getJSONObject(appContext.getApplicationContext(), Settings.BDP_REGISTRATION_INFO).optString("registration_url", "https://beian.miit.gov.cn/#/Integrated/index");
                Intent intent = new Intent(injectActivity, (Class<?>) PrivacyAgreementActivity.class);
                intent.putExtra("key_url", strOptString);
                intent.putExtra("key_show_title_bar", true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(injectActivity, intent);
                Event.Builder builder = Event.builder("mp_permission_beian_click", appContext, null, null);
                builder.kv("registration_url", strOptString);
                builder.flush();
            }
        }, 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void openAgreementActivity(Activity activity, String str) {
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppbrandConstant.OpenApi.getInst().getPrivacyProtocolPage());
            sb.append(getAppContext().getAppInfo().getAppId());
            str = StringBuilderCache.release(sb);
        }
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) PrivacyAgreementActivity.class);
            intent.putExtra("key_url", str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void weakPrivacyScopeAuthorize(List<Integer> scopes, final PrivacyScopeAuthorizeCallback callback) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = C1798530wnI.LIZ[checkPrivacyScopesAuthorizeStatus(scopes).ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    callback.onFailed(PrivacyScopeAuthorizeCallback.FailType.SCOPE_NOT_IN_PRIVACY_AGREEMENT);
                    return;
                }
                return;
            }
            callback.onSuccess();
            return;
        }
        tryShowOfficialPrivacyAuthorizeDialog(new PrivacyAgreementAuthorizeCallback() { // from class: X.0wqF
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback
            public final void onDenied() {
                callback.onFailed(PrivacyScopeAuthorizeCallback.FailType.USER_DENY_PRIVACY_AGREEMENT);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback
            public final void onGranted() {
                callback.onSuccess();
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public SpannableStringBuilder createUserPrivacyCollectSpan(final BdpAppContext appContext, Map<String, String> map) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        final Activity injectActivity = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity();
        if (injectActivity == null && (injectActivity = appContext.getCurrentActivity()) == null) {
            return null;
        }
        Resources resources = injectActivity.getResources();
        SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) appContext.getService(SuffixMetaServiceInterface.class)).get();
        final IAppInfo appInfo = appContext.getAppInfo();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) C602702Go.LIZ(resources.getString(R.string.__res_0x7f115b01), map));
        if (suffixMetaEntity.privacyConfigured) {
            spannableStringBuilder.append((CharSequence) resources.getString(R.string.__res_0x7f115b04)).append((CharSequence) " ");
            String str = String.format(resources.getString(R.string.__res_0x7f115b05), appInfo.getAppName());
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0J7c
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(ResUtils.getColor(R.color.__res_0x7f060439));
                    textPaint.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(AppbrandConstant.OpenApi.getInst().getPrivacyProtocolPage());
                    sb.append(appInfo.getAppId());
                    String strRelease = StringBuilderCache.release(sb);
                    Intent intent = new Intent(injectActivity, (Class<?>) PrivacyAgreementActivity.class);
                    intent.putExtra("key_url", strRelease);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(injectActivity, intent);
                }
            }, spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) resources.getString(R.string.__res_0x7f115b06));
        }
        spannableStringBuilder.append((CharSequence) C602702Go.LIZ(resources.getString(R.string.__res_0x7f115b02), map)).append((CharSequence) " ");
        String string = resources.getString(R.string.__res_0x7f115a97);
        spannableStringBuilder.append((CharSequence) C602702Go.LIZ(string, map));
        if (appContext instanceof MiniAppContext) {
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0J7M
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    Intent intentLIZ = C0JEF.LIZ(injectActivity, appContext, false);
                    intentLIZ.putExtra("key_direct_url", AppbrandConstant.OpenApi.getInst().getReportCollectPrivacyPage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(injectActivity, intentLIZ);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(ResUtils.getColor(injectActivity, R.color.__res_0x7f0602ab));
                    textPaint.setUnderlineText(false);
                }
            }, spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) C602702Go.LIZ(resources.getString(R.string.__res_0x7f115b03), map));
        return spannableStringBuilder;
    }
}
