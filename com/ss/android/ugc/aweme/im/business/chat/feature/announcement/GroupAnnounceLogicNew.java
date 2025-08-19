package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C1710510uVK;
import X.C1753340vcP;
import X.C1754050vdY;
import X.C514360Jzb;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.NoticeRequest;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class GroupAnnounceLogicNew extends AnnounceLogicNew {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final Lazy groupAnnouncementViewModel$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogicNew
    public int getAggregationSubType() {
        return 1;
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final C1753340vcP getGroupAnnouncementViewModel() {
        return (C1753340vcP) this.groupAnnouncementViewModel$delegate.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAnnounceLogicNew.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogicNew, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514360Jzb(new ALambdaS918S0100000_34(this, 88)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAnnounceLogicNew(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.groupAnnouncementViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 178));
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogicNew
    public void updateLocalInfo(AnnouncementInfo announceInfo) {
        Intrinsics.checkNotNullParameter(announceInfo, "announceInfo");
        C1753340vcP groupAnnouncementViewModel = getGroupAnnouncementViewModel();
        groupAnnouncementViewModel.getClass();
        groupAnnouncementViewModel.b.setNoticeUpdateTime(announceInfo.getUpdateTime());
        C1754050vdY.LJ().LJLJJI(groupAnnouncementViewModel.a, groupAnnouncementViewModel.b);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogicNew
    public void initGroupAnnouncementInfo(Conversation conversation) {
        C1753340vcP groupAnnouncementViewModel = getGroupAnnouncementViewModel();
        String conversationId = getSessionInfo().getConversationId();
        groupAnnouncementViewModel.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        groupAnnouncementViewModel.a = conversationId;
        NoticeRequest noticeRequestLJJIJIIJI = C1754050vdY.LJ().LJJIJIIJI(conversationId);
        if (noticeRequestLJJIJIIJI == null) {
            noticeRequestLJJIJIIJI = new NoticeRequest();
        }
        groupAnnouncementViewModel.b = noticeRequestLJJIJIIJI;
        getGroupAnnouncementViewModel().c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514360Jzb(new ALambdaS918S0100000_34(this, 87)));
        getGroupAnnouncementViewModel().Yk1();
    }
}
