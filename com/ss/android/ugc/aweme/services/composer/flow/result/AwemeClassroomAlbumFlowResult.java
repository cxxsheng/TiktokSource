package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.util.List;

/* loaded from: classes5.dex */
public final class AwemeClassroomAlbumFlowResult implements IFlowResult {
    public final List<MediaModel> mediaModelList;

    public final List<MediaModel> getMediaModelList() {
        return this.mediaModelList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AwemeClassroomAlbumFlowResult(List<? extends MediaModel> list) {
        this.mediaModelList = list;
    }
}
