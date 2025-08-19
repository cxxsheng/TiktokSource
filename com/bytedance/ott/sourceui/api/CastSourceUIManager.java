package com.bytedance.ott.sourceui.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.api.IInitCallback;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.cast.entity.utils.context.SDKContext;
import com.bytedance.ott.common.gson.GsonUtils;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.bytedance.ott.sourceui.api.common.interfaces.StartCastSendPlayCallBack;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.interfaces.ICastBridgeCallback;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.interfaces.ICloudSourceUIBindDeviceCallback;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIFactory;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastSourceUIManager implements ICastSourceUIController {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final CastSourceUIManager INSTANCE;
    public static CastSourceUIConfig config;
    public static final Lazy controller$delegate;
    public static boolean hasInit;
    public static final Lazy pluginLoader$delegate;

    private final ICastPluginLoader getPluginLoader() {
        Lazy lazy = pluginLoader$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ICastPluginLoader) lazy.getValue();
    }

    public final ICastSourceUIController getController() {
        Lazy lazy = controller$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ICastSourceUIController) lazy.getValue();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean hasInit() {
        return hasInit;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void clearCompatibleResolution() {
        getController().clearCompatibleResolution();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void closeAllCastActivity() {
        getController().closeAllCastActivity();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void closeSearchActivity() {
        getController().closeSearchActivity();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void hideCastBalls() {
        getController().hideCastBalls();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void liveGoRealTime() {
        getController().liveGoRealTime();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void refreshCast() {
        getController().refreshCast();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void resetHasPlayerInfo() {
        getController().resetHasPlayerInfo();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void stopPreSearchDevice() {
        getController().stopPreSearchDevice();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void stopSearchDevice() {
        getController().stopSearchDevice();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourceImpl getCastSourceImpl() {
        return getController().getCastSourceImpl();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public JSONObject getCastUISettings() {
        return getController().getCastUISettings();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourceUIDepend getCastingDepend() {
        return getController().getCastingDepend();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourceUIDevice getCastingDevice() {
        return getController().getCastingDevice();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public PlayInfo getCastingPlayInfo() {
        return getController().getCastingPlayInfo();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public int getCurrentCastingSceneId() {
        return getController().getCurrentCastingSceneId();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public long getCurrentPlayPosition() {
        return getController().getCurrentPlayPosition();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourcePlayControlListener getHostPlayControlListener() {
        ICastSourceUIController controller = getController();
        if (controller != null) {
            return controller.getHostPlayControlListener();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public PlayState getPlayState() {
        return getController().getPlayState();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public long getVideoDuration() {
        return getController().getVideoDuration();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean hasSdkInit() {
        return getController().hasSdkInit();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isCasting() {
        return getController().isCasting();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isQuickCastOpen() {
        return getController().isQuickCastOpen();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean performChangeLiveFlow() {
        return getController().performChangeLiveFlow();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean performOpenFeedBack() {
        return getController().performOpenFeedBack();
    }

    public final void tryLoadPlugin() {
        getPluginLoader().loadPlugin(true);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public Boolean isGuideDialogShowing() {
        boolean zBooleanValue;
        Boolean boolIsGuideDialogShowing = getController().isGuideDialogShowing();
        if (boolIsGuideDialogShowing != null) {
            zBooleanValue = boolIsGuideDialogShowing.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public Boolean isSearchDialogShowing() {
        boolean zBooleanValue;
        Boolean boolIsSearchDialogShowing = getController().isSearchDialogShowing();
        if (boolIsSearchDialogShowing != null) {
            zBooleanValue = boolIsSearchDialogShowing.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void preSearchDevice() {
        if (needLoadPlugin()) {
            ICastPluginLoader.DefaultImpls.loadPlugin$default(getPluginLoader(), false, 1, null);
        }
        getController().preSearchDevice();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastSourceUIManager.class), "controller", "getController()Lcom/bytedance/ott/sourceui/api/interfaces/ICastSourceUIController;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastSourceUIManager.class), "pluginLoader", "getPluginLoader()Lcom/bytedance/ott/sourceui/api/plugin/loader/ICastPluginLoader;");
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        INSTANCE = new CastSourceUIManager();
        controller$delegate = LazyKt__LazyJVMKt.lazy((CastSourceUIManager$controller$2) new Function0<ICastSourceUIController>() { // from class: com.bytedance.ott.sourceui.api.CastSourceUIManager$controller$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ICastSourceUIController invoke() {
                return CastSourceUIFactory.INSTANCE.createSourceUIController();
            }
        });
        pluginLoader$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(19));
    }

    private final boolean needLoadPlugin() {
        CastSourceUIConfig castSourceUIConfig;
        Application application;
        Context applicationContext;
        if (getPluginLoader().hasLoadedController()) {
            return false;
        }
        CastSourceUIApiAppLogEvent castSourceUIApiAppLogEvent = CastSourceUIApiAppLogEvent.INSTANCE;
        if (castSourceUIApiAppLogEvent.getCastFeatureSettings().optBoolean("cast_pre_search_enable") && (castSourceUIConfig = config) != null && (application = castSourceUIConfig.getApplication()) != null && (applicationContext = application.getApplicationContext()) != null) {
            try {
                String string = KevaSpAopHook.getSharedPreferences(applicationContext, "bytecast_source_sp", 0).getString("enter_cast_records", "");
                if (string != null && string.length() != 0) {
                    List list = (List) GsonUtils.INSTANCE.getInstance().fromJson(string, (Type) List.class);
                    JSONObject jSONObjectOptJSONObject = castSourceUIApiAppLogEvent.getCastFeatureSettings().optJSONObject("cast_pre_search_config");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("cast_times", 1);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("interval", 7);
                    if (iOptInt <= 0 || iOptInt2 <= 0) {
                        return false;
                    }
                    int i = iOptInt2 * 24 * 60 * 60 * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (list != null) {
                        Iterator it = list.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            if (jCurrentTimeMillis - ((Number) it.next()).longValue() < i && (i2 = i2 + 1) >= iOptInt) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.cas21", "neeloplu", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void addGlobalPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
        getController().addGlobalPlayListener(iCastSourceUIPlayerListener);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void addInitCallback(IInitCallback iInitCallback) {
        getController().addInitCallback(iInitCallback);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void exitCasting(String str) {
        getController().exitCasting(str);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void forceReplay(ICastSourceUIDepend iCastSourceUIDepend) {
        getController().forceReplay(iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void hideCastBall(Activity activity) {
        getController().hideCastBall(activity);
    }

    public final void logScreenCastEnter(Function1<? super JSONObject, Unit> function1) throws JSONException {
        CastSourceUIApiAppLogEvent.INSTANCE.logScreenCastEnter(function1);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void removeGlobalPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
        getController().removeGlobalPlayListener(iCastSourceUIPlayerListener);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void removeInitCallback(IInitCallback iInitCallback) {
        getController().removeInitCallback(iInitCallback);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendWebCastEvent(JSONObject jSONObject) {
        getController().sendWebCastEvent(jSONObject);
    }

    public final void appendCastSDKLogCommonParams(JSONObject jSONObject) {
        getController().appendCastSDKLogCommonParams("[default]", jSONObject);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public String getFeedBackSchema(ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getFeedBackSchema(iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean getOfficialDeviceOnly(ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getOfficialDeviceOnly(iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public Object getOptions(int i) {
        return getController().getOptions(i);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean getShowControlFeedback(ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getShowControlFeedback(iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void hideCastBall(ViewGroup viewGroup) {
        getController().hideCastBall(viewGroup);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isCastingDepend(ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().isCastingDepend(iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isOfficialDevice(ICastSourceUIDevice iCastSourceUIDevice) {
        return getController().isOfficialDevice(iCastSourceUIDevice);
    }

    public final void loadPlugin(IPluginLoadListener iPluginLoadListener) {
        getPluginLoader().setPluginLoadListener(iPluginLoadListener);
        ICastPluginLoader.DefaultImpls.loadPlugin$default(getPluginLoader(), false, 1, null);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void init(CastSourceUIConfig castSourceUIConfig) {
        if (hasInit) {
            return;
        }
        synchronized (this) {
            if (hasInit) {
                return;
            }
            if (castSourceUIConfig.getApplication() == null) {
                CastSourceUILog.INSTANCE.e("CastSourceUIManager", "init：context is empty");
                return;
            }
            hasInit = true;
            config = castSourceUIConfig;
            CastSourceUIApiAppLogEvent.INSTANCE.init(castSourceUIConfig);
            SDKContext.INSTANCE.init(castSourceUIConfig.getApplication(), castSourceUIConfig.getDebugMode());
            CastSourceUIManager castSourceUIManager = INSTANCE;
            castSourceUIManager.getPluginLoader().init(castSourceUIConfig);
            castSourceUIManager.getController().init(castSourceUIConfig);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void appendCastSDKLogCommonParams(String str, JSONObject jSONObject) {
        getController().appendCastSDKLogCommonParams(str, jSONObject);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void fetchVideoListDeviceOnly(int i, List<? extends JSONObject> list) {
        getController().fetchVideoListDeviceOnly(i, list);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void playNewCastInfo(View view, ICastSourceUIDepend iCastSourceUIDepend) {
        getController().playNewCastInfo(view, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendBusinessEvent(int i, JSONObject jSONObject) {
        getController().sendBusinessEvent(i, jSONObject);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendToast(ICastSourceUIDevice iCastSourceUIDevice, String str) {
        getController().sendToast(iCastSourceUIDevice, str);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendWebCastEventWithResult(JSONObject jSONObject, ICastBridgeCallback iCastBridgeCallback) {
        getController().sendWebCastEventWithResult(jSONObject, iCastBridgeCallback);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void showCastBall(ViewGroup viewGroup, ICastSourceUIDepend iCastSourceUIDepend) {
        getController().showCastBall(viewGroup, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void startCastGuideDialog(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        getController().startCastGuideDialog(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void updateCastCtrlViewStatus(View view, boolean z) {
        getController().updateCastCtrlViewStatus(view, z);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void updateCastCtrlViewUIDepend(ICastSourceUIDepend iCastSourceUIDepend, View view) {
        getController().updateCastCtrlViewUIDepend(iCastSourceUIDepend, view);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getCastControlView(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastHalfControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getCastHalfControlView(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastLandscapeControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getCastLandscapeControlView(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getCastSearchView(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getInnerCastControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().getInnerCastControlView(context, iCastSourceUIDepend);
    }

    public final void sendCastSDKLog(String str, JSONObject jSONObject) {
        getController().appendCastSDKLogCommonParams(str, jSONObject);
        CastSourceUIApiAppLogEvent.INSTANCE.onEventV3(str, jSONObject, true);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void setOptions(int i, Object... objArr) {
        getController().setOptions(i, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void showCastBall(Activity activity, ICastSourceUIDepend iCastSourceUIDepend) {
        getController().showCastBall(activity, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastControlActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().startCastControlActivity(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastLandscapeControlActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return getController().startCastLandscapeControlActivity(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastLandscapeSearchActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        if (iCastSourceUIDepend == null || iCastSourceUIDepend.getSceneId() != 104) {
            CastSourceUIApiAppLogEvent.INSTANCE.safeRun(AFLambdaS346S0000000_48.get$arr$(20));
        }
        return getController().startCastLandscapeSearchActivity(context, iCastSourceUIDepend);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastSearchActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        if (iCastSourceUIDepend == null || iCastSourceUIDepend.getSceneId() != 104) {
            CastSourceUIApiAppLogEvent.INSTANCE.safeRun(AFLambdaS346S0000000_48.get$arr$(21));
        }
        return getController().startCastSearchActivity(context, iCastSourceUIDepend);
    }

    @Deprecated(message = "新增sendCastSDKLog方法，业务自己上报投屏按钮点击埋点", replaceWith = @ReplaceWith(expression = "sendCastSDKLog(eventName, params)", imports = {}))
    public final void logScreenCastClick(Integer num, String str, String str2) throws JSONException {
        CastSourceUIApiAppLogEvent.INSTANCE.logScreenCastClick(num, str, str2);
    }

    @Deprecated(message = "新增sendCastSDKLog方法，业务自己上报投屏按钮展示埋点", replaceWith = @ReplaceWith(expression = "sendCastSDKLog(eventName, params)", imports = {}))
    public final void logScreenCastShow(Integer num, String str, String str2) throws JSONException {
        CastSourceUIApiAppLogEvent.INSTANCE.logScreenCastShow(num, str, str2);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void startCastSendPlay(View view, ICastSourceUIDepend iCastSourceUIDepend, StartCastSendPlayCallBack startCastSendPlayCallBack) {
        getController().startCastSendPlay(view, iCastSourceUIDepend, startCastSendPlayCallBack);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastLandscapeSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        return getController().getCastLandscapeSearchView(context, iCastSourceUIDepend, z);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public int startCast(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        boolean zStartCastSearchActivity;
        int iStartCast = getController().startCast(context, iCastSourceUIDepend, z);
        if (iStartCast != -1) {
            return iStartCast;
        }
        if (z) {
            zStartCastSearchActivity = startCastLandscapeSearchActivity(context, iCastSourceUIDepend);
        } else {
            zStartCastSearchActivity = startCastSearchActivity(context, iCastSourceUIDepend);
        }
        if (zStartCastSearchActivity) {
            return 3;
        }
        return 1;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean bindDeviceWithQrCodeInfo(final Context context, final String str, final boolean z, final ICloudSourceUIBindDeviceCallback iCloudSourceUIBindDeviceCallback) {
        getPluginLoader().tryReflectController();
        getPluginLoader().setPluginLoadListener(new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.CastSourceUIManager.bindDeviceWithQrCodeInfo.1
            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onSuccess() {
                ICloudSourceUIBindDeviceCallback iCloudSourceUIBindDeviceCallback2;
                if (!CastSourceUIManager.INSTANCE.getController().bindDeviceWithQrCodeInfo(context, str, z, iCloudSourceUIBindDeviceCallback) && (iCloudSourceUIBindDeviceCallback2 = iCloudSourceUIBindDeviceCallback) != null) {
                    iCloudSourceUIBindDeviceCallback2.onFailed();
                }
            }

            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onFailed(int i, String str2) {
                ICloudSourceUIBindDeviceCallback iCloudSourceUIBindDeviceCallback2 = iCloudSourceUIBindDeviceCallback;
                if (iCloudSourceUIBindDeviceCallback2 != null) {
                    iCloudSourceUIBindDeviceCallback2.onFailed();
                }
            }
        });
        if (getPluginLoader().hasLoadedController()) {
            return getController().bindDeviceWithQrCodeInfo(context, str, z, iCloudSourceUIBindDeviceCallback);
        }
        ICastPluginLoader.DefaultImpls.loadPlugin$default(getPluginLoader(), false, 1, null);
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getLiveCastResolutionView(Context context, LiveScreenMode liveScreenMode, ICastSourceUIDepend iCastSourceUIDepend, String str, List<ResolutionInfo> list, Function1<? super ResolutionInfo, Boolean> function1, Function0<Unit> function0) {
        return getController().getLiveCastResolutionView(context, liveScreenMode, iCastSourceUIDepend, str, list, function1, function0);
    }
}
