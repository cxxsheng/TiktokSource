package com.ss.android.ugc.aweme.im.business.chat.root.strategy;

import X.AbstractC1714740uc9;
import X.C0FF8;
import X.C0FQE;
import X.C1716630ufC;
import X.C1719980ukb;
import X.C1719990ukc;
import X.C1720230ul0;
import X.C1723450uqC;
import X.C1724820usP;
import X.C1730050v0q;
import X.C1730080v0t;
import X.C1730100v0v;
import X.C1731290v2q;
import X.C1737530vCu;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1755000vf5;
import X.C1838840xqJ;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855640yHP;
import X.C1855750yHa;
import X.C192400hr;
import X.C20433714qi;
import X.C20553215Nv;
import X.C527600Kfr;
import X.C531960Kmt;
import X.C568800MCl;
import X.C576640Mcl;
import X.C581660Mkr;
import X.C775960UPf;
import X.InterfaceC1726040uuN;
import X.InterfaceC1848890y6W;
import X.InterfaceC1850430y90;
import X.InterfaceC1851520yAl;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.im.abtest.AbAcbReplyExit;
import com.ss.android.ugc.aweme.im.abtest.IMGroupFlameAbilityDefaultValueOptSettings;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIAcbATSetting;
import com.ss.android.ugc.aweme.im.abtest.ImBallGameScheduleSetting;
import com.ss.android.ugc.aweme.im.abtest.ReplyExitTimeSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.IIncentiveChatPrizeDrawManager;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIMIncentiveGroupConfig;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABImIncentiveAcbKeySetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupPFPConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyAttrKey;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.FeedLiveSpringSetting;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.MateRelationStructData;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DefaultStrategyAttrProvider extends C1730080v0t {
    public static long LIZJ;
    public static int LIZLLL = -1;
    public static String LJ = "";
    public static int LJFF;
    public static long LJI;
    public final C1730100v0v LIZIZ;

    @StrategyAttrKey("route_instruction")
    public final String getRouteInstruction() {
        return this.LIZIZ.LJIIIZ;
    }

    @StrategyAttrKey("route_instruction_from")
    public final String getRouteInstructionFrom() {
        return this.LIZIZ.LJII;
    }

    @StrategyAttrKey("route_scene")
    public final String getRouteInstructionScene() {
        return this.LIZIZ.LJIIIIZZ;
    }

    @StrategyAttrKey("from_path")
    public final String getSource() {
        return this.LIZIZ.LJI;
    }

    @StrategyAttrKey("user_action")
    public final String getUserAction() {
        return this.LIZIZ.LIZLLL;
    }

    @StrategyAttrKey("is_video_author")
    public final boolean isVideoAuthor() {
        return this.LIZIZ.LJIILL;
    }

    @StrategyAttrKey("extension_biz")
    public final Map<String, String> conversationBizExt() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            return conversation.getExt();
        }
        return null;
    }

    @StrategyAttrKey("coreinfo_conversation_type")
    public final int getConversationCoreType() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            return conversation.getConversationType();
        }
        return 0;
    }

    @StrategyAttrKey("is_assist_register")
    public final boolean getIsAssistRegiseter() {
        return PlatformAbility.LIZIZ.getAccount().LJIIL();
    }

    @StrategyAttrKey("last_msg")
    public final String getLastMsg() {
        return LIZLLL(new ALambdaS918S0100000_34(this, 687));
    }

    @StrategyAttrKey("self_is_B")
    public final boolean getSelfIsBAccount() {
        return C0FQE.LIZIZ().isNewBusinessAccount();
    }

    @StrategyAttrKey("share_panel_scene")
    public final String getSharePanelScene() {
        String str = this.LIZIZ.LJIIJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @StrategyAttrKey("user_age")
    public final Integer getUserAge() {
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            return Integer.valueOf(userLIZIZ.recommendAgeStage);
        }
        return null;
    }

    @StrategyAttrKey("group_dissolve")
    public final boolean isGroupDissolve() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || !conversation.isDissolved()) {
            return false;
        }
        return true;
    }

    @StrategyAttrKey("teen_mode")
    public final boolean isTeenMode() {
        return PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON();
    }

    @StrategyAttrKey("can_at_ai_pet")
    public final boolean canAtAIPet() {
        if (!IMPetAIAcbATSetting.LIZ()) {
            return false;
        }
        return C1719990ukc.LIZIZ.LIZIZ().LIZLLL(this.LIZIZ.LIZ);
    }

    @StrategyAttrKey("im_consecutive_chat_switch_status")
    public final boolean getConsecutiveChatSwitchIsOpen() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        return C1755000vf5.LIZIZ(conversationId);
    }

    @StrategyAttrKey("flame_achieve_day")
    public final int getContinueChatDays() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            return C20553215Nv.LIZIZ.LJIILIIL().LJFF(conversationId);
        }
        return -1;
    }

    @StrategyAttrKey("conversation_type")
    public final Integer getConversationType() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            return Integer.valueOf(conversation.getConversationType());
        }
        return null;
    }

    @StrategyAttrKey("extension_core")
    public final Map<String, String> getCoreInfoExt() {
        ConversationCoreInfo coreInfo;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            return coreInfo.getExt();
        }
        return null;
    }

    @StrategyAttrKey("flame_state")
    public final int getFlameState() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            return C20553215Nv.LIZIZ.LJIILIIL().LIZIZ(conversationId);
        }
        return StreakState.LIGHT_DOWN.getState();
    }

    @StrategyAttrKey("group_member_count")
    public final Integer getGroupMemberCount() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            return Integer.valueOf(conversation.getMemberCount());
        }
        return null;
    }

    @StrategyAttrKey("extension_group_owner_ab_params")
    public final Map<String, String> getGroupOwnerABParams() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        return C531960Kmt.LIZ.LIZ(conversationId);
    }

    @StrategyAttrKey("group_robot_count")
    public final int getGroupRobotCount() {
        Conversation conversation;
        List<ChatBot> chatBots;
        Conversation conversation2 = this.LIZIZ.LIZ;
        if (conversation2 == null || !conversation2.isGroupChat() || (conversation = this.LIZIZ.LIZ) == null || (chatBots = conversation.getChatBots()) == null) {
            return 0;
        }
        return chatBots.size();
    }

    @StrategyAttrKey("has_pet_elf")
    public final boolean getHasPetElf() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            return C20553215Nv.LIZIZ.LJIILIIL().LIZLLL(conversationId);
        }
        return false;
    }

    @StrategyAttrKey("last_msg_time")
    public final long getLastMsgTime() {
        long lastMessageCreateTime;
        long serverTimeMillis = TimeUtils.getServerTimeMillis();
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            lastMessageCreateTime = conversation.getLastMessageCreateTime();
        } else {
            lastMessageCreateTime = 0;
        }
        return (serverTimeMillis - lastMessageCreateTime) / 1000;
    }

    @StrategyAttrKey("other_is_B")
    public final boolean getOtherIsBAccount() {
        IMUser iMUserLJIJJ;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            iMUserLJIJJ = ConversationExtKt.LJIJJ(conversation, "StrategyAttrProvider-getOtherIsBAccount-1");
        } else {
            iMUserLJIJJ = null;
        }
        if (iMUserLJIJJ == null || !iMUserLJIJJ.isNewBusinessAccount()) {
            return false;
        }
        return true;
    }

    @StrategyAttrKey("im_panel_state")
    public final Integer getPanelState() {
        SessionInfo sessionInfo;
        C1730100v0v c1730100v0v = this.LIZIZ;
        if (c1730100v0v != null && (sessionInfo = c1730100v0v.LJIIJJI) != null && sessionInfo.getLoadingByHalfScreen()) {
            return 1;
        }
        return 0;
    }

    @StrategyAttrKey("pet_space_status")
    public final String getPetSpaceStatus() {
        String conversationId;
        String strLIZ;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null || (strLIZ = C20553215Nv.LIZIZ.LJIILIIL().LIZ(conversationId)) == null) {
            return "";
        }
        return strLIZ;
    }

    @StrategyAttrKey("recommend_group_status")
    public final int getRecommendGroupStatus() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && ConversationExtKt.LLILZIL(conversation)) {
            return 1;
        }
        Conversation conversation2 = this.LIZIZ.LIZ;
        if (conversation2 != null && ConversationExtKt.LLIZLLLIL(conversation2)) {
            return 2;
        }
        return 0;
    }

    @StrategyAttrKey("flame_level")
    public final String getStreakLevel() {
        String conversationId;
        String strLIZJ;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null || (strLIZJ = C20553215Nv.LIZIZ.LJIILIIL().LIZJ(conversationId)) == null) {
            return "";
        }
        return strLIZJ;
    }

    @StrategyAttrKey("mutual_follow_intimacy")
    public final Integer getTopK() {
        Lazy lazy = TopKFriendsManager.LIZ;
        int iLIZJ = TopKFriendsManager.LIZJ(this.LIZIZ.LIZ());
        if (iLIZJ < 0) {
            return null;
        }
        return Integer.valueOf(iLIZJ);
    }

    @StrategyAttrKey("has_avatar_emoj")
    public final boolean hasCloneXEmoji() {
        if (ImCloneXEmojiExperiment.LIZ()) {
            InterfaceC1850430y90 profile = PlatformAbility.LIZIZ.getProfile();
            User userLIZIZ = C0FQE.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(userLIZIZ, "getCurrentUser(...)");
            if (!profile.LJJIJLIJ(userLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @StrategyAttrKey("chat_with_yourself")
    public final boolean isChatWithSelf() {
        String conversationId;
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (C568800MCl.LJII(String.valueOf(C1754620veT.LJ(conversationId)))) {
            return true;
        }
        return false;
    }

    @StrategyAttrKey("group_ban")
    public final boolean isGroupBan() {
        String conversationId;
        InterfaceC1848890y6W interfaceC1848890y6WLIZJ = C1838840xqJ.LIZIZ.LIZJ();
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        return interfaceC1848890y6WLIZJ.LJIIL(conversationId);
    }

    @StrategyAttrKey("is_minor_age")
    public final boolean isMinorAge() {
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        Intrinsics.checkNotNullParameter(curUser, "<this>");
        if (1 == curUser.getAgeStage()) {
            return true;
        }
        return false;
    }

    @StrategyAttrKey("hide_pet_elf_widget")
    public final boolean isPetElfOrSpaceWidgetHide() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            return C20553215Nv.LIZIZ.LJIJJLI().LJIIJJI(conversation);
        }
        return false;
    }

    @StrategyAttrKey("incentive_chat_acb_template")
    public final String getAcbTemplateKey() {
        SessionInfo sessionInfo;
        C1855180yGf c1855180yGfLJIIJ;
        String strLIZ;
        Lazy lazy = ABImIncentiveAcbKeySetting.LIZ;
        if (!((Boolean) ABImIncentiveAcbKeySetting.LIZ.getValue()).booleanValue() || (sessionInfo = this.LIZIZ.LJIIJJI) == null || !sessionInfo.isSingleChat() || (c1855180yGfLJIIJ = C1855070yGU.LIZIZ.storage().LJIIJ(false)) == null || (strLIZ = c1855180yGfLJIIJ.LIZ()) == null || !C1748690vUu.LIZ(strLIZ)) {
            return "default";
        }
        return strLIZ;
    }

    @StrategyAttrKey("conversation_contains_ai_double")
    public final List<String> getConversationContainsAiDouble() {
        List<ChatBot> chatBots;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = chatBots.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((ChatBot) it.next()).getUid()));
            }
            return arrayList;
        }
        return null;
    }

    @StrategyAttrKey("from_user_role")
    public final List<Double> getCurrentUserRoleIds() {
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        List<Long> roleIds = userLIZIZ.getRoleIds();
        if (roleIds != null) {
            Iterator<T> it = roleIds.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Long) it.next()).longValue()));
            }
        }
        return arrayList;
    }

    @StrategyAttrKey("date_time")
    public final long getDateTime() {
        long jLongValue;
        FeedLiveSpringSetting.INSTANCE.getClass();
        if ((((Number) FeedLiveSpringSetting.LIZ.getValue()).intValue() & 4) > 0) {
            return PlatformAbility.LIZIZ.getSpecAct().getServerTime();
        }
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        return (System.currentTimeMillis() + jLongValue) / 1000;
    }

    @StrategyAttrKey("day_time")
    public final int getDayTime() {
        long dateTime = getDateTime();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(dateTime * 1000);
        return (calendar.get(11) * 60 * 60) + (calendar.get(12) * 60) + calendar.get(13);
    }

    @StrategyAttrKey("ecom_im_custom_bar_switch")
    public final Boolean getEcomAcbSwitchStatus() {
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        boolean z = false;
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            z = true;
        }
        if (!z) {
            return null;
        }
        SessionInfo sessionInfo2 = this.LIZIZ.LJIIJJI;
        Intrinsics.checkNotNull(sessionInfo2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        IMUser fromUser = ((SingleSessionInfo) sessionInfo2).getFromUser();
        if (fromUser == null) {
            return null;
        }
        return Boolean.valueOf(fromUser.getEcomCustomBarSwitch());
    }

    @StrategyAttrKey("group_chat_type")
    public final String getGroupChatType() {
        C1730100v0v c1730100v0v = this.LIZIZ;
        Conversation conversation = c1730100v0v.LIZ;
        SessionInfo sessionInfo = c1730100v0v.LJIIJJI;
        if ((conversation != null && conversation.isSingleChat()) || (sessionInfo != null && sessionInfo.isSingleChat())) {
            return "-100";
        }
        if (conversation != null && conversation.isGroupChat()) {
            String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversation);
            if (strLJJIJIIJIL != null) {
                return strLJJIJIIJIL;
            }
            return "0";
        }
        return null;
    }

    @StrategyAttrKey("group_flame_ability")
    public final boolean getGroupFlameAbility() {
        Map<String, String> localKV;
        String str;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (localKV = conversation.getLocalKV()) != null && (str = localKV.get("im_group_flame_ability")) != null) {
            return Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        Lazy lazy = IMGroupFlameAbilityDefaultValueOptSettings.LIZ;
        if (((Boolean) IMGroupFlameAbilityDefaultValueOptSettings.LIZ.getValue()).booleanValue()) {
            return ConversationExtKt.LLJJ(conversation);
        }
        return false;
    }

    @StrategyAttrKey("group_role")
    public final Integer getGroupRole() {
        Conversation conversation;
        Member member;
        Conversation conversation2 = this.LIZIZ.LIZ;
        boolean z = false;
        if (conversation2 != null && conversation2.isGroupChat()) {
            z = true;
        }
        if (!z || (conversation = this.LIZIZ.LIZ) == null || (member = conversation.getMember()) == null) {
            return null;
        }
        return Integer.valueOf(member.getRole());
    }

    @StrategyAttrKey("im_schema_key")
    public final String getImSchemaKey() {
        Uri uri = this.LIZIZ.LJIILJJIL;
        if (uri == null) {
            return "";
        }
        String queryParameter = uri.getQueryParameter("channel");
        String queryParameter2 = uri.getQueryParameter("bundle");
        String queryParameter3 = uri.getQueryParameter("need_page_config_scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(queryParameter);
        sb.append('|');
        sb.append(queryParameter2);
        sb.append('|');
        sb.append(queryParameter3);
        return StringBuilderCache.release(sb);
    }

    @StrategyAttrKey("is_high_confidence_relation")
    public final boolean getIsHighConfidenceRelation() {
        IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
        String uid = null;
        if (iMUserLJIILJJIL == null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "DefaultDecisionDataProvider-getIsHighConfidenceRelation";
            iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        }
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        if (iMUserLJIILJJIL != null) {
            uid = iMUserLJIILJJIL.getUid();
        }
        return friends.LJJJI(uid);
    }

    @StrategyAttrKey("recv_avatar_emoji")
    public final String getLastCloneXEmoji() {
        Message lastMessage;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || (lastMessage = conversation.getLastMessage()) == null || lastMessage.isSelf()) {
            return null;
        }
        return LIZLLL(AFLambdaS365S0000000_12.get$arr$(358));
    }

    @StrategyAttrKey("last_msg_once")
    public final String getLastOnceMsg() {
        Message lastMessage;
        Pair pairLIZ;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || (lastMessage = conversation.getLastMessage()) == null) {
            return null;
        }
        long index = lastMessage.getIndex();
        String conversationId = lastMessage.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (index != C1719980ukb.LIZLLL(conversationId).LJI || !C1720230ul0.LIZ(lastMessage, this.LIZIZ.LJIIJJI) || (pairLIZ = C1724820usP.LIZ(lastMessage, null)) == null) {
            return null;
        }
        return (String) pairLIZ.getFirst();
    }

    @StrategyAttrKey("recv_text_msg")
    public final String getLastText() {
        Message lastMessage;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || (lastMessage = conversation.getLastMessage()) == null || lastMessage.isSelf()) {
            return null;
        }
        return LIZLLL(AFLambdaS365S0000000_12.get$arr$(359));
    }

    @StrategyAttrKey("mate_status")
    public final int getMateStatus() {
        IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
        if (iMUserLJIILJJIL == null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "DefaultDecisionDataProvider-getMateStatus";
            iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            if (iMUserLJIILJJIL == null) {
                return 0;
            }
        }
        MateRelationStructData mateRelation = iMUserLJIILJJIL.getMateRelation();
        if (mateRelation != null) {
            return PlatformAbility.LIZIZ.getFriends().LJJJ(mateRelation);
        }
        return 0;
    }

    @StrategyAttrKey("mf_relation_category")
    public final int getMyFriendRelationCategory() {
        if (!C192400hr.LIZ) {
            return 0;
        }
        IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
        String uid = null;
        if (iMUserLJIILJJIL == null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "DefaultDecisionDataProvider-getIsHighConfidenceRelation";
            iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        }
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        if (iMUserLJIILJJIL != null) {
            uid = iMUserLJIILJJIL.getUid();
        }
        return friends.LJJIIJ(uid);
    }

    @StrategyAttrKey("pet_elf_self_invite_state")
    public final boolean getPetElfSelfInviteState() {
        String conversationId;
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        List<String> listLJI = interfaceC1726040uuNLJIJJLI.LJI(conversationId);
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        if (listLJI == null || !CollectionsKt___CollectionsKt.contains(listLJI, uid)) {
            return false;
        }
        return true;
    }

    @StrategyAttrKey("incentive_private_chat_draw_prize_status")
    public final int getPrivateIncentiveChatPrizeDrawStatus() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            int value = C1855070yGU.LIZIZ.LIZLLL().LIZIZ().getValue();
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", drawStatus: ");
            sb.append(value);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return value;
        }
        return 0;
    }

    @StrategyAttrKey("schema_sub_scene")
    public final String getSchemaSubScene() {
        IMLog iMLog = IMLog.LIZ;
        Uri uri = this.LIZIZ.LJIILJJIL;
        if (uri == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh IMDynamicRoute getSchemaSubScene start ");
        sb.append(uri.getQueryParameter("schema_sub_scene"));
        sb.append("   ");
        sb.append(uri);
        IMLog.LIZ(StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("schema_sub_scene");
        if (queryParameter == null) {
            return "";
        }
        return queryParameter;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    @com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyAttrKey("single_follow_status")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer getSingleFollowStatus() {
        /*
            r4 = this;
            X.0v0v r0 = r4.LIZIZ
            com.bytedance.im.core.model.Conversation r0 = r0.LIZ
            if (r0 == 0) goto L11
            boolean r1 = r0.isGroupChat()
            r0 = 1
            if (r1 != r0) goto L11
        Ld:
            r3 = 0
            if (r0 == 0) goto L13
            return r3
        L11:
            r0 = 0
            goto Ld
        L13:
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            X.0v0v r0 = r4.LIZIZ
            java.lang.String r1 = r0.LIZ()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE_DB
            r2.LIZIZ(r0)
            java.lang.String r1 = "DefaultDecisionDataProvider-getSingleFollowStatus"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r0, r3)
            if (r0 == 0) goto L3b
            int r0 = r0.getFollowStatus()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider.getSingleFollowStatus():java.lang.Integer");
    }

    @StrategyAttrKey("social_relation_sub_type")
    public final int getSocialRelationSubType() {
        IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
        if (iMUserLJIILJJIL == null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "DefaultDecisionDataProvider-getSingleFollowStatus";
            iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            if (iMUserLJIILJJIL == null) {
                return 0;
            }
        }
        return iMUserLJIILJJIL.getSocialRelationSubType();
    }

    @StrategyAttrKey("streak_incubation_state")
    public final int getStreakIncubationState() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            return 0;
        }
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        int iLIZIZ = c20553215Nv.LJIILIIL().LIZIZ(conversationId);
        List<String> listLJIIZILJ = c20553215Nv.LJIIZILJ(conversationId);
        if (c20553215Nv.LJIILJJIL(conversationId)) {
            return 2;
        }
        if (iLIZIZ != StreakState.LIGHT_DOWN.getState()) {
            return 3;
        }
        if (listLJIIZILJ == null || !C1748690vUu.LIZIZ(listLJIIZILJ)) {
            return 0;
        }
        return 1;
    }

    @StrategyAttrKey("streak_self_invite_state")
    public final boolean getStreakSelfInviteState() {
        String conversationId;
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        List<String> listLJIIZILJ = c20553215Nv.LJIIZILJ(conversationId);
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        if (listLJIIZILJ == null || !CollectionsKt___CollectionsKt.contains(listLJIIZILJ, uid)) {
            return false;
        }
        return true;
    }

    @StrategyAttrKey("vip_space_status")
    public final boolean getVipSpaceStatus() {
        String conversationId;
        Map<String, String> localKV;
        Conversation conversation = this.LIZIZ.LIZ;
        String str = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && (localKV = conversationLJII.getLocalKV()) != null) {
            str = localKV.get("vip_space_status");
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, str);
    }

    @StrategyAttrKey("have_friends_birthday")
    public final Boolean hasFriendsBirthDay() {
        C1730100v0v c1730100v0v = this.LIZIZ;
        Boolean bool = c1730100v0v.LJ;
        if (bool != null) {
            return bool;
        }
        IMUser iMUserLJIILJJIL = c1730100v0v.LIZIZ;
        if (iMUserLJIILJJIL == null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "DefaultDecisionDataProvider-getSingleFollowStatus";
            iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            if (iMUserLJIILJJIL == null) {
                return Boolean.FALSE;
            }
        }
        return Boolean.valueOf(iMUserLJIILJJIL.isEnableWish());
    }

    @StrategyAttrKey("has_group_name")
    public final Boolean hasGroupName() {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        String name;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_name_operator")) != null && !Intrinsics.areEqual(str, "0")) {
            ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
            if (coreInfo2 == null || (name = coreInfo2.getName()) == null) {
                return null;
            }
            return Boolean.valueOf(C1748690vUu.LIZ(name));
        }
        return Boolean.FALSE;
    }

    @StrategyAttrKey("has_send_msg_today")
    public final boolean hasSendMsgToday() {
        String conversationId;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            long jLIZ = C1737530vCu.LIZ();
            IMKevaConfig.Companion.getClass();
            return DateUtils.LJI(jLIZ, C1750190vXK.LIZ().getMyLastSendMessageTimeS(conversationId) * 1000);
        }
        return false;
    }

    @StrategyAttrKey("has_remark")
    public final boolean hasSetRemarkName() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo == null || !sessionInfo.isSingleChat()) {
            return false;
        }
        SessionInfo sessionInfo2 = this.LIZIZ.LJIIJJI;
        if (!(sessionInfo2 instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo2) == null || (fromUser = singleSessionInfo.getFromUser()) == null) {
            return false;
        }
        return StringExtKt.isNotNullOrEmpty(UExKt.LIZJ(fromUser));
    }

    @StrategyAttrKey("recv_location_exchange")
    public final boolean hasUnReplyLocationMsg() {
        Message messageLIZJ = LIZJ(((C775960UPf) ReplyExitTimeSettings.LIZIZ.getValue()).LIZ() * 1000);
        if (messageLIZJ != null && ABIMExchangeLocationSetting.LIZ() && LJ(messageLIZJ)) {
            return true;
        }
        return false;
    }

    @StrategyAttrKey("recv_picture_exchange")
    public final boolean hasUnReplyMsg() {
        Message messageLIZJ = LIZJ(((C775960UPf) ReplyExitTimeSettings.LIZIZ.getValue()).LIZJ() * 1000);
        if (messageLIZJ != null) {
            if (!ABIMExchangeLocationSetting.LIZ() || !LJ(messageLIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @StrategyAttrKey("voip_audio_switch")
    public final boolean isAudioSwitch() throws NumberFormatException {
        Long lValueOf;
        IIMXRtcProxy xrtcProxy;
        long j;
        Conversation conversation;
        C1730100v0v c1730100v0v = this.LIZIZ;
        String singleChatFromUserId = null;
        if (c1730100v0v != null && (conversation = c1730100v0v.LIZ) != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            lValueOf = null;
        }
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            if (singleChatFromUserId != null) {
                j = Long.parseLong(singleChatFromUserId);
            } else {
                j = -1;
            }
            return xrtcProxy.LJJIJIL(j, lValueOf);
        }
        return true;
    }

    @StrategyAttrKey("familiar_mod")
    public final Integer isStranger() {
        SessionInfo sessionInfo;
        Conversation conversation = this.LIZIZ.LIZ;
        int i = 0;
        if ((conversation != null && ConversationExtKt.LLJJIJI(conversation)) || ((sessionInfo = this.LIZIZ.LJIIJJI) != null && sessionInfo.isStrangerChat())) {
            i = 1;
        }
        return Integer.valueOf(i ^ 1);
    }

    @StrategyAttrKey("voip_video_switch")
    public final boolean isVideoSwitch() throws NumberFormatException {
        Long lValueOf;
        IIMXRtcProxy xrtcProxy;
        long j;
        Conversation conversation;
        C1730100v0v c1730100v0v = this.LIZIZ;
        String singleChatFromUserId = null;
        if (c1730100v0v != null && (conversation = c1730100v0v.LIZ) != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            lValueOf = null;
        }
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            if (singleChatFromUserId != null) {
                j = Long.parseLong(singleChatFromUserId);
            } else {
                j = -1;
            }
            return xrtcProxy.LJIJ(j, lValueOf, "");
        }
        return true;
    }

    @StrategyAttrKey("group_owner_role")
    public final List<Double> getGroupOwnerRoleIds() {
        IMUser value;
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            SessionInfo sessionInfo2 = this.LIZIZ.LJIIJJI;
            Intrinsics.checkNotNull(sessionInfo2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
            MutableLiveData<IMUser> groupOwner = ((GroupSessionInfo) sessionInfo2).getGroupOwner();
            if (groupOwner != null && (value = groupOwner.getValue()) != null) {
                ArrayList arrayList = new ArrayList();
                List<Long> roleIds = value.getRoleIds();
                if (roleIds != null) {
                    Iterator<T> it = roleIds.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Double.valueOf(((Number) it.next()).longValue()));
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @StrategyAttrKey("online_status")
    public final Integer getOnlineStatus() {
        String conversationId;
        boolean z;
        C1730100v0v c1730100v0v = this.LIZIZ;
        Boolean boolValueOf = c1730100v0v.LJFF;
        if (boolValueOf == null) {
            Conversation conversation = c1730100v0v.LIZ;
            if (conversation != null && conversation.isGroupChat()) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SESSION_PULL;
                Conversation conversation2 = this.LIZIZ.LIZ;
                if (conversation2 != null) {
                    conversationId = conversation2.getConversationId();
                } else {
                    conversationId = null;
                }
                GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(userActiveFetchScene, conversationId);
                if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline() && C1748690vUu.LIZ(groupActiveInfoLJIIIZ.getToastContent())) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                String strLIZ = this.LIZIZ.LIZ();
                if (strLIZ != null) {
                    boolValueOf = Boolean.valueOf(UserActiveStatusManager.LJIILJJIL(strLIZ).getFirst().booleanValue());
                } else {
                    boolValueOf = null;
                }
            }
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return 1;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return null;
        }
        return 0;
    }

    @StrategyAttrKey("pet_elf_incubation_state")
    public final int getPetElfIncubationState() {
        String conversationId;
        String conversationId2;
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = c20553215Nv.LJIJJLI();
        Conversation conversation = this.LIZIZ.LIZ;
        String conversationId3 = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        boolean zLIZIZ = interfaceC1726040uuNLJIJJLI.LIZIZ(conversationId);
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI2 = c20553215Nv.LJIJJLI();
        Conversation conversation2 = this.LIZIZ.LIZ;
        if (conversation2 != null) {
            conversationId2 = conversation2.getConversationId();
        } else {
            conversationId2 = null;
        }
        boolean zLIZ = interfaceC1726040uuNLJIJJLI2.LIZ(conversationId2);
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI3 = c20553215Nv.LJIJJLI();
        Conversation conversation3 = this.LIZIZ.LIZ;
        if (conversation3 != null) {
            conversationId3 = conversation3.getConversationId();
        }
        List<String> listLJI = interfaceC1726040uuNLJIJJLI3.LJI(conversationId3);
        if (zLIZIZ) {
            if (!zLIZ) {
                return 3;
            }
            return 2;
        }
        if (!zLIZ) {
            if (listLJI != null && C1748690vUu.LIZIZ(listLJI)) {
                return 1;
            }
            return 0;
        }
        return 2;
    }

    @StrategyAttrKey("incentive_private_chat_has_ticket")
    public final int getPrivateIncentiveChatTicketState() {
        String conversationId;
        String uid;
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
            if (iMUserLJIILJJIL == null) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "DefaultDecisionDataProvider-getPrivateIncentiveChatBoatOnState";
                iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            }
            IIncentiveChatPrizeDrawManager iIncentiveChatPrizeDrawManagerLIZLLL = C1855070yGU.LIZIZ.LIZLLL();
            if (iMUserLJIILJJIL != null) {
                uid = iMUserLJIILJJIL.getUid();
            } else {
                uid = null;
            }
            int i = ObjectExtKt.toInt(iIncentiveChatPrizeDrawManagerLIZLLL.LIZ(uid));
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", hasTicket: ");
            sb.append(i);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return i;
        }
        return 0;
    }

    @StrategyAttrKey("to_user_role")
    public final List<Double> getRoleIds() {
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            SessionInfo sessionInfo2 = this.LIZIZ.LJIIJJI;
            Intrinsics.checkNotNull(sessionInfo2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
            IMUser fromUser = ((SingleSessionInfo) sessionInfo2).getFromUser();
            if (fromUser == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            List<Long> roleIds = fromUser.getRoleIds();
            if (roleIds != null) {
                Iterator<T> it = roleIds.iterator();
                while (it.hasNext()) {
                    arrayList.add(Double.valueOf(((Number) it.next()).longValue()));
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @StrategyAttrKey("recent_msg")
    public final String hasLatestXMsgMatch() {
        String conversationId;
        int chatRoomId;
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
            chatRoomId = sessionInfo.getChatRoomId();
        } else {
            conversationId = null;
            chatRoomId = -1;
        }
        AbstractC1714740uc9 abstractC1714740uc9LJ = ImPreloadHelper.LJ(chatRoomId, 0L, conversationId);
        if (abstractC1714740uc9LJ == null) {
            return null;
        }
        int iLIZ = ImStoryChangeSetting.LIZ();
        List<Message> checkMsgList = abstractC1714740uc9LJ.LIZLLL();
        int i = 0;
        if (checkMsgList != null && !checkMsgList.isEmpty()) {
            Intrinsics.checkNotNullParameter(checkMsgList, "checkMsgList");
            for (Object obj : checkMsgList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Message message = (Message) obj;
                if (i > iLIZ - 1) {
                    return null;
                }
                if (C1716630ufC.LIZIZ(message, "")) {
                    return "recent_receive_answer_for_answer";
                }
                i = i2;
            }
            return null;
        }
        String conversationId2 = abstractC1714740uc9LJ.LIZIZ();
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        C1716630ufC.LIZ(conversationId2).LIZ = true;
        return null;
    }

    @StrategyAttrKey("during_world_cup")
    public final boolean hasWatchBallMatch() {
        if (!ImBallGameScheduleSetting.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WatchBallMatch ballGameInPlay = ");
            sb.append(ImBallGameScheduleSetting.LIZ());
            IMLog.i(StringBuilderCache.release(sb));
            return false;
        }
        if (!ConversationExtKt.LJLLL(this.LIZIZ.LIZ) && !C1754050vdY.LJ().LJJL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("WatchBallMatch watchBallMatchEnable = ");
            sb2.append(C1754050vdY.LJ().LJJL());
            IMLog.i(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("WatchBallMatch hasWatchBallMatchCard() = ");
            sb3.append(ConversationExtKt.LJLLL(this.LIZIZ.LIZ));
            IMLog.i(StringBuilderCache.release(sb3));
            return false;
        }
        return true;
    }

    @StrategyAttrKey("newly_mutual_follow")
    public final Boolean isNewFollow() {
        Conversation conversation = this.LIZIZ.LIZ;
        if (conversation == null) {
            return Boolean.FALSE;
        }
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage == null) {
            return Boolean.FALSE;
        }
        boolean z = false;
        if (lastMessage.getMsgType() == 15 || Intrinsics.areEqual(lastMessage.getExt().get("a:follow_hello_msg"), ProfileManager.VERSION)) {
            IMLog iMLog = IMLog.LIZ;
        } else {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(lastMessage);
            if (baseContentLIZ != null && baseContentLIZ.getType() == 701) {
            }
            return Boolean.valueOf(z);
        }
        if (C1720230ul0.LIZ(lastMessage, this.LIZIZ.LJIIJJI)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @StrategyAttrKey("read_status")
    public final Integer getReadStatus() {
        String conversationId;
        SessionInfo sessionInfo;
        int iHashCode;
        String conversationId2;
        Integer numValueOf = null;
        if (LIZLLL == 0) {
            String str = LJ;
            Conversation conversation = this.LIZIZ.LIZ;
            if (conversation != null) {
                conversationId2 = conversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            if (Intrinsics.areEqual(str, conversationId2)) {
                if (Math.abs(LIZJ - System.currentTimeMillis()) < 1500) {
                    return Integer.valueOf(LIZLLL);
                }
                LIZLLL = -1;
            }
        }
        SessionInfo sessionInfo2 = this.LIZIZ.LJIIJJI;
        int i = 0;
        if (sessionInfo2 == null || sessionInfo2.getEnterFrom() != 13 || ((sessionInfo = this.LIZIZ.LJIIJJI) != null && sessionInfo.hashCode() == LJFF)) {
            Conversation conversation2 = this.LIZIZ.LIZ;
            if (conversation2 != null) {
                if (conversation2.getUnreadCount() <= 0) {
                    i = 1;
                }
                numValueOf = Integer.valueOf(i);
            }
            return numValueOf;
        }
        SessionInfo sessionInfo3 = this.LIZIZ.LJIIJJI;
        if (sessionInfo3 != null) {
            iHashCode = sessionInfo3.hashCode();
        } else {
            iHashCode = 0;
        }
        LJFF = iHashCode;
        IMLog.i("from system push,unread");
        numValueOf = 0;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            LIZLLL = numValueOf.intValue();
            LIZJ = System.currentTimeMillis();
            Conversation conversation3 = this.LIZIZ.LIZ;
            if (conversation3 == null || (conversationId = conversation3.getConversationId()) == null) {
                conversationId = "";
            }
            LJ = conversationId;
        }
        return numValueOf;
    }

    @StrategyAttrKey("has_picture_exchange_invite")
    public final Boolean hasInfiniteUnReplyMsg() {
        String conversationId;
        int chatRoomId;
        String string;
        IMUser singleChatFromUser;
        SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
        if (ImStoryChangeShowExperiment.LIZ(null, 3) && ((sessionInfo != null && sessionInfo.isSingleChat() && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2) || C581660Mkr.LIZIZ(sessionInfo))) {
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
                chatRoomId = sessionInfo.getChatRoomId();
            } else {
                conversationId = null;
                chatRoomId = -1;
            }
            AbstractC1714740uc9 abstractC1714740uc9LJ = ImPreloadHelper.LJ(chatRoomId, 0L, conversationId);
            if (abstractC1714740uc9LJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("messageModel = null, ");
                if (sessionInfo != null) {
                    string = sessionInfo.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                PictureSwitchManager.j = null;
                return Boolean.FALSE;
            }
            List<Message> listLIZLLL = abstractC1714740uc9LJ.LIZLLL();
            if (listLIZLLL.size() > ImStoryChangeSetting.LIZ()) {
                listLIZLLL.subList(0, ImStoryChangeSetting.LIZ());
            }
            if (listLIZLLL.isEmpty()) {
                PictureSwitchManager.k = true;
                IMLog.i("setActionBarRefreshFlags true");
            }
        }
        PictureSwitchManager.j = null;
        return Boolean.FALSE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @StrategyAttrKey("incentive_chat_state")
    public final int getIncentiveInviteState() {
        Conversation conversation;
        String conversationId;
        boolean z;
        boolean z2;
        ChatRelation chatRelation;
        Conversation conversation2;
        if (!Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LIZ(), Boolean.TRUE) || (conversation = this.LIZIZ.LIZ) == null || (conversationId = conversation.getConversationId()) == null) {
            return 0;
        }
        Conversation conversation3 = this.LIZIZ.LIZ;
        if (conversation3 != null && conversation3.isGroupChat()) {
            z = true;
        } else {
            z = false;
        }
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1855180yGf c1855180yGfLJIL = c1855070yGU.LJI().LJIL(z, false);
        if (c1855180yGfLJIL != null && c1855180yGfLJIL.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", 无活动入口，无acb入口");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return 0;
        }
        C1855750yHa c1855750yHa = (C1855750yHa) c1855070yGU.LJI().LJJIIZI(z).getValue();
        if (c1855750yHa != null && c1855750yHa.LIZLLL(z)) {
            Conversation conversation4 = this.LIZIZ.LIZ;
            if (conversation4 != null && conversation4.isSingleChat()) {
                IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
                if (iMUserLJIILJJIL == null) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "DefaultDecisionDataProvider-getIncentiveInviteState";
                    iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    if (iMUserLJIILJJIL != null) {
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.INCENTIVE_CHAT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("conversationId: ");
                    sb2.append(conversationId);
                    sb2.append(", 非双关关系，无acb入口");
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    return 0;
                }
                if (iMUserLJIILJJIL.getFollowStatus() == 2) {
                    IMUser.Companion.getClass();
                    if (C1748700vUv.LJIILLIIL(IMUser.Companion.LIZLLL(iMUserLJIILJJIL))) {
                        IMModuleTag iMModuleTag3 = IMModuleTag.INCENTIVE_CHAT;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("conversationId: ");
                        sb3.append(conversationId);
                        sb3.append(", 对方是企业号，无acb入口");
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                        return 0;
                    }
                }
                IMModuleTag iMModuleTag22 = IMModuleTag.INCENTIVE_CHAT;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("conversationId: ");
                sb22.append(conversationId);
                sb22.append(", 非双关关系，无acb入口");
                IMLog2.LJIIJ(iMModuleTag22, StringBuilderCache.release(sb22), null);
                return 0;
            }
            if (z) {
                if (!ABIMIncentiveGroupConfig.LIZIZ() || ((conversation2 = this.LIZIZ.LIZ) != null && ConversationExtKt.LLILL(conversation2))) {
                    Conversation conversation5 = this.LIZIZ.LIZ;
                    if (conversation5 != null && !ConversationExtKt.LLIIIJ(conversation5)) {
                        IMModuleTag iMModuleTag4 = IMModuleTag.INCENTIVE_CHAT;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("conversationId: ");
                        sb4.append(conversationId);
                        sb4.append(", 非打标群，无acb入口");
                        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                        return 0;
                    }
                } else {
                    IMModuleTag iMModuleTag5 = IMModuleTag.INCENTIVE_CHAT;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("conversationId: ");
                    sb5.append(conversationId);
                    sb5.append(", 只允许群主邀请");
                    IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
                    return 0;
                }
            }
            MutableLiveData mutableLiveDataLJJIIJ = c1855070yGU.LJI().LJJIIJ(conversationId, z);
            if (mutableLiveDataLJJIIJ != null && (chatRelation = (ChatRelation) mutableLiveDataLJJIIJ.getValue()) != null) {
                if (chatRelation.canInvite()) {
                    return 1;
                }
            } else {
                SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
                if (sessionInfo != null && !sessionInfo.getIncentiveMark()) {
                    return 1;
                }
            }
            IMModuleTag iMModuleTag6 = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("conversationId: ");
            sb6.append(conversationId);
            sb6.append(", 已存在激励关系，无acb入口");
            IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb6), null);
            return 0;
        }
        IMModuleTag iMModuleTag7 = IMModuleTag.INCENTIVE_CHAT;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("conversationId: ");
        sb7.append(conversationId);
        sb7.append(", 没名额，无acb入口");
        IMLog2.LJIIJ(iMModuleTag7, StringBuilderCache.release(sb7), null);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @StrategyAttrKey("incentive_private_chat_state_v2")
    public final int getPrivateIncentiveInviteState() {
        Conversation conversation;
        String conversationId;
        boolean z;
        boolean z2;
        boolean z3;
        if (!Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LIZ(), Boolean.TRUE) || (conversation = this.LIZIZ.LIZ) == null || (conversationId = conversation.getConversationId()) == null) {
            return 0;
        }
        Conversation conversation2 = this.LIZIZ.LIZ;
        if (conversation2 != null && conversation2.isGroupChat()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.INCENTIVE_CHAT_PRIVATE, "群聊不支持", null);
            return 0;
        }
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1855180yGf c1855180yGfLJIL = c1855070yGU.LJI().LJIL(false, false);
        if (c1855180yGfLJIL != null && c1855180yGfLJIL.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", 无活动入口，无acb入口");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return 0;
        }
        Conversation conversation3 = this.LIZIZ.LIZ;
        if (conversation3 != null && conversation3.isSingleChat()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            IMUser iMUserLJIILJJIL = this.LIZIZ.LIZIZ;
            if (iMUserLJIILJJIL == null) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = this.LIZIZ.LIZ();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "DefaultDecisionDataProvider-getIncentiveInviteState";
                iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                if (iMUserLJIILJJIL != null) {
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("conversationId: ");
                sb2.append(conversationId);
                sb2.append(", 非双关关系，无acb入口");
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return 0;
            }
            if (iMUserLJIILJJIL.getFollowStatus() == 2) {
                IMUser.Companion.getClass();
                if (C1748700vUv.LJIILLIIL(IMUser.Companion.LIZLLL(iMUserLJIILJJIL))) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("conversationId: ");
                    sb3.append(conversationId);
                    sb3.append(", 对方是企业号，无acb入口");
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    return 0;
                }
            }
            IMModuleTag iMModuleTag22 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("conversationId: ");
            sb22.append(conversationId);
            sb22.append(", 非双关关系，无acb入口");
            IMLog2.LJIIJ(iMModuleTag22, StringBuilderCache.release(sb22), null);
            return 0;
        }
        ChatRelation chatRelation = (ChatRelation) c1855070yGU.LJI().LJJIIJ(conversationId, false).getValue();
        if (chatRelation != null) {
            if (chatRelation.isGroupChat()) {
                if (C1855640yHP.LJ(chatRelation) && C1855640yHP.LJFF(chatRelation)) {
                    return 2;
                }
            } else if (chatRelation.getRelationStatus() == 1 && C1855640yHP.LJFF(chatRelation)) {
                return 2;
            }
            if (C1855640yHP.LIZLLL(chatRelation)) {
                return 4;
            }
            if (chatRelation.isGroupChat()) {
                if (C1855640yHP.LJ(chatRelation) && !C1855640yHP.LJFF(chatRelation)) {
                    return 3;
                }
            } else if (chatRelation.getRelationStatus() == 1 && !C1855640yHP.LJFF(chatRelation)) {
                return 3;
            }
        }
        C1855750yHa c1855750yHa = (C1855750yHa) c1855070yGU.LJI().LJJIIZI(false).getValue();
        if (c1855750yHa != null && c1855750yHa.LIZJ()) {
            C1855750yHa c1855750yHa2 = (C1855750yHa) c1855070yGU.LJI().LJIIJJI(conversationId).getValue();
            if (c1855750yHa2 != null && !c1855750yHa2.LIZJ()) {
                IMModuleTag iMModuleTag4 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("conversationId: ");
                sb4.append(conversationId);
                sb4.append(", 对方没名额，无acb入口");
                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                return 0;
            }
            C1855180yGf c1855180yGfLJIL2 = c1855070yGU.LJI().LJIL(false, false);
            if (c1855180yGfLJIL2 != null && c1855180yGfLJIL2.LIZIZ()) {
                if (chatRelation == null) {
                    SessionInfo sessionInfo = this.LIZIZ.LJIIJJI;
                    if (sessionInfo != null && !sessionInfo.getIncentiveMark()) {
                        return 1;
                    }
                } else if (chatRelation.canInvite()) {
                    return 1;
                }
                IMModuleTag iMModuleTag5 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("conversationId: ");
                sb5.append(conversationId);
                sb5.append(", 已存在激励关系，无acb入口");
                IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
                return 0;
            }
            IMModuleTag iMModuleTag6 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("conversationId: ");
            sb6.append(conversationId);
            sb6.append(", 无acb入口");
            IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb6), null);
            return 0;
        }
        IMModuleTag iMModuleTag7 = IMModuleTag.INCENTIVE_CHAT_PRIVATE;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("conversationId: ");
        sb7.append(conversationId);
        sb7.append(", 自己没名额，无acb入口");
        IMLog2.LJIIJ(iMModuleTag7, StringBuilderCache.release(sb7), null);
        return 0;
    }

    public DefaultStrategyAttrProvider(C1730100v0v strategyOriginData) {
        Intrinsics.checkNotNullParameter(strategyOriginData, "strategyOriginData");
        this.LIZIZ = strategyOriginData;
    }

    public final boolean LJ(Message message) {
        int iLIZJ = C1731290v2q.LIZJ(message);
        if (iLIZJ != 11102) {
            Object obj = C581660Mkr.LIZ;
            if (C581660Mkr.LIZIZ(this.LIZIZ.LJIIJJI)) {
                if (iLIZJ == 11103 || iLIZJ == 11105) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Message LIZJ(long j) {
        SessionInfo sessionInfo;
        List<Message> listLIZLLL;
        IMUser singleChatFromUser;
        boolean z;
        Message message = null;
        if (!ImStoryChangeShowExperiment.LIZ(null, 3) || (sessionInfo = this.LIZIZ.LJIIJJI) == null) {
            return null;
        }
        if (C581660Mkr.LIZIZ(sessionInfo)) {
            SessionInfo sessionInfo2 = this.LIZIZ.LJIIJJI;
            if (sessionInfo2 != null) {
                IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                AbstractC1714740uc9 abstractC1714740uc9LJ = ImPreloadHelper.LJ(sessionInfo2.getChatRoomId(), 0L, sessionInfo2.getConversationId());
                if (abstractC1714740uc9LJ == null) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PFP;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hasUnReplyExchangeMsgForGroupPFP messageModel = null, ");
                    sb.append(sessionInfo2);
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb));
                    PictureSwitchManager.j = null;
                } else {
                    List<Message> listLIZLLL2 = abstractC1714740uc9LJ.LIZLLL();
                    if (listLIZLLL2.size() == 0) {
                        PictureSwitchManager.k = true;
                        IMLog2.LIZJ(IMModuleTag.GROUP_PFP, "hasUnReplyExchangeMsgForGroupPFP setActionBarRefreshFlag true");
                        return null;
                    }
                    if (listLIZLLL2.size() > ImStoryChangeSetting.LIZ()) {
                        listLIZLLL2 = listLIZLLL2.subList(0, ImStoryChangeSetting.LIZ());
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (Message message2 : listLIZLLL2) {
                        if (message2.getMsgType() != 111 && message2.getMsgType() != 116) {
                            z = false;
                        } else {
                            z = true;
                        }
                        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                        long jLIZLLL = GroupPFPHelper.LIZLLL(message2);
                        if (jLIZLLL != 0) {
                            linkedHashSet.add(Long.valueOf(jLIZLLL));
                        }
                        int size = linkedHashSet.size();
                        Lazy lazy = IMGroupPFPConfigSettings.LIZIZ;
                        if (size > ((C527600Kfr) lazy.getValue()).LIZ()) {
                            IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_PFP;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("hasUnReplyExchangeMsgForGroupPFP 最近消息中 ");
                            sb2.append(((C527600Kfr) lazy.getValue()).LIZ());
                            sb2.append(" 个轮次信息 未发现未回拍轮次");
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb2), null);
                            return null;
                        }
                        if (!message2.isSelf() && z && !CommonExtKt.LJIILIIL(message2) && !message2.isRecalled()) {
                            Object obj = C581660Mkr.LIZ;
                            if (LJFF(message2, j)) {
                                PictureSwitchManager.j = message2;
                                return message2;
                            }
                        }
                    }
                }
            }
            return null;
        }
        if (C581660Mkr.LIZIZ(sessionInfo) || (sessionInfo.isSingleChat() && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2)) {
            IMModuleTag iMModuleTag4 = ImPreloadHelper.LIZ;
            AbstractC1714740uc9 abstractC1714740uc9LJ2 = ImPreloadHelper.LJ(sessionInfo.getChatRoomId(), 0L, sessionInfo.getConversationId());
            if (abstractC1714740uc9LJ2 != null && (listLIZLLL = abstractC1714740uc9LJ2.LIZLLL()) != null) {
                if (listLIZLLL.isEmpty()) {
                    PictureSwitchManager.k = true;
                    IMLog.i("setActionBarRefreshFlag true");
                }
                List listTake = CollectionsKt___CollectionsKt.take(listLIZLLL, ImStoryChangeSetting.LIZ());
                if (listTake != null) {
                    Iterator it = listTake.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Message message3 = (Message) next;
                        if (message3.getMsgType() == 111 || message3.getMsgType() == 116) {
                            if (!message3.isSelf() && !message3.isRecalled() && !CommonExtKt.LJIILIIL(message3)) {
                                Object obj2 = C581660Mkr.LIZ;
                                if (LJFF(message3, j)) {
                                    message = next;
                                    break;
                                }
                            }
                        }
                    }
                    message = message;
                }
            }
            PictureSwitchManager.j = message;
        }
        return message;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(kotlin.jvm.functions.Function1<? super com.bytedance.im.core.model.Message, kotlin.Pair<java.lang.String, java.lang.Boolean>> r14) {
        /*
            r13 = this;
            X.0v0v r0 = r13.LIZIZ
            com.bytedance.im.core.model.Conversation r5 = r0.LIZ
            r6 = 0
            if (r5 != 0) goto L8
            return r6
        L8:
            com.bytedance.im.core.model.Message r7 = r5.getLastMessage()
            if (r7 != 0) goto Lf
            return r6
        Lf:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatMarkReadDelayExp.LIZ()
            java.lang.String r4 = "key_strategy_last_text_index"
            if (r0 == 0) goto La9
            java.util.Map r0 = r5.getLocalKV()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lc1
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Lc1
            long r2 = r0.longValue()
        L2f:
            java.lang.String r1 = r5.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0ukz r0 = X.C1719980ukb.LIZLLL(r1)
            long r0 = r0.LJ
            long r0 = java.lang.Math.max(r2, r0)
            java.lang.Object r3 = r14.invoke(r7)
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 == 0) goto La6
            java.lang.Object r2 = r3.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r3.getSecond()
        L54:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)
            if (r3 != 0) goto Lf5
            long r8 = r7.getIndex()
            int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r3 < 0) goto L79
            long r8 = r7.getIndex()
            int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r3 != 0) goto Lc5
            long r11 = java.lang.System.currentTimeMillis()
            long r8 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider.LJI
            long r11 = r11 - r8
            r8 = 1500(0x5dc, double:7.41E-321)
            int r3 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r3 <= 0) goto Lc5
        L79:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "getLastText last msg had show,not show indexDiff:"
            r4.append(r2)
            long r2 = r7.getIndex()
            long r0 = r0 - r2
            r4.append(r0)
            java.lang.String r0 = " timeDiff:"
            r4.append(r0)
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider.LJI
            long r2 = r2 - r0
            r4.append(r2)
            r0 = 32
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r6
        La6:
            r2 = r6
            r3 = r6
            goto L54
        La9:
            java.util.Map r0 = r5.getLocalExt()
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lc1
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Lc1
            long r2 = r0.longValue()
            goto L2f
        Lc1:
            r2 = 0
            goto L2f
        Lc5:
            X.0v0v r3 = r13.LIZIZ
            java.lang.Boolean r3 = r3.LJIILIIL
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)
            if (r3 == 0) goto Ld5
            java.lang.String r0 = "getLastMsgValue calculateOnly no record is set"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r2
        Ld5:
            long r8 = r7.getIndex()
            int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r3 == 0) goto Lef
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatMarkReadDelayExp.LIZ()
            if (r0 == 0) goto Lf6
            long r0 = r7.getIndex()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r0 = 0
            com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLII(r5, r4, r1, r0)
        Lef:
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider.LJI = r0
        Lf5:
            return r2
        Lf6:
            long r0 = r7.getIndex()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLFZ(r5, r4, r0, r6)
            goto Lef
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider.LIZLLL(kotlin.jvm.functions.Function1):java.lang.String");
    }

    public static boolean LJFF(Message message, long j) {
        if (((Boolean) AbAcbReplyExit.LIZ.getValue()).booleanValue() && message.getCreatedAt() + j <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    @Override // X.C1730080v0t
    public final boolean LIZ(String scene, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Function1<? super IBusinessData, Boolean> function1 = this.LIZIZ.LJIIL;
        if (function1 != null) {
            StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
            Map mapLJ = StrategyConfigManager.LJ(StrategyConfigManager.LJIILIIL(), scene);
            if (mapLJ != null) {
                obj = mapLJ.get(str);
            } else {
                obj = null;
            }
            return function1.invoke(obj).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[PHI: r1
      0x0019: PHI (r1v6 java.lang.String) = (r1v0 java.lang.String), (r1v7 java.lang.String) binds: [B:7:0x0011, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[PHI: r1
      0x0013: PHI (r1v7 java.lang.String) = (r1v0 java.lang.String), (r1v8 java.lang.String) binds: [B:7:0x0011, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1730080v0t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode r5, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode r6) {
        /*
            r4 = this;
            java.lang.String r0 = "strategyNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 == 0) goto Ld
            java.lang.String r1 = r6.getType()
            if (r1 != 0) goto L13
        Ld:
            java.lang.String r1 = r5.getType()
            if (r6 == 0) goto L19
        L13:
            java.lang.String r3 = r6.LIZ()
            if (r3 != 0) goto L1d
        L19:
            java.lang.String r3 = r5.LIZ()
        L1d:
            java.lang.String r0 = "libra_key_client"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 == 0) goto L43
            r1 = 0
            if (r3 == 0) goto L42
            int r0 = r3.length()
            if (r0 == 0) goto L42
            com.bytedance.ies.abmock.ConfigCenter r0 = com.bytedance.ies.abmock.ConfigCenter.getInstance()
            java.lang.Object r1 = r0.getValueByKey(r3, r1)
            boolean r0 = r1 instanceof com.google.gson.JsonElement
            if (r0 == 0) goto L41
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            java.lang.String r1 = r1.getAsString()
        L41:
            return r1
        L42:
            return r2
        L43:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode):java.lang.Object");
    }
}
