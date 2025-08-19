package com.bytedance.im.core.internal.link.handler.notify.processor.thread;

import android.os.SystemClock;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImSdkThreadBubbleMsgLoadOrderAB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoParams$Builder;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoParams$Builder$build$1;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserMsgProcessHelper;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyWithAsyncDbUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessThreadNotifyWithAsyncDbUtils;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.ThreadVersionRangeManager;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.MsgTrace;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ThreadMsgProcessor extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadMsgProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(final int i, final TraceStruct traceStruct, final NewMessageNotify notify, final String logId) {
        final int i2 = 5;
        Intrinsics.checkNotNullParameter(notify, "notify");
        Intrinsics.checkNotNullParameter(logId, "logId");
        getNewMsgNotifyHandlerMultiInstanceExt().n3("ThreadMsgProcessor_process", new ITaskRunnable(notify, i, traceStruct, i2, logId) { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMsgProcessor$process$1
            public final /* synthetic */ NewMessageNotify b;
            public final /* synthetic */ int c;
            public final /* synthetic */ TraceStruct d;
            public final /* synthetic */ String e;

            {
                this.e = logId;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                IMLogInternal iMLogInternal;
                ThreadMsgProcessor threadMsgProcessor = this.a;
                NewMessageNotify newMessageNotify = this.b;
                int i3 = this.c;
                TraceStruct traceStruct2 = this.d;
                String str = this.e;
                IMSdkContext iMSdkContext = threadMsgProcessor.imSdkContext;
                if (iMSdkContext != null && (iMLogInternal = iMSdkContext.getIMLogInternal()) != null) {
                    iMLogInternal.i("startProcessReceiveMsg");
                }
                if (traceStruct2 != null) {
                    traceStruct2.LIZ(ReceiveMsgTraceConstants.LJIILJJIL, SystemClock.elapsedRealtimeNanos());
                }
                ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
                ThreadVersionRangeManager threadVersionRangeManager = threadMsgProcessor.getThreadVersionRangeManager();
                ArrayList<Range> arrayListM3 = threadVersionRangeManager.m3(i3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("localRangeList: ");
                sb.append(arrayListM3);
                sb.append(", pre_version: ");
                sb.append(newMessageNotify.pre_thread_version);
                sb.append(", version: ");
                sb.append(newMessageNotify.thread_version);
                threadMsgProcessor.logi("ThreadMsgProcessor", StringBuilderCache.release(sb));
                MsgTrace msgTrace = newMessageNotify.trace;
                processNotifyResult.LJIIJJI = threadMsgProcessor.getNewMsgNotifyHandlerMultiInstanceExt().g3(traceStruct2, msgTrace);
                if (msgTrace != null) {
                    processNotifyResult.LJIIL = msgTrace.path;
                    processNotifyResult.LJIILL = msgTrace.connStatus;
                }
                int iI3 = threadVersionRangeManager.i3(newMessageNotify.thread_version);
                int iI32 = threadVersionRangeManager.i3(newMessageNotify.pre_thread_version);
                TempVersionRangeManager.TempVersionRange tempVersionRange = (TempVersionRangeManager.TempVersionRange) threadMsgProcessor.getTempVersionRangeManager().d.getValue();
                boolean zH3 = tempVersionRange.h3(newMessageNotify.pre_thread_version);
                boolean zH32 = tempVersionRange.h3(newMessageNotify.thread_version);
                if (newMessageNotify.thread_version != null && newMessageNotify.pre_thread_version != null) {
                    if (iI3 == -1 && !zH32) {
                        if (iI32 == -1 && !zH3) {
                            IMPerfMonitor iMPerfMonitor = threadMsgProcessor.getIMPerfMonitor();
                            Long thread_version = newMessageNotify.thread_version;
                            Intrinsics.checkNotNullExpressionValue(thread_version, "thread_version");
                            iMPerfMonitor.O3(str, -1L, thread_version.longValue(), 5, "discontinue", newMessageNotify.message);
                            if (threadMsgProcessor.getNewMsgNotifyOptUtils().h3() > 0) {
                                threadMsgProcessor.getNewMsgNotifyOptUtils().i3(5, i3, processNotifyResult, newMessageNotify);
                            } else {
                                processNotifyResult.LIZIZ = true;
                                threadMsgProcessor.logi("ThreadMsgProcessor", "processMsgDiscontinuous version discontinuous");
                            }
                        } else {
                            ((TempVersionRangeManager.TempVersionRange) threadMsgProcessor.getTempVersionRangeManager().d.getValue()).g3(newMessageNotify.pre_thread_version, newMessageNotify.thread_version);
                            ((ProcessNotifyWithAsyncDbUtils) threadMsgProcessor.getInstance(ProcessThreadNotifyWithAsyncDbUtils.class)).j3(i3, processNotifyResult, newMessageNotify);
                        }
                    } else {
                        threadMsgProcessor.logi("ThreadMsgProcessor", "local already exist, ignore");
                        processNotifyResult.LIZ = true;
                    }
                } else {
                    processNotifyResult.LIZIZ = true;
                    threadMsgProcessor.logi("ThreadMsgProcessor", "version discontinuous");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("result: ");
                sb2.append(processNotifyResult);
                threadMsgProcessor.logi("ThreadMsgProcessor", StringBuilderCache.release(sb2));
                return processNotifyResult;
            }
        }, new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMsgProcessor$process$2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final ProcessNotifyResult result = (ProcessNotifyResult) obj;
                Intrinsics.checkNotNullParameter(result, "result");
                final ThreadMsgProcessor threadMsgProcessor = this.a;
                final int i3 = i;
                NewMessageNotify newMessageNotify = notify;
                final int i4 = i2;
                String str = logId;
                threadMsgProcessor.logi("ThreadMsgProcessor", "process range onCallback");
                if (result.LIZIZ) {
                    ((UserMsgProcessHelper) threadMsgProcessor.getInstance(UserMsgProcessHelper.class)).g3(i3, i4);
                } else if (result.LIZJ) {
                    if (!threadMsgProcessor.getWaitChecker().j) {
                        threadMsgProcessor.getWaitChecker().j = true;
                        threadMsgProcessor.executeDelay("ThreadMsgProcessor_tryDelayGetMsgWhenCursorDiscontinuous", null, new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMsgProcessor$tryDelayGetMsgWhenCursorDiscontinuous$1
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj2) {
                                ((UserMsgProcessHelper) threadMsgProcessor.getInstance(UserMsgProcessHelper.class)).g3(i3, i4);
                                threadMsgProcessor.getWaitChecker().j = false;
                            }
                        }, threadMsgProcessor.getNewMsgNotifyOptUtils().g3());
                    }
                } else if (result.LIZLLL && result.LJII != null) {
                    IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMsgProcessor$tryNotifyProcessResult$callback$1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            if (conversation != null) {
                                threadMsgProcessor.getNewMsgNotifyHandlerMultiInstanceExt().l3(result);
                            }
                        }
                    };
                    Conversation conversation = result.LJIIIIZZ;
                    if (conversation != null && conversation.isReadBadgeCountUpdated()) {
                        if (threadMsgProcessor.getCommonUtil().l3() && result.LJIIJ) {
                            GetConversationInfoHandler getConversationInfoHandler = new GetConversationInfoHandler(threadMsgProcessor.imSdkContext, iRequestListener);
                            Message message = result.LJII;
                            Integer badge_count = newMessageNotify.badge_count;
                            Intrinsics.checkNotNullExpressionValue(badge_count, "badge_count");
                            getConversationInfoHandler.H3(i3, message, badge_count.intValue(), result.LJIILJJIL, newMessageNotify.conv_unread_union);
                            threadMsgProcessor.getConversationCheckEventUtils().h3(str);
                            if (result.LJIIIZ) {
                                threadMsgProcessor.getNewMsgNotifyHandlerMultiInstanceExt().m3(result);
                            }
                        } else {
                            threadMsgProcessor.getNewMsgNotifyHandlerMultiInstanceExt().l3(result);
                        }
                    } else {
                        GetConversationInfoParams$Builder getConversationInfoParams$Builder = new GetConversationInfoParams$Builder();
                        getConversationInfoParams$Builder.LIZ = i3;
                        getConversationInfoParams$Builder.LIZIZ = result.LJII;
                        Integer badge_count2 = newMessageNotify.badge_count;
                        Intrinsics.checkNotNullExpressionValue(badge_count2, "badge_count");
                        getConversationInfoParams$Builder.LIZJ = badge_count2.intValue();
                        getConversationInfoParams$Builder.LIZLLL = result.LJIILJJIL;
                        getConversationInfoParams$Builder.LJ = newMessageNotify.conv_unread_union;
                        getConversationInfoParams$Builder.LJFF = newMessageNotify.thread_badge_count_info;
                        getConversationInfoParams$Builder.LJI = ImSdkThreadBubbleMsgLoadOrderAB.LIZ(threadMsgProcessor.imSdkContext);
                        GetConversationInfoParams$Builder$build$1 getConversationInfoParams$Builder$build$1 = new GetConversationInfoParams$Builder$build$1(getConversationInfoParams$Builder);
                        if (threadMsgProcessor.isPigeon() && !threadMsgProcessor.getOptions().isNeedMsgCallbackWhenConvMiss) {
                            new GetConversationInfoHandler(threadMsgProcessor.imSdkContext).I3(getConversationInfoParams$Builder$build$1);
                        } else {
                            new GetConversationInfoHandler(threadMsgProcessor.imSdkContext, iRequestListener).I3(getConversationInfoParams$Builder$build$1);
                            if (result.LJIIIZ) {
                                threadMsgProcessor.getNewMsgNotifyHandlerMultiInstanceExt().m3(result);
                            }
                            threadMsgProcessor.getConversationCheckEventUtils().h3(str);
                        }
                    }
                }
                if (!ImSdkWaitCheckerOptAB.LIZ(threadMsgProcessor.imSdkContext)) {
                    threadMsgProcessor.getWaitChecker().n3(false);
                } else {
                    threadMsgProcessor.getWaitChecker().o3();
                }
            }
        });
    }
}
