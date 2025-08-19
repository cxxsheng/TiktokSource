package com.ss.android.ugc.aweme.im.business.chat.root;

import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface ConsultRootLogicApi extends ExposeApi {
    LiveData<Conversation> getChatConversation();

    LiveData<IMUser> getChatFromUser();
}
