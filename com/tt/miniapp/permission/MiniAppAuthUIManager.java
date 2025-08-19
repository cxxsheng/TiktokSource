package com.tt.miniapp.permission;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AuthorizeDescription;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MiniAppAuthUIManager extends BaseAuthUIManager {
    public static final Companion Companion = new Companion();
    public static final List<String> DEFAULT_PHONE_NUMBER_WHITE_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tt239c5521bca3969101", "tt1cad6a1083926dfe01", "tt045972e49b673a4501", "tt424434f9dd7ab94401", "ttd198a7254ea7d90601", "tt9d53ebee026c863301", "ttd0cca6714ff5640e01", "ttd440a2fd4b7e248801", "tt396d4fd0a65382ed01", "tt67381185f812bfaa", "tt29bc5f01b682060d01", "ttf03d86806f033b7401", "ttafe2d95f30dd854501", "tte9b09f0d768ffc5d01", "tt72d6046bedeca214", "tt9f20e99d001eac3401", "tt77c6017be8fa9f7501", "tt5f7629cbc049095d01", "ttaa77dcca355df169", "tt4e6138dcd14bc0aa", "tt7092062fefad167101", "tt7ead0810e19f5d3501", "tt63c3157efcffe1a601"});
    public Boolean shouldHidePhoneNumberAgreement;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager
    public AuthorizeDescription getAuthorizeDescription() {
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null) {
            return appConfigCache.getAuthorizeDescription();
        }
        return null;
    }

    private final boolean shouldHidePhoneNumberAgreementCheck() {
        boolean z;
        Boolean bool = this.shouldHidePhoneNumberAgreement;
        if (bool != null) {
            return bool.booleanValue();
        }
        List<String> listString = SettingsDAO.getListString(getAppContext().getApplicationContext(), Settings.BDP_AUTH_PRIVACY_WHITE_LIST, Settings.BdpAuthPrivacyWhiteList.PHONE_NUMBER_WHITE_LIST);
        if (listString.isEmpty()) {
            listString = DEFAULT_PHONE_NUMBER_WHITE_LIST;
        }
        boolean zContains = listString.contains(getAppContext().getAppInfo().getAppId());
        if (!Intrinsics.areEqual(((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId(), "1128")) {
            this.shouldHidePhoneNumberAgreement = Boolean.valueOf(zContains);
            return zContains;
        }
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_auth_privacy_ab_config");
        if (settingJson != null && settingJson.optInt("type") != 1) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInWhiteList: ");
        sb.append(zContains);
        sb.append(", hitExperiment: ");
        sb.append(z);
        BdpLogger.d("MiniAppAuthUIManager", StringBuilderCache.release(sb));
        boolean z2 = zContains & z;
        this.shouldHidePhoneNumberAgreement = Boolean.valueOf(z2);
        return z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAuthUIManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void showAuthDialog(Activity activity, AuthViewProperty property, AppAuthResultListener callback) {
        BdpPermission bdpPermission;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullExpressionValue(property.permissionInfo, "property.permissionInfo");
        if ((!r1.isEmpty()) && (bdpPermission = property.permissionInfo.get(0).bdpPermission) != null) {
            PageTimeline pageTimeline = (PageTimeline) getAppContext().getService(PageTimeline.class);
            pageTimeline.firstPopup(bdpPermission.getNameId(), pageTimeline.getCurRouteId());
        }
        super.showAuthDialog(activity, property, callback);
    }

    @Override // com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewProperty createAuthViewProperty(int i, List<? extends PermissionInfoEntity> permissionInfoList, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus) {
        Intrinsics.checkNotNullParameter(permissionInfoList, "permissionInfoList");
        Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).recordDialogShow(new PerfDataPacker.DialogShowEntity("authorize"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authViewType = ");
        sb.append(i);
        sb.append(",permissionInfoList = ");
        sb.append(permissionInfoList);
        sb.append(",permissionId = ");
        sb.append(num);
        BdpLogger.i("DialogShowEntity TYPE_AUTH", StringBuilderCache.release(sb));
        AuthViewProperty authViewPropertyCreateAuthViewProperty = super.createAuthViewProperty(i, permissionInfoList, num, privacyScopeAuthorizeStatus);
        if (authViewPropertyCreateAuthViewProperty != null) {
            if (i == 2) {
                if (shouldHidePhoneNumberAgreementCheck()) {
                    authViewPropertyCreateAuthViewProperty.showAgreementCheckbox = false;
                }
            } else if (i == 4) {
                authViewPropertyCreateAuthViewProperty.authSubTitleText = getAppContext().getApplicationContext().getString(R.string.__res_0x7f110c68);
            }
            if (privacyScopeAuthorizeStatus == PrivacyScopeAuthorizeStatus.NEED_AUTHORIZE) {
                authViewPropertyCreateAuthViewProperty.showAgreementCheckbox = true;
                authViewPropertyCreateAuthViewProperty.remindCheck = true;
            } else if (privacyScopeAuthorizeStatus == PrivacyScopeAuthorizeStatus.ALREADY_AUTHORIZE) {
                authViewPropertyCreateAuthViewProperty.showAgreementCheckbox = false;
                return authViewPropertyCreateAuthViewProperty;
            }
            return authViewPropertyCreateAuthViewProperty;
        }
        return null;
    }
}
