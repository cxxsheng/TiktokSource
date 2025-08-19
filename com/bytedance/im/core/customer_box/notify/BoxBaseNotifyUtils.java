package com.bytedance.im.core.customer_box.notify;

import X.C20405914mE;
import X.C20442614s9;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.customer_box.handler.GetCSBConvInfoHandler;
import com.bytedance.im.core.customer_box.manager.CSBConversationGetWaiterManager;
import com.bytedance.im.core.customer_box.manager.CSBDBProcessorFactory;
import com.bytedance.im.core.customer_box.manager.GettingWaiter;
import com.bytedance.im.core.customer_box.notify.handler.BaseNotifyHandler;
import com.bytedance.im.core.customer_box.notify.handler.BoxCountStatusChangeHandler;
import com.bytedance.im.core.customer_box.notify.handler.BoxDeleteHandler;
import com.bytedance.im.core.customer_box.notify.handler.BoxMarkReadHandler;
import com.bytedance.im.core.customer_box.notify.handler.BoxModifyMsgExt;
import com.bytedance.im.core.customer_box.notify.handler.BoxNewMsgHandler;
import com.bytedance.im.core.customer_box.notify.handler.BoxStatusChangeHandler;
import com.bytedance.im.core.customer_box.notify.handler.HandleResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.proto.GetCSBConversationInfoRequestBody;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BoxBaseNotifyUtils extends MultiInstanceBaseObject {
    public final Lazy a;

    public static final class Companion {
    }

    public abstract void h3(BusinessBoxType businessBoxType, NewCSBMessageNotify newCSBMessageNotify);

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxBaseNotifyUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 38));
    }

    public final void g3(final BusinessBoxType boxType, NewCSBMessageNotify notify, String logId) {
        BaseNotifyHandler boxModifyMsgExt;
        GettingWaiter gettingWaiterPutIfAbsent;
        InterfaceC20413314nQ cSBBoxBridge;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        Intrinsics.checkNotNullParameter(logId, "logId");
        CSBDBProcessorFactory.Companion companion = CSBDBProcessorFactory.b;
        IMSdkContext iMSdkContext = this.imSdkContext;
        companion.getClass();
        CSBoxDbProcessor cSBoxDbProcessorG3 = CSBDBProcessorFactory.Companion.LIZ(iMSdkContext).g3(boxType);
        String conversation_id = notify.conversation_id;
        Intrinsics.checkNotNullExpressionValue(conversation_id, "conversation_id");
        final CSBConversationModel cSBConversationModelM3 = cSBoxDbProcessorG3.m3(conversation_id);
        if (getOptions().debuggable && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BoxBaseNotifyUtils notify: ");
            sb.append(notify);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        if (notify.message != null) {
            boxModifyMsgExt = new BoxNewMsgHandler(this.imSdkContext);
        } else if (notify.mark_read_event != null) {
            boxModifyMsgExt = new BoxMarkReadHandler(this.imSdkContext);
        } else if (notify.conv_count_status_change_event != null) {
            boxModifyMsgExt = new BoxCountStatusChangeHandler(this.imSdkContext);
        } else if (notify.conv_delete_event != null) {
            boxModifyMsgExt = new BoxDeleteHandler(this.imSdkContext);
        } else if (notify.conv_status_change_event != null) {
            boxModifyMsgExt = new BoxStatusChangeHandler(this.imSdkContext);
        } else if (notify.modify_msg_ext_event != null) {
            boxModifyMsgExt = new BoxModifyMsgExt(this.imSdkContext);
        } else {
            boxModifyMsgExt = null;
        }
        if (boxModifyMsgExt == null) {
            InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BoxBaseNotifyUtils not found notify processor logId:");
                sb2.append(logId);
                C20405914mE.LIZIZ(cSBBoxBridge2, StringBuilderCache.release(sb2), null, 6);
                return;
            }
            return;
        }
        InterfaceC20413314nQ cSBBoxBridge3 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BoxBaseNotifyUtils process ");
            sb3.append(boxModifyMsgExt.a);
            sb3.append(" logId:");
            sb3.append(logId);
            C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb3));
        }
        HandleResult handleResultJ3 = boxModifyMsgExt.j3(boxType, cSBConversationModelM3, notify);
        final ALambdaS315S0300000_41 aLambdaS315S0300000_41 = new ALambdaS315S0300000_41(this, boxType, notify, 2);
        int i = C20442614s9.LIZ[handleResultJ3.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        InterfaceC20413314nQ cSBBoxBridge4 = getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge4 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("BoxBaseNotifyUtils ");
                            sb4.append(boxModifyMsgExt.a);
                            sb4.append(" discard notify ");
                            sb4.append(logId);
                            C20405914mE.LIZ(cSBBoxBridge4, StringBuilderCache.release(sb4));
                        }
                        aLambdaS315S0300000_41.invoke();
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                final String conversationId = notify.conversation_id;
                InterfaceC20413314nQ cSBBoxBridge5 = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge5 != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("BoxBaseNotifyUtils ");
                    sb5.append(boxModifyMsgExt.a);
                    sb5.append(" miss conversation ");
                    sb5.append(conversationId);
                    sb5.append(' ');
                    sb5.append(logId);
                    C20405914mE.LIZ(cSBBoxBridge5, StringBuilderCache.release(sb5));
                }
                CSBConversationGetWaiterManager cSBConversationGetWaiterManager = (CSBConversationGetWaiterManager) this.a.getValue();
                cSBConversationGetWaiterManager.getClass();
                ConcurrentHashMap<BusinessBoxType, GettingWaiter> concurrentHashMap = cSBConversationGetWaiterManager.a;
                GettingWaiter gettingWaiter = concurrentHashMap.get(boxType);
                if (gettingWaiter == null && (gettingWaiterPutIfAbsent = concurrentHashMap.putIfAbsent(boxType, (gettingWaiter = new GettingWaiter(cSBConversationGetWaiterManager.imSdkContext)))) != null) {
                    gettingWaiter = gettingWaiterPutIfAbsent;
                }
                final GettingWaiter gettingWaiter2 = gettingWaiter;
                Intrinsics.checkNotNull(conversationId);
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (gettingWaiter2.a.contains(conversationId)) {
                    InterfaceC20413314nQ cSBBoxBridge6 = getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge6 != null) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("BoxBaseNotifyUtils ");
                        sb6.append(boxModifyMsgExt.a);
                        sb6.append(" has getting ");
                        sb6.append(conversationId);
                        C20405914mE.LIZ(cSBBoxBridge6, StringBuilderCache.release(sb6));
                        return;
                    }
                    return;
                }
                gettingWaiter2.a.add(conversationId);
                GetCSBConvInfoHandler getCSBConvInfoHandler = new GetCSBConvInfoHandler(this.imSdkContext, boxType, new IRequestListener<CSBConversationModel>() { // from class: com.bytedance.im.core.customer_box.notify.BoxBaseNotifyUtils$processNotify$2
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        GettingWaiter gettingWaiter3 = gettingWaiter2;
                        String conversationId2 = conversationId;
                        Intrinsics.checkNotNull(conversationId2);
                        gettingWaiter3.getClass();
                        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                        gettingWaiter3.a.remove(conversationId2);
                        InterfaceC20413314nQ cSBBoxBridge7 = this.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge7 != null) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("BoxBaseNotifyUtils failed get miss conversation ");
                            sb7.append(conversationId);
                            C20405914mE.LIZIZ(cSBBoxBridge7, StringBuilderCache.release(sb7), null, 6);
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(CSBConversationModel cSBConversationModel) {
                        InterfaceC20413314nQ cSBBoxBridge7;
                        GettingWaiter gettingWaiter3 = gettingWaiter2;
                        String conversationId2 = conversationId;
                        Intrinsics.checkNotNull(conversationId2);
                        gettingWaiter3.getClass();
                        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                        gettingWaiter3.a.remove(conversationId2);
                        InterfaceC20413314nQ cSBBoxBridge8 = this.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge8 != null) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("BoxBaseNotifyUtils success get miss conversation ");
                            sb7.append(conversationId);
                            C20405914mE.LIZ(cSBBoxBridge8, StringBuilderCache.release(sb7));
                        }
                        if (this.getOptions().debuggable && (cSBBoxBridge7 = this.getBridge().getCSBBoxBridge()) != null) {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("BoxBaseNotifyUtils result: ");
                            sb8.append(cSBConversationModel);
                            C20405914mE.LIZ(cSBBoxBridge7, StringBuilderCache.release(sb8));
                        }
                    }
                });
                Long conversation_short_id = notify.conversation_short_id;
                Intrinsics.checkNotNullExpressionValue(conversation_short_id, "conversation_short_id");
                long jLongValue = conversation_short_id.longValue();
                Integer conversation_type = notify.conversation_type;
                Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
                int iIntValue = conversation_type.intValue();
                GetCSBConversationInfoRequestBody.Builder builder = new GetCSBConversationInfoRequestBody.Builder();
                builder.conversation_id(conversationId);
                builder.conversation_short_id(Long.valueOf(jLongValue));
                builder.conversation_type(Integer.valueOf(iIntValue));
                builder.csb_biz_id(Integer.valueOf(getCSBConvInfoHandler.d.LIZ));
                GetCSBConversationInfoRequestBody getCSBConversationInfoRequestBodyBuild = builder.build();
                int i2 = getCSBConvInfoHandler.d.LIZIZ;
                RequestBody.Builder builder2 = new RequestBody.Builder();
                builder2.get_csb_conv_info_body(getCSBConversationInfoRequestBodyBuild);
                getCSBConvInfoHandler.B3(i2, builder2.build(), new Object[0]);
                aLambdaS315S0300000_41.invoke();
                return;
            }
            if (cSBConversationModelM3 == null) {
                return;
            }
            String str = boxModifyMsgExt.a;
            CSBoxDbProcessor cSBoxDbProcessorG32 = CSBDBProcessorFactory.Companion.LIZ(this.imSdkContext).g3(boxType);
            CSBConversationModel cSBConversationModel = handleResultJ3.LIZIZ;
            if (cSBConversationModel == null) {
                return;
            }
            if (cSBoxDbProcessorG32.s3(CollectionsKt__CollectionsJVMKt.listOf(cSBConversationModel))) {
                getBoxManagerFactory().g3(boxType).r3(cSBConversationModelM3, cSBConversationModel, str);
                aLambdaS315S0300000_41.invoke();
                return;
            } else {
                InterfaceC20413314nQ cSBBoxBridge7 = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge7 == null) {
                    return;
                }
                C20405914mE.LIZIZ(cSBBoxBridge7, "BoxBaseNotifyUtils doUpdate failed", null, 6);
                return;
            }
        }
        String conversation_id2 = notify.conversation_id;
        Intrinsics.checkNotNullExpressionValue(conversation_id2, "conversation_id");
        CSBDBProcessorFactory.Companion.LIZ(this.imSdkContext).g3(boxType).j3(conversation_id2, new Function1<Boolean, Unit>() { // from class: com.bytedance.im.core.customer_box.notify.BoxBaseNotifyUtils$doDelete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    CSBConversationModel cSBConversationModel2 = cSBConversationModelM3;
                    if (cSBConversationModel2 != null) {
                        BoxBaseNotifyUtils boxBaseNotifyUtils = this;
                        boxBaseNotifyUtils.getBoxManagerFactory().g3(boxType).n3(cSBConversationModel2);
                    }
                    aLambdaS315S0300000_41.invoke();
                } else {
                    InterfaceC20413314nQ cSBBoxBridge8 = this.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge8 != null) {
                        C20405914mE.LIZIZ(cSBBoxBridge8, "BoxBaseNotifyUtils doDelete failed", null, 6);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
