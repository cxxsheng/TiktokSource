package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.io.Serializable;

/* loaded from: classes9.dex */
public final class EccsEditorCompileFlowResult extends EccsAlbumCameraBaseFlowResult {
    public final IFlowResult result;

    public final IFlowResult getResult() {
        return this.result;
    }

    public EccsEditorCompileFlowResult(IFlowResult iFlowResult, Serializable serializable) {
        super(serializable);
        this.result = iFlowResult;
    }
}
