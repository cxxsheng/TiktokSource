package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.business;

import X.AbstractC1714170ubE;
import X.C1713620uaL;
import X.C1713660uaP;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImFeedCardEmojiAllExp;
import com.ss.android.ugc.aweme.im.abtest.ImFeedCardEmojiShowIndexFixExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class UpdateMessageStep extends AbstractC1714170ubE<C1713660uaP> {
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, CameraPositionSearchWaitTime.DEFAULT));

    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        return !LJIILL().isConsultChat();
    }

    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() throws NumberFormatException {
        List<Message> listLIZLLL = LJIILJJIL().LIZLLL();
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        ImSceneSayHelloHelper.LIZLLL(LJIILL(), listLIZLLL, false, false);
        TextOnceViewHelper.LIZ(LJIILL(), listLIZLLL);
        TextOnceViewHelper.LJIIIIZZ(listLIZLLL, LJIILL().isGroupChat());
        if (LJI().W) {
            ChatListHandlerContext chatListHandlerContextLJI = LJI();
            chatListHandlerContextLJI.getClass();
            android.os.Message message = StepTaskUtil.LIZ;
            StepTaskUtil.LJ(chatListHandlerContextLJI.j, chatListHandlerContextLJI.k, chatListHandlerContextLJI.G);
            LJI().W = false;
        }
        if (ImFeedCardEmojiAllExp.LIZ() || ((Boolean) ImFeedCardEmojiShowIndexFixExp.LIZ.getValue()).booleanValue()) {
            ((AwemeReplyEmojiListViewModel) this.LJIIL.getValue()).fl1(listLIZLLL, LJII().LIZIZ, LJIILL());
        }
        return new C1713620uaL<>(null, false, 3);
    }
}
