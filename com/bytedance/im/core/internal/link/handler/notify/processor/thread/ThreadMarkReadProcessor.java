package com.bytedance.im.core.internal.link.handler.notify.processor.thread;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserMsgProcessHelper;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyUtils;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.ThreadReadVersionRangeManager;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ThreadMarkReadProcessor extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadMarkReadProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(final int i, final NewMessageNotify newMessageNotify, final String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (newMessageNotify.read_thread_version != null) {
            getNewMsgNotifyHandlerMultiInstanceExt().n3("ThreadMarkReadProcessor_process", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$process$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final ThreadMarkReadProcessor threadMarkReadProcessor = this.a;
                    final int i2 = i;
                    final NewMessageNotify newMessageNotify2 = newMessageNotify;
                    String str = logId;
                    threadMarkReadProcessor.getClass();
                    final ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pre_version:");
                    sb.append(newMessageNotify2.pre_read_thread_version);
                    sb.append(" serverVersion: ");
                    sb.append(newMessageNotify2.read_thread_version);
                    threadMarkReadProcessor.logi("ThreadMarkReadProcessor", StringBuilderCache.release(sb));
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$processMarkRead$handleTask$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ThreadMarkReadProcessor threadMarkReadProcessor2 = threadMarkReadProcessor;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ThreadMarkReadProcessor processMarkRead result:");
                            sb2.append(processNotifyResult);
                            threadMarkReadProcessor2.logi(StringBuilderCache.release(sb2));
                            return processNotifyResult;
                        }
                    };
                    ThreadReadVersionRangeManager threadReadVersionManager = threadMarkReadProcessor.getThreadReadVersionManager();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("process localRange: ");
                    sb2.append(threadReadVersionManager.m3(i2));
                    sb2.append(", readVersion: ");
                    sb2.append(newMessageNotify2.read_thread_version);
                    threadMarkReadProcessor.logi("ThreadMarkReadProcessor", StringBuilderCache.release(sb2));
                    final int iI3 = threadReadVersionManager.i3(newMessageNotify2.pre_read_thread_version);
                    int iI32 = threadReadVersionManager.i3(newMessageNotify2.read_thread_version);
                    TempVersionRangeManager.TempVersionRange tempVersionRange = (TempVersionRangeManager.TempVersionRange) threadMarkReadProcessor.getTempVersionRangeManager().e.getValue();
                    boolean zH3 = tempVersionRange.h3(newMessageNotify2.pre_read_thread_version);
                    boolean zH32 = tempVersionRange.h3(newMessageNotify2.read_thread_version);
                    if (iI32 == -1 && !zH32) {
                        if (iI3 == -1 && !zH3) {
                            IMPerfMonitor iMPerfMonitor = threadMarkReadProcessor.getIMPerfMonitor();
                            Long read_thread_version = newMessageNotify2.read_thread_version;
                            Intrinsics.checkNotNullExpressionValue(read_thread_version, "read_thread_version");
                            iMPerfMonitor.O3(str, -1L, read_thread_version.longValue(), 6, "discontinue", newMessageNotify2.message);
                            if (threadMarkReadProcessor.getNewMsgNotifyOptUtils().h3() > 0) {
                                iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$processThreadReadMsgDiscontinuous$1
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        threadMarkReadProcessor.getNewMsgNotifyOptUtils().i3(6, i2, processNotifyResult, newMessageNotify2);
                                        ThreadMarkReadProcessor threadMarkReadProcessor2 = threadMarkReadProcessor;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("processMarkRead discontinuous result:");
                                        sb3.append(processNotifyResult);
                                        threadMarkReadProcessor2.logi("ThreadMarkReadProcessor", StringBuilderCache.release(sb3));
                                        return processNotifyResult;
                                    }
                                };
                            } else {
                                processNotifyResult.LIZIZ = true;
                                threadMarkReadProcessor.logi("ThreadMarkReadProcessor", "processMarkRead index discontinuous");
                            }
                        } else {
                            threadMarkReadProcessor.logi("ThreadMarkReadProcessor", "process mark read continuous");
                            final TempVersionRangeManager.TempVersionRange tempVersionRange2 = (TempVersionRangeManager.TempVersionRange) threadMarkReadProcessor.getTempVersionRangeManager().e.getValue();
                            tempVersionRange2.g3(newMessageNotify2.pre_read_thread_version, newMessageNotify2.read_thread_version);
                            iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$processThreadReadWhenMsgContinuous$handleTask$1
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    ((ProcessNotifyUtils) threadMarkReadProcessor.getInstance(ProcessNotifyUtils.class)).i3(i2, processNotifyResult, newMessageNotify2);
                                    ThreadReadVersionRangeManager threadReadVersionManager2 = threadMarkReadProcessor.getThreadReadVersionManager();
                                    TempVersionRangeManager.ProcessingVersion processingVersionI3 = tempVersionRange2.i3(newMessageNotify2.read_thread_version);
                                    if (iI3 != -1) {
                                        Long pre_read_thread_version = newMessageNotify2.pre_read_thread_version;
                                        Intrinsics.checkNotNullExpressionValue(pre_read_thread_version, "pre_read_thread_version");
                                        long jLongValue = pre_read_thread_version.longValue();
                                        Long read_thread_version2 = newMessageNotify2.read_thread_version;
                                        Intrinsics.checkNotNullExpressionValue(read_thread_version2, "read_thread_version");
                                        threadReadVersionManager2.h3(new Range(jLongValue, read_thread_version2.longValue()));
                                    } else if (processingVersionI3 != null) {
                                        threadReadVersionManager2.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
                                    }
                                    threadReadVersionManager2.j3();
                                    threadReadVersionManager2.q3(i2);
                                    ThreadMarkReadProcessor threadMarkReadProcessor2 = threadMarkReadProcessor;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("process continuous result:");
                                    sb3.append(processNotifyResult);
                                    threadMarkReadProcessor2.logi("ThreadMarkReadProcessor", StringBuilderCache.release(sb3));
                                    return processNotifyResult;
                                }
                            };
                        }
                    } else {
                        threadMarkReadProcessor.logi("ThreadMarkReadProcessor", "process local already exist, ignore");
                        processNotifyResult.LIZ = true;
                    }
                    Executor executorLLLLZLLIL = threadMarkReadProcessor.getExecutorFactory().LLLLZLLIL();
                    Intrinsics.checkNotNullExpressionValue(executorLLLLZLLIL, "getReceiveMsgDbOptionExecutor(...)");
                    DbTaskParams<T> dbTaskParams = new DbTaskParams<>("ThreadMarkReadProcessor_handleMarkReadAsync", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                    dbTaskParams.LJFF = new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$handleMarkReadAsync$1
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            ProcessNotifyResult result = (ProcessNotifyResult) obj;
                            Intrinsics.checkNotNullParameter(result, "result");
                            if (result.LIZIZ) {
                                ((UserMsgProcessHelper) threadMarkReadProcessor.getInstance(UserMsgProcessHelper.class)).g3(i2, 6);
                            } else if (result.LIZJ && !threadMarkReadProcessor.getWaitChecker().j) {
                                threadMarkReadProcessor.getWaitChecker().j = true;
                                final ThreadMarkReadProcessor threadMarkReadProcessor2 = threadMarkReadProcessor;
                                AnonymousClass1<T> anonymousClass1 = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$handleMarkReadAsync$1.1
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        return new Object();
                                    }
                                };
                                final int i3 = i2;
                                threadMarkReadProcessor2.executeDelay("ThreadMarkReadProcessor_handleMarkReadAsync", anonymousClass1, new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor$handleMarkReadAsync$1.2
                                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                    public final void LLIIJI(Object obj2) {
                                        ((UserMsgProcessHelper) threadMarkReadProcessor2.getInstance(UserMsgProcessHelper.class)).g3(i3, 6);
                                        threadMarkReadProcessor2.getWaitChecker().j = false;
                                    }
                                }, threadMarkReadProcessor.getNewMsgNotifyOptUtils().g3());
                            }
                            if (!ImSdkWaitCheckerOptAB.LIZ(threadMarkReadProcessor.imSdkContext)) {
                                threadMarkReadProcessor.getWaitChecker().n3(false);
                            } else {
                                threadMarkReadProcessor.getWaitChecker().o3();
                            }
                        }
                    };
                    dbTaskParams.LJI = executorLLLLZLLIL;
                    threadMarkReadProcessor.executeDB(dbTaskParams);
                    return null;
                }
            }, null);
        }
    }
}
