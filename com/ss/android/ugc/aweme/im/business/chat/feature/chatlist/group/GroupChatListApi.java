package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group;

import X.C580770MjQ;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import java.util.Map;
import java.util.Set;

/* loaded from: classes29.dex */
public interface GroupChatListApi extends ListLogicApi {
    void getMessageById(long j, IRequestListener<Message> iRequestListener);

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    /* synthetic */ Map<String, C580770MjQ> getMultiMsgConfig();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi, X.InterfaceC581000Mjn
    /* synthetic */ LiveData<Set<Message>> getSelectedData();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi, X.InterfaceC581000Mjn
    /* synthetic */ void handleMsgSelected(boolean z, Message message);

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    /* synthetic */ void observeSelectedData(Observer<Set<Message>> observer);

    void setGroupChatGreetEmoji(Message message);

    void showOnlinePrivacyTips();
}
