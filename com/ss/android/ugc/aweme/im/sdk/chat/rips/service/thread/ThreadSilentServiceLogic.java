package com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread;

import X.C03KG;
import X.C1710510uVK;
import X.C1711230uWU;
import X.C1711310uWc;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.RootConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ThreadSilentServiceLogic extends GroupSilentServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ReadOnlyProperty k;

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic
    public final String LJIIZILJ() {
        ThreadSessionInfo threadSessionInfo;
        SessionInfo sessionInfo = this.c;
        if (!(sessionInfo instanceof ThreadSessionInfo) || (threadSessionInfo = (ThreadSessionInfo) sessionInfo) == null) {
            return null;
        }
        return threadSessionInfo.getAttachedConversationId();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadSilentServiceLogic.class, "rootConversationInfoServiceLogic", "getRootConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/RootConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic
    public final void LJIJJ() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        RootConversationInfoServiceLogic rootConversationInfoServiceLogic = (RootConversationInfoServiceLogic) this.k.getValue(this, l[0]);
        if (rootConversationInfoServiceLogic != null && (mutableLiveData = rootConversationInfoServiceLogic.e) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03KG(new ALambdaS918S0100000_34(this, 819)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadSilentServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.k = getInjectionAware().LJI(this, RootConversationInfoServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic
    public final void LJIILLIIL(Conversation conversation) {
        Member member;
        if (conversation != null && (member = conversation.getMember()) != null && C1711230uWU.LIZ(member)) {
            this.e.postValue(new C1711310uWc(true, LJIJ()));
        } else {
            this.e.postValue(new C1711310uWc(false, ""));
        }
    }
}
