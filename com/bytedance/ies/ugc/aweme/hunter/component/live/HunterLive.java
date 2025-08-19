package com.bytedance.ies.ugc.aweme.hunter.component.live;

import android.content.Context;
import android.view.View;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class HunterLive extends LynxUI<HunterLiveContainer> {
    public HunterLive(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "awemeindex")
    public final void setAwemeIndex(int i) {
        ((HunterLiveContainer) this.mView).setAwemeIndex(i);
    }

    @LynxProp(name = "mute")
    public final void setMute(boolean z) {
        ((HunterLiveContainer) this.mView).setMuted(z);
    }

    @LynxUIMethod
    public final void checkRoomEndStatus(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HunterLiveContainer) this.mView).LIZLLL(callback);
    }

    @LynxUIMethod
    public final void pause(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HunterLiveContainer) this.mView).LJIIIIZZ(callback);
    }

    @LynxProp(name = "cachekey")
    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        ((HunterLiveContainer) this.mView).setCacheKey(cacheKey);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((HunterLiveContainer) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) {
        if (str != null) {
            ((HunterLiveContainer) this.mView).setPoster(str);
        }
    }

    @LynxUIMethod
    public final void stop(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HunterLiveContainer) this.mView).LJIIL(callback);
    }

    @LynxUIMethod
    public final void stopAndRelease(Callback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HunterLiveContainer) this.mView).LJIILIIL(callback);
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            HunterLiveContainer hunterLiveContainer = (HunterLiveContainer) this.mView;
            HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            hunterLiveContainer.setLogExtra(mapAsHashMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        HunterLiveContainer hunterLiveContainer = new HunterLiveContainer(context);
        hunterLiveContainer.setMEventChangeListener(new ALambdaS951S0100000_14(this, 54));
        return hunterLiveContainer;
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HunterLiveContainer) this.mView).LJIIIZ(params, callback);
    }
}
