package com.bytedance.ott.sourceui.api.interfaces;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ott.cast.entity.api.IInitCallback;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.bytedance.ott.sourceui.api.common.interfaces.StartCastSendPlayCallBack;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.plugin.loader.CastApiMethod;
import com.bytedance.ott.sourceui.api.plugin.loader.CastMethodCallAction;
import com.bytedance.ott.sourceui.api.plugin.loader.DefaultValueWith;
import com.bytedance.ott.sourceui.api.plugin.view.base.CastPluginLoadAction;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface ICastSourceUIController {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    @CastApiMethod(callAction = CastMethodCallAction.WAIT)
    void addGlobalPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener);

    @CastApiMethod(callAction = CastMethodCallAction.WAIT)
    void addInitCallback(IInitCallback iInitCallback);

    void appendCastSDKLogCommonParams(String str, JSONObject jSONObject);

    boolean bindDeviceWithQrCodeInfo(Context context, String str, boolean z, ICloudSourceUIBindDeviceCallback iCloudSourceUIBindDeviceCallback);

    void clearCompatibleResolution();

    void closeAllCastActivity();

    void closeSearchActivity();

    void exitCasting(String str);

    void fetchVideoListDeviceOnly(int i, List<? extends JSONObject> list);

    void forceReplay(ICastSourceUIDepend iCastSourceUIDepend);

    View getCastControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    View getCastHalfControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    View getCastLandscapeControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    View getCastLandscapeSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z);

    View getCastSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    @CastApiMethod(loadAction = CastPluginLoadAction.TRY_REFLECT)
    ICastSourceImpl getCastSourceImpl();

    @CastApiMethod(defaultValue = @DefaultValueWith(jsonObjectValue = ""))
    JSONObject getCastUISettings();

    ICastSourceUIDepend getCastingDepend();

    ICastSourceUIDevice getCastingDevice();

    PlayInfo getCastingPlayInfo();

    @CastApiMethod(defaultValue = @DefaultValueWith(intValue = -1))
    int getCurrentCastingSceneId();

    long getCurrentPlayPosition();

    String getFeedBackSchema(ICastSourceUIDepend iCastSourceUIDepend);

    ICastSourcePlayControlListener getHostPlayControlListener();

    View getInnerCastControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    View getLiveCastResolutionView(Context context, LiveScreenMode liveScreenMode, ICastSourceUIDepend iCastSourceUIDepend, String str, List<ResolutionInfo> list, Function1<? super ResolutionInfo, Boolean> function1, Function0<Unit> function0);

    boolean getOfficialDeviceOnly(ICastSourceUIDepend iCastSourceUIDepend);

    Object getOptions(int i);

    @CastApiMethod(defaultValue = @DefaultValueWith(playStateValue = PlayState.UNKNOWN))
    PlayState getPlayState();

    @CastApiMethod(defaultValue = @DefaultValueWith(boolValue = true))
    boolean getShowControlFeedback(ICastSourceUIDepend iCastSourceUIDepend);

    long getVideoDuration();

    boolean hasInit();

    boolean hasSdkInit();

    void hideCastBall(Activity activity);

    void hideCastBall(ViewGroup viewGroup);

    void hideCastBalls();

    @CastApiMethod(callAction = CastMethodCallAction.WAIT)
    void init(CastSourceUIConfig castSourceUIConfig);

    boolean isCasting();

    boolean isCastingDepend(ICastSourceUIDepend iCastSourceUIDepend);

    Boolean isGuideDialogShowing();

    boolean isOfficialDevice(ICastSourceUIDevice iCastSourceUIDevice);

    boolean isQuickCastOpen();

    Boolean isSearchDialogShowing();

    void liveGoRealTime();

    boolean performChangeLiveFlow();

    boolean performOpenFeedBack();

    void playNewCastInfo(View view, ICastSourceUIDepend iCastSourceUIDepend);

    @CastApiMethod(callAction = CastMethodCallAction.WAIT)
    void preSearchDevice();

    void refreshCast();

    @CastApiMethod(callAction = CastMethodCallAction.WAIT)
    void removeGlobalPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener);

    @CastApiMethod(callAction = CastMethodCallAction.WAIT)
    void removeInitCallback(IInitCallback iInitCallback);

    void resetHasPlayerInfo();

    void sendBusinessEvent(int i, JSONObject jSONObject);

    void sendToast(ICastSourceUIDevice iCastSourceUIDevice, String str);

    @CastApiMethod(callAction = CastMethodCallAction.WAIT, loadAction = CastPluginLoadAction.TRY_REFLECT)
    void sendWebCastEvent(JSONObject jSONObject);

    @CastApiMethod(loadAction = CastPluginLoadAction.TRY_REFLECT)
    void sendWebCastEventWithResult(JSONObject jSONObject, ICastBridgeCallback iCastBridgeCallback);

    void setOptions(int i, Object... objArr);

    void showCastBall(Activity activity, ICastSourceUIDepend iCastSourceUIDepend);

    void showCastBall(ViewGroup viewGroup, ICastSourceUIDepend iCastSourceUIDepend);

    @CastApiMethod(defaultValue = @DefaultValueWith(intValue = -1))
    int startCast(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z);

    @CastApiMethod(loadAction = CastPluginLoadAction.TRY_REFLECT)
    boolean startCastControlActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    void startCastGuideDialog(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    @CastApiMethod(loadAction = CastPluginLoadAction.TRY_REFLECT)
    boolean startCastLandscapeControlActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    @CastApiMethod(loadAction = CastPluginLoadAction.TRY_REFLECT, showLoadingDialog = true)
    boolean startCastLandscapeSearchActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    @CastApiMethod(loadAction = CastPluginLoadAction.TRY_REFLECT, showLoadingDialog = true)
    boolean startCastSearchActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend);

    void startCastSendPlay(View view, ICastSourceUIDepend iCastSourceUIDepend, StartCastSendPlayCallBack startCastSendPlayCallBack);

    void stopPreSearchDevice();

    void stopSearchDevice();

    void updateCastCtrlViewStatus(View view, boolean z);

    void updateCastCtrlViewUIDepend(ICastSourceUIDepend iCastSourceUIDepend, View view);

    public static final class DefaultImpls {
        public static void appendCastSDKLogCommonParams(ICastSourceUIController iCastSourceUIController, String str, JSONObject jSONObject) {
        }

        public static String getFeedBackSchema(ICastSourceUIController iCastSourceUIController, ICastSourceUIDepend iCastSourceUIDepend) {
            return "";
        }

        @CastApiMethod(defaultValue = @DefaultValueWith(boolValue = true))
        public static boolean getShowControlFeedback(ICastSourceUIController iCastSourceUIController, ICastSourceUIDepend iCastSourceUIDepend) {
            return true;
        }

        public static void liveGoRealTime(ICastSourceUIController iCastSourceUIController) {
        }

        public static void refreshCast(ICastSourceUIController iCastSourceUIController) {
        }

        @CastApiMethod(callAction = CastMethodCallAction.WAIT, loadAction = CastPluginLoadAction.TRY_REFLECT)
        public static void sendWebCastEvent(ICastSourceUIController iCastSourceUIController, JSONObject jSONObject) {
        }

        public static void startCastGuideDialog(ICastSourceUIController iCastSourceUIController, Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        }

        public static Boolean isGuideDialogShowing(ICastSourceUIController iCastSourceUIController) {
            return Boolean.FALSE;
        }

        public static /* synthetic */ void exitCasting$default(ICastSourceUIController iCastSourceUIController, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = null;
                }
                iCastSourceUIController.exitCasting(str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exitCasting");
        }
    }
}
