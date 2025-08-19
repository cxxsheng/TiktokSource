package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;

/* loaded from: classes5.dex */
public class FilterComposer implements Slab, Serializable {
    public String filterId;
    public Float filterIntensity;

    public final String getFilterId() {
        return this.filterId;
    }

    public final Float getFilterIntensity() {
        return this.filterIntensity;
    }

    public final void setFilterId(String str) {
        this.filterId = str;
    }

    public final void setFilterIntensity(Float f) {
        this.filterIntensity = f;
    }
}
