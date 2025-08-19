package com.ss.android.ugc.aweme.story.shootvideo.edit.hashtag.recommend;

import X.C693740R2z;
import X.C714870RuE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StoryRecommendHashTagState extends UiState {
    public final C714870RuE addHashTag;
    public final boolean loadSuccess;
    public final AVRecommendHashTagResponse recommendHashTagResp;
    public final boolean showLoading;
    public final UI ui;

    public final C714870RuE component5() {
        return null;
    }

    public final StoryRecommendHashTagState copy(UI ui, boolean z, boolean z2, AVRecommendHashTagResponse aVRecommendHashTagResponse, C714870RuE c714870RuE) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StoryRecommendHashTagState(ui, z, z2, aVRecommendHashTagResponse, c714870RuE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryRecommendHashTagState)) {
            return false;
        }
        StoryRecommendHashTagState storyRecommendHashTagState = (StoryRecommendHashTagState) obj;
        return Intrinsics.areEqual(this.ui, storyRecommendHashTagState.ui) && this.showLoading == storyRecommendHashTagState.showLoading && this.loadSuccess == storyRecommendHashTagState.loadSuccess && Intrinsics.areEqual(this.recommendHashTagResp, storyRecommendHashTagState.recommendHashTagResp) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final C714870RuE getAddHashTag() {
        return null;
    }

    public int hashCode() {
        int iHashCode = ((((this.ui.hashCode() * 31) + (this.showLoading ? 1231 : 1237)) * 31) + (this.loadSuccess ? 1231 : 1237)) * 31;
        AVRecommendHashTagResponse aVRecommendHashTagResponse = this.recommendHashTagResp;
        return (iHashCode + (aVRecommendHashTagResponse == null ? 0 : aVRecommendHashTagResponse.hashCode())) * 31;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryRecommendHashTagState(ui=");
        sb.append(this.ui);
        sb.append(", showLoading=");
        sb.append(this.showLoading);
        sb.append(", loadSuccess=");
        sb.append(this.loadSuccess);
        sb.append(", recommendHashTagResp=");
        sb.append(this.recommendHashTagResp);
        sb.append(", addHashTag=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getLoadSuccess() {
        return this.loadSuccess;
    }

    public final AVRecommendHashTagResponse getRecommendHashTagResp() {
        return this.recommendHashTagResp;
    }

    public final boolean getShowLoading() {
        return this.showLoading;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public StoryRecommendHashTagState() {
        this(new C693740R2z(), false, false, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryRecommendHashTagState(UI ui, boolean z, boolean z2, AVRecommendHashTagResponse aVRecommendHashTagResponse, C714870RuE c714870RuE) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.showLoading = z;
        this.loadSuccess = z2;
        this.recommendHashTagResp = aVRecommendHashTagResponse;
    }
}
