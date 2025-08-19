package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicCoverCellState extends C05I4 {
    public final UrlModel coverModel;
    public final C1746200vQt preLoadPicData;
    public final boolean show;

    public final MusicCoverCellState copy(boolean z, C1746200vQt c1746200vQt, UrlModel urlModel) {
        return new MusicCoverCellState(z, c1746200vQt, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicCoverCellState)) {
            return false;
        }
        MusicCoverCellState musicCoverCellState = (MusicCoverCellState) obj;
        return this.show == musicCoverCellState.show && Intrinsics.areEqual(this.preLoadPicData, musicCoverCellState.preLoadPicData) && Intrinsics.areEqual(this.coverModel, musicCoverCellState.coverModel);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        C1746200vQt c1746200vQt = this.preLoadPicData;
        int iHashCode = (i + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        UrlModel urlModel = this.coverModel;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCoverCellState(show=");
        sb.append(this.show);
        sb.append(", preLoadPicData=");
        sb.append(this.preLoadPicData);
        sb.append(", coverModel=");
        sb.append(this.coverModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getCoverModel() {
        return this.coverModel;
    }

    public final C1746200vQt getPreLoadPicData() {
        return this.preLoadPicData;
    }

    public final boolean getShow() {
        return this.show;
    }

    public MusicCoverCellState() {
        this(true, null, null);
    }

    public MusicCoverCellState(boolean z, C1746200vQt c1746200vQt, UrlModel urlModel) {
        this.show = z;
        this.preLoadPicData = c1746200vQt;
        this.coverModel = urlModel;
    }
}
