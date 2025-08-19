package com.ss.android.ugc.aweme.miniapp_api.depend;

import X.AbstractC1023460cdB;
import X.InterfaceC1351250l9s;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.ILoginListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.LoadSoCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnFavoriteMicroAppStatusListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.out.IMpUploadVidCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.GidVideoResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.LoginModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppFollowRelation;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MpBaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MpUser;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface IBaseLibDepend {

    public static final class DefaultImpls {
    }

    boolean addFavoriteMicroAppStatusListener(OnFavoriteMicroAppStatusListener onFavoriteMicroAppStatusListener);

    void addMiniAppAnchorEvent(String str, String str2, String str3, Function2<? super Boolean, ? super String, Unit> function2);

    void addNpthTags(Map<String, String> map);

    void appLogMisc(Context context, String str, JSONObject jSONObject);

    void bindLoginService(Activity activity, String str, Bundle bundle, ILoginListener iLoginListener);

    void boltsCall(long j, CallInBackgroundCallback callInBackgroundCallback, ContinueCallback continueCallback, boolean z);

    void callInBackground(Runnable runnable);

    void cancelCutSame();

    void catchException(Exception exc);

    boolean checkPluginInstalled(String str);

    boolean checkVEPluginStates(Context context);

    void closeAnchorBaseActivity();

    void copyLink(Context context, String str);

    View createImageView(Context context);

    void cutSame(Activity activity, Intent intent, MpResultCallback mpResultCallback, String str);

    void doAlog(String str, String str2, String str3, Throwable th);

    void doLogin(Activity activity);

    void downloadPlugin(Context context, String str);

    void enableStartUpApiWhiteList(boolean z);

    void enterChooseContact(Context context, Bundle bundle, MpResultCallback mpResultCallback, String str);

    void enterChooseContactDialog(Context context, Bundle bundle, MpResultCallback mpResultCallback, String str);

    void executeInThreadPool(Runnable runnable);

    void gameVideoHandle(String str, String str2, String str3, int i, MpResultCallback mpResultCallback);

    Intent getChooseMediaIntent(Context context);

    String getCookie();

    MpUser getCurMpUser();

    InterfaceC1351250l9s getDetailGameVideoOperator(AbstractC1023460cdB<Object, Object> abstractC1023460cdB);

    String getDid();

    Dialog getDouyinContactDialog(Context context, Function0<Unit> function0, Function0<Unit> function02);

    MicroAppFollowRelation getFollowRelation(String str, long j);

    int getHostAbiBit();

    Map<String, String> getLiveRoomInfo();

    Dialog getLoadingDialog(Activity activity, String str);

    String getLoginCookie();

    LoginModel getLoginModel(String str);

    JSONObject getNiuCommonParam();

    String getPluginNativeLibraryDir(String str);

    String getQRCodeResultParamName();

    String getQRCodeTypetParamName();

    String getServerDeviceId(String str);

    String getSessionId();

    SharedPreferences getSharedPreferences(Context context, String str);

    GidVideoResponse getVideoGid(String str);

    void imageEditComposer(Activity activity, Intent intent, String str);

    void initALog(Context context);

    void initAlertDialog();

    void initJsBridge2();

    void initMiniAppNpth(Application application, String str, Map<String, String> map);

    void initTaskManager();

    void initUCNpth(Application application, int i, Map<String, String> map);

    boolean isBdpOpenType(String str);

    boolean isDebug();

    boolean isDebugConfigOpen();

    boolean isGameSoEnabled();

    boolean isMainProcess();

    boolean isRecording();

    void loadLiveSoPlugin(LoadSoCallback loadSoCallback);

    void log(int i, String str, String str2);

    void miniAppToast(Context context, String str);

    MpBaseResponse mutualFollowUser(long j, long j2);

    boolean openAdLandPage(Context context, JSONObject jSONObject);

    void openMicroAppDialogFromQrCodeShare(Activity activity, ShareInfoResp.Data data, String str, String str2, Map<String, String> map);

    void preloadAppProcess(int i, Map<String, String> map);

    void preloadMiniApp(String str, int i, Map<String, String> map);

    void preloadMiniApp(String str, Map<String, String> map);

    void register(String str, EventBusCallback eventBusCallback);

    void registerLoginOrOutListener(MpLoginOrOutListener mpLoginOrOutListener);

    boolean removeFavoriteMicroAppStatusListener(OnFavoriteMicroAppStatusListener onFavoriteMicroAppStatusListener);

    void sendMessage(Context context, Bundle bundle, MpResultCallback mpResultCallback);

    void setRadius(Context context, View view, float f);

    void setRadius(Context context, View view, float f, float f2, float f3, float f4);

    void setUrl(Context context, View view, String str, int i, int i2, MpImageLoadCallback mpImageLoadCallback);

    void showLogin(Activity activity, String str, String str2, OnMpActivityResult onMpActivityResult, String str3);

    void showMutualFollowUserDialog(Activity activity, MicroAppFollowRelation microAppFollowRelation, long j, View.OnClickListener onClickListener, View.OnClickListener onClickListener2);

    void track(String str, List<String> list, Long l, String str2);

    void unregister(String str);

    MiniAppUpdateResponse updateMicroAppRecord(JSONObject jSONObject);

    void updateMiniAppFavoriteStatus(String str, int i);

    void uploadAlogHandler(long j, long j2);

    void uploadAppbrandVidList(IMpUploadVidCallback iMpUploadVidCallback);

    void videoComposer(Activity activity, Intent intent, OnMpActivityResult onMpActivityResult, String str);

    void videoCut(Activity activity, Intent intent);

    void videoRecord(Activity activity, Intent intent, String str);
}
