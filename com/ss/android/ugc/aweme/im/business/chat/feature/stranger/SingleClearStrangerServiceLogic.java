package com.ss.android.ugc.aweme.im.business.chat.feature.stranger;

import X.C03K8;
import X.C1723450uqC;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleClearStrangerServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ReadOnlyProperty c;
    public final SessionInfo d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleClearStrangerServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        String conversationId = null;
        ((ConversationInfoServiceLogic) this.c.getValue(this, e[0])).g.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03K8(AFLambdaS392S0000000_34.get$arr$(110)));
        if (B2CLibraConfigUtils.LIZIZ()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.d.getConversationId());
            if (ConversationExtKt.LJLL(conversationLJII)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StrangerReach-Test, enter chat, clear ReachMsg flag for conversation:");
                if (conversationLJII != null) {
                    conversationId = conversationLJII.getConversationId();
                }
                sb.append(conversationId);
                IMLog.LIZ(StringBuilderCache.release(sb));
                if (conversationLJII != null) {
                    ConversationExtKt.LLLII(conversationLJII, "a:s_un_read_b2c_stranger_reach_msg", "", true);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleClearStrangerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
