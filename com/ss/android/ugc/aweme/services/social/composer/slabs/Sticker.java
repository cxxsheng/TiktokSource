package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Sticker implements Slab, Serializable {
    public boolean deletable;
    public boolean interactive;
    public int layerWeight;
    public Pair<Float, Float> normalizedSize;
    public Pair<Float, Float> offset;
    public float rotate;
    public float scale;

    public final boolean getDeletable() {
        return this.deletable;
    }

    public final boolean getInteractive() {
        return this.interactive;
    }

    public final int getLayerWeight() {
        return this.layerWeight;
    }

    public final Pair<Float, Float> getNormalizedSize() {
        return this.normalizedSize;
    }

    public final Pair<Float, Float> getOffset() {
        return this.offset;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public Sticker() {
        Float fValueOf = Float.valueOf(-1.0f);
        this.normalizedSize = new Pair<>(fValueOf, fValueOf);
        this.scale = 1.0f;
        Float fValueOf2 = Float.valueOf(0.5f);
        this.offset = new Pair<>(fValueOf2, fValueOf2);
        this.deletable = true;
        this.interactive = true;
    }

    public final void setDeletable(boolean z) {
        this.deletable = z;
    }

    public final void setInteractive(boolean z) {
        this.interactive = z;
    }

    public final void setLayerWeight(int i) {
        this.layerWeight = i;
    }

    public final void setRotate(float f) {
        this.rotate = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setNormalizedSize(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.normalizedSize = pair;
    }

    public final void setOffset(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.offset = pair;
    }
}
