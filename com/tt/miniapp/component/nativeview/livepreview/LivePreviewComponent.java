package com.tt.miniapp.component.nativeview.livepreview;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.component.nativeview.api.LivePreviewWrap;
import com.tt.miniapp.component.nativeview.api.LivePreviewWrapBuilder;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback;
import com.tt.miniapp.component.nativeview.livepreview.delegate.LivePlayerComponentDelegate;
import com.tt.miniapp.component.nativeview.livepreview.event.LivePreviewEvents;
import com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LivePreviewComponent extends StatefulNativeComponent {
    public static final Companion Companion = new Companion();
    public boolean isLivePlayerPlaying;
    public LivePlayerComponentDelegate livePlayerComponentDelegate;
    public LivePreviewView livePreviewView;
    public LivePreviewWrap livePreviewWrap;
    public Runnable mLivePlayerStateRunnable;
    public boolean mPagePause;
    public volatile AudioStatus oldAudioStatus;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void destroy() {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponent = ((NativeComponentService) getMiniAppContext().getService(NativeComponentService.class)).destroyComponent(getComponentId(), null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, ");
        sb.append(extendOperateResultDestroyComponent.getResultType());
        sb.append(", ");
        sb.append(extendOperateResultDestroyComponent.getFailType());
        BdpLogger.i("api_LivePreviewComponent", StringBuilderCache.release(sb));
    }

    public final void onAudioStatusChangeWrap() {
        AudioStatus.AudioStatusState audioStatusState;
        String strValueOf;
        AudioStatus.AudioStatusState audioStatusState2;
        String str;
        if (this.livePlayerComponentDelegate == null) {
            return;
        }
        if (this.oldAudioStatus == null) {
            AudioStatus audioStatus = new AudioStatus();
            audioStatus.audioType = AudioStatus.AudioType.COMPONENT;
            if (!TextUtils.isEmpty(getEmbedId())) {
                strValueOf = getEmbedId();
            } else {
                strValueOf = String.valueOf(getComponentId());
            }
            audioStatus.componentId = strValueOf;
            audioStatus.componentName = getComponentName();
            if (this.isLivePlayerPlaying) {
                audioStatusState2 = AudioStatus.AudioStatusState.PLAYING;
            } else {
                audioStatusState2 = AudioStatus.AudioStatusState.PAUSE;
            }
            audioStatus.state = audioStatusState2;
            BDPAudioFocusRequest.Companion companion = BDPAudioFocusRequest.Companion;
            LivePreviewWrap livePreviewWrap = this.livePreviewWrap;
            if (livePreviewWrap != null) {
                str = livePreviewWrap.shareMode;
            } else {
                str = null;
            }
            audioStatus.shareMode = companion.convertToShareMode(str);
            this.oldAudioStatus = audioStatus;
        } else {
            AudioStatus audioStatus2 = this.oldAudioStatus;
            if (audioStatus2 != null) {
                if (this.isLivePlayerPlaying) {
                    audioStatusState = AudioStatus.AudioStatusState.PLAYING;
                } else {
                    audioStatusState = AudioStatus.AudioStatusState.PAUSE;
                }
                audioStatus2.state = audioStatusState;
            }
        }
        AudioStatus audioStatus3 = this.oldAudioStatus;
        if (audioStatus3 != null) {
            ((AudioCrossServiceImpl) getMiniAppContext().getService(AudioCrossServiceImpl.class)).sendAudioStatus(audioStatus3);
        }
    }

    public final class EventHandler implements LivePreviewView.EventSubscriber {
        public EventHandler() {
        }

        @Override // com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView.EventSubscriber
        public void onEvent(Event event) throws JSONException {
            Intrinsics.checkNotNullParameter(event, "event");
            JSONObject eventJson = LivePreviewComponent.this.getEventJson(event);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[jsc & webView]: ");
                sb.append(event.getName());
                sb.append(", json = ");
                sb.append(eventJson);
                BdpLogger.d("api_LivePreviewComponent", StringBuilderCache.release(sb));
            }
            LivePreviewComponent livePreviewComponent = LivePreviewComponent.this;
            String name = event.getName();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJson);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
            livePreviewComponent.publishEventToJscAndWebView(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePreviewComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.mLivePlayerStateRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent$mLivePlayerStateRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LivePreviewComponent livePreviewComponent = this.this$0;
                if (!livePreviewComponent.isLivePlayerPlaying && !livePreviewComponent.mPagePause) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("live player error timeout, preview component destroy id = ");
                    sb.append(this.this$0.getComponentId());
                    BdpLogger.i("api_LivePreviewComponent", StringBuilderCache.release(sb));
                    this.this$0.destroy();
                }
            }
        };
    }

    public final JSONObject getEventJson(Event event) throws JSONException {
        JSONObject json = event.toJson(new JSONObject());
        json.put("webviewId", getWebViewId());
        return json;
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        BdpLogger.i("api_LivePreviewComponent", "onDestroy");
        super.onDestroy(webEventCallback);
        BdpPool.cancelRunnable(this.mLivePlayerStateRunnable);
        LivePlayerComponentDelegate livePlayerComponentDelegate = this.livePlayerComponentDelegate;
        if (livePlayerComponentDelegate != null) {
            livePlayerComponentDelegate.onDestroy(webEventCallback);
        }
        LivePreviewView livePreviewView = this.livePreviewView;
        if (livePreviewView != null) {
            livePreviewView.onDestroy();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        BdpLogger.i("api_LivePreviewComponent", "onPagePause");
        BdpAudioCrossConfig bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE;
        Application applicationContext = getMiniAppContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "miniAppContext.applicationContext");
        if (bdpAudioCrossConfig.pagePauseComponentPause(applicationContext)) {
            this.mPagePause = true;
            super.onPagePause(owner);
            LivePlayerComponentDelegate livePlayerComponentDelegate = this.livePlayerComponentDelegate;
            if (livePlayerComponentDelegate != null) {
                livePlayerComponentDelegate.onPagePause(owner);
                return;
            }
            return;
        }
        super.onPagePause(owner);
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        BdpLogger.i("api_LivePreviewComponent", "onPageResume");
        this.mPagePause = false;
        super.onPageResume(owner);
        LivePlayerComponentDelegate livePlayerComponentDelegate = this.livePlayerComponentDelegate;
        if (livePlayerComponentDelegate != null) {
            livePlayerComponentDelegate.onPageResume(owner);
        }
        LivePreviewView livePreviewView = this.livePreviewView;
        if (livePreviewView != null) {
            livePreviewView.onPageResume();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void dispatchKeyDown(int i, KeyEvent keyEvent) {
        super.dispatchKeyDown(i, keyEvent);
        LivePreviewView livePreviewView = this.livePreviewView;
        if (livePreviewView != null) {
            livePreviewView.dispatchKeyDown(i, keyEvent);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onAdStateChange(String adType, AudioStatus.AudioStatusState adState) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adState, "adState");
        super.onAdStateChange(adType, adState);
        BdpPool.runOnMain(new ALambdaS572S0200000_47(adState, this, 42));
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateView, json = ");
        sb.append(updateProperties.asJsonObj());
        BdpLogger.i("api_LivePreviewComponent", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent$onCreateView$livePlayer$2] */
    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) throws JSONException {
        String launchFrom;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        SchemaInfo schemeInfo = getMiniAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            launchFrom = schemeInfo.getLaunchFrom();
        } else {
            launchFrom = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView, json = ");
        sb.append(properties.asJsonObj());
        sb.append(", launchFrom = ");
        sb.append(launchFrom);
        BdpLogger.i("api_LivePreviewComponent", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(launchFrom, "live")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCreateView, launchFrom = ");
            sb2.append(launchFrom);
            sb2.append(", ignore");
            BdpLogger.w("api_LivePreviewComponent", StringBuilderCache.release(sb2));
            LivePreviewEvents.OnPreviewErrorEvent onPreviewErrorEvent = new LivePreviewEvents.OnPreviewErrorEvent(15, "can not call from live room");
            JSONObject eventJson = getEventJson(onPreviewErrorEvent);
            String name = onPreviewErrorEvent.getName();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJson);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
            publishEventToJscAndWebView(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return new View(context);
        }
        this.livePreviewWrap = new LivePreviewWrapBuilder(properties.asJsonObj()).data();
        final MiniAppContext miniAppContext = getMiniAppContext();
        final ?? r1 = new ILivePlayerCallback.SimpleCallback() { // from class: com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent$onCreateView$livePlayer$2
            @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
            public void onMuteChange() {
            }

            @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
            public void onCompletion() {
                LivePreviewComponent livePreviewComponent = this.this$0;
                livePreviewComponent.isLivePlayerPlaying = false;
                livePreviewComponent.destroy();
                this.this$0.onAudioStatusChangeWrap();
            }

            @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
            public void onStart() {
                LivePreviewComponent livePreviewComponent = this.this$0;
                livePreviewComponent.isLivePlayerPlaying = true;
                livePreviewComponent.onAudioStatusChangeWrap();
            }

            @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
            public void onLoading(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                LivePreviewComponent livePreviewComponent = this.this$0;
                livePreviewComponent.isLivePlayerPlaying = false;
                BdpPool.postMain(ImSdkSlowDbOpCostLimitSettings.DEFAULT, livePreviewComponent.mLivePlayerStateRunnable);
            }

            @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
            public void onError(int i, String errMsg, String url) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                Intrinsics.checkNotNullParameter(url, "url");
                this.this$0.isLivePlayerPlaying = false;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("live player error, errCode = ");
                sb3.append(i);
                sb3.append(", errMsg = ");
                sb3.append(errMsg);
                sb3.append(", url = ");
                sb3.append(url);
                sb3.append(". ");
                BdpLogger.i("BaseNativeComponent", StringBuilderCache.release(sb3));
                BdpPool.postMain(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this.this$0.mLivePlayerStateRunnable);
                this.this$0.onAudioStatusChangeWrap();
            }
        };
        LivePlayerComponent livePlayerComponent = new LivePlayerComponent(miniAppContext, r1) { // from class: com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent$onCreateView$livePlayer$1
            @Override // com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent, com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }
        };
        livePlayerComponent.setFromLivePreview(true);
        LivePlayerComponentDelegate livePlayerComponentDelegate = new LivePlayerComponentDelegate(livePlayerComponent);
        this.livePlayerComponentDelegate = livePlayerComponentDelegate;
        Intrinsics.checkNotNull(livePlayerComponentDelegate);
        LivePreviewWrap livePreviewWrap = this.livePreviewWrap;
        Intrinsics.checkNotNull(livePreviewWrap);
        View viewCreateView = livePlayerComponentDelegate.createView(context, container, livePreviewWrap, webEventCallback);
        LivePreviewWrap livePreviewWrap2 = this.livePreviewWrap;
        Intrinsics.checkNotNull(livePreviewWrap2);
        LivePlayerComponentDelegate livePlayerComponentDelegate2 = this.livePlayerComponentDelegate;
        Intrinsics.checkNotNull(livePlayerComponentDelegate2);
        LivePreviewView livePreviewView = new LivePreviewView(container, this, livePreviewWrap2, livePlayerComponentDelegate2);
        this.livePreviewView = livePreviewView;
        Intrinsics.checkNotNull(livePreviewView);
        livePreviewView.subscribeEvents(new EventHandler());
        LivePreviewView livePreviewView2 = this.livePreviewView;
        Intrinsics.checkNotNull(livePreviewView2);
        livePreviewView2.addView(viewCreateView);
        LivePreviewView livePreviewView3 = this.livePreviewView;
        Intrinsics.checkNotNull(livePreviewView3);
        return livePreviewView3;
    }
}
