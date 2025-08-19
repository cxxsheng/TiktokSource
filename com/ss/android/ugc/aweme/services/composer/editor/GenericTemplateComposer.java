package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class GenericTemplateComposer implements Slab, Serializable {
    public SlideGenericTemplateModel genericTemplateModel;

    public final SlideGenericTemplateModel getGenericTemplateModel() {
        return this.genericTemplateModel;
    }

    public final void setGenericTemplateModel(SlideGenericTemplateModel slideGenericTemplateModel) {
        this.genericTemplateModel = slideGenericTemplateModel;
    }
}
