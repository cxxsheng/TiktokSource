package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TopicContentCellLogic extends AbsCellLogic<TopicContentState, TopicContentCellUI> {
    public final FormatTopicContent formatTopicContent;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        updateState();
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final void updateState() {
        setState(new ALambdaS918S0100000_34(this, 715));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TopicContentCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        FormatTopicContent formatTopicContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof FormatTopicContent) {
            formatTopicContent = (FormatTopicContent) t2;
        } else {
            formatTopicContent = null;
        }
        this.formatTopicContent = formatTopicContent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        updateState();
    }
}
