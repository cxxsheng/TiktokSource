package com.ss.android.ugc.playerkit.simapicommon.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimVideoStyle implements Serializable {
    public final int dimension;
    public final int projectionModel;
    public final int streamingType;
    public final int videoStyle;
    public final int viewSize;

    public int getDimension() {
        return this.dimension;
    }

    public int getProjectionModel() {
        return this.projectionModel;
    }

    public int getStreamingType() {
        return this.streamingType;
    }

    public int getVideoStyle() {
        return this.videoStyle;
    }

    public int getViewSize() {
        return this.viewSize;
    }

    public static SimVideoStyle fromJSON(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new SimVideoStyle(jSONObject.optInt("Vstyle", 0), jSONObject.optInt("Dimension", 0), jSONObject.optInt("ProjectionModel", 0), jSONObject.optInt("ViewSize", 0), jSONObject.optInt("VRStreamingType", 0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim39", "fjson", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public SimVideoStyle(int i, int i2, int i3, int i4, int i5) {
        this.videoStyle = i;
        this.dimension = i2;
        this.projectionModel = i3;
        this.viewSize = i4;
        this.streamingType = i5;
    }
}
