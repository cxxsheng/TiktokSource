package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1719490ujo;
import X.C1723450uqC;
import X.C1753040vbv;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupChatBusinessServiceLogic extends ChatBusinessServiceLogic {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10520m;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;
    public final FragmentActivity g;
    public final boolean h;
    public final GroupSessionInfo i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    public final ConversationInfoServiceLogic LJIILLIIL() {
        return (ConversationInfoServiceLogic) this.e.getValue(this, f10520m[1]);
    }

    public final C1719490ujo LJIIZILJ() {
        return (C1719490ujo) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f.getConversationId());
        if (conversationLJII != null) {
            C1754270vdu.LIZLLL().LJIJI(conversationLJII);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatBusinessServiceLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChatBusinessServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        f10520m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((GroupConversationQueryServiceLogic) this.d.getValue(this, f10520m[0])).LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 99));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        int size;
        int size2;
        super.onDestroy();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId = this.f.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            List list = (List) GroupMemberManager.LJIJJ().get(conversationId);
            int i = 0;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            Set setKeySet = GroupMemberManager.LJIJJ().keySet();
            if (setKeySet != null) {
                i = 0;
                for (Object obj : setKeySet) {
                    GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                    List list2 = (List) GroupMemberManager.LJIJJ().get(obj);
                    if (list2 != null) {
                        size2 = list2.size();
                    } else {
                        size2 = 0;
                    }
                    i += size2;
                }
            }
            int size3 = GroupMemberManager.LJIJJLI().size();
            C1753040vbv c1753040vbv = C1753040vbv.LIZIZ;
            int memberCount = conversationLJII.getMemberCount();
            int size4 = GroupMemberManager.LJIJJ().size();
            int size5 = GroupMemberManager.LJIJJLI().size();
            c1753040vbv.getClass();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJIL(memberCount, "member_count");
            c1849320y7D.LJIL(size, "current_group_member_size");
            c1849320y7D.LJIL(size4, "list_key_size");
            c1849320y7D.LJIL(i, "list_total_member");
            c1849320y7D.LJIL(size5, "map_key_size");
            c1849320y7D.LJIL(size3, "map_total_member");
            c1849320y7D.LJIL(i + size3, "total_member");
            c1753040vbv.LIZ("im_group_member_cache", conversationId, c1849320y7D.builder());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatBusinessServiceLogic(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = sessionInfo;
        this.g = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "halfMode");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.h = zBooleanValue;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.i = (GroupSessionInfo) sessionInfo;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 441));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 680));
    }
}
