package com.ss.android.ugc.aweme.deeplink;

import X.InterfaceC1252720iax;
import X.InterfaceC1255480ifP;
import X.InterfaceC1270330j3M;
import X.InterfaceC1271790j5i;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Pair;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.router.ExperimentConfig;
import com.bytedance.router.IEventAbility;
import com.bytedance.router.ILogAbility;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public interface IDeepLinkService {

    public interface OpenResult {
        void onResult(boolean z);
    }

    Class<?> DeepLinkHandlerActivity_class();

    void addBackStrategyInterceptor(InterfaceC1255480ifP interfaceC1255480ifP);

    /* synthetic */ void afterDeeplinkAction(Intent intent);

    List<String> allDeeplinkActivityName();

    Intent buildIntentByDetailCommand(Context context, String str, boolean z);

    Intent buildIntentByPushDetailCommand(Context context, String str, boolean z);

    /* synthetic */ Pair<Intent, Boolean> buildIntentFromCommandV2(Context context, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z);

    Boolean canShowMaterialRetryDialogSync();

    Interceptor createUGLibraQueryNetworkPartner();

    void deeplink(Activity activity, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene);

    void deeplink(Activity activity, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, OpenResult openResult);

    void deeplinkCommonPreload();

    boolean enableFeedRequestCache();

    boolean enableUseFeedRequestCache(String str);

    void execDeeplinkWithOnCreateTask(Activity activity, Intent intent);

    Integer feedRequestMaxRequestNumber();

    void feedRequestOptimExposeVid();

    Object getBackToFeedReportListener();

    Intent getChallengeDetailIntent(Activity activity, Uri uri, String str, String str2, String str3, boolean z);

    InterfaceC1252720iax getDeeplinkBizLaunchModeInfoGetter();

    String getLastDeeplinkSchema();

    InterfaceC1271790j5i getLowUserPopInterceptor();

    String getMaterialAbSchema();

    void getMaterialRetryGuideDialogAsync(Function1<JsonObject, Unit> function1);

    JsonElement getNormalizePopupInfo();

    String getShortLinkShareType(String str);

    List<IInterceptor> getSmartRouterBizInterceptor(String str);

    List<IInterceptor> getSmartRouterCommonInterceptor();

    List<IInterceptor> getSmartRouterCommonListenInterceptor();

    IEventAbility getSmartRouterEventAbility();

    ExperimentConfig getSmartRouterExperimentConfig();

    ILogAbility getSmartRouterLogAbility();

    List<String> getZlinkHostList();

    /* synthetic */ void handleUriV2();

    void initOnceDeeplink(Intent intent);

    void initValuableLaunchMonitor();

    void initZlinkSdk();

    boolean isDeeplinkHandlerActivity(Context context);

    boolean isDeeplinkHandlerActivity(String str);

    boolean isEnableHookAMS();

    boolean isEnableUGLinkProxy(Intent intent);

    boolean isJumped();

    boolean isMaterialAbSchema(Intent intent);

    Boolean isNormalizePopup();

    void jumpMarketByZLink(Context context, String str, InterfaceC1270330j3M interfaceC1270330j3M);

    /* synthetic */ String matchCommandV2(Context context, Intent intent, Uri uri, List<String> list);

    void preloadUGLibraQueryNetworkPartnerTask();

    LegoTask provideDeeplinkActivityReplaceTask();

    boolean removeBackStrategyInterceptor(InterfaceC1255480ifP interfaceC1255480ifP);

    void reportChengfengSchema(Uri uri);

    void setForceBackMainActivity(boolean z);

    void setLoaded();

    void stopFinishDeeplinkActivityAfterResume(Context context);

    void tryConvertToImplicitIntent(Intent intent);

    /* renamed from: com.ss.android.ugc.aweme.deeplink.IDeepLinkService$-CC, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class CC {
    }
}
