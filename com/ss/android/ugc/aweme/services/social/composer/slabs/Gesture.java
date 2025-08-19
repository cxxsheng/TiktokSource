package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class Gesture implements Slab, Serializable {
    public boolean movable = true;
    public boolean scalable = true;
    public boolean rotatable = true;
    public int fingersForMove = 1;

    public final int getFingersForMove() {
        return this.fingersForMove;
    }

    public final boolean getMovable() {
        return this.movable;
    }

    public final boolean getRotatable() {
        return this.rotatable;
    }

    public final boolean getScalable() {
        return this.scalable;
    }

    public final void setFingersForMove(int i) {
        this.fingersForMove = i;
    }

    public final void setMovable(boolean z) {
        this.movable = z;
    }

    public final void setRotatable(boolean z) {
        this.rotatable = z;
    }

    public final void setScalable(boolean z) {
        this.scalable = z;
    }
}
