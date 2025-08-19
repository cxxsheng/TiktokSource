package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting;

import X.C1712920uZD;
import X.C1712980uZJ;
import X.C1716220ueX;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C522410KUa;
import X.C575770MbM;
import X.InterfaceC1702290uI4;
import X.InterfaceC1734660v8H;
import Y.AObjectS171S0100000_34;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.abtest.ABTestShowGroupGreetingMessageOnBottomBar;
import com.ss.android.ugc.aweme.im.abtest.ImActionBarErrorFix;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.situation.FastReplySituation;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupOwnerActiveGuideDaySetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class GreetingEmojiBarLogic extends PriorityLogic<C1712980uZJ> implements GreetingEmojiBarLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1716220ueX Companion;
    public int addGroupGreetEmojiType;
    public Conversation conversation;
    public final ReadOnlyProperty conversationQuery$delegate;
    public int curPanelType;
    public boolean hasClosed;
    public final Lazy messageHandle$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    public final int getCurPanelType() {
        return this.curPanelType;
    }

    public final boolean getHasClosed() {
        return this.hasClosed;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        tryShowOnCreate();
    }

    private final void fetchGroupGreetEmoji() {
        ChatRoomApiUtil.LIZIZ(new Callback() { // from class: X.0ueQ
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                List<? extends Emoji> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    this.LIZ.addGroupGreetEmoji(list, 0, 0);
                }
            }
        });
    }

    private final GroupConversationQueryServiceLogic getConversationQuery() {
        return (GroupConversationQueryServiceLogic) this.conversationQuery$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ueS
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (i == -1 && !this.a.getHasClosed()) {
                    this.a.requestToShow();
                } else {
                    this.a.requestToHide();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onBootFinished() {
        super.onBootFinished();
        if (!ImActionBarErrorFix.LIZ()) {
            tryShowOnBootFinished();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(59));
    }

    private final void dealWithGreetingEmoji() {
        int i = this.addGroupGreetEmojiType;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    fetchGroupMemberOnlineGreetEmoji();
                    return;
                }
                return;
            }
            fetchGroupOwnerActiveGuideEmoji();
            return;
        }
        fetchGroupGreetEmoji();
    }

    private final void fetchGroupMemberOnlineGreetEmoji() {
        ChatRoomApiUtil.LIZ(String.valueOf(FastReplySituation.SituationTypeUndefined.ordinal()), new Callback() { // from class: X.0ueM
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                List<Emoji> emojiList;
                GreetEmojiList greetEmojiList = (GreetEmojiList) obj;
                if (greetEmojiList != null) {
                    emojiList = greetEmojiList.getEmojiList();
                } else {
                    emojiList = null;
                }
                if (C1748690vUu.LIZIZ(emojiList)) {
                    GreetingEmojiBarLogic greetingEmojiBarLogic = this.LIZ;
                    Intrinsics.checkNotNull(emojiList);
                    greetingEmojiBarLogic.addGroupGreetEmoji(emojiList, 100203, 2);
                }
            }
        });
    }

    private final void fetchGroupOwnerActiveGuideEmoji() {
        ChatRoomApiUtil.LIZ(String.valueOf(FastReplySituation.SituationTypeGroupOwnerActiveGuide.ordinal()), new Callback() { // from class: X.0ueO
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                List<Emoji> emojiList;
                GreetEmojiList greetEmojiList = (GreetEmojiList) obj;
                if (greetEmojiList != null && (emojiList = greetEmojiList.getEmojiList()) != null && (!emojiList.isEmpty())) {
                    this.LIZ.addGroupGreetEmoji(emojiList, 100202, 1);
                }
            }
        });
    }

    private final boolean hasMessageMySelfSend() {
        if (C575770MbM.LIZ()) {
            InterfaceC1702290uI4 messageHandle = getMessageHandle();
            if (messageHandle != null) {
                return messageHandle.LIZIZ();
            }
            return false;
        }
        InterfaceC1702290uI4 messageHandle2 = getMessageHandle();
        if (messageHandle2 != null) {
            return messageHandle2.LJ();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ueX] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GreetingEmojiBarLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GreetingEmojiBarLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0ueX
        };
    }

    private final boolean shouldShowOnlineGreetEmoji() {
        boolean z;
        String toastContent;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.CHAT_PULL, this.sessionInfo.getConversationId());
        if (groupActiveInfoLJIIIZ != null) {
            Integer activeType = groupActiveInfoLJIIIZ.getActiveType();
            int value = ActiveType.GROUP_MEMBER_ACTIVE.getValue();
            if (activeType != null && activeType.intValue() == value) {
                z = true;
            } else {
                z = false;
                if (groupActiveInfoLJIIIZ == null) {
                    toastContent = null;
                }
                if (z && toastContent != null && toastContent.length() != 0) {
                    return isTimeOk();
                }
            }
            toastContent = groupActiveInfoLJIIIZ.getToastContent();
            if (z) {
                return isTimeOk();
            }
        }
        return false;
    }

    public void closeEmoji() {
        try {
            Conversation conversation = this.conversation;
            if (conversation != null) {
                ConversationExtKt.LLLII(conversation, "GreetingEmojiBarDataKey", "", false);
            }
            setState(AFLambdaS392S0000000_34.get$arr$(58));
            this.hasClosed = true;
            requestToHide();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gre2.gre4", "closeEmoji", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("GreetingEmojiBarLogic", "parse greeting message error", e);
        }
    }

    public final boolean shouldShow() {
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(this.conversation)) {
            return false;
        }
        if (showGroupGreetEmoji()) {
            this.addGroupGreetEmojiType = 0;
            return true;
        }
        if (showGroupOwnerActiveGuideEmoji()) {
            this.addGroupGreetEmojiType = 1;
            return true;
        }
        if (shouldShowOnlineGreetEmoji()) {
            this.addGroupGreetEmojiType = 2;
            return true;
        }
        if (!ImActionBarErrorFix.LIZ()) {
            return false;
        }
        return tryShowOnBootFinished();
    }

    private final boolean isTimeOk() {
        long j = C1754050vdY.LJ().LIZ.getLong("last_show_online_greet_emoji_time", 0L);
        if (!C1754050vdY.LJ().LIZ.getBoolean("can_show_online_greet_emoji", true)) {
            return false;
        }
        if (5 <= C1754050vdY.LJ().LIZ.getInt("has_close_or_ignore_times", 0)) {
            C1754050vdY.LJ().LIZ.storeBoolean("can_show_online_greet_emoji", false);
            return false;
        }
        if (j == 0 || (System.currentTimeMillis() - j > 86400000 && !C1754050vdY.LJ().LIZ.getBoolean("has_close_or_ignore_privacy_tips", false))) {
            return true;
        }
        if (C1754050vdY.LJ().LIZ.getBoolean("has_close_or_ignore_privacy_tips", false) && System.currentTimeMillis() - j > 259200000) {
            return true;
        }
        return false;
    }

    private final void logGroupOwnerActiveGuideAndRecordLastTime() {
        String str;
        String conversationId = null;
        if (this.sessionInfo.getEnterFrom() == 3) {
            ConversationExtKt.LLLFZ(this.conversation, "a:s_last_remind_group_owner_active", String.valueOf(System.currentTimeMillis()), null);
            Conversation conversation = this.conversation;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            }
            if (ConversationExtKt.LJZI(this.conversation)) {
                str = "creator_fans";
            } else {
                str = "fans";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("group_type", str);
            C1866710yZG.LJFF("click_group_owner_active_guide", c1849320y7D.builder());
            return;
        }
        ConversationExtKt.LLLFZ(this.conversation, "a:s_last_remind_group_owner_active_from_other", String.valueOf(System.currentTimeMillis()), null);
    }

    private final boolean showGroupGreetEmoji() {
        String str;
        Map<String, String> localExt;
        Member member;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        Conversation conversation = this.conversation;
        Integer numValueOf = null;
        if (conversation == null || (settingInfo = conversation.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null || (str = ext.get("a:s_awe_greet_msg")) == null) {
            Conversation conversation2 = this.conversation;
            if (conversation2 != null && (localExt = conversation2.getLocalExt()) != null) {
                str = localExt.get("a:s_awe_greet_msg");
            } else {
                str = null;
            }
        }
        Conversation conversation3 = this.conversation;
        if (conversation3 != null && conversation3.isMember()) {
            Conversation conversation4 = this.conversation;
            if (conversation4 != null && (member = conversation4.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            }
            if (showGroupGreetEmojiByMemberRole(conversation4, numValueOf) && !TextUtils.equals(str, ProfileManager.VERSION)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean showGroupOwnerActiveGuideEmoji() {
        String str;
        Map<String, String> localExt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.sessionInfo.getEnterFrom() != 3) {
            Conversation conversation = this.conversation;
            if (conversation != null && (localExt = conversation.getLocalExt()) != null) {
                str = localExt.get("a:s_last_remind_group_owner_active_from_other");
            } else {
                str = null;
            }
            long jLJ = C522410KUa.LJ(str);
            if (ConversationExtKt.LLJI(this.conversation) && jCurrentTimeMillis - jLJ > ImGroupOwnerActiveGuideDaySetting.LIZ() * 86400000) {
                return true;
            }
            return false;
        }
        return ConversationExtKt.LLJI(this.conversation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        List<Emoji> listLIZ;
        C1712980uZJ c1712980uZJ;
        C1712920uZD c1712920uZD;
        if (ImActionBarErrorFix.LIZ()) {
            C1712980uZJ c1712980uZJ2 = (C1712980uZJ) getState();
            if (c1712980uZJ2 != null && (c1712920uZD = c1712980uZJ2.b) != null) {
                listLIZ = c1712920uZD.LIZ();
            } else {
                listLIZ = null;
            }
            if ((listLIZ == null || listLIZ.isEmpty()) && (c1712980uZJ = (C1712980uZJ) getState()) != null && !c1712980uZJ.a) {
                dealWithGreetingEmoji();
                return;
            } else {
                setState(AFLambdaS392S0000000_34.get$arr$(60));
                return;
            }
        }
        setState(AFLambdaS392S0000000_34.get$arr$(61));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean tryShowOnBootFinished() {
        Conversation conversation;
        Map<String, String> localKV;
        String str;
        if (!hasMessageMySelfSend() && (conversation = this.conversation) != null && (localKV = conversation.getLocalKV()) != null && (str = localKV.get("GreetingEmojiBarDataKey")) != null) {
            try {
                if (str.length() == 0) {
                    return false;
                }
                Object objLIZJ = JsonParseUtils.LIZJ(str, C1712920uZD.class);
                Intrinsics.checkNotNullExpressionValue(objLIZJ, "parseObject(...)");
                showGreetingMessageBar((C1712920uZD) objLIZJ);
                C1712980uZJ c1712980uZJ = (C1712980uZJ) getState();
                if (c1712980uZJ == null) {
                    return false;
                }
                if (!c1712980uZJ.a) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gre2.gre4", "trsoboo1fin2", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL("GreetingEmojiBarLogic", "parse greeting message error", e);
            }
        }
        return false;
    }

    public void tryShowOnCreate() {
        requestToHide();
        if (ImActionBarErrorFix.LIZ()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
            if (conversationLJII != null) {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJJIIZ(conversationLJII)) {
                    this.conversation = conversationLJII;
                }
            } else {
                getConversationQuery().LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 25));
            }
        } else {
            getConversationQuery().LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 26));
        }
        if (shouldShow()) {
            if (ImActionBarErrorFix.LIZ()) {
                requestToShow();
            } else {
                dealWithGreetingEmoji();
            }
        }
    }

    public final void setCurPanelType(int i) {
        this.curPanelType = i;
    }

    public final void setHasClosed(boolean z) {
        this.hasClosed = z;
    }

    public void showGreetingMessageBar(C1712920uZD data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (ABTestShowGroupGreetingMessageOnBottomBar.LIZ()) {
            setState(new ALambdaS918S0100000_34(data, 225));
            observePanelChange();
            if (this.curPanelType == -1 && !this.hasClosed) {
                if (ImActionBarErrorFix.LIZ()) {
                    setState(AFLambdaS392S0000000_34.get$arr$(62));
                } else {
                    requestToShow();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GreetingEmojiBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.conversationQuery$delegate = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.curPanelType = -1;
        this.addGroupGreetEmojiType = -1;
        this.messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 250));
    }

    private final boolean showGroupGreetEmojiByMemberRole(Conversation conversation, Integer num) {
        String str;
        if (num == null) {
            return false;
        }
        num.intValue();
        GroupRole groupRole = GroupRole.OWNER;
        if (num.intValue() != groupRole.getValue()) {
            return true;
        }
        if (conversation == null) {
            return false;
        }
        if (num.intValue() != groupRole.getValue() || conversation.getMemberCount() < 3) {
            return false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJLLILLLL(conversation)) {
            return false;
        }
        Map<String, String> localKV = conversation.getLocalKV();
        if (localKV != null) {
            str = localKV.get("a:s_new_create_group_say_hello_scene");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public final void addGroupGreetEmoji(List<? extends Emoji> list, int i, int i2) {
        Map<String, String> linkedHashMap;
        ConversationModelImpl conversationModelImplLIZ;
        Map<String, String> linkedHashMap2;
        ConversationSettingInfo settingInfo;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext;
        String conversationId;
        Conversation conversation = this.conversation;
        if (conversation != null && ConversationExtKt.LLILII(conversation)) {
            if (ImActionBarErrorFix.LIZ()) {
                requestToHide();
                return;
            }
            return;
        }
        C1712920uZD c1712920uZD = new C1712920uZD();
        c1712920uZD.LIZLLL(Integer.valueOf(i));
        c1712920uZD.LIZJ(list);
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    C1754050vdY.LJ().LIZ.storeLong("last_show_online_greet_emoji_time", System.currentTimeMillis());
                    C1754050vdY.LJ().LJJLIL(true);
                    C1754050vdY.LJ().LJZI();
                    showGreetingMessageBar(c1712920uZD);
                    return;
                }
                return;
            }
            showGreetingMessageBar(c1712920uZD);
            logGroupOwnerActiveGuideAndRecordLastTime();
            return;
        }
        Conversation conversation2 = this.conversation;
        if (conversation2 == null || (linkedHashMap = conversation2.getLocalExt()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("a:s_awe_greet_msg", ProfileManager.VERSION);
        Conversation conversation3 = this.conversation;
        if (conversation3 != null) {
            conversation3.setLocalExt(linkedHashMap);
        }
        Conversation conversation4 = this.conversation;
        if (conversation4 != null && (conversationId = conversation4.getConversationId()) != null) {
            conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            if (conversationModelImplLIZ != null) {
                conversationModelImplLIZ.LJJ(linkedHashMap, null);
            }
        } else {
            conversationModelImplLIZ = null;
        }
        Conversation conversation5 = this.conversation;
        if (conversation5 == null || (settingInfo2 = conversation5.getSettingInfo()) == null || (ext = settingInfo2.getExt()) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(ext)) == null || linkedHashMap2.isEmpty()) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        linkedHashMap2.put("a:s_awe_greet_msg", ProfileManager.VERSION);
        Conversation conversation6 = this.conversation;
        if (conversation6 != null && (settingInfo = conversation6.getSettingInfo()) != null) {
            settingInfo.setExt(linkedHashMap2);
        }
        if (conversationModelImplLIZ != null) {
            conversationModelImplLIZ.LJIILLIIL(linkedHashMap2, new IRequestListener<Conversation>() { // from class: X.0Jhx
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation7) {
                }
            });
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJLJJL(this.conversation)) {
            if (ImActionBarErrorFix.LIZ()) {
                requestToHide();
                return;
            }
            return;
        }
        try {
            Conversation conversation7 = this.conversation;
            if (conversation7 != null) {
                ConversationExtKt.LLLII(conversation7, "GreetingEmojiBarDataKey", FormatExtensionKtKt.toJSONString(c1712920uZD), false);
            }
            showGreetingMessageBar(c1712920uZD);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gre2.gre4", "addGroupGreetEmoji", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
