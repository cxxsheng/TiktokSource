package com.bytedance.im.core.rollback;

import X.InterfaceC20383114iY;
import X.InterfaceC20415514nm;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Range;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RollbackWorker extends MultiInstanceBaseObject {
    public final String a;
    public final RollBackInfoWrapper b;
    public final InterfaceC20415514nm c;
    public final LinkedList<Long> d;

    public final void g3() {
        int iIntValue;
        long jLongValue;
        long jLongValue2;
        Long lLIZLLL;
        Long lLIZJ;
        Integer numLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("next() rest size: ");
        sb.append(this.d.size());
        logi(StringBuilderCache.release(sb));
        if (this.b.LJ() == null) {
            logi("wrapper.waitRollList is null");
            return;
        }
        if (!this.d.isEmpty()) {
            Long lPoll = this.d.poll();
            Intrinsics.checkNotNullExpressionValue(lPoll, "poll(...)");
            final long jLongValue3 = lPoll.longValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rollBackConversationMsgList conversation shorId: ");
            sb2.append(jLongValue3);
            logi(StringBuilderCache.release(sb2));
            RollbackInfo rollbackInfoLIZLLL = this.b.LIZLLL();
            if (rollbackInfoLIZLLL != null && (numLJI = rollbackInfoLIZLLL.LJI()) != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = -1;
            }
            RollbackInfo rollbackInfoLIZLLL2 = this.b.LIZLLL();
            if (rollbackInfoLIZLLL2 != null && (lLIZJ = rollbackInfoLIZLLL2.LIZJ()) != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = -1;
            }
            RollbackInfo rollbackInfoLIZLLL3 = this.b.LIZLLL();
            if (rollbackInfoLIZLLL3 != null && (lLIZLLL = rollbackInfoLIZLLL3.LIZLLL()) != null) {
                jLongValue2 = lLIZLLL.longValue();
            } else {
                jLongValue2 = -1;
            }
            final RollbackMsgListByTimeHandler rollbackMsgListByTimeHandler = new RollbackMsgListByTimeHandler(this.imSdkContext, getConversationListModel().Q0(jLongValue3).getInboxType(), jLongValue3, iIntValue, jLongValue, jLongValue2, new IRequestListener<GetMsgByTimeResult>() { // from class: com.bytedance.im.core.rollback.RollbackWorker$rollBackConversationMsgList$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    RollbackWorker rollbackWorker = this.a;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("GetMsgListByTimeHandler onFailure() error:");
                    sb3.append(iMError);
                    rollbackWorker.logi(StringBuilderCache.release(sb3));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(GetMsgByTimeResult getMsgByTimeResult) {
                    final GetMsgByTimeResult getMsgByTimeResult2 = getMsgByTimeResult;
                    RollbackWorker rollbackWorker = this.a;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("GetMsgListByTimeHandler onSuccess() result:");
                    sb3.append(getMsgByTimeResult2);
                    rollbackWorker.logi(StringBuilderCache.release(sb3));
                    RollbackMsgManager rollbackMsgManager = this.a.getRollbackMsgManager();
                    final RollbackWorker rollbackWorker2 = this.a;
                    final long j = jLongValue3;
                    rollbackMsgManager.i3("RollbackWorker_onSuccess", new ITaskRunnable() { // from class: com.bytedance.im.core.rollback.RollbackWorker$rollBackConversationMsgList$1$onSuccess$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            int i;
                            boolean z;
                            Range range;
                            GetMsgByTimeResult getMsgByTimeResult3 = getMsgByTimeResult2;
                            int i2 = 0;
                            if (getMsgByTimeResult3 != null) {
                                i = getMsgByTimeResult3.LIZJ;
                            } else {
                                i = 0;
                            }
                            RollBackInfoWrapper rollBackInfoWrapper = rollbackWorker2.b;
                            rollBackInfoWrapper.LJII(rollBackInfoWrapper.LIZJ() + i);
                            GetMsgByTimeResult getMsgByTimeResult4 = getMsgByTimeResult2;
                            if (getMsgByTimeResult4 != null && getMsgByTimeResult4.LIZ) {
                                RollBackInfoWrapper rollBackInfoWrapper2 = rollbackWorker2.b;
                                rollBackInfoWrapper2.LJFF(rollBackInfoWrapper2.LIZ() + 1);
                                rollbackWorker2.b.LJ().remove(Long.valueOf(j));
                            }
                            RollbackWorker rollbackWorker3 = rollbackWorker2;
                            InterfaceC20415514nm interfaceC20415514nm = rollbackWorker3.c;
                            GetMsgByTimeResult getMsgByTimeResult5 = getMsgByTimeResult2;
                            if (getMsgByTimeResult5 != null && getMsgByTimeResult5.LIZ) {
                                z = true;
                            } else {
                                z = false;
                            }
                            long j2 = j;
                            Range range2 = null;
                            if (getMsgByTimeResult5 != null) {
                                range = getMsgByTimeResult5.LIZLLL;
                                i2 = getMsgByTimeResult5.LJ;
                                range2 = getMsgByTimeResult5.LJFF;
                            } else {
                                range = null;
                            }
                            interfaceC20415514nm.LIZ(z, j2, i, range, i2, range2, rollbackWorker3.b);
                            rollbackWorker2.g3();
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
            rollbackMsgListByTimeHandler.logi("startPull()");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("pageLimit:");
            sb3.append(rollbackMsgListByTimeHandler.f);
            sb3.append(" earliestTimestamp:");
            sb3.append(rollbackMsgListByTimeHandler.g);
            sb3.append(" latestTimestamp:");
            sb3.append(rollbackMsgListByTimeHandler.h);
            rollbackMsgListByTimeHandler.logi(StringBuilderCache.release(sb3));
            if (rollbackMsgListByTimeHandler.f >= 0 && rollbackMsgListByTimeHandler.g >= 0 && rollbackMsgListByTimeHandler.h >= 0) {
                Pair pair = (Pair) rollbackMsgListByTimeHandler.executeReadBlock("getMsgListByTime", DbType.MSG, DbExePriority.LOW, TuplesKt.to(0, new Range()), new ITaskRunnable() { // from class: com.bytedance.im.core.rollback.RollbackMsgListByTimeHandler$startPull$pair$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        InterfaceC20383114iY iMMsgDaoDelegate = rollbackMsgListByTimeHandler.getIMMsgDaoDelegate();
                        RollbackMsgListByTimeHandler rollbackMsgListByTimeHandler2 = rollbackMsgListByTimeHandler;
                        return iMMsgDaoDelegate.b2(rollbackMsgListByTimeHandler2.e, rollbackMsgListByTimeHandler2.g, rollbackMsgListByTimeHandler2.h);
                    }
                });
                rollbackMsgListByTimeHandler.i.LJ = ((Number) pair.getFirst()).intValue();
                GetMsgByTimeResult getMsgByTimeResult = rollbackMsgListByTimeHandler.i;
                Range range = (Range) pair.getSecond();
                getMsgByTimeResult.getClass();
                Intrinsics.checkNotNullParameter(range, "<set-?>");
                getMsgByTimeResult.LJFF = range;
                rollbackMsgListByTimeHandler.H3(0L);
                return;
            }
            rollbackMsgListByTimeHandler.logi("startPull param invalid return!");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollbackWorker(IMSdkContext context, String from, RollBackInfoWrapper wrapper, InterfaceC20415514nm listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = from;
        this.b = wrapper;
        this.c = listener;
        LinkedList<Long> linkedList = new LinkedList<>();
        this.d = linkedList;
        linkedList.addAll(wrapper.LJ());
    }
}
