package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SubscribeCellLogic extends AbsCellLogic<SubscribeState, SubscribeCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final IMUser getMMine() {
        return (IMUser) getInjectionAware().LIZ(IMUser.class, "mine");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        IMUser singleChatFromUser;
        if (isSelfMessage()) {
            singleChatFromUser = getMMine();
        } else {
            singleChatFromUser = getSessionInfo().getSingleChatFromUser();
        }
        setState(new ALambdaS486S0200000_13(this, singleChatFromUser, 60));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SubscribeCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    public final void updateUserInfo(IMUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        setState(new ALambdaS897S0100000_13(user, 337));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (isSelfMessage()) {
            singleChatFromUser = getMMine();
        } else {
            singleChatFromUser = getSessionInfo().getSingleChatFromUser();
        }
        setState(new ALambdaS897S0100000_13(singleChatFromUser, 336));
    }
}
