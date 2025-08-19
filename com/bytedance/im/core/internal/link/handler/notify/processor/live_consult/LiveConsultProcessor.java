package com.bytedance.im.core.internal.link.handler.notify.processor.live_consult;

import X.InterfaceC20411114n4;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.internal.link.handler.notify.processor.live_consult.LiveConsultProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.old.NewMixChainProcessor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ResponseBody;

/* loaded from: classes37.dex */
public class LiveConsultProcessor extends MultiInstanceBaseObject implements InterfaceC20411114n4 {
    public LiveConsultProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // X.InterfaceC20411114n4
    public final boolean r0(int i, ResponseBody responseBody) {
        NewMessageNotify newMessageNotify;
        if (getIMClient().getOptions().enableLiveConsult && i == 2 && (newMessageNotify = responseBody.has_new_message_notify) != null && newMessageNotify.conversation_type.intValue() == IMEnum.ConversationType.CONSULT_CHAT) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20411114n4
    public final void V2(final int i, ResponseBody responseBody, TraceStruct traceStruct, String str) {
        final NewMessageNotify newMessageNotify = responseBody.has_new_message_notify;
        ((NewMixChainProcessor) getInstance(NewMixChainProcessor.class)).g3(i, newMessageNotify, traceStruct, getSPUtils().m3(i), 1, str, new Runnable() { // from class: X.14lh
            @Override // java.lang.Runnable
            public final void run() {
                LiveConsultProcessor liveConsultProcessor = this.a;
                liveConsultProcessor.getSPUtils().q4(i, newMessageNotify.conversation_version.longValue());
            }
        });
    }
}
