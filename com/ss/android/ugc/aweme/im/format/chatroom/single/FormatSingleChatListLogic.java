package com.ss.android.ugc.aweme.im.format.chatroom.single;

import X.C1717240ugB;
import X.C1719170ujI;
import X.C1729600v07;
import X.C1736770vBg;
import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatSingleChatListLogic extends SingleChatListLogic {
    public static final C1719170ujI Companion = new Object() { // from class: X.0ujI
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic
    public int tryBuildIdentityMessage() {
        return 23;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic
    public void tryBuildIdentityMessageCache() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSingleChatListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public boolean canUpdateBottomOrderIndex(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return !C1717240ugB.LIZ(message);
    }

    public final boolean forceResend(Message message) {
        if (!C1729600v07.LJJJIL(message) && !C1729600v07.LJJJJ(message)) {
            return false;
        }
        return true;
    }

    public final void realResendMessage(final Message message) {
        new C2348771Gq8((Context) getInjectionAware().get(Context.class, null), new InterfaceC2348781Gq9() { // from class: X.0ujH
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                C1736770vBg.LJIJI(message);
            }
        }).sendMsg();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void resendMessage(final Message message) {
        if (message != null) {
            int iLJIJJ = getMAdapterController().LJIJJ(message, AdapterController.TypeEnum.IN_MEMORY);
            if (iLJIJJ == 0) {
                realResendMessage(message);
            } else {
                if (iLJIJJ <= 0) {
                    return;
                }
                C1736770vBg.LIZJ(message, message.isIndexLocal(), new IRequestListener<Message>() { // from class: X.0ujG
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.e(this.a.getTAG(), "delete fail");
                        this.a.realResendMessage(message);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        IMLog.e(this.a.getTAG(), "delete");
                        message.clearLocalExt("s:send_response_check_msg");
                        if (this.a.forceResend(message)) {
                            this.a.realResendMessage(message);
                        } else {
                            C1736770vBg.LJIL(message);
                        }
                    }
                });
            }
        }
    }
}
