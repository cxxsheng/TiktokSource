package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0FQE;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1719280ujT;
import X.C1723450uqC;
import X.C1724410urk;
import X.C1724420url;
import X.C1724430urm;
import X.C1740710vI2;
import X.C1748700vUv;
import X.C1838840xqJ;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C581680Mkt;
import X.InterfaceC1703250uJc;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagCommonModel;
import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class TagsCellLogic extends AbsCellLogic<TagsState, TagsCellUI> implements InterfaceC1703250uJc {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationQuery$delegate;
    public final C1719280ujT groupMemberTagComponent;
    public String mActiveStatusText;
    public C1724410urk mClubState;
    public C1724430urm mFansValueTag;
    public C1724420url mIdentifyState;
    public final AObjectS171S0100000_34 observer;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final GroupConversationQueryServiceLogic getConversationQuery() {
        return (GroupConversationQueryServiceLogic) this.conversationQuery$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TagsCellLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final String getConversationId() {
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, onCreate, currentMessage = ");
        sb.append(getCurrentMessage().getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
        GroupConversationQueryServiceLogic conversationQuery = getConversationQuery();
        if (conversationQuery != null) {
            conversationQuery.LJIIZILJ(getLifecycleOwner(), this.observer);
        }
    }

    @Override // X.InterfaceC1703250uJc
    public void onDataReady() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, onDataReady, currentMessage = ");
        sb.append(getCurrentMessage().getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
        getMemberThenSetState("onDataReady");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        GroupMemberTagComponent groupMemberTagComponent;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, onDestroy, currentMessage = ");
        sb.append(getCurrentMessage().getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
        GroupConversationQueryServiceLogic conversationQuery = getConversationQuery();
        if (conversationQuery != null) {
            AObjectS171S0100000_34 observer = this.observer;
            Intrinsics.checkNotNullParameter(observer, "observer");
            conversationQuery.c.removeObserver(observer);
        }
        C1719280ujT c1719280ujT = this.groupMemberTagComponent;
        if (c1719280ujT != null && (groupMemberTagComponent = (GroupMemberTagComponent) c1719280ujT.LJIILJJIL(GroupMemberTagComponent.class)) != null) {
            ((ArrayList) groupMemberTagComponent.x).remove(this);
        }
    }

    public final void logGroupFansLabelShow() {
        Member member;
        GroupMemberFansValueTagModel fansValueInfo;
        List<GroupMemberLabelStruct> fansTagsList;
        HashMap map = new HashMap();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId = getCurrentMessage().getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        long sender = getCurrentMessage().getSender();
        getCurrentMessage().getSecSender();
        IMMember iMMemberLJIILL = GroupMemberManager.LJIILL(sender, null, conversationId, "groupChatPageReport");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getCurrentMessage().getConversationId());
        if (iMMemberLJIILL != null) {
            Member member2 = iMMemberLJIILL.getMember();
            boolean z = true;
            if ((member2 == null || member2.getRole() != GroupRole.MANAGER.getValue()) && ((member = iMMemberLJIILL.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue())) {
                z = false;
            }
            if (ConversationExtKt.LIZJ(conversationLJII)) {
                map.put("to_user_id", String.valueOf(getCurrentMessage().getSender()));
                map.put("is_loyal_fans", "0");
                map.put("is_live_fans", "0");
                map.put("is_live_member", "0");
                map.put("is_shopping_member", "0");
                if (!z && (fansValueInfo = iMMemberLJIILL.getFansValueInfo()) != null && (fansTagsList = fansValueInfo.getFansTagsList()) != null) {
                    Iterator<T> it = fansTagsList.iterator();
                    while (it.hasNext()) {
                        int type = ((GroupMemberLabelStruct) it.next()).getType();
                        if (type == LabelType.HighValueFan.getValue()) {
                            map.put("is_loyal_fans", ProfileManager.VERSION);
                        } else if (type == LabelType.LiveFans.getValue()) {
                            map.put("is_live_fans", ProfileManager.VERSION);
                        } else if (type == LabelType.WebcastSubscribe.getValue()) {
                            map.put("is_live_member", ProfileManager.VERSION);
                        } else if (type == LabelType.EcomSubscribe.getValue()) {
                            map.put("is_shopping_member", ProfileManager.VERSION);
                        }
                    }
                }
                C1866710yZG.LJFF("group_fans_label_show", map);
            }
        }
    }

    private final boolean isSyncLabels(IMMember iMMember) {
        if (iMMember != null && iMMember.activeInfoValid() && iMMember.clubInfoValid() && iMMember.fansValueInfoValid()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TagsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.groupMemberTagComponent = (C1719280ujT) getInjectionAware().LIZ(C1719280ujT.class, null);
        this.conversationQuery$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.observer = new AObjectS171S0100000_34(this, 64);
    }

    public final void getMemberThenSetState(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, getMemberThenSetState from = ");
        sb.append(str);
        sb.append(", currentMessage = ");
        sb.append(getCurrentMessage().getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
        StateHelper stateHelper = StateHelper.LIZ;
        String conversationId = getConversationId();
        Message currentMessage = getCurrentMessage();
        ALambdaS159S1100000_34 aLambdaS159S1100000_34 = new ALambdaS159S1100000_34(this, str, 2);
        stateHelper.getClass();
        StateHelper.LIZLLL(conversationId, currentMessage, aLambdaS159S1100000_34);
    }

    public final String parseRoleTag(IMMember iMMember) {
        IMUser imUser;
        IMUser imUser2;
        if (!getSessionInfo().isGroupChat()) {
            return null;
        }
        if (isSelfMessage()) {
            User userLIZIZ = C0FQE.LIZIZ();
            if (!C1748700vUv.LIZ(IMUser.Companion.fromUser(userLIZIZ))) {
                return null;
            }
            return userLIZIZ.getRoleTag();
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

    private final C1724420url bindIdentityIfNot(IMMember iMMember) {
        Integer numValueOf;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        StateHelper stateHelper = StateHelper.LIZ;
        Context context = getContext();
        stateHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (iMMember == null) {
            return new C1724420url(0);
        }
        Member member = iMMember.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.MANAGER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            if (C1865790yXm.LJIILJJIL()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9");
            }
            CharSequence text = context.getText(R.string.__res_0x7f114420);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            return new C1724420url(true, text, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Integer.valueOf(R.drawable.im_bg_fans_group_manager_tag));
        }
        int value2 = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value2) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
            CharSequence text2 = context.getText(R.string.__res_0x7f1141b5);
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            return new C1724420url(true, text2, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Integer.valueOf(R.drawable.im_bg_fans_group_ower_tag));
        }
        return new C1724420url(0);
    }

    private final void showAsMember(Conversation conversation, IMMember iMMember) {
        this.mClubState = null;
        bindIdentityTagIfHas(conversation, iMMember);
        StateHelper.LIZ.getClass();
        this.mActiveStatusText = StateHelper.LJIIZILJ(conversation, iMMember);
    }

    private final void showAsONLINE(Conversation conversation, IMMember iMMember) {
        if (conversation.isMember() && conversation.getMember() != null && conversation.getMember().getRole() == GroupRole.OWNER.getValue()) {
            showAsOwner(conversation, iMMember);
        } else {
            showAsMember(conversation, iMMember);
        }
    }

    public final void parseMemberTag(Conversation conversation, IMMember iMMember) {
        if (ConversationExtKt.LJ(conversation)) {
            if (isSyncLabels(iMMember)) {
                String conversationId = getConversationId();
                boolean zIsSelfMessage = isSelfMessage();
                long sender = getCurrentMessage().getSender();
                String secSender = getCurrentMessage().getSecSender();
                Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
                getGroupMemberWithLatestTagInfo(conversationId, zIsSelfMessage, sender, secSender, conversation, iMMember);
                return;
            }
            parseMemberTagDetail(conversation, iMMember);
            return;
        }
        if (iMMember == null) {
            return;
        }
        bindIdentityTagIfHas(conversation, iMMember);
    }

    private final boolean bindIdentityTagIfHas(Conversation conversation, IMMember iMMember) {
        if (!getSessionInfo().isThreadChat() && !getSessionInfo().isThreadRoot()) {
            if (!ConversationExtKt.LLILZ(conversation) && ConversationExtKt.LLLIIIIL(conversation)) {
                this.mIdentifyState = null;
            } else if (conversation != null && ((ConversationExtKt.LJJJJIZL(conversation) > 100 || ConversationExtKt.LLILZ(conversation)) && conversation.isMember() && iMMember.getMember() != null)) {
                C1724420url c1724420urlBindIdentityIfNot = bindIdentityIfNot(iMMember);
                this.mIdentifyState = c1724420urlBindIdentityIfNot;
                if (c1724420urlBindIdentityIfNot != null && c1724420urlBindIdentityIfNot.LIZ) {
                    return true;
                }
            } else {
                this.mIdentifyState = null;
                return false;
            }
            return false;
        }
        this.mIdentifyState = null;
        return false;
    }

    private final void showAsOwner(Conversation conversation, IMMember iMMember) {
        boolean z;
        int i;
        String string;
        String iconUrl;
        Integer level;
        Integer level2;
        int iIntValue;
        GroupMemberClubTagModel clubInfo;
        StateHelper.LIZ.getClass();
        if (iMMember != null && conversation != null && (clubInfo = iMMember.getClubInfo()) != null && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation) && GroupConfigsManager.LJJI(conversation) && Intrinsics.areEqual(clubInfo.getEnable(), Boolean.TRUE) && clubInfo.getLevel() != null && ConversationExtKt.LLJJJJJIL(conversation)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GroupMemberClubTagModel clubInfo2 = iMMember.getClubInfo();
            if (clubInfo2 != null && (level2 = clubInfo2.getLevel()) != null && 1 <= (iIntValue = level2.intValue()) && iIntValue < 6) {
                i = 13;
            } else {
                i = 17;
            }
            if (clubInfo2 == null || (level = clubInfo2.getLevel()) == null || (string = level.toString()) == null) {
                string = "";
            }
            if (clubInfo2 != null) {
                iconUrl = clubInfo2.getIconUrl();
            } else {
                iconUrl = null;
            }
            this.mClubState = new C1724410urk(true, string, iconUrl, Integer.valueOf(R.drawable.im_icon_club_tag_default), Integer.valueOf(i));
            if (bindIdentityTagIfHas(conversation, iMMember)) {
                this.mActiveStatusText = null;
                return;
            } else {
                this.mActiveStatusText = StateHelper.LJIIZILJ(conversation, iMMember);
                return;
            }
        }
        this.mClubState = null;
        bindIdentityTagIfHas(conversation, iMMember);
        this.mActiveStatusText = StateHelper.LJIIZILJ(conversation, iMMember);
    }

    private final void parseMemberTagDetail(Conversation conversation, IMMember iMMember) {
        Member member;
        Object obj;
        Object obj2;
        Object obj3;
        GroupMemberLabelStruct groupMemberLabelStruct;
        GroupMemberLabelStruct groupMemberLabelStruct2;
        GroupMemberLabelStruct groupMemberLabelStruct3;
        GroupMemberLabelStruct groupMemberLabelStruct4;
        long owner;
        TagCommonModel tagCommonModelLJIJ;
        TagCommonModel tagCommonModelLJIJ2;
        TagCommonModel tagCommonModelLJIJ3;
        TagCommonModel tagCommonModelLJIJ4;
        List<GroupMemberLabelStruct> fansTagsList;
        if (conversation != null && iMMember != null) {
            if (ConversationExtKt.LIZJ(conversation)) {
                GroupMemberLabelStruct groupMemberLabelStruct5 = null;
                this.mClubState = null;
                Member member2 = iMMember.getMember();
                if ((member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) || ((member = iMMember.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue())) {
                    this.mFansValueTag = null;
                    bindIdentityTagIfHas(conversation, iMMember);
                } else {
                    this.mIdentifyState = null;
                    StateHelper.LIZ.getClass();
                    HashMap map = new HashMap();
                    GroupMemberFansValueTagModel fansValueInfo = iMMember.getFansValueInfo();
                    String str = "0";
                    if (fansValueInfo == null || (fansTagsList = fansValueInfo.getFansTagsList()) == null) {
                        obj = "0";
                        obj2 = "0";
                        obj3 = "0";
                        groupMemberLabelStruct5 = null;
                        groupMemberLabelStruct = null;
                        groupMemberLabelStruct2 = null;
                        groupMemberLabelStruct3 = null;
                        groupMemberLabelStruct4 = null;
                    } else {
                        groupMemberLabelStruct = null;
                        groupMemberLabelStruct2 = null;
                        groupMemberLabelStruct3 = null;
                        groupMemberLabelStruct4 = null;
                        obj = "0";
                        obj2 = "0";
                        obj3 = "0";
                        for (GroupMemberLabelStruct groupMemberLabelStruct6 : fansTagsList) {
                            int type = groupMemberLabelStruct6.getType();
                            if (type == LabelType.HighValueFan.getValue()) {
                                IMUser.Companion companion = IMUser.Companion;
                                String uidS = iMMember.getUidS();
                                companion.getClass();
                                if (!IMUser.Companion.LIZJ(uidS) || PlatformAbility.LIZIZ.getSettings().getCurrentUserFollowDisableIronFansStatus() != 1) {
                                    groupMemberLabelStruct5 = groupMemberLabelStruct6;
                                    str = ProfileManager.VERSION;
                                }
                            } else if (type == LabelType.LiveFans.getValue()) {
                                groupMemberLabelStruct = groupMemberLabelStruct6;
                                obj = ProfileManager.VERSION;
                            } else if (type == LabelType.PurchaseFans.getValue()) {
                                groupMemberLabelStruct2 = groupMemberLabelStruct6;
                            } else if (type == LabelType.WebcastSubscribe.getValue()) {
                                groupMemberLabelStruct3 = groupMemberLabelStruct6;
                                obj2 = ProfileManager.VERSION;
                            } else if (type == LabelType.EcomSubscribe.getValue()) {
                                groupMemberLabelStruct4 = groupMemberLabelStruct6;
                                obj3 = ProfileManager.VERSION;
                            }
                        }
                    }
                    map.put("to_user_id", String.valueOf(Long.valueOf(iMMember.getUid())));
                    map.put("is_loyal_fans", str);
                    map.put("is_live_fans", obj);
                    map.put("is_live_member", obj2);
                    map.put("is_shopping_member", obj3);
                    String conversationId = conversation.getConversationId();
                    if (conversationId == null) {
                        conversationId = "";
                    }
                    ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                    if (coreInfo != null) {
                        owner = coreInfo.getOwner();
                    } else {
                        owner = -1;
                    }
                    ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
                    if (coreInfo2 != null) {
                        coreInfo2.getSecOwner();
                    }
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    IMMember iMMemberLJI = GroupMemberManager.LJI(owner, conversationId, "getGroupOwner");
                    if (iMMemberLJI == null || iMMemberLJI.getNickName() == null) {
                        Intrinsics.checkNotNullExpressionValue(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b3d), "getString(...)");
                    }
                    TagCommonModel tagCommonModelLJIJ5 = StateHelper.LJIJ(groupMemberLabelStruct5, TagCommonModel.Type.HighFans);
                    if (groupMemberLabelStruct != null) {
                        tagCommonModelLJIJ2 = StateHelper.LJIJ(groupMemberLabelStruct, TagCommonModel.Type.NewClub);
                        tagCommonModelLJIJ = null;
                    } else {
                        if (groupMemberLabelStruct2 != null) {
                            tagCommonModelLJIJ = StateHelper.LJIJ(groupMemberLabelStruct2, TagCommonModel.Type.PurseClub);
                        } else {
                            tagCommonModelLJIJ = null;
                        }
                        tagCommonModelLJIJ2 = null;
                    }
                    if (groupMemberLabelStruct3 != null) {
                        tagCommonModelLJIJ4 = StateHelper.LJIJ(groupMemberLabelStruct3, TagCommonModel.Type.LiveSubscribe);
                        tagCommonModelLJIJ3 = null;
                    } else {
                        tagCommonModelLJIJ3 = StateHelper.LJIJ(groupMemberLabelStruct4, TagCommonModel.Type.EcomSubscribe);
                        tagCommonModelLJIJ4 = null;
                    }
                    this.mFansValueTag = new C1724430urm(tagCommonModelLJIJ, tagCommonModelLJIJ5, tagCommonModelLJIJ2, tagCommonModelLJIJ4, tagCommonModelLJIJ3);
                }
                StateHelper.LIZ.getClass();
                this.mActiveStatusText = StateHelper.LJIIZILJ(conversation, iMMember);
                return;
            }
            showAsONLINE(conversation, iMMember);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        C581680Mkt stateReference;
        AvatarState avatarState;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
        if (absCellLogic == null || (stateReference = absCellLogic.getStateReference()) == null || (avatarState = (AvatarState) stateReference.LIZ) == null || avatarState.getVisibility() != 0) {
            setState(AFLambdaS392S0000000_34.get$arr$(BalanceExecutionNormalLow.ID));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, syncUpdateEnqueued position = ");
        sb.append(i);
        sb.append(", currentMessage = ");
        sb.append(getCurrentMessage().getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
    }

    private final void getGroupMemberWithLatestTagInfo(String str, boolean z, long j, String str2, Conversation conversation, IMMember iMMember) {
        IMMember iMMemberLJIJJLI;
        GroupMemberTagComponent groupMemberTagComponent;
        C1719280ujT c1719280ujT = this.groupMemberTagComponent;
        if (c1719280ujT != null && (groupMemberTagComponent = (GroupMemberTagComponent) c1719280ujT.LJIILJJIL(GroupMemberTagComponent.class)) != null) {
            iMMemberLJIJJLI = groupMemberTagComponent.LJIJJLI(str, j, str2, iMMember);
        } else {
            iMMemberLJIJJLI = null;
        }
        parseMemberTagDetail(conversation, iMMemberLJIJJLI);
    }
}
