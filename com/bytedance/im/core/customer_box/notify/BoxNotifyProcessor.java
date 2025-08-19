package com.bytedance.im.core.customer_box.notify;

import X.C20405914mE;
import X.InterfaceC20411114n4;
import X.InterfaceC20413314nQ;
import X.InterfaceC20415414nl;
import com.bytedance.im.core.customer_box.handler.GetCSBUserMsgHandler;
import com.bytedance.im.core.customer_box.manager.BoxTempVersionManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangeManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangerFactory;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkNewMsgNotifyOptAB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxNotifyProcessor extends MultiInstanceBaseObject implements InterfaceC20411114n4 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxNotifyProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 41));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 42));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 44));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 43));
    }

    @Override // X.InterfaceC20411114n4
    public final boolean r0(int i, ResponseBody responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        if (responseBody.has_new_csb_message_notify != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20411114n4
    public final void V2(int i, ResponseBody responseBody, TraceStruct traceStruct, final String logId) {
        final NewCSBMessageNotify newCSBMessageNotify;
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (getBridge().getCSBBoxBridge() == null || !IMCSBBoxExp.isEnable() || (newCSBMessageNotify = responseBody.has_new_csb_message_notify) == null) {
            return;
        }
        Integer csb_biz_id = newCSBMessageNotify.csb_biz_id;
        Intrinsics.checkNotNullExpressionValue(csb_biz_id, "csb_biz_id");
        int iIntValue = csb_biz_id.intValue();
        Integer inbox_type = newCSBMessageNotify.inbox_type;
        Intrinsics.checkNotNullExpressionValue(inbox_type, "inbox_type");
        final BusinessBoxType businessBoxType = new BusinessBoxType(iIntValue, inbox_type.intValue());
        Intrinsics.checkNotNull(newCSBMessageNotify);
        InterfaceC20415414nl dbTaskManager = getDbTaskManager();
        DbTaskParams dbTaskParams = new DbTaskParams("processBoxMessage", DbType.Customer_Box, DbAction.WRITE, DbExePriority.HIGH, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.notify.BoxNotifyProcessor$process$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                int iLIZIZ;
                BoxNotifyProcessor boxNotifyProcessor = this.a;
                NewCSBMessageNotify newCSBMessageNotify2 = newCSBMessageNotify;
                BusinessBoxType businessBoxType2 = businessBoxType;
                String logId2 = logId;
                boxNotifyProcessor.getClass();
                ProcessCSBNotifyResult processCSBNotifyResult = new ProcessCSBNotifyResult();
                BoxVersionRangeManager boxVersionRangeManagerG3 = ((BoxVersionRangerFactory) boxNotifyProcessor.c.getValue()).g3(businessBoxType2);
                ArrayList<Range> arrayListM3 = boxVersionRangeManagerG3.m3(businessBoxType2.LIZIZ);
                Long l = newCSBMessageNotify2.previous_conversation_version;
                Long l2 = newCSBMessageNotify2.conversation_version;
                int iI3 = boxVersionRangeManagerG3.i3(l2);
                int iI32 = boxVersionRangeManagerG3.i3(l);
                TempVersionRangeManager.TempVersionRange tempVersionRangeG3 = ((BoxTempVersionManager) boxNotifyProcessor.d.getValue()).g3(businessBoxType2);
                boolean zH3 = tempVersionRangeG3.h3(l);
                boolean zH32 = tempVersionRangeG3.h3(l2);
                if (l2 != null && l != null && !Intrinsics.areEqual(l, l2)) {
                    if (iI3 == -1 && !zH32) {
                        if (iI32 == -1 && !zH3) {
                            BoxNotifyDiscontinueUtil boxNotifyDiscontinueUtil = (BoxNotifyDiscontinueUtil) boxNotifyProcessor.b.getValue();
                            boxNotifyDiscontinueUtil.getClass();
                            Intrinsics.checkNotNullParameter(logId2, "logId");
                            int i2 = 0;
                            if (!boxNotifyDiscontinueUtil.isPigeon() && ImSdkNewMsgNotifyOptAB.LIZ(boxNotifyDiscontinueUtil.imSdkContext).LIZIZ() > 0) {
                                Integer num = boxNotifyDiscontinueUtil.b.get(businessBoxType2);
                                if (num == null) {
                                    num = 0;
                                }
                                int iIntValue2 = num.intValue();
                                if (newCSBMessageNotify2.conversation_version != null) {
                                    boxNotifyDiscontinueUtil.g3(businessBoxType2, newCSBMessageNotify2, logId2);
                                }
                                if (boxNotifyDiscontinueUtil.isPigeon()) {
                                    iLIZIZ = 0;
                                } else {
                                    iLIZIZ = ImSdkNewMsgNotifyOptAB.LIZ(boxNotifyDiscontinueUtil.imSdkContext).LIZIZ();
                                }
                                if (iIntValue2 >= iLIZIZ) {
                                    processCSBNotifyResult.LIZIZ = true;
                                    InterfaceC20413314nQ cSBBoxBridge = boxNotifyDiscontinueUtil.getBridge().getCSBBoxBridge();
                                    if (cSBBoxBridge != null) {
                                        C20405914mE.LIZ(cSBBoxBridge, "NotifyDiscontinue version discontinuous process and pull recent link");
                                    }
                                } else {
                                    processCSBNotifyResult.LIZJ = true;
                                    InterfaceC20413314nQ cSBBoxBridge2 = boxNotifyDiscontinueUtil.getBridge().getCSBBoxBridge();
                                    if (cSBBoxBridge2 != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("NotifyDiscontinue version discontinuous process times:");
                                        sb.append(iIntValue2);
                                        C20405914mE.LIZ(cSBBoxBridge2, StringBuilderCache.release(sb));
                                    }
                                    i2 = iIntValue2 + 1;
                                }
                                boxNotifyDiscontinueUtil.b.put(businessBoxType2, Integer.valueOf(i2));
                            } else {
                                processCSBNotifyResult.LIZIZ = true;
                                InterfaceC20413314nQ cSBBoxBridge3 = boxNotifyDiscontinueUtil.getBridge().getCSBBoxBridge();
                                if (cSBBoxBridge3 != null) {
                                    C20405914mE.LIZ(cSBBoxBridge3, "NotifyDiscontinue processMsgDiscontinuous version discontinuous");
                                    return processCSBNotifyResult;
                                }
                            }
                        } else {
                            BoxNotifyContinueUtil boxNotifyContinueUtil = (BoxNotifyContinueUtil) boxNotifyProcessor.a.getValue();
                            boxNotifyContinueUtil.getClass();
                            Intrinsics.checkNotNullParameter(logId2, "logId");
                            ((BoxTempVersionManager) boxNotifyContinueUtil.b.getValue()).g3(businessBoxType2).g3(newCSBMessageNotify2.previous_conversation_version, newCSBMessageNotify2.conversation_version);
                            boxNotifyContinueUtil.g3(businessBoxType2, newCSBMessageNotify2, logId2);
                            return processCSBNotifyResult;
                        }
                    } else {
                        processCSBNotifyResult.LIZ = true;
                        InterfaceC20413314nQ cSBBoxBridge4 = boxNotifyProcessor.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge4 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CSBMsgProcessor ignore ");
                            sb2.append(arrayListM3);
                            sb2.append(", pre_version:");
                            sb2.append(l);
                            sb2.append(", version:");
                            sb2.append(l2);
                            sb2.append(" log:");
                            sb2.append(logId2);
                            C20405914mE.LIZ(cSBBoxBridge4, StringBuilderCache.release(sb2));
                            return processCSBNotifyResult;
                        }
                    }
                } else {
                    processCSBNotifyResult.LIZIZ = true;
                    InterfaceC20413314nQ cSBBoxBridge5 = boxNotifyProcessor.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge5 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("CSBMsgProcessor discontinuous ");
                        sb3.append(arrayListM3);
                        sb3.append(", pre_version:");
                        sb3.append(l);
                        sb3.append(", version:");
                        sb3.append(l2);
                        sb3.append(" log:");
                        sb3.append(logId2);
                        C20405914mE.LIZ(cSBBoxBridge5, StringBuilderCache.release(sb3));
                        return processCSBNotifyResult;
                    }
                }
                return processCSBNotifyResult;
            }
        });
        dbTaskParams.LJFF = new ITaskCallback(businessBoxType, logId) { // from class: com.bytedance.im.core.customer_box.notify.BoxNotifyProcessor$process$2
            public final /* synthetic */ BusinessBoxType b;

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ProcessCSBNotifyResult processCSBNotifyResult = (ProcessCSBNotifyResult) obj;
                final BoxNotifyProcessor boxNotifyProcessor = this.a;
                Intrinsics.checkNotNull(processCSBNotifyResult);
                final BusinessBoxType businessBoxType2 = this.b;
                boxNotifyProcessor.getClass();
                if (processCSBNotifyResult.LIZIZ) {
                    new GetCSBUserMsgHandler(boxNotifyProcessor.imSdkContext, businessBoxType2).H3("disContinueNotify");
                } else {
                    if (!processCSBNotifyResult.LIZJ) {
                        return;
                    }
                    boxNotifyProcessor.executeDelay("CSBMsgProcessor_tryDelayGetMsgWhenCursorDiscontinuous", null, new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.notify.BoxNotifyProcessor$delayGetMsgWhenCursorDiscontinuous$1
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj2) {
                            new GetCSBUserMsgHandler(boxNotifyProcessor.imSdkContext, businessBoxType2).H3("delayGetMsgDiscontinuous");
                        }
                    }, ImSdkNewMsgNotifyOptAB.LIZ(boxNotifyProcessor.imSdkContext).LIZ());
                }
            }
        };
        dbTaskManager.LIZLLL(dbTaskParams);
    }
}
