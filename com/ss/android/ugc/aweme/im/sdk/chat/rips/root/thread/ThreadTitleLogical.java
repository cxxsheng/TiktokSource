package com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread;

import X.C1710510uVK;
import X.C1711160uWN;
import X.C1711170uWO;
import X.C1723450uqC;
import X.C1853250yDY;
import X.C515620K3x;
import Y.AObjectS88S0200000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.RootConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadRootMsgServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1019S0100000_34;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class ThreadTitleLogical extends NestedRipsLogic<C1711170uWO> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1711160uWN Companion;
    public final ReadOnlyProperty rootConversationInfoServiceLogic$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty threadRootMsgServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final RootConversationInfoServiceLogic getRootConversationInfoServiceLogic() {
        return (RootConversationInfoServiceLogic) this.rootConversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ThreadRootMsgServiceLogic getThreadRootMsgServiceLogic() {
        return (ThreadRootMsgServiceLogic) this.threadRootMsgServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        initState();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uWN] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadTitleLogical.class, "threadRootMsgServiceLogic", "getThreadRootMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/thread/ThreadRootMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThreadTitleLogical.class, "rootConversationInfoServiceLogic", "getRootConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/RootConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0uWN
        };
    }

    private final void initState() {
        ThreadSessionInfo threadSessionInfo;
        String attachedConversationId;
        MutableLiveData<Message> mutableLiveData;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        MutableLiveData<Message> mutableLiveData3;
        Message value;
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && sessionInfo.isThreadChat()) {
            SessionInfo sessionInfo2 = this.sessionInfo;
            if ((sessionInfo2 instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo2) != null && (attachedConversationId = threadSessionInfo.getAttachedConversationId()) != null) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(attachedConversationId);
                ThreadRootMsgServiceLogic threadRootMsgServiceLogic = getThreadRootMsgServiceLogic();
                if (threadRootMsgServiceLogic != null && (mutableLiveData3 = threadRootMsgServiceLogic.e) != null && (value = mutableLiveData3.getValue()) != null) {
                    configByMessage(conversationLJII, value);
                } else {
                    ThreadRootMsgServiceLogic threadRootMsgServiceLogic2 = getThreadRootMsgServiceLogic();
                    if (threadRootMsgServiceLogic2 != null && (mutableLiveData = threadRootMsgServiceLogic2.e) != null) {
                        IMExtKt.LJIIJ(mutableLiveData, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS88S0200000_34(this, conversationLJII, 10));
                    }
                }
                RootConversationInfoServiceLogic rootConversationInfoServiceLogic = getRootConversationInfoServiceLogic();
                if (rootConversationInfoServiceLogic != null && (mutableLiveData2 = rootConversationInfoServiceLogic.e) != null) {
                    mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C515620K3x(new ALambdaS918S0100000_34(this, 818)));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadTitleLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.threadRootMsgServiceLogic$delegate = getInjectionAware().LJI(this, ThreadRootMsgServiceLogic.class, null);
        this.rootConversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, RootConversationInfoServiceLogic.class, null);
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        String uid;
        Message value;
        MutableLiveData<Message> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        IMUser iMUser = event.LIZJ;
        if (iMUser != null && (uid = iMUser.getUid()) != null && uid.length() != 0) {
            String string = null;
            if (!false) {
                ThreadRootMsgServiceLogic threadRootMsgServiceLogic = getThreadRootMsgServiceLogic();
                if (threadRootMsgServiceLogic != null && (mutableLiveData = threadRootMsgServiceLogic.e) != null) {
                    value = mutableLiveData.getValue();
                    if (value != null) {
                        string = Long.valueOf(value.getSender()).toString();
                    }
                } else {
                    value = null;
                }
                if (Intrinsics.areEqual(string, iMUser.getUid()) && value != null) {
                    configByMessage(C1723450uqC.LIZ().LJII(value.getConversationId()), value);
                }
            }
        }
    }

    public final void configByMessage(Conversation conversation, Message rootMsg) {
        if (conversation == null) {
            return;
        }
        C1711160uWN c1711160uWN = Companion;
        ALambdaS1019S0100000_34 aLambdaS1019S0100000_34 = new ALambdaS1019S0100000_34(this, 5);
        c1711160uWN.getClass();
        Intrinsics.checkNotNullParameter(rootMsg, "rootMsg");
        StateHelper stateHelper = StateHelper.LIZ;
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        ALambdaS486S0200000_13 aLambdaS486S0200000_13 = new ALambdaS486S0200000_13(conversation, (Conversation) aLambdaS1019S0100000_34, (Function3<? super String, ? super String, ? super String, Unit>) 95);
        stateHelper.getClass();
        StateHelper.LIZLLL(conversationId, rootMsg, aLambdaS486S0200000_13);
    }
}
