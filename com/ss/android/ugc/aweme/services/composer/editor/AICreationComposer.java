package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AICreationComposer implements Slab, Serializable {
    public AICreationModel aiCreationModel;
    public AigcInfoModel aigcInfoModel;

    public final AICreationModel getAiCreationModel() {
        return this.aiCreationModel;
    }

    public final AigcInfoModel getAigcInfoModel() {
        return this.aigcInfoModel;
    }

    public final void setAiCreationModel(AICreationModel aICreationModel) {
        this.aiCreationModel = aICreationModel;
    }

    public final void setAigcInfoModel(AigcInfoModel aigcInfoModel) {
        this.aigcInfoModel = aigcInfoModel;
    }
}
