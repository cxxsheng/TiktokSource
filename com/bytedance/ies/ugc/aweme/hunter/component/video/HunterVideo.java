package com.bytedance.ies.ugc.aweme.hunter.component.video;

import X.C09DR;
import X.C1682860tmj;
import X.C1682970tmu;
import X.C1682990tmw;
import X.InterfaceC1685040tqF;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.component.LynxVideoState;
import com.bytedance.ies.ugc.aweme.hunter.component.video.HunterVideo;
import com.bytedance.ies.ugc.aweme.hunter.component.video.quick.HunterOnFeedRootModule;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class HunterVideo extends LynxUI<C1682970tmu> implements ByteXGenericLifecycleObserver {
    public LynxVideoState a;
    public boolean b;
    public C1682990tmw c;
    public boolean d;

    @LynxUIMethod
    public final void exitFullScreen(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @LynxProp(name = "hunterdatasessionid")
    public final void hunterDataSessionId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @LynxUIMethod
    public final void requestFullScreen(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LynxVideoState lynxVideoState = this.a;
        if (lynxVideoState != LynxVideoState.INIT && lynxVideoState != LynxVideoState.CREATE) {
            C09DR c09dr = ((C1682970tmu) this.mView).b;
            if (c09dr != null) {
                c09dr.pause();
            }
            this.b = false;
        }
    }

    @LynxUIMethod
    public final void prepare() {
        C09DR c09dr;
        C1682970tmu c1682970tmu = (C1682970tmu) this.mView;
        Aweme aweme = c1682970tmu.d;
        if (aweme != null && (c09dr = c1682970tmu.b) != null) {
            c09dr.LJJJJZI(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(c1682970tmu, 61)));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        C1682970tmu c1682970tmu = (C1682970tmu) this.mView;
        if (c1682970tmu != null) {
            C09DR c09dr = c1682970tmu.b;
            if (c09dr != null) {
                c09dr.pause();
            }
            C09DR c09dr2 = c1682970tmu.b;
            if (c09dr2 != null) {
                c09dr2.seek(0.0f);
            }
        }
        C1682990tmw c1682990tmw = this.c;
        if (c1682990tmw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriber");
            c1682990tmw = null;
        }
        EventCenter.unregisterJsEventSubscriber("exitHunterVideoFullScreen", c1682990tmw);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0tmw, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void initialize() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.initialize();
        this.a = LynxVideoState.CREATE;
        Object baseContext = getLynxContext().getBaseContext();
        if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        ?? r1 = new JsEventSubscriber() { // from class: X.0tmw
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                String sessionId;
                boolean z;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (string = params.getString("sessionId")) != null) {
                    C1682970tmu c1682970tmu = (C1682970tmu) this.a.mView;
                    if (c1682970tmu != null) {
                        sessionId = c1682970tmu.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    if (Intrinsics.areEqual(string, sessionId)) {
                        HunterVideo hunterVideo = this.a;
                        XReadableMap params2 = jsEvent.getParams();
                        if (params2 != null) {
                            z = params2.getBoolean("pausePlay");
                        } else {
                            z = false;
                        }
                        hunterVideo.b = !z;
                        XReadableMap params3 = jsEvent.getParams();
                        if (params3 != null) {
                            double d = params3.getDouble("playSpeed");
                            HunterVideo hunterVideo2 = this.a;
                            if (d > 0.0d) {
                                ((C1682970tmu) hunterVideo2.mView).setSpeed((float) d);
                            }
                        }
                    }
                }
            }
        };
        this.c = r1;
        EventCenter.registerJsEventSubscriber("exitHunterVideoFullScreen", r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() throws JSONException {
        C1682970tmu c1682970tmu = (C1682970tmu) this.mView;
        c1682970tmu.getClass();
        HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
        String str = c1682970tmu.f;
        hunterDataManager.getClass();
        HunterDataManager.LIZ(str);
        C09DR c09dr = c1682970tmu.b;
        if (c09dr != null) {
            c09dr.stop();
        }
        c1682970tmu.a.unbind(DVideoContainerModule.class);
        c1682970tmu.a.unbind(HunterOnFeedRootModule.class);
        HunterDataManager.LIZIZ(c1682970tmu.h, c1682970tmu.f);
        this.a = LynxVideoState.DESTROY;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LynxVideoState lynxVideoState = this.a;
        if (lynxVideoState != LynxVideoState.INIT && lynxVideoState != LynxVideoState.CREATE) {
            if (this.b) {
                ((C1682970tmu) this.mView).LJJLIIIJLJLI();
                return;
            }
            if (!this.d) {
                ((C1682970tmu) this.mView).LJJLIIIJLJLI();
                C09DR c09dr = ((C1682970tmu) this.mView).b;
                if (c09dr != null) {
                    c09dr.pause();
                    return;
                }
                return;
            }
            TimonTransmit.android_view_View_post(this.mView, new Runnable() { // from class: X.0tmv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    T t2 = this.a.mView;
                    Intrinsics.checkNotNullExpressionValue(t2, "access$getMView$p$s-207749957(...)");
                    int screenWidth = UIUtils.getScreenWidth(t2.getContext());
                    int screenHeight = UIUtils.getScreenHeight(t2.getContext());
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(t2, iArr);
                    int i2 = iArr[0];
                    if (i2 < screenWidth && i2 + t2.getWidth() > 0 && (i = iArr[1]) < screenHeight && i + t2.getHeight() > 0) {
                        HunterVideo hunterVideo = this.a;
                        if (hunterVideo.b) {
                            ((C1682970tmu) hunterVideo.mView).LJJLIIIJLJLI();
                            return;
                        }
                        ((C1682970tmu) hunterVideo.mView).LJJLIIIJLJLI();
                        C09DR c09dr2 = ((C1682970tmu) this.a.mView).b;
                        if (c09dr2 == null) {
                            return;
                        }
                        c09dr2.pause();
                    }
                }
            });
        }
    }

    @LynxProp(name = "resumestrict")
    public final void setResumeStrict(boolean z) {
        this.d = z;
    }

    public HunterVideo(LynxContext lynxContext) {
        super(lynxContext);
        this.a = LynxVideoState.INIT;
    }

    @LynxProp(name = "autozoom")
    public final void autoResizeViewEnable(boolean z) {
        ((C1682970tmu) this.mView).setAutoResizeViewEnable(z);
    }

    @LynxProp(name = "awemeindex")
    public final void setAwemeIndex(int i) {
        ((C1682970tmu) this.mView).setAwemeIndex(i);
    }

    @LynxProp(name = "inittime")
    public final void setInitTime(int i) {
        ((C1682970tmu) this.mView).setInitTime(i);
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        ((C1682970tmu) this.mView).setLoop(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((C1682970tmu) this.mView).setMuted(z);
    }

    @LynxProp(name = "rate")
    public final void setRate(double d) {
        ((C1682970tmu) this.mView).setRate(d);
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float f) {
        ((C1682970tmu) this.mView).setSpeed(f);
    }

    @LynxProp(name = "cachekey")
    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        ((C1682970tmu) this.mView).setCacheKey(cacheKey);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((C1682970tmu) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        ((C1682970tmu) this.mView).setPoster(poster);
    }

    @LynxProp(name = "sessionid")
    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ((C1682970tmu) this.mView).setSessionId(sessionId);
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            C1682970tmu c1682970tmu = (C1682970tmu) this.mView;
            HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            c1682970tmu.setLogExtra(mapAsHashMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        ReadableMap map;
        C1682970tmu c1682970tmu;
        super.afterPropsUpdated(stylesDiffMap);
        if (stylesDiffMap != null && (map = stylesDiffMap.getMap("logextra")) != null && (c1682970tmu = (C1682970tmu) this.mView) != null) {
            HashMap<String, Object> mapAsHashMap = map.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            c1682970tmu.setLogExtra(mapAsHashMap);
        }
        C1682970tmu c1682970tmu2 = (C1682970tmu) this.mView;
        if (c1682970tmu2 != null) {
            c1682970tmu2.LIZ(stylesDiffMap);
        }
    }

    @LynxUIMethod
    public final void pause(Callback callback) {
        String aid;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = false;
        this.a = ((C1682970tmu) this.mView).LIZIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "pause");
        javaOnlyMap.putString("aweme_index", String.valueOf(((C1682970tmu) this.mView).getMAwemeIndex()));
        Aweme mAweme = ((C1682970tmu) this.mView).getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        javaOnlyMap.putString("aweme_id", aid);
        int i = C1682860tmj.LIZ[this.a.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error state: ");
            sb.append(this.a);
            javaOnlyMap.putString("message", StringBuilderCache.release(sb));
            callback.invoke(1, javaOnlyMap);
            return;
        }
        C09DR c09dr = ((C1682970tmu) this.mView).b;
        if (c09dr != null) {
            c09dr.pause();
        }
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void play(Callback callback) {
        String aid;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = true;
        if (this.a != LynxVideoState.READY) {
            this.a = ((C1682970tmu) this.mView).LIZIZ();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "play");
        javaOnlyMap.putString("aweme_index", String.valueOf(((C1682970tmu) this.mView).getMAwemeIndex()));
        Aweme mAweme = ((C1682970tmu) this.mView).getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        javaOnlyMap.putString("aweme_id", aid);
        int i = C1682860tmj.LIZ[this.a.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error state: ");
                sb.append(this.a);
                javaOnlyMap.putString("message", StringBuilderCache.release(sb));
                callback.invoke(1, javaOnlyMap);
                return;
            }
            javaOnlyMap.putString("message", "success");
            callback.invoke(0, javaOnlyMap);
            return;
        }
        ((C1682970tmu) this.mView).LJJLIIIJLJLI();
        this.b = true;
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1682970tmu c1682970tmu = new C1682970tmu(context);
        c1682970tmu.setMEventChangeListener(new ALambdaS951S0100000_14(this, 56));
        return c1682970tmu;
    }

    @LynxUIMethod
    public final void getPlayerInfo(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(0, ((C1682970tmu) this.mView).getPlayerInfo());
    }

    @LynxUIMethod
    public final void setSpeedM(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = params.getString("speed");
        if (string != null) {
            setSpeed(Float.parseFloat(string));
            callback.invoke(0);
        } else {
            callback.invoke(1);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long j = params.getLong("position");
        boolean z = params.getBoolean("play");
        this.a = ((C1682970tmu) this.mView).LIZIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "seek");
        int i = C1682860tmj.LIZ[this.a.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            javaOnlyMap.putLong("seek_time", j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error state: ");
            sb.append(this.a);
            javaOnlyMap.putString("message", StringBuilderCache.release(sb));
            callback.invoke(1, javaOnlyMap);
            return;
        }
        ((C1682970tmu) this.mView).LJFF(j, z);
        javaOnlyMap.putString("message", "success");
        javaOnlyMap.putLong("seek_time", j);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = ((C1682970tmu) this.mView).LIZIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "stop");
        int i = C1682860tmj.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error state: ");
                    sb.append(this.a);
                    javaOnlyMap.putString("message", StringBuilderCache.release(sb));
                    callback.invoke(1, javaOnlyMap);
                    return;
                }
                C1682970tmu c1682970tmu = (C1682970tmu) this.mView;
                C09DR c09dr = c1682970tmu.b;
                if (c09dr != null) {
                    c09dr.pause();
                }
                C09DR c09dr2 = c1682970tmu.b;
                if (c09dr2 != null) {
                    c09dr2.seek(0.0f);
                }
                javaOnlyMap.putString("message", "success");
                callback.invoke(0, javaOnlyMap);
                return;
            }
            ((C1682970tmu) this.mView).LJFF(0L, false);
            javaOnlyMap.putString("message", "success");
            callback.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }
}
