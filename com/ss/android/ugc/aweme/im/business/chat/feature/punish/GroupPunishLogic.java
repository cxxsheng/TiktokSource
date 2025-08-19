package com.ss.android.ugc.aweme.im.business.chat.feature.punish;

import X.C0K0T;
import X.C1710500uVJ;
import X.C1750500vXp;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupPunishLogic extends PriorityLogic<C1750500vXp> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationQueryServiceLogic$delegate;

    private final GroupConversationQueryServiceLogic getConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.conversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(95));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(96));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupPunishLogic.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710500uVJ> mutableLiveData;
        super.onCreate();
        GroupConversationQueryServiceLogic conversationQueryServiceLogic = getConversationQueryServiceLogic();
        if (conversationQueryServiceLogic != null && (mutableLiveData = conversationQueryServiceLogic.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0T(new ALambdaS918S0100000_34(this, 393)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPunishLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
    }

    public final void updateState(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateState:");
        sb.append(i);
        IMLog.i("GroupPunishViewStub", StringBuilderCache.release(sb));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    requestToHide();
                    return;
                } else {
                    setState(AFLambdaS392S0000000_34.get$arr$(98)).LIZ(new ALambdaS971S0100000_34(this, 23));
                    return;
                }
            }
            setState(AFLambdaS392S0000000_34.get$arr$(97)).LIZ(new ALambdaS971S0100000_34(this, 22));
            return;
        }
        requestToHide();
    }
}
