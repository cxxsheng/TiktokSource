package com.ss.android.ecomcs.service.api.csb;

import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBConversationUnreadResult;

/* loaded from: classes37.dex */
public interface IEcomcsCSBBoxSyncApi {
    CSBConversationUnreadResult LJIIL(CSBConversationModel cSBConversationModel);

    void injectWithinDays(int i);
}
