package com.ss.android.ugc.aweme.im.sdk.core;

import X.C010E;
import X.C01N7;
import X.C0FF8;
import X.C0FQE;
import X.C0K4F;
import X.C1434605cj;
import X.C1501300p3t;
import X.C1711230uWU;
import X.C1716290uee;
import X.C1723450uqC;
import X.C1731290v2q;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748530vUe;
import X.C1748660vUr;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1750190vXK;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1847910y4w;
import X.C1848800y6N;
import X.C1855610yHM;
import X.C332801At;
import X.C397250Fb6;
import X.C522410KUa;
import X.C531960Kmt;
import X.C559630LqQ;
import X.C568800MCl;
import X.InterfaceC1838080xp5;
import X.RunnableC558340LoL;
import Y.ACallableS106S0200000_8;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import Y.AOSubscribeS360S0200000_8;
import Y.AOSubscribeS763S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagCustomizedType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.IMAbReportBtnOptimizeExperiment;
import com.ss.android.ugc.aweme.im.abtest.IMFindSingleChatSecUidOpt;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagSetting;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIMIncentiveGroupConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMGroupMemberCountLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMGroupMemberCountMinLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupInfoSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupNewMangeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupOwnerActiveGuideDaySetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class ConversationExtKt {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static final String LJIL(Conversation conversation) {
        return String.valueOf(LJJ(conversation));
    }

    public static final long LJJ(Conversation conversation) {
        if (conversation == null) {
            return -1L;
        }
        return C1754620veT.LJ(conversation.getConversationId());
    }

    public static final long LJJLIIIIJ(Conversation conversation) {
        Message lastMessage;
        if (conversation != null && (lastMessage = conversation.getLastMessage()) != null) {
            return lastMessage.getCreatedAt();
        }
        return 0L;
    }

    public static final long LJJLIIIJ(Conversation conversation) {
        Message lastHintMessage;
        if (conversation != null && (lastHintMessage = conversation.getLastHintMessage()) != null) {
            return lastHintMessage.getCreatedAt();
        }
        return 0L;
    }

    public static final String LJJLIIIJJIZ(Conversation conversation) {
        if (conversation != null && conversation.isGroupChat()) {
            return "group";
        }
        return "private";
    }

    public static final boolean LJLJLJ(Conversation conversation) {
        if (LJJZ(conversation) != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJLLJ(Conversation conversation) {
        if (LJJJJIZL(conversation) >= 200) {
            return true;
        }
        return false;
    }

    public static final boolean LJZL(SessionInfo sessionInfo) {
        IMUser singleChatFromUser;
        if (sessionInfo != null) {
            singleChatFromUser = sessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        return IMUserExtKt.LJ(singleChatFromUser);
    }

    public static final boolean LLFF(Conversation conversation) {
        return C1748690vUu.LIZ(LJJIIZI(conversation));
    }

    public static final boolean LLIL(Conversation conversation) {
        String strLJJJLZIJ;
        if (conversation != null) {
            strLJJJLZIJ = LJJJLZIJ(conversation);
        } else {
            strLJJJLZIJ = null;
        }
        return Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, strLJJJLZIJ);
    }

    public static final boolean LLJ(Conversation conversation) {
        String strLJJJJ;
        if (conversation != null) {
            strLJJJJ = LJJJJ(conversation);
        } else {
            strLJJJJ = null;
        }
        return Intrinsics.areEqual(strLJJJJ, "21");
    }

    public static final boolean LLJIJIL(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        return C1711230uWU.LIZLLL(conversation.getMember());
    }

    public static final boolean LLJJIJIL(Conversation conversation) {
        IMUser iMUserLJIJJ;
        if (conversation != null) {
            iMUserLJIJJ = LJIJJ(conversation, "isVirtualAI-cache");
        } else {
            iMUserLJIJJ = null;
        }
        return LLJJJIL(iMUserLJIJJ);
    }

    public static final boolean LLJJJIL(IMUser iMUser) {
        if (iMUser == null) {
            return false;
        }
        return C1748700vUv.LJIIL(iMUser);
    }

    public static final boolean LIZ(Conversation conversation) {
        String uid;
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        return C397250Fb6.LJ(conversation, uid);
    }

    public static final boolean LIZJ(Conversation conversation) {
        if (conversation == null || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            return false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        return GroupConfigsManager.LJI(conversation);
    }

    public static final boolean LJ(Conversation conversation) {
        if (conversation == null || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            return false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        return GroupConfigsManager.LJJIFFI(conversation);
    }

    public static final boolean LJIILJJIL(Conversation conversation) {
        Member member;
        if (conversation == null || !conversation.isMember() || (member = conversation.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIZILJ(Conversation conversation) {
        Map<String, String> localExt;
        String str;
        if (conversation == null || (localExt = conversation.getLocalExt()) == null || (str = localExt.get("audit_switch")) == null || !str.equals("true")) {
            return false;
        }
        return true;
    }

    public static final String LJIJI(String str) {
        if (str != null && str.length() != 0) {
            return LJIJ(C1723450uqC.LIZ().LJII(str));
        }
        return null;
    }

    public static final String LJJIIZI(Conversation conversation) {
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (settingInfo = conversation.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null || (str = ext.get("a:relation_reason")) == null) {
            return "";
        }
        return str;
    }

    public static final String LJJIJ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_aweme_circle_name")) == null) {
            return "";
        }
        return str;
    }

    public static final String LJJIJIIJIL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            return ext.get("a:s_group_create_type");
        }
        return null;
    }

    public static final String LJJIJLIJ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation == null || conversation.getCoreInfo() == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null) {
            return null;
        }
        return ext.get("a:display_tag");
    }

    public static final String LJJJI(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            return ext.get("a:s_group_category");
        }
        return null;
    }

    public static final String LJJJIL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_group_category")) == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return str;
    }

    public static final String LJJJJ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_group_create_type")) == null) {
            return "0";
        }
        return str;
    }

    public static final String LJJJJLL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            return ext.get("a:s_group_number");
        }
        return null;
    }

    public static final String LJJJJZ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        String string;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (string = Long.valueOf(coreInfo.getOwner()).toString()) == null) {
            return "";
        }
        return string;
    }

    public static final String LJJJJZI(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        String secOwner;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (secOwner = coreInfo.getSecOwner()) != null) {
            return secOwner;
        }
        return "";
    }

    public static final String LJJJLL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_create_source")) == null) {
            return "0";
        }
        return str;
    }

    public static final String LJJJLZIJ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        return LJJJZ(str);
    }

    public static final String LJJLIIIJL(Conversation conversation) {
        Message lastMessage;
        String strLJ;
        if (conversation == null || conversation.getUnreadCount() <= 0 || (lastMessage = conversation.getLastMessage()) == null || (strLJ = C1731290v2q.LJ(lastMessage)) == null) {
            return "";
        }
        return strLJ;
    }

    public static final String LJJLIIIJLLLLLLLZ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            return ext.get("a:s_group_type");
        }
        return null;
    }

    public static final String LJJLIIJ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_group_type")) == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return str;
    }

    public static final String LJJLJLI(Conversation conversation) {
        Map<String, String> localKV;
        String str;
        if (conversation == null || (localKV = conversation.getLocalKV()) == null || (str = localKV.get("a:pet_elf_avatar")) == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static final UrlModel LJJLL(Conversation conversation) {
        String strLJJLJLI = LJJLJLI(conversation);
        if (strLJJLJLI != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJJLJLI));
            return urlModel;
        }
        return null;
    }

    public static final String LJJZZI(Conversation conversation) {
        Map<String, String> localKV;
        String str;
        if (conversation == null || (localKV = conversation.getLocalKV()) == null || (str = localKV.get("a:pet_elf_nickname")) == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static final long LJLIL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        return C522410KUa.LIZLLL(0L, conversation.getLocalKV().get("a:s_temp_force_tms"));
    }

    public static final long LJLILLLLZI(Conversation conversation) {
        String str;
        Long longOrNull;
        if (conversation == null || (str = conversation.getLocalKV().get("a:new_enter_group_count")) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public static final boolean LJLJJL(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_update_avatar_and_name_permission");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static final boolean LJLJL(Conversation conversation) {
        Map<String, String> localExt;
        String str;
        if (conversation == null || (localExt = conversation.getLocalExt()) == null || (str = localExt.get("a:s_history_unread_group_owner_msg_status")) == null) {
            return false;
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, str);
    }

    public static final boolean LJLLILLLL(Conversation conversation) {
        if (LJJJJIZL(conversation) <= 100 && !LLLIIIIL(conversation)) {
            return false;
        }
        return true;
    }

    public static final boolean LJLLL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && ext.get("a:invitation_card_sent") != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJLLLL(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        return ((Boolean) GroupOwnerABConstantsKt.LIZJ(conversation, GroupOwnerABConstantsKt.LJFF)).booleanValue();
    }

    public static final boolean LLFFF(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo == null || coreInfo.getSilent() != BlockStatus.BLOCK.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LLIFFJFJJ(String str) {
        Conversation conversationLJII;
        if (str == null || str.length() == 0 || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null) {
            return false;
        }
        return conversationLJII.isGroupChat();
    }

    public static final boolean LLII(Conversation conversation) {
        if (conversation == null || C1838840xqJ.LIZIZ.LIZJ().LJI(conversation) == 0) {
            return false;
        }
        return true;
    }

    public static final boolean LLIIZ(Conversation conversation) {
        if (conversation == null || !conversation.isGroupChat() || !Intrinsics.areEqual(LJJIJIIJIL(conversation), "20")) {
            return false;
        }
        return true;
    }

    public static final boolean LLILZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_category");
        } else {
            str = null;
        }
        return Intrinsics.areEqual("2", str);
    }

    public static final boolean LLJJ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_category");
        } else {
            str = null;
        }
        return ProfileManager.VERSION.equals(str);
    }

    public static final boolean LLJJIJI(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        if (!conversation.isStranger() && !conversation.isInStrangerBox()) {
            return false;
        }
        return true;
    }

    public static final boolean LLJJJ(SessionInfo sessionInfo) {
        IMUser singleChatFromUser;
        if (sessionInfo != null) {
            singleChatFromUser = sessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        if (LLJJJIL(singleChatFromUser) || (sessionInfo != null && sessionInfo.getChatType() == 7)) {
            return true;
        }
        return false;
    }

    public static final boolean LLLFF(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("s_user_set_avatar");
        } else {
            str = null;
        }
        return !C1748690vUu.LIZ(str);
    }

    public static final boolean LIZLLL(Conversation conversation) {
        String str;
        Map<String, String> ext;
        if (conversation == null || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:display_active_label");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "0") && LJLLLL(conversation)) {
            return false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        return GroupConfigsManager.LJJ(conversation);
    }

    public static final boolean LJIIJJI(Conversation conversation) {
        List<ChatBot> chatBots;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            Iterator<T> it = chatBots.iterator();
            while (it.hasNext()) {
                if (((ChatBot) it.next()).isAiDouble()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIL(Conversation conversation) {
        List<ChatBot> chatBots;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            for (ChatBot chatBot : chatBots) {
                if (Intrinsics.areEqual(chatBot.getEnable(), Boolean.TRUE) && chatBot.isAiDouble()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void LJJI(Conversation conversation) {
        if (!IMClearMsgExp.LIZ() || conversation == null) {
            return;
        }
        long jLIZLLL = C568800MCl.LIZLLL();
        Map<String, String> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(conversation.getConversationId());
        sb.append('_');
        sb.append(jLIZLLL);
        sb.append("_show_empty_conv");
        map.put(StringBuilderCache.release(sb), ProfileManager.VERSION);
    }

    public static final int LJJIIJZLJL(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_allow_member_invite");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public static final int LJJIIZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:cannot_search_by_group_number");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public static final CommonLinkCardContent LJJIZ(Conversation conversation) {
        Object objLJ;
        String str;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (str = coreInfo.getExt().get("a:upgraded_notice")) != null) {
            try {
                objLJ = GsonUtil.LJ(CommonLinkCardContent.class, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.co.con15", "ggrann2lin", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
            }
        } else {
            objLJ = null;
        }
        return (CommonLinkCardContent) objLJ;
    }

    public static final int LJJJ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_bot_limit")) != null && !TextUtils.isEmpty(str)) {
            return Integer.parseInt(str);
        }
        return ImAiConfigSetting.LIZ().LJ();
    }

    public static final String LJJJJI(Conversation conversation) {
        String strLJJJJ = LJJJJ(conversation);
        String strLJJJI = LJJJI(conversation);
        if (TextUtils.equals(strLJJJJ, "0") && LJLLJ(conversation)) {
            if (strLJJJI == null || strLJJJI.length() == 0) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return strLJJJJ;
        }
        return strLJJJJ;
    }

    public static final int LJJJJIZL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_member_limit")) != null && str.length() != 0) {
            return Integer.parseInt(str);
        }
        return 100;
    }

    public static final int LJJJJJ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_member_limit");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public static final boolean LJJJJJL(Conversation conversation) {
        if (conversation != null && conversation.getCoreInfo() != null) {
            return LJJIJIL(conversation, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen();
        }
        return false;
    }

    public static final int LJJJLIIL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:group_qrcode_expire_hours")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 168;
    }

    public static final String LJJL(Conversation conversation) {
        Map<String, String> ext;
        String str;
        if (conversation == null) {
            return null;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:incentive_chat")) == null) {
            return conversation.getLocalKV().get("a:incentive_chat");
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long LJJLIIIJJI(com.bytedance.im.core.model.Conversation r6) throws java.lang.NumberFormatException {
        /*
            java.util.Map r1 = r6.getLocalExt()
            if (r1 == 0) goto L1c
            java.lang.String r0 = "a:s_ref_msg_id"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L1d
            int r0 = r1.length()
            if (r0 == 0) goto L1d
            r0 = 0
        L17:
            r5 = -1
            if (r0 == 0) goto L1f
            return r5
        L1c:
            r1 = 0
        L1d:
            r0 = 1
            goto L17
        L1f:
            long r5 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L24
            return r5
        L24:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.co.con15"
            java.lang.String r2 = "glocref3msid"
            java.lang.String r1 = "java/lang/NumberFormatException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "refMsg"
            java.lang.String r0 = "getLocalRefMsgId NumberFormatException"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIIIJJI(com.bytedance.im.core.model.Conversation):long");
    }

    public static final Map<String, String> LJJLJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        List<C1434605cj> listLJJLIL = LJJLIL(conversation);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1434605cj c1434605cj : listLJJLIL) {
            linkedHashMap.put(c1434605cj.LIZ, c1434605cj.LIZIZ);
        }
        return linkedHashMap;
    }

    public static final ChatBot LJJZ(Conversation conversation) {
        List<ChatBot> chatBots;
        Object obj = null;
        if (conversation == null) {
            return null;
        }
        boolean z = C01N7.LIZ;
        if (!C01N7.LIZ || (chatBots = conversation.getChatBots()) == null) {
            return null;
        }
        Iterator<T> it = chatBots.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ChatBot chatBot = (ChatBot) next;
            if (chatBot.isPetAIBot() && chatBot.isEnable()) {
                obj = next;
                break;
            }
        }
        return (ChatBot) obj;
    }

    public static final String LJL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_create_type")) != null) {
            return (String) ((Map) IMGroupInfoSettings.LIZIZ.getValue()).get(str);
        }
        Map<String, String> map = IMGroupInfoSettings.LIZ;
        return "";
    }

    public static final String LJLI(Conversation conversation) {
        if (conversation == null) {
            return null;
        }
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId()));
        if (conversationLJI != null) {
            return conversationLJI.getConversationId();
        }
        return String.valueOf(conversation.getRootConversationShortId());
    }

    public static final SpeakPermissionMode LJLIIL(Conversation conversation) {
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_speak_permission_mode")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return SpeakPermissionMode.fromValue(intOrNull.intValue());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long LJLJI(com.bytedance.im.core.model.Conversation r4) {
        /*
            if (r4 == 0) goto L32
            com.bytedance.im.core.model.Member r0 = r4.getMember()
            if (r0 == 0) goto L1f
            int r1 = r0.getRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r0 = r0.getValue()
            if (r1 != r0) goto L1f
        L14:
            long r2 = LJLILLLLZI(r4)
        L18:
            r0 = 99
            long r0 = java.lang.Math.min(r2, r0)
            return r0
        L1f:
            com.bytedance.im.core.model.Member r0 = r4.getMember()
            if (r0 == 0) goto L32
            int r1 = r0.getRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.MANAGER
            int r0 = r0.getValue()
            if (r1 != r0) goto L32
            goto L14
        L32:
            r0 = 0
            r2 = 0
            if (r0 != 0) goto L38
            return r2
        L38:
            if (r4 == 0) goto L18
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLJI(com.bytedance.im.core.model.Conversation):long");
    }

    public static final boolean LJLJLLL(Conversation conversation) {
        Map<String, String> localExt;
        String str;
        if (conversation == null || (localExt = conversation.getLocalExt()) == null || (str = localExt.get("a:s_ref_msg_id")) == null || str.length() == 0) {
            return false;
        }
        try {
            if (Long.parseLong(str) == -1) {
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "haref3ms", "java/lang/NumberFormatException", ProfileManager.VERSION);
            IMLog.e("refMsg", "hasRefMsg NumberFormatException");
            return false;
        }
    }

    public static final boolean LJLL(Conversation conversation) {
        if (conversation == null || !Intrinsics.areEqual(conversation.getLocalKV().get("a:s_un_read_b2c_stranger_reach_msg"), ProfileManager.VERSION) || conversation.getUnreadCount() <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJLZ(Conversation conversation) {
        String strLJIL;
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        if (conversation != null) {
            strLJIL = LJIL(conversation);
        } else {
            strLJIL = null;
        }
        if (!CloseFriendRelationUtils.LIZLLL(strLJIL)) {
            return false;
        }
        if (conversation == null || (settingInfo = conversation.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null || (str = ext.get("a:cell_bubble_color")) == null) {
            str = "";
        }
        if (str.length() == 0 || Intrinsics.areEqual(str, "close_friend")) {
            return true;
        }
        Intrinsics.areEqual(str, "default");
        return false;
    }

    public static final boolean LJZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "10");
    }

    public static final boolean LJZI(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "5");
    }

    @Deprecated(message = "老概念熟人群，想好要用哪个")
    public static final boolean LL(Conversation conversation) {
        if (conversation != null && LLJILLL(conversation) && !LLILLL(conversation) && conversation.getMemberCount() <= ((Number) ABIMGroupMemberCountLimitSetting.LIZ.getValue()).intValue() && conversation.getMemberCount() >= ((Number) ABIMGroupMemberCountMinLimitSetting.LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    public static final boolean LLD(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_create_type")) != null && str.length() != 0) {
            if (Intrinsics.areEqual(str, "2") || Intrinsics.areEqual(str, "5")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLIIII(Conversation conversation) {
        if (conversation == null || !conversation.isMember() || C1838840xqJ.LIZIZ.LIZJ().LJII(conversation) || conversation.isDissolved()) {
            return false;
        }
        return true;
    }

    public static final boolean LLIIIILZ(Conversation conversation) {
        String str;
        Map<String, String> ext;
        if (conversation == null || !conversation.isGroupChat()) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_create_source");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "12")) {
            return false;
        }
        return true;
    }

    public static final boolean LLIIIJ(Conversation conversation) {
        if (!C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            Boolean boolValueOf = Boolean.valueOf(LLJILLL(conversation));
            boolValueOf.booleanValue();
            if (!C1855610yHM.LJIIJJI) {
                boolValueOf = null;
            }
            if ((boolValueOf == null || boolValueOf.booleanValue()) && Intrinsics.areEqual(LLIIIL(conversation), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final Boolean LLIIIL(Conversation conversation) {
        String strLJJL = LJJL(conversation);
        List<String> list = C1855610yHM.LIZJ;
        if (list != null && CollectionsKt___CollectionsKt.contains(list, strLJJL)) {
            return Boolean.TRUE;
        }
        List<String> list2 = C1855610yHM.LIZLLL;
        if (list2 != null && CollectionsKt___CollectionsKt.contains(list2, strLJJL)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final boolean LLIIIZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "13");
    }

    public static final boolean LLIIJI(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "2");
    }

    public static final boolean LLIIJLIL(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "7");
    }

    public static final boolean LLIIL(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "11");
    }

    public static final boolean LLIILZL(Conversation conversation) {
        String str;
        Map<String, String> ext;
        if (conversation == null || !conversation.isGroupChat()) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_create_source");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "6")) {
            return false;
        }
        return true;
    }

    public static final boolean LLILII(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "14");
    }

    public static final boolean LLILIL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJJLJ(conversation);
        if (!Intrinsics.areEqual(linkedHashMap.get("send_by_group_owner"), ProfileManager.VERSION) && !Intrinsics.areEqual(linkedHashMap.get("mentioned_by_user"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public static final boolean LLILL(Conversation conversation) {
        if (conversation == null || conversation.getCoreInfo() == null || conversation.getCoreInfo().getOwner() == -1 || conversation.getCoreInfo().getOwner() != C568800MCl.LIZLLL()) {
            return false;
        }
        return true;
    }

    public static final boolean LLILLIZIL(Conversation conversation) {
        Member member;
        if (conversation == null) {
            return false;
        }
        Member member2 = conversation.getMember();
        if ((member2 == null || member2.getRole() != GroupRole.OWNER.getValue()) && ((member = conversation.getMember()) == null || member.getRole() != GroupRole.MANAGER.getValue())) {
            return false;
        }
        return true;
    }

    public static final boolean LLILLJJLI(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        Iterator<C1434605cj> it = LJJLIL(conversation).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZIZ, ProfileManager.VERSION)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LLILZIL(Conversation conversation) {
        String str;
        Map<String, String> ext;
        if (conversation == null || !conversation.isGroupChat()) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:recommend_group_status");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public static final boolean LLILZLL(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (LLILZIL(conversation)) {
            if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                str = ext.get("a:recommend_group_delete_status");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "2")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLIZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (LLILZIL(conversation)) {
            if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                str = ext.get("a:recommend_group_delete_status");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLIZLLLIL(Conversation conversation) {
        String str;
        Map<String, String> ext;
        if (conversation == null || !conversation.isGroupChat()) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:recommend_group_status");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "2")) {
            return false;
        }
        return true;
    }

    public static final boolean LLJJI(SessionInfo sessionInfo) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(sessionInfo, "<this>");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII != null) {
            boolValueOf = Boolean.valueOf(conversationLJII.isInStrangerBox());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        if (singleChatFromUser != null && !C1847910y4w.LIZIZ(singleChatFromUser) && singleChatFromUser.getFollowStatus() != 2) {
            return true;
        }
        return false;
    }

    public static final boolean LLJJJJJIL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        if (conversation == null || conversation.getCoreInfo() == null || (((coreInfo = conversation.getCoreInfo()) != null && coreInfo.getCreatorUid() == -1) || conversation.getCoreInfo().getOwner() == -1 || conversation.getCoreInfo().getCreatorUid() != conversation.getCoreInfo().getOwner())) {
            return false;
        }
        return true;
    }

    public static final boolean LLJLL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_show_at_profile")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() == 0) {
            return false;
        }
        return true;
    }

    public static final boolean LLJLLIL(Conversation conversation) {
        if (conversation == null || !LLILZ(conversation) || !ImGroupMemberTagSetting.LIZ().getEnable()) {
            return false;
        }
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        if (!((Boolean) C531960Kmt.LIZ.LIZIZ(conversation.getConversationId(), GroupOwnerABConstantsKt.LJIIL)).booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LLL(Conversation conversation) {
        if (conversation == null || !conversation.isThreadChat() || !ImGroupMemberTagSetting.LIZ().getEnable() || !Intrinsics.areEqual(ImGroupMemberTagSetting.LIZ().getThreadChatSupportGroupMemberTag(), Boolean.TRUE)) {
            return false;
        }
        return LLJLLIL(C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId())));
    }

    public static final boolean LLLFFI(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_name_operator")) != null && !Intrinsics.areEqual(str, "0")) {
            return false;
        }
        return true;
    }

    public static final boolean LLLIIIIL(Conversation conversation) {
        String strLJJJLZIJ;
        if (conversation != null) {
            strLJJJLZIJ = LJJJLZIJ(conversation);
        } else {
            strLJJJLZIJ = null;
        }
        if (!Intrinsics.areEqual(strLJJJLZIJ, LiveAudienceAvatarConfig.DEFAULT) && !Intrinsics.areEqual(strLJJJLZIJ, "face_to_face") && !Intrinsics.areEqual(strLJJJLZIJ, "school_group")) {
            return false;
        }
        return true;
    }

    public static final boolean LLLIIIL(Conversation conversation) {
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:background_pictures_auto_sync");
        } else {
            str = null;
        }
        return StringsKt__StringsJVMKt.equals$default(str, ProfileManager.VERSION, false, 2, null);
    }

    public static final void LJII(Conversation conversation) {
        if (!IMClearMsgExp.LIZ() || conversation == null) {
            return;
        }
        long jLIZLLL = C568800MCl.LIZLLL();
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear show empty flag ");
        sb.append(conversation.getConversationShortId());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Map<String, String> map = LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(conversation.getConversationId());
        sb2.append('_');
        sb2.append(jLIZLLL);
        sb2.append("_show_empty_conv");
        map.remove(StringBuilderCache.release(sb2));
    }

    public static final boolean LJIILL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        List listSplit$default;
        ConversationCoreInfo coreInfo2;
        if (conversation == null || !ImGroupSupportAiSetting.INSTANCE.isEnable() || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_ai_double_switch")) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) == null || listSplit$default.size() != 2 || (coreInfo2 = conversation.getCoreInfo()) == null || C522410KUa.LJ((String) listSplit$default.get(0)) != coreInfo2.getOwner() || !Intrinsics.areEqual(listSplit$default.get(1), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILLIIL(Conversation conversation) {
        Map<String, String> ext;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext2;
        if (conversation == null) {
            return true;
        }
        String str = null;
        if (conversation.isThreadChat()) {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId()));
            if (conversationLJI != null && (coreInfo = conversationLJI.getCoreInfo()) != null && (ext2 = coreInfo.getExt()) != null) {
                str = ext2.get("a:enable_thread");
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) || str == null) {
                return true;
            }
            return false;
        }
        ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
        if (coreInfo2 != null && (ext = coreInfo2.getExt()) != null) {
            str = ext.get("a:enable_thread");
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) || str == null) {
            return true;
        }
        return false;
    }

    public static final HashMap<String, String> LJJJJLI(Conversation conversation) {
        String str;
        HashMap<String, String> map = new HashMap<>();
        if (conversation == null) {
            return map;
        }
        String strLJJJI = LJJJI(conversation);
        String str2 = "";
        if (strLJJJI == null) {
            strLJJJI = "";
        }
        map.put("group_category", strLJJJI);
        String strLJJIJIIJIL = LJJIJIIJIL(conversation);
        if (strLJJIJIIJIL == null) {
            strLJJIJIIJIL = "";
        }
        map.put("group_create_type", strLJJIJIIJIL);
        String strLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(conversation);
        if (strLJJLIIIJLLLLLLLZ == null) {
            strLJJLIIIJLLLLLLLZ = "";
        }
        map.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        String conversationId = conversation.getConversationId();
        if (conversationId != null) {
            str2 = conversationId;
        }
        map.put("conversation_id", str2);
        if (conversation.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        map.put("chat_type", str);
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LIZIZ(conversation, map);
        return map;
    }

    public static final String LJJLI(Conversation conversation) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        HashSet labelSet = conversation.getLabelSet();
        if (labelSet != null && !labelSet.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (conversation.getLabelSet().contains("6-已留资")) {
            return "已留资";
        }
        if (conversation.getLabelSet().contains("6-高意向")) {
            return "待跟进";
        }
        if (conversation.getLabelSet().contains("6-无效消息")) {
            return null;
        }
        conversation.getLabelSet().contains("6-其他");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[PHI: r3
      0x0038: PHI (r3v2 int) = (r3v1 int), (r3v1 int), (r3v4 int) binds: [B:5:0x000f, B:7:0x0015, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Integer, java.lang.String> LJJLIIIJILLIZJL(com.bytedance.im.core.model.Conversation r3) {
        /*
            java.util.Map r1 = r3.getLocalExt()
            r3 = -1
            if (r1 == 0) goto L3b
            java.lang.String r0 = "a:leave_msg_type"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L38
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L38
            int r3 = r0.intValue()
            r0 = 1
            if (r3 == r0) goto L31
            r0 = 2
            if (r3 != r0) goto L38
            java.lang.String r0 = "a:new_member_report_msg_title"
            java.lang.Object r1 = r1.get(r0)
        L27:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.<init>(r0, r1)
            return r2
        L31:
            java.lang.String r0 = "a:urge_leave_msg_title"
            java.lang.Object r1 = r1.get(r0)
            goto L27
        L38:
            java.lang.String r1 = ""
            goto L27
        L3b:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0 = 0
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIIIJILLIZJL(com.bytedance.im.core.model.Conversation):kotlin.Pair");
    }

    public static final String LJJLIIIJLJLI(Conversation conversation) {
        String nickname;
        if (conversation == null) {
            return "";
        }
        if (conversation.isSingleChat()) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = LJIL(conversation);
            c0ff8.LIZ.LIZIZ = LJIJ(conversation);
            c0ff8.LIZ.LJ = "getNameForLog";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ == null || (nickname = iMUserLJJ.getNickname()) == null) {
                return "";
            }
            return nickname;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null) {
            return coreInfo.getName();
        }
        return null;
    }

    public static final C1716290uee LJLJJI(Conversation conversation) {
        String str;
        Map<String, String> ext;
        if (conversation == null) {
            return new C1716290uee(-1, "");
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:s_urge_cycle_id")) == null) {
            str = "";
        }
        if (str.length() == 0) {
            return new C1716290uee(-1, "");
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return new C1716290uee(1, str);
        }
        return new C1716290uee(C522410KUa.LIZIZ(-1, (String) listSplit$default.get(0)), str);
    }

    public static final boolean LJLLI(Conversation conversation) {
        String str;
        String str2;
        String str3;
        if (conversation == null) {
            return false;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        String str4 = null;
        if (localExt != null) {
            str = localExt.get("a:s_un_read_group_owner_msg");
        } else {
            str = null;
        }
        Map<String, String> localExt2 = conversation.getLocalExt();
        if (localExt2 != null) {
            str2 = localExt2.get("a:s_un_read_vote_msg");
        } else {
            str2 = null;
        }
        Map<String, String> localExt3 = conversation.getLocalExt();
        if (localExt3 != null) {
            str3 = localExt3.get("a:s_un_read_live_advance_msg");
        } else {
            str3 = null;
        }
        Map<String, String> localExt4 = conversation.getLocalExt();
        if (localExt4 != null) {
            str4 = localExt4.get("a:s_un_read_coupon_msg");
        }
        if (Intrinsics.areEqual(str, "0") && !Intrinsics.areEqual(str2, ProfileManager.VERSION) && ((TextUtils.isEmpty(str3) || Intrinsics.areEqual(str3, "0")) && !Intrinsics.areEqual(str4, ProfileManager.VERSION))) {
            return false;
        }
        return true;
    }

    public static final boolean LLF(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_create_type")) != null && str.length() != 0) {
            if (Intrinsics.areEqual(str, "2") || Intrinsics.areEqual(str, "5") || Intrinsics.areEqual(str, "13") || Intrinsics.areEqual(str, "18") || Intrinsics.areEqual(str, "25") || Intrinsics.areEqual(str, "22") || Intrinsics.areEqual(str, "24")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLIILII(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        boolean zLJIJJLI = C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds());
        IMKevaConfig.Companion.getClass();
        boolean msgTabInfoListContainsRubbishTab = C1750190vXK.LIZ().getMsgTabInfoListContainsRubbishTab();
        boolean zLJIIIZ = LJIIIZ(conversation, "6-无效消息");
        IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMarkedAsInvalidB2CConversation:account=");
        sb.append(zLJIJJLI);
        sb.append("(roleIds=");
        sb.append(C0FQE.LIZIZ().getRoleIds());
        sb.append("),tab=");
        sb.append(msgTabInfoListContainsRubbishTab);
        sb.append(",label=");
        sb.append(zLJIIIZ);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!zLJIJJLI || !msgTabInfoListContainsRubbishTab || !zLJIIIZ) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "老概念公开群，新概念isPublicGroupCategory，想好要用哪个")
    public static final boolean LLILLL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        ArrayList<String> arrayList = C010E.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        Collection collection = C010E.LIZ;
        Collection collection2 = (List) settingsManager.getValueSafely("im_public_group_keys_config", ArrayList.class, collection);
        if (collection2 != null) {
            collection = collection2;
        }
        boolean z = false;
        for (Object obj : collection) {
            if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get(obj)) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() != 0) {
                z = true;
            }
        }
        return z;
    }

    public static final boolean LLJILLL(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Integer numValueOf = null;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_category")) != null) {
            return Intrinsics.areEqual(ProfileManager.VERSION, str);
        }
        String strLJJIJIIJIL = LJJIJIIJIL(conversation);
        if (strLJJIJIIJIL != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(strLJJIJIIJIL));
        }
        if (numValueOf == null) {
            numValueOf = 0;
        }
        int[] iArr = (int[]) ImGroupNewMangeSetting.LIZIZ.getValue();
        if (iArr == null || !ArraysKt___ArraysKt.contains(iArr, numValueOf.intValue())) {
            return false;
        }
        return true;
    }

    public static final boolean LLJJIII(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isSingleChat() && conversationLJII.getCoreInfo() != null) {
            if (conversationLJII.getCoreInfo().getMode() == 0) {
                if (conversationLJII.getCoreInfo().getExt().get("stranger") != null && !Intrinsics.areEqual(conversationLJII.getCoreInfo().getExt().get("stranger"), "0")) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean LLJJIJIIJIL(Conversation conversation) {
        Map<String, String> ext;
        String str;
        JsonObject jsonObjectLJ;
        JsonElement jsonElement;
        String asString;
        Integer numValueOf;
        Map<String, String> ext2;
        if (conversation == null) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        String str2 = null;
        if (coreInfo != null && (ext2 = coreInfo.getExt()) != null) {
            str2 = ext2.get("a:s_group_create_type");
        }
        try {
            ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
            if (coreInfo2 == null || (ext = coreInfo2.getExt()) == null || (str = ext.get("a:s_group_entry_limit")) == null || (jsonObjectLJ = UExKt.LJ(str)) == null || (jsonElement = jsonObjectLJ.get("webcast_subscribe")) == null || (asString = jsonElement.getAsString()) == null || (numValueOf = Integer.valueOf(Integer.parseInt(asString))) == null || numValueOf.intValue() <= 0) {
                if (str2 == null || str2.length() == 0) {
                    return false;
                }
                if (!Intrinsics.areEqual(str2, "18")) {
                    if (!Intrinsics.areEqual(str2, "25")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "issub4gr", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("conversation获取群门槛失败");
            return false;
        }
    }

    public static final boolean LIZIZ(Conversation conversation) {
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        if (!IMClearMsgExp.LIZ() || conversation == null || (settingInfo = conversation.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getShowEmptyFlag ");
        sb.append(ext.containsKey("a:show_empty_conv"));
        sb.append(' ');
        sb.append(conversation.getConversationShortId());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (ext.containsKey("a:show_empty_conv")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getShowEmptyFlag ");
            sb2.append(ext.get("a:show_empty_conv"));
            sb2.append(' ');
            sb2.append(conversation.getConversationShortId());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return Intrinsics.areEqual(ext.get("a:show_empty_conv"), ProfileManager.VERSION);
        }
        Map<String, String> map = LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(conversation.getConversationId());
        sb3.append('_');
        sb3.append(C568800MCl.LIZLLL());
        sb3.append("_show_empty_conv");
        return Intrinsics.areEqual(((LinkedHashMap) map).get(StringBuilderCache.release(sb3)), ProfileManager.VERSION);
    }

    public static final String LJIJ(Conversation conversation) {
        String secSender;
        List<Member> listFilterNotNull;
        if (conversation != null && conversation.isSingleChat()) {
            String strLJIL = LJIL(conversation);
            if (C568800MCl.LJII(strLJIL)) {
                return C568800MCl.LIZJ();
            }
            String secUid = C0FQE.LIZIZ().getSecUid();
            if (secUid == null) {
                return null;
            }
            List<Member> singleChatMembers = conversation.getSingleChatMembers();
            if (singleChatMembers != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(singleChatMembers)) != null) {
                for (Member member : listFilterNotNull) {
                    String secUid2 = member.getSecUid();
                    if (secUid2 != null && secUid2.length() != 0 && !Intrinsics.areEqual(member.getSecUid(), secUid)) {
                        return member.getSecUid();
                    }
                }
            }
            Message lastMessage = conversation.getLastMessage();
            long jLJJ = LJJ(conversation);
            if (lastMessage != null && !lastMessage.isSelf() && (secSender = lastMessage.getSecSender()) != null && secSender.length() != 0 && jLJJ > 0 && jLJJ == lastMessage.getSender()) {
                return lastMessage.getSecSender();
            }
            if (((Boolean) IMFindSingleChatSecUidOpt.LIZ.getValue()).booleanValue()) {
                C0FF8 c0ff8 = new C0FF8();
                strLJIL.toString();
                c0ff8.LIZ.LIZ = strLJIL;
                c0ff8.LIZ.LJ = "findSingleChatSecUid";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
                if (iMUserLJIILJJIL != null) {
                    return iMUserLJIILJJIL.getSecUid();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LJJJJL(com.bytedance.im.core.model.Conversation r5) {
        /*
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            if (r5 == 0) goto L6a
            boolean r0 = r5.isGroupChat()
            if (r0 == 0) goto L92
            java.lang.String r2 = "group"
        Lf:
            java.lang.String r0 = "chat_type"
            r1.put(r0, r2)
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r5.getCoreInfo()
            if (r0 == 0) goto L8f
            java.util.Map r2 = r0.getExt()
            if (r2 == 0) goto L8f
            java.lang.String r0 = "a:s_group_create_type"
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L90
            int r0 = r2.length()
            if (r0 == 0) goto L90
            r0 = 0
        L31:
            java.lang.String r4 = "0"
            if (r0 != 0) goto L57
            if (r2 == 0) goto L57
            int r3 = r2.hashCode()
            r0 = 50
            if (r3 == r0) goto L86
            r0 = 1567(0x61f, float:2.196E-42)
            if (r3 == r0) goto L7d
            r0 = 1599(0x63f, float:2.24E-42)
            if (r3 == r0) goto L74
            r0 = 52
            if (r3 == r0) goto L6b
            r0 = 53
            if (r3 != r0) goto L57
            java.lang.String r0 = "5"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L58
        L57:
            r2 = r4
        L58:
            java.lang.String r0 = "group_create_type"
            r1.put(r0, r2)
            int r0 = r5.getMemberCount()
            java.lang.String r2 = "group_member_count"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.put(r2, r0)
        L6a:
            return r1
        L6b:
            java.lang.String r0 = "4"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L58
            goto L57
        L74:
            java.lang.String r0 = "21"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            goto L58
        L7d:
            java.lang.String r0 = "10"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L58
            goto L57
        L86:
            java.lang.String r0 = "2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L58
            goto L57
        L8f:
            r2 = 0
        L90:
            r0 = 1
            goto L31
        L92:
            boolean r0 = r5.isThreadChat()
            if (r0 == 0) goto L9c
            java.lang.String r2 = "thread"
            goto Lf
        L9c:
            java.lang.String r2 = "private"
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJJL(com.bytedance.im.core.model.Conversation):java.util.Map");
    }

    public static final String LJJJZ(String str) {
        if (Intrinsics.areEqual(str, "2")) {
            return "fans";
        }
        if (Intrinsics.areEqual(str, "4")) {
            return "class_group";
        }
        if (Intrinsics.areEqual(str, "5")) {
            return "creator_fans";
        }
        if (Intrinsics.areEqual(str, "7")) {
            return "live_song_v1";
        }
        if (Intrinsics.areEqual(str, GeckoXAdapter.DEFAULT_BUCKET_ID)) {
            return "face_to_face";
        }
        if (Intrinsics.areEqual(str, "10")) {
            return "circle";
        }
        if (Intrinsics.areEqual(str, "11")) {
            return "live_song_v2";
        }
        if (Intrinsics.areEqual(str, "12")) {
            return "cloud_game_group";
        }
        if (Intrinsics.areEqual(str, "13")) {
            return "interest_group";
        }
        if (Intrinsics.areEqual(str, "14")) {
            return "official_group";
        }
        if (Intrinsics.areEqual(str, "15")) {
            return "mlbb";
        }
        if (Intrinsics.areEqual(str, "16")) {
            return "xrtc_group";
        }
        if (Intrinsics.areEqual(str, "18") || Intrinsics.areEqual(str, "25")) {
            return "live_vip";
        }
        if (Intrinsics.areEqual(str, "20")) {
            return "nearby_group";
        }
        if (Intrinsics.areEqual(str, "21")) {
            return "school_group";
        }
        if (Intrinsics.areEqual(str, "24")) {
            return "community_group";
        }
        if (str != null) {
            str.length();
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static final List<C1434605cj> LJJLIL(Conversation conversation) {
        String str;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.add("mentioned_by_user");
        arrayList.add("send_by_group_owner");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str2 = (String) next;
            Map<String, String> localKV = conversation.getLocalKV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg_reminder_config_");
            sb.append(str2);
            String str3 = localKV.get(StringBuilderCache.release(sb));
            if (str3 == null) {
                JsonObject asJsonObject = null;
                if (conversation.getSettingInfo() != null && conversation.getSettingInfo().getExt() != null) {
                    str = conversation.getSettingInfo().getExt().get("a:push_part_disable_config");
                } else {
                    str = null;
                }
                if (str != null) {
                    try {
                        asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "gnepar9msrem7setli", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.LIZJ(e.toString());
                    }
                }
                if (asJsonObject == null) {
                    asJsonObject = new JsonObject();
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("mentioned_by_user");
                arrayList3.add("send_by_group_owner");
                arrayList2 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    String str4 = (String) next2;
                    JsonElement jsonElement = asJsonObject.get(str4);
                    if (jsonElement != null) {
                        String asString = jsonElement.getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                        arrayList2.add(new C1434605cj(str4, asString));
                    } else if (Intrinsics.areEqual(str4, "mentioned_by_user")) {
                        arrayList2.add(new C1434605cj(str4, ProfileManager.VERSION));
                    } else {
                        arrayList2.add(new C1434605cj(str4, "0"));
                    }
                }
            } else {
                arrayList2.add(new C1434605cj(str2, str3));
            }
        }
        return arrayList2;
    }

    public static final boolean LLJI(Conversation conversation) {
        Member member;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Map<String, String> ext;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!GroupConfigsManager.LJJLJLI(conversation) || conversation == null || !conversation.isMember() || (member = conversation.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        Member member2 = conversation.getMember();
        String str2 = null;
        if (member2 != null) {
            lValueOf = Long.valueOf(member2.getUid());
        } else {
            lValueOf = null;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null) {
            lValueOf2 = Long.valueOf(coreInfo.getCreatorUid());
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo != null && (ext = settingInfo.getExt()) != null && (str = ext.get("a:s_last_send_time")) != null) {
            lValueOf3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        } else {
            lValueOf3 = null;
        }
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(jCurrentTimeMillis2 / 1000);
        }
        if ((jCurrentTimeMillis2 / 1000) - lValueOf3.longValue() <= ImGroupOwnerActiveGuideDaySetting.LIZ() * 24 * 60 * 60) {
            return false;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt != null) {
            str2 = localExt.get("a:s_last_remind_group_owner_active");
        }
        if (jCurrentTimeMillis - C522410KUa.LJ(str2) <= ImGroupOwnerActiveGuideDaySetting.LIZ() * 86400000 || C332801At.LIZ().LIZ) {
            return false;
        }
        return true;
    }

    public static final boolean LLJLLL(Conversation conversation) {
        Integer numLIZ;
        Integer numLIZIZ;
        Integer numLIZ2;
        Integer numLIZIZ2;
        if (conversation == null) {
            return false;
        }
        int iIntValue = 20;
        int iIntValue2 = 3;
        if (LLILL(conversation)) {
            int iLIZIZ = C522410KUa.LIZIZ(0, LJJJJ(conversation));
            int memberCount = conversation.getMemberCount();
            C1748660vUr c1748660vUrLJ = ABIMIncentiveGroupConfig.LIZ().LJ();
            if (c1748660vUrLJ != null && (numLIZIZ2 = c1748660vUrLJ.LIZIZ()) != null) {
                iIntValue2 = numLIZIZ2.intValue();
            }
            if (memberCount < iIntValue2) {
                return false;
            }
            int memberCount2 = conversation.getMemberCount();
            C1748660vUr c1748660vUrLJ2 = ABIMIncentiveGroupConfig.LIZ().LJ();
            if (c1748660vUrLJ2 != null && (numLIZ2 = c1748660vUrLJ2.LIZ()) != null) {
                iIntValue = numLIZ2.intValue();
            }
            if (memberCount2 > iIntValue) {
                return false;
            }
            int[] iArrLIZ = ABIMIncentiveGroupConfig.LIZ().LIZ();
            if (iArrLIZ == null) {
                CreateGroupParams.Companion.getClass();
                iArrLIZ = CollectionsKt___CollectionsKt.toIntArray(CreateGroupParams.socialGroupTypes);
            }
            if (!ArraysKt___ArraysKt.contains(iArrLIZ, iLIZIZ)) {
                return false;
            }
        } else {
            int iLIZIZ2 = C522410KUa.LIZIZ(0, LJJJJ(conversation));
            int memberCount3 = conversation.getMemberCount();
            C1748660vUr c1748660vUrLIZLLL = ABIMIncentiveGroupConfig.LIZ().LIZLLL();
            if (c1748660vUrLIZLLL != null && (numLIZIZ = c1748660vUrLIZLLL.LIZIZ()) != null) {
                iIntValue2 = numLIZIZ.intValue();
            }
            if (memberCount3 < iIntValue2) {
                return false;
            }
            int memberCount4 = conversation.getMemberCount();
            C1748660vUr c1748660vUrLIZLLL2 = ABIMIncentiveGroupConfig.LIZ().LIZLLL();
            if (c1748660vUrLIZLLL2 != null && (numLIZ = c1748660vUrLIZLLL2.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            }
            if (memberCount4 > iIntValue) {
                return false;
            }
            int[] iArrLIZ2 = ABIMIncentiveGroupConfig.LIZ().LIZ();
            if (iArrLIZ2 == null) {
                CreateGroupParams.Companion.getClass();
                iArrLIZ2 = CollectionsKt___CollectionsKt.toIntArray(CreateGroupParams.socialGroupTypes);
            }
            if (!ArraysKt___ArraysKt.contains(iArrLIZ2, iLIZIZ2)) {
                return false;
            }
        }
        return true;
    }

    public static final IMConversation LLLF(Conversation conversation) {
        String name;
        long owner;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationType(conversation.getConversationType());
        iMConversation.setConversationId(conversation.getConversationId());
        iMConversation.setConversationShortId(conversation.getConversationShortId());
        iMConversation.setConversationMemberCount(conversation.getMemberCount());
        iMConversation.setStickTop(conversation.isStickTop());
        iMConversation.setMember(conversation.isMember());
        iMConversation.setConversationAvatar(C1754270vdu.LIZLLL().LJJII(conversation));
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        iMConversation.setConversationName(name);
        iMConversation.setFansGroup(LLD(conversation));
        iMConversation.setGroupType(Integer.parseInt(LJJJJ(conversation)));
        iMConversation.setNewGroupType(LJJLIIIJLLLLLLLZ(conversation));
        iMConversation.setGroupTypeMob(LJJJLZIJ(conversation));
        iMConversation.setNormalGroup(LLIL(conversation));
        ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
        if (coreInfo2 != null) {
            owner = coreInfo2.getOwner();
        } else {
            owner = 0;
        }
        iMConversation.setOwner(owner);
        iMConversation.setLastHintMsgTime(LJJLIIIJ(conversation));
        iMConversation.setGroupStatusValid(LLIIII(conversation));
        iMConversation.setStatus(conversation.getStatus());
        ConversationCoreInfo coreInfo3 = conversation.getCoreInfo();
        if (coreInfo3 != null) {
            iMConversation.setCoreInfo(coreInfo3);
        }
        return iMConversation;
    }

    public static final boolean LLJZIJLIL(Conversation conversation) {
        String conversationId;
        String conversationId2;
        String conversationId3;
        String conversationId4;
        String conversationId5;
        String conversationId6;
        if (conversation == null) {
            return false;
        }
        if (conversation.isThreadChat()) {
            conversation = C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId()));
        }
        if (conversation == null || !conversation.isGroupChat()) {
            return false;
        }
        if (!((Boolean) GroupOwnerABConstantsKt.LIZJ(conversation, GroupOwnerABConstantsKt.LJ)).booleanValue()) {
            IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation = ");
            if (conversation != null) {
                conversationId6 = conversation.getConversationId();
            } else {
                conversationId6 = null;
            }
            sb.append(conversationId6);
            sb.append(", supportThreadSend false, group owner abParam");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (!LJIILLIIL(conversation)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conversation = ");
            if (conversation != null) {
                conversationId5 = conversation.getConversationId();
            } else {
                conversationId5 = null;
            }
            sb2.append(conversationId5);
            sb2.append(", supportThreadSend false, rootConversation enableThreadStatus");
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        if (!ImThreadSetting.LIZ()) {
            IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("conversation = ");
            if (conversation != null) {
                conversationId4 = conversation.getConversationId();
            } else {
                conversationId4 = null;
            }
            sb3.append(conversationId4);
            sb3.append(", supportThreadSend false, ImThreadSetting supportThread");
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return false;
        }
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        if (c1838840xqJ.LIZJ().LJIIJ(conversation)) {
            IMModuleTag iMModuleTag4 = IMModuleTag.THREAD_INFO;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("conversation = ");
            if (conversation != null) {
                conversationId3 = conversation.getConversationId();
            } else {
                conversationId3 = null;
            }
            sb4.append(conversationId3);
            sb4.append(", supportThreadSend false, group invalid");
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            return false;
        }
        if (ArraysKt___ArraysKt.contains(new Integer[]{1, 2}, Integer.valueOf(c1838840xqJ.LIZJ().LJI(conversation)))) {
            IMModuleTag iMModuleTag5 = IMModuleTag.THREAD_INFO;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("conversation = ");
            if (conversation != null) {
                conversationId2 = conversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            sb5.append(conversationId2);
            sb5.append(", supportThreadSend false, group mute");
            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
            return false;
        }
        IMModuleTag iMModuleTag6 = IMModuleTag.THREAD_INFO;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("conversation = ");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb6.append(conversationId);
        sb6.append(", supportThreadSend true");
        IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb6), null);
        return true;
    }

    public static final void LJLIIIL(Conversation conversation, final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJIL(conversation, new Function1<List<? extends GeneralFloatingBarExtModel>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt$getSessionGroupLiveSchema$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends GeneralFloatingBarExtModel> list) {
                String strLJFF;
                Object next;
                List<? extends GeneralFloatingBarExtModel> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                Iterator<T> it2 = it.iterator();
                while (true) {
                    strLJFF = null;
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((GeneralFloatingBarExtModel) next).LIZJ() == 5) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                GeneralFloatingBarExtModel generalFloatingBarExtModel = (GeneralFloatingBarExtModel) next;
                if (generalFloatingBarExtModel != null) {
                    strLJFF = generalFloatingBarExtModel.LJFF();
                }
                callback.invoke(strLJFF);
                return Unit.INSTANCE;
            }
        });
    }

    public static final boolean LLJZ(Conversation conversation, Integer num) {
        if (!ImThreadSetting.LIZ()) {
            return false;
        }
        if (conversation == null) {
            if (num == null || num.intValue() != 3) {
                return false;
            }
            return true;
        }
        return conversation.isGroupChat();
    }

    public static final boolean LJI(Context context, Conversation conversation) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (conversation == null) {
            return false;
        }
        if (!conversation.isMember()) {
            C1745020vOz.LIZIZ(context, R.string.__res_0x7f11488a, 0, 12);
            return false;
        }
        if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversation)) {
            C1745020vOz.LIZIZ(context, R.string.__res_0x7f1140b0, 0, 12);
            return false;
        }
        if (conversation.isDissolved()) {
            C1745020vOz.LIZIZ(context, R.string.__res_0x7f114133, 0, 12);
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(Conversation conversation, String... labels) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(labels, "labels");
        for (String str : labels) {
            if (conversation.getLabelSet().contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LJIIJ(Conversation conversation, String str) {
        List<ChatBot> chatBots;
        if (conversation != null && str != null && (chatBots = conversation.getChatBots()) != null) {
            for (ChatBot chatBot : chatBots) {
                if (TextUtils.equals(String.valueOf(chatBot.getUid()), str) && chatBot.isAiDouble()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String LJJIIJ(Conversation conversation, String str) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str2;
        JsonObject jsonObjectLJ;
        JsonElement jsonElement;
        String asString;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str2 = ext.get("a:s_group_entry_limit")) == null || (jsonObjectLJ = UExKt.LJ(str2)) == null || (jsonElement = jsonObjectLJ.get(str)) == null || (asString = jsonElement.getAsString()) == null || asString.length() == 0) {
            return "0";
        }
        return asString;
    }

    public static final String LJJZZIII(Conversation conversation, boolean z) {
        if (conversation == null) {
            return null;
        }
        String strLJLI = LJLI(conversation);
        if (Long.valueOf(conversation.getRootMessageId()) == null || !C1748690vUu.LIZ(strLJLI)) {
            return null;
        }
        if (z) {
            Intrinsics.checkNotNull(strLJLI);
            return FormatExtensionKtKt.toJSONString(new RootMsgReportData(strLJLI, String.valueOf(conversation.getRootMessageId())));
        }
        Intrinsics.checkNotNull(strLJLI);
        return FormatExtensionKtKt.toJSONString(new RootMsgReportData(strLJLI, null));
    }

    public static final boolean LJLJJLL(long j, Conversation conversation) {
        List<ChatBot> chatBots;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            Iterator<T> it = chatBots.iterator();
            while (it.hasNext()) {
                Long uid = ((ChatBot) it.next()).getUid();
                if (uid != null && uid.longValue() == j) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJLLLLLL(Conversation conversation, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (conversation.isSingleChat()) {
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) conversationId, (CharSequence) uid, false, 2, (Object) null)) {
                return false;
            }
        }
        if (conversation.isGroupChat() && conversation.getCoreInfo() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LLFII(long j, Conversation conversation) {
        List<ChatBot> chatBots;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            for (ChatBot chatBot : chatBots) {
                Long uid = chatBot.getUid();
                if (uid != null && uid.longValue() == j && Intrinsics.areEqual(chatBot.getEnable(), Boolean.TRUE) && chatBot.isAiDouble()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLI(long j, Conversation conversation) {
        List<ChatBot> chatBots;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            for (ChatBot chatBot : chatBots) {
                Long uid = chatBot.getUid();
                if (uid != null && uid.longValue() == j && chatBot.isGroupAssistAIBot()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLJILJILJ(Conversation conversation, Message message) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJJLJ(conversation);
        if (!Intrinsics.areEqual(linkedHashMap.get("mentioned_by_user"), ProfileManager.VERSION) || !message.isBeenMentionedAnyway()) {
            if (Intrinsics.areEqual(linkedHashMap.get("send_by_group_owner"), ProfileManager.VERSION) && message.isGroupOwnerMessage().booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final void LLLI(Conversation conversation, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (conversation != null && conversation.getConversationId() != null) {
            Map<String, String> localExt = conversation.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            Map<String, String> localExt2 = conversation.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            synchronized (localExt2) {
                localExt.putAll(map);
            }
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1754620veT.LIZ(conversationId).LJJ(localExt, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIIIZZ(com.bytedance.im.core.model.Conversation r6, java.lang.String r7) {
        /*
            r5 = 0
            if (r6 != 0) goto L4
            return r5
        L4:
            if (r7 != 0) goto L7
            return r5
        L7:
            java.util.List r0 = r6.getChatBots()
            if (r0 == 0) goto L64
            java.util.Iterator r4 = r0.iterator()
        L11:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r3 = r4.next()
            com.bytedance.im.core.model.ChatBot r3 = (com.bytedance.im.core.model.ChatBot) r3
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "im_ai_double_state_check_opt"
            r2 = 1
            int r0 = r1.getIntValue(r0, r2)
            if (r0 != r2) goto L55
            java.lang.Long r0 = r3.getUid()
            if (r0 == 0) goto L52
            long r0 = r0.longValue()
        L34:
            boolean r0 = LLFII(r0, r6)
            if (r0 != 0) goto L40
            boolean r0 = r3.isAiDouble()
            if (r0 != 0) goto L62
        L40:
            r1 = 1
        L41:
            java.lang.Long r0 = r3.getUid()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = android.text.TextUtils.equals(r0, r7)
            if (r0 == 0) goto L11
            if (r1 == 0) goto L11
            return r2
        L52:
            r0 = 0
            goto L34
        L55:
            boolean r0 = r3.isAiDouble()
            if (r0 == 0) goto L40
            boolean r0 = LJIILL(r6)
            if (r0 == 0) goto L62
            goto L40
        L62:
            r1 = 0
            goto L41
        L64:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIIIIZZ(com.bytedance.im.core.model.Conversation, java.lang.String):boolean");
    }

    public static final IMUser LJIILIIL(Conversation conversation, String source) {
        IMUser iMUserLJIJJLI;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long jMax = 0;
        if (C1754620veT.LJ(conversation.getConversationId()) <= 0 || (iMUserLJIJJLI = LJIJJLI(conversation, source)) == null) {
            return null;
        }
        iMUserLJIJJLI.setStickTop(conversation.isStickTop());
        iMUserLJIJJLI.setType(1);
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage != null) {
            jMax = lastMessage.getCreatedAt();
        }
        if (conversation.isStickTop()) {
            jMax = Math.max(jMax, conversation.getUpdatedTime());
        }
        iMUserLJIJJLI.setFriendRecTime(jMax);
        iMUserLJIJJLI.setRecentContact(1);
        return iMUserLJIJJLI;
    }

    public static final IMUser LJIJJ(Conversation conversation, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (conversation != null && conversation.isSingleChat()) {
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            String strLJIJ = LJIJ(conversation);
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(jLJ);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = strLJIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(source);
            sb.append("-findSingleChatFromUser-cache");
            c0ff8.LIZJ(StringBuilderCache.release(sb));
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            return IMUserRepository.LJJ(c0ff8.LIZ);
        }
        return null;
    }

    public static final IMUser LJIJJLI(Conversation conversation, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (conversation != null && conversation.isSingleChat()) {
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            String strLJIJ = LJIJ(conversation);
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(jLJ);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = strLJIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(source);
            sb.append("-findSingleChatFromUser");
            c0ff8.LIZJ(StringBuilderCache.release(sb));
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            return IMUserRepository.LJJIFFI(c0ff8.LIZ);
        }
        return null;
    }

    public static final void LJJIJIIJI(Conversation conversation, final Function2<? super String, ? super String, Unit> callback) {
        ConversationCoreInfo coreInfo;
        ConversationCoreInfo coreInfo2;
        String secOwner;
        String string;
        String secOwner2;
        String conversationId;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = "";
        if (conversation == null) {
            callback.invoke("", "");
        } else if (conversation != null && conversation.getCoreInfo() != null && (((coreInfo = conversation.getCoreInfo()) == null || coreInfo.getOwner() != -1) && (coreInfo2 = conversation.getCoreInfo()) != null && (secOwner = coreInfo2.getSecOwner()) != null && secOwner.length() != 0)) {
            ConversationCoreInfo coreInfo3 = conversation.getCoreInfo();
            if (coreInfo3 == null || (string = Long.valueOf(coreInfo3.getOwner()).toString()) == null) {
                string = "";
            }
            ConversationCoreInfo coreInfo4 = conversation.getCoreInfo();
            if (coreInfo4 != null && (secOwner2 = coreInfo4.getSecOwner()) != null) {
                str = secOwner2;
            }
            callback.invoke(string, str);
            return;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            str = conversationId;
        }
        GroupMemberManager.LJIIZILJ(str, new Function1<IMMember, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt$getConversationOwnerUidAndSecUid$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
                IMMember iMMember2 = iMMember;
                if (iMMember2 != null) {
                    callback.invoke(String.valueOf(iMMember2.getUid()), iMMember2.getSecUid());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final DisplayTagSetting LJJIJIL(Conversation conversation, Set<DisplayTagSettingSource> sourceSet) {
        String conversationId;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(sourceSet, "sourceSet");
        DisplayTagSetting expireDefaultDisplayTagSetting = null;
        str = null;
        str = null;
        String str = null;
        if (sourceSet.contains(DisplayTagSettingSource.SETTING)) {
            if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                str = ext.get("a:display_tag");
            }
            expireDefaultDisplayTagSetting = (DisplayTagSetting) C0K4F.LIZIZ(DisplayTagSetting.class, str);
        }
        if (sourceSet.contains(DisplayTagSettingSource.DEFAULT) && expireDefaultDisplayTagSetting == null && (expireDefaultDisplayTagSetting = ImGroupMemberTagSetting.LIZ().getDefaultDisplayTagSetting()) == null) {
            expireDefaultDisplayTagSetting = C1748530vUe.LIZ;
        }
        if (sourceSet.contains(DisplayTagSettingSource.EXPIRE_DEFAULT)) {
            Set<String> set = GroupMemberTagHelper.LIZ;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            if (GroupMemberTagHelper.LJFF(conversationId, expireDefaultDisplayTagSetting) && (expireDefaultDisplayTagSetting = ImGroupMemberTagSetting.LIZ().getExpireDefaultDisplayTagSetting()) == null) {
                expireDefaultDisplayTagSetting = C1748530vUe.LIZIZ;
            }
        }
        if (expireDefaultDisplayTagSetting == null) {
            return new DisplayTagSetting("", "", "", "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
        }
        return expireDefaultDisplayTagSetting;
    }

    public static final void LJJIL(Conversation conversation, final Function1<? super List<GeneralFloatingBarExtModel>, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable.create(new AOSubscribeS763S0100000_12(conversation, 12)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<List<? extends GeneralFloatingBarExtModel>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt$getFloatingBarsExtData$ob$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends GeneralFloatingBarExtModel> list) {
                List<? extends GeneralFloatingBarExtModel> list2 = list;
                Function1<List<GeneralFloatingBarExtModel>, Unit> function1 = callback;
                Intrinsics.checkNotNull(list2);
                function1.invoke(list2);
                return Unit.INSTANCE;
            }
        }, 163), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt$getFloatingBarsExtData$ob$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(CollectionsKt__CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
        }, 163));
    }

    public static final boolean LLFZ(long j, Conversation conversation) {
        List<ChatBot> chatBots;
        if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
            for (ChatBot chatBot : chatBots) {
                Long uid = chatBot.getUid();
                if (uid != null && uid.longValue() == j && Intrinsics.areEqual(chatBot.getEnable(), Boolean.TRUE) && (chatBot.isAiDouble() || chatBot.isGroupAssistAIBot())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLJILJIL(Conversation conversation, boolean z) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && !conversation.isSingleChat()) {
            return false;
        }
        if (z && !C1754270vdu.LJ().isSingleFormatAdaptEnable()) {
            return false;
        }
        IMUser iMUserLJIJJ = null;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:client_chat_type");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ChatRoomEnterType.TypeFormatSingle.getValue())) {
            return true;
        }
        if (conversation != null) {
            iMUserLJIJJ = LJIJJ(conversation, "isSingleFormatChat-cache");
        }
        return IMUserExtKt.LJFF(iMUserLJIJJ, z);
    }

    public static final void LLJJJJ(Conversation conversation, boolean z) {
        String string;
        if (LLILZ(conversation)) {
            if (z) {
                string = C1838840xqJ.LIZIZ.LJFF().LJIIJ();
            } else {
                string = C1838840xqJ.LIZIZ.LJFF().LJIL();
            }
        } else if (LLJJ(conversation)) {
            if (z) {
                string = C1838840xqJ.LIZIZ.LJFF().LJJI();
            } else {
                string = C1838840xqJ.LIZIZ.LJFF().LJ();
            }
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c5d);
            Intrinsics.checkNotNull(string);
        }
        C1745020vOz.LIZJ(C1740710vI2.LIZJ(), string, 12);
    }

    public static Observable LJJIFFI(Conversation conversation, Function1 function1) {
        Boolean bool = Boolean.FALSE;
        if (conversation == null) {
            Observable observableError = Observable.error(new Exception("this is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        List<ChatBot> chatBots = conversation.getChatBots();
        if (chatBots != null) {
            final ArrayList arrayList = new ArrayList();
            for (Object obj : chatBots) {
                if (function1 != null) {
                    Intrinsics.checkNotNull(obj);
                    if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    }
                }
                arrayList.add(obj);
            }
            if (!arrayList.isEmpty()) {
                Observable observableSubscribeOn = Observable.create(new AOSubscribeS360S0200000_8(arrayList, bool, 0)).map(new AFunctionS452S0100000_19((Function1) new Function1<List<? extends IMUser>, List<IMUser>>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt$getAIImUser$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMUser> invoke(List<? extends IMUser> list) {
                        String string;
                        List<? extends IMUser> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (IMUser iMUser : list2) {
                            String uid = iMUser.getUid();
                            if (uid != null) {
                                linkedHashMap.put(uid, iMUser);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        List<ChatBot> list3 = arrayList;
                        if (list3 != null) {
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                Long uid2 = ((ChatBot) it.next()).getUid();
                                if (uid2 != null) {
                                    string = uid2.toString();
                                } else {
                                    string = null;
                                }
                                Object obj2 = linkedHashMap.get(string);
                                if (obj2 != null) {
                                    arrayList2.add(obj2);
                                }
                            }
                        }
                        return arrayList2;
                    }
                }, 21)).subscribeOn(ImThreadManager.LIZLLL());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }
        }
        Observable observableError2 = Observable.error(new Exception("chat bot is null"));
        Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
        return observableError2;
    }

    public static final void LJJII(final Conversation conversation, Boolean bool, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (conversation == null) {
            callback.invoke(null);
            return;
        }
        if (!ImGroupSupportAiSetting.INSTANCE.isEnable()) {
            callback.invoke(null);
        } else if (conversation.getChatBots() != null && !conversation.getChatBots().isEmpty()) {
            ImTask.callInBackground("ConversationExt_getAllAIImUser", new ACallableS106S0200000_8(conversation, bool, 2)).continueWith(new Continuation() { // from class: X.02hJ
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    String string;
                    List<IMUser> list;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (task != null && (list = (List) task.getResult()) != null) {
                        for (IMUser iMUser : list) {
                            String uid = iMUser.getUid();
                            if (uid != null) {
                                linkedHashMap.put(uid, iMUser);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    List<ChatBot> chatBots = conversation.getChatBots();
                    if (chatBots != null) {
                        Iterator<T> it = chatBots.iterator();
                        while (it.hasNext()) {
                            Long uid2 = ((ChatBot) it.next()).getUid();
                            if (uid2 != null) {
                                string = uid2.toString();
                            } else {
                                string = null;
                            }
                            Object obj = linkedHashMap.get(string);
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    return callback.invoke(arrayList);
                }
            }, Task.UI_THREAD_EXECUTOR, null);
        } else {
            callback.invoke(null);
        }
    }

    public static final void LJFF(List list, Conversation conversation, IRequestListener iRequestListener) {
        JsonObject jsonObject;
        Map<String, String> linkedHashMap;
        Map<String, String> ext;
        String str;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            IMLog.i("list is empty");
            iRequestListener.onSuccess(conversation);
            return;
        }
        if (conversation.getSettingInfo() == null) {
            IMLog.i("settingInfo is null, error conv!");
            return;
        }
        Map<String, String> ext2 = conversation.getSettingInfo().getExt();
        if (ext2 == null || (str = ext2.get("a:push_part_disable_config")) == null || (jsonObject = UExKt.LJ(str)) == null) {
            jsonObject = new JsonObject();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1434605cj c1434605cj = (C1434605cj) it.next();
            jsonObject.addProperty(c1434605cj.LIZ, c1434605cj.LIZIZ);
        }
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null || linkedHashMap.isEmpty()) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("a:push_part_disable_config", jsonObject.toString());
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1754620veT.LIZ(conversationId).LJIILLIIL(linkedHashMap, iRequestListener);
    }

    public static final void LLLFZ(Conversation conversation, String k, String str, RunnableC558340LoL runnableC558340LoL) {
        Intrinsics.checkNotNullParameter(k, "k");
        if (conversation != null && conversation.getConversationId() != null) {
            Map<String, String> localExt = conversation.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            localExt.put(k, str);
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1754620veT.LIZ(conversationId).LJJ(localExt, C1748690vUu.LIZLLL(new ALambdaS896S0100000_12(runnableC558340LoL, 428), null, 2));
        }
    }

    public static final void LLLII(Conversation conversation, String key, String value, boolean z) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = conversation.getLocalKV().get(key);
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, value)) {
            return;
        }
        Map<String, String> localKV = conversation.getLocalKV();
        Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
        localKV.put(key, value);
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1754620veT.LIZ(conversationId).LJIJ(key, value, null, z);
    }

    public static final void LLLIIII(Conversation conversation, String str, String str2, IRequestListener<Conversation> iRequestListener) {
        Map<String, String> linkedHashMap;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if (TextUtils.isEmpty(str)) {
            IMLog.LIZJ("the key is empty");
            return;
        }
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(str, str2);
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1754620veT.LIZ(conversationId).LJIILLIIL(linkedHashMap, iRequestListener);
    }

    public static final void LLJJLIIIJLLLLLLLZ(Conversation conversation, Activity activity, List list, String str) {
        Long lValueOf;
        String strLJIIJJI;
        String str2;
        String str3;
        String str4;
        String str5 = ProfileManager.VERSION;
        if (conversation != null) {
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (coreInfo != null) {
                lValueOf = Long.valueOf(coreInfo.getOwner());
            } else {
                lValueOf = null;
                if (conversation == null) {
                    return;
                }
            }
            String conversationId = conversation.getConversationId();
            if (Long.valueOf(conversation.getConversationShortId()) != null && conversationId != null && conversationId.length() != 0 && lValueOf != null && lValueOf.longValue() > 0) {
                C1501300p3t.LIZ(5, conversationId);
                C1501300p3t.LIZLLL(conversationId);
                try {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("conversation_id", conversationId);
                    strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "rcon24", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 12);
                    strLJIIJJI = "";
                }
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("owner_id", lValueOf.toString()).appendQueryParameter(MiPushMessage.KEY_EXTRA, strLJIIJJI).appendQueryParameter("object_id", conversationId).appendQueryParameter("report_type", "live_im");
                if (!IMAbReportBtnOptimizeExperiment.LJ(null, conversationId)) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("long_press_entrance", str2);
                if (!IMAbReportBtnOptimizeExperiment.LIZLLL(null, conversationId)) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("multi_select_entrance", str3);
                if (!IMAbReportBtnOptimizeExperiment.LIZIZ(null, conversationId)) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("optimize_report_page", str4);
                if (!IMAbReportBtnOptimizeExperiment.LIZJ(conversation, null)) {
                    str5 = "0";
                }
                Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("detail_page_entrance", str5);
                if (C1748690vUu.LIZIZ(list) && conversation != null) {
                    Intrinsics.checkNotNull(list);
                    builderAppendQueryParameter5.appendQueryParameter("im_messages", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(370), 30, null));
                }
                if (str != null) {
                    builderAppendQueryParameter5.appendQueryParameter("event_params", str);
                }
                InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
                Intrinsics.checkNotNull(builderAppendQueryParameter5);
                securityCompliance.LIZIZ(activity, builderAppendQueryParameter5);
            }
        }
    }

    public static final boolean LLJLILLLLZIIL(Conversation conversation, Activity activity, List<Long> list, String str) {
        String conversationId;
        Long lValueOf;
        Long lValueOf2;
        ArrayList arrayList;
        String strLJIIJJI;
        String string;
        String str2;
        String str3;
        String str4;
        Long lValueOf3;
        Conversation conversationLJI;
        ConversationCoreInfo coreInfo;
        String str5 = "";
        String str6 = ProfileManager.VERSION;
        String strJoinToString$default = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            conversationId = null;
            lValueOf = null;
        }
        boolean z = false;
        if (lValueOf == null || conversationId == null || conversationId.length() == 0) {
            return false;
        }
        if (conversation != null && (lValueOf3 = Long.valueOf(conversation.getRootConversationShortId())) != null && (conversationLJI = C1723450uqC.LIZ().LJI(lValueOf3)) != null && (coreInfo = conversationLJI.getCoreInfo()) != null) {
            lValueOf2 = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf2 = null;
        }
        C1501300p3t.LIZ(3, conversationId);
        C1501300p3t.LIZLLL(conversationId);
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                long jLongValue = ((Number) obj).longValue();
                if (conversation == null || jLongValue != conversation.getRootMessageId()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("conversation_id", conversationId);
            strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "rthcha3", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            strLJIIJJI = "";
        }
        Uri.Builder builder = new Uri.Builder();
        if (lValueOf2 == null || (string = lValueOf2.toString()) == null) {
            string = "";
        }
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("owner_id", string).appendQueryParameter(MiPushMessage.KEY_EXTRA, strLJIIJJI);
        String string2 = lValueOf.toString();
        if (string2 != null) {
            str5 = string2;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("object_id", str5).appendQueryParameter("is_discussion_group", ProfileManager.VERSION).appendQueryParameter("report_type", "im_group");
        if (!IMAbReportBtnOptimizeExperiment.LJ(null, conversationId)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("long_press_entrance", str2);
        if (!IMAbReportBtnOptimizeExperiment.LIZLLL(null, conversationId)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("multi_select_entrance", str3);
        if (!IMAbReportBtnOptimizeExperiment.LIZIZ(null, conversationId)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("optimize_report_page", str4);
        if (!IMAbReportBtnOptimizeExperiment.LIZJ(conversation, null)) {
            str6 = "0";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("detail_page_entrance", str6);
        if (C1748690vUu.LIZIZ(arrayList) && conversation != null) {
            if (arrayList != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(372), 30, null);
            }
            builderAppendQueryParameter6.appendQueryParameter("im_messages", strJoinToString$default);
        }
        if (conversation != null) {
            if (list != null && CollectionsKt___CollectionsKt.contains(list, Long.valueOf(conversation.getRootMessageId()))) {
                z = true;
            }
            String strLJJZZIII = LJJZZIII(conversation, z);
            if (strLJJZZIII != null) {
                builderAppendQueryParameter6.appendQueryParameter("root_msg", strLJJZZIII);
            }
        }
        if (str != null) {
            builderAppendQueryParameter6.appendQueryParameter("event_params", str);
        }
        InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
        Intrinsics.checkNotNull(builderAppendQueryParameter6);
        securityCompliance.LIZIZ(activity, builderAppendQueryParameter6);
        return true;
    }

    public static final boolean LLJL(Conversation conversation, Activity activity, List<Long> list, String str, String str2) {
        Long lValueOf;
        String conversationId;
        Long lValueOf2;
        String strLJIIJJI;
        String str3;
        String str4;
        String str5;
        ConversationCoreInfo coreInfo;
        String str6 = "";
        String str7 = ProfileManager.VERSION;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
            if (conversation == null) {
                conversationId = null;
                lValueOf2 = null;
            }
            if (lValueOf2 != null || conversationId == null || conversationId.length() == 0 || lValueOf == null || lValueOf.longValue() <= 0) {
                return false;
            }
            C1501300p3t.LIZ(3, conversationId);
            C1501300p3t.LIZLLL(conversationId);
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("conversation_id", conversationId);
                strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "rgrcha3", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                strLJIIJJI = "";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("owner_id", lValueOf.toString()).appendQueryParameter(MiPushMessage.KEY_EXTRA, strLJIIJJI).appendQueryParameter("object_id", conversationId).appendQueryParameter("report_type", "im_group");
            if (!IMAbReportBtnOptimizeExperiment.LJ(null, conversationId)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("long_press_entrance", str3);
            if (!IMAbReportBtnOptimizeExperiment.LIZLLL(null, conversationId)) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("multi_select_entrance", str4);
            if (str2 != null) {
                str6 = str2;
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("enter_from", str6);
            if (!IMAbReportBtnOptimizeExperiment.LIZIZ(null, conversationId)) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("optimize_report_page", str5);
            if (!IMAbReportBtnOptimizeExperiment.LIZJ(conversation, null)) {
                str7 = "0";
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("detail_page_entrance", str7);
            if (C1748690vUu.LIZIZ(list) && conversation != null) {
                Intrinsics.checkNotNull(list);
                builderAppendQueryParameter6.appendQueryParameter("im_messages", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(371), 30, null));
            }
            if (str != null) {
                builderAppendQueryParameter6.appendQueryParameter("event_params", str);
            }
            InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
            Intrinsics.checkNotNull(builderAppendQueryParameter6);
            securityCompliance.LIZIZ(activity, builderAppendQueryParameter6);
            return true;
        }
        conversationId = conversation.getConversationId();
        lValueOf2 = Long.valueOf(conversation.getConversationShortId());
        if (lValueOf2 != null) {
        }
        return false;
    }

    public static final boolean LLJJJJLIIL(Conversation conversation, Activity activity, IMUser iMUser, String str, Integer num, List<Long> list, String str2, String str3) {
        String conversationId;
        Long lValueOf;
        String uid;
        String strLJIIJJI;
        String str4;
        String str5;
        String str6;
        String str7 = ProfileManager.VERSION;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            conversationId = null;
            lValueOf = null;
        }
        if (iMUser == null || (uid = iMUser.getUid()) == null || uid.length() == 0 || conversationId == null || conversationId.length() == 0 || lValueOf == null || lValueOf.longValue() <= 0) {
            return false;
        }
        C1501300p3t.LIZLLL(conversationId);
        C1501300p3t.LIZ(num, conversationId);
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("conversation_id", conversationId);
            jsonObject.addProperty("unique_id", str);
            jsonObject.addProperty("is_blocked", Boolean.valueOf(iMUser.isBlock()));
            strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "rcha3", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            strLJIIJJI = "";
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("owner_id", iMUser.getUid()).appendQueryParameter("report_type", "im").appendQueryParameter(MiPushMessage.KEY_EXTRA, strLJIIJJI).appendQueryParameter("object_id", lValueOf.toString());
        if (!IMAbReportBtnOptimizeExperiment.LJ(iMUser, conversationId)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("long_press_entrance", str4);
        if (!IMAbReportBtnOptimizeExperiment.LIZLLL(iMUser, conversationId)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("multi_select_entrance", str5);
        if (!IMAbReportBtnOptimizeExperiment.LIZIZ(iMUser, conversationId)) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("optimize_report_page", str6);
        if (!IMAbReportBtnOptimizeExperiment.LIZJ(conversation, iMUser)) {
            str7 = "0";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("detail_page_entrance", str7);
        if (C1748690vUu.LIZIZ(list) && conversation != null) {
            Intrinsics.checkNotNull(list);
            builderAppendQueryParameter5.appendQueryParameter("im_messages", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(369), 30, null));
        }
        if (str2 != null) {
            builderAppendQueryParameter5.appendQueryParameter("enter_from", str2);
        }
        if (str3 != null) {
            builderAppendQueryParameter5.appendQueryParameter("event_params", str3);
        }
        InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
        Intrinsics.checkNotNull(builderAppendQueryParameter5);
        securityCompliance.LIZIZ(activity, builderAppendQueryParameter5);
        return true;
    }
}
