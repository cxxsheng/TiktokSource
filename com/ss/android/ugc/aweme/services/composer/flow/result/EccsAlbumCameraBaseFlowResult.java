package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.io.Serializable;

/* loaded from: classes9.dex */
public class EccsAlbumCameraBaseFlowResult implements IFlowResult, Serializable {
    public final Serializable actionParams;

    public final Serializable getActionParams() {
        return this.actionParams;
    }

    public EccsAlbumCameraBaseFlowResult(Serializable serializable) {
        this.actionParams = serializable;
    }
}
