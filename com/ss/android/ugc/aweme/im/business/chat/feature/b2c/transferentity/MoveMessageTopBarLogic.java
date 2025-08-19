package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity;

import X.C1709360uTT;
import X.C1710900uVx;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C2285808qj;
import X.C405870Fp0;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class MoveMessageTopBarLogic extends PriorityLogic<C1709360uTT> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1710900uVx Companion;
    public final ReadOnlyProperty chatBusinessServiceLogic$delegate;
    public final ReadOnlyProperty chatStickTopBarServiceLogic$delegate;
    public final SessionInfo currentSessionInfo;
    public final boolean userNewDataSource;

    public final boolean getUserNewDataSource() {
        return this.userNewDataSource;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final ChatBusinessServiceLogic getChatBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.chatBusinessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ChatStickTopBarServiceLogic getChatStickTopBarServiceLogic() {
        return (ChatStickTopBarServiceLogic) this.chatStickTopBarServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        IMLog.i("MoveMessageTopBarLogic", "performHide");
        setState(AFLambdaS392S0000000_34.get$arr$(39));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        IMLog.i("MoveMessageTopBarLogic", "performShow");
        setState(AFLambdaS392S0000000_34.get$arr$(40));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uVx] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MoveMessageTopBarLogic.class, "chatStickTopBarServiceLogic", "getChatStickTopBarServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MoveMessageTopBarLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0uVx
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void closeTips() {
        Integer num;
        requestToHide();
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        String conversationId = this.currentSessionInfo.getConversationId();
        C1709360uTT c1709360uTT = (C1709360uTT) getState();
        if (c1709360uTT != null) {
            num = c1709360uTT.f;
        } else {
            num = null;
        }
        iMKevaConfigLIZ.setHasOpMoveMessage(conversationId, num);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        MutableLiveData mutableLiveData2;
        super.onCreate();
        requestToHide();
        if (this.userNewDataSource) {
            ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = getChatStickTopBarServiceLogic();
            if (chatStickTopBarServiceLogic != null && (mutableLiveData2 = chatStickTopBarServiceLogic.k) != null) {
                mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285808qj(new ALambdaS918S0100000_34(this, 154)));
            }
        } else {
            ChatBusinessServiceLogic chatBusinessServiceLogic = getChatBusinessServiceLogic();
            if (chatBusinessServiceLogic != null && (mutableLiveData = chatBusinessServiceLogic.c) != null) {
                mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285808qj(new ALambdaS918S0100000_34(this, 155)));
            }
        }
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C405870Fp0 event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.currentSessionInfo.getConversationId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent thread=");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(' ');
        sb.append(event.LIZ);
        sb.append(" conversation:");
        Long lValueOf2 = null;
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        StringBuilderCache.release(sb);
        String str = event.LIZ;
        if (conversationLJII != null) {
            lValueOf2 = Long.valueOf(conversationLJII.getConversationShortId());
        }
        if (Intrinsics.areEqual(str, String.valueOf(lValueOf2))) {
            closeTips();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveMessageTopBarLogic(InjectionAware injectionAware, boolean z) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.userNewDataSource = z;
        this.currentSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatStickTopBarServiceLogic$delegate = getInjectionAware().LJI(this, ChatStickTopBarServiceLogic.class, null);
        this.chatBusinessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dealWithFloatingBars(java.util.List<com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar> r7, boolean r8) {
        /*
            r6 = this;
            if (r7 == 0) goto L87
            java.util.Iterator r5 = r7.iterator()
        L6:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar r4 = (com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar) r4
            int r0 = r4.getBarType()
            r3 = 2
            if (r0 != r3) goto L32
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r2 = X.C1750190vXK.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.currentSessionInfo
            java.lang.String r1 = r0.getConversationId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r2.hasOpMoveMessage(r1, r0)
            if (r0 == 0) goto L72
        L32:
            int r0 = r4.getBarType()
            r3 = 3
            if (r0 != r3) goto L52
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r2 = X.C1750190vXK.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.currentSessionInfo
            java.lang.String r1 = r0.getConversationId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r2.hasOpMoveMessage(r1, r0)
            if (r0 == 0) goto L72
        L52:
            int r0 = r4.getBarType()
            r3 = 6
            if (r0 != r3) goto L6
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r2 = X.C1750190vXK.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.currentSessionInfo
            java.lang.String r1 = r0.getConversationId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r2.hasOpMoveMessage(r1, r0)
            if (r0 != 0) goto L6
        L72:
            kotlin.jvm.internal.ALambdaS102S0110000_34 r1 = new kotlin.jvm.internal.ALambdaS102S0110000_34
            r0 = 2
            r1.<init>(r8, r4, r0)
            X.0uZu r2 = r6.setState(r1)
            kotlin.jvm.internal.ALambdaS971S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS971S0100000_34
            r0 = 12
            r1.<init>(r6, r0)
            r2.LIZ(r1)
            goto L6
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarLogic.dealWithFloatingBars(java.util.List, boolean):void");
    }
}
