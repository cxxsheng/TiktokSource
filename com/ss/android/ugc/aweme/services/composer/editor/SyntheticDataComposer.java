package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes9.dex */
public class SyntheticDataComposer implements Slab, Serializable {
    public Map<String, Object> metadataMap;

    public final Map<String, Object> getMetadataMap() {
        return this.metadataMap;
    }

    public final void setMetadataMap(Map<String, Object> map) {
        this.metadataMap = map;
    }
}
