package com.ss.android.ugc.playerkit.model.meta;

import java.io.Serializable;

/* loaded from: classes36.dex */
public class GearVQMInfo implements Serializable {
    public int vqm1080And720;
    public int vqm720And540;

    public int getVqm1080And720() {
        return this.vqm1080And720;
    }

    public int getVqm720And540() {
        return this.vqm720And540;
    }

    public void setVqm1080And720(int i) {
        this.vqm1080And720 = i;
    }

    public void setVqm720And540(int i) {
        this.vqm720And540 = i;
    }

    public GearVQMInfo(int i, int i2) {
        this.vqm1080And720 = i;
        this.vqm720And540 = i2;
    }
}
