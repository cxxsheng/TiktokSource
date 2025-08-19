package com.bytedance.im.core.internal.link.handler.notify.processor.user;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserCommandMsgParallelProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserMsgProcessHelper;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyUtils;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CmdVersionRangeManager;
import com.bytedance.im.core.model.MarkReadVersionRangeManager;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class UserCommandMsgParallelProcessor extends MultiInstanceBaseObject {
    public UserCommandMsgParallelProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void i3(final int i, final NewMessageNotify newMessageNotify, final Runnable runnable) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14i5
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                NewMessageNotify newMessageNotify2 = newMessageNotify;
                int i2 = i;
                Runnable runnable2 = runnable;
                userCommandMsgParallelProcessor.getClass();
                MessageBody messageBodyB0 = userCommandMsgParallelProcessor.getAspectWrapper().b0(newMessageNotify2.message, 0, "UserCommandMsgParallelProcessor.processCmdMsgAsync");
                if (messageBodyB0 != null) {
                    CmdMsgProcessUtils cmdMsgProcessUtils = userCommandMsgParallelProcessor.getCmdMsgProcessUtils();
                    cmdMsgProcessUtils.getClass();
                    cmdMsgProcessUtils.h3(i2, CollectionsKt__CollectionsJVMKt.listOf(messageBodyB0), 0, null);
                    runnable2.run();
                    if (!ImSdkWaitCheckerOptAB.LIZ(userCommandMsgParallelProcessor.imSdkContext)) {
                        userCommandMsgParallelProcessor.getWaitChecker().n3(false);
                    } else {
                        userCommandMsgParallelProcessor.getWaitChecker().o3();
                        return null;
                    }
                }
                return null;
            }
        };
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        DbTaskParams dbTaskParams = new DbTaskParams("NewMsgNotifyHandler_processCmdAsync", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public final void g3(final int i, final NewMessageNotify newMessageNotify, String str) {
        final ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
        long jL3 = getSPUtils().l3(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processCmdParallel(), localCmdIndex:");
        sb.append(jL3);
        sb.append(", cmdIndex:");
        sb.append(newMessageNotify.cmd_message_index);
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14lg
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                userCommandMsgParallelProcessor.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("processCmdParallel(), result:");
                sb2.append(processNotifyResult2);
                userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb2));
                return processNotifyResult2;
            }
        };
        CmdVersionRangeManager cmdVersionRangeManager = getCmdVersionRangeManager();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processCmdParallel(), localVersionRange: ");
        sb2.append(cmdVersionRangeManager.m3(i));
        sb2.append(", cmdIndex: ");
        sb2.append(newMessageNotify.cmd_message_index);
        logi(StringBuilderCache.release(sb2));
        final int iI3 = cmdVersionRangeManager.i3(Long.valueOf(newMessageNotify.cmd_message_index.longValue() - 1));
        if (newMessageNotify.cmd_message_index.longValue() < jL3) {
            logi("processCmdParallel(), local already exist, ignore");
            processNotifyResult.LIZ = true;
        } else if (newMessageNotify.cmd_message_index.longValue() == jL3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ws command message add to received range: ");
            sb3.append(newMessageNotify.message.cmd_message_index);
            sb3.append(" msg type ");
            sb3.append(newMessageNotify.message.message_type);
            logi(StringBuilderCache.release(sb3));
            CommandMessageHandler commandMessageHandler = getCommandMessageHandler();
            MessageBody messageBody = newMessageNotify.message;
            commandMessageHandler.E3(messageBody.cmd_message_index, i, str, messageBody);
            ((TempVersionRangeManager.TempVersionRange) getTempVersionRangeManager().b.getValue()).g3(Long.valueOf(newMessageNotify.cmd_message_index.longValue() - 1), newMessageNotify.cmd_message_index);
            iTaskRunnable = new ITaskRunnable() { // from class: X.14lV
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                    int i2 = i;
                    ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                    NewMessageNotify newMessageNotify2 = newMessageNotify;
                    int i3 = iI3;
                    userCommandMsgParallelProcessor.getClass();
                    ((ProcessNotifyUtils) userCommandMsgParallelProcessor.getInstance(ProcessNotifyUtils.class)).i3(i2, processNotifyResult2, newMessageNotify2);
                    CmdVersionRangeManager cmdVersionRangeManager2 = userCommandMsgParallelProcessor.getCmdVersionRangeManager();
                    TempVersionRangeManager.ProcessingVersion processingVersionI3 = ((TempVersionRangeManager.TempVersionRange) userCommandMsgParallelProcessor.getTempVersionRangeManager().b.getValue()).i3(newMessageNotify2.cmd_message_index);
                    if (i3 != -1) {
                        cmdVersionRangeManager2.h3(new Range(newMessageNotify2.cmd_message_index.longValue() - 1, newMessageNotify2.cmd_message_index.longValue()));
                    } else if (processingVersionI3 != null) {
                        cmdVersionRangeManager2.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
                    }
                    cmdVersionRangeManager2.j3();
                    cmdVersionRangeManager2.q3(i2);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("processCmdParallel(), result:");
                    sb4.append(processNotifyResult2);
                    userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb4));
                    return processNotifyResult2;
                }
            };
            getSPUtils().LLIZ(i, newMessageNotify.cmd_message_index.longValue() + 1);
        } else {
            getIMPerfMonitor().O3(str, jL3, newMessageNotify.cmd_message_index.longValue(), 2, "discontinue", newMessageNotify.message);
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            ABSettingsManager.LIZ.getClass();
            if (!ABSettingsManager.LIZ(context, "im_sdk_cmd_discontinuous_fix_settings", true, true) && getNewMsgNotifyOptUtils().h3() > 0) {
                iTaskRunnable = new ITaskRunnable() { // from class: X.14la
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                        ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                        NewMessageNotify newMessageNotify2 = newMessageNotify;
                        userCommandMsgParallelProcessor.getNewMsgNotifyOptUtils().i3(2, i, processNotifyResult2, newMessageNotify2);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("processCmdParallel(), result:");
                        sb4.append(processNotifyResult2);
                        userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb4));
                        return processNotifyResult2;
                    }
                };
            } else {
                processNotifyResult.LIZIZ = true;
                logi("processCmdParallel() index discontinuous");
            }
        }
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        DbTaskParams dbTaskParams = new DbTaskParams("NewMsgNotifyHandler_processCmdAsync", DbType.MSG, DbAction.WRITE, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJFF = new ITaskCallback() { // from class: X.14lY
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                final int i2 = i;
                ProcessNotifyResult processNotifyResult2 = (ProcessNotifyResult) obj;
                userCommandMsgParallelProcessor.getClass();
                if (processNotifyResult2.LIZIZ) {
                    ((UserMsgProcessHelper) userCommandMsgParallelProcessor.getInstance(UserMsgProcessHelper.class)).g3(i2, 2);
                } else if (processNotifyResult2.LIZJ && !userCommandMsgParallelProcessor.getWaitChecker().j) {
                    userCommandMsgParallelProcessor.getWaitChecker().j = true;
                    userCommandMsgParallelProcessor.executeDelay("NewMsgNotifyHandler_processCmdAsync_delay", new C20413514nS(), new ITaskCallback() { // from class: X.14le
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj2) {
                            UserCommandMsgParallelProcessor userCommandMsgParallelProcessor2 = userCommandMsgParallelProcessor;
                            int i3 = i2;
                            userCommandMsgParallelProcessor2.getClass();
                            ((UserMsgProcessHelper) userCommandMsgParallelProcessor2.getInstance(UserMsgProcessHelper.class)).g3(i3, 2);
                            userCommandMsgParallelProcessor2.getWaitChecker().j = false;
                        }
                    }, userCommandMsgParallelProcessor.getNewMsgNotifyOptUtils().g3());
                }
                if (!ImSdkWaitCheckerOptAB.LIZ(userCommandMsgParallelProcessor.imSdkContext)) {
                    userCommandMsgParallelProcessor.getWaitChecker().n3(false);
                } else {
                    userCommandMsgParallelProcessor.getWaitChecker().o3();
                }
            }
        };
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public final void h3(final int i, final NewMessageNotify newMessageNotify, String str) {
        final ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
        long jD3 = getSPUtils().D3(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processMarkReadParallel(), localReadVersion:");
        sb.append(jD3);
        sb.append(" notify.pre_readconv_version: ");
        sb.append(newMessageNotify.pre_readconv_version);
        sb.append(", serverReadVersion:");
        sb.append(newMessageNotify.readconv_version);
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14lf
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                userCommandMsgParallelProcessor.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("processMarkReadParallel() notifyCommandByRecentLink, result:");
                sb2.append(processNotifyResult2);
                userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb2));
                return processNotifyResult2;
            }
        };
        MarkReadVersionRangeManager markReadVersionRangeManager = getMarkReadVersionRangeManager();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processMarkReadParallel(), localVersionRange: ");
        sb2.append(markReadVersionRangeManager.m3(i));
        sb2.append(", readVersion: ");
        sb2.append(newMessageNotify.readconv_version);
        logi(StringBuilderCache.release(sb2));
        final int iI3 = markReadVersionRangeManager.i3(newMessageNotify.pre_readconv_version);
        int iI32 = markReadVersionRangeManager.i3(newMessageNotify.readconv_version);
        TempVersionRangeManager.TempVersionRange tempVersionRange = (TempVersionRangeManager.TempVersionRange) getTempVersionRangeManager().c.getValue();
        boolean zH3 = tempVersionRange.h3(newMessageNotify.pre_readconv_version);
        boolean zH32 = tempVersionRange.h3(newMessageNotify.readconv_version);
        Long l = newMessageNotify.readconv_version;
        if (l != null && newMessageNotify.pre_readconv_version != null) {
            if (l.longValue() > jD3 && iI32 == -1 && !zH32) {
                if (newMessageNotify.pre_readconv_version.longValue() > jD3 && iI3 == -1 && !zH3) {
                    getIMPerfMonitor().O3(str, jD3, newMessageNotify.readconv_version.longValue(), 3, "discontinue", newMessageNotify.message);
                    if (getNewMsgNotifyOptUtils().h3() > 0) {
                        iTaskRunnable = new ITaskRunnable() { // from class: X.14lZ
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                                ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                                NewMessageNotify newMessageNotify2 = newMessageNotify;
                                userCommandMsgParallelProcessor.getNewMsgNotifyOptUtils().i3(3, i, processNotifyResult2, newMessageNotify2);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("processMarkReadParallel() notifyCommandByRecentLink, result:");
                                sb3.append(processNotifyResult2);
                                userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb3));
                                return processNotifyResult2;
                            }
                        };
                    } else {
                        processNotifyResult.LIZIZ = true;
                        logi("processMarkReadParallel() index discontinuous");
                    }
                } else {
                    logi("processMarkReadParallel(), continuous");
                    ((TempVersionRangeManager.TempVersionRange) getTempVersionRangeManager().c.getValue()).g3(newMessageNotify.pre_readconv_version, newMessageNotify.readconv_version);
                    iTaskRunnable = new ITaskRunnable() { // from class: X.14lW
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                            int i2 = i;
                            ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                            NewMessageNotify newMessageNotify2 = newMessageNotify;
                            int i3 = iI3;
                            userCommandMsgParallelProcessor.getClass();
                            ((ProcessNotifyUtils) userCommandMsgParallelProcessor.getInstance(ProcessNotifyUtils.class)).i3(i2, processNotifyResult2, newMessageNotify2);
                            MarkReadVersionRangeManager markReadVersionRangeManager2 = userCommandMsgParallelProcessor.getMarkReadVersionRangeManager();
                            TempVersionRangeManager.ProcessingVersion processingVersionI3 = ((TempVersionRangeManager.TempVersionRange) userCommandMsgParallelProcessor.getTempVersionRangeManager().c.getValue()).i3(newMessageNotify2.readconv_version);
                            if (i3 != -1) {
                                markReadVersionRangeManager2.h3(new Range(newMessageNotify2.pre_readconv_version.longValue(), newMessageNotify2.readconv_version.longValue()));
                            } else if (processingVersionI3 != null) {
                                markReadVersionRangeManager2.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
                            }
                            markReadVersionRangeManager2.j3();
                            markReadVersionRangeManager2.q3(i2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("processMarkReadParallel() notifyCommandByRecentLink, result:");
                            sb3.append(processNotifyResult2);
                            userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb3));
                            return processNotifyResult2;
                        }
                    };
                    getSPUtils().H4(i, newMessageNotify.readconv_version.longValue());
                }
            } else {
                logi("processMarkReadParallel(), local already exist, ignore");
                processNotifyResult.LIZ = true;
            }
        } else {
            logi("processMarkReadParallel() version discontinuous");
            processNotifyResult.LIZIZ = true;
        }
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        DbTaskParams dbTaskParams = new DbTaskParams("NewMsgNotifyHandler_handleMarkReadAsync", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = new ITaskCallback() { // from class: X.14lX
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = this.a;
                final int i2 = i;
                ProcessNotifyResult processNotifyResult2 = (ProcessNotifyResult) obj;
                userCommandMsgParallelProcessor.getClass();
                if (processNotifyResult2.LIZIZ) {
                    ((UserMsgProcessHelper) userCommandMsgParallelProcessor.getInstance(UserMsgProcessHelper.class)).g3(i2, 3);
                } else if (processNotifyResult2.LIZJ && !userCommandMsgParallelProcessor.getWaitChecker().j) {
                    userCommandMsgParallelProcessor.getWaitChecker().j = true;
                    userCommandMsgParallelProcessor.executeDelay("NewMsgNotifyHandler_handleMarkReadAsync", new C20413514nS(), new ITaskCallback() { // from class: X.14ld
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj2) {
                            UserCommandMsgParallelProcessor userCommandMsgParallelProcessor2 = userCommandMsgParallelProcessor;
                            int i3 = i2;
                            userCommandMsgParallelProcessor2.getClass();
                            ((UserMsgProcessHelper) userCommandMsgParallelProcessor2.getInstance(UserMsgProcessHelper.class)).g3(i3, 3);
                            userCommandMsgParallelProcessor2.getWaitChecker().j = false;
                        }
                    }, userCommandMsgParallelProcessor.getNewMsgNotifyOptUtils().g3());
                }
                if (!ImSdkWaitCheckerOptAB.LIZ(userCommandMsgParallelProcessor.imSdkContext)) {
                    userCommandMsgParallelProcessor.getWaitChecker().n3(false);
                } else {
                    userCommandMsgParallelProcessor.getWaitChecker().o3();
                }
            }
        };
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }
}
