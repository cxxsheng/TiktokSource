package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.abtest.ConversationExtOpConfig;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class ReportExtBaseHandler extends IMBaseHandler<String> {
    public Conversation d;

    public static final class Companion {
    }

    public abstract RequestBody F3(Conversation conversation);

    public abstract String G3();

    public abstract List<String> H3(RequestItem requestItem);

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    public final void I3(final Conversation conversation) {
        long jLJFF;
        if (!ImSdkConversationExtOpAB.LIZ(this.imSdkContext) || conversation == null) {
            return;
        }
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        SPUtils sPUtils = getSPUtils();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(conversationId);
        sb.append(this.a);
        String strRelease = StringBuilderCache.release(sb);
        ISP isp = sPUtils.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("conv_ext_last_report_time");
        sb2.append(strRelease);
        long jCurrentTimeMillis = System.currentTimeMillis() - isp.getLong(StringBuilderCache.release(sb2), 0L);
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ConversationExtOpConfig conversationExtOpConfig = ImSdkConversationExtOpAB.LIZIZ;
        if (conversationExtOpConfig != null) {
            jLJFF = conversationExtOpConfig.LJFF();
        } else {
            ImSdkConversationExtOpAB.LIZ.getClass();
            jLJFF = ImSdkConversationExtOpAB.LIZJ(context).LJFF();
        }
        if (jCurrentTimeMillis >= jLJFF) {
            this.d = conversation;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ReportExtBaseHandler_");
            sb3.append(G3());
            execute(StringBuilderCache.release(sb3), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler$startReport$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    RequestBody requestBodyF3 = this.a.F3(conversation);
                    if (requestBodyF3 != null) {
                        this.a.C3(requestBodyF3, new Object[0]);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportExtBaseHandler(int i, IMSdkContext context) {
        super(i, context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem item, Runnable runnable) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!z3(item)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportExtBaseHandler_");
        sb.append(G3());
        sb.append("_handleResponse");
        execute(StringBuilderCache.release(sb), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler$handleResponse$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                String conversationId;
                String conversationId2;
                List<String> listH3 = this.a.H3(item);
                ReportExtBaseHandler reportExtBaseHandler = this.a;
                String strLJLLI = item.LJLLI();
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(reportExtBaseHandler.imSdkContext);
                teaEventMonitorBuilder.LIZ = "conv_ext_consistency_check";
                String str = "";
                if (strLJLLI == null) {
                    strLJLLI = "";
                }
                teaEventMonitorBuilder.LIZ(strLJLLI, "log_id");
                Conversation conversation = reportExtBaseHandler.d;
                if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                    conversationId = "";
                }
                teaEventMonitorBuilder.LIZ(conversationId, "conv_id");
                teaEventMonitorBuilder.LIZ(reportExtBaseHandler.G3(), "ext_type");
                if (listH3.isEmpty()) {
                    teaEventMonitorBuilder.LIZ(1, "consistency");
                    ImSdkConversationExtOpAB imSdkConversationExtOpAB = ImSdkConversationExtOpAB.LIZ;
                    IMSdkContext context = reportExtBaseHandler.imSdkContext;
                    imSdkConversationExtOpAB.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    ConversationExtOpConfig conversationExtOpConfigLIZJ = ImSdkConversationExtOpAB.LIZIZ;
                    if (conversationExtOpConfigLIZJ == null) {
                        conversationExtOpConfigLIZJ = ImSdkConversationExtOpAB.LIZJ(context);
                    }
                    teaEventMonitorBuilder.LJ(conversationExtOpConfigLIZJ.LIZLLL());
                } else {
                    teaEventMonitorBuilder.LIZ(0, "consistency");
                    teaEventMonitorBuilder.LIZ(CollectionsKt___CollectionsKt.joinToString$default(listH3, "|", null, null, 0, null, null, 62, null), "key");
                    ImSdkConversationExtOpAB imSdkConversationExtOpAB2 = ImSdkConversationExtOpAB.LIZ;
                    IMSdkContext context2 = reportExtBaseHandler.imSdkContext;
                    imSdkConversationExtOpAB2.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ConversationExtOpConfig conversationExtOpConfigLIZJ2 = ImSdkConversationExtOpAB.LIZIZ;
                    if (conversationExtOpConfigLIZJ2 == null) {
                        conversationExtOpConfigLIZJ2 = ImSdkConversationExtOpAB.LIZJ(context2);
                    }
                    teaEventMonitorBuilder.LJ(conversationExtOpConfigLIZJ2.LJ());
                }
                SPUtils sPUtils = this.a.getSPUtils();
                ReportExtBaseHandler reportExtBaseHandler2 = this.a;
                Conversation conversation2 = reportExtBaseHandler2.d;
                if (conversation2 != null && (conversationId2 = conversation2.getConversationId()) != null) {
                    str = conversationId2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(reportExtBaseHandler2.a);
                String strRelease = StringBuilderCache.release(sb2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ISP isp = sPUtils.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("conv_ext_last_report_time");
                sb3.append(strRelease);
                isp.putLong(StringBuilderCache.release(sb3), Long.valueOf(jCurrentTimeMillis));
                return Unit.INSTANCE;
            }
        });
    }
}
