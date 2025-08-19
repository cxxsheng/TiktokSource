package com.bytedance.ug.sdk.luckydog.business.keep;

import X.C1153190g0Q;
import X.C1153340g0f;
import X.C1153370g0i;
import X.C1153440g0p;
import X.C1153460g0r;
import X.C1153720g1H;
import X.C1153760g1L;
import X.C1153780g1N;
import X.C1153790g1O;
import X.C1153810g1Q;
import X.C1153820g1R;
import X.C1153860g1V;
import X.C2352481Gw7;
import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.callback.Callback;
import com.bytedance.ug.sdk.luckydog.api.callback.CallbackCenter;
import com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogTabStatusObserver;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig;
import com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.time.TimeJumpEvent;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.business.bridge.xbridge.LuckycatStartLocation;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class LuckyBusinessImpl implements ILuckyBusinessApi {
    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void refreshTabView() {
        C1153820g1R.LIZ.LJJ(false);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public List<Class<? extends XBridgeMethod>> getXBridge() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LuckycatStartLocation.class);
        arrayList.add(C1153190g0Q.class);
        arrayList.add(C1153340g0f.class);
        arrayList.add(C1153440g0p.class);
        arrayList.add(C1153460g0r.class);
        return arrayList;
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void removeAllTabStatusObserver() {
        C1153860g1V c1153860g1V = C1153810g1Q.LIZ;
        synchronized (c1153860g1V) {
            LuckyDogLogger.i("LuckyDogTabStatusManager", "removeAllTabStatusObserver() called");
            c1153860g1V.LIZ.clear();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void innerInit() {
        final C2352481Gw7 c2352481Gw7 = C1153820g1R.LIZ;
        synchronized (c2352481Gw7) {
            if (LuckyDogApiConfigManager.INSTANCE.isForbidTabView()) {
                LuckyDogLogger.i("LuckyDogTabViewManager", "init(); 宿主设置禁用底tab");
                return;
            }
            if (c2352481Gw7.a) {
                return;
            }
            c2352481Gw7.a = true;
            LuckyDogLogger.i("LuckyDogTabViewManager", "init() is called");
            CallbackCenter.register(new Callback<TimeJumpEvent>() { // from class: X.0g1I
                @Override // com.bytedance.ug.sdk.luckydog.api.callback.Callback
                public final void onCall(TimeJumpEvent timeJumpEvent) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TimeJumpEvent() event.intervalDiff = ");
                    sb.append(timeJumpEvent.intervalDiff);
                    LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb));
                    c2352481Gw7.LJJ(false);
                }
            });
            ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
            if (iLuckyDogSettingsService != null) {
                ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
                iLuckyDogSettingsService.registerUpdateSettingFinishHandler(channel, new IUpdateSettingFinishListener() { // from class: X.0g1J
                    @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener
                    public final void onUpdateSettingFinish(ILuckyDogCommonSettingsService.Channel channel2, boolean z) {
                        C2352481Gw7 c2352481Gw72 = c2352481Gw7;
                        c2352481Gw72.getClass();
                        if (z) {
                            LuckyDogLogger.i("LuckyDogTabViewManager", "onSettingsUpdate()，检查更新底Tab");
                            c2352481Gw72.LJJ(true);
                        }
                    }
                });
                c2352481Gw7.LJJ(iLuckyDogSettingsService.firstSettingHasRequestBack(channel));
            }
            LifecycleSDK.registerAppLifecycleCallback(c2352481Gw7);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void removeShakeListener(String str) {
        C1153370g0i.LIZ.LIZJ(str);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void addTabStatusObserver(final ILuckyDogTabStatusObserver iLuckyDogTabStatusObserver) {
        C1153860g1V c1153860g1V = C1153810g1Q.LIZ;
        synchronized (c1153860g1V) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addTabStatusObserver() called with: observer = [");
            sb.append(iLuckyDogTabStatusObserver);
            sb.append("]");
            LuckyDogLogger.i("LuckyDogTabStatusManager", StringBuilderCache.release(sb));
            if (iLuckyDogTabStatusObserver == null) {
                return;
            }
            if (c1153860g1V.LIZ.contains(iLuckyDogTabStatusObserver)) {
                LuckyDogLogger.i("LuckyDogTabStatusManager", "addTabStatusObserver() 已包含observer");
                return;
            }
            c1153860g1V.LIZ.add(iLuckyDogTabStatusObserver);
            if (c1153860g1V.LIZJ) {
                c1153860g1V.LIZIZ.post(new Runnable() { // from class: X.0g1T
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LuckyDogLogger.i("LuckyDogTabStatusManager", "addTabStatusObserver run() called");
                        iLuckyDogTabStatusObserver.updateTabView(C1153820g1R.LIZ.b);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void onTokenSuccess(boolean z) {
        C1153790g1O c1153790g1O = C1153780g1N.LIZ;
        if (!c1153790g1O.d) {
            c1153790g1O.d = true;
            if (LuckyDogApiConfigManager.INSTANCE.isForbidGlobalShake()) {
                LuckyDogLogger.i("GlobalShakeDetectorManager", "tryStartGlobalDetector() 宿主设置禁用了，返回");
                return;
            }
            C1153720g1H c1153720g1H = C1153370g0i.LIZ;
            c1153720g1H.getClass();
            C1153760g1L c1153760g1LLIZIZ = C1153720g1H.LIZIZ();
            if (c1153760g1LLIZIZ != null) {
                if (c1153760g1LLIZIZ.LIZIZ() == 1) {
                    LuckyDogLogger.i("GlobalShakeDetectorManager", "tryStartGlobalDetector() 开关关闭，return");
                    return;
                } else if (c1153760g1LLIZIZ.LIZJ() > 0) {
                    c1153790g1O.c = c1153760g1LLIZIZ.LIZJ();
                }
            }
            LifecycleSDK.registerAppLifecycleCallback(c1153790g1O);
            c1153720g1H.LIZ("global", 0, c1153790g1O);
            LuckyDogLogger.i("GlobalShakeDetectorManager", "tryStartGlobalDetector() 开启全局监听摇一摇");
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public void registerBridgeV3(WebView webView, Lifecycle lifecycle) {
        if (webView != null) {
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new IShakeListener() { // from class: X.0g0R
                @Override // com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener
                public final void hearShake() {
                    LuckyDogLogger.i("LuckycatSubscribeShakeModule", "hearShake() on call");
                    C1153010g08.LIZIZ("luckycatOnShake", new JSONObject());
                }

                @BridgeMethod("luckycatSubscribeShake")
                public final void subscribeShake(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("type") int i, @BridgeParam("business_id") String str) {
                    if (iBridgeContext != null) {
                        C1153300g0b.onShakeBridgeEvent(str, "luckycatSubscribeShake", "h5");
                        if (C1153370g0i.LIZ.LIZ(str, i, this)) {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                        } else {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "failed"));
                        }
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g0g
                @BridgeMethod("luckycatUnSubscribeShake")
                public final void unsubscribeShake(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("business_id") String str) {
                    if (iBridgeContext != null) {
                        C1153370g0i.LIZ.LIZJ(str);
                        C1153300g0b.onShakeBridgeEvent(str, "luckycatUnSubscribeShake", "h5");
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g0n
                @BridgeMethod("luckycatStartLocation")
                public final void startLocation(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("business_id") final String str) {
                    if (iBridgeContext != null) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                        ILocationCallback iLocationCallback = new ILocationCallback() { // from class: X.0g0l
                            @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback
                            public final void onSuccess() {
                                C1153300g0b.onShakeEvent(str, "success", System.currentTimeMillis() - jCurrentTimeMillis);
                                iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                            }

                            @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback
                            public final void onFail(String str2, String str3) {
                                C1153300g0b.onShakeEvent(str, "fail", System.currentTimeMillis() - jCurrentTimeMillis);
                                iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, str3));
                            }
                        };
                        ILuckyDogShakeConfig iLuckyDogShakeConfig = luckyDogSDKConfigManager.LIZIZ;
                        if (iLuckyDogShakeConfig != null) {
                            iLuckyDogShakeConfig.startShakeUpload(str, iLocationCallback);
                        }
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g0q
                @BridgeMethod("luckycatStartScanTask")
                public final void startScanTask(@BridgeContext IBridgeContext iBridgeContext) {
                    if (iBridgeContext != null) {
                        C1153300g0b.onShakeBridgeEvent("", "luckycatStartScanTask", "h5");
                        ILuckyDogShakeConfig iLuckyDogShakeConfig = C1146870fqE.LIZ.LIZIZ;
                        if (iLuckyDogShakeConfig != null) {
                            iLuckyDogShakeConfig.startScanTask();
                        }
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g0s
                @BridgeMethod("luckycatStopScanTask")
                public final void startScanTask(@BridgeContext IBridgeContext iBridgeContext) {
                    if (iBridgeContext != null) {
                        C1153300g0b.onShakeBridgeEvent("", "luckycatStopScanTask", "h5");
                        ILuckyDogShakeConfig iLuckyDogShakeConfig = C1146870fqE.LIZ.LIZIZ;
                        if (iLuckyDogShakeConfig != null) {
                            iLuckyDogShakeConfig.stopScanTask();
                        }
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                    }
                }
            }, webView);
            JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
            jsBridgeManager.registerJsBridgeWithWebView(new Object() { // from class: X.1Gr4
                /* JADX WARN: Type inference failed for: r12v0, types: [X.1Gr5] */
                @BridgeMethod("luckydogOperateAudio")
                public final void handleOperateAudio(@BridgeParam("type") String str, @BridgeParam("url") final String str2, @BridgeParam("is_focus") final boolean z, @BridgeParam("is_loop") boolean z2, @BridgeContext final IBridgeContext iBridgeContext) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
                    MediaPlayer mediaPlayer;
                    Pair<MediaPlayer, C2349281Gqx> pair;
                    MediaPlayer mediaPlayer2;
                    if (iBridgeContext != null) {
                        if (TextUtils.isEmpty(str)) {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "type is null"));
                            return;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "audioUrl is null"));
                            return;
                        }
                        if (str != null) {
                            int iHashCode = str.hashCode();
                            if (iHashCode != 3443508) {
                                if (iHashCode != 3540994) {
                                    if (iHashCode == 106440182 && str.equals("pause")) {
                                        C2349311Gr0.LIZ.getClass();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("pauseAudio url: ");
                                        sb.append(str2);
                                        LuckyDogLogger.i("LuckyDogAudioManager", StringBuilderCache.release(sb));
                                        ConcurrentHashMap<String, Pair<MediaPlayer, C2349281Gqx>> concurrentHashMap = C2349271Gqw.a;
                                        if (concurrentHashMap.containsKey(str2) && (pair = concurrentHashMap.get(str2)) != null && (mediaPlayer2 = (MediaPlayer) pair.first) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer2);
                                        }
                                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "pause audio success"));
                                        return;
                                    }
                                } else if (str.equals("stop")) {
                                    C2349311Gr0.LIZ.getClass();
                                    C2349271Gqw.LJIJ(str2);
                                    iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "stop audio success"));
                                    return;
                                }
                            } else if (str.equals("play")) {
                                final C2349271Gqw c2349271Gqw = C2349311Gr0.LIZ;
                                final Activity activity = iBridgeContext.getActivity();
                                final ?? r12 = new InterfaceC2349331Gr2() { // from class: X.1Gr5
                                    @Override // X.InterfaceC2349331Gr2
                                    public final void onResult(boolean z3, String str3) {
                                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(z3 ? 1 : 0, null, str3));
                                    }
                                };
                                c2349271Gqw.getClass();
                                if (activity != null && !TextUtils.isEmpty(str2)) {
                                    Pair<MediaPlayer, C2349281Gqx> pair2 = C2349271Gqw.a.get(str2);
                                    if (pair2 != null && (mediaPlayer = (MediaPlayer) pair2.first) != null) {
                                        C2349281Gqx c2349281Gqx = (C2349281Gqx) pair2.second;
                                        if (c2349281Gqx != null) {
                                            C2349271Gqw.LJIJI(activity, c2349281Gqx, mediaPlayer);
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
                                        r12.onResult(true, "play audio success");
                                        return;
                                    }
                                    try {
                                        final MediaPlayer mediaPlayer3 = new MediaPlayer();
                                        Uri uri = Uri.parse(str2);
                                        String geckoResPath = ResLoadManager.getGeckoResPath(str2);
                                        if (!TextUtils.isEmpty(geckoResPath)) {
                                            uri = Uri.parse(geckoResPath);
                                        }
                                        mediaPlayer3.setDataSource(activity, uri);
                                        mediaPlayer3.setAudioStreamType(3);
                                        mediaPlayer3.setLooping(z2);
                                        mediaPlayer3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1Gr3
                                            @Override // android.media.MediaPlayer.OnPreparedListener
                                            public final void onPrepared(MediaPlayer mediaPlayer4) throws IllegalStateException {
                                                C2349281Gqx c2349281Gqx2;
                                                if (z) {
                                                    c2349281Gqx2 = new C2349281Gqx();
                                                    C2349271Gqw c2349271Gqw2 = c2349271Gqw;
                                                    Context context = activity;
                                                    c2349271Gqw2.getClass();
                                                    C2349271Gqw.LJIJI(context, c2349281Gqx2, mediaPlayer4);
                                                } else {
                                                    c2349281Gqx2 = null;
                                                }
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer4);
                                                C2349271Gqw.a.put(str2, new Pair<>(mediaPlayer3, c2349281Gqx2));
                                                InterfaceC2349331Gr2 interfaceC2349331Gr2 = r12;
                                                if (interfaceC2349331Gr2 != null) {
                                                    interfaceC2349331Gr2.onResult(true, "play audio success");
                                                }
                                            }
                                        });
                                        mediaPlayer3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1Gr6
                                            @Override // android.media.MediaPlayer.OnCompletionListener
                                            public final void onCompletion(MediaPlayer mediaPlayer4) {
                                                C2349271Gqw c2349271Gqw2 = c2349271Gqw;
                                                String str3 = str2;
                                                c2349271Gqw2.getClass();
                                                C2349271Gqw.LJIJ(str3);
                                            }
                                        });
                                        mediaPlayer3.prepareAsync();
                                        return;
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.au.LuckyDogAudioManager", "playAudio", "java/io/IOException", ProfileManager.VERSION);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("playAudio meet IOException");
                                        sb2.append(e);
                                        LuckyDogLogger.e("LuckyDogAudioManager", StringBuilderCache.release(sb2));
                                        r12.onResult(false, "IOException");
                                        return;
                                    }
                                }
                                r12.onResult(false, "context or audioUrl is null");
                                return;
                            }
                        }
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "type is invalid"));
                    }
                }
            }, webView);
            jsBridgeManager.registerJsEvent("luckycatOnShake", "protected");
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi
    public boolean addShakeListener(String str, int i, IShakeListener iShakeListener) {
        return C1153370g0i.LIZ.LIZ(str, i, iShakeListener);
    }
}
