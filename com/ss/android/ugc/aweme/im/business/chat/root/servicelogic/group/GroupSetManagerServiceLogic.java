package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupSetManagerServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final Lazy e;
    public final Lazy f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupSetManagerServiceLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupSetManagerServiceLogic.class, "localMessageApi", "getLocalMessageApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/happybirthday/LocalMessageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((GroupConversationQueryServiceLogic) this.c.getValue(this, g[0])).LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 103));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSetManagerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, LocalMessageApi.class, null);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 685));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 684));
    }
}
