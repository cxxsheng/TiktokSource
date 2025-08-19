package com.ss.android.ugc.aweme.miniapp_api.services;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowDesignateAwemeUserCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnProfileCardOpenCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IMiniAppService {
    BdpStartUpParam buildStartUpParam(String str);

    boolean checkMiniAppEnable(Context context);

    boolean checkMiniAppShortcutEnable(Context context, String str);

    void cleanMiniAppStorage(Context context, CleanTriggerType cleanTriggerType, CleanTriggerLevel cleanTriggerLevel);

    void dispatchStaticCommand(String str, String str2, Bundle bundle);

    void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback);

    void forceRequestMiniAppCloud();

    void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map);

    String getJsSdkVersion(Application application);

    long getMiniAppCleanableStorageSize(Context context, CleanTriggerType cleanTriggerType, CleanTriggerLevel cleanTriggerLevel);

    Class<?> getMiniAppProxyActivityClass();

    IMobClickCombinerIpcService getMobClickCombinerIpcService();

    void getShareInfo(String str, ShareInfoCallback shareInfoCallback);

    ITTDownloaderIpcService getTTDownloaderIpcService();

    boolean handleMicroAppUrl(String str);

    boolean handleMiniAppShortSchema(String str);

    boolean handleTmaTest(Context context, Uri uri);

    boolean handleUrlToMicroApp(String str);

    boolean hasUsedMiniAppWithinNDays(int i);

    boolean hasUsedMiniGameWithinNDays(int i);

    void initMiniApp(InitType initType, String str);

    void initMiniAppCloud(boolean z);

    void initOnMiniProcessStart();

    void initWebViewSuffix(ContextWrapper contextWrapper, String str);

    boolean isMinAppAvailable(Context context, String str);

    boolean isMiniGameSchema(String str);

    void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject);

    void notifyFollowAwemeState(int i);

    void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr);

    void openAwemeCameraActivity(Activity activity, String str, HashMap<String, String> map, BdpAwemeService.AwemeCameraRequest awemeCameraRequest, BdpAwemeService.AwemeCameraCallback awemeCameraCallback);

    boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams);

    boolean openMiniApp(Context context, String str, ExtraParams extraParams);

    boolean openMiniApp(Context context, String str, ExtraParams extraParams, BdpAppStatusListener bdpAppStatusListener);

    void openProfileCard(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback);

    void preloadAppProcess(int i, String str);

    void preloadMiniApp(String str);

    void preloadMiniApp(String str, int i);

    void preloadMiniApp(String str, int i, Map<String, String> map);

    void preloadMiniApp(String str, Map<String, String> map);

    void preloadMiniApp(ArrayList<String> arrayList);

    void remoteMobV3(String str, JSONObject jSONObject);

    void reportMicroGameLocalCache();

    void reportTeaEventOnMiniAppProcess(String str, JSONObject jSONObject);

    void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback);

    void tryMoveMiniAppActivityToFront(String str);

    void tryMoveMiniGameActivityToFront(String str);

    void updateMicroRecord(String str);
}
