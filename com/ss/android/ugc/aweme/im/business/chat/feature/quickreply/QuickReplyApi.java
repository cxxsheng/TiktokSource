package com.ss.android.ugc.aweme.im.business.chat.feature.quickreply;

import X.C1717040ufr;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface QuickReplyApi extends ExposeApi {
    void clear(boolean z);

    LiveData<C1717040ufr> exposeState();

    ExternalRefInfo generateExternalRefInfo();

    boolean hasContent();

    void onQuickReplyCome(HalfFastReplyInfo halfFastReplyInfo);

    void tryClearQuickReply();
}
