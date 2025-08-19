package com.bytedance.im.core.internal.link.handler.notify.utils;

import com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams;
import com.bytedance.im.core.mi.IMSdkContext;

/* loaded from: classes37.dex */
public class ProcessThreadNotifyWithAsyncDbUtils extends ProcessNotifyWithAsyncDbUtils {
    public ProcessThreadNotifyWithAsyncDbUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyWithAsyncDbUtils
    public final void g3(UpdateConversationParams updateConversationParams) {
        ((AsyncUpdateConversationUtils) getInstance(ThreadDbWriteAsyncUpdateConversationUtils.class)).n3(updateConversationParams);
    }
}
