package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes29.dex */
public final class GroupEnterChatRequestServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ReadOnlyProperty c;
    public Job d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupEnterChatRequestServiceLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((GroupConversationQueryServiceLogic) this.c.getValue(this, e[0])).LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 100));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupEnterChatRequestServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
    }
}
