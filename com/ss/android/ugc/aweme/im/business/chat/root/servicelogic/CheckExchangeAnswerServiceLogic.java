package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C03K9;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class CheckExchangeAnswerServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ReadOnlyProperty c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CheckExchangeAnswerServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ConversationInfoServiceLogic) this.c.getValue(this, d[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03K9(AFLambdaS399S0000000_41.get$arr$(37)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckExchangeAnswerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
    }
}
