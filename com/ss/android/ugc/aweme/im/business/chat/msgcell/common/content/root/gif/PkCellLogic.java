package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C0MXR;
import X.C1704980uMP;
import X.C1705380uN3;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class PkCellLogic extends AbsCellLogic<PkState, PkCellUI> {
    public static final C1705380uN3 Companion = new Object() { // from class: X.0uN3
    };
    public final EmojiContent content;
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
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo instanceof GroupSessionInfo) {
            GroupSessionInfo groupSessionInfo = (GroupSessionInfo) sessionInfo;
            if (Intrinsics.areEqual(groupSessionInfo.getGroupType(), "fans")) {
                objectRef.element = "fans";
            } else if (Intrinsics.areEqual(groupSessionInfo.getGroupType(), "creator_fans")) {
                objectRef.element = "creator_fans";
            }
        }
        if (sessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        setState(new ALambdaS62S1300000_34(this, (PkCellLogic) sessionInfo, (SessionInfo) objectRef, (Ref.ObjectRef<String>) str, (String) 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PkCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        EmojiContent emojiContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof EmojiContent) {
            emojiContent = (EmojiContent) t2;
        } else {
            emojiContent = null;
        }
        this.content = emojiContent;
    }
}
