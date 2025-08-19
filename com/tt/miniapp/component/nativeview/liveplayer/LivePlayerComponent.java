package com.tt.miniapp.component.nativeview.liveplayer;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModelBuilder;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFECustomEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEEvents;
import com.tt.miniapp.component.nativeview.liveplayer.scheme.cover.DigHoleLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.scheme.embed.EmbedLivePlayer;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class LivePlayerComponent extends StatefulNativeComponent {
    public static final Companion Companion = new Companion();
    public boolean fromLivePreview;
    public CommonLivePlayer mLivePlayer;
    public ILivePlayerCallback mLivePlayerCallback;
    public volatile AudioStatus oldAudioStatus;
    public List<ILiveStatusListener> videoStatusListeners;

    public static final class Companion {
    }

    public interface ILiveStatusListener {
        void statusEvent(Event event);
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean getFromLivePreview() {
        return this.fromLivePreview;
    }

    public final BaseLivePlayer getLivePlayerView() {
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            return null;
        }
        return commonLivePlayer;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public boolean onBackPressed() {
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        return commonLivePlayer.onBackPressed();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public boolean isDrawAdPlaying() {
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        CommonLivePlayer commonLivePlayer2 = null;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        if (commonLivePlayer.getMModel().isAdComponent) {
            CommonLivePlayer commonLivePlayer3 = this.mLivePlayer;
            if (commonLivePlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            } else {
                commonLivePlayer2 = commonLivePlayer3;
            }
            if (commonLivePlayer2.isPlaying()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void onAudioStatusChangeWrap() {
        AudioStatus.AudioStatusState audioStatusState;
        String strValueOf;
        AudioStatus.AudioStatusState audioStatusState2;
        CommonLivePlayer commonLivePlayer = null;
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
            CommonLivePlayer commonLivePlayer2 = this.mLivePlayer;
            if (commonLivePlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
                commonLivePlayer2 = null;
            }
            if (commonLivePlayer2.isPlaying()) {
                audioStatusState2 = AudioStatus.AudioStatusState.PLAYING;
            } else {
                audioStatusState2 = AudioStatus.AudioStatusState.PAUSE;
            }
            audioStatus.state = audioStatusState2;
            BDPAudioFocusRequest.Companion companion = BDPAudioFocusRequest.Companion;
            CommonLivePlayer commonLivePlayer3 = this.mLivePlayer;
            if (commonLivePlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            } else {
                commonLivePlayer = commonLivePlayer3;
            }
            audioStatus.shareMode = companion.convertToShareMode(commonLivePlayer.getMModel().shareMode);
            this.oldAudioStatus = audioStatus;
        } else {
            AudioStatus audioStatus2 = this.oldAudioStatus;
            if (audioStatus2 != null) {
                CommonLivePlayer commonLivePlayer4 = this.mLivePlayer;
                if (commonLivePlayer4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
                } else {
                    commonLivePlayer = commonLivePlayer4;
                }
                if (commonLivePlayer.isPlaying()) {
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

    public static final class LivePlayerEventHandler implements IFEEventDispatcher {
        public final LivePlayerComponent livePlayerComponent;
        public final CommonLivePlayer mLivePlayer;

        /* loaded from: classes42.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LivePlayerFEAction.values().length];
                try {
                    iArr[LivePlayerFEAction.EXIT_FULLSCREEN_BY_BACK_BUTTON.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.LivePlayerComponent$LivePlayerEventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher
        public void onEvent(Event event) {
            IFEEventDispatcher.DefaultImpls.onEvent(this, event);
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher
        public JSONObject addCommonParams(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            jsonObject.put("livePlayerId", this.mLivePlayer.getLivePlayerId());
            jsonObject.put("data", this.mLivePlayer.getMModel().data);
            IFEEventDispatcher.DefaultImpls.addCommonParams(this, jsonObject);
            return jsonObject;
        }

        public LivePlayerEventHandler(LivePlayerComponent livePlayerComponent, CommonLivePlayer mLivePlayer) {
            Intrinsics.checkNotNullParameter(livePlayerComponent, "livePlayerComponent");
            Intrinsics.checkNotNullParameter(mLivePlayer, "mLivePlayer");
            this.livePlayerComponent = livePlayerComponent;
            this.mLivePlayer = mLivePlayer;
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher
        public void handleEvent(Event event, JSONObject params) {
            boolean z;
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(params, "params");
            if (event instanceof LivePlayerFECustomEvent) {
                LivePlayerFEAction mAction = ((LivePlayerFECustomEvent) event).getMAction();
                if (mAction != null && WhenMappings.$EnumSwitchMapping$0[mAction.ordinal()] == 1) {
                    onEvent(new LivePlayerFEEvents.OnLivePlayerExitFullscreen());
                    return;
                }
                return;
            }
            if (event instanceof LivePlayerFEEvents.OnLivePlayerFullScreenDivChange) {
                z = true;
            } else {
                z = event instanceof LivePlayerFEEvents.OnLivePlayerExitFullscreen;
            }
            if (z) {
                LivePlayerComponent mComponent = this.mLivePlayer.getMComponent();
                String name = event.getName();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "params.toString()");
                mComponent.publishEventToWebView(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            if (!(event instanceof LivePlayerFEEvents.OnLivePlayerError) && !(event instanceof LivePlayerFEEvents.OnLivePayerStateChanged) && !(event instanceof LivePlayerFEEvents.OnLivePlayerDestroy) && !(event instanceof LivePlayerFEEvents.OnLivePlayerFullscreenChange)) {
                if (!(event instanceof LivePlayerFEEvents.OnLivePlayerFirstFrame) && !(event instanceof LivePlayerFEEvents.OnLivePlayerPause) && !(event instanceof LivePlayerFEEvents.OnLivePlayerCompleted)) {
                    return;
                }
                this.livePlayerComponent.notifyLiveStatusListener(event);
                return;
            }
            LivePlayerComponent mComponent2 = this.mLivePlayer.getMComponent();
            String name2 = event.getName();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "params.toString()");
            mComponent2.publishEventToJsc(name2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
    }

    public final void setFromLivePreview(boolean z) {
        this.fromLivePreview = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.videoStatusListeners = new ArrayList();
    }

    public final void addLiveStatusListener(ILiveStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.videoStatusListeners.add(listener);
    }

    public final void notifyLiveStatusListener(Event event) {
        Iterator<T> it = this.videoStatusListeners.iterator();
        while (it.hasNext()) {
            ((ILiveStatusListener) it.next()).statusEvent(event);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        commonLivePlayer.onViewDestroy();
        this.videoStatusListeners.clear();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        commonLivePlayer.onViewResume();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        BdpAudioCrossConfig bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE;
        Application applicationContext = getMiniAppContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "miniAppContext.applicationContext");
        if (bdpAudioCrossConfig.pagePauseComponentPause(applicationContext) || this.fromLivePreview) {
            CommonLivePlayer commonLivePlayer = this.mLivePlayer;
            if (commonLivePlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
                commonLivePlayer = null;
            }
            commonLivePlayer.onViewPause();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LivePlayerComponent(MiniAppContext miniAppContext, ILivePlayerCallback livePlayerCallback) {
        this(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        Intrinsics.checkNotNullParameter(livePlayerCallback, "livePlayerCallback");
        this.mLivePlayerCallback = livePlayerCallback;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onAdStateChange(String adType, AudioStatus.AudioStatusState adState) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adState, "adState");
        super.onAdStateChange(adType, adState);
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        if (!commonLivePlayer.getMModel().isAdComponent) {
            BdpPool.runOnMain(new ALambdaS572S0200000_47(adState, this, 41));
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateView, updateProperties: ");
            sb.append(updateProperties.asJsonObj());
            BdpLogger.i("LivePlayerComponent", StringBuilderCache.release(sb));
        }
        LivePlayerModel livePlayerModelData = new LivePlayerModelBuilder(updateProperties.asJsonObj()).data();
        livePlayerModelData.mComponentId = getComponentId();
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        commonLivePlayer.updateModel(livePlayerModelData);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        CommonLivePlayer digHoleLivePlayer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateView, properties: ");
            sb.append(properties.asJsonObj());
            BdpLogger.i("LivePlayerComponent", StringBuilderCache.release(sb));
        }
        LivePlayerModel livePlayerModelData = new LivePlayerModelBuilder(properties.asJsonObj()).data();
        livePlayerModelData.mComponentId = getComponentId();
        String str = livePlayerModelData.renderType;
        if (getRenderType() != null) {
            if (getRenderType() == NativeComponentService.RenderType.SURFACE) {
                digHoleLivePlayer = new EmbedLivePlayer(container, this, livePlayerModelData);
            } else {
                digHoleLivePlayer = new DigHoleLivePlayer(container, this, livePlayerModelData);
            }
        } else if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "old")) {
            digHoleLivePlayer = new EmbedLivePlayer(container, this, livePlayerModelData);
        } else {
            digHoleLivePlayer = new DigHoleLivePlayer(container, this, livePlayerModelData);
        }
        this.mLivePlayer = digHoleLivePlayer;
        container.addView(digHoleLivePlayer);
        CommonLivePlayer commonLivePlayer = this.mLivePlayer;
        if (commonLivePlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer = null;
        }
        commonLivePlayer.initView();
        if (this.mLivePlayerCallback == null) {
            this.mLivePlayerCallback = new ILivePlayerCallback.SimpleCallback() { // from class: com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent.onCreateView.1
                @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
                public void onMuteChange() {
                }

                @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
                public void onCompletion() {
                    LivePlayerComponent.this.onAudioStatusChangeWrap();
                }

                @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
                public void onStart() {
                    LivePlayerComponent.this.onAudioStatusChangeWrap();
                }

                @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
                public void onStopped() {
                    LivePlayerComponent.this.onAudioStatusChangeWrap();
                }

                @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback.SimpleCallback, com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
                public void onError(int i, String errMsg, String url) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    Intrinsics.checkNotNullParameter(url, "url");
                    LivePlayerComponent.this.onAudioStatusChangeWrap();
                }
            };
        }
        CommonLivePlayer commonLivePlayer2 = this.mLivePlayer;
        if (commonLivePlayer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer2 = null;
        }
        commonLivePlayer2.setLivePlayerCallback(this.mLivePlayerCallback);
        CommonLivePlayer commonLivePlayer3 = this.mLivePlayer;
        if (commonLivePlayer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer3 = null;
        }
        CommonLivePlayer commonLivePlayer4 = this.mLivePlayer;
        if (commonLivePlayer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer4 = null;
        }
        commonLivePlayer3.setEventDispatcher(new LivePlayerEventHandler(this, commonLivePlayer4));
        CommonLivePlayer commonLivePlayer5 = this.mLivePlayer;
        if (commonLivePlayer5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            commonLivePlayer5 = null;
        }
        commonLivePlayer5.updateModel(livePlayerModelData);
        CommonLivePlayer commonLivePlayer6 = this.mLivePlayer;
        if (commonLivePlayer6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            return null;
        }
        return commonLivePlayer6;
    }
}
