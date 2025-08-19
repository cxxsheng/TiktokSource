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
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface ITeenModeService {
    void addTeenModeStatusListener(TeenModeStatusListener teenModeStatusListener, boolean z);

    boolean canShowForceTeensModeOpenedDialog();

    void clickLppTeenRecommend(FragmentActivity fragmentActivity, long j);

    void closeTeenModeFromUmbrella(Activity activity);

    void didUploadAfterGetComplianceSetting(C1315910kEs c1315910kEs);

    void dismissTeenModeGuideDialog();

    void enterParentMode(Context context, String str);

    void enterTeenIntroPage(Context context);

    void enterTeenModeFromIntroPage(Activity activity, String str, Function0<Unit> function0);

    int getContentFilterFlag();

    String getContentFilterFlagText();

    boolean getLastContentFilterState();

    int getMinorModeType();

    String getMinorModeTypeStr();

    boolean getNeedOpenTeenMode();

    void getPersonalRecommendStatus();

    long getServerTime();

    Object getTeenAlbumHybridExConfig();

    Class<?> getTeenFamiliarFragmentClzForMPF();

    void getTeenModeSettings(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, Function1<? super TeenModeSettingResp, Unit> function1);

    boolean getTeenNewDescEnable();

    int getTeenTimeLimit(boolean z);

    String getTeenageModeEnterForm();

    int getTeenageModeStatus();

    Class<? extends Activity> getTeenagerSettingsClass();

    String getTimeLockEnterForm();

    int getU14DialogType();

    void goToPasswordCheckPage(Context context, boolean z, int i, String str);

    boolean handleDeepLinkForResult(Uri uri, boolean z, boolean z2);

    boolean hasLogTeenLaunch();

    boolean hasPassPort();

    boolean hasPhoneNumber();

    boolean hasShowedTeenModeGuideThisLaunch();

    @Deprecated(message = "使用 isTeenModeON()")
    boolean isContentFilterOn();

    boolean isDeleteDidUpdate();

    boolean isEnableShowTeenageTip(int i);

    boolean isForceMinor();

    @Deprecated(message = "使用 isTeenModeON()")
    boolean isInTeenagerModeNewVersion();

    boolean isOversea();

    boolean isParentalPlatformContentFilterOn();

    boolean isRestartToTeenMode();

    boolean isRuleValid();

    boolean isSelfContentFilterOn();

    Pair<Boolean, String> isShowLppTeenRecommend(String str, Aweme aweme);

    boolean isTeenContentEpisodeFeedParams(Object obj);

    boolean isTeenModeDialogShowing();

    boolean isTeenModeON();

    boolean isTeenModeOff();

    boolean isTeenModeQuickSwitchEnable();

    boolean isTeenModeQuickSwitchEnableInTeenMode();

    boolean isTeenModeShowNotification(JSONObject jSONObject);

    boolean isTeenModeStatusAvailable();

    boolean isTerminalTeen();

    boolean isTimeLockOn();

    boolean isTimeManagementOn();

    boolean isU14();

    void jumpToTeenMode(Context context, Object obj, String str);

    void mobEnterTeenIntroPage(String str);

    void mobIllegalMainActivityInTeenMode();

    void mobOpenTeenMode(String str);

    void monitorApiResult(String str, int i, Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    void onAppQuit();

    void onShowForLppTeenRecommend(FragmentActivity fragmentActivity, View view);

    void openAppealActivity(String str, String str2);

    void openDeviceTeenPasswordCheck(FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> function1);

    void openNewUserOutActivity(Context context);

    void openQuickTeenDialog(Context context);

    void openSetTimeLockActivity(Context context, int i, String str);

    void openTeenDetailPage(Context context, String str, C1315710kEY c1315710kEY, String str2, String str3);

    void openTeenDetailPage(Context context, String str, C1315710kEY c1315710kEY, String str2, String str3, String str4, String str5);

    void openTerminalTeenManagerPage(Context context);

    void openU14Appeal(Activity activity);

    boolean parentalGuardianOffline();

    boolean parentalPlatformOpened();

    void processComplianceSettings(C1315910kEs c1315910kEs, ComplianceSetting complianceSetting);

    LegoInflate provideTeenDialogInflate();

    Class<? extends LegoInflate> provideTeenDialogInflateClass();

    InterfaceC1277160jEN provideTeenModeBackGround();

    void publicProcessTeenageModeOn(C1315910kEs c1315910kEs);

    void registerComplianceNetWorkObserver();

    void removeTeenModeStatusListener(TeenModeStatusListener teenModeStatusListener);

    void removeTeenageModeState();

    void restartApp();

    void setFromLogOut(boolean z);

    void setNeedOpenTeenMode(boolean z);

    void setTeenModeQuickSwitchEnable(boolean z);

    @Deprecated(message = "use TeenageModeManagerNew instead")
    void setTeenModeStatus(int i);

    void setTimeLockEnterForm(String str);

    boolean shouldJumpToTeenModeDirect();

    boolean shouldShowForceGuardianAuth();

    boolean shouldShowTeenModeGuideDialog(ShowTeenDialogFrom showTeenDialogFrom);

    boolean shouldShowTimeLock();

    void showChildrenAgreement(Context context);

    void showForceGuardianAuth(Context context);

    void showForceTeensModeOpenedDialog(Context context);

    void showGuideVerifyDialog(Context context, DialogInterface.OnDismissListener onDismissListener);

    boolean showLock(InterfaceC1315350kDy<Boolean> interfaceC1315350kDy, String str);

    boolean showTeenModeGuideDialogWithDismissListener(Context context, String str, DialogInterface.OnDismissListener onDismissListener);

    void switchTeenModeWithQuickSwitch(Activity activity, C1315910kEs c1315910kEs, boolean z);

    void tryShowU14Dialog(Activity activity, int i, DialogInterface.OnDismissListener onDismissListener);

    boolean useLocalTimeZone();

    /* loaded from: classes19.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void addTeenModeStatusListener$default(ITeenModeService iTeenModeService, TeenModeStatusListener teenModeStatusListener, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iTeenModeService.addTeenModeStatusListener(teenModeStatusListener, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addTeenModeStatusListener");
        }
    }
}
