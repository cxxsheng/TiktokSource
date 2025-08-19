package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C1710500uVJ;
import X.C1753320vcN;
import X.C514350Jza;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public abstract class AnnounceLogicNew extends BasicRipsLogic<C1753320vcN> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aggregationBarApi$delegate;
    public final ReadOnlyProperty chatBusinessServiceLogic$delegate;
    public final ReadOnlyProperty conversationQueryServiceLogic$delegate;
    public boolean hasInit;
    public final GroupSessionInfo sessionInfo;

    public abstract int getAggregationSubType();

    public abstract void initGroupAnnouncementInfo(Conversation conversation);

    public abstract void updateLocalInfo(AnnouncementInfo announcementInfo);

    public final GroupSessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
    }

    private final GroupConversationQueryServiceLogic getConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.conversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(27));
    }

    public final AggregationBarLogicApi getAggregationBarApi() {
        return (AggregationBarLogicApi) this.aggregationBarApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ChatBusinessServiceLogic getChatBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.chatBusinessServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void onRemoved() {
        getAggregationBarApi().onChildUpdated(getAggregationSubType(), 0);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnnounceLogicNew.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnnounceLogicNew.class, "aggregationBarApi", "getAggregationBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/aggregationbar/AggregationBarLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnnounceLogicNew.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710500uVJ> mutableLiveData;
        super.onCreate();
        performHide();
        GroupConversationQueryServiceLogic conversationQueryServiceLogic = getConversationQueryServiceLogic();
        if (conversationQueryServiceLogic != null && (mutableLiveData = conversationQueryServiceLogic.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514350Jza(new ALambdaS918S0100000_34(this, 80)));
        }
    }

    public final void performShow(AnnouncementInfo announcementInfo) {
        setState(new ALambdaS918S0100000_34(announcementInfo, 81));
    }

    public final void setShowAnnouncementInfo(AnnouncementInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        setState(new ALambdaS918S0100000_34(info, 82)).LIZ(new ALambdaS610S0200000_34(this, info, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnounceLogicNew(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.sessionInfo = (GroupSessionInfo) obj;
        this.chatBusinessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.aggregationBarApi$delegate = getInjectionAware().LJIIIZ(this, AggregationBarLogicApi.class, null);
        this.conversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
    }
}
