package com.ss.android.ugc.aweme.services.composer.publish;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.LinkedHashMap;

/* loaded from: classes5.dex */
public class PublishComposerCompat extends PublishComposer implements Slab {
    public String cover;

    public final String getCover() {
        return this.cover;
    }

    public PublishComposerCompat() {
        super(null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null);
    }

    public final void setCover(String str) {
        this.cover = str;
    }
}
