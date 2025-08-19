package com.bytedance.ies.xelement.audiott;

import X.C1043003vl;
import X.C1120400f9X;
import X.C2349561GrP;
import X.C2349571GrQ;
import X.InterfaceC2349531GrM;
import Y.ARunnableS57S1100000_51;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.ies.xelement.audiott.transform.ITransformer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ForegroundListener;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.mute.api.AudioFocusManageBugfixSwitchSettings;
import com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.AudioFocusManageServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import defpackage.v2;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxAudioTTView extends UISimpleView<C1043003vl> implements InterfaceC2349531GrM, ForegroundListener {
    public static final C2349561GrP Companion = new Object() { // from class: X.1GrP
    };
    public AudioEnginePlayer mAudioEnginePlayer;
    public AudioManager.OnAudioFocusChangeListener mAudioFocusChangeListener;
    public C1120400f9X mFocusManager;
    public boolean mPauseOnHide;

    @Override // com.lynx.tasm.behavior.ForegroundListener
    public void onLynxViewEnterForeground() {
    }

    @Override // com.lynx.tasm.behavior.ForegroundListener
    public void onLynxViewEnterBackground() {
        AudioEnginePlayer audioEnginePlayer;
        if (this.mPauseOnHide && (audioEnginePlayer = this.mAudioEnginePlayer) != null) {
            audioEnginePlayer.n = 2;
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeRemoved() {
        super.onNodeRemoved();
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.n = 2;
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.n = 4;
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.release();
            }
            TTVideoEngine tTVideoEngine2 = audioEnginePlayer.d;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setVideoEngineInfoListener(null);
            }
            TTVideoEngine tTVideoEngine3 = audioEnginePlayer.d;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.setListener(null);
            }
            audioEnginePlayer.d = null;
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = audioEnginePlayer.r;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
            }
        }
        AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
        if (audioEnginePlayer2 != null) {
            audioEnginePlayer2.e = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxAudioTTView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: X.1GrN
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                LynxAudioTTView.m486mAudioFocusChangeListener$lambda0(this.a, i);
            }
        };
    }

    public final void setDataTransformer(ITransformer<XAudioSrc, C2349571GrQ> trans) {
        Intrinsics.checkNotNullParameter(trans, "trans");
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.j = trans;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.03vl] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1043003vl createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AudioEnginePlayer audioEnginePlayer = new AudioEnginePlayer(context, this.mContext.isAsyncInitTTVideoEngine());
        this.mAudioEnginePlayer = audioEnginePlayer;
        audioEnginePlayer.e = this;
        this.mFocusManager = new C1120400f9X(context);
        return new FrameLayout(context) { // from class: X.03vl
            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(context);
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.aud31.AudioTTLayout", "com_bytedance_ies_xelement_audiott_AudioTTLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @LynxProp(name = "autoplay")
    public final void isAutoPlay(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", isAutoPlay -> ");
        sb.append(z);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null && audioEnginePlayer.k != z) {
            audioEnginePlayer.k = z;
            if (z && audioEnginePlayer.h != null && audioEnginePlayer.o != 1) {
                audioEnginePlayer.LJ();
            }
        }
    }

    @Override // X.InterfaceC2349531GrM
    public void onPlaybackTimeChanged(long j) {
        EventEmitter eventEmitter;
        String strLIZ;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "timeupdate");
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                strLIZ = audioEnginePlayer.LIZ();
            } else {
                strLIZ = null;
            }
            lynxDetailEvent.addDetail("currentSrcID", strLIZ);
            lynxDetailEvent.addDetail("currentTime", Long.valueOf(j));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxProp(name = "enableasync")
    public final void setEnableAsync(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", setEnableAsync -> ");
        sb.append(z);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.q = z;
        }
    }

    @LynxProp(name = "pause-on-hide")
    public final void setPauseOnHide(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", pauseOnHide -> ");
        sb.append(z);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        this.mPauseOnHide = z;
    }

    @LynxProp(name = "interval")
    public final void setUpdateInterval(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", update interval -> ");
        sb.append(i);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.p = i;
        }
    }

    @Override // X.InterfaceC2349531GrM
    public void onFinished(boolean z) {
        EventEmitter eventEmitter;
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", onfinished");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "finished");
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                strLIZ = audioEnginePlayer.LIZ();
            } else {
                strLIZ = null;
            }
            lynxDetailEvent.addDetail("currentSrcID", strLIZ);
            lynxDetailEvent.addDetail("loop", Boolean.valueOf(z));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // X.InterfaceC2349531GrM
    public void onLoadingStateChanged(int i) {
        EventEmitter eventEmitter;
        String strLIZ;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            String str = "init";
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "stalled";
                    }
                } else {
                    str = "playable";
                }
            }
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "loadingstatechanged");
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                strLIZ = audioEnginePlayer.LIZ();
            } else {
                strLIZ = null;
            }
            lynxDetailEvent.addDetail("currentSrcID", strLIZ);
            lynxDetailEvent.addDetail("code", Integer.valueOf(i));
            lynxDetailEvent.addDetail("msg", str);
            lynxDetailEvent.addDetail("type", str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // X.InterfaceC2349531GrM
    public void onPlaybackStateChanged(int i) {
        EventEmitter eventEmitter;
        String strLIZ;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            String str = "stopped";
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                str = "prepared";
                            }
                        } else {
                            str = "error";
                        }
                    } else {
                        str = "paused";
                    }
                } else {
                    str = "playing";
                }
            }
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "playbackstatechanged");
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                strLIZ = audioEnginePlayer.LIZ();
            } else {
                strLIZ = null;
            }
            lynxDetailEvent.addDetail("currentSrcID", strLIZ);
            lynxDetailEvent.addDetail("code", Integer.valueOf(i));
            lynxDetailEvent.addDetail("msg", str);
            lynxDetailEvent.addDetail("type", str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // X.InterfaceC2349531GrM
    public void onSrcLoadingStateChanged(int i) {
        EventEmitter eventEmitter;
        String strLIZIZ;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            String str = "loading";
            if (i != 0 && i == 1) {
                str = "success";
            }
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "srcloadingstatechanged");
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                strLIZIZ = audioEnginePlayer.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            lynxDetailEvent.addDetail("currentSrcID", strLIZIZ);
            lynxDetailEvent.addDetail("code", Integer.valueOf(i));
            lynxDetailEvent.addDetail("msg", str);
            lynxDetailEvent.addDetail("type", str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public final void pause(Callback callback) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> pause()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.n = 2;
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void play(Callback callback) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> play()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.LJ();
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            String strLIZIZ = null;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            AudioEnginePlayer audioEnginePlayer3 = this.mAudioEnginePlayer;
            if (audioEnginePlayer3 != null) {
                strLIZIZ = audioEnginePlayer3.LIZIZ();
            }
            javaOnlyMap.put("loadingSrcID", strLIZIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void prepare(Callback callback) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: -> prepare");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.n = 5;
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.prepare();
            }
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void releaseFocus(Callback callback) {
        Integer numValueOf;
        int iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> releaseFocus()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        C1120400f9X c1120400f9X = this.mFocusManager;
        if (c1120400f9X != null) {
            AudioManager.OnAudioFocusChangeListener listener = this.mAudioFocusChangeListener;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = c1120400f9X.LIZIZ;
                if (audioFocusRequest != null) {
                    iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(c1120400f9X.LIZ, audioFocusRequest);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus = -1;
                }
            } else {
                iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(c1120400f9X.LIZ, listener);
            }
            numValueOf = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus);
        } else {
            numValueOf = null;
        }
        if (callback != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("code", numValueOf);
            callback.invoke(0, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void requestFocus(Callback callback) {
        int iLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> requestFocus()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        C1120400f9X c1120400f9X = this.mFocusManager;
        Integer numValueOf = null;
        if (c1120400f9X != null) {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.mAudioFocusChangeListener;
            List listLIZ = AudioFocusManageBugfixSwitchSettings.LIZ();
            if (listLIZ != null && listLIZ.contains("lynx")) {
                iLIZ = c1120400f9X.LIZ(onAudioFocusChangeListener);
            } else {
                IAudioFocusManageService iAudioFocusManageServiceLIZLLL = AudioFocusManageServiceImpl.LIZLLL();
                if (MuteModeService.LIZIZ.LJIJJLI() && !iAudioFocusManageServiceLIZLLL.LIZIZ(null)) {
                    iAudioFocusManageServiceLIZLLL.LIZ("Lynx AudioFocusManager cannot request audio focus called by one business", new String[]{"a_log"});
                    iAudioFocusManageServiceLIZLLL.LIZJ(null);
                    iLIZ = 1;
                } else {
                    iLIZ = c1120400f9X.LIZ(onAudioFocusChangeListener);
                }
            }
            numValueOf = Integer.valueOf(iLIZ);
        }
        if (callback != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("code", numValueOf);
            callback.invoke(0, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public final void resume(Callback callback) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> resume()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.LJ();
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            String strLIZIZ = null;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            AudioEnginePlayer audioEnginePlayer3 = this.mAudioEnginePlayer;
            if (audioEnginePlayer3 != null) {
                strLIZIZ = audioEnginePlayer3.LIZIZ();
            }
            javaOnlyMap.put("loadingSrcID", strLIZIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxProp(name = "headers")
    public final void setHeaders(String str) {
        AudioEnginePlayer audioEnginePlayer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", headers -> ");
        sb.append(str);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        if (str != null && str.length() > 0 && (audioEnginePlayer = this.mAudioEnginePlayer) != null) {
            try {
                Map<String, String> map = (Map) GsonProtectorUtils.fromJson((Gson) audioEnginePlayer.i.getValue(), str, (Type) Map.class);
                audioEnginePlayer.f7827m = map;
                if (map != null) {
                    Intrinsics.checkNotNull(map);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
                        if (tTVideoEngine != null) {
                            tTVideoEngine.setCustomHeader(key, value);
                        }
                    }
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.aud31.aud32", "secushea4", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", setLoop -> ");
        sb.append(z);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setLoop: ");
            sb2.append(z);
            LLog.i("AudioEnginePlayer", StringBuilderCache.release(sb2));
            if (audioEnginePlayer.l != z) {
                audioEnginePlayer.l = z;
                TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
                if (tTVideoEngine != null) {
                    tTVideoEngine.setLooping(z);
                }
            }
        }
    }

    @LynxProp(name = "playertype")
    public final void setPlayerType(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", setPlayerType -> ");
        sb.append(mode);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setPlayerType: ");
            sb2.append(mode);
            LLog.i("AudioEnginePlayer", StringBuilderCache.release(sb2));
            audioEnginePlayer.c = mode;
        }
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        AudioEnginePlayer audioEnginePlayer;
        Looper looper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", setSrc -> ");
        sb.append(str);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        if (str != null && str.length() > 0 && (audioEnginePlayer = this.mAudioEnginePlayer) != null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = audioEnginePlayer.r;
            if (pthreadHandlerThreadV2 != null) {
                looper = pthreadHandlerThreadV2.getLooper();
            } else {
                looper = null;
            }
            if (looper != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looper);
                QmiHandler.setName2(transmitHandler, "AudioEnginePlayer_setSrc");
                transmitHandler.post(new ARunnableS57S1100000_51(audioEnginePlayer, str, 2));
            } else {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "AudioEnginePlayer_setSrc");
                transmitHandler2.post(new ARunnableS57S1100000_51(audioEnginePlayer, str, 3));
            }
        }
    }

    @LynxUIMethod
    public final void stop(Callback callback) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> stop()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            audioEnginePlayer.n = 3;
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.stop();
            }
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void playerInfo(Callback callback) {
        String strLIZ;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        Integer numValueOf3;
        long longOption;
        int playbackState;
        int duration;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Getter method: -> playerInfo");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        if (callback != null) {
            Object[] objArr = new Object[2];
            int currentPlaybackTime = 0;
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            Long lValueOf2 = null;
            if (audioEnginePlayer != null) {
                strLIZ = audioEnginePlayer.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            if (audioEnginePlayer2 != null) {
                TTVideoEngine tTVideoEngine = audioEnginePlayer2.d;
                if (tTVideoEngine != null) {
                    duration = tTVideoEngine.getDuration();
                } else {
                    duration = 0;
                }
                numValueOf = Integer.valueOf(duration);
            } else {
                numValueOf = null;
            }
            javaOnlyMap.put("duration", numValueOf);
            AudioEnginePlayer audioEnginePlayer3 = this.mAudioEnginePlayer;
            if (audioEnginePlayer3 != null) {
                TTVideoEngine tTVideoEngine2 = audioEnginePlayer3.d;
                if (tTVideoEngine2 != null) {
                    playbackState = tTVideoEngine2.getPlaybackState();
                } else {
                    playbackState = -1;
                }
                numValueOf2 = Integer.valueOf(playbackState);
            } else {
                numValueOf2 = null;
            }
            javaOnlyMap.put("playbackstate", numValueOf2);
            AudioEnginePlayer audioEnginePlayer4 = this.mAudioEnginePlayer;
            long longOption2 = 0;
            if (audioEnginePlayer4 != null) {
                TTVideoEngine tTVideoEngine3 = audioEnginePlayer4.d;
                if (tTVideoEngine3 != null) {
                    longOption = tTVideoEngine3.getLongOption(60);
                } else {
                    longOption = 0;
                }
                lValueOf = Long.valueOf(longOption);
            } else {
                lValueOf = null;
            }
            javaOnlyMap.put("playBitrate", lValueOf);
            AudioEnginePlayer audioEnginePlayer5 = this.mAudioEnginePlayer;
            if (audioEnginePlayer5 != null) {
                TTVideoEngine tTVideoEngine4 = audioEnginePlayer5.d;
                if (tTVideoEngine4 != null) {
                    currentPlaybackTime = tTVideoEngine4.getCurrentPlaybackTime();
                }
                numValueOf3 = Integer.valueOf(currentPlaybackTime);
            } else {
                numValueOf3 = null;
            }
            javaOnlyMap.put("currentTime", numValueOf3);
            AudioEnginePlayer audioEnginePlayer6 = this.mAudioEnginePlayer;
            if (audioEnginePlayer6 != null) {
                TTVideoEngine tTVideoEngine5 = audioEnginePlayer6.d;
                if (tTVideoEngine5 != null) {
                    longOption2 = tTVideoEngine5.getLongOption(61);
                }
                lValueOf2 = Long.valueOf(longOption2);
            }
            javaOnlyMap.put("cacheTime", lValueOf2);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    /* renamed from: mAudioFocusChangeListener$lambda-0, reason: not valid java name */
    public static final void m486mAudioFocusChangeListener$lambda0(LynxAudioTTView this$0, int i) {
        AudioEnginePlayer audioEnginePlayer;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != -2) {
            if (i != -1) {
                if (i == 1 && (audioEnginePlayer = this$0.mAudioEnginePlayer) != null) {
                    audioEnginePlayer.LJ();
                    return;
                }
                return;
            }
            AudioEnginePlayer audioEnginePlayer2 = this$0.mAudioEnginePlayer;
            if (audioEnginePlayer2 == null) {
                return;
            }
            audioEnginePlayer2.n = 3;
            TTVideoEngine tTVideoEngine = audioEnginePlayer2.d;
            if (tTVideoEngine == null) {
                return;
            }
            tTVideoEngine.stop();
            return;
        }
        AudioEnginePlayer audioEnginePlayer3 = this$0.mAudioEnginePlayer;
        if (audioEnginePlayer3 == null) {
            return;
        }
        audioEnginePlayer3.n = 2;
        TTVideoEngine tTVideoEngine2 = audioEnginePlayer3.d;
        if (tTVideoEngine2 == null) {
            return;
        }
        tTVideoEngine2.pause();
    }

    @LynxUIMethod
    public final void mute(ReadableMap params, Callback callback) {
        String strLIZ;
        TTVideoEngine tTVideoEngine;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> mute()");
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        boolean z = params.getBoolean("mute", false);
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null && (tTVideoEngine = audioEnginePlayer.d) != null) {
            tTVideoEngine.setIsMute(z);
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("currentTime", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", Control method: --> seek(), param is: ");
        sb.append(i);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
        if (audioEnginePlayer != null) {
            final ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 146);
            TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
            if (tTVideoEngine != null) {
                tTVideoEngine.seekTo(i, new SeekCompletionListener() { // from class: X.1GrO
                    @Override // com.ss.ttvideoengine.SeekCompletionListener
                    public final void onCompletion(boolean z) {
                        Function1 action = aLambdaS935S0100000_51;
                        Intrinsics.checkNotNullParameter(action, "$action");
                        action.invoke(Boolean.valueOf(z));
                    }
                });
            }
        }
        if (callback != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
            String strLIZIZ = null;
            if (audioEnginePlayer2 != null) {
                strLIZ = audioEnginePlayer2.LIZ();
            } else {
                strLIZ = null;
            }
            javaOnlyMap.put("currentSrcID", strLIZ);
            AudioEnginePlayer audioEnginePlayer3 = this.mAudioEnginePlayer;
            if (audioEnginePlayer3 != null) {
                strLIZIZ = audioEnginePlayer3.LIZIZ();
            }
            javaOnlyMap.put("loadingSrcID", strLIZIZ);
            objArr[1] = javaOnlyMap;
            callback.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void setVolume(ReadableMap params, Callback callback) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        double d = params.getDouble("volume", -1.0d);
        if (d >= 0.0d && d <= 1.0d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sign: ");
            sb.append(getSign());
            sb.append(", Control method: -> setVolume");
            sb.append(d);
            LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                float f = (float) d;
                audioEnginePlayer.n = 6;
                TTVideoEngine tTVideoEngine = audioEnginePlayer.d;
                if (tTVideoEngine != null) {
                    tTVideoEngine.setIntOption(415, 1);
                }
                TTVideoEngine tTVideoEngine2 = audioEnginePlayer.d;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.setVolume(f, f);
                }
            }
            if (callback != null) {
                Object[] objArr = new Object[2];
                objArr[0] = 0;
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                AudioEnginePlayer audioEnginePlayer2 = this.mAudioEnginePlayer;
                if (audioEnginePlayer2 != null) {
                    strLIZ = audioEnginePlayer2.LIZ();
                } else {
                    strLIZ = null;
                }
                javaOnlyMap.put("currentSrcID", strLIZ);
                objArr[1] = javaOnlyMap;
                callback.invoke(objArr);
                return;
            }
            return;
        }
        if (callback != null) {
            JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
            javaOnlyMap2.putString("msg", "The volume needs to be set between 0 and 1");
            callback.invoke(4, javaOnlyMap2);
        }
    }

    @Override // X.InterfaceC2349531GrM
    public void onError(String from, int i, String errMsg) {
        EventEmitter eventEmitter;
        String strLIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign: ");
        sb.append(getSign());
        sb.append(", onError -> code=");
        sb.append(i);
        sb.append(", errMsg=");
        sb.append(errMsg);
        LLog.i("LynxAudioTTView", StringBuilderCache.release(sb));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "error");
            AudioEnginePlayer audioEnginePlayer = this.mAudioEnginePlayer;
            if (audioEnginePlayer != null) {
                strLIZ = audioEnginePlayer.LIZ();
            } else {
                strLIZ = "";
            }
            lynxDetailEvent.addDetail("currentSrcID", strLIZ);
            lynxDetailEvent.addDetail("code", Integer.valueOf(i));
            lynxDetailEvent.addDetail("msg", errMsg);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
