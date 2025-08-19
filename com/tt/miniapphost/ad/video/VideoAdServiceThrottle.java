package com.tt.miniapphost.ad.video;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.ad.ctrl.AbsMiniAppAdService;
import com.tt.miniapphost.ad.ctrl.video.IVideoService;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;
import com.tt.miniapphost.ad.video.handler.AbsAdHandler;
import com.tt.miniapphost.ad.video.handler.SidebarRevisitAdHandler;
import com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VideoAdServiceThrottle extends AbsMiniAppAdService implements IVideoService {
    public final AtomicBoolean isShowEnded;
    public volatile boolean mAdCreated;
    public final VideoServiceImpl mServiceImpl;

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public boolean isShowingVideoAd() {
        return this.mServiceImpl.isShowingVideoAd();
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public boolean onBackPressed() {
        return this.mServiceImpl.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$showAfterRequest$0(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        showAfterRequestCSJ(miniAppAdModel, adCallback);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$showAfterRequest$1(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        showAfterRequestCSJ(miniAppAdModel, adCallback);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$showAfterRequest$2(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        showAfterRequestSimple(miniAppAdModel, adCallback);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$showAfterRequest$3(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        showAfterRequestSimple(miniAppAdModel, adCallback);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$showAfterRequest$4(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        showAfterRequestCSJ(miniAppAdModel, adCallback);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$showAfterRequest$5(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        showAfterRequestSimple(miniAppAdModel, adCallback);
        return Boolean.TRUE;
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public void createVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (isInvalidAdCall(miniAppAdModel, adCallback)) {
            return;
        }
        adCallback.onSuccess();
        miniAppAdModel.onAdStateChanged("loaded", new JSONObject());
    }

    public static IVideoService newVideoAdService(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        boolean z;
        BdpAppContext appContext;
        if (callback != null && (appContext = callback.getAppContext()) != null && SettingsDAO.getInt(appContext.getApplicationContext(), 1, Settings.BDP_AD_REQUEST_BIND, Settings.BdpAdRequestBind.VIDEO) == 0) {
            z = false;
        } else {
            z = true;
        }
        VideoServiceImpl videoServiceImpl = new VideoServiceImpl(miniAppAdManagerImpl, callback);
        if (!z) {
            return videoServiceImpl;
        }
        BdpLogger.i("G_Ad.Video.Throttle", "VideoAdService use Throttle");
        return new VideoAdServiceThrottle(videoServiceImpl, miniAppAdManagerImpl, callback);
    }

    private void showAfterRequestCSJ(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (TextUtils.isEmpty(miniAppAdModel.csjadUnitId) || !this.isShowEnded.getAndSet(false)) {
            return;
        }
        AdCallback.AdCallbackProxy adCallbackProxy = new AdCallback.AdCallbackProxy(adCallback) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.5
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onContextException();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onNotSupported();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported(String str) {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onNotSupported(str);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, String str, Throwable th, int i2, String str2) {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onFailure(i, str, th, i2, str2);
            }
        };
        this.mServiceImpl.operatePangleVideoView(new MiniAppAdModelProxy(miniAppAdModel) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.6
            @Override // com.tt.miniapphost.ad.video.MiniAppAdModelProxy, com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel
            public void onAdStateChanged(String str, JSONObject jSONObject) {
                if ("close".equals(str) || "error".equals(str)) {
                    VideoAdServiceThrottle.this.isShowEnded.set(true);
                }
                super.onAdStateChanged(str, jSONObject);
            }
        }, adCallbackProxy);
    }

    private void showAfterRequestSimple(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (!this.isShowEnded.getAndSet(false)) {
            return;
        }
        final AdCallback.AdCallbackProxy adCallbackProxy = new AdCallback.AdCallbackProxy(adCallback) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.7
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onContextException();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onNotSupported();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported(String str) {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onNotSupported(str);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, String str, Throwable th, int i2, String str2) {
                VideoAdServiceThrottle.this.isShowEnded.set(true);
                super.onFailure(i, str, th, i2, str2);
            }
        };
        final MiniAppAdModelProxy miniAppAdModelProxy = new MiniAppAdModelProxy(miniAppAdModel) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.8
            @Override // com.tt.miniapphost.ad.video.MiniAppAdModelProxy, com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel
            public void onAdStateChanged(String str, JSONObject jSONObject) {
                if ("close".equals(str) || "error".equals(str)) {
                    VideoAdServiceThrottle.this.isShowEnded.set(true);
                }
                super.onAdStateChanged(str, jSONObject);
            }
        };
        MiniAppAdModel miniAppAdModel2 = new MiniAppAdModel(miniAppAdModel) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.9
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel
            public void onAdStateChanged(String str, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAdStateChange adUnitId=");
                sb.append(this.adUnitId);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("state=");
                sb2.append(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("data=");
                sb3.append(jSONObject);
                BdpLogger.i("MiniAppAdModel", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
                if ("loaded".equals(str)) {
                    VideoAdServiceThrottle.this.mServiceImpl.operateVideoAd(miniAppAdModelProxy, adCallbackProxy);
                    return;
                }
                if ("close".equals(str) || "error".equals(str)) {
                    VideoAdServiceThrottle.this.isShowEnded.set(true);
                }
                if ("error".equals(str)) {
                    JSONObject json = new SandboxJsonObject(jSONObject).toJson();
                    adCallbackProxy.onFailure(json.optInt("errCode", 1003), json.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "no ad data"), json.optInt("errorCode", 7), json.optString("errorType", "F"));
                }
                miniAppAdModelProxy.onAdStateChanged(str, jSONObject);
            }
        };
        if (!this.mAdCreated) {
            this.mServiceImpl.createVideoAd(miniAppAdModel2, new AdCallback.AdCallbackProxy(adCallbackProxy) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.10
                @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                public void onSuccess(String str) {
                    VideoAdServiceThrottle.this.mAdCreated = true;
                    BdpLogger.i("G_Ad.Video.Throttle", "show trigger create/request success");
                }
            });
        } else {
            miniAppAdModel2.type = TrackLoadSettingsAtom.TYPE;
            this.mServiceImpl.operateVideoAd(miniAppAdModel2, new AdCallback.AdCallbackProxy(adCallbackProxy) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.11
                @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                public void onSuccess(String str) {
                    BdpLogger.i("G_Ad.Video.Throttle", "show trigger load/request success");
                }
            });
        }
    }

    private boolean isInvalidAdCall(MiniAppAdModel miniAppAdModel, AdCallback adCallback) throws JSONException {
        if (!(getActivity() instanceof FragmentActivity)) {
            adCallback.onNotSupported("!(activity instanceof FragmentActivity)");
            return true;
        }
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(miniAppAdModel.adUnitId, this.mServiceImpl.getAdType());
        if (!adResultModelCheckAdUnitId.isValid) {
            miniAppAdModel.onAdError(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            if (adResultModelCheckAdUnitId.code != 1006) {
                ((AdEventService) BdpManager.getInst().getService(AdEventService.class)).invalidAdUnitid(getAppContext(), this.mServiceImpl.getAdType().getStrType(), miniAppAdModel.adUnitId, adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message);
            }
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public void operateVideoAd(final MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (TextUtils.equals(miniAppAdModel.type, TrackLoadSettingsAtom.TYPE)) {
            adCallback.onSuccess();
            miniAppAdModel.onAdStateChanged("loaded", new JSONObject());
            return;
        }
        if (TextUtils.equals(miniAppAdModel.type, "destroy")) {
            this.mServiceImpl.operateVideoAd(miniAppAdModel, adCallback);
            this.mAdCreated = false;
            return;
        }
        MiniAppAdModelProxy miniAppAdModelProxy = new MiniAppAdModelProxy(miniAppAdModel);
        if (VideoAdEarnCoinsBusiness.Companion.settingsEarnCoinsEnable(getAppContext().getAppInfo().getLaunchFrom())) {
            miniAppAdModelProxy = new MiniAppAdModelProxy(miniAppAdModel) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.1
                @Override // com.tt.miniapphost.ad.video.MiniAppAdModelProxy, com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel
                public void onAdStateChanged(String str, JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject != null) {
                        try {
                            jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.vi.VideoAdServiceThrottle$1", "onAdStateChanged", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MiniAppAdModel", e);
                        }
                    }
                    jSONObject2.put("mpId", VideoAdServiceThrottle.this.getAppContext().getAppInfo().getAppId());
                    jSONObject2.put("adunitId", miniAppAdModel.adUnitId);
                    VideoAdEarnCoinsBusiness.Companion.onAdStateChanged(str, jSONObject2);
                    super.onAdStateChanged(str, jSONObject);
                }
            };
        }
        if (isInvalidAdCall(miniAppAdModelProxy, adCallback)) {
            return;
        }
        if (TextUtils.equals(miniAppAdModelProxy.type, "show")) {
            showAfterRequest(miniAppAdModelProxy, adCallback);
        } else {
            this.mServiceImpl.operateVideoAd(miniAppAdModelProxy, adCallback);
        }
    }

    private void showAfterRequest(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        boolean z = !TextUtils.isEmpty(miniAppAdModel.csjadUnitId);
        BdpAppContext appContext = getAppContext();
        AbsAdHandler absAdHandler = new AbsAdHandler(appContext, miniAppAdModel, adCallback) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.2
        };
        if (z) {
            int i = miniAppAdModel.csjadUnitIdFrom;
            if (i == 0) {
                absAdHandler.setAction(new Function2() { // from class: X.0JIE
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return this.a.lambda$showAfterRequest$0((MiniAppAdModel) obj, (AdCallback) obj2);
                    }
                });
            } else if (i == 3) {
                absAdHandler.setAction(new Function2() { // from class: X.0JIF
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return this.a.lambda$showAfterRequest$1((MiniAppAdModel) obj, (AdCallback) obj2);
                    }
                });
                absAdHandler.addHandlerAtLast(new AbsAdHandler(appContext, miniAppAdModel, adCallback, new Function2() { // from class: X.0JIG
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return this.a.lambda$showAfterRequest$2((MiniAppAdModel) obj, (AdCallback) obj2);
                    }
                }) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.3
                });
                absAdHandler.addHandlerAtLast(new SidebarRevisitAdHandler(appContext, miniAppAdModel, adCallback));
                absAdHandler.addHandlerAtLast(new VideoAdShareBusiness(appContext, miniAppAdModel, adCallback));
            } else if (i == 2) {
                absAdHandler.setAction(new Function2() { // from class: X.0JIH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return this.a.lambda$showAfterRequest$3((MiniAppAdModel) obj, (AdCallback) obj2);
                    }
                });
                absAdHandler.addHandlerAtLast(new AbsAdHandler(appContext, miniAppAdModel, adCallback, new Function2() { // from class: X.0JII
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return this.a.lambda$showAfterRequest$4((MiniAppAdModel) obj, (AdCallback) obj2);
                    }
                }) { // from class: com.tt.miniapphost.ad.video.VideoAdServiceThrottle.4
                });
                absAdHandler.addHandlerAtLast(new SidebarRevisitAdHandler(appContext, miniAppAdModel, adCallback));
                absAdHandler.addHandlerAtLast(new VideoAdShareBusiness(appContext, miniAppAdModel, adCallback));
            }
        } else {
            absAdHandler.setAction(new Function2() { // from class: X.0JIJ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return this.a.lambda$showAfterRequest$5((MiniAppAdModel) obj, (AdCallback) obj2);
                }
            });
            absAdHandler.addHandlerAtLast(new SidebarRevisitAdHandler(appContext, miniAppAdModel, adCallback));
            absAdHandler.addHandlerAtLast(new VideoAdShareBusiness(appContext, miniAppAdModel, adCallback));
        }
        absAdHandler.triggerHandleDirectly();
    }

    public VideoAdServiceThrottle(VideoServiceImpl videoServiceImpl, MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        super(miniAppAdManagerImpl, callback);
        this.isShowEnded = new AtomicBoolean(true);
        this.mServiceImpl = videoServiceImpl;
    }
}
