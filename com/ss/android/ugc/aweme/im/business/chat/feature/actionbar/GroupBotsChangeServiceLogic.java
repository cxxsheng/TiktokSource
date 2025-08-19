package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C03MV;
import X.C1723450uqC;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class GroupBotsChangeServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final List<ChatBot> e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupBotsChangeServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        List<ChatBot> chatBots;
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null) {
            ((ArrayList) this.e).addAll(chatBots);
        }
        ((ConversationInfoServiceLogic) this.d.getValue(this, f[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MV(new ALambdaS918S0100000_34(this, 61)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupBotsChangeServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.e = new ArrayList();
    }
}
