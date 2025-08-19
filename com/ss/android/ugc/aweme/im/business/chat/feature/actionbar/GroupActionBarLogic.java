package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.AbstractC1754990vf4;
import X.C1711310uWc;
import X.C1719900ukT;
import X.C1719910ukU;
import X.C1723450uqC;
import X.C1754620veT;
import X.C514300JzV;
import X.InterfaceC1710110uUg;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.GroupActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class GroupActionBarLogic extends ActionBarLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public AbstractC1754990vf4 conversationModel;
    public final C1719900ukT conversationObserver;
    public Observer<Conversation> conversationUpdateObserver;
    public final ReadOnlyProperty groupSilentServiceLogic$delegate;
    public boolean hasShowActionbar;
    public String initGroupName;
    public int initMemberCount;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onBootFinished() {
        super.onBootFinished();
        initListener();
    }

    private final GroupSilentServiceLogic getGroupSilentServiceLogic() {
        return (GroupSilentServiceLogic) this.groupSilentServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        super.performHide();
        AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIIL();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupActionBarLogic.class, "groupSilentServiceLogic", "getGroupSilentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupSilentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public void observeSilent() {
        MutableLiveData<C1711310uWc> mutableLiveData;
        LiveData liveDataLIZ;
        super.observeSilent();
        GroupSilentServiceLogic groupSilentServiceLogic = getGroupSilentServiceLogic();
        if (groupSilentServiceLogic != null && (mutableLiveData = groupSilentServiceLogic.e) != null && (liveDataLIZ = RipsLiveDataDslKt.LIZ(mutableLiveData)) != null) {
            liveDataLIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514300JzV(new ALambdaS918S0100000_34(this, 60)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        GroupSessionInfo groupSessionInfo;
        MutableLiveData<List<Long>> roleChange;
        super.onCreate();
        if (getSessionInfo() instanceof GroupSessionInfo) {
            SessionInfo sessionInfo = getSessionInfo();
            if ((sessionInfo instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo) != null && (roleChange = groupSessionInfo.getRoleChange()) != null) {
                roleChange.observe(getOwner(), new C514300JzV(new ALambdaS896S0100000_12(this, 367)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean shouldPreShow() {
        Object obj;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParams().LIZ.getConversationId());
        if (conversationLJII == null || (coreInfo = conversationLJII.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (obj = ext.get("a:s_group_create_type")) == null) {
            obj = -1;
        }
        if (!CollectionsKt___CollectionsKt.contains(GroupConfigsManager.LIZJ, obj) && !ConversationExtKt.LLIL(conversationLJII)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        GroupSilentServiceLogic groupSilentServiceLogic;
        MutableLiveData<C1711310uWc> mutableLiveData;
        C1711310uWc value;
        if (((Boolean) AcbSlientExitEnable.LIZ.getValue()).booleanValue() && (groupSilentServiceLogic = getGroupSilentServiceLogic()) != null && (mutableLiveData = groupSilentServiceLogic.e) != null && (value = mutableLiveData.getValue()) != null && value.LIZ) {
            return false;
        }
        return super.shouldShow();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initListener() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            boolean r0 = r0.isGroupChat()
            r4 = 0
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r1 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r0
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJLIIIIJ(r0)
            if (r0 != 0) goto L31
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r0
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJLIIIJILLIZJL(r0)
            if (r0 == 0) goto L7a
        L31:
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<androidx.fragment.app.FragmentActivity> r0 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r0 = r1.get(r0, r4)
            android.content.Context r0 = (android.content.Context) r0
            X.0ujT r1 = X.C1711330uWe.LIZ(r0)
            if (r1 == 0) goto L7a
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent> r0 = com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent.class
            com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent r0 = r1.LJIILJJIL(r0)
            com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent r0 = (com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent) r0
            if (r0 == 0) goto L7a
            X.0ujW r0 = r0.LJIJ()
            com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent$GroupChatLiveDatas r0 = (com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent.GroupChatLiveDatas) r0
            if (r0 == 0) goto L7a
            kotlin.Lazy r0 = r0.LIZIZ
            java.lang.Object r3 = r0.getValue()
            androidx.lifecycle.LiveData r3 = (androidx.lifecycle.LiveData) r3
            if (r3 == 0) goto L7a
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r2 = r1.get(r0, r4)
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 366(0x16e, float:5.13E-43)
            r1.<init>(r5, r0)
            X.0JzV r0 = new X.0JzV
            r0.<init>(r1)
            r3.observe(r2, r0)
        L7a:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            boolean r0 = r0.isGroupChat()
            if (r0 == 0) goto Led
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r3 = r1.LJII(r0)
            if (r3 == 0) goto Led
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r3.getCoreInfo()
            if (r0 != 0) goto Ldb
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<androidx.fragment.app.FragmentActivity> r0 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r2 = r1.get(r0, r4)
            androidx.core.app.ComponentActivity r2 = (androidx.core.app.ComponentActivity) r2
            X.0ujT r1 = X.C1711330uWe.LIZ(r2)
            if (r1 == 0) goto Ldb
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent> r0 = com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent.class
            com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent r0 = r1.LJIILJJIL(r0)
            com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent r0 = (com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent) r0
            if (r0 == 0) goto Ldb
            X.0ujW r0 = r0.LJIJ()
            com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent$GroupChatLiveDatas r0 = (com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent.GroupChatLiveDatas) r0
            if (r0 == 0) goto Ldb
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            if (r1 == 0) goto Ldb
            X.0KoS r0 = new X.0KoS
            r0.<init>()
            r5.conversationUpdateObserver = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.observe(r2, r0)
        Ldb:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r3.getCoreInfo()
            if (r0 == 0) goto Le5
            java.lang.String r4 = r0.getName()
        Le5:
            r5.initGroupName = r4
            int r0 = r3.getMemberCount()
            r5.initMemberCount = r0
        Led:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.GroupActionBarLogic.initListener():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ukT] */
    public GroupActionBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.groupSilentServiceLogic$delegate = getInjectionAware().LJI(this, GroupSilentServiceLogic.class, null);
        this.conversationObserver = new InterfaceC1710110uUg() { // from class: X.0ukT
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                String name;
                int memberCount;
                ConversationCoreInfo coreInfo;
                ConversationCoreInfo coreInfo2;
                String name2 = null;
                if (conversation != null && (coreInfo2 = conversation.getCoreInfo()) != null) {
                    name = coreInfo2.getName();
                } else {
                    name = null;
                }
                if (TextUtils.equals(name, this.a.initGroupName) && conversation != null && this.a.initMemberCount == conversation.getMemberCount()) {
                    return;
                }
                GroupActionBarLogic groupActionBarLogic = this.a;
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    name2 = coreInfo.getName();
                }
                groupActionBarLogic.initGroupName = name2;
                GroupActionBarLogic groupActionBarLogic2 = this.a;
                if (conversation != null) {
                    memberCount = conversation.getMemberCount();
                } else {
                    memberCount = 0;
                }
                groupActionBarLogic2.initMemberCount = memberCount;
                ActionBarLogic.refresh$default(this.a, new C1720070ukk(false, true, true, 9), false, true, false, 10, null);
            }
        };
    }

    @Subscribe(sticky = true)
    public final void observeGroupChange(C1719910ukU event) {
        AbstractC1754990vf4 abstractC1754990vf4;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getSessionInfo().isSameConversation(event.LIZ)) {
            if (ImFixLeakSetting.LIZ() && (abstractC1754990vf4 = this.conversationModel) != null) {
                abstractC1754990vf4.LJIIL();
            }
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(getSessionInfo().getConversationId());
            this.conversationModel = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this.conversationObserver);
            EventBus.getDefault().removeStickyEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public void showActionBar(boolean z, String changeFrom, boolean z2) {
        GroupSilentServiceLogic groupSilentServiceLogic;
        MutableLiveData<C1711310uWc> mutableLiveData;
        C1711310uWc value;
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        if (getSessionInfo().isGroupChat() && (groupSilentServiceLogic = getGroupSilentServiceLogic()) != null && (mutableLiveData = groupSilentServiceLogic.e) != null && (value = mutableLiveData.getValue()) != null && value.LIZ) {
            setState(AFLambdaS392S0000000_34.get$arr$(20));
        } else {
            super.showActionBar(z, changeFrom, z2);
        }
    }
}
