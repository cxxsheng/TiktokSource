package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1180404cp;
import X.C1719280ujT;
import X.C1723450uqC;
import X.C398650FdM;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBindGroupPanelSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.MarkReadComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupOldComponentServiceLogic extends RipsServiceLogic {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10522m;
    public final SessionInfo c;
    public final GroupSessionInfo d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final C1719280ujT i;
    public GroupChatComponent j;
    public final ReadOnlyProperty k;
    public boolean l;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupOldComponentServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupOldComponentServiceLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupOldComponentServiceLogic.class, "avCallServiceLogic", "getAvCallServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupAVCallServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupOldComponentServiceLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GroupOldComponentServiceLogic.class, "localMessageApi", "getLocalMessageApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/happybirthday/LocalMessageApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        f10522m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        RecommendGroupInviteViewModel recommendGroupInviteViewModelLIZ;
        MarkReadComponent markReadComponent;
        super.onCreate();
        this.j = (GroupChatComponent) this.i.LJIILJJIL(GroupChatComponent.class);
        if (((Boolean) ImBindGroupPanelSetting.LIZ.getValue()).booleanValue()) {
            GroupChatComponent groupChatComponent = this.j;
            if (groupChatComponent != null) {
                Context context = (Context) getInjectionAware().get(Context.class, null);
                ReadOnlyProperty readOnlyProperty = this.h;
                KProperty<?>[] kPropertyArr = f10522m;
                GroupChatBusinessServiceLogic groupChatBusinessServiceLogic = (GroupChatBusinessServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[3]);
                ConversationInfoServiceLogic conversationInfoServiceLogic = (ConversationInfoServiceLogic) this.e.getValue(this, kPropertyArr[0]);
                ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 683);
                GroupSessionInfo groupSessionInfo = this.d;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
                GroupChatPanelApiAdapter groupChatPanelApiAdapter = groupChatComponent.h;
                groupChatPanelApiAdapter.LIZ = context;
                groupChatPanelApiAdapter.LIZJ = conversationInfoServiceLogic;
                groupChatPanelApiAdapter.LIZIZ = groupChatBusinessServiceLogic;
                groupChatPanelApiAdapter.LIZLLL = null;
                groupChatPanelApiAdapter.LJ = aLambdaS865S0100000_34;
                groupChatComponent.i = groupSessionInfo;
            }
        } else {
            GroupChatComponent groupChatComponent2 = this.j;
            if (groupChatComponent2 != null) {
                Context context2 = (Context) getInjectionAware().get(Context.class, null);
                ReadOnlyProperty readOnlyProperty2 = this.h;
                KProperty<?>[] kPropertyArr2 = f10522m;
                GroupChatBusinessServiceLogic groupChatBusinessServiceLogic2 = (GroupChatBusinessServiceLogic) readOnlyProperty2.getValue(this, kPropertyArr2[3]);
                ConversationInfoServiceLogic conversationInfoServiceLogic2 = (ConversationInfoServiceLogic) this.e.getValue(this, kPropertyArr2[0]);
                GroupAVCallServiceLogic groupAVCallServiceLogic = (GroupAVCallServiceLogic) this.g.getValue(this, kPropertyArr2[2]);
                GroupSessionInfo groupSessionInfo2 = this.d;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(groupSessionInfo2, "groupSessionInfo");
                GroupChatPanelApiAdapter groupChatPanelApiAdapter2 = groupChatComponent2.h;
                groupChatPanelApiAdapter2.LIZ = context2;
                groupChatPanelApiAdapter2.LIZJ = conversationInfoServiceLogic2;
                groupChatPanelApiAdapter2.LIZIZ = groupChatBusinessServiceLogic2;
                groupChatPanelApiAdapter2.LIZLLL = groupAVCallServiceLogic;
                groupChatPanelApiAdapter2.LJ = null;
                groupChatComponent2.i = groupSessionInfo2;
            }
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null && ConversationExtKt.LLILZIL(conversationLJII) && (recommendGroupInviteViewModelLIZ = C398650FdM.LIZ((Activity) getInjectionAware().get(Activity.class, null))) != null && (markReadComponent = (MarkReadComponent) this.i.LJIILJJIL(MarkReadComponent.class)) != null) {
            ((List) markReadComponent.h.getValue()).add(recommendGroupInviteViewModelLIZ);
        }
        ReadOnlyProperty readOnlyProperty3 = this.e;
        KProperty<?>[] kPropertyArr3 = f10522m;
        ((ConversationInfoServiceLogic) readOnlyProperty3.getValue(this, kPropertyArr3[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1180404cp(new ALambdaS918S0100000_34(this, 682)));
        ((GroupConversationQueryServiceLogic) this.f.getValue(this, kPropertyArr3[1])).LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 102));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOldComponentServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.d = (GroupSessionInfo) sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
        this.g = getInjectionAware().LJIIIZ(this, GroupAVCallServiceLogic.class, null);
        this.h = getInjectionAware().LJIIIZ(this, GroupChatBusinessServiceLogic.class, null);
        this.i = (C1719280ujT) getInjectionAware().get(C1719280ujT.class, null);
        this.k = getInjectionAware().LJIIIZ(this, LocalMessageApi.class, null);
    }
}
