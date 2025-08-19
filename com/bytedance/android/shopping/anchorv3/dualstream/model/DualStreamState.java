package com.bytedance.android.shopping.anchorv3.dualstream.model;

import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DualStreamState implements State {
    public final long cursor;
    public final List<PromotionProductCommentDTO> dualStreamVO;
    public final boolean hasMore;
    public final boolean loadMore;
    public final LoadState loadState;
    public final LynxCellData newNpsInfo;
    public final boolean refresh;
    public final PromotionProductCommentSurveyDTO surveyV2;

    public final DualStreamState copy(List<PromotionProductCommentDTO> dualStreamVO, boolean z, long j, boolean z2, boolean z3, LoadState loadState, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, LynxCellData lynxCellData) {
        Intrinsics.checkNotNullParameter(dualStreamVO, "dualStreamVO");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        return new DualStreamState(dualStreamVO, z, j, z2, z3, loadState, promotionProductCommentSurveyDTO, lynxCellData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualStreamState)) {
            return false;
        }
        DualStreamState dualStreamState = (DualStreamState) obj;
        return Intrinsics.areEqual(this.dualStreamVO, dualStreamState.dualStreamVO) && this.hasMore == dualStreamState.hasMore && this.cursor == dualStreamState.cursor && this.loadMore == dualStreamState.loadMore && this.refresh == dualStreamState.refresh && this.loadState == dualStreamState.loadState && Intrinsics.areEqual(this.surveyV2, dualStreamState.surveyV2) && Intrinsics.areEqual(this.newNpsInfo, dualStreamState.newNpsInfo);
    }

    public int hashCode() {
        int iHashCode = this.dualStreamVO.hashCode() * 31;
        int i = this.hasMore ? 1231 : 1237;
        long j = this.cursor;
        int iHashCode2 = (((((((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.loadMore ? 1231 : 1237)) * 31) + (this.refresh ? 1231 : 1237)) * 31) + this.loadState.hashCode()) * 31;
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO = this.surveyV2;
        int iHashCode3 = (iHashCode2 + (promotionProductCommentSurveyDTO == null ? 0 : promotionProductCommentSurveyDTO.hashCode())) * 31;
        LynxCellData lynxCellData = this.newNpsInfo;
        return iHashCode3 + (lynxCellData != null ? lynxCellData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DualStreamState(dualStreamVO=");
        sb.append(this.dualStreamVO);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", loadMore=");
        sb.append(this.loadMore);
        sb.append(", refresh=");
        sb.append(this.refresh);
        sb.append(", loadState=");
        sb.append(this.loadState);
        sb.append(", surveyV2=");
        sb.append(this.surveyV2);
        sb.append(", newNpsInfo=");
        sb.append(this.newNpsInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final List<PromotionProductCommentDTO> getDualStreamVO() {
        return this.dualStreamVO;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getLoadMore() {
        return this.loadMore;
    }

    public final LoadState getLoadState() {
        return this.loadState;
    }

    public final LynxCellData getNewNpsInfo() {
        return this.newNpsInfo;
    }

    public final boolean getRefresh() {
        return this.refresh;
    }

    public final PromotionProductCommentSurveyDTO getSurveyV2() {
        return this.surveyV2;
    }

    public DualStreamState() {
        this(new ArrayList(), true, 0L, false, false, LoadState.DEFAULT, null, null);
    }

    public DualStreamState(List<PromotionProductCommentDTO> dualStreamVO, boolean z, long j, boolean z2, boolean z3, LoadState loadState, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, LynxCellData lynxCellData) {
        Intrinsics.checkNotNullParameter(dualStreamVO, "dualStreamVO");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        this.dualStreamVO = dualStreamVO;
        this.hasMore = z;
        this.cursor = j;
        this.loadMore = z2;
        this.refresh = z3;
        this.loadState = loadState;
        this.surveyV2 = promotionProductCommentSurveyDTO;
        this.newNpsInfo = lynxCellData;
    }
}
