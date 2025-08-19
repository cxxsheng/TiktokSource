package com.ss.android.ugc.aweme.compliance.api.services.businesses;

import X.C0L19;
import X.C1270770j44;
import X.C18BI;
import X.C18NZ;
import X.C352701Ik;
import X.C833860Wgf;
import X.InterfaceC21315518Na;
import X.InterfaceC455590Hn0;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes40.dex */
public interface IComplianceBusinessService {
    void addAudioModeChangedListener(AudioManager audioManager, C18BI c18bi);

    void addPersonalRecommendStatusListener(C18NZ c18nz);

    void addTeenPersonalRecommendStatusListener(InterfaceC21315518Na interfaceC21315518Na);

    InterfaceC455590Hn0 appListPermissionManager();

    String basicFuncMainActivityClassName();

    Observable<Boolean> changePersonalRecommendStatusObservable(boolean z, IBDNetworkTagContextProvider iBDNetworkTagContextProvider);

    void checkTeenPersonalRecommendStatus(boolean z);

    C0L19 createRequestPermissionPopup(Activity activity);

    boolean enableEzPermissionForMain();

    boolean enableGuestModeEntry();

    boolean enableMainLocationRequestHint();

    void exitGuestMode();

    void forbiddenKeepAlive(Context context);

    C833860Wgf getAppListCollectSetting();

    String getBasicServiceProtocol();

    String getCurrentJsbUrl();

    Map<String, String> getForbiddenServices();

    String getOpenSourceProtocol();

    String getPermissionList();

    String getPersonalMessageList();

    String getPrivacyPolicyBriefProtocol();

    String getPrivacyPolicyProtocol();

    C352701Ik getReadPhoneStateSetting();

    C1270770j44 getScenePermissionPreloadSetting();

    List<String> getSettingBlackList();

    List<String> getSettingWhiteList(int i);

    String getThirdPartyList();

    String getUserAgreementProtocol();

    void increaseCallImeiCount();

    boolean isForbiddenKeepAlive(int i);

    boolean isGuestMode();

    boolean isNeedHookService(String str);

    boolean isPersonalRecommendEntranceEnabled();

    boolean isPersonalRecommendOn();

    boolean isReadCalendarForbidden();

    boolean isSelfInfoSettingEntranceTransfer();

    boolean isTeenNotLoginPersonalRecommendEntranceEnable();

    boolean isTeenVoteProtector();

    boolean isTimonInitOpt();

    boolean openAppLogInBasicMode();

    void openGuestMode();

    void openGuestMode(String str);

    void openPersonalRecommendSettingPage(Activity activity);

    void openTeenNotLoginPersonalRecommendSettingUrl(Activity activity);

    String personalRecommendSettingTitle();

    void postBasicFuncToPrivacySetting(boolean z, IBDNetworkTagContextProvider iBDNetworkTagContextProvider);

    IJavaMethod provideGetGuestModeMethod(IESJsBridge iESJsBridge);

    IJavaMethod provideSetGuestModeMethod(IESJsBridge iESJsBridge);

    LegoTask provideSyncPrivacySettingTask();

    void registerJSBridge(DMTJsBridge dMTJsBridge);

    void removeOnModeChangedListener(AudioManager audioManager, C18BI c18bi);

    void removePersonalRecommendStatusListener(C18NZ c18nz);

    void removeTeenPersonalRecommendStatusListener(InterfaceC21315518Na interfaceC21315518Na);

    void reportApiEvent(Map<String, Object> map);

    void restartApp();

    void restartAppForPreinstall();

    String selfInfoSettingTitle();

    String selfInfoSettingUrl();

    void setCurrentJsbUrl(String str, String str2, String str3);

    void setIgnoreActivityOrFragment(Set<String> set);

    void setInterestedJSBs(Set<String> set);

    void showExitGuestModeDialog(Context context);

    String teenNotLoginPersonalRecommendSettingTitle();
}
