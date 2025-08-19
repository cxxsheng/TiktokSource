package com.ss.android.excitingvideo.dynamicad.bridge;

import X.AbstractC21437018o9;
import X.AbstractC21461818s9;
import X.C101S;
import X.C12XF;
import X.C21432218nN;
import X.C21433118nW;
import X.C21434218nh;
import X.C21434418nj;
import X.C21435318ns;
import X.C21435918ny;
import X.C21436418o3;
import X.C21461518s6;
import X.C21461918sA;
import X.C21463418sP;
import X.C21463618sR;
import X.C21467018sz;
import X.C21482718vW;
import X.InterfaceC1251780iZR;
import X.InterfaceC21434518nk;
import X.InterfaceC21436018nz;
import X.InterfaceC21461618s7;
import X.InterfaceC21462518sG;
import X.InterfaceC21462618sH;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.IAdClickEventSendListener;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.web.IWebView;
import com.bytedance.android.ad.rewarded.web.IWebViewCacheManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ICallback;
import com.ss.android.ad.lynx.api.ICloseListener;
import com.ss.android.ad.lynx.api.ICurrentRewardInfoListener;
import com.ss.android.ad.lynx.api.IJs2NativeListener;
import com.ss.android.ad.lynx.api.IPromise;
import com.ss.android.ad.lynx.api.model.AdJs2NativeModel;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.ExcitingVideoActivity;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import com.ss.android.excitingvideo.dynamicad.shake.ShakeDetectorExecutor;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.NativeSiteConfig;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.WeChatMiniAppInfo;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.RouterUtils;
import com.ss.android.excitingvideo.utils.ToolUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS17S0400100_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdJs2NativeImpl implements IJs2NativeListener, ByteXGenericLifecycleObserver {
    public C21461918sA detector;
    public boolean isDestroyed;
    public boolean isShowing;
    public IAdClickEventSendListener mAdClickEventSendListener;
    public int mEnterFrom;
    public InterfaceC21462518sG mNotifyStatusListener;
    public InterfaceC21462618sH mSendRewardListener;
    public VideoCacheModel mVideoCacheModel;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.isShowing = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.isShowing = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    private VideoAd getVideoAd() {
        VideoCacheModel videoCacheModel = this.mVideoCacheModel;
        if (videoCacheModel != null) {
            return videoCacheModel.getVideoAd();
        }
        return null;
    }

    private void onCommonWebviewClicked() {
        IWebView webViewCache = getWebViewCache("common_webview");
        if (webViewCache != null) {
            webViewCache.onAdClickSend();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.isShowing = false;
        this.isDestroyed = true;
        C21461918sA c21461918sA = this.detector;
        if (c21461918sA != null) {
            c21461918sA.LIZIZ();
            c21461918sA.e = null;
            c21461918sA.a = null;
            c21461918sA.d = null;
            this.detector = null;
        }
    }

    public void setAdClickEventSendListener(IAdClickEventSendListener iAdClickEventSendListener) {
        this.mAdClickEventSendListener = iAdClickEventSendListener;
    }

    public void setNotifyStatusListener(InterfaceC21462518sG interfaceC21462518sG) {
        this.mNotifyStatusListener = interfaceC21462518sG;
    }

    public void setSendRewardListener(InterfaceC21462618sH interfaceC21462618sH) {
        this.mSendRewardListener = interfaceC21462618sH;
    }

    public void setVideoCacheModel(VideoCacheModel videoCacheModel) {
        this.mVideoCacheModel = videoCacheModel;
    }

    public AdJs2NativeImpl(int i) {
        this.mEnterFrom = i;
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void changeRewardVideo(AdJs2NativeParams adJs2NativeParams) {
        RewardOneMoreManager.LIZ(adJs2NativeParams, this.mVideoCacheModel, "retain");
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void disableNativeSendReward(boolean z) {
        VideoAd videoAd = getVideoAd();
        if (videoAd != null) {
            videoAd.setDisableNativeSendReward(z);
        }
    }

    private IWebView getWebViewCache(String str) {
        IWebViewCacheManager iWebViewCacheManager = (IWebViewCacheManager) BDAServiceManager.getService(IWebViewCacheManager.class);
        if (iWebViewCacheManager == null) {
            return null;
        }
        return iWebViewCacheManager.get(str);
    }

    private void sendClickTrackUrl(BaseAd baseAd) {
        if (baseAd != null && !baseAd.getClickTrackUrl().isEmpty()) {
            TrackerManager.sendClick(baseAd, baseAd.getClickTrackUrl());
        }
    }

    private void sendShowTrackUrl(BaseAd baseAd) {
        if (baseAd != null && !baseAd.getTrackUrl().isEmpty()) {
            TrackerManager.sendShow(baseAd, baseAd.getTrackUrl());
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void hideStatusBar(Context context) {
        InterfaceC21461618s7 interfaceC21461618s7 = (InterfaceC21461618s7) BDAServiceManager.getService(InterfaceC21461618s7.class);
        if (interfaceC21461618s7 != null) {
            interfaceC21461618s7.LIZJ(ToolUtils.getActivity(context));
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void showStatusBar(Context context) {
        InterfaceC21461618s7 interfaceC21461618s7 = (InterfaceC21461618s7) BDAServiceManager.getService(InterfaceC21461618s7.class);
        if (interfaceC21461618s7 != null) {
            interfaceC21461618s7.LIZLLL(ToolUtils.getActivity(context));
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public ICurrentRewardInfoListener.CurrentRewardInfoResult getCurrentRewardInfo(int i) throws JSONException {
        try {
            VideoCacheModel videoCacheModel = this.mVideoCacheModel;
            if (videoCacheModel == null || videoCacheModel.getVideoAd() == null) {
                return null;
            }
            this.mVideoCacheModel.getCurrentRewardInfoListener();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "getCurrentRewardInfo", "java/lang/Exception", ProfileManager.VERSION);
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(getVideoAd(), 31, e.toString(), e, this.mEnterFrom);
            return null;
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void nextRewardVideo(final AdJs2NativeParams adJs2NativeParams) throws JSONException {
        final VideoAd videoAd;
        IRewardOneMoreFragmentListener rewardOneMoreFragmentListener;
        if (adJs2NativeParams != null) {
            final VideoCacheModel videoCacheModel = this.mVideoCacheModel;
            final C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(adJs2NativeParams);
            if (c21433118nWLIZJ != null && videoCacheModel != null && (videoAd = videoCacheModel.getVideoAd()) != null && (rewardOneMoreFragmentListener = adJs2NativeParams.getRewardOneMoreFragmentListener()) != null) {
                rewardOneMoreFragmentListener.addRewardStateView(1);
                try {
                    c21433118nWLIZJ.LJ();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C21434418nj c21434418nj = c21433118nWLIZJ.LJFF;
                    int i = 0;
                    if (c21434418nj.LIZ > 0) {
                        InterfaceC21434518nk interfaceC21434518nk = new InterfaceC21434518nk() { // from class: com.ss.android.excitingvideo.reward.RewardOneMoreManager$rewardVideo$1
                            @Override // X.InterfaceC21434518nk
                            public final void LIZ(int i2) throws JSONException, NumberFormatException {
                                if (i2 == 2) {
                                    if (c21433118nWLIZJ.LJFF.LIZJ) {
                                        final VideoCacheModel videoCacheModel2 = InnerVideoAd.inst().getVideoCacheModel(c21433118nWLIZJ.LIZ(), c21433118nWLIZJ.LIZIZ());
                                        ExcitingAdParamsModel.Builder builderLJ = RewardOneMoreManager.LJ(c21433118nWLIZJ, videoCacheModel);
                                        builderLJ.setCreatorScene(ProfileManager.VERSION);
                                        builderLJ.setIsPreload(true);
                                        final ExcitingAdParamsModel excitingAdParamsModelBuild = builderLJ.build();
                                        String str = null;
                                        if (videoCacheModel2 != null) {
                                            C21434218nh inspireAdPreloadModel = videoCacheModel2.getInspireAdPreloadModel();
                                            if (inspireAdPreloadModel != null && inspireAdPreloadModel.LIZ()) {
                                                C21434218nh inspireAdPreloadModel2 = videoCacheModel2.getInspireAdPreloadModel();
                                                if (inspireAdPreloadModel2 != null) {
                                                    str = inspireAdPreloadModel2.LIZ;
                                                }
                                                final AdJs2NativeParams adJs2NativeParams2 = adJs2NativeParams;
                                                final VideoCacheModel videoCacheModel3 = videoCacheModel;
                                                final long j = jCurrentTimeMillis;
                                                C21435918ny.LIZ(videoCacheModel2, str, new InterfaceC21436018nz() { // from class: com.ss.android.excitingvideo.reward.RewardOneMoreManager$rewardVideo$1$onStatusUpdate$1
                                                    @Override // X.InterfaceC21436018nz
                                                    public final void onSuccess() {
                                                        ExtensionsKt.runOnUiThread(new ALambdaS17S0400100_44(adJs2NativeParams2, excitingAdParamsModelBuild, videoCacheModel2, videoCacheModel3, j, 0));
                                                    }

                                                    @Override // X.InterfaceC21436018nz
                                                    public final void onError(int i3, String str2) throws JSONException {
                                                        RewardOneMoreManager.LIZLLL(videoCacheModel3, adJs2NativeParams2, 11, "preloadNG send error");
                                                    }
                                                });
                                                return;
                                            }
                                            ExtensionsKt.runOnUiThread(new ALambdaS17S0400100_44(adJs2NativeParams, excitingAdParamsModelBuild, videoCacheModel2, videoCacheModel, jCurrentTimeMillis, 1));
                                            return;
                                        }
                                        ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 11, "videoAd is null", null, 1);
                                        RewardOneMoreManager.LIZLLL(videoCacheModel, adJs2NativeParams, 11, "videoAd is null");
                                        return;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("preloadVideoAdStatus ");
                                    sb.append(c21433118nWLIZJ.LJFF);
                                    RewardOneMoreManager.LIZLLL(videoCacheModel, adJs2NativeParams, 11, StringBuilderCache.release(sb));
                                }
                            }
                        };
                        synchronized (c21434418nj) {
                            c21434418nj.LIZIZ = interfaceC21434518nk;
                            int i2 = c21434418nj.LIZ;
                            if (i2 >= 0) {
                                while (true) {
                                    InterfaceC21434518nk interfaceC21434518nk2 = c21434418nj.LIZIZ;
                                    if (interfaceC21434518nk2 != null) {
                                        interfaceC21434518nk2.LIZ(i);
                                    }
                                    if (i == i2) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                        return;
                    }
                    RewardOneMoreManager.LJI(c21433118nWLIZJ, videoCacheModel, adJs2NativeParams);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.reward.RewardOneMoreManager", "rewardVideo", "java/lang/Exception", ProfileManager.VERSION);
                    ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 15, e.toString(), e, 1);
                    RewardLogUtils.debug(e.getMessage());
                }
            }
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void changeRewardVideoWithFrom(AdJs2NativeParams adJs2NativeParams, String str) {
        RewardOneMoreManager.LIZ(adJs2NativeParams, this.mVideoCacheModel, str);
    }

    private String getParamOrExceptionStr(JSONObject jSONObject, Exception exc) {
        if (jSONObject != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        if (exc != null) {
            return exc.toString();
        }
        return null;
    }

    private void closeExcitingVideo(Context context, ICloseListener iCloseListener) throws JSONException {
        VideoAd videoAd = getVideoAd();
        boolean z = false;
        if (iCloseListener != null) {
            if (videoAd != null && videoAd.getMonitorParams() != null && !videoAd.getMonitorParams().isHasMonitorJsbError()) {
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 0, "", null, this.mEnterFrom);
            }
            iCloseListener.close();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove: closeListener is null, videoAd == null ? ");
        if (videoAd == null) {
            z = true;
        }
        sb.append(z);
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 14, StringBuilderCache.release(sb), null, this.mEnterFrom);
        Activity activity = ToolUtils.getActivity(context);
        if (!(activity instanceof ExcitingVideoActivity)) {
            return;
        }
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 14, "remove: call activity finish", null, this.mEnterFrom);
        activity.finish();
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public boolean enableSubscribeShake(Context context, boolean z) {
        Sensor sensorLIZ;
        if (this.isDestroyed) {
            return false;
        }
        if (z) {
            if (this.detector == null) {
                this.detector = new C21461918sA(context, new C21461518s6(this));
            }
            C21461918sA c21461918sA = this.detector;
            synchronized (c21461918sA) {
                if (c21461918sA.e == null) {
                    return false;
                }
                if (c21461918sA.b.get()) {
                    return true;
                }
                try {
                    InterfaceC1251780iZR interfaceC1251780iZR = (InterfaceC1251780iZR) BDAServiceManager.getService(InterfaceC1251780iZR.class, null);
                    if (interfaceC1251780iZR == null) {
                        interfaceC1251780iZR = new InterfaceC1251780iZR() { // from class: X.0izi
                            @Override // X.InterfaceC1251780iZR
                            public final Sensor LIZ(SensorManager sensorManager) {
                                if (sensorManager != null) {
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1);
                                }
                                return null;
                            }
                        };
                    }
                    sensorLIZ = interfaceC1251780iZR.LIZ(c21461918sA.e);
                    c21461918sA.d = sensorLIZ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.exc.dyn23.sha16.RewardAdShakeDetector", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    RewardLogUtils.error("RewardAdShakeDetector:start listen error.", th);
                }
                if (sensorLIZ != null) {
                    SensorManager sensorManager = c21461918sA.e;
                    if (sensorManager != null) {
                        C21461918sA.LIZ(sensorManager, c21461918sA, sensorLIZ, (Handler) ShakeDetectorExecutor.LIZ.getValue());
                    }
                    c21461918sA.b.set(true);
                    return c21461918sA.b.get();
                }
                return c21461918sA.b.get();
            }
        }
        C21461918sA c21461918sA2 = this.detector;
        if (c21461918sA2 != null) {
            c21461918sA2.LIZIZ();
        }
        return true;
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public String getDialogTitle(int i, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        VideoAd videoAd = null;
        try {
            videoAd = this.mVideoCacheModel.getVideoAd();
            IDialogInfoListener iDialogInfoListener = (IDialogInfoListener) BDAServiceManager.getService(IDialogInfoListener.class);
            if (iDialogInfoListener == null) {
                return "";
            }
            return iDialogInfoListener.getCustomDialogInfo(i, videoAd.getQuitText()).getTitle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "getDialogTitle", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(e);
            RewardLogUtils.error(StringBuilderCache.release(sb));
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 8, e.toString(), e, this.mEnterFrom);
            return "";
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void remove(Context context, ICloseListener iCloseListener, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        closeExcitingVideo(context, iCloseListener);
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void monitorExceptionInfo(JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams, Throwable th) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        VideoAd videoAd = getVideoAd();
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 13, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, th, this.mEnterFrom);
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void nextRewardInfo(Context context, IPromise iPromise, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        VideoAd videoAd;
        if (iPromise != null && adJs2NativeParams != null && this.mVideoCacheModel != null) {
            try {
                videoAd = getVideoAd();
                try {
                    C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(adJs2NativeParams);
                    if (c21433118nWLIZJ != null && c21433118nWLIZJ.LIZJ) {
                        RewardOneMoreManager.LJFF(iPromise, adJs2NativeParams);
                    } else {
                        RewardOneMoreManager.LJIIIIZZ(this.mVideoCacheModel, iPromise, adJs2NativeParams);
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "nextRewardInfo", "java/lang/Exception", ProfileManager.VERSION);
                    ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 16, e.toString(), e, this.mEnterFrom);
                }
            } catch (Exception e2) {
                e = e2;
                videoAd = null;
            }
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void notifyStatus(Context context, JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        try {
            InterfaceC21462518sG interfaceC21462518sG = this.mNotifyStatusListener;
            if (interfaceC21462518sG != null) {
                ((C21463418sP) interfaceC21462518sG).LIZIZ(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "notifyStatus", "java/lang/Exception", ProfileManager.VERSION);
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(getVideoAd(), 23, getParamOrExceptionStr(jSONObject, e), e, this.mEnterFrom);
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public boolean sendReward(boolean z, Map<String, ?> map, Map<String, ?> map2) throws JSONException {
        try {
            InterfaceC21462618sH interfaceC21462618sH = this.mSendRewardListener;
            if (interfaceC21462618sH != null) {
                return ((C21463618sR) interfaceC21462618sH).LIZ(z, map, map2);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "sendReward", "java/lang/Exception", ProfileManager.VERSION);
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(getVideoAd(), 31, e.toString(), e, this.mEnterFrom);
            return false;
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public String getStorage(Context context, String str, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        VideoAd videoAd;
        boolean z;
        SharedPreferences sharedPreferencesLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStorage() called with: key = [");
        sb.append(str);
        sb.append("], nativeParams = [");
        sb.append(adJs2NativeParams);
        sb.append("]");
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        try {
            videoAd = getVideoAd();
            try {
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "gsto2", "java/lang/Exception", ProfileManager.VERSION);
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 22, str, e, this.mEnterFrom);
                return "";
            }
        } catch (Exception e2) {
            e = e2;
            videoAd = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty("exciting_video_sp_default_table") && !TextUtils.isEmpty(str)) {
                z = true;
            } else {
                z = false;
            }
            if (z && (sharedPreferencesLIZ = C12XF.LIZ()) != null) {
                return sharedPreferencesLIZ.getString(str, "");
            }
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getStorage key is null? ");
        sb2.append(TextUtils.isEmpty(str));
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 22, StringBuilderCache.release(sb2), null, this.mEnterFrom);
        return "";
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void openFeedbackPanel(Context context, AdJs2NativeParams adJs2NativeParams, ICallback iCallback) throws JSONException {
        VideoAd videoAd;
        if (context != null && adJs2NativeParams != null && iCallback != null) {
            try {
                videoAd = getVideoAd();
                try {
                    new C21436418o3().LIZIZ(context, videoAd, iCallback);
                    AdLog.Log log = AdLog.get(videoAd);
                    log.tag("ad_web_sec");
                    log.event("otherclick");
                    log.refer("dislike_reason_button");
                    log.sendV3(context);
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "openFeedbackPanel", "java/lang/Exception", ProfileManager.VERSION);
                    ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 24, e.toString(), e, this.mEnterFrom);
                }
            } catch (Exception e2) {
                e = e2;
                videoAd = null;
            }
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void removeStorage(Context context, String str, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        VideoAd videoAd;
        SharedPreferences sharedPreferencesLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeStorage() called with: key = [");
        sb.append(str);
        sb.append("], nativeParams = [");
        sb.append(adJs2NativeParams);
        sb.append("]");
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        try {
            videoAd = getVideoAd();
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty("exciting_video_sp_default_table") && !TextUtils.isEmpty(str) && (sharedPreferencesLIZ = C12XF.LIZ()) != null) {
                        sharedPreferencesLIZ.edit().remove(str).apply();
                        return;
                    }
                    return;
                }
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 20, "removeStorage key is null", null, this.mEnterFrom);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "removeStorage", "java/lang/Exception", ProfileManager.VERSION);
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 20, str, e, this.mEnterFrom);
            }
        } catch (Exception e2) {
            e = e2;
            videoAd = null;
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void setStorage(Context context, JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        VideoAd videoAd;
        SharedPreferences sharedPreferencesLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStorage() called with: params = [");
        sb.append(jSONObject);
        sb.append("], nativeParams = [");
        sb.append(adJs2NativeParams);
        sb.append("]");
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        try {
            videoAd = getVideoAd();
            try {
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("key");
                    String strOptString2 = jSONObject.optString("value");
                    if (!TextUtils.isEmpty("exciting_video_sp_default_table") && !TextUtils.isEmpty(strOptString) && (sharedPreferencesLIZ = C12XF.LIZ()) != null) {
                        sharedPreferencesLIZ.edit().putString(strOptString, strOptString2).apply();
                        return;
                    }
                    return;
                }
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 21, "setStorage params is null", null, this.mEnterFrom);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "setStorage", "java/lang/Exception", ProfileManager.VERSION);
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 21, getParamOrExceptionStr(jSONObject, e), e, this.mEnterFrom);
            }
        } catch (Exception e2) {
            e = e2;
            videoAd = null;
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void openLink(Context context, JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        VideoAd videoAd = null;
        try {
            String strOptString = jSONObject.optString("open_url");
            String strOptString2 = jSONObject.optString("web_url");
            String strOptString3 = jSONObject.optString("web_title");
            String strOptString4 = jSONObject.optString("microapp_open_url");
            NativeSiteConfig nativeSiteConfigFromJson = NativeSiteConfig.fromJson(jSONObject.optString("native_site_config"));
            String strOptString5 = jSONObject.optString("native_site_ad_info");
            String strOptString6 = jSONObject.optString("app_data");
            String strOptString7 = jSONObject.optString("site_id");
            String strOptString8 = jSONObject.optString("track");
            WeChatMiniAppInfo weChatMiniAppInfoFromJson = WeChatMiniAppInfo.fromJson(jSONObject.optString("wc_miniapp_info"));
            List listLIZ = C101S.LIZ(jSONObject.optString("open_urls"));
            videoAd = this.mVideoCacheModel.getVideoAd();
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = jSONObject.optString("url");
            }
            RouterUtils.open(context, new RouterParams(videoAd, strOptString, strOptString2, strOptString3, strOptString4, nativeSiteConfigFromJson, strOptString5, strOptString6, strOptString7, weChatMiniAppInfoFromJson, strOptString8, Boolean.TRUE, listLIZ), this.mEnterFrom);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "openLink", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("openLink: ", e);
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 3, getParamOrExceptionStr(jSONObject, e), e, this.mEnterFrom);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void vibrate(android.content.Context r9, org.json.JSONObject r10, com.ss.android.ad.lynx.api.model.AdJs2NativeParams r11) throws org.json.JSONException {
        /*
            r8 = this;
            if (r9 == 0) goto La6
            if (r10 == 0) goto La6
            r5 = 0
            com.ss.android.excitingvideo.model.VideoAd r5 = r8.getVideoAd()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "type"
            java.lang.String r6 = r10.optString(r0)     // Catch: java.lang.Exception -> L88
            java.lang.String r0 = "duration"
            long r1 = r10.optLong(r0)     // Catch: java.lang.Exception -> L88
            int r3 = r6.hashCode()     // Catch: java.lang.Exception -> L88
            r0 = -1320294816(0xffffffffb14de660, float:-2.996238E-9)
            r4 = 1
            r7 = -1
            if (r3 == r0) goto L2e
            r0 = 3559837(0x36519d, float:4.988394E-39)
            if (r3 != r0) goto L38
            java.lang.String r0 = "tick"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L38
            goto L3a
        L2e:
            java.lang.String r0 = "oneshot"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L38
            r3 = 1
            goto L3b
        L38:
            r3 = -1
            goto L3b
        L3a:
            r3 = 0
        L3b:
            java.lang.String r0 = "vibrator"
            if (r3 == 0) goto L65
            if (r3 != r4) goto La6
            java.lang.Object r6 = r9.getSystemService(r0)     // Catch: java.lang.Exception -> L88
            boolean r0 = r6 instanceof android.os.Vibrator     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto La6
            android.os.Vibrator r6 = (android.os.Vibrator) r6     // Catch: java.lang.Exception -> L88
            if (r6 == 0) goto La6
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto La6
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L88
            r0 = 26
            if (r3 < r0) goto L61
            android.os.VibrationEffect r0 = android.os.VibrationEffect.createOneShot(r1, r7)     // Catch: java.lang.Exception -> L88
            r6.vibrate(r0)     // Catch: java.lang.Exception -> L88
            return
        L61:
            r6.vibrate(r1)     // Catch: java.lang.Exception -> L88
            return
        L65:
            java.lang.Object r2 = r9.getSystemService(r0)     // Catch: java.lang.Exception -> L88
            boolean r0 = r2 instanceof android.os.Vibrator     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto La6
            android.os.Vibrator r2 = (android.os.Vibrator) r2     // Catch: java.lang.Exception -> L88
            if (r2 == 0) goto La6
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L88
            r0 = 29
            if (r1 < r0) goto L80
            r0 = 2
            android.os.VibrationEffect r0 = android.os.VibrationEffect.createPredefined(r0)     // Catch: java.lang.Exception -> L88
            r2.vibrate(r0)     // Catch: java.lang.Exception -> L88
            return
        L80:
            r0 = 10
            r2.vibrate(r0)     // Catch: java.lang.Exception -> L88
            return
        L86:
            r4 = move-exception
            goto L89
        L88:
            r4 = move-exception
        L89:
            java.lang.String r3 = "c.s.a.exc.dyn23.br.AdJs2NativeImpl"
            java.lang.String r2 = "vib"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = r4.toString()
            int r1 = r8.mEnterFrom
            r0 = 27
            com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(r5, r0, r2, r4, r1)
            java.lang.String r0 = r4.getMessage()
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.dynamicad.bridge.AdJs2NativeImpl.vibrate(android.content.Context, org.json.JSONObject, com.ss.android.ad.lynx.api.model.AdJs2NativeParams):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00da A[Catch: Exception -> 0x01c3, TryCatch #4 {Exception -> 0x01c3, blocks: (B:7:0x00c0, B:9:0x00c6, B:11:0x00cc, B:13:0x00da, B:14:0x00df, B:16:0x00e8, B:18:0x0119, B:20:0x0120, B:22:0x012a, B:24:0x0138, B:23:0x0133), top: B:49:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e8 A[Catch: Exception -> 0x01c3, TryCatch #4 {Exception -> 0x01c3, blocks: (B:7:0x00c0, B:9:0x00c6, B:11:0x00cc, B:13:0x00da, B:14:0x00df, B:16:0x00e8, B:18:0x0119, B:20:0x0120, B:22:0x012a, B:24:0x0138, B:23:0x0133), top: B:49:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0119 A[Catch: Exception -> 0x01c3, TryCatch #4 {Exception -> 0x01c3, blocks: (B:7:0x00c0, B:9:0x00c6, B:11:0x00cc, B:13:0x00da, B:14:0x00df, B:16:0x00e8, B:18:0x0119, B:20:0x0120, B:22:0x012a, B:24:0x0138, B:23:0x0133), top: B:49:0x00c0 }] */
    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void downloadApp(android.content.Context r39, org.json.JSONObject r40, com.ss.android.ad.lynx.api.model.AdJs2NativeParams r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.dynamicad.bridge.AdJs2NativeImpl.downloadApp(android.content.Context, org.json.JSONObject, com.ss.android.ad.lynx.api.model.AdJs2NativeParams):void");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.18o9, X.18oA] */
    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void copyToClipboard(Context context, JSONObject jSONObject, ICallback iCallback, final AdJs2NativeParams adJs2NativeParams) throws JSONException {
        Object adObject;
        VideoCacheModel videoCacheModel;
        AdJs2NativeModel js2NativeModel;
        final int i = this.mEnterFrom;
        ?? r4 = new AbstractC21437018o9(i, adJs2NativeParams) { // from class: X.18oA
            public final void LIZIZ(Context context2, JSONObject jSONObject2, ICallback iCallback2) {
                if (context2 != null && iCallback2 != null) {
                    if (jSONObject2 == null) {
                        AbstractC21437018o9.LIZ(this, iCallback2, 0, "params is empty");
                        return;
                    }
                    String content = jSONObject2.optString(MiPushMessage.KEY_CONTENT);
                    if (content != null && content.length() != 0) {
                        InterfaceC822190W7a interfaceC822190W7a = (InterfaceC822190W7a) BDAServiceManager.getService(InterfaceC822190W7a.class, null);
                        if (interfaceC822190W7a == null) {
                            interfaceC822190W7a = new InterfaceC822190W7a() { // from class: X.0W7G
                                @Override // X.InterfaceC822190W7a
                                public final void LIZ(Context context3, String content2) {
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                    Intrinsics.checkNotNullParameter(content2, "content");
                                    Object systemService = context3.getSystemService("clipboard");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) systemService, ClipData.newPlainText(content2, content2));
                                }
                            };
                        }
                        Intrinsics.checkNotNullExpressionValue(content, "content");
                        interfaceC822190W7a.LIZ(context2, content);
                        AbstractC21437018o9.LIZ(this, iCallback2, 1, "");
                        return;
                    }
                    AbstractC21437018o9.LIZ(this, iCallback2, 0, "content is empty");
                }
            }
        };
        try {
            r4.LIZIZ(context, jSONObject, iCallback);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.BaseLynxCallbackBridgeMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            if (iCallback != null) {
                AbstractC21437018o9.LIZ(r4, iCallback, -1, e.toString());
            }
            AdJs2NativeParams adJs2NativeParams2 = r4.LIZ;
            VideoAd videoAd = null;
            if (adJs2NativeParams2 != null && (js2NativeModel = adJs2NativeParams2.getJs2NativeModel()) != null) {
                adObject = js2NativeModel.getAdObject();
            } else {
                adObject = null;
            }
            if ((adObject instanceof VideoCacheModel) && (videoCacheModel = (VideoCacheModel) adObject) != null) {
                videoAd = videoCacheModel.getVideoAd();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception: ");
            sb.append(e);
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 28, StringBuilderCache.release(sb), e, r4.LIZIZ);
            RewardLogUtils.debug(e.getMessage());
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void fetch(Context context, JSONObject jSONObject, IPromise iPromise, final AdJs2NativeParams adJs2NativeParams) throws JSONException {
        Object adObject;
        VideoCacheModel videoCacheModel;
        AdJs2NativeModel js2NativeModel;
        final int i = this.mEnterFrom;
        AbstractC21461818s9 abstractC21461818s9 = new AbstractC21461818s9(i, adJs2NativeParams) { // from class: X.18s8
        };
        try {
            C21435318ns.LIZ(jSONObject, iPromise);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.BaseLynxPromiseBridgeMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            if (iPromise != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception: ");
                sb.append(e);
                iPromise.reject(GeckoXAdapter.INVALID_BUCKET_ID, StringBuilderCache.release(sb));
            }
            AdJs2NativeParams adJs2NativeParams2 = abstractC21461818s9.LIZ;
            VideoAd videoAd = null;
            if (adJs2NativeParams2 != null && (js2NativeModel = adJs2NativeParams2.getJs2NativeModel()) != null) {
                adObject = js2NativeModel.getAdObject();
            } else {
                adObject = null;
            }
            if ((adObject instanceof VideoCacheModel) && (videoCacheModel = (VideoCacheModel) adObject) != null) {
                videoAd = videoCacheModel.getVideoAd();
            }
            ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 17, e.toString(), e, abstractC21461818s9.LIZIZ);
            RewardLogUtils.debug(e.getMessage());
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void enterLive(Context context, View view, JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterLive() called with: params = [");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        sb.append("]");
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        VideoAd videoAd = null;
        try {
            VideoAd videoAd2 = this.mVideoCacheModel.getVideoAd();
            try {
                if (videoAd2 instanceof LiveAd) {
                    C21482718vW liveAdManager = this.mVideoCacheModel.getLiveAdManager();
                    if (liveAdManager != null && liveAdManager.LIZ(ToolUtils.getActivity(context), jSONObject, view)) {
                        ExcitingSdkMonitorUtils.monitorLogInfo(videoAd2, 29, "openLive success", null, this.mEnterFrom);
                        return;
                    }
                    ILiveService iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class);
                    if (iLiveService != null && iLiveService.openLive(ToolUtils.getActivity(context), (LiveAd) videoAd2, jSONObject, null, null, view)) {
                        ExcitingSdkMonitorUtils.monitorLogInfo(videoAd2, 29, "openLive success", null, this.mEnterFrom);
                        return;
                    }
                }
                ExcitingSdkMonitorUtils.monitorLogInfo(videoAd2, 29, "openLive failed", null, this.mEnterFrom);
            } catch (Exception e) {
                e = e;
                videoAd = videoAd2;
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "enliv", "java/lang/Exception", ProfileManager.VERSION);
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 29, e.toString(), e, this.mEnterFrom);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.ss.android.ad.lynx.api.IJs2NativeListener
    public void track(Context context, boolean z, JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams) throws JSONException {
        String strOptString;
        String strOptString2;
        VideoAd videoAd = null;
        try {
            VideoAd videoAd2 = this.mVideoCacheModel.getVideoAd();
            if (videoAd2 == null) {
                try {
                    videoAd2 = getVideoAd();
                } catch (Exception e) {
                    e = e;
                    videoAd = videoAd2;
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdJs2NativeImpl", "tra", "java/lang/Exception", ProfileManager.VERSION);
                    RewardLogUtils.error("track: ", e);
                    ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 1, getParamOrExceptionStr(jSONObject, e), e, this.mEnterFrom);
                    return;
                }
            }
            if (!z) {
                String strOptString3 = jSONObject.optString("tag");
                strOptString = jSONObject.optString("label");
                strOptString2 = jSONObject.optString("refer");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
                jSONObject.remove("tag");
                jSONObject.remove("label");
                jSONObject.remove("refer");
                jSONObject.remove("ad_extra_data");
                C21467018sz.LIZ(videoAd2, strOptString, jSONObjectOptJSONObject);
                AdLog.Log log = AdLog.get(videoAd2);
                log.tag(strOptString3);
                log.label(strOptString);
                log.refer(strOptString2);
                log.adExtraData(jSONObjectOptJSONObject);
                log.param(jSONObject);
                log.isDynamicStyle(true);
                log.sendV1(context);
            } else {
                strOptString = jSONObject.optString("event");
                strOptString2 = jSONObject.optString("refer");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ad_extra_data");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                C21467018sz.LIZ(videoAd2, strOptString, jSONObjectOptJSONObject2);
                if (jSONObject.optInt("non_ad_event", 0) == 1) {
                    AdLog.Log log2 = AdLog.get();
                    log2.event(strOptString);
                    log2.param(jSONObject);
                    log2.sendV3(context, false);
                } else {
                    AdLog.Log log3 = AdLog.get(videoAd2);
                    log3.event(strOptString);
                    log3.param(jSONObject);
                    log3.isDynamicStyle(true);
                    log3.adExtraData(jSONObjectOptJSONObject2);
                    log3.sendV3(context);
                }
            }
            if (TextUtils.equals(strOptString, "click") || TextUtils.equals(strOptString, "realtime_click")) {
                sendClickTrackUrl(videoAd2);
                onCommonWebviewClicked();
                IAdClickEventSendListener iAdClickEventSendListener = this.mAdClickEventSendListener;
                if (iAdClickEventSendListener != null) {
                    iAdClickEventSendListener.onAdClickSend(strOptString2);
                }
                ExcitingSdkMonitorUtils.monitorUserIndicator(videoAd2, "bdar_click", strOptString2);
            }
            if (TextUtils.equals(strOptString, "show")) {
                sendShowTrackUrl(videoAd2);
                ExcitingSdkMonitorUtils.monitorUserIndicator(videoAd2, "bdar_show_event", null);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
