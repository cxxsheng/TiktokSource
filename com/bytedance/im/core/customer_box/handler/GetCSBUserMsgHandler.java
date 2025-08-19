package com.bytedance.im.core.customer_box.handler;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.customer_box.CSBSpUtils;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangeManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangerFactory;
import com.bytedance.im.core.customer_box.utils.CSBConverter;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.proto.CSBConversationInfo;
import com.bytedance.im.core.proto.CSBConversationRecentMessage;
import com.bytedance.im.core.proto.GetCSBUserMessageRequestBody;
import com.bytedance.im.core.proto.GetCSBUserMessageResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetCSBUserMsgHandler extends IMBaseHandler<Object> {
    public final BusinessBoxType d;
    public final Lazy e;
    public final Lazy f;
    public int g;
    public volatile int h;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.DEFAULT;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.HIGH, DbType.Customer_Box);
    }

    public final void F3(final String str) {
        if (this.h > 5) {
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                C20405914mE.LIZIZ(cSBBoxBridge, "delayRetryGetCSB break", null, 6);
            }
            getUnReadCountHelper().r3(false);
            getBoxManagerFactory().g3(this.d).t3();
            return;
        }
        executeDelay("delayRetryGetCSB", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.handler.GetCSBUserMsgHandler$delayRetry$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                InterfaceC20413314nQ cSBBoxBridge2 = this.a.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delayRetryGetCSB ");
                    sb.append(str);
                    C20405914mE.LIZ(cSBBoxBridge2, StringBuilderCache.release(sb));
                }
                this.a.h++;
                this.a.H3("retry");
                return Unit.INSTANCE;
            }
        }, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void H3(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long jK3 = ((CSBSpUtils) this.f.getValue()).k3(this.d);
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GET_CSB_USER_MESSAGE get version:");
            sb.append(jK3);
            sb.append(' ');
            sb.append(source);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        G3(jK3);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_csb_user_message_body != null && requestItem.e.body.get_csb_user_message_body.messages != null) {
            return true;
        }
        return false;
    }

    public final void G3(long j) {
        GetCSBUserMessageRequestBody.Builder builder = new GetCSBUserMessageRequestBody.Builder();
        builder.source("GetCSBUserMsgHandler");
        builder.csb_biz_id(Integer.valueOf(this.d.LIZ));
        builder.csb_version(Long.valueOf(j));
        GetCSBUserMessageRequestBody getCSBUserMessageRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_csb_user_message_body(getCSBUserMessageRequestBodyBuild);
        RequestBody requestBodyBuild = builder2.build();
        this.g++;
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GET_CSB_USER_MESSAGE ");
            sb.append(this.d);
            sb.append(" version:");
            sb.append(j);
            sb.append(" page:");
            sb.append(this.g);
            sb.append(" retry:");
            sb.append(this.h);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        B3(this.d.LIZIZ, requestBodyBuild, new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCSBUserMsgHandler(IMSdkContext context, BusinessBoxType boxType) {
        super(IMCMD.GET_CSB_USER_MESSAGE.getValue(), context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.d = boxType;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 36));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 37));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        InterfaceC20413314nQ cSBBoxBridge;
        Long l;
        long j;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!z3(item)) {
            InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GET_CSB_USER_MESSAGE failed ");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("seqId:");
                sb2.append(item.a);
                sb2.append(" logId:");
                sb2.append(item.LJLLI());
                sb2.append(" error:");
                sb2.append(item.i3());
                sb2.append(" code:");
                sb2.append(item.h);
                sb.append(StringBuilderCache.release(sb2));
                C20405914mE.LIZIZ(cSBBoxBridge2, StringBuilderCache.release(sb), null, 6);
            }
            F3("handleResponse");
            return;
        }
        InterfaceC20413314nQ cSBBoxBridge3 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("GET_CSB_USER_MESSAGE resp log_id:");
            sb3.append(item.e.log_id);
            C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb3));
        }
        GetCSBUserMessageResponseBody getCSBUserMessageResponseBody = item.e.body.get_csb_user_message_body;
        Intrinsics.checkNotNull(getCSBUserMessageResponseBody);
        if (getCSBUserMessageResponseBody.messages.messages.size() == 0) {
            InterfaceC20413314nQ cSBBoxBridge4 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge4 != null) {
                C20405914mE.LIZ(cSBBoxBridge4, "GET_CSB_USER_MESSAGE empty messages");
            }
        } else {
            List<CSBConversationRecentMessage> messages = getCSBUserMessageResponseBody.messages.messages;
            Intrinsics.checkNotNullExpressionValue(messages, "messages");
            ArrayList arrayList = new ArrayList();
            for (Object obj : messages) {
                if (((CSBConversationRecentMessage) obj).conversation_info != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((CSBConversationRecentMessage) next).message != null) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                CSBConversationRecentMessage cSBConversationRecentMessage = (CSBConversationRecentMessage) it2.next();
                if (getOptions().debuggable && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("GET_CSB_USER_MESSAGE process ");
                    sb4.append(cSBConversationRecentMessage);
                    C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb4));
                }
                CSBConverter cSBConverter = (CSBConverter) this.e.getValue();
                CSBConversationInfo conversation_info = cSBConversationRecentMessage.conversation_info;
                Intrinsics.checkNotNullExpressionValue(conversation_info, "conversation_info");
                arrayList3.add(cSBConverter.h3(conversation_info, cSBConversationRecentMessage.message));
            }
            if (!arrayList3.isEmpty()) {
                CSBoxDbProcessor cSBoxDbProcessor = new CSBoxDbProcessor(this.imSdkContext, this.d);
                if (!cSBoxDbProcessor.q3(arrayList3, false)) {
                    F3("mergeLocalCSBConversations");
                    return;
                } else {
                    if (!cSBoxDbProcessor.s3(arrayList3)) {
                        F3("writeConversations");
                        return;
                    }
                    getBoxManagerFactory().g3(this.d).q3();
                }
            }
        }
        Long l2 = getCSBUserMessageResponseBody.messages.next_csb_conversation_version;
        if (l2 != null) {
            Intrinsics.checkNotNull(l2);
            long jLongValue = l2.longValue();
            BoxVersionRangeManager boxVersionRangeManagerG3 = ((BoxVersionRangerFactory) getInstance(BoxVersionRangerFactory.class)).g3(this.d);
            ArrayList<Range> arrayListM3 = boxVersionRangeManagerG3.m3(this.d.LIZIZ);
            if (true ^ arrayListM3.isEmpty()) {
                j = arrayListM3.get(0).end;
            } else {
                j = -1;
            }
            if (jLongValue > j) {
                InterfaceC20413314nQ cSBBoxBridge5 = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge5 != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("GET_CSB_USER_MESSAGE updateVersion server=");
                    sb5.append(jLongValue);
                    sb5.append(", local=");
                    sb5.append(j);
                    sb5.append(", rangeList=");
                    sb5.append(arrayListM3);
                    C20405914mE.LIZ(cSBBoxBridge5, StringBuilderCache.release(sb5));
                }
                boxVersionRangeManagerG3.h3(new Range(1L, jLongValue));
                boxVersionRangeManagerG3.j3();
                boxVersionRangeManagerG3.q3(this.d.LIZIZ);
            }
            if (l2.longValue() > ((CSBSpUtils) this.f.getValue()).k3(this.d)) {
                ((CSBSpUtils) this.f.getValue()).q3(this.d, l2.longValue());
            }
        }
        if (getCSBUserMessageResponseBody.messages.has_more.booleanValue() && (l = getCSBUserMessageResponseBody.messages.next_csb_conversation_version) != null) {
            G3(l.longValue());
        } else {
            getUnReadCountHelper().r3(false);
            getBoxManagerFactory().g3(this.d).t3();
        }
    }
}
