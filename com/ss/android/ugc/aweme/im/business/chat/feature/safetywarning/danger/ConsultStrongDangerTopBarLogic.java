package com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger;

import X.C0K0Z;
import X.C1754620veT;
import X.C1858710yMM;
import X.C558860LpB;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.ConsultStrongDangerTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ConsultRootLogicApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ConsultStrongDangerTopBarLogic extends StrongDangerTopBarLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty consultRootLogicApi$delegate;
    public final Handler handler;

    @Override // com.ss.android.ugc.aweme.rips.PriorityLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic
    public boolean requestToHide() {
        performHide();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.PriorityLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic
    public boolean requestToShow() {
        performShow();
        return true;
    }

    private final ConsultRootLogicApi getConsultRootLogicApi() {
        return (ConsultRootLogicApi) this.consultRootLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ConsultStrongDangerTopBarLogic.class, "consultRootLogicApi", "getConsultRootLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ConsultRootLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getConsultRootLogicApi().getChatConversation().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Z(new ALambdaS918S0100000_34(this, 420)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultStrongDangerTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.consultRootLogicApi$delegate = getInjectionAware().LJIIIZ(this, ConsultRootLogicApi.class, null);
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "ConsultStrongDangerTopBarLogic_<init>_handler");
        this.handler = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    public final void checkStrongTips(Conversation conversation) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        int role = conversation.getRole();
        if (role == C1858710yMM.LIZ) {
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            conversationModelImplLIZ.LJIJJ().V0(new IRequestListener<List<? extends Member>>() { // from class: X.0ulr
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Member> list) {
                    List<? extends Member> list2 = list;
                    if (list2 != null) {
                        final ConsultStrongDangerTopBarLogic consultStrongDangerTopBarLogic = this.a;
                        for (final Member member : list2) {
                            int i = C1858710yMM.LIZ;
                            if (C1858710yMM.LIZJ(member.getRole())) {
                                consultStrongDangerTopBarLogic.handler.postDelayed(new Runnable() { // from class: X.0ult
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        consultStrongDangerTopBarLogic.requestStrongTipsBar(String.valueOf(member.getUid()));
                                    }
                                }, 1000L);
                            }
                        }
                    }
                }
            });
            return;
        }
        if (role == C1858710yMM.LIZIZ) {
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (coreInfo != null) {
                objectRef.element = String.valueOf(coreInfo.getOwner());
            }
            this.handler.postDelayed(new Runnable() { // from class: X.0uls
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestStrongTipsBar(objectRef.element);
                }
            }, 1000L);
            return;
        }
        IMLog.LIZJ("role invalid");
    }
}
