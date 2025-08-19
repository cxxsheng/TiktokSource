package com.bytedance.ies.ugc.aweme.hunter.component.photo;

import X.C09DR;
import X.C1682850tmi;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.component.LynxVideoState;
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
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class HunterPhotoAlbum extends LynxUI<HunterPhotoAlbumView> implements ByteXGenericLifecycleObserver {
    public LynxVideoState a;
    public String b;
    public String c;
    public boolean d;

    @LynxUIMethod
    public final void exitFullScreen(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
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
            HunterPhotoAlbumView hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView;
            C09DR c09dr = hunterPhotoAlbumView.c;
            if (c09dr != null) {
                c09dr.pause();
            }
            CommonHorizonView commonHorizonView = hunterPhotoAlbumView.r;
            if (commonHorizonView != null) {
                commonHorizonView.pauseLoop();
            }
            this.d = false;
        }
    }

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
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LynxVideoState lynxVideoState = this.a;
        if (lynxVideoState != LynxVideoState.INIT && lynxVideoState != LynxVideoState.CREATE) {
            if (this.d) {
                ((HunterPhotoAlbumView) this.mView).LJJLIIIJLJLI();
                return;
            }
            ((HunterPhotoAlbumView) this.mView).LJJLIIIJLJLI();
            HunterPhotoAlbumView hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView;
            C09DR c09dr = hunterPhotoAlbumView.c;
            if (c09dr != null) {
                c09dr.pause();
            }
            CommonHorizonView commonHorizonView = hunterPhotoAlbumView.r;
            if (commonHorizonView == null) {
                return;
            }
            commonHorizonView.pauseLoop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() throws JSONException {
        HunterPhotoAlbumView hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView;
        hunterPhotoAlbumView.getClass();
        HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
        String str = hunterPhotoAlbumView.f;
        hunterDataManager.getClass();
        HunterDataManager.LIZ(str);
        C09DR c09dr = hunterPhotoAlbumView.c;
        if (c09dr != null) {
            c09dr.stop();
        }
        CommonHorizonView commonHorizonView = hunterPhotoAlbumView.r;
        if (commonHorizonView != null) {
            commonHorizonView.stopLoop();
        }
        hunterPhotoAlbumView.b.unbind(DVideoContainerModule.class);
        CommonHorizonView commonHorizonView2 = hunterPhotoAlbumView.r;
        if (commonHorizonView2 != null) {
            commonHorizonView2.unbind();
        }
        Function0<Unit> function0 = hunterPhotoAlbumView.q;
        if (function0 != null) {
            function0.invoke();
            hunterPhotoAlbumView.q = null;
        }
        HunterDataManager.LIZIZ(hunterPhotoAlbumView.g, hunterPhotoAlbumView.f);
        this.a = LynxVideoState.DESTROY;
    }

    @LynxProp(name = "fastPlay")
    public final void fastPlay(boolean z) {
        ((HunterPhotoAlbumView) this.mView).setFastPlay(z);
    }

    @LynxProp(name = "awemeindex")
    public final void setAwemeIndex(int i) {
        ((HunterPhotoAlbumView) this.mView).setAwemeIndex(i);
    }

    @LynxProp(name = "edgeTouchable")
    public final void setEdgeTouchable(boolean z) {
        ((HunterPhotoAlbumView) this.mView).setEdgeTouchable(z);
    }

    @LynxProp(name = "inittime")
    public final void setInitTime(int i) {
        ((HunterPhotoAlbumView) this.mView).setInitTime(i);
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        ((HunterPhotoAlbumView) this.mView).setLoop(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((HunterPhotoAlbumView) this.mView).setMuted(z);
    }

    @LynxProp(name = "rate")
    public final void setRate(double d) {
        ((HunterPhotoAlbumView) this.mView).setRate(d);
    }

    @LynxProp(name = "touchable")
    public final void setTouchable(boolean z) {
        ((HunterPhotoAlbumView) this.mView).setTouchable(z);
    }

    public HunterPhotoAlbum(LynxContext lynxContext) {
        super(lynxContext);
        this.a = LynxVideoState.INIT;
        this.b = "contain";
        this.c = "";
    }

    @LynxProp(name = "cachekey")
    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        ((HunterPhotoAlbumView) this.mView).setCacheKey(cacheKey);
    }

    @LynxProp(name = "sessionid")
    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ((HunterPhotoAlbumView) this.mView).setSessionId(sessionId);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        ReadableMap map;
        HunterPhotoAlbumView hunterPhotoAlbumView;
        super.afterPropsUpdated(stylesDiffMap);
        if (stylesDiffMap != null && (map = stylesDiffMap.getMap("logextra")) != null && (hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView) != null) {
            HashMap<String, Object> mapAsHashMap = map.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            hunterPhotoAlbumView.setLogExtra(mapAsHashMap);
        }
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HunterPhotoAlbumView hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView;
        HashMap<String, Object> mapAsHashMap = logExtra.asHashMap();
        Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
        hunterPhotoAlbumView.setLogExtra(mapAsHashMap);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.b = objectFit;
        ((HunterPhotoAlbumView) this.mView).LJII(this.c, objectFit);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        this.c = poster;
        ((HunterPhotoAlbumView) this.mView).LJII(poster, this.b);
    }

    @LynxUIMethod
    public final void play(Callback callback) {
        String aid;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = true;
        if (this.a != LynxVideoState.READY) {
            this.a = ((HunterPhotoAlbumView) this.mView).LIZIZ();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "play");
        javaOnlyMap.putString("aweme_index", String.valueOf(((HunterPhotoAlbumView) this.mView).getMAwemeIndex()));
        Aweme mAweme = ((HunterPhotoAlbumView) this.mView).getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        javaOnlyMap.putString("aweme_id", aid);
        int i = C1682850tmi.LIZ[this.a.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error state: ");
                sb.append(this.a);
                javaOnlyMap.putString("message", StringBuilderCache.release(sb));
                callback.invoke(1, javaOnlyMap);
                return;
            }
            CommonHorizonView commonHorizonView = ((HunterPhotoAlbumView) this.mView).r;
            if (commonHorizonView != null) {
                commonHorizonView.resumeLoop();
            }
            javaOnlyMap.putString("message", "success");
            callback.invoke(0, javaOnlyMap);
            return;
        }
        ((HunterPhotoAlbumView) this.mView).LJJLIIIJLJLI();
        this.d = true;
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        HunterPhotoAlbumView hunterPhotoAlbumView = new HunterPhotoAlbumView(context, String.valueOf(getLynxContext().getLynxView().hashCode()));
        hunterPhotoAlbumView.setMEventChangeListener(new ALambdaS951S0100000_14(this, 55));
        return hunterPhotoAlbumView;
    }

    @LynxUIMethod
    public final void scrollToIndex(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = params.getInt("index", 0);
        params.getBoolean("animated", false);
        CommonHorizonView commonHorizonView = ((HunterPhotoAlbumView) this.mView).r;
        if (commonHorizonView != null) {
            commonHorizonView.seek(i, true);
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "scrollToIndex");
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        String aid;
        C09DR c09dr;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean z = params.getBoolean("just_image", false);
        this.d = false;
        this.a = ((HunterPhotoAlbumView) this.mView).LIZIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "pause");
        javaOnlyMap.putString("aweme_index", String.valueOf(((HunterPhotoAlbumView) this.mView).getMAwemeIndex()));
        Aweme mAweme = ((HunterPhotoAlbumView) this.mView).getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        javaOnlyMap.putString("aweme_id", aid);
        int i = C1682850tmi.LIZ[this.a.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error state: ");
            sb.append(this.a);
            javaOnlyMap.putString("message", StringBuilderCache.release(sb));
            callback.invoke(1, javaOnlyMap);
            return;
        }
        HunterPhotoAlbumView hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView;
        if (!z && (c09dr = hunterPhotoAlbumView.c) != null) {
            c09dr.pause();
        }
        CommonHorizonView commonHorizonView = hunterPhotoAlbumView.r;
        if (commonHorizonView != null) {
            commonHorizonView.pauseLoop();
        }
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long j = params.getLong("position");
        boolean z = params.getBoolean("play");
        this.a = ((HunterPhotoAlbumView) this.mView).LIZIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "seek");
        int i = C1682850tmi.LIZ[this.a.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            javaOnlyMap.putLong("seek_time", j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error state: ");
            sb.append(this.a);
            javaOnlyMap.putString("message", StringBuilderCache.release(sb));
            callback.invoke(1, javaOnlyMap);
            return;
        }
        ((HunterPhotoAlbumView) this.mView).LJI(j, z);
        javaOnlyMap.putString("message", "success");
        javaOnlyMap.putLong("seek_time", j);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = ((HunterPhotoAlbumView) this.mView).LIZIZ();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "stop");
        int i = C1682850tmi.LIZ[this.a.ordinal()];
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
                HunterPhotoAlbumView hunterPhotoAlbumView = (HunterPhotoAlbumView) this.mView;
                C09DR c09dr = hunterPhotoAlbumView.c;
                if (c09dr != null) {
                    c09dr.pause();
                }
                C09DR c09dr2 = hunterPhotoAlbumView.c;
                if (c09dr2 != null) {
                    c09dr2.seek(0.0f);
                }
                CommonHorizonView commonHorizonView = hunterPhotoAlbumView.r;
                if (commonHorizonView != null) {
                    commonHorizonView.pauseLoop();
                }
                CommonHorizonView commonHorizonView2 = hunterPhotoAlbumView.r;
                if (commonHorizonView2 != null) {
                    commonHorizonView2.seek(0.0f, true);
                }
                javaOnlyMap.putString("message", "success");
                callback.invoke(0, javaOnlyMap);
                return;
            }
            ((HunterPhotoAlbumView) this.mView).LJI(0L, false);
            javaOnlyMap.putString("message", "success");
            callback.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.putString("message", "success");
        callback.invoke(0, javaOnlyMap);
    }
}
