package com.relax.runtime.gen;

import X.C949170ahM;
import X.C949250ahU;

/* loaded from: classes16.dex */
public class MediaQuery {
    public final long LIZ;

    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativeaddListener(long j, GlobalStateChangeCallback globalStateChangeCallback, String str);

    private native GlobalState nativefetchCurrentState(long j, String str);

    private native void nativeremoveAllListeners(long j);

    private native void nativeremoveListener(long j, GlobalStateChangeCallback globalStateChangeCallback);

    public MediaQuery() {
    }

    public final void LIZ() {
        nativeDestroy(this.LIZ);
    }

    public final GlobalState LIZJ() {
        return nativefetchCurrentState(this.LIZ, "{\"type\":\"class\",\"class\":\"com.relax.runtime.gen.GlobalState\",\"fields\":{\"screenWidth\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"screenWidth\",\"index\":0},\"screenHeight\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"screenHeight\",\"index\":1},\"viewportWidth\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"viewportWidth\",\"index\":2},\"viewportHeight\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"viewportHeight\",\"index\":3},\"devicePixelRatio\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"devicePixelRatio\",\"index\":4},\"fontScale\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"fontScale\",\"index\":5},\"nightMode\":{\"type\":\"primitive\",\"class\":\"boolean\",\"name\":\"nightMode\",\"index\":6},\"platform\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"platform\",\"index\":7},\"relaxVersion\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"relaxVersion\",\"index\":8}}}");
    }

    public final void LIZIZ(C949170ahM c949170ahM) {
        nativeaddListener(this.LIZ, c949170ahM, "{\"type\":\"class\",\"class\":\"com.relax.runtime.gen.GlobalState\",\"fields\":{\"screenWidth\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"screenWidth\",\"index\":0},\"screenHeight\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"screenHeight\",\"index\":1},\"viewportWidth\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"viewportWidth\",\"index\":2},\"viewportHeight\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"viewportHeight\",\"index\":3},\"devicePixelRatio\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"devicePixelRatio\",\"index\":4},\"fontScale\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"fontScale\",\"index\":5},\"nightMode\":{\"type\":\"primitive\",\"class\":\"boolean\",\"name\":\"nightMode\",\"index\":6},\"platform\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"platform\",\"index\":7},\"relaxVersion\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"relaxVersion\",\"index\":8}}}");
    }

    public final void LIZLLL(C949250ahU c949250ahU) {
        nativeremoveListener(this.LIZ, c949250ahU);
    }

    public MediaQuery(long j) {
        this.LIZ = nativeCreate(j);
    }
}
