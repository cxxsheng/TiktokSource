package com.bytedance.im.core.customer_box.handler;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.customer_box.CSBSpUtils;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangeManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangerFactory;
import com.bytedance.im.core.customer_box.manager.CSBDBProcessorFactory;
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
import com.bytedance.im.core.proto.GetCSBMessageByInitRequestBody;
import com.bytedance.im.core.proto.GetCSBMessageByInitResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.csbbox.CSBInitPageCountSetting;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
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
public final class CSBMsgInitHandler extends IMBaseHandler<Object> {
    public final BusinessBoxType d;
    public volatile boolean e;
    public final long f;
    public int g;
    public final Lazy h;
    public final Lazy i;
    public volatile int j;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.DEFAULT;
    }

    static {
        new Companion();
    }

    public final CSBSpUtils H3() {
        return (CSBSpUtils) this.h.getValue();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.HIGH, DbType.Customer_Box);
    }

    public final void init() {
        if (getBridge().getCSBBoxBridge() == null || !IMCSBBoxExp.isEnable() || this.e) {
            return;
        }
        this.e = true;
        boolean zH3 = H3().h3(this.d);
        long jI3 = H3().i3(this.d);
        if (zH3 && jI3 < 0) {
            new GetCSBUserMsgHandler(this.imSdkContext, this.d).H3("afterInit");
        } else {
            G3(jI3);
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_csb_user_message_by_init != null) {
            return true;
        }
        return false;
    }

    public final void F3(final String str) {
        if (this.j > 5) {
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                C20405914mE.LIZIZ(cSBBoxBridge, "delayRetryInitCSB break", null, 6);
                return;
            }
            return;
        }
        executeDelay("delayRetryInitCSB", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.handler.CSBMsgInitHandler$delayRetry$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                InterfaceC20413314nQ cSBBoxBridge2 = this.a.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delayRetryInitCSB ");
                    sb.append(str);
                    C20405914mE.LIZ(cSBBoxBridge2, StringBuilderCache.release(sb));
                }
                this.a.j++;
                this.a.init();
                return Unit.INSTANCE;
            }
        }, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void G3(long j) {
        int count;
        GetCSBMessageByInitRequestBody.Builder builder = new GetCSBMessageByInitRequestBody.Builder();
        builder.csb_biz_id(Integer.valueOf(this.d.LIZ));
        if (getBridge().getCSBBoxBridge() != null) {
            count = CSBInitPageCountSetting.INSTANCE.getCount();
        } else {
            count = 100;
        }
        builder.conv_limit(Integer.valueOf(count));
        if (j > 0) {
            builder.csb_version(Long.valueOf(j));
        }
        this.g++;
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GET_CSB_USER_MESSAGE_BY_INIT ");
            sb.append(this.d);
            sb.append(" version:");
            sb.append(j);
            sb.append(" page:");
            sb.append(this.g);
            sb.append(" retry:");
            sb.append(this.j);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_csb_user_message_by_init_body(builder.build());
        B3(this.d.LIZIZ, builder2.build(), new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBMsgInitHandler(IMSdkContext context, BusinessBoxType boxType) {
        super(IMCMD.GET_CSB_USER_MESSAGE_BY_INIT.getValue(), context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.d = boxType;
        this.f = getUid();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 35));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 34));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        InterfaceC20413314nQ cSBBoxBridge;
        Long l;
        Intrinsics.checkNotNullParameter(item, "item");
        this.e = false;
        if (getUid() != this.f) {
            InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge2 != null) {
                C20405914mE.LIZIZ(cSBBoxBridge2, "GET_CSB_USER_MESSAGE_BY_INIT valid uid", null, 6);
                return;
            }
            return;
        }
        if (!z3(item)) {
            InterfaceC20413314nQ cSBBoxBridge3 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GET_CSB_USER_MESSAGE_BY_INIT failed ");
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
                C20405914mE.LIZIZ(cSBBoxBridge3, StringBuilderCache.release(sb), null, 6);
            }
            F3("handleResponse");
            return;
        }
        GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody = item.e.body.get_csb_user_message_by_init;
        InterfaceC20413314nQ cSBBoxBridge4 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge4 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("GET_CSB_USER_MESSAGE_BY_INIT resp size:");
            sb3.append(getCSBMessageByInitResponseBody.messages.size());
            sb3.append(" log_id:");
            sb3.append(item.e.log_id);
            C20405914mE.LIZ(cSBBoxBridge4, StringBuilderCache.release(sb3));
        }
        Intrinsics.checkNotNull(getCSBMessageByInitResponseBody);
        if (getCSBMessageByInitResponseBody.messages.size() == 0) {
            InterfaceC20413314nQ cSBBoxBridge5 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge5 != null) {
                C20405914mE.LIZ(cSBBoxBridge5, "GET_CSB_USER_MESSAGE_BY_INIT empty init response");
            }
        } else {
            List<CSBConversationRecentMessage> messages = getCSBMessageByInitResponseBody.messages;
            Intrinsics.checkNotNullExpressionValue(messages, "messages");
            ArrayList arrayList = new ArrayList();
            for (Object obj : messages) {
                if (((CSBConversationRecentMessage) obj).conversation_info != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CSBConversationRecentMessage cSBConversationRecentMessage = (CSBConversationRecentMessage) it.next();
                if (getOptions().debuggable && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("GET_CSB_USER_MESSAGE_BY_INIT process ");
                    sb4.append(cSBConversationRecentMessage);
                    C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb4));
                }
                CSBConverter cSBConverter = (CSBConverter) this.i.getValue();
                CSBConversationInfo conversation_info = cSBConversationRecentMessage.conversation_info;
                Intrinsics.checkNotNullExpressionValue(conversation_info, "conversation_info");
                arrayList2.add(cSBConverter.h3(conversation_info, cSBConversationRecentMessage.message));
            }
            CSBDBProcessorFactory.Companion companion = CSBDBProcessorFactory.b;
            IMSdkContext iMSdkContext = this.imSdkContext;
            companion.getClass();
            if (!CSBDBProcessorFactory.Companion.LIZ(iMSdkContext).g3(this.d).s3(arrayList2)) {
                F3("writeConversations");
                return;
            }
            getBoxManagerFactory().g3(this.d).p3(arrayList2.size());
        }
        Long l2 = getCSBMessageByInitResponseBody.next_init_version;
        if (l2 != null) {
            CSBSpUtils cSBSpUtilsH3 = H3();
            BusinessBoxType businessBoxType = this.d;
            Intrinsics.checkNotNull(l2);
            cSBSpUtilsH3.p3(businessBoxType, l2.longValue());
            if (l2.longValue() > H3().k3(this.d)) {
                H3().q3(this.d, l2.longValue());
                long jLongValue = l2.longValue();
                if (jLongValue > 0) {
                    BoxVersionRangeManager boxVersionRangeManagerG3 = ((BoxVersionRangerFactory) getInstance(BoxVersionRangerFactory.class)).g3(this.d);
                    boxVersionRangeManagerG3.h3(new Range(1L, jLongValue));
                    boxVersionRangeManagerG3.j3();
                    boxVersionRangeManagerG3.q3(this.d.LIZIZ);
                    InterfaceC20413314nQ cSBBoxBridge6 = getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge6 != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("GET_CSB_USER_MESSAGE_BY_INIT updateVersion version=");
                        sb5.append(jLongValue);
                        C20405914mE.LIZ(cSBBoxBridge6, StringBuilderCache.release(sb5));
                    }
                }
            }
        }
        if (getCSBMessageByInitResponseBody.has_more.booleanValue() && (l = getCSBMessageByInitResponseBody.next_init_version) != null && l.longValue() > 0) {
            Long next_init_version = getCSBMessageByInitResponseBody.next_init_version;
            Intrinsics.checkNotNullExpressionValue(next_init_version, "next_init_version");
            G3(next_init_version.longValue());
        } else {
            InterfaceC20413314nQ cSBBoxBridge7 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge7 != null) {
                C20405914mE.LIZ(cSBBoxBridge7, "GET_CSB_USER_MESSAGE_BY_INIT init DONE");
            }
            H3().o3(this.d);
            H3().p3(this.d, -1L);
            new GetCSBUserMsgHandler(this.imSdkContext, this.d).H3("afterInit");
        }
    }
}
