package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0MXR;
import X.C1704980uMP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C391090FEy;
import X.InterfaceC559030LpS;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class LongVideoInfoCellLogic extends AbsCellLogic<LongVideoInfoState, LongVideoInfoCellUI> {
    public final ShareAwemeContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.CharSequence, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        ShareAwemeContent shareAwemeContent = this.content;
        if (shareAwemeContent == null) {
            setState(new ALambdaS918S0100000_34(this, 605));
            return;
        }
        ShareAwemeContent.LongVideoInfo longVideoInfo = shareAwemeContent.getLongVideoInfo();
        if (longVideoInfo == null) {
            setState(new ALambdaS918S0100000_34(this, 606));
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? labelText = longVideoInfo.getLabelText();
        Intrinsics.checkNotNullExpressionValue(labelText, "getLabelText(...)");
        objectRef.element = labelText;
        if (TextUtils.equals(labelText, "正片") || TextUtils.equals((CharSequence) objectRef.element, "")) {
            objectRef.element = "";
        }
        setState(new ALambdaS257S0300000_34(this, (LongVideoInfoCellLogic) objectRef, (Ref.ObjectRef<String>) longVideoInfo, (ShareAwemeContent.LongVideoInfo) 16));
    }

    public final void reportAttachToWindow() {
        String user;
        if (!C391090FEy.LIZ(getCurrentMessage(), "sdk_share_card_show")) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (getSessionInfo().isSingleChat()) {
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("chat_type", "private");
                c1849320y7D.LJJIFFI("to_user_id", getSessionInfo().getSingleChatFromUserId());
            } else {
                C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D2.LJJIFFI("chat_type", "group");
                c1849320y7D2.LJJIFFI("to_user_id", getSessionInfo().getConversationId());
            }
            C1849320y7D c1849320y7D3 = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D3.LJIJJLI(getCurrentMessage().getConversationShortId(), "conversation_id");
            c1849320y7D3.LJIJJLI(getCurrentMessage().getMsgId(), "message_id");
            c1849320y7D3.LJJIFFI("scene_type", "medium_video");
            c1849320y7D3.LJJIFFI("card_key", "share_medium_video");
            c1849320y7D3.LJJIFFI("card_type", "share_medium_video_normal");
            ShareAwemeContent shareAwemeContent = this.content;
            if (shareAwemeContent != null) {
                user = shareAwemeContent.getUser();
            } else {
                user = null;
            }
            c1849320y7D3.LJJIFFI("author_id", user);
            C1866710yZG.LJFF("sdk_share_card_show", c1849320y7D3.builder());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LongVideoInfoCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        ShareAwemeContent shareAwemeContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ShareAwemeContent) {
            shareAwemeContent = (ShareAwemeContent) t2;
        } else {
            shareAwemeContent = null;
        }
        this.content = shareAwemeContent;
    }
}
