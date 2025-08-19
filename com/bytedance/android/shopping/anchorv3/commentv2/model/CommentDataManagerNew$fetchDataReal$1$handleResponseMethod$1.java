package com.bytedance.android.shopping.anchorv3.commentv2.model;

import X.C15RD;
import X.C15SI;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.commentv2.api.CommentResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public /* synthetic */ class CommentDataManagerNew$fetchDataReal$1$handleResponseMethod$1 extends FunctionReferenceImpl implements Function4<Boolean, CommentResponse, CommentRefreshFrom, Long, Unit> {
    public CommentDataManagerNew$fetchDataReal$1$handleResponseMethod$1(Object obj) {
        super(4, obj, CommentDataManagerNew.class, "handleSimilarResponse", "handleSimilarResponse(ZLcom/bytedance/android/shopping/anchorv3/commentv2/api/CommentResponse;Lcom/bytedance/android/shopping/anchorv3/commentv2/model/CommentRefreshFrom;J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, CommentResponse commentResponse, CommentRefreshFrom commentRefreshFrom, Long l) {
        invoke(bool.booleanValue(), commentResponse, commentRefreshFrom, l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, CommentResponse p1, CommentRefreshFrom p2, long j) {
        int size;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        CommentDataManagerNew commentDataManagerNew = (CommentDataManagerNew) this.receiver;
        PromotionProductCommentSurveyDTO surveyV2 = null;
        if (z) {
            commentDataManagerNew.LJIL = 0L;
            commentDataManagerNew.LJ = null;
            LynxCellData commentNpsData = p1.getCommentNpsData();
            if (commentNpsData != null) {
                commentDataManagerNew.LJIIJ = commentNpsData;
            }
        } else {
            commentDataManagerNew.getClass();
        }
        if (p2.needFetchTab() && commentDataManagerNew.LIZ.getDataType() == 1) {
            commentDataManagerNew.LIZJ = p1.getTabInfo();
        }
        List<CommentNodeVO> listLJIILL = commentDataManagerNew.LJIILL(z, commentDataManagerNew.LJ, p1, true);
        boolean hasMore = p1.getHasMore();
        LoadState loadState = LoadState.LOADED;
        if (z) {
            surveyV2 = p1.getSurveyV2();
        } else {
            C15SI c15si = commentDataManagerNew.LJ;
            if (c15si != null) {
                surveyV2 = c15si.LJFF;
            }
        }
        commentDataManagerNew.LJ = new C15SI(listLJIILL, hasMore, loadState, 1, p2, false, 0, surveyV2, 0L, 1732);
        if (C15RD.LIZIZ()) {
            commentDataManagerNew.LJIL += j;
        } else {
            long j2 = commentDataManagerNew.LJIL;
            List<PromotionProductCommentDTO> comments = p1.getComments();
            if (comments != null) {
                size = comments.size();
            } else {
                size = 0;
            }
            commentDataManagerNew.LJIL = j2 + size;
        }
        commentDataManagerNew.LJIILIIL = false;
        commentDataManagerNew.LJIJ = p1.getHasMore();
        commentDataManagerNew.LJIILLIIL = true;
        commentDataManagerNew.LIZ(p2);
    }
}
