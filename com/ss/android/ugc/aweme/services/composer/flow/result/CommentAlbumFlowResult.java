package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAlbumFlowResult implements IFlowResult {
    public final String functions;
    public String liveVideoPath;
    public final List<MediaModel> result;
    public String shootPicCmt;

    public final String getFunctions() {
        return this.functions;
    }

    public final String getLiveVideoPath() {
        return this.liveVideoPath;
    }

    public final List<MediaModel> getResult() {
        return this.result;
    }

    public final String getShootPicCmt() {
        return this.shootPicCmt;
    }

    public final void setLiveVideoPath(String str) {
        this.liveVideoPath = str;
    }

    public final void setShootPicCmt(String str) {
        this.shootPicCmt = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentAlbumFlowResult(List<? extends MediaModel> result, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.functions = str;
        this.shootPicCmt = str2;
        this.liveVideoPath = str3;
    }
}
