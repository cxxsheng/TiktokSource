package com.bytedance.sdk.xbridge.cn.runtime.depend;

import android.content.Context;
import java.util.Map;

/* loaded from: classes19.dex */
public abstract class AbsRouteOpenHandler {
    public AbsRouteOpenHandler LIZ;
    public AbsRouteOpenHandler LIZIZ;

    public abstract boolean openSchema(String str, Map<String, ? extends Object> map, Context context);

    public final AbsRouteOpenHandler getExceptionHandler() {
        return this.LIZIZ;
    }

    public final AbsRouteOpenHandler getNextHandler() {
        return this.LIZ;
    }

    public final void setExceptionHandler(AbsRouteOpenHandler absRouteOpenHandler) {
        this.LIZIZ = absRouteOpenHandler;
    }

    public final void setNextHandler(AbsRouteOpenHandler absRouteOpenHandler) {
        this.LIZ = absRouteOpenHandler;
    }
}
