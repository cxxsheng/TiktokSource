package com.ss.texturerender.effect.vr.director;

import android.os.Bundle;

/* loaded from: classes47.dex */
public interface IDirector {
    void getView(float[] fArr, int i);

    void reset();

    void setParam(Bundle bundle);

    void start();

    void stop();
}
