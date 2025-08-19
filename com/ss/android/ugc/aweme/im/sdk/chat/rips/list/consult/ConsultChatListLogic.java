package com.ss.android.ugc.aweme.im.sdk.chat.rips.list.consult;

import X.C1736770vBg;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsultChatListLogic extends ChatListLogic {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultChatListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void updateDataBeforeNotify(int i, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        getMAdapterController().clear();
        List<Message> listLIZLLL = getMMessageModel().LIZLLL();
        HashSet hashSet = new HashSet(listLIZLLL.size());
        int size = listLIZLLL.size();
        for (int i2 = 0; i2 < size; i2++) {
            Message message = listLIZLLL.get(i2);
            if (!C1736770vBg.LJIIZILJ(message, getSessionInfo())) {
                if (!hashSet.contains(message)) {
                    hashSet.add(message);
                    getMAdapterController().LJIJ(message);
                } else {
                    logSameMessageInList(i2, listLIZLLL.size(), message);
                }
            }
        }
        getMessageLoadPresenter().LIZ(getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, X.InterfaceC1716020ueD
    public void refresh(List<Message> list, int i, String from, ReceiveMsgExtra receiveMsgExtra) {
        Intrinsics.checkNotNullParameter(from, "from");
        getChatListMessagePipelineHandler().LIZLLL(list, i, from, receiveMsgExtra, null);
    }
}
