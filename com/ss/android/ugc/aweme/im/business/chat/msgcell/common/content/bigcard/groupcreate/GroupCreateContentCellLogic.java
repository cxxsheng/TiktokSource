package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate;

import X.C0FQE;
import X.C0MKV;
import X.C0MXW;
import X.C1704980uMP;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C1749780vWf;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1839270xr0;
import X.InterfaceC1749770vWe;
import X.InterfaceC2249731Cum;
import Y.ACallableS2S2200000_13;
import Y.ACallableS421S0100000_34;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.MobParams;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1019S0100000_34;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupCreateContentCellLogic extends AbsCellLogic<GroupCreateContentState, GroupCreateContentCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1749780vWf Companion;
    public final Function3<Integer, String, View, Unit> clickListener;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty emojiWidgetApi$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public final Function1<String, Unit> mobEvent;
    public final ReadOnlyProperty panelApi$delegate;
    public final C1704980uMP<C0MKV> param;

    public final C1704980uMP<C0MKV> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MKV getSplitData() {
        return (C0MKV) this.param.LIZIZ;
    }

    public final void mobShow() {
        mob("show", null);
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final EmojiWidgetApi getEmojiWidgetApi() {
        return (EmojiWidgetApi) this.emojiWidgetApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final void logChatIntroClick() {
        ImTask.callInBackground("mob_group_create", new ACallableS421S0100000_34(this, 25));
    }

    private final void showToast() {
        C1745020vOz.LIZIZ(getContext(), R.string.__res_0x7f1149c3, 0, 12);
    }

    public final void defaultGroupGreet() {
        mobClick("greeting");
        switchInputToEmoji();
    }

    public final void logGroupInviteShowEvent() {
        ImTask.callInBackground("mob_group_create", new ACallableS421S0100000_34(this, 26));
    }

    public final void enterAnnouncementEdit() {
        if (GroupConfigsManager.LL(getConversation())) {
            showAndenterAnnouncement();
        } else {
            showToast();
        }
        mobClick("group_notice");
    }

    private final void toastOrEnterAnnouncementEdit() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJ(conversationLJII)) {
            C1838840xqJ.LIZIZ.LJFF().LIZIZ(getActivity(), getSessionInfo().getConversationId(), "", "msg_setting_card");
        } else {
            ConversationExtKt.LLJJJJ(conversationLJII, true);
        }
    }

    public final void defaultJumpToGroupShare() {
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        FragmentActivity activity = getActivity();
        Conversation conversation = getConversation();
        MobParams mobParams = new MobParams("msg_setting_card", null, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (interfaceC2249731Cum != null) {
            interfaceC2249731Cum.LJJLIL(activity, conversation, mobParams, null);
        }
        mobClick("share_group");
        IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
        if (iGroupServiceLIZLLL != null) {
            iGroupServiceLIZLLL.LJJIJIIJI(getConversation());
        }
    }

    public final void enterGroupAvatar() {
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJLIIIJL(getConversation()) && GroupConfigsManager.LIZ(getConversation())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://im/edit_group_avatar?conversation_id=");
            sb.append(getSessionInfo().getConversationId());
            C1726060uuP.LIZJ(StringBuilderCache.release(sb), "group_create_card", "smart_router");
        } else {
            showToast();
        }
        mobClick("avatar_setting");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0vWf] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupCreateContentCellLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupCreateContentCellLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupCreateContentCellLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupCreateContentCellLogic.class, "emojiWidgetApi", "getEmojiWidgetApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/EmojiWidgetApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0vWf
        };
    }

    private final void showAndenterAnnouncement() {
        ConversationCoreInfo coreInfo;
        String notice;
        String strLIZ = C0FQE.LIZ();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (notice = coreInfo.getNotice()) != null && notice.length() > 0) {
            C1838840xqJ.LIZIZ.LJFF().LJIJI(getActivity(), getSessionInfo().getConversationId(), null);
        } else {
            if (strLIZ == null) {
                return;
            }
            toastOrEnterAnnouncementEdit();
        }
    }

    private final void switchInputToEmoji() {
        if (ImInputDrawerExp.LIZ(Integer.valueOf(getSessionInfo().getChatType()))) {
            InputDrawerApi drawerApi = getDrawerApi();
            if (drawerApi != null) {
                drawerApi.switchInput(4, false, false);
            }
            PanelApi panelApi = getPanelApi();
            if (panelApi != null) {
                panelApi.switchPanel(1, "chatList change", false);
            }
            EmojiWidgetApi emojiWidgetApi = getEmojiWidgetApi();
            if (emojiWidgetApi != null) {
                emojiWidgetApi.performClick(true);
                return;
            }
            return;
        }
        InputApi inputApi = getInputApi();
        if (inputApi != null) {
            inputApi.switchInput(4, false, false);
        }
        PanelApi panelApi2 = getPanelApi();
        if (panelApi2 != null) {
            panelApi2.switchPanel(1, "chatList change", false);
        }
        InputApi inputApi2 = getInputApi();
        if (inputApi2 == null) {
            return;
        }
        inputApi2.setEmojiPanelSelected();
    }

    public final void defaultJumpToGroupIntroduce() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJLJ(conversationLJII)) {
            C1838840xqJ.LIZIZ.LJFF().LJIIIIZZ(getSessionInfo().getConversationId()).show(getActivity().getSupportFragmentManager(), "editGroupName");
        } else {
            showToast();
        }
        mobClick("chat_intro");
        logChatIntroClick();
    }

    public final void defaultJumpToInvite() {
        int role;
        mobClick("group_invite");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null || interceptInviteMemberJump(conversationLJII)) {
            return;
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(4, null);
        builderLIZ.LIZ.F = "msg_setting_card";
        Member member = conversationLJII.getMember();
        if (member != null) {
            role = member.getRole();
        } else {
            role = 0;
        }
        builderLIZ.LIZ.C = role;
        String conversationId = conversationLJII.getConversationId();
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.A = conversationId;
        enterRelationParams.D = 220;
        C1839270xr0.LIZIZ.LJIILIIL(getActivity(), enterRelationParams);
    }

    public final void defaultOpenModifyGroupNameDialog() {
        mobClick("name_setting");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null || !ConversationExtKt.LJI(getContext(), conversationLJII)) {
            return;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJJZ(conversationLJII) && GroupConfigsManager.LIZ(conversationLJII)) {
            C1838840xqJ.LIZIZ.LJFF().LJIJ(getSessionInfo().getConversationId(), "msg_setting_card").show(getActivity().getSupportFragmentManager(), "guideEditGroupName");
        } else {
            C1745020vOz.LJII(getContext(), R.string.__res_0x7f113c01, 0, 12);
        }
    }

    private final void mobClick(String str) {
        mob("click", str);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS23S0010000_13(z, 12));
    }

    public final boolean interceptInviteMemberJump(Conversation conversation) {
        if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
            return false;
        }
        if (ConversationExtKt.LLILL(conversation)) {
            InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
            FragmentActivity activity = getActivity();
            String conversationId = conversation.getConversationId();
            if (conversationId == null) {
                conversationId = "";
            }
            interfaceC1749770vWeLJFF.LJIILLIIL(activity, conversationId);
            return true;
        }
        C1745020vOz.LJII(getContext(), R.string.__res_0x7f114697, 0, 12);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCreateContentCellLogic(C1704980uMP<C0MKV> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.drawerApi$delegate = getInjectionAware().LJI(this, InputDrawerApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJI(this, PanelApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJI(this, InputApi.class, null);
        this.emojiWidgetApi$delegate = getInjectionAware().LJI(this, EmojiWidgetApi.class, null);
        this.clickListener = new ALambdaS1019S0100000_34(this, 2);
        this.mobEvent = new ALambdaS918S0100000_34(this, 565);
    }

    private final void mob(String str, String str2) {
        ImTask.callInBackground("mob_group_create", new ACallableS2S2200000_13(this, str, str2, C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId()), 0));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        setState(new ALambdaS897S0100000_13(this, 237));
    }
}
