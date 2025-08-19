package com.bytedance.im.core.customer_box.handler;

import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.customer_box.manager.CSBDBProcessorFactory;
import com.bytedance.im.core.customer_box.utils.CSBConverter;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.proto.CSBConversationInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetCSBConvInfoHandler extends IMBaseHandler<CSBConversationModel> {
    public final BusinessBoxType d;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.Customer_Box);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_csb_conv_info_body != null && requestItem.e.body.get_csb_conv_info_body.conversation_info != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        long jLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!z3(item)) {
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GetCSBConvInfo failed ");
                sb.append(item.LJLLI());
                sb.append(' ');
                sb.append(item.i3());
                C20405914mE.LIZIZ(cSBBoxBridge, StringBuilderCache.release(sb), null, 6);
            }
            k3(item);
            return;
        }
        CSBDBProcessorFactory.Companion companion = CSBDBProcessorFactory.b;
        IMSdkContext iMSdkContext = this.imSdkContext;
        companion.getClass();
        CSBoxDbProcessor cSBoxDbProcessorG3 = CSBDBProcessorFactory.Companion.LIZ(iMSdkContext).g3(this.d);
        CSBConverter cSBConverter = (CSBConverter) getInstance(CSBConverter.class);
        CSBConversationInfo conversation_info = item.e.body.get_csb_conv_info_body.conversation_info;
        Intrinsics.checkNotNullExpressionValue(conversation_info, "conversation_info");
        CSBConversationModel cSBConversationModelH3 = cSBConverter.h3(conversation_info, null);
        cSBConversationModelH3.LJIIJJI = cSBoxDbProcessorG3.o3(cSBConversationModelH3.LIZ);
        InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge2 != null) {
            jLIZ = ((C20442514s8) cSBBoxBridge2).LIZ(cSBConversationModelH3);
        } else {
            jLIZ = 0;
        }
        cSBConversationModelH3.LJIIJ = jLIZ;
        cSBoxDbProcessorG3.m3(cSBConversationModelH3.LIZ);
        if (cSBoxDbProcessorG3.q3(CollectionsKt__CollectionsJVMKt.listOf(cSBConversationModelH3), false)) {
            if (cSBoxDbProcessorG3.s3(CollectionsKt__CollectionsJVMKt.listOf(cSBConversationModelH3))) {
                getBoxManagerFactory().g3(this.d).o3(cSBConversationModelH3);
                n3(cSBConversationModelH3);
                return;
            } else {
                InterfaceC20413314nQ cSBBoxBridge3 = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge3 != null) {
                    C20405914mE.LIZIZ(cSBBoxBridge3, "GetCSBConvInfoHandler asyncWriteConversations failed", null, 6);
                }
                k3(item);
                return;
            }
        }
        InterfaceC20413314nQ cSBBoxBridge4 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge4 != null) {
            C20405914mE.LIZIZ(cSBBoxBridge4, "GetCSBConvInfoHandler mergeLocalCSBConversations failed", null, 6);
        }
        k3(item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCSBConvInfoHandler(IMSdkContext context, BusinessBoxType boxType, IRequestListener<CSBConversationModel> iRequestListener) {
        super(IMCMD.GET_CSB_CONVERSATION_INFO.getValue(), context, iRequestListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.d = boxType;
    }
}
