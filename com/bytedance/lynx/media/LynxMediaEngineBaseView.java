package com.bytedance.lynx.media;

import X.C0XNL;
import X.C2349241Gqt;
import X.InterfaceC2343931GiK;
import X.InterfaceC2350661GtB;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.media.playable.IVideoEnginePlayable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class LynxMediaEngineBaseView extends FrameLayout {
    public IVideoEnginePlayable a;
    public final Lazy b;

    public abstract void LIZJ(InterfaceC2343931GiK interfaceC2343931GiK);

    public abstract boolean LIZLLL();

    public abstract void LJFF();

    public abstract void setPlayParams(Map<String, ? extends Object> map);

    public final IVideoEnginePlayable getMediaView() {
        return this.a;
    }

    private final C2349241Gqt getMAudioFocusManager() {
        return (C2349241Gqt) this.b.getValue();
    }

    public final void setMediaView(IVideoEnginePlayable iVideoEnginePlayable) {
        this.a = iVideoEnginePlayable;
    }

    public final void LIZIZ(InterfaceC2343931GiK interfaceC2343931GiK) {
        IVideoEnginePlayable iVideoEnginePlayable = this.a;
        if (iVideoEnginePlayable != null) {
            LLog.i("LynxMediaEngineBaseView", "invoke pause");
            iVideoEnginePlayable.LJ(interfaceC2343931GiK);
        }
    }

    public LynxMediaEngineBaseView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<C2349241Gqt>() { // from class: com.bytedance.lynx.media.LynxMediaEngineBaseView$mAudioFocusManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C2349241Gqt invoke() {
                return new C2349241Gqt(context);
            }
        });
    }

    public final void setDataSource(DataSource dataSource) {
        IVideoEnginePlayable iVideoEnginePlayable;
        if (dataSource != null && (iVideoEnginePlayable = this.a) != null) {
            LLog.i("LynxMediaEngineBaseView", "trigger setDataSource");
            iVideoEnginePlayable.setDataSource(dataSource);
        }
    }

    public final void setMediaVideoEngineCallback(InterfaceC2350661GtB interfaceC2350661GtB) {
        IVideoEnginePlayable iVideoEnginePlayable;
        if (interfaceC2350661GtB != null && (iVideoEnginePlayable = this.a) != null) {
            LLog.i("LynxMediaEngineBaseView", "trigger setVideoEngineInfoListener");
            iVideoEnginePlayable.LJIIJJI(interfaceC2350661GtB);
        }
    }

    public final void setPlayOptions(Map<Integer, ? extends Pair<? extends Object, ? extends IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        IVideoEnginePlayable iVideoEnginePlayable = this.a;
        if (iVideoEnginePlayable != null) {
            LLog.i("LynxMediaEngineBaseView", "trigger setPlayOptions");
            iVideoEnginePlayable.LJIIIIZZ(options);
        }
    }

    public final void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        IVideoEnginePlayable iVideoEnginePlayable;
        if (videoEngineCallback != null && (iVideoEnginePlayable = this.a) != null) {
            LLog.i("LynxMediaEngineBaseView", "trigger setVideoEngineCallback");
            iVideoEnginePlayable.setVideoEngineCallback(videoEngineCallback);
        }
    }

    public final void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        IVideoEnginePlayable iVideoEnginePlayable;
        if (videoEngineInfoListener != null && (iVideoEnginePlayable = this.a) != null) {
            LLog.i("LynxMediaEngineBaseView", "trigger setVideoEngineInfoListener");
            iVideoEnginePlayable.setVideoEngineInfoListener(videoEngineInfoListener);
        }
    }

    public final void LIZ(AudioManager.OnAudioFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LLog.i("LynxMediaEngineBaseView", "invoke abandonAudioFocus");
        if (this.a != null) {
            C2349241Gqt mAudioFocusManager = getMAudioFocusManager();
            mAudioFocusManager.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = mAudioFocusManager.LIZIZ;
                if (audioFocusRequest != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(mAudioFocusManager.LIZ, audioFocusRequest);
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(mAudioFocusManager.LIZ, listener);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.med.LynxMediaEngineBaseView", "com_bytedance_lynx_media_LynxMediaEngineBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLoop(boolean z) {
        IVideoEnginePlayable iVideoEnginePlayable = this.a;
        if (iVideoEnginePlayable != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke setLoop ");
            sb.append(z);
            LLog.i("LynxMediaEngineBaseView", StringBuilderCache.release(sb));
            iVideoEnginePlayable.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("loop", Boolean.valueOf(z))));
        }
    }

    public final void setMuted(boolean z) {
        IVideoEnginePlayable iVideoEnginePlayable = this.a;
        if (iVideoEnginePlayable != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke setMuted ");
            sb.append(z);
            LLog.i("LynxMediaEngineBaseView", StringBuilderCache.release(sb));
            iVideoEnginePlayable.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("muted", Boolean.valueOf(z))));
        }
    }

    public final void setResolution(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        IVideoEnginePlayable iVideoEnginePlayable = this.a;
        if (iVideoEnginePlayable != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke setResolution ");
            sb.append(resolution);
            LLog.i("LynxMediaEngineBaseView", StringBuilderCache.release(sb));
            iVideoEnginePlayable.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("resolution", resolution)));
        }
    }

    public final void setSpeed(float f) {
        IVideoEnginePlayable iVideoEnginePlayable = this.a;
        if (iVideoEnginePlayable != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke setSpeed ");
            sb.append(f);
            LLog.i("LynxMediaEngineBaseView", StringBuilderCache.release(sb));
            iVideoEnginePlayable.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("speed", Float.valueOf(f))));
        }
    }

    public final void LJ(AudioManager.OnAudioFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LLog.i("LynxMediaEngineBaseView", "invoke requestAudioFocus");
        if (this.a != null) {
            C2349241Gqt mAudioFocusManager = getMAudioFocusManager();
            mAudioFocusManager.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
                CallbackContextCarrier.captureAndSet(listener);
                AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(listener).build();
                mAudioFocusManager.LIZIZ = audioFocusRequestBuild;
                AudioManager audioManager = mAudioFocusManager.LIZ;
                Intrinsics.checkNotNull(audioFocusRequestBuild);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, audioFocusRequestBuild);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(mAudioFocusManager.LIZ, listener, 3, 1);
        }
    }
}
