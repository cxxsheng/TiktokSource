package com.ss.android.ugc.aweme.shortvideo.newcover;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NleCoverEditExportModel implements Serializable {
    public String coverPath;
    public NewCoverLayerMobParams newCoverLayerMobParams;
    public NleCoverEditDraftModel nleCoverEditDraftModel;

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final NewCoverLayerMobParams getNewCoverLayerMobParams() {
        return this.newCoverLayerMobParams;
    }

    public final NleCoverEditDraftModel getNleCoverEditDraftModel() {
        return this.nleCoverEditDraftModel;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NleCoverEditExportModel(coverPath='");
        sb.append(this.coverPath);
        sb.append("', nleCoverEditDraftModel=");
        sb.append(this.nleCoverEditDraftModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setNewCoverLayerMobParams(NewCoverLayerMobParams newCoverLayerMobParams) {
        this.newCoverLayerMobParams = newCoverLayerMobParams;
    }

    public final void setNleCoverEditDraftModel(NleCoverEditDraftModel nleCoverEditDraftModel) {
        this.nleCoverEditDraftModel = nleCoverEditDraftModel;
    }

    public final void setCoverPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverPath = str;
    }

    public NleCoverEditExportModel(String coverPath) {
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        this.coverPath = coverPath;
    }
}
