package com.ss.android.ugc.aweme.services.composer;

import java.io.Serializable;

/* loaded from: classes5.dex */
public final class CreationTmpResource implements Serializable {
    public Serializable templateModel;

    public final Serializable getTemplateModel() {
        return this.templateModel;
    }

    public CreationTmpResource() {
        this(null);
    }

    public final void setTemplateModel(Serializable serializable) {
        this.templateModel = serializable;
    }

    public CreationTmpResource(Serializable serializable) {
        this.templateModel = serializable;
    }
}
