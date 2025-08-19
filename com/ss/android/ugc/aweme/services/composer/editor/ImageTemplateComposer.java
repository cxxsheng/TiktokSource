package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class ImageTemplateComposer implements Slab, Serializable {
    public SlideImageTemplateModel templateModel;

    public final SlideImageTemplateModel getTemplateModel() {
        return this.templateModel;
    }

    public final void setTemplateModel(SlideImageTemplateModel slideImageTemplateModel) {
        this.templateModel = slideImageTemplateModel;
    }
}
