package com.bytedance.android.livesdkapi.depend.model.live.toolbar;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomStreamDataObject {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;

    public final JSONObject getSdkParasObject() {
        return this.LIZIZ;
    }

    public final JSONObject getStreamDataObject() {
        return this.LIZ;
    }

    public RoomStreamDataObject(JSONObject streamDataObject, JSONObject sdkParasObject) {
        Intrinsics.checkNotNullParameter(streamDataObject, "streamDataObject");
        Intrinsics.checkNotNullParameter(sdkParasObject, "sdkParasObject");
        this.LIZ = streamDataObject;
        this.LIZIZ = sdkParasObject;
    }
}
