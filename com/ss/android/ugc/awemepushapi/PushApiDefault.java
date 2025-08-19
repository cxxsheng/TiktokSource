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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushApiDefault implements IPushApi {
    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void addAutoSyncAccount(Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean applyRedBadgeCount(Context context, int i, RedBadgeScene redbadgeScene) {
        Intrinsics.checkNotNullParameter(redbadgeScene, "redbadgeScene");
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void callbackPushClickForColdBoot(boolean z, Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void clearMiPushNotification(Context context, int i) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void clearPushCache() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void enterHomePageTab(boolean z) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public int getBadgeNumberWhenAppLaunch(Context context) {
        return -1;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public long getLastEnterForegroundTimestamp() {
        return 0L;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public String getLatestPushBody() {
        return "";
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public InterfaceC1252720iax getPushBizLaunchModeInfoGetter() {
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public Uri getPushUrlMI(Context context, Intent intent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public Uri getPushUrlVIVO(Context context, Intent intent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public Activity getValidTopActivity() {
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void init(Context context, InterfaceC447470HZu interfaceC447470HZu) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initAliveMonitor(Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initImmediately(Context context, InterfaceC447470HZu interfaceC447470HZu) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initMessageDepend() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initNotificationChannel() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initOnApplication(Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initOnApplicationDelay() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initPushAccountService(boolean z) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean isPitayaReady() {
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean isSswoAct(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DuxPopupNotice makeDefaultPushBottomNotice(FragmentActivity activity, IPushPermissionGuideData pushPermissionGuideData, C15GR c15gr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DialogFragment makeDefaultPushPermissionGuideDialog(IPushPermissionGuideData pushPermissionGuideData, C15GR c15gr) {
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DialogFragment makeDefaultPushPermissionGuideDialog(String pushGuideParamsStr, PushGuideMessage pushGuideMessage) {
        Intrinsics.checkNotNullParameter(pushGuideParamsStr, "pushGuideParamsStr");
        Intrinsics.checkNotNullParameter(pushGuideMessage, "pushGuideMessage");
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DialogFragment makeSystemLikeGuideDialog(IPushPermissionGuideData pushPermissionGuideData, C15GR c15gr) {
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void mockSendNotification(Context context, String str) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void notifyOnDeeplink(boolean z, Context context, Intent intent, Uri uri) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void notifyOnLocationChanged(Context context, String str) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void onRequestPermissionResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void openSystemNotificationSettings(String scenes, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean openSystemNotificationSettingsByPushSdk(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean pushLegalityCheckResult(boolean z, Intent intent, Uri uri) {
        return true;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerPitayaPushPermissionGuideTriggerListener(PermissionScene permissionScene, IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerPushCustomActionListener(String msgType, InterfaceC547490LSm listener) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerSignalBizExtraInfoProvider(InterfaceC453980HkP businessExtraInfoProviderQuitSignal) {
        Intrinsics.checkNotNullParameter(businessExtraInfoProviderQuitSignal, "businessExtraInfoProviderQuitSignal");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerUserQuitActionChecker(InterfaceC452190HhW interfaceC452190HhW) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void removePushDislikeBarData() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void removeRedBadge(Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void reportDialogShowFailedEvent(String enterFrom, IPushPermissionGuideData pushPermissionGuideData, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void reportVoipClickTrack(Context context, Long l, String str, String str2, Long l2) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean requestPushPermission(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean requestPushPermissionV2(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void saveLatestPushBody(Intent intent) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void sendEventToPushServer(List<PullNoticeEvent> events, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(events, "events");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void sendFollowPageEvent(String str) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void setAutoDisappear(int i) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void startMediaPushGuide(Activity activity) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void startPushProcess(Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void triggerPushByWidgetUpdate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryLoadPushPermissionGuideData(PermissionScene permissionScene, PermissionType permissionType, IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryLoadPushPermissionGuideDialog(PermissionScene permissionScene, PermissionType permissionType, InterfaceC20525015Cz interfaceC20525015Cz, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryLoadSubscribeGuideDialog(C15G0 c15g0, InterfaceC20532515Fw interfaceC20532515Fw) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryOpenNotificationPermission(IPushPermissionGuideData iPushPermissionGuideData, String str, String str2, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryOpenNotificationPermission(String str, String str2, String str3, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryOpenNotificationPermission(String str, Map<String, ? extends Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean tryShowPushPermissionNoticeBar(Activity activity, String title, String subTitle, long j, Runnable runnable, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryShowSystemGuide(InterfaceC453990HkQ showCallback, IPushPermissionGuideData data) {
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void trySupplyIntentData(Intent intent) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryUnzipPushBody(boolean z, Intent intent, Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unRegisterPushCustomActionListener(String msgType) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene permissionScene) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unregisterSignalBizExtraInfoProvider(InterfaceC453980HkP businessExtraInfoProviderQuitSignal) {
        Intrinsics.checkNotNullParameter(businessExtraInfoProviderQuitSignal, "businessExtraInfoProviderQuitSignal");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unregisterUserExitsValidityChecker(InterfaceC452190HhW interfaceC452190HhW) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public C454030HkU getDislikeBarData() {
        return new C454030HkU(false);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public List<String> getPushActivityClassNameList() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public List<Class<? extends XCoreBridgeMethod>> registerUgPushXBridge() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
