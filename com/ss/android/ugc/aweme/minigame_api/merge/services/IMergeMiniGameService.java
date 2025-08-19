package com.ss.android.ugc.aweme.minigame_api.merge.services;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.byted.mgl.merge.service.api.aweme.OnInvitePanelCallback;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.AwemeOpenSchemaResult;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IMergeMiniGameService {
    void applicationOnCreate(Context context);

    BdpStartUpParam buildStartUpParam(String str);

    boolean checkMiniAppEnable(Context context);

    void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback);

    void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map);

    String getJsSdkVersion(Application application);

    List<Behavior> getLynxBehaviors();

    Class<?> getMiniAppProxyActivityClass();

    File getMiniGameUserDir(Context context, String str);

    IMergeMiniGameMobClickCombinerIpcService getMobClickCombinerIpcService();

    void getShareInfo(String str, ShareInfoCallback shareInfoCallback);

    IMergeMiniGameTTDownloaderIpcService getTTDownloaderIpcService();

    boolean handleTmaTest(Context context, Uri uri);

    void initMiniApp(String str);

    boolean initMiniGame();

    void initOnMiniProcessStart();

    void initWebViewSuffix(ContextWrapper contextWrapper, String str);

    boolean isMinAppAvailable(Context context, String str);

    void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject);

    void notifyFollowAwemeState(int i);

    void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr);

    boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams);

    boolean openMiniApp(Context context, String str, ExtraParams extraParams);

    boolean openMiniApp(Context context, String str, ExtraParams extraParams, BdpAppStatusListener bdpAppStatusListener);

    boolean openMiniApp(Context context, String str, AwemeOpenSchemaResult awemeOpenSchemaResult, ExtraParams extraParams);

    void openProfileCard(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback);

    void preloadAppProcess(int i);

    void preloadMiniApp(String str);

    void preloadMiniApp(String str, int i);

    void preloadMiniApp(String str, int i, Map<String, String> map);

    void remoteMobV3(String str, JSONObject jSONObject);

    void reportMicroGameLocalCache();

    void requestServerPermissions(Collection<String> collection, String str, String str2, Function1<MglServerPermissionModel, Unit> function1);

    void requestSubscribeServerPermissions(Collection<MglServerPermissionAuthModel> collection, String str, String str2, String str3, Function1<Boolean, Unit> function1);

    void reuqestAwemeGroupPermission(Activity activity, String str, BdpAwemeService.AuthResultCallBack authResultCallBack);

    void showAuthorizeDialog(Activity activity, MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig, String str, String str2, Map<String, Object> map, boolean z, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener);

    void showAuthorizeDialog(Activity activity, Collection<String> collection, String str, String str2, Map<String, Object> map, boolean z, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener);

    void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback);

    void tryMoveMiniAppActivityToFront(String str);
}
