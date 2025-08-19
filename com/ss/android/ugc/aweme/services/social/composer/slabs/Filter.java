package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Filter implements Slab, Serializable {
    public String id = "";
    public float filterIntensity = 1.0f;

    public final float getFilterIntensity() {
        return this.filterIntensity;
    }

    public final String getId() {
        return this.id;
    }

    public final void setFilterIntensity(float f) {
        this.filterIntensity = f;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }
}
