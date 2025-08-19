package com.ss.android.ugc.aweme.compliance.api.services.teenmode;

import X.C1315710kEY;
import X.C1315910kEs;
import X.InterfaceC1277160jEN;
import X.InterfaceC1315350kDy;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class TeenModeServiceProxy implements ITeenModeService {
    public static final TeenModeServiceProxy INSTANCE = new TeenModeServiceProxy();
    public final /* synthetic */ ITeenModeService $$delegate_0 = TeenModeServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void addTeenModeStatusListener(TeenModeStatusListener statusListener, boolean z) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        this.$$delegate_0.addTeenModeStatusListener(statusListener, z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean canShowForceTeensModeOpenedDialog() {
        return this.$$delegate_0.canShowForceTeensModeOpenedDialog();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void clickLppTeenRecommend(FragmentActivity activity, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.clickLppTeenRecommend(activity, j);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void closeTeenModeFromUmbrella(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.closeTeenModeFromUmbrella(activity);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void didUploadAfterGetComplianceSetting(C1315910kEs token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.$$delegate_0.didUploadAfterGetComplianceSetting(token);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void dismissTeenModeGuideDialog() {
        this.$$delegate_0.dismissTeenModeGuideDialog();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void enterParentMode(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_0.enterParentMode(context, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void enterTeenIntroPage(Context context) {
        this.$$delegate_0.enterTeenIntroPage(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void enterTeenModeFromIntroPage(Activity activity, String enterFrom, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_0.enterTeenModeFromIntroPage(activity, enterFrom, function0);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public int getContentFilterFlag() {
        return this.$$delegate_0.getContentFilterFlag();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public String getContentFilterFlagText() {
        return this.$$delegate_0.getContentFilterFlagText();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean getLastContentFilterState() {
        return this.$$delegate_0.getLastContentFilterState();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public int getMinorModeType() {
        return this.$$delegate_0.getMinorModeType();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public String getMinorModeTypeStr() {
        return this.$$delegate_0.getMinorModeTypeStr();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean getNeedOpenTeenMode() {
        return this.$$delegate_0.getNeedOpenTeenMode();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void getPersonalRecommendStatus() {
        this.$$delegate_0.getPersonalRecommendStatus();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public long getServerTime() {
        return this.$$delegate_0.getServerTime();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public Object getTeenAlbumHybridExConfig() {
        return this.$$delegate_0.getTeenAlbumHybridExConfig();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public Class<?> getTeenFamiliarFragmentClzForMPF() {
        return this.$$delegate_0.getTeenFamiliarFragmentClzForMPF();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void getTeenModeSettings(IBDNetworkTagContextProvider provider, Function1<? super TeenModeSettingResp, Unit> function1) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.$$delegate_0.getTeenModeSettings(provider, function1);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean getTeenNewDescEnable() {
        return this.$$delegate_0.getTeenNewDescEnable();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public int getTeenTimeLimit(boolean z) {
        return this.$$delegate_0.getTeenTimeLimit(z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public String getTeenageModeEnterForm() {
        return this.$$delegate_0.getTeenageModeEnterForm();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public int getTeenageModeStatus() {
        return this.$$delegate_0.getTeenageModeStatus();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public Class<? extends Activity> getTeenagerSettingsClass() {
        return this.$$delegate_0.getTeenagerSettingsClass();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public String getTimeLockEnterForm() {
        return this.$$delegate_0.getTimeLockEnterForm();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public int getU14DialogType() {
        return this.$$delegate_0.getU14DialogType();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void goToPasswordCheckPage(Context context, boolean z, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.goToPasswordCheckPage(context, z, i, str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean handleDeepLinkForResult(Uri uri, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.$$delegate_0.handleDeepLinkForResult(uri, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean hasLogTeenLaunch() {
        return this.$$delegate_0.hasLogTeenLaunch();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean hasPassPort() {
        return this.$$delegate_0.hasPassPort();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean hasPhoneNumber() {
        return this.$$delegate_0.hasPhoneNumber();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean hasShowedTeenModeGuideThisLaunch() {
        return this.$$delegate_0.hasShowedTeenModeGuideThisLaunch();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    @Deprecated(message = "使用 isTeenModeON()")
    public boolean isContentFilterOn() {
        return this.$$delegate_0.isContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isDeleteDidUpdate() {
        return this.$$delegate_0.isDeleteDidUpdate();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isEnableShowTeenageTip(int i) {
        return this.$$delegate_0.isEnableShowTeenageTip(i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isForceMinor() {
        return this.$$delegate_0.isForceMinor();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    @Deprecated(message = "使用 isTeenModeON()")
    public boolean isInTeenagerModeNewVersion() {
        return this.$$delegate_0.isInTeenagerModeNewVersion();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isOversea() {
        return this.$$delegate_0.isOversea();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isParentalPlatformContentFilterOn() {
        return this.$$delegate_0.isParentalPlatformContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isRestartToTeenMode() {
        return this.$$delegate_0.isRestartToTeenMode();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isRuleValid() {
        return this.$$delegate_0.isRuleValid();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isSelfContentFilterOn() {
        return this.$$delegate_0.isSelfContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public Pair<Boolean, String> isShowLppTeenRecommend(String enterFrom, Aweme aweme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.$$delegate_0.isShowLppTeenRecommend(enterFrom, aweme);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenContentEpisodeFeedParams(Object obj) {
        return this.$$delegate_0.isTeenContentEpisodeFeedParams(obj);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeDialogShowing() {
        return this.$$delegate_0.isTeenModeDialogShowing();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeON() {
        return this.$$delegate_0.isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeOff() {
        return this.$$delegate_0.isTeenModeOff();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeQuickSwitchEnable() {
        return this.$$delegate_0.isTeenModeQuickSwitchEnable();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeQuickSwitchEnableInTeenMode() {
        return this.$$delegate_0.isTeenModeQuickSwitchEnableInTeenMode();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeShowNotification(JSONObject pushMsgOriginData) {
        Intrinsics.checkNotNullParameter(pushMsgOriginData, "pushMsgOriginData");
        return this.$$delegate_0.isTeenModeShowNotification(pushMsgOriginData);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTeenModeStatusAvailable() {
        return this.$$delegate_0.isTeenModeStatusAvailable();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTerminalTeen() {
        return this.$$delegate_0.isTerminalTeen();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTimeLockOn() {
        return this.$$delegate_0.isTimeLockOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isTimeManagementOn() {
        return this.$$delegate_0.isTimeManagementOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean isU14() {
        return this.$$delegate_0.isU14();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void jumpToTeenMode(Context context, Object thisClazz, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(thisClazz, "thisClazz");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_0.jumpToTeenMode(context, thisClazz, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void mobEnterTeenIntroPage(String str) {
        this.$$delegate_0.mobEnterTeenIntroPage(str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void mobIllegalMainActivityInTeenMode() {
        this.$$delegate_0.mobIllegalMainActivityInTeenMode();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void mobOpenTeenMode(String str) {
        this.$$delegate_0.mobOpenTeenMode(str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void monitorApiResult(String path, int i, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.$$delegate_0.monitorApiResult(path, i, map, map2);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void onAppQuit() {
        this.$$delegate_0.onAppQuit();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void onShowForLppTeenRecommend(FragmentActivity activity, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.onShowForLppTeenRecommend(activity, view);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openAppealActivity(String enterFrom, String type) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        this.$$delegate_0.openAppealActivity(enterFrom, type);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openDeviceTeenPasswordCheck(FragmentActivity activity, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_0.openDeviceTeenPasswordCheck(activity, callback);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openNewUserOutActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.openNewUserOutActivity(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openQuickTeenDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.openQuickTeenDialog(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openSetTimeLockActivity(Context context, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_0.openSetTimeLockActivity(context, i, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openTeenDetailPage(Context context, String enterFrom, C1315710kEY albumInfo, String previousPage, String teenModePartnerValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(teenModePartnerValue, "teenModePartnerValue");
        this.$$delegate_0.openTeenDetailPage(context, enterFrom, albumInfo, previousPage, teenModePartnerValue);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openTeenDetailPage(Context context, String enterFrom, C1315710kEY albumInfo, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        this.$$delegate_0.openTeenDetailPage(context, enterFrom, albumInfo, str, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openTerminalTeenManagerPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.openTerminalTeenManagerPage(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void openU14Appeal(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.openU14Appeal(activity);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean parentalGuardianOffline() {
        return this.$$delegate_0.parentalGuardianOffline();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean parentalPlatformOpened() {
        return this.$$delegate_0.parentalPlatformOpened();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void processComplianceSettings(C1315910kEs token, ComplianceSetting settings) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.$$delegate_0.processComplianceSettings(token, settings);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public LegoInflate provideTeenDialogInflate() {
        return this.$$delegate_0.provideTeenDialogInflate();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public Class<? extends LegoInflate> provideTeenDialogInflateClass() {
        return this.$$delegate_0.provideTeenDialogInflateClass();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public InterfaceC1277160jEN provideTeenModeBackGround() {
        return this.$$delegate_0.provideTeenModeBackGround();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void publicProcessTeenageModeOn(C1315910kEs token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.$$delegate_0.publicProcessTeenageModeOn(token);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void registerComplianceNetWorkObserver() {
        this.$$delegate_0.registerComplianceNetWorkObserver();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void removeTeenModeStatusListener(TeenModeStatusListener statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        this.$$delegate_0.removeTeenModeStatusListener(statusListener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void removeTeenageModeState() {
        this.$$delegate_0.removeTeenageModeState();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void restartApp() {
        this.$$delegate_0.restartApp();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void setFromLogOut(boolean z) {
        this.$$delegate_0.setFromLogOut(z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void setNeedOpenTeenMode(boolean z) {
        this.$$delegate_0.setNeedOpenTeenMode(z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void setTeenModeQuickSwitchEnable(boolean z) {
        this.$$delegate_0.setTeenModeQuickSwitchEnable(z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    @Deprecated(message = "use TeenageModeManagerNew instead")
    public void setTeenModeStatus(int i) {
        this.$$delegate_0.setTeenModeStatus(i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void setTimeLockEnterForm(String str) {
        this.$$delegate_0.setTimeLockEnterForm(str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean shouldJumpToTeenModeDirect() {
        return this.$$delegate_0.shouldJumpToTeenModeDirect();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean shouldShowForceGuardianAuth() {
        return this.$$delegate_0.shouldShowForceGuardianAuth();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean shouldShowTeenModeGuideDialog(ShowTeenDialogFrom showTeenDialogFrom) {
        return this.$$delegate_0.shouldShowTeenModeGuideDialog(showTeenDialogFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean shouldShowTimeLock() {
        return this.$$delegate_0.shouldShowTimeLock();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void showChildrenAgreement(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.showChildrenAgreement(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void showForceGuardianAuth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.showForceGuardianAuth(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void showForceTeensModeOpenedDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.showForceTeensModeOpenedDialog(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void showGuideVerifyDialog(Context context, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.showGuideVerifyDialog(context, onDismissListener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean showLock(InterfaceC1315350kDy<Boolean> interfaceC1315350kDy, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.$$delegate_0.showLock(interfaceC1315350kDy, from);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean showTeenModeGuideDialogWithDismissListener(Context context, String str, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        return this.$$delegate_0.showTeenModeGuideDialogWithDismissListener(context, str, dismissListener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void switchTeenModeWithQuickSwitch(Activity activity, C1315910kEs token, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(token, "token");
        this.$$delegate_0.switchTeenModeWithQuickSwitch(activity, token, z);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public void tryShowU14Dialog(Activity activity, int i, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.$$delegate_0.tryShowU14Dialog(activity, i, dismissListener);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public boolean useLocalTimeZone() {
        return this.$$delegate_0.useLocalTimeZone();
    }
}
