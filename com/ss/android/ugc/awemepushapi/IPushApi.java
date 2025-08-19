package com.ss.android.ugc.awemepushapi;

import X.C15G0;
import X.C15GR;
import X.C454030HkU;
import X.InterfaceC1252720iax;
import X.InterfaceC20525015Cz;
import X.InterfaceC20532515Fw;
import X.InterfaceC447470HZu;
import X.InterfaceC452190HhW;
import X.InterfaceC453980HkP;
import X.InterfaceC453990HkQ;
import X.InterfaceC547490LSm;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IPushApi {
    void addAutoSyncAccount(Context context);

    boolean applyRedBadgeCount(Context context, int i, RedBadgeScene redBadgeScene);

    void callbackPushClickForColdBoot(boolean z, Context context);

    void clearMiPushNotification(Context context, int i);

    void clearPushCache();

    void enterHomePageTab(boolean z);

    int getBadgeNumberWhenAppLaunch(Context context);

    C454030HkU getDislikeBarData();

    long getLastEnterForegroundTimestamp();

    String getLatestPushBody();

    List<String> getPushActivityClassNameList();

    InterfaceC1252720iax getPushBizLaunchModeInfoGetter();

    Uri getPushUrlMI(Context context, Intent intent, boolean z);

    Uri getPushUrlVIVO(Context context, Intent intent, boolean z);

    Activity getValidTopActivity();

    void init(Context context, InterfaceC447470HZu interfaceC447470HZu);

    void initAliveMonitor(Context context);

    void initImmediately(Context context, InterfaceC447470HZu interfaceC447470HZu);

    void initMessageDepend();

    void initNotificationChannel();

    void initOnApplication(Context context);

    void initOnApplicationDelay();

    void initPushAccountService(boolean z);

    boolean isPitayaReady();

    @Deprecated(message = "It's always return false")
    boolean isSswoAct(Activity activity);

    DuxPopupNotice makeDefaultPushBottomNotice(FragmentActivity fragmentActivity, IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr);

    DialogFragment makeDefaultPushPermissionGuideDialog(IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr);

    DialogFragment makeDefaultPushPermissionGuideDialog(String str, PushGuideMessage pushGuideMessage);

    DialogFragment makeSystemLikeGuideDialog(IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr);

    void mockSendNotification(Context context, String str);

    void notifyOnDeeplink(boolean z, Context context, Intent intent, Uri uri);

    void notifyOnLocationChanged(Context context, String str);

    void onRequestPermissionResult(int i, String[] strArr, int[] iArr);

    void openSystemNotificationSettings(String str, IPushPermissionRequestCallback iPushPermissionRequestCallback);

    boolean openSystemNotificationSettingsByPushSdk(String str);

    boolean pushLegalityCheckResult(boolean z, Intent intent, Uri uri);

    void registerPitayaPushPermissionGuideTriggerListener(PermissionScene permissionScene, IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy);

    void registerPushCustomActionListener(String str, InterfaceC547490LSm interfaceC547490LSm);

    void registerSignalBizExtraInfoProvider(InterfaceC453980HkP interfaceC453980HkP);

    List<Class<? extends XCoreBridgeMethod>> registerUgPushXBridge();

    void registerUserQuitActionChecker(InterfaceC452190HhW interfaceC452190HhW);

    void removePushDislikeBarData();

    void removeRedBadge(Context context);

    void reportDialogShowFailedEvent(String str, IPushPermissionGuideData iPushPermissionGuideData, String str2);

    void reportVoipClickTrack(Context context, Long l, String str, String str2, Long l2);

    boolean requestPushPermission(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback);

    boolean requestPushPermissionV2(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback);

    void saveLatestPushBody(Intent intent);

    void sendEventToPushServer(List<PullNoticeEvent> list, Map<String, String> map);

    void sendFollowPageEvent(String str);

    void setAutoDisappear(int i);

    void startMediaPushGuide(Activity activity);

    void startPushProcess(Context context);

    void triggerPushByWidgetUpdate(Context context);

    void tryLoadPushPermissionGuideData(PermissionScene permissionScene, PermissionType permissionType, IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy, JSONObject jSONObject);

    void tryLoadPushPermissionGuideDialog(PermissionScene permissionScene, PermissionType permissionType, InterfaceC20525015Cz interfaceC20525015Cz, JSONObject jSONObject);

    void tryLoadSubscribeGuideDialog(C15G0 c15g0, InterfaceC20532515Fw interfaceC20532515Fw);

    void tryOpenNotificationPermission(IPushPermissionGuideData iPushPermissionGuideData, String str, String str2, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback);

    void tryOpenNotificationPermission(String str, String str2, String str3, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback);

    void tryOpenNotificationPermission(String str, Map<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback);

    boolean tryShowPushPermissionNoticeBar(Activity activity, String str, String str2, long j, Runnable runnable, Function1<? super Boolean, Unit> function1);

    void tryShowSystemGuide(InterfaceC453990HkQ interfaceC453990HkQ, IPushPermissionGuideData iPushPermissionGuideData);

    void trySupplyIntentData(Intent intent);

    void tryUnzipPushBody(boolean z, Intent intent, Context context);

    void unRegisterPushCustomActionListener(String str);

    void unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene permissionScene);

    void unregisterSignalBizExtraInfoProvider(InterfaceC453980HkP interfaceC453980HkP);

    void unregisterUserExitsValidityChecker(InterfaceC452190HhW interfaceC452190HhW);
}
