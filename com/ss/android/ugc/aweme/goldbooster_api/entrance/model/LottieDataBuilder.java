package com.ss.android.ugc.aweme.goldbooster_api.entrance.model;

import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;

/* loaded from: classes19.dex */
public final class LottieDataBuilder {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public float LJI;
    public float LJII;
    public int LJIIIIZZ;
    public LottieData.Type LIZ = LottieData.Type.File;
    public boolean LJFF = true;
    public boolean LJIIIZ = true;
    public final float LJIIJ = 5.0f;

    public final void setCancelWhenClick(boolean z) {
        this.LJFF = z;
    }

    public final void setFilePath(String str) {
        this.LIZLLL = str;
    }

    public final void setHeight(float f) {
        this.LJII = f;
    }

    public final void setRepeatCount(int i) {
        this.LJ = i;
    }

    public final void setType(LottieData.Type type) {
        this.LIZ = type;
    }

    public final void setWidth(float f) {
        this.LJI = f;
    }
}
