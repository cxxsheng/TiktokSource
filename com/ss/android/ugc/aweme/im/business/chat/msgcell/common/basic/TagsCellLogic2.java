package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1703360uJn;
import X.C1704980uMP;
import X.C1748700vUv;
import X.C581680Mkt;
import X.InterfaceC1702730uIm;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class TagsCellLogic2 extends AbsCellLogic<TagsState2, TagsCellUI2> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationQuery$delegate;
    public boolean hideAvatar;
    public final C1703360uJn memberTagObserver;
    public final ReadOnlyProperty memberTagServiceLogic$delegate;
    public boolean originalShow;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        super.asyncUpdateState();
        updateUserTag();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final GroupConversationQueryServiceLogic getConversationQuery() {
        return (GroupConversationQueryServiceLogic) this.conversationQuery$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final GroupMemberTagServiceLogic getMemberTagServiceLogic() {
        return (GroupMemberTagServiceLogic) this.memberTagServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        GroupMemberTagServiceLogic memberTagServiceLogic = getMemberTagServiceLogic();
        if (memberTagServiceLogic != null) {
            C1703360uJn observer = this.memberTagObserver;
            Intrinsics.checkNotNullParameter(observer, "observer");
            memberTagServiceLogic.n.add(observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        GroupMemberTagServiceLogic memberTagServiceLogic = getMemberTagServiceLogic();
        if (memberTagServiceLogic != null) {
            C1703360uJn observer = this.memberTagObserver;
            Intrinsics.checkNotNullParameter(observer, "observer");
            memberTagServiceLogic.n.remove(observer);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TagsCellLogic2.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TagsCellLogic2.class, "memberTagServiceLogic", "getMemberTagServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupMemberTagServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final String getConversationId() {
        String conversationId;
        ThreadSessionInfo threadSessionInfo;
        if (getSessionInfo().isThreadChat()) {
            SessionInfo sessionInfo = getSessionInfo();
            if ((sessionInfo instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo) != null) {
                conversationId = threadSessionInfo.getAttachedConversationId();
            }
            String conversationId2 = getCurrentMessage().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            return conversationId2;
        }
        conversationId = getSessionInfo().getConversationId();
        if (conversationId != null) {
            return conversationId;
        }
        String conversationId22 = getCurrentMessage().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId22, "getConversationId(...)");
        return conversationId22;
    }

    public final boolean needReportShow() {
        Set<Long> set;
        Set<Long> set2;
        GroupMemberTagServiceLogic memberTagServiceLogic = getMemberTagServiceLogic();
        if (memberTagServiceLogic == null || (set = memberTagServiceLogic.r) == null || set.contains(Long.valueOf(getCurrentMessage().getSender()))) {
            return false;
        }
        GroupMemberTagServiceLogic memberTagServiceLogic2 = getMemberTagServiceLogic();
        if (memberTagServiceLogic2 != null && (set2 = memberTagServiceLogic2.r) != null) {
            set2.add(Long.valueOf(getCurrentMessage().getSender()));
        }
        return true;
    }

    public final void updateUserTag() {
        GroupMemberTagServiceLogic memberTagServiceLogic = getMemberTagServiceLogic();
        if (memberTagServiceLogic != null) {
            long sender = getCurrentMessage().getSender();
            String secSender = getCurrentMessage().getSecSender();
            Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
            memberTagServiceLogic.LJJI(sender, secSender, "TagsCellLogic2", new ALambdaS918S0100000_34(this, 564));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uJn] */
    public TagsCellLogic2(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.conversationQuery$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.memberTagServiceLogic$delegate = getInjectionAware().LJI(this, GroupMemberTagServiceLogic.class, null);
        this.memberTagObserver = new InterfaceC1702730uIm() { // from class: X.0uJn
            @Override // X.InterfaceC1702730uIm
            public final void onUpdate() {
                this.LIZ.updateUserTag();
            }
        };
    }

    public final String parseRoleTag(IMMember iMMember) {
        IMUser imUser;
        IMUser imUser2;
        if (!getSessionInfo().isGroupChat()) {
            return null;
        }
        if (iMMember != null) {
            imUser = iMMember.getImUser();
        } else {
            imUser = null;
        }
        if (!C1748700vUv.LIZ(imUser) || iMMember == null || (imUser2 = iMMember.getImUser()) == null) {
            return null;
        }
        return imUser2.getRoleTag();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        C581680Mkt stateReference;
        AvatarState avatarState;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
        boolean z = false;
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (avatarState = (AvatarState) stateReference.LIZ) != null && avatarState.getVisibility() == 0) {
            z = true;
        }
        this.hideAvatar = !z;
        setState(new ALambdaS918S0100000_34(this, 563));
    }
}
