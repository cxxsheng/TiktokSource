package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreviewDockerState implements State {
    public final ArrayList<CutSameVideoImageExtraData> cutSamExtraDataList;
    public final int maxVideoCount;
    public final int minVideoCount;
    public final boolean userCutSameVideoImageMixedAdapter;

    public final PreviewDockerState copy(int i, int i2, ArrayList<CutSameVideoImageExtraData> arrayList, boolean z) {
        return new PreviewDockerState(i, i2, arrayList, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewDockerState)) {
            return false;
        }
        PreviewDockerState previewDockerState = (PreviewDockerState) obj;
        return this.minVideoCount == previewDockerState.minVideoCount && this.maxVideoCount == previewDockerState.maxVideoCount && Intrinsics.areEqual(this.cutSamExtraDataList, previewDockerState.cutSamExtraDataList) && this.userCutSameVideoImageMixedAdapter == previewDockerState.userCutSameVideoImageMixedAdapter;
    }

    public int hashCode() {
        int i = ((this.minVideoCount * 31) + this.maxVideoCount) * 31;
        ArrayList<CutSameVideoImageExtraData> arrayList = this.cutSamExtraDataList;
        return ((i + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + (this.userCutSameVideoImageMixedAdapter ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewDockerState(minVideoCount=");
        sb.append(this.minVideoCount);
        sb.append(", maxVideoCount=");
        sb.append(this.maxVideoCount);
        sb.append(", cutSamExtraDataList=");
        sb.append(this.cutSamExtraDataList);
        sb.append(", userCutSameVideoImageMixedAdapter=");
        sb.append(this.userCutSameVideoImageMixedAdapter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<CutSameVideoImageExtraData> getCutSamExtraDataList() {
        return this.cutSamExtraDataList;
    }

    public final int getMaxVideoCount() {
        return this.maxVideoCount;
    }

    public final int getMinVideoCount() {
        return this.minVideoCount;
    }

    public final boolean getUserCutSameVideoImageMixedAdapter() {
        return this.userCutSameVideoImageMixedAdapter;
    }

    public PreviewDockerState() {
        this(1, 1, null, false);
    }

    public PreviewDockerState(int i, int i2, ArrayList<CutSameVideoImageExtraData> arrayList, boolean z) {
        this.minVideoCount = i;
        this.maxVideoCount = i2;
        this.cutSamExtraDataList = arrayList;
        this.userCutSameVideoImageMixedAdapter = z;
    }
}
