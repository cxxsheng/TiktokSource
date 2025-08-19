package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage;

import X.C0MXR;
import X.C1704980uMP;
import X.C1746200vQt;
import X.C571730MNs;
import X.C577040MdP;
import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentPageContentCell extends AbsCellLogic<CommentPageContentState, CommentPageContentCellHolder> {
    public final String TAG;
    public CommentPageReplyContent commentContent;
    public C571730MNs commentPageReplyData;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final boolean isCanShowComment() {
        String commentId;
        CommentPageReplyContent commentPageReplyContent = this.commentContent;
        if (commentPageReplyContent != null) {
            commentId = commentPageReplyContent.getCommentId();
        } else {
            commentId = null;
        }
        if (commentId == null || commentId.length() == 0) {
            return false;
        }
        String localExtValue = getCurrentMessage().getLocalExtValue("is_show_comment");
        if (localExtValue == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C577040MdP c577040MdP;
        List<C1746200vQt> listLJIIJJI;
        if (this.commentContent == null) {
            setState(AFLambdaS367S0000000_13.get$arr$(104));
        }
        C0MXR<? extends BaseContent> splitData = getSplitData();
        C1746200vQt c1746200vQt = null;
        if ((splitData instanceof C571730MNs) && (c577040MdP = (C577040MdP) splitData) != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        }
        setState(new ALambdaS486S0200000_13(this, c1746200vQt, 64));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentPageContentCell(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.TAG = "CommentPageContentCell";
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent");
        this.commentContent = (CommentPageReplyContent) t2;
    }

    private final String getCommentStr(CommentPageReplyContent commentPageReplyContent) {
        int commentContentType = commentPageReplyContent.getCommentContentType();
        if (commentContentType != 2) {
            if (commentContentType != 3) {
                if (commentContentType != 4) {
                    String commentText = commentPageReplyContent.getCommentText(true);
                    if (commentText == null) {
                        return "";
                    }
                    return commentText;
                }
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114441);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11443d);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            return strLJFF2;
        }
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f114440);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        return strLJFF3;
    }
}
