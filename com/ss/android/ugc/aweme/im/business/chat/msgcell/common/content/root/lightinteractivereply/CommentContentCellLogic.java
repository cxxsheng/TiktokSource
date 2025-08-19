package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply;

import X.C0MXR;
import X.C1704980uMP;
import X.C1732790v5G;
import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentContentCellLogic extends AbsCellLogic<CommentContentState, CommentContentCellUI> {
    public LightInteractiveReplyContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        if (this.content == null) {
            setState(AFLambdaS354S0000000_2.get$arr$(135));
        }
        setState(new ALambdaS138S1100000_13(getCommentToShow(), this, 13));
    }

    private final String getCommentToShow() {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        if (!C1732790v5G.LJIIIIZZ(getCurrentMessage())) {
            return null;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent2 = this.content;
        if ((lightInteractiveReplyContent2 != null && lightInteractiveReplyContent2.getType() == 11401) || ((lightInteractiveReplyContent = this.content) != null && lightInteractiveReplyContent.getType() == 11402 && this.content.getSceneType() == 1)) {
            if (isCanShowComment()) {
                return getCommentStr(this.content);
            }
            return C817760Vvn.LJFF(R.string.__res_0x7f11443f);
        }
        LightInteractiveReplyContent lightInteractiveReplyContent3 = this.content;
        if (lightInteractiveReplyContent3 == null || lightInteractiveReplyContent3.getType() != 11402 || this.content.getSceneType() != 0) {
            return null;
        }
        return this.content.getTitle();
    }

    private final boolean isCanShowComment() {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        Integer commentType;
        String commentContent;
        LightInteractiveReplyContent lightInteractiveReplyContent2 = this.content;
        String commentId = null;
        if (lightInteractiveReplyContent2 != null) {
            commentId = lightInteractiveReplyContent2.getCommentId();
        }
        if (commentId == null || commentId.length() == 0) {
            return false;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent3 = this.content;
        if ((lightInteractiveReplyContent3 == null || (commentContent = lightInteractiveReplyContent3.getCommentContent()) == null || commentContent.length() == 0) && (lightInteractiveReplyContent = this.content) != null && (commentType = lightInteractiveReplyContent.getCommentType()) != null && commentType.intValue() == 1) {
            return false;
        }
        String localExtValue = getCurrentMessage().getLocalExtValue("is_show_comment");
        if (localExtValue == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentContentCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent");
        this.content = (LightInteractiveReplyContent) t2;
    }

    private final String getCommentStr(LightInteractiveReplyContent lightInteractiveReplyContent) {
        Integer commentType = lightInteractiveReplyContent.getCommentType();
        if (commentType != null) {
            if (commentType.intValue() == 4) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114441);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }
            if (commentType.intValue() == 3) {
                String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11443d);
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                return strLJFF2;
            }
            if (commentType.intValue() == 2) {
                String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f114440);
                Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                return strLJFF3;
            }
        }
        String commentContent = lightInteractiveReplyContent.getCommentContent();
        if (commentContent != null) {
            return commentContent;
        }
        return "";
    }
}
