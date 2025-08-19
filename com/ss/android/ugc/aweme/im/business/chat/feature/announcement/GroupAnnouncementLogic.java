package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C03MY;
import X.C1710510uVK;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

@Deprecated(message = "对照组浮条，待实验组全量后下线")
/* loaded from: classes29.dex */
public final class GroupAnnouncementLogic extends AnnounceLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAnnouncementLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MY(new ALambdaS918S0100000_34(this, 90)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAnnouncementLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogic
    public void initGroupAnnouncementInfo(Conversation conversation) {
        super.initGroupAnnouncementInfo(conversation);
        getGroupAnnouncementViewModel().Yk1((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getSessionInfo().getConversationId(), String.valueOf(getSessionInfo().getGroupOwnerId()));
        getGroupAnnouncementViewModel().d.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MY(new ALambdaS918S0100000_34(this, 89)));
    }
}
