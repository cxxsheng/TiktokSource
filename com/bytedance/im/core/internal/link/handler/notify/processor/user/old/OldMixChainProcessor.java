package com.bytedance.im.core.internal.link.handler.notify.processor.user.old;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserCommandMsgSerialProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserMsgProcessHelper;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.old.OldMixChainProcessor;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNewMsgNotifyUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyUtils;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MsgTrace;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes37.dex */
public class OldMixChainProcessor extends MultiInstanceBaseObject {
    public OldMixChainProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void g3(final int i, final TraceStruct traceStruct, final NewMessageNotify newMessageNotify, final String str) {
        getInstance(NewMsgNotifyHandlerMultiInstanceExt.class).getClass();
        Boolean bool = newMessageNotify.need_pull;
        if (bool != null && bool.booleanValue() && TextUtils.isEmpty(newMessageNotify.message.content)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need pull, msgId=");
            sb.append(newMessageNotify.message.server_message_id);
            logi(StringBuilderCache.release(sb));
            IMHandlerCenter iMHandlerCenter = getIMHandlerCenter();
            GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(12);
            builder.from("notifyByUser");
            builder.withRecent();
            iMHandlerCenter.getMessageByUser(i, builder.build());
            return;
        }
        if (this.imSdkContext.LJIIZILJ().i3() == 1) {
            if (getCommandMessageHandler().z3(newMessageNotify.message)) {
                StrangerManager strangerManager = getStrangerManager();
                MessageBody messageBody = newMessageNotify.message;
                strangerManager.getClass();
                if (StrangerManager.l3(messageBody)) {
                    getStrangerManager().k3(i, newMessageNotify.message);
                    getIMHandlerCenter().getRecentAndCmdMessage(i, 2);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyCommandByRecentLink() inboxtype:");
                sb2.append(i);
                logi(StringBuilderCache.release(sb2));
                if (newMessageNotify.cmd_message_index == null) {
                    return;
                }
                execute("NewMsgNotifyHandler_notifyCommandByRecentLink", new ITaskRunnable<ProcessNotifyResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.OldMixChainProcessor.2
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final ProcessNotifyResult LJLJLLL() {
                        MultiInstanceBaseObject multiInstanceBaseObject = (MultiInstanceBaseObject) OldMixChainProcessor.this.getInstance(UserCommandMsgSerialProcessor.class);
                        int i2 = i;
                        NewMessageNotify newMessageNotify2 = newMessageNotify;
                        String str2 = str;
                        multiInstanceBaseObject.getClass();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("【processCmd】");
                        sb3.append(newMessageNotify2);
                        multiInstanceBaseObject.loge("pitaya", StringBuilderCache.release(sb3));
                        ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
                        long jL3 = multiInstanceBaseObject.getSPUtils().l3(i2);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("processCmd(), localCmdIndex:");
                        sb4.append(jL3);
                        sb4.append(", cmdIndex:");
                        sb4.append(newMessageNotify2.cmd_message_index);
                        multiInstanceBaseObject.logi(StringBuilderCache.release(sb4));
                        Long l = newMessageNotify2.cmd_message_index;
                        if (l == null) {
                            processNotifyResult.LIZIZ = true;
                            multiInstanceBaseObject.logi("processCmd() index discontinuous");
                        } else if (l.longValue() < jL3) {
                            multiInstanceBaseObject.logi("processCmd(), local already exist, ignore");
                            processNotifyResult.LIZ = true;
                        } else if (newMessageNotify2.cmd_message_index.longValue() == jL3) {
                            ((ProcessNewMsgNotifyUtils) multiInstanceBaseObject.getInstance(ProcessNewMsgNotifyUtils.class)).i3(i2, processNotifyResult, newMessageNotify2);
                            if (processNotifyResult.LIZLLL) {
                                multiInstanceBaseObject.getSPUtils().LLIZ(i2, newMessageNotify2.cmd_message_index.longValue() + 1);
                            }
                        } else {
                            multiInstanceBaseObject.getIMPerfMonitor().O3(str2, jL3, newMessageNotify2.cmd_message_index.longValue(), 2, "discontinue", newMessageNotify2.message);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("DiscontinuousMsg, cmd_message_index=");
                            sb5.append(newMessageNotify2.cmd_message_index);
                            sb5.append(" ,localCmdIndex=");
                            sb5.append(jL3);
                            multiInstanceBaseObject.logd(StringBuilderCache.release(sb5));
                            if (multiInstanceBaseObject.getNewMsgNotifyOptUtils().h3() > 0) {
                                multiInstanceBaseObject.getNewMsgNotifyOptUtils().i3(2, i2, processNotifyResult, newMessageNotify2);
                            } else {
                                processNotifyResult.LIZIZ = true;
                                multiInstanceBaseObject.logi("processCmd() index discontinuous");
                            }
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("processCmd(), result:");
                        sb6.append(processNotifyResult);
                        multiInstanceBaseObject.logi(StringBuilderCache.release(sb6));
                        return processNotifyResult;
                    }
                }, new ITaskCallback<ProcessNotifyResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.OldMixChainProcessor.3
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(ProcessNotifyResult processNotifyResult) {
                        OldMixChainProcessor.this.logi("onCallback");
                        if (processNotifyResult.LIZIZ) {
                            new GetUserMsgHandlerV2(OldMixChainProcessor.this.imSdkContext, i).X3(new GetUserMsgParams.Builder(2).build());
                        }
                        if (!ImSdkWaitCheckerOptAB.LIZ(OldMixChainProcessor.this.imSdkContext)) {
                            OldMixChainProcessor.this.getWaitChecker().n3(false);
                        } else {
                            OldMixChainProcessor.this.getWaitChecker().o3();
                        }
                    }
                }, getExecutorFactory().LLLLLLLLL());
                return;
            }
            try {
                getAspectWrapper().e(newMessageNotify.message, "OldMixChainProcessor.handleRecentLinkNotify");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.old3.old16", "hrec5linno", "java/lang/Exception", ProfileManager.VERSION);
                loge("OldMixChainProcessoronNewMsgNotifyError", e);
            }
            ((NewMixChainProcessor) getInstance(NewMixChainProcessor.class)).g3(i, newMessageNotify, traceStruct, getSPUtils().j2(i), 0, str, new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.OldMixChainProcessor.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OldMixChainProcessor.this.getSPUtils().M4(i, newMessageNotify.conversation_version.longValue());
                }
            });
            return;
        }
        StrangerManager strangerManager2 = getStrangerManager();
        MessageBody messageBody2 = newMessageNotify.message;
        strangerManager2.getClass();
        if (StrangerManager.l3(messageBody2)) {
            getStrangerManager().k3(i, newMessageNotify.message);
            getIMHandlerCenter().getMessageByUser(i, new GetUserMsgParams.Builder(2).build());
        } else {
            execute("NewMsgNotifyHandler_notifyByUserLink", new ITaskRunnable() { // from class: X.14lN
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Map<Integer, Long> map;
                    OldMixChainProcessor oldMixChainProcessor = this.a;
                    int i2 = i;
                    NewMessageNotify newMessageNotify2 = newMessageNotify;
                    TraceStruct traceStruct2 = traceStruct;
                    oldMixChainProcessor.getClass();
                    ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
                    long jQ3 = oldMixChainProcessor.getSPUtils().q3(i2);
                    MsgTrace msgTrace = newMessageNotify2.trace;
                    oldMixChainProcessor.getInstance(UserMsgProcessHelper.class).getClass();
                    if (traceStruct2 == null) {
                        traceStruct2 = null;
                    } else if (msgTrace != null && (map = msgTrace.metrics) != null) {
                        for (Map.Entry<Integer, Long> entry : map.entrySet()) {
                            traceStruct2.LIZ(entry.getKey().intValue(), entry.getValue().longValue());
                        }
                    }
                    processNotifyResult.LJIIJJI = traceStruct2;
                    if (msgTrace != null) {
                        processNotifyResult.LJIIL = msgTrace.path;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OldMixChainProcessornotifyByUserLink, localCursor:");
                    sb3.append(jQ3);
                    sb3.append(", preCursor:");
                    sb3.append(newMessageNotify2.previous_cursor);
                    sb3.append(", nextCursor:");
                    sb3.append(newMessageNotify2.next_cursor);
                    oldMixChainProcessor.logi(StringBuilderCache.release(sb3));
                    if (newMessageNotify2.next_cursor.longValue() <= jQ3) {
                        oldMixChainProcessor.logi("OldMixChainProcessornotifyByUserLink, local already exist, ignore");
                        processNotifyResult.LIZ = true;
                    } else if (newMessageNotify2.previous_cursor.longValue() == jQ3) {
                        ((ProcessNotifyUtils) oldMixChainProcessor.getInstance(ProcessNotifyUtils.class)).i3(i2, processNotifyResult, newMessageNotify2);
                        if (processNotifyResult.LIZLLL) {
                            oldMixChainProcessor.getSPUtils().v4(i2, newMessageNotify2.next_cursor.longValue());
                        }
                    } else {
                        oldMixChainProcessor.logi("OldMixChainProcessornotifyByUserLink, cursor discontinuous");
                        processNotifyResult.LIZIZ = true;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("OldMixChainProcessornotifyByUserLink, result=");
                    sb4.append(processNotifyResult);
                    oldMixChainProcessor.logi(StringBuilderCache.release(sb4));
                    return processNotifyResult;
                }
            }, new ITaskCallback() { // from class: X.14lL
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    int iIntValue;
                    final OldMixChainProcessor oldMixChainProcessor = this.a;
                    int i2 = i;
                    NewMessageNotify newMessageNotify2 = newMessageNotify;
                    final ProcessNotifyResult processNotifyResult = (ProcessNotifyResult) obj;
                    oldMixChainProcessor.logi("OldMixChainProcessornotifyByUserLink onCallback");
                    if (processNotifyResult.LIZIZ) {
                        if (oldMixChainProcessor.getBridge().getExtendMsgHandler() != null && newMessageNotify2.message != null) {
                            oldMixChainProcessor.getBridge().getExtendMsgHandler().notifyMessageDropped(newMessageNotify2.message);
                        }
                        oldMixChainProcessor.getIMHandlerCenter().getMessageByUser(i2, new GetUserMsgParams.Builder(2).build());
                    } else if (processNotifyResult.LIZLLL && processNotifyResult.LJII != null) {
                        Conversation conversation = processNotifyResult.LJIIIIZZ;
                        if (conversation != null && (conversation.isReadBadgeCountUpdated() || !oldMixChainProcessor.getSPUtils().isEverUseRecentLink())) {
                            ((UserMsgProcessHelper) oldMixChainProcessor.getInstance(UserMsgProcessHelper.class)).h3(processNotifyResult);
                        } else {
                            Integer num = newMessageNotify2.badge_count;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (!oldMixChainProcessor.getOptions().isNeedMsgCallbackWhenConvMiss) {
                                processNotifyResult.LJIIJJI.LIZ(ReceiveMsgTraceConstants.LJIL, SystemClock.elapsedRealtimeNanos());
                                new GetConversationInfoHandler(oldMixChainProcessor.imSdkContext).H3(i2, processNotifyResult.LJII, iIntValue, null, newMessageNotify2.conv_unread_union);
                            } else {
                                new GetConversationInfoHandler(oldMixChainProcessor.imSdkContext, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.old.OldMixChainProcessor.4
                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onFailure(IMError iMError) {
                                        OldMixChainProcessor.this.logi("OldMixChainProcessor GetConversationInfo fail");
                                    }

                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onSuccess(Conversation conversation2) {
                                        Conversation conversation3 = conversation2;
                                        processNotifyResult.LJIIJJI.LIZ(ReceiveMsgTraceConstants.LJJ, SystemClock.elapsedRealtimeNanos());
                                        if (conversation3 != null) {
                                            if (conversation3.isReadBadgeCountUpdated() || !OldMixChainProcessor.this.getSPUtils().isEverUseRecentLink()) {
                                                ((UserMsgProcessHelper) OldMixChainProcessor.this.getInstance(UserMsgProcessHelper.class)).h3(processNotifyResult);
                                            }
                                        }
                                    }
                                }).H3(i2, processNotifyResult.LJII, iIntValue, null, newMessageNotify2.conv_unread_union);
                            }
                        }
                    }
                    if (!ImSdkWaitCheckerOptAB.LIZ(oldMixChainProcessor.imSdkContext)) {
                        oldMixChainProcessor.getWaitChecker().n3(false);
                    } else {
                        oldMixChainProcessor.getWaitChecker().o3();
                    }
                }
            }, getExecutorFactory().LLLLLLLLL());
        }
    }
}
