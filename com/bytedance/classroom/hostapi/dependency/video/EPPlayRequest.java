package com.bytedance.classroom.hostapi.dependency.video;

import com.google.gson.JsonElement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EPPlayRequest {
    public final String LIZ;
    public String LIZIZ;
    public List<? extends JsonElement> LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public float LJFF;
    public IEPVideoResolution LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public double LJIIJ;

    public final boolean isAudio() {
        return this.LJII;
    }

    public final void setAudio(boolean z) {
        this.LJII = z;
    }

    public EPPlayRequest(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = requestId;
        this.LJ = true;
        this.LJFF = 1.0f;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
    }
}
