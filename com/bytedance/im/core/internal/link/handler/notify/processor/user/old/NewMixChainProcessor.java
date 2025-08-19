package com.bytedance.im.core.internal.link.handler.notify.processor.user.old;

import android.os.SystemClock;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserMsgProcessHelper;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.old.NewMixChainProcessor;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class NewMixChainProcessor extends MultiInstanceBaseObject {
    public NewMixChainProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void h3(int i, final ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify, String str) {
        IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.NewMixChainProcessor.3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                processNotifyResult.LJIIJJI.LIZ(ReceiveMsgTraceConstants.LJJ, SystemClock.elapsedRealtimeNanos());
                NewMixChainProcessor.this.getNewMsgNotifyHandlerMultiInstanceExt().l3(processNotifyResult);
            }
        };
        Conversation conversation = processNotifyResult.LJIIIIZZ;
        if (conversation != null && conversation.isReadBadgeCountUpdated()) {
            if (getCommonUtil().l3() && processNotifyResult.LJIIJ) {
                new GetConversationInfoHandler(this.imSdkContext, iRequestListener).H3(i, processNotifyResult.LJII, newMessageNotify.badge_count.intValue(), processNotifyResult.LJIILJJIL, newMessageNotify.conv_unread_union);
                getConversationCheckEventUtils().h3(str);
                return;
            } else {
                getNewMsgNotifyHandlerMultiInstanceExt().l3(processNotifyResult);
                return;
            }
        }
        if (isPigeon() && !getOptions().isNeedMsgCallbackWhenConvMiss) {
            new GetConversationInfoHandler(this.imSdkContext).H3(i, processNotifyResult.LJII, newMessageNotify.badge_count.intValue(), processNotifyResult.LJIILJJIL, newMessageNotify.conv_unread_union);
            return;
        }
        processNotifyResult.LJIIJJI.LIZ(ReceiveMsgTraceConstants.LJIL, SystemClock.elapsedRealtimeNanos());
        new GetConversationInfoHandler(this.imSdkContext, iRequestListener).H3(i, processNotifyResult.LJII, newMessageNotify.badge_count.intValue(), processNotifyResult.LJIILJJIL, newMessageNotify.conv_unread_union);
        getConversationCheckEventUtils().h3(str);
    }

    public final void g3(final int i, final NewMessageNotify newMessageNotify, final TraceStruct traceStruct, final long j, final int i2, final String str, final Runnable runnable) {
        logi("notifyNormalByRecentLink()");
        getNewMsgNotifyHandlerMultiInstanceExt().n3("NewMsgNotifyHandler_notifyNormalByRecentLink", new ITaskRunnable() { // from class: X.14lQ
            /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20400914lQ.LJLJLLL():java.lang.Object");
            }
        }, new ITaskCallback() { // from class: X.14lP
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final NewMixChainProcessor newMixChainProcessor = this.a;
                final int i3 = i;
                NewMessageNotify newMessageNotify2 = newMessageNotify;
                final int i4 = i2;
                String str2 = str;
                ProcessNotifyResult processNotifyResult = (ProcessNotifyResult) obj;
                newMixChainProcessor.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCallback, source: ");
                sb.append(i4);
                sb.append(" inboxType: ");
                sb.append(i3);
                newMixChainProcessor.logi(StringBuilderCache.release(sb));
                if (processNotifyResult.LIZIZ) {
                    if (newMixChainProcessor.isPigeon()) {
                        ((UserMsgProcessHelper) newMixChainProcessor.getInstance(UserMsgProcessHelper.class)).g3(i3, i4);
                    } else {
                        ((UserMsgProcessHelper) newMixChainProcessor.getInstance(UserMsgProcessHelper.class)).g3(1, i4);
                    }
                } else if (processNotifyResult.LIZJ) {
                    if (!newMixChainProcessor.getWaitChecker().j) {
                        newMixChainProcessor.getWaitChecker().j = true;
                        newMixChainProcessor.executeDelay("NewMsgNotifyHandler_notifyNormalByRecentLink_delay", new ITaskRunnable<Object>(newMixChainProcessor) { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.NewMixChainProcessor.1
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                return new Object();
                            }
                        }, new ITaskCallback<Object>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.NewMixChainProcessor.2
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj2) {
                                if (NewMixChainProcessor.this.isPigeon()) {
                                    ((UserMsgProcessHelper) NewMixChainProcessor.this.getInstance(UserMsgProcessHelper.class)).g3(i3, i4);
                                } else {
                                    ((UserMsgProcessHelper) NewMixChainProcessor.this.getInstance(UserMsgProcessHelper.class)).g3(1, i4);
                                }
                                NewMixChainProcessor.this.getWaitChecker().j = false;
                            }
                        }, newMixChainProcessor.getNewMsgNotifyOptUtils().g3());
                    }
                    if (processNotifyResult.LIZLLL && processNotifyResult.LJII != null) {
                        newMixChainProcessor.h3(i3, processNotifyResult, newMessageNotify2, str2);
                    }
                } else if (processNotifyResult.LIZLLL && processNotifyResult.LJII != null) {
                    newMixChainProcessor.h3(i3, processNotifyResult, newMessageNotify2, str2);
                }
                if (!ImSdkWaitCheckerOptAB.LIZ(newMixChainProcessor.imSdkContext)) {
                    newMixChainProcessor.getWaitChecker().n3(false);
                } else {
                    newMixChainProcessor.getWaitChecker().o3();
                }
            }
        });
    }
}
