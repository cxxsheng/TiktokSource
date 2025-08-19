package com.ss.android.ugc.aweme.im.utils;

import X.C0FF8;
import X.C1712170uY0;
import X.C1712460uYT;
import X.C1717510ugc;
import X.C1723450uqC;
import X.C1724620us5;
import X.C1724660us9;
import X.C1740710vI2;
import X.C1743660vMn;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1854550yFe;
import X.C1858710yMM;
import X.C366501Ns;
import X.C553540Lgb;
import X.C558280LoF;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.readedpage.DmReportMessageResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public abstract class SendMessageSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendMessageSource[] $VALUES;
    public static final SendMessageSource PROPERTY_CHANGE;
    public static final SendMessageSource REAL_MESSAGE;

    public SendMessageSource() {
        throw null;
    }

    public static EnumEntries<SendMessageSource> getEntries() {
        return $ENTRIES;
    }

    public void beforeReport(Message message, String enterMethod, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    public Map<String, String> makeExtraParam(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return null;
    }

    public boolean shouldReport(String messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        return true;
    }

    public abstract String transformMessageType(String str);

    public static SendMessageSource[] values() {
        return (SendMessageSource[]) $VALUES.clone();
    }

    static {
        SendMessageSource sendMessageSource = new SendMessageSource("REAL_MESSAGE", 0) { // from class: com.ss.android.ugc.aweme.im.utils.SendMessageSource.REAL_MESSAGE
            @Override // com.ss.android.ugc.aweme.im.utils.SendMessageSource
            public String transformMessageType(String str) {
                return str;
            }

            @Override // com.ss.android.ugc.aweme.im.utils.SendMessageSource
            public boolean shouldReport(String messageType) {
                Intrinsics.checkNotNullParameter(messageType, "messageType");
                if (TextUtils.equals(messageType, "greet_emoji")) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.utils.SendMessageSource
            public Map<String, String> makeExtraParam(Message message, BaseContent baseContent) {
                boolean z;
                Object obj;
                Object obj2;
                Object obj3;
                String str;
                String str2;
                int size;
                int size2;
                Member member;
                boolean z2;
                GroupMemberClubTagModel clubInfo;
                Integer level;
                GroupMemberFansValueTagModel fansValueInfo;
                List<GroupMemberLabelStruct> fansTagsList;
                C1724620us5 c1724620us5;
                Intrinsics.checkNotNullParameter(message, "message");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (message.getLocalExt() != null && message.getLocalExt().containsKey("key_resend")) {
                    z = true;
                } else {
                    z = false;
                }
                String str3 = ProfileManager.VERSION;
                if (!z) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_resend", obj);
                if (baseContent instanceof ShareMiniAppContent) {
                    String contentType = ((ShareMiniAppContent) baseContent).getContentType();
                    if (contentType == null) {
                        contentType = "";
                    }
                    linkedHashMap.put("content_type", contentType);
                }
                String strLJJIIZ = C1854550yFe.LJJIIZ(message.getConversationId());
                C1724660us9 c1724660us9LIZ = C1743660vMn.LIZ(message);
                Integer level2 = null;
                if (TextUtils.isEmpty(strLJJIIZ)) {
                    if ((c1724660us9LIZ instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us9LIZ) != null) {
                        strLJJIIZ = c1724620us5.LJIILL;
                    } else {
                        strLJJIIZ = null;
                    }
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
                    if (strLJJJLZIJ.length() > 0) {
                        linkedHashMap.put("group_type", strLJJJLZIJ);
                    }
                    if (ConversationExtKt.LJZ(conversationLJII)) {
                        linkedHashMap.put("circle_name", ConversationExtKt.LJJIJ(conversationLJII));
                    }
                    linkedHashMap.put("group_create_type", ConversationExtKt.LJJJJI(conversationLJII));
                }
                if (C558280LoF.LJI(C553540Lgb.LIZ(conversationLJII))) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_chat_background", obj2);
                long sender = message.getSender();
                message.getSecSender();
                String conversationId = message.getConversationId();
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                Intrinsics.checkNotNull(conversationId);
                IMMember iMMemberLJI = GroupMemberManager.LJI(sender, conversationId, "report");
                if (iMMemberLJI != null) {
                    Member member2 = iMMemberLJI.getMember();
                    if ((member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) || ((member = iMMemberLJI.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ConversationExtKt.LIZJ(conversationLJII)) {
                        linkedHashMap.put("is_loyal_fans", "0");
                        linkedHashMap.put("is_live_fans", "0");
                        linkedHashMap.put("is_live_member", "0");
                        linkedHashMap.put("is_shopping_member", "0");
                        if (!z2 && (fansValueInfo = iMMemberLJI.getFansValueInfo()) != null && (fansTagsList = fansValueInfo.getFansTagsList()) != null) {
                            Iterator<T> it = fansTagsList.iterator();
                            while (it.hasNext()) {
                                int type = ((GroupMemberLabelStruct) it.next()).getType();
                                if (type == LabelType.HighValueFan.getValue()) {
                                    linkedHashMap.put("is_loyal_fans", ProfileManager.VERSION);
                                } else if (type == LabelType.LiveFans.getValue()) {
                                    linkedHashMap.put("is_live_fans", ProfileManager.VERSION);
                                } else if (type == LabelType.WebcastSubscribe.getValue()) {
                                    linkedHashMap.put("is_live_member", ProfileManager.VERSION);
                                } else if (type == LabelType.EcomSubscribe.getValue()) {
                                    linkedHashMap.put("is_shopping_member", ProfileManager.VERSION);
                                }
                            }
                        }
                    } else {
                        GroupMemberClubTagModel clubInfo2 = iMMemberLJI.getClubInfo();
                        if ((clubInfo2 == null || (level = clubInfo2.getLevel()) == null || level.intValue() != 0) && (clubInfo = iMMemberLJI.getClubInfo()) != null) {
                            level2 = clubInfo.getLevel();
                        }
                        linkedHashMap.put("fansclub_level", String.valueOf(level2));
                    }
                }
                if (strLJJIIZ != null) {
                    linkedHashMap.put("process_id", strLJJIIZ);
                }
                long jLJ = C1754620veT.LJ(message.getConversationId());
                if (message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                    c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(message.getConversationId());
                    c0ff8.LIZ.LJ = "makeExtraParam";
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                    if (iMUserLJJIFFI != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(iMUserLJJIFFI.getFollowStatus());
                        sb.append("");
                        linkedHashMap.put("relation_tag", StringBuilderCache.release(sb));
                        String roleTag = iMUserLJJIFFI.getRoleTag();
                        if (roleTag == null || roleTag.length() <= 0) {
                            str3 = "0";
                        }
                        linkedHashMap.put("is_office", str3);
                    } else {
                        linkedHashMap.put("relation_tag", GeckoXAdapter.INVALID_BUCKET_ID);
                    }
                } else if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    boolean zIsSingleMentioningMsgForSending = message.isSingleMentioningMsgForSending();
                    boolean zIsBatchMentioningMsgForSending = message.isBatchMentioningMsgForSending();
                    if (zIsSingleMentioningMsgForSending) {
                        if (zIsBatchMentioningMsgForSending) {
                            str2 = "4";
                        } else {
                            str2 = "3";
                        }
                    } else if (!zIsBatchMentioningMsgForSending) {
                        str2 = "0";
                    } else {
                        str2 = "2";
                    }
                    linkedHashMap.put("is_at_message", str2);
                    List<Long> singleMentionIdsForSending = message.getSingleMentionIdsForSending();
                    if (singleMentionIdsForSending != null) {
                        size = singleMentionIdsForSending.size();
                    } else {
                        size = 0;
                    }
                    List<Integer> batchMentionIdsForSending = message.getBatchMentionIdsForSending();
                    if (batchMentionIdsForSending != null) {
                        size2 = batchMentionIdsForSending.size();
                    } else {
                        size2 = 0;
                    }
                    linkedHashMap.put("at_cnt", String.valueOf(size + size2));
                    String strLJL = ConversationExtKt.LJL(conversationLJII);
                    if (strLJL == null || strLJL.length() <= 0) {
                        str3 = "0";
                    }
                    linkedHashMap.put("is_office", str3);
                } else if (message.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversationLJII != null) {
                    if (!conversationLJII.isStickTop()) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_on_top", obj3);
                    if (!conversationLJII.isMute()) {
                        str3 = "0";
                    }
                    linkedHashMap.put("is_not_disturb", str3);
                    int i = C1858710yMM.LIZ;
                    if (C1858710yMM.LIZ(conversationLJII.getRole())) {
                        str = "audience";
                    } else {
                        str = "manager";
                    }
                    linkedHashMap.put("user_role", str);
                }
                if (baseContent instanceof AudioContent) {
                    linkedHashMap.put("voice_duration", String.valueOf(((AudioContent) baseContent).duration));
                }
                return linkedHashMap;
            }
        };
        REAL_MESSAGE = sendMessageSource;
        SendMessageSource sendMessageSource2 = new SendMessageSource("PROPERTY_CHANGE", 1) { // from class: com.ss.android.ugc.aweme.im.utils.SendMessageSource.PROPERTY_CHANGE
            @Override // com.ss.android.ugc.aweme.im.utils.SendMessageSource
            public String transformMessageType(String str) {
                return "fast_emoji";
            }

            @Override // com.ss.android.ugc.aweme.im.utils.SendMessageSource
            public void beforeReport(Message message, String enterMethod, Map<String, String> map) {
                C1712460uYT c1712460uYT;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                String uuid = message.getUuid();
                if (IMExtensionsKt.isNonNullOrEmpty(uuid)) {
                    ConcurrentHashMap<String, C1712460uYT> concurrentHashMap = DmReportMessageResponse.LIZ;
                    C1712460uYT c1712460uYT2 = concurrentHashMap.get(uuid);
                    if (c1712460uYT2 != null) {
                        c1712460uYT = C1712460uYT.LIZ(c1712460uYT2, enterMethod, SystemClock.uptimeMillis(), null, 9);
                    } else {
                        c1712460uYT = new C1712460uYT(message, enterMethod, SystemClock.uptimeMillis(), map);
                    }
                    concurrentHashMap.put(uuid, c1712460uYT);
                }
            }
        };
        PROPERTY_CHANGE = sendMessageSource2;
        SendMessageSource[] sendMessageSourceArr = {sendMessageSource, sendMessageSource2};
        $VALUES = sendMessageSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendMessageSourceArr);
    }

    public static SendMessageSource valueOf(String str) {
        return (SendMessageSource) Enum.valueOf(SendMessageSource.class, str);
    }

    public SendMessageSource(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public final Map<String, String> makeParams(Message message, BaseContent baseContent, String str, String str2) {
        C1724620us5 c1724620us5;
        boolean z;
        Object obj;
        Object obj2;
        String str3;
        String str4;
        String str5;
        String str6;
        C1724620us5 c1724620us52;
        String str7;
        String str8;
        Object obj3;
        String str9;
        C1724620us5 c1724620us53;
        String str10;
        Object obj4;
        Object obj5;
        C1724620us5 c1724620us54;
        String string;
        C1724620us5 c1724620us55;
        Map<String, String> map;
        Map<String, String> map2;
        C1724620us5 c1724620us56;
        Map<String, String> map3;
        Object obj6;
        Object obj7;
        C1724620us5 c1724620us57;
        Map<String, String> map4;
        String str11;
        Object obj8;
        String str12;
        String enterMethod = str2;
        String str13 = "message";
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("chat_type", C1712170uY0.LIZ(message));
        linkedHashMap.put("conversation_id", message.getConversationId());
        C1724660us9 c1724660us9LIZ = C1743660vMn.LIZ(message);
        boolean z2 = c1724660us9LIZ instanceof C1724620us5;
        String str14 = null;
        if (z2) {
            c1724620us5 = (C1724620us5) c1724660us9LIZ;
        } else {
            c1724620us5 = null;
        }
        if (c1724620us5 != null && c1724620us5.LJIILLIIL) {
            z = true;
        } else {
            z = false;
        }
        String str15 = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_stranger", obj);
        if (c1724660us9LIZ != null && (str12 = c1724660us9LIZ.LIZ) != null) {
            str13 = str12;
        }
        linkedHashMap.put("enter_from", str13);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII == null || true != conversationLJII.isStickTop()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_top_chat", obj2);
        if (z2 && (c1724620us57 = (C1724620us5) c1724660us9LIZ) != null && (map4 = c1724620us57.LJIJI) != null && (str11 = map4.get("recent_share_con_ids")) != null) {
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) str11, (CharSequence) conversationId, false, 2, (Object) null)) {
                obj8 = "0";
            } else {
                obj8 = ProfileManager.VERSION;
            }
            linkedHashMap.put("recent_share", obj8);
        }
        if (conversationLJII != null && ConversationExtKt.LLJJIJI(conversationLJII)) {
            if (!IMExtensionsKt.isNonNullOrEmpty(C1754270vdu.LJI().LJJIIJZLJL(conversationLJII))) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_box_first_label", obj6);
            if (!IMExtensionsKt.isNonNullOrEmpty(C1754270vdu.LJI().LJJIIZI(conversationLJII))) {
                obj7 = "0";
            } else {
                obj7 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_box_second_label", obj7);
        }
        if (c1724660us9LIZ == null || (str3 = c1724660us9LIZ.LIZJ) == null) {
            str3 = "";
        }
        linkedHashMap.put("previous_page", str3);
        if (z2 && (c1724620us56 = (C1724620us5) c1724660us9LIZ) != null && (map3 = c1724620us56.LJJIFFI) != null) {
            PlatformAbility.LIZIZ.getCommonFeed().LJJIIJZLJL();
            str14 = map3.get("lpp_create_group_enter_method");
        }
        if (str14 != null) {
            linkedHashMap.put("enter_method", str14);
        } else {
            Map<String, String> ext = message.getExt();
            if (ext != null) {
                str4 = ext.get("key_enter_method");
            } else {
                str4 = null;
            }
            if (!TextUtils.isEmpty(str4)) {
                Map<String, String> ext2 = message.getExt();
                if (ext2 != null && (str6 = ext2.get("key_enter_method")) != null) {
                    enterMethod = str6;
                }
                linkedHashMap.put("enter_method", enterMethod);
            } else {
                if (c1724660us9LIZ != null && (str5 = c1724660us9LIZ.LIZIZ) != null) {
                    enterMethod = str5;
                }
                linkedHashMap.put("enter_method", enterMethod);
            }
        }
        if (z2) {
            c1724620us52 = (C1724620us5) c1724660us9LIZ;
        } else {
            c1724620us52 = null;
        }
        if (c1724620us52 != null && (map2 = c1724620us52.LJJIFFI) != null) {
            str7 = map2.get("postscript_enter_method");
        } else {
            str7 = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str7) && (baseContent instanceof TextContent)) {
            if (z2 && (c1724620us55 = (C1724620us5) c1724660us9LIZ) != null && (map = c1724620us55.LJJIFFI) != null) {
                string = FormatExtensionKtKt.getString(map, "postscript_enter_method");
            } else {
                string = null;
            }
            linkedHashMap.put("enter_method", string);
        }
        if (z2 && (c1724620us54 = (C1724620us5) c1724660us9LIZ) != null) {
            str8 = c1724620us54.LJJIJIL;
        } else {
            str8 = null;
        }
        linkedHashMap.put("is_with_create_group", str8);
        String strTransformMessageType = transformMessageType(str);
        if (strTransformMessageType != null) {
            if (!TextUtils.isEmpty(strTransformMessageType)) {
                linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, strTransformMessageType);
            }
            if (C1717510ugc.LIZJ(str, C1740710vI2.LIZJ(), message)) {
                linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "system_emoji");
            }
        }
        if (!ConversationExtKt.LLJJIJI(C1723450uqC.LIZ().LJII(message.getConversationId()))) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("from_stranger_box", obj3);
        long jLJ = C1754620veT.LJ(message.getConversationId());
        if (jLJ > 0) {
            linkedHashMap.put("to_user_id", String.valueOf(jLJ));
            IImContactService contactService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getContactService();
            String strValueOf = String.valueOf(jLJ);
            Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
            ConversationExtKt.LJIJI(message.getConversationId());
            contactService.LJJLIIIJILLIZJL(strValueOf);
            if (message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(message.getConversationId());
                c0ff8.LIZ.LJ = "makeExtraParam";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                if (iMUserLJJIFFI != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iMUserLJJIFFI.getFollowStatus());
                    sb.append("");
                    linkedHashMap.put("relation_tag", StringBuilderCache.release(sb));
                    String uid = iMUserLJJIFFI.getUid();
                    if (C366501Ns.LIZIZ.LIZ() && uid != null) {
                        if (!PlatformAbility.LIZIZ.getFriends().LJJIJIIJIL(uid)) {
                            obj5 = "0";
                        } else {
                            obj5 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_friend", obj5);
                    }
                } else {
                    linkedHashMap.put("relation_tag", GeckoXAdapter.INVALID_BUCKET_ID);
                }
            }
        } else if (conversationLJII != null && conversationLJII.isGroupChat()) {
            linkedHashMap.put("to_user_id", "");
            linkedHashMap.put("relation_tag", GeckoXAdapter.INVALID_BUCKET_ID);
        }
        if ((baseContent instanceof ShareVsLiveContent) && z2 && ((C1724620us5) c1724660us9LIZ).LJIJI != null) {
            linkedHashMap.putAll(linkedHashMap);
        }
        if (c1724660us9LIZ == null || (c1724660us9LIZ instanceof C1724620us5)) {
            C1724620us5 c1724620us58 = (C1724620us5) c1724660us9LIZ;
            if (c1724620us58 != null) {
                str9 = c1724620us58.LIZ;
            } else {
                str9 = null;
            }
            if (Intrinsics.areEqual("chat_video_detail", str9)) {
                linkedHashMap.put("to_user_id", c1724620us58.LJIJJ);
            }
        }
        if ((c1724660us9LIZ == null || (c1724660us9LIZ instanceof C1724620us5)) && (c1724620us53 = (C1724620us5) c1724660us9LIZ) != null && c1724620us53.LJJI != null) {
            if (c1724620us53 != null) {
                str10 = c1724620us53.LJJI;
            } else {
                str10 = null;
            }
            linkedHashMap.put("user_type", str10);
        }
        if (z2) {
            C1724620us5 c1724620us59 = (C1724620us5) c1724660us9LIZ;
            linkedHashMap.put("second_previous_page", c1724620us59.LJIIZILJ);
            Boolean bool = c1724620us59.LJIJ;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            linkedHashMap.put("sender_is_stranger", obj4);
            if (Intrinsics.areEqual(c1724620us59.LJIJ, bool2)) {
                str15 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_antispam", str15);
        }
        if (Intrinsics.areEqual(message.getExt().get("a:mentioned_collections"), ProfileManager.VERSION)) {
            linkedHashMap.put("is_at_all", ProfileManager.VERSION);
        }
        Map<String, String> mapMakeExtraParam = makeExtraParam(message, baseContent);
        if (mapMakeExtraParam != null) {
            linkedHashMap.putAll(mapMakeExtraParam);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void beforeReport$default(SendMessageSource sendMessageSource, Message message, String str, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                map = null;
            }
            sendMessageSource.beforeReport(message, str, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: beforeReport");
    }
}
