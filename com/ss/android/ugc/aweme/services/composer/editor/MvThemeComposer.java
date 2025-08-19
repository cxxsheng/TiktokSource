package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class MvThemeComposer implements Slab, Serializable {
    public MvThemeCreationData mvThemeCreationData;

    public final MvThemeCreationData getMvThemeCreationData() {
        return this.mvThemeCreationData;
    }

    public final void setMvThemeCreationData(MvThemeCreationData mvThemeCreationData) {
        this.mvThemeCreationData = mvThemeCreationData;
    }
}
