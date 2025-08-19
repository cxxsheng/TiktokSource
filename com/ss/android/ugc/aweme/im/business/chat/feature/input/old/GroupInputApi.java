package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes29.dex */
public interface GroupInputApi extends InputApi {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    /* synthetic */ void clear();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    /* synthetic */ void clearReference();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注input的clearText行为")
    /* synthetic */ void clearText();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    /* synthetic */ boolean draftContentIsEmpty();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    @Deprecated(message = "引用回复的逻辑，收敛在了refMsgApi里，draft不要区分这些类型，draft只做好草稿的职责即可，见DraftServiceManager")
    /* synthetic */ Message getReferMessage();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC1719440ujj
    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注refrenceInfo的行为")
    /* synthetic */ MsgRefInfoWrapper getReferenceInfo();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi
    /* synthetic */ boolean hasRefMsg();

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC577420Me1
    /* synthetic */ void onReferenceMsg(Message message, String str);

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi, X.InterfaceC577420Me1
    /* synthetic */ void onReferenceMsg(Message message, String str, Map<String, String> map);

    /* synthetic */ void writeActivateTitledInput(String str, String str2);

    /* synthetic */ void writeNewYearCelebrate(List<String> list);

    /* synthetic */ void writeWelcomeWordInput(long j);
}
