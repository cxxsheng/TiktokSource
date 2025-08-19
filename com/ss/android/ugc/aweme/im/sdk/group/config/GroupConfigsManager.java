package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.C0FQE;
import X.C1711230uWU;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1833720xi3;
import X.C1838840xqJ;
import X.C18C9;
import X.C3179015a;
import X.C397250Fb6;
import X.C814202zx;
import X.InterfaceC2249731Cum;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupSettingShowQrSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupSettingsShowQRGroupListSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMLiveSubscribeGroupTagShowSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupConfigBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupConfigFromServerSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialGroupVoipEntrySetting;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureMap;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS113S0101000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class GroupConfigsManager implements IUnReadGroupOwnerMsgConFilter {
    public static final GroupConfigsManager LIZ = new GroupConfigsManager();
    public static final Map<String, InterfaceC2249731Cum> LIZIZ = new LinkedHashMap();
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"2", "5", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, "13", "15", "17"});
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(640));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(639));

    public static boolean LJIL(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$canShowMemberActiveSort$1.INSTANCE);
    }

    public static boolean LJJJJZI(Conversation conversation) {
        return LJJIJL(conversation, GroupConfigsManager$supportAtAllMember$1.INSTANCE);
    }

    public static boolean LJJJLIIL(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportChooseManagerSortByLiveRoom$1.INSTANCE);
    }

    public static boolean LJJLIIIJJI(GroupSessionInfo groupSessionInfo) {
        return LJJIJLIJ(groupSessionInfo, GroupConfigsManager$supportCreatorMsgHighlight$1.INSTANCE);
    }

    public static boolean LJJLIIIJLLLLLLLZ(Conversation conversation) {
        return LJJIJL(conversation, GroupConfigsManager$supportFirstInGroupSetAvatarNotice$1.INSTANCE);
    }

    public static boolean LJJLIL(Conversation conversation) {
        return LJJIJL(conversation, GroupConfigsManager$supportGroupBlack$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJLJLI(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportGroupOwnerActiveGuide$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJZ(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportGroupVote$2.INSTANCE);
    }

    public static boolean LJLIL(Conversation conversation) {
        return LJJIJL(conversation, GroupConfigsManager$supportLiveAnnouncementRemind$1.INSTANCE);
    }

    public static boolean LJLJJLL(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportOnlineHello$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJLJL(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportOnlySeeOnce$1.INSTANCE);
    }

    public static boolean LJLJLJ(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportQuickReplyMediumAweme$1.INSTANCE);
    }

    public static boolean LJLLILLLL(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportSayHello$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJLLL(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportSetManagerCardFeature$1.INSTANCE);
    }

    public static boolean LLIIJLIL(Conversation conversation) {
        return LJJIJL(conversation, GroupConfigsManager$supportStrengthenInvite$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LLIIZ(Conversation conversation) {
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportUrgeFeature$1.INSTANCE);
    }

    public static boolean LJ(Conversation conversation) {
        return LJJJI("2", conversation, 1, null, new ALambdaS879S0100000_48(conversation, 242));
    }

    @JvmStatic
    public static final boolean LJFF(Conversation conversation) {
        return LJJJI("43", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 243));
    }

    public static boolean LJI(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJL(conversation, GroupConfigsManager$canShowFansValueTag$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJIIIZ(Conversation conversation) {
        return LJJJI("15", conversation, 0, null, new ALambdaS867S0100000_36(conversation, 469));
    }

    public static boolean LJIIJJI(Conversation conversation) {
        return LJJJI(ProfileManager.VERSION, conversation, 0, null, new ALambdaS879S0100000_48(conversation, 245));
    }

    @JvmStatic
    public static final boolean LJIILIIL(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$canShowGroupOwnerAirBorneMsg$1.INSTANCE);
    }

    public static boolean LJIILL(Conversation conversation) {
        return LJJJI("23", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 247));
    }

    @JvmStatic
    public static final boolean LJIJJLI(Conversation conversation) {
        return LJJJI("21", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 252));
    }

    public static boolean LJJ(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$canShowMemberActiveTag$1.INSTANCE);
    }

    public static boolean LJJI(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$canShowMemberClubTag$1.INSTANCE);
    }

    public static boolean LJJIFFI(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$canShowMemberLevelTag$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJII(GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return LJJIJLIJ(sessionInfo, GroupConfigsManager$canShowSpamMessageTips$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJIIJ(Conversation conversation) {
        return LJJJI("22", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 253));
    }

    public static boolean LJJJZ(Conversation conversation) {
        return LJJJI(ProfileManager.VERSION, conversation, 1, null, new ALambdaS879S0100000_48(conversation, 256));
    }

    @JvmStatic
    public static final boolean LJJLI(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportCommodityShareFeature$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJLIIIJ(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportCouponFeature$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJLIIIJJIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportDigTransFeature$1.INSTANCE);
    }

    public static boolean LJJLIIIJL(Conversation conversation) {
        return LJJJI("12", conversation, 1, null, new ALambdaS879S0100000_48(conversation, 258));
    }

    public static boolean LJJLIIIJLJLI(Conversation conversation) {
        return LJJJI("13", conversation, 1, null, new ALambdaS879S0100000_48(conversation, 259));
    }

    @JvmStatic
    public static final boolean LJJZZI(GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return LJJIJIL(sessionInfo, GroupConfigsManager$supportGroupVote$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJLIIIL(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportLiveAdvance$2.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJLJI(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportMileStoneFeature$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJLJLLL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportRandomEmojiPK$1.INSTANCE);
    }

    public static boolean LJLL(SessionInfo sessionInfo) {
        if (sessionInfo instanceof GroupSessionInfo) {
            return LJJIJIL((GroupSessionInfo) sessionInfo, GroupConfigsManager$supportRandomEmojiPK$2.INSTANCE);
        }
        return false;
    }

    public static boolean LJLLLL(Conversation conversation) {
        return LJJJI("32", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 262));
    }

    @JvmStatic
    public static final boolean LJLLLLLL(Conversation conversation) {
        return LJJJI("60", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 263));
    }

    public static boolean LJZ(Conversation conversation) {
        return LJJJI("20", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 265));
    }

    public static boolean LJZI(Conversation conversation) {
        return LJJJI("11", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 266));
    }

    @JvmStatic
    public static final boolean LL(Conversation conversation) {
        return LJJJI("2", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 267));
    }

    public static boolean LLF(Conversation conversation) {
        return LJJJI("18", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 268));
    }

    public static boolean LLFF(Conversation conversation) {
        return LJJJI("24", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 269));
    }

    public static boolean LLFFF(Conversation conversation) {
        return LJJJI("25", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 270));
    }

    @JvmStatic
    public static final boolean LLFZ(Conversation conversation) {
        return LJJJI("3", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 271));
    }

    public static boolean LLII(Conversation conversation) {
        return LJJJI("19", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 274));
    }

    public static boolean LLIIII(Conversation conversation) {
        return LJJJI("10", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 275));
    }

    @JvmStatic
    public static final boolean LLIIIILZ(Conversation conversation) {
        return LJJJI("4", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 276));
    }

    public static boolean LLIIIJ(Conversation conversation) {
        return LJJJI("17", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 277));
    }

    public static boolean LLIIIZ(Conversation conversation) {
        return LJJJI(GeckoXAdapter.DEFAULT_BUCKET_ID, conversation, 0, null, new ALambdaS879S0100000_48(conversation, 279));
    }

    public static boolean LLIIJI(Conversation conversation) {
        return LJJJI("13", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 280));
    }

    @JvmStatic
    public static final boolean LLILII(Conversation conversation) {
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportVipSpaceHint$1.INSTANCE);
    }

    public static boolean LIZIZ(Conversation conversation) {
        return !LJJJI("70", conversation, 1, null, new ALambdaS879S0100000_48(conversation, 239));
    }

    @JvmStatic
    public static final boolean LJII(Conversation conversation) {
        if (LLILL(conversation)) {
            return C1833720xi3.LJI("12", conversation, 0, null, AFLambdaS346S0000000_48.get$arr$(277));
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Conversation conversation) {
        if (!LJJJI("27", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 244)) || !ConversationExtKt.LLJJJJJIL(conversation)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIL(Conversation conversation) {
        return LJJJ(conversation, "35", new ALambdaS879S0100000_48(conversation, 246), new ALambdaS932S0100000_48(conversation, 214));
    }

    @JvmStatic
    public static final boolean LJIILLIIL(Conversation conversation) {
        return LJJJ(conversation, "41", new ALambdaS879S0100000_48(conversation, 248), new ALambdaS932S0100000_48(conversation, 215));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Function2 LJJIIJZLJL(Conversation conversation) {
        GroupConfigsManager$canSlideJumpMore$1 groupConfigsManager$canSlideJumpMore$1 = GroupConfigsManager$canSlideJumpMore$1.INSTANCE;
        Object obj = ((LinkedHashMap) LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (obj == null) {
            return null;
        }
        return groupConfigsManager$canSlideJumpMore$1.invoke((InterfaceC2249731Cum) obj);
    }

    @JvmStatic
    public static final boolean LJJIIZI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (ConversationExtKt.LLILZ(conversation)) {
            return true;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$customLog4Session$1.INSTANCE);
    }

    public static int LJJIJIIJI(Conversation conversation) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        LJJJI("17", conversation, 2, new ALambdaS481S0200000_8(intRef, conversation, 88), AFLambdaS346S0000000_48.get$arr$(278));
        return intRef.element;
    }

    public static boolean LJJJJL(Conversation conversation) {
        if (conversation == null || conversation.getMember().getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return ConversationExtKt.LJLLILLLL(conversation);
    }

    public static boolean LJJJJZ(Conversation conversation) {
        if (LLILL(conversation)) {
            return LJJJI("23", conversation, 2, (GroupConfigsManager$showGroupSilent$1) new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$showGroupSilent$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                    boolean zAreEqual;
                    Map<String, ? extends String> map2 = map;
                    if (map2 != null && map2.containsKey("show_group_member_silent")) {
                        zAreEqual = Intrinsics.areEqual(map2.get("show_group_member_silent"), ProfileManager.VERSION);
                    } else {
                        zAreEqual = true;
                    }
                    return Boolean.valueOf(zAreEqual);
                }
            }, AFLambdaS346S0000000_48.get$arr$(284));
        }
        return true;
    }

    public static boolean LJJJLL(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        return LJJJI("24", conversationLJII, 1, null, new ALambdaS879S0100000_48(conversationLJII, 254));
    }

    public static boolean LJJJLZIJ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        return LJJJI("25", conversationLJII, 1, null, new ALambdaS879S0100000_48(conversationLJII, 255));
    }

    public static boolean LJJL(Conversation conversation) {
        return LJJJ(conversation, "8", new ALambdaS879S0100000_48(conversation, 257), new ALambdaS932S0100000_48(conversation, 218));
    }

    @JvmStatic
    public static final boolean LJJLIIIIJ(GroupSessionInfo groupSessionInfo) {
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        if (ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(groupSessionInfo.getConversationId()))) {
            return true;
        }
        return LJJIJIL(groupSessionInfo, GroupConfigsManager$supportCommodityShareFeature$2.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJLIIIJILLIZJL(GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()))) {
            return true;
        }
        return LJJIJIL(sessionInfo, GroupConfigsManager$supportCouponFeature$2.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJJLIIJ(Conversation conversation) {
        if (LLILL(conversation)) {
            return LJJJI("2", conversation, 2, (GroupConfigsManager$supportGroupAnnouncementRemind$1) new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$supportGroupAnnouncementRemind$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                    boolean zAreEqual;
                    Map<String, ? extends String> map2 = map;
                    if (map2 != null && !map2.isEmpty()) {
                        zAreEqual = Intrinsics.areEqual(map2.get("notice_reminder"), ProfileManager.VERSION);
                    } else {
                        zAreEqual = false;
                    }
                    return Boolean.valueOf(zAreEqual);
                }
            }, AFLambdaS346S0000000_48.get$arr$(285));
        }
        return true;
    }

    public static boolean LJJLJ(Conversation conversation) {
        return LJJJ(conversation, "16", new ALambdaS879S0100000_48(conversation, 260), new ALambdaS932S0100000_48(conversation, 219));
    }

    @JvmStatic
    public static final boolean LJLIIL(GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()))) {
            return true;
        }
        return LJJIJIL(sessionInfo, GroupConfigsManager$supportLiveAdvance$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJLJJI(Conversation conversation) {
        if (LLILL(conversation)) {
            return LJJJI("51", conversation, 0, null, AFLambdaS346S0000000_48.get$arr$(287));
        }
        if (ConversationExtKt.LLJILLL(conversation)) {
            return false;
        }
        return true;
    }

    public static boolean LJLLI(Conversation conversation) {
        return ArraysKt___ArraysKt.contains(new String[]{LiveAudienceAvatarConfig.DEFAULT, "face_to_face", "xrtc_group", "nearby_group", "school_group", "other"}, ConversationExtKt.LJJJLZIJ(conversation));
    }

    public static boolean LJLLJ(Conversation conversation) {
        return LJJJI("42", conversation, 0, null, AFLambdaS346S0000000_48.get$arr$(288));
    }

    public static boolean LJLZ(Conversation conversation) {
        return LJJJ(conversation, "28", new ALambdaS879S0100000_48(conversation, 264), new ALambdaS932S0100000_48(conversation, 221));
    }

    public static boolean LLD(Conversation conversation) {
        if (LLILL(conversation)) {
            return C1833720xi3.LJI("16", conversation, 0, null, AFLambdaS346S0000000_48.get$arr$(289));
        }
        return true;
    }

    public static boolean LLFII(Conversation conversation) {
        return LJJJI("38", conversation, 0, null, AFLambdaS346S0000000_48.get$arr$(290));
    }

    @JvmStatic
    public static final boolean LLI(Conversation conversation) {
        String str;
        if (LLILL(conversation)) {
            str = "49";
        } else {
            str = "14";
        }
        return LJJJI(str, conversation, 0, null, new ALambdaS879S0100000_48(conversation, 272));
    }

    @JvmStatic
    public static final boolean LIZ(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        Member member = conversation.getMember();
        if (member != null && member.getRole() == GroupRole.MANAGER.getValue()) {
            return true;
        }
        Member member2 = conversation.getMember();
        if (member2 != null && member2.getRole() == GroupRole.OWNER.getValue()) {
            return true;
        }
        return !ConversationExtKt.LJLJJL(conversation);
    }

    @JvmStatic
    public static final boolean LIZJ(Conversation conversation) {
        if (conversation == null || !C1838840xqJ.LIZIZ.LIZJ().LJIILIIL()) {
            return false;
        }
        return LJJJ(conversation, "29", new ALambdaS879S0100000_48(conversation, ReportExperiment.MASK_REPORT), new ALambdaS932S0100000_48(conversation, 213));
    }

    public static boolean LJIIJ(Conversation conversation) {
        if (conversation.getMember() == null) {
            return false;
        }
        if ((conversation.isFolded() && ABImFoldedBoxExp.isOpen()) || conversation.getMember().getRole() == GroupRole.OWNER.getValue() || !LJJIJIIJIL(conversation, GroupConfigsManager$canShowGroupMuteGuide$1.INSTANCE) || !conversation.isMember()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIJI(Conversation conversation) {
        if (conversation == null || !C1838840xqJ.LIZIZ.LIZJ().LJIILIIL()) {
            return false;
        }
        if (ConversationExtKt.LLJILLL(conversation) && ConversationExtKt.LJJJI(conversation) == null) {
            return false;
        }
        return LJJJ(conversation, "29", new ALambdaS879S0100000_48(conversation, 250), new ALambdaS932S0100000_48(conversation, 217));
    }

    public static boolean LJJIIZ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        ConversationSettingInfo settingInfo;
        if (conversation != null && conversation.getMember() != null && !conversation.isLocal() && !conversation.isTemp() && (coreInfo = conversation.getCoreInfo()) != null && coreInfo.getExt() != null && (settingInfo = conversation.getSettingInfo()) != null && settingInfo.getExt() != null) {
            return !TextUtils.isEmpty(ConversationExtKt.LJJJLZIJ(conversation));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        GroupConfigsManager$disableAddManagerWhenOnlyOne$1 groupConfigsManager$disableAddManagerWhenOnlyOne$1 = GroupConfigsManager$disableAddManagerWhenOnlyOne$1.INSTANCE;
        Object obj = ((LinkedHashMap) LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (obj == null) {
            return false;
        }
        return ((Boolean) groupConfigsManager$disableAddManagerWhenOnlyOne$1.invoke((InterfaceC2249731Cum) obj, conversation, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJJIL(Conversation conversation) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        LJJJI("2", conversation, 2, new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$getGroupAnnouncementTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                String str;
                Map<String, ? extends String> map2 = map;
                if (map2 != null && (str = map2.get("template")) != null && str.length() > 0) {
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    String str2 = map2.get("template");
                    T t2 = str2;
                    if (str2 == null) {
                        t2 = "";
                    }
                    objectRef2.element = t2;
                }
                return Boolean.FALSE;
            }
        }, AFLambdaS346S0000000_48.get$arr$(279));
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJJJ(Conversation conversation) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        LJJJI("2", conversation, 2, new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$getGroupAnnouncementTips$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                String str;
                Map<String, ? extends String> map2 = map;
                if (map2 != null && (str = map2.get("tip")) != null && str.length() > 0) {
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    String str2 = map2.get("tip");
                    T t2 = str2;
                    if (str2 == null) {
                        t2 = "";
                    }
                    objectRef2.element = t2;
                }
                return Boolean.FALSE;
            }
        }, AFLambdaS346S0000000_48.get$arr$(280));
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJJJI(Conversation conversation) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        LJJJI("16", conversation, 2, new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$getGroupDescTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                String str;
                Map<String, ? extends String> map2 = map;
                if (map2 != null && (str = map2.get("template")) != null && str.length() > 0) {
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    String str2 = map2.get("template");
                    T t2 = str2;
                    if (str2 == null) {
                        t2 = "";
                    }
                    objectRef2.element = t2;
                }
                return Boolean.FALSE;
            }
        }, AFLambdaS346S0000000_48.get$arr$(281));
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJJJIZL(Conversation conversation) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        LJJJI("16", conversation, 2, new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$getGroupDescTips$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                String str;
                Map<String, ? extends String> map2 = map;
                if (map2 != null && (str = map2.get("tip")) != null && str.length() > 0) {
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    String str2 = map2.get("tip");
                    T t2 = str2;
                    if (str2 == null) {
                        t2 = "";
                    }
                    objectRef2.element = t2;
                }
                return Boolean.FALSE;
            }
        }, AFLambdaS346S0000000_48.get$arr$(282));
        return (String) objectRef.element;
    }

    @JvmStatic
    public static final int LJJJJJ(Conversation conversation) {
        int iLJJJJIZL = ConversationExtKt.LJJJJIZL(conversation);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = iLJJJJIZL;
        LJJJI("41", conversation, 2, new ALambdaS113S0101000_8(iLJJJJIZL, intRef, 3), AFLambdaS346S0000000_48.get$arr$(283));
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGroupUpgradeCount count:");
        sb.append(intRef.element);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return intRef.element;
    }

    public static boolean LJJLL(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo instanceof GroupSessionInfo) {
            GroupSessionInfo groupSessionInfo = (GroupSessionInfo) sessionInfo;
            if (groupSessionInfo.isGroupOwnerAndCreator() && !groupSessionInfo.isInValid() && LJJIJLIJ(groupSessionInfo, GroupConfigsManager$supportGroupOwnerNewStyle$1.INSTANCE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJJZZIII(Conversation conversation) {
        if (LLILL(conversation)) {
            return LJJJI("51", conversation, 2, (GroupConfigsManager$supportImPortantMsgReminderSetting$1) new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$supportImPortantMsgReminderSetting$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                    String str;
                    Map<String, ? extends String> map2 = map;
                    if (map2 != null) {
                        str = map2.get("important_message_notice");
                    } else {
                        str = null;
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(str, ProfileManager.VERSION));
                }
            }, AFLambdaS346S0000000_48.get$arr$(286));
        }
        if (!ConversationExtKt.LLJILLL(conversation)) {
            return true;
        }
        return false;
    }

    public static boolean LJL(Conversation conversation) {
        Member member;
        if (!LJJIJIIJIL(conversation, GroupConfigsManager$supportInviteGroupCardNewStyle$1.INSTANCE) || conversation == null || (member = conversation.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue() || !C397250Fb6.LIZLLL(conversation)) {
            return false;
        }
        return true;
    }

    public static boolean LJLJJL(Conversation conversation) {
        Member member;
        if ((conversation == null || (member = conversation.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) && LJJIJIIJIL(conversation, GroupConfigsManager$supportNewMemberReport$1.INSTANCE) && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJZL(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        Member member = conversation.getMember();
        if ((member != null && member.getRole() == GroupRole.OWNER.getValue()) || !LJJIJIIJIL(conversation, GroupConfigsManager$supportShowExpiredVipHint$1.INSTANCE)) {
            return false;
        }
        return true;
    }

    public static boolean LLIFFJFJJ(Conversation conversation) {
        if (conversation != null && ConversationExtKt.LLILZ(conversation) && !ConversationExtKt.LLILL(conversation)) {
            return false;
        }
        return LJJJ(conversation, "7", new ALambdaS879S0100000_48(conversation, 273), new ALambdaS932S0100000_48(conversation, 222));
    }

    public static boolean LLIIIL(Conversation conversation) {
        if (ConversationExtKt.LLJILLL(conversation) && ConversationExtKt.LJJJI(conversation) == null) {
            return false;
        }
        return LJJJ(conversation, "8", new ALambdaS879S0100000_48(conversation, 278), new ALambdaS932S0100000_48(conversation, 223));
    }

    public static boolean LLIILII(Conversation conversation) {
        if (LJJI(conversation) || LJJ(conversation) || LJJIFFI(conversation) || ConversationExtKt.LLILZ(conversation) || LJJIJIIJIL(conversation, GroupConfigsManager$canShowCommonalityTag$1.INSTANCE) || LJI(conversation)) {
            return true;
        }
        return false;
    }

    public static boolean LLIL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (((Boolean) ImSocialGroupVoipEntrySetting.LIZ.getValue()).booleanValue() && IMExtensionsKt.isNonNullOrEmpty(ConversationExtKt.LJJJI(conversation))) {
            return ConversationExtKt.LLJJ(conversation);
        }
        if (Intrinsics.areEqual(ConversationExtKt.LJJJI(conversation), "2")) {
            return false;
        }
        return LJJIJIIJIL(conversation, GroupConfigsManager$supportVideoCall$1.INSTANCE);
    }

    public static boolean LLILL(Conversation conversation) {
        IMGroupChatConf iMGroupChatConfLIZIZ;
        Map<String, GroupChatFeatureMap> bundleMap;
        if (C1748690vUu.LIZ(ConversationExtKt.LJJJI(conversation)) && C1748690vUu.LIZ(ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation)) && C1833720xi3.LIZIZ() != null && (iMGroupChatConfLIZIZ = C1833720xi3.LIZIZ()) != null && (bundleMap = iMGroupChatConfLIZIZ.getBundleMap()) != null && !bundleMap.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter
    public final boolean needQueryFromLocalDB(Conversation conversation) {
        String strLJJJLZIJ;
        Map<String, InterfaceC2249731Cum> map = LIZIZ;
        if (conversation != null) {
            strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversation);
        } else {
            strLJJJLZIJ = null;
        }
        InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) map).get(strLJJJLZIJ);
        if (interfaceC2249731Cum == null) {
            return false;
        }
        if (!interfaceC2249731Cum.LJIIIIZZ() && !interfaceC2249731Cum.LJLIIL() && !interfaceC2249731Cum.LJJZZI() && !interfaceC2249731Cum.LJJIIJZLJL()) {
            return false;
        }
        return true;
    }

    public static boolean LJIILJJIL(Conversation conversation) {
        if (ConversationExtKt.LLJILLL(conversation) || !((Boolean) IMGroupSettingShowQrSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        ArrayList<String> arrayList = IMGroupSettingsShowQRGroupListSettings.LIZ;
        if (conversation != null) {
            Lazy lazy = IMGroupSettingsShowQRGroupListSettings.LIZIZ;
            if (!((ArrayList) lazy.getValue()).isEmpty()) {
                ArrayList arrayList2 = (ArrayList) lazy.getValue();
                String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversation);
                if (strLJJIJIIJIL == null) {
                    strLJJIJIIJIL = "0";
                }
                if (!arrayList2.contains(strLJJIJIIJIL)) {
                    return false;
                }
            }
        }
        return LJJIZ(conversation, GroupConfigsManager$canShowGroupQr$1.INSTANCE);
    }

    @JvmStatic
    public static final boolean LJIJ(Conversation conversation) {
        boolean z;
        if (conversation == null) {
            return false;
        }
        if (ConversationExtKt.LLJILLL(conversation) && ConversationExtKt.LJJJI(conversation) == null) {
            return false;
        }
        Member member = conversation.getMember();
        if (member != null && member.getRole() == GroupRole.MANAGER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!C1838840xqJ.LIZIZ.LIZJ().LJIILIIL() && !z) {
            return false;
        }
        return LJJJ(conversation, "29", new ALambdaS879S0100000_48(conversation, 249), new ALambdaS932S0100000_48(conversation, 216));
    }

    public static boolean LJLILLLLZI(Conversation conversation) {
        boolean zContains;
        List<Long> roleIds;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current user RoleIds ");
        sb.append(C0FQE.LIZIZ().getRoleIds());
        IMLog.i(StringBuilderCache.release(sb));
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null && (roleIds = userLIZIZ.getRoleIds()) != null) {
            zContains = roleIds.contains(17L);
        } else {
            zContains = false;
        }
        boolean zLJJJ = LJJJ(conversation, "36", new ALambdaS879S0100000_48(conversation, 261), new ALambdaS932S0100000_48(conversation, 220));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ret2 ");
        sb2.append(zLJJJ);
        IMLog.i(StringBuilderCache.release(sb2));
        if (!zContains || !zLJJJ) {
            return false;
        }
        return true;
    }

    public static boolean LLIIL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (LLILL(conversation)) {
            return LJJJI("13", conversation, 2, new ALambdaS892S0100000_8(conversation, 257), new ALambdaS844S0100000_13(conversation, 566));
        }
        if (!TextUtils.isEmpty(ConversationExtKt.LJJJI(conversation))) {
            if (ProfileManager.VERSION.equals(ConversationExtKt.LJJJI(conversation))) {
                return true;
            }
            return ConversationExtKt.LLILLIZIL(conversation);
        }
        return LJJJI("13", conversation, 2, new ALambdaS892S0100000_8(conversation, 258), new ALambdaS879S0100000_48(conversation, 281));
    }

    public static boolean LLILIL(Conversation conversation) {
        int iIntValue;
        if (ConversationExtKt.LLJILLL(conversation) && ConversationExtKt.LJJJI(conversation) == null) {
            return false;
        }
        if (ConversationExtKt.LLILL(conversation)) {
            Integer numValueOf = Integer.valueOf(Integer.parseInt(ConversationExtKt.LJJJJ(conversation)));
            List<Integer> listLIZ = C814202zx.LIZ.LIZ();
            if (listLIZ != null) {
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (listLIZ.contains(Integer.valueOf(iIntValue)) && !ConversationExtKt.LLILLL(conversation)) {
                    return false;
                }
            }
        }
        return LJJJI("40", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 282));
    }

    public static boolean LLIILZL(String conversationId) {
        String str;
        boolean z;
        String str2;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Map<String, String> ext2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        GroupChatFeatureConf groupChatFeatureConfLIZJ = C1833720xi3.LIZJ(ConversationExtKt.LJJLIIJ(conversationLJII), "55");
        if (groupChatFeatureConfLIZJ != null && (ext2 = groupChatFeatureConfLIZJ.getExt()) != null) {
            str = ext2.get("block_entry_limit_types");
        } else {
            str = null;
        }
        List listLJIILIIL = GsonUtil.LJIILIIL(str, String[].class);
        if (listLJIILIIL != null && !listLJIILIIL.isEmpty()) {
            Iterator it = listLJIILIIL.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(ConversationExtKt.LJJIIJ(conversationLJII, (String) it.next()), "0")) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transfer_owner: entrance can show: ");
        boolean z2 = true ^ z;
        sb.append(z2);
        sb.append("  convId: ");
        sb.append(conversationId);
        sb.append("limit: ");
        sb.append(listLJIILIIL);
        sb.append(" cur_limit: ");
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str2 = ext.get("a:s_group_entry_limit");
        } else {
            str2 = null;
        }
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIJIIJIL(Conversation conversation, FunctionReferenceImpl functionReferenceImpl) {
        if (conversation == null) {
            return false;
        }
        Object obj = ((LinkedHashMap) LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (obj == null) {
            return false;
        }
        return ((Boolean) ((Function1) functionReferenceImpl).invoke(obj)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIJIL(GroupSessionInfo groupSessionInfo, FunctionReferenceImpl functionReferenceImpl) {
        if (groupSessionInfo == null) {
            return false;
        }
        Object obj = ((LinkedHashMap) LIZIZ).get(groupSessionInfo.getGroupType());
        if (obj == null) {
            return false;
        }
        return ((Boolean) ((Function1) functionReferenceImpl).invoke(obj)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIJL(Conversation conversation, FunctionReferenceImpl functionReferenceImpl) {
        if (conversation == null) {
            return false;
        }
        Object obj = ((LinkedHashMap) LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (obj == null) {
            return false;
        }
        return ((Boolean) ((Function2) functionReferenceImpl).invoke(obj, conversation)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIJLIJ(GroupSessionInfo groupSessionInfo, FunctionReferenceImpl functionReferenceImpl) {
        if (groupSessionInfo == null) {
            return false;
        }
        Object obj = ((LinkedHashMap) LIZIZ).get(groupSessionInfo.getGroupType());
        if (obj == null) {
            return false;
        }
        return ((Boolean) ((Function2) functionReferenceImpl).invoke(obj, groupSessionInfo)).booleanValue();
    }

    public static boolean LJLI(Conversation conversation, int i) {
        if (i == GroupRole.OWNER.getValue() && LJJIJL(conversation, GroupConfigsManager$supportInviteRecommendFans$1.INSTANCE)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Conversation conversation, int i) {
        if (conversation == null || i != GroupRole.OWNER.getValue()) {
            return false;
        }
        return LJJJI("11", conversation, 2, (GroupConfigsManager$canDissolveGroup$1) new Function1<Map<String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager$canDissolveGroup$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends String> map) {
                boolean zAreEqual;
                Map<String, ? extends String> map2 = map;
                if (map2 != null && !map2.isEmpty()) {
                    zAreEqual = Intrinsics.areEqual(map2.get("can_dissolve"), ProfileManager.VERSION);
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            }
        }, new ALambdaS879S0100000_48(conversation, 241));
    }

    @JvmStatic
    public static final boolean LJIIZILJ(Conversation conversation, int i) {
        if (conversation == null) {
            return false;
        }
        if (ConversationExtKt.LLILZ(conversation) && i == 3 && conversation.getUnreadImportantMsgCount() > 0) {
            return true;
        }
        if (!LJJIJIIJIL(conversation, GroupConfigsManager$canShowImportantMsgAnchor$1.INSTANCE) || i != 3 || conversation.getUnreadImportantMsgCount() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJJIII(Conversation conversation, int i) {
        Member member;
        if (((Number) IMLiveSubscribeGroupTagShowSetting.LIZ.getValue()).intValue() == 1 && LJJIJL(conversation, GroupConfigsManager$canShowSubscriptionTagInRemoveList$1.INSTANCE) && i == 15 && ConversationExtKt.LLJJJJJIL(conversation) && conversation != null) {
            Member member2 = conversation.getMember();
            if (member2 != null) {
                if (!C1711230uWU.LIZJ(member2)) {
                    if (conversation == null) {
                        return false;
                    }
                    member = conversation.getMember();
                    return member != null ? false : false;
                }
            } else {
                member = conversation.getMember();
                if (member != null || !C1711230uWU.LIZIZ(member)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIL(Conversation conversation, FunctionReferenceImpl functionReferenceImpl) {
        if (conversation == null) {
            return false;
        }
        Object value = ((LinkedHashMap) LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (value == null) {
            if (ConversationExtKt.LJLLJ(conversation)) {
                value = LJ.getValue();
            } else {
                value = LIZLLL.getValue();
            }
            if (value == null) {
                return false;
            }
        }
        return ((Boolean) ((Function1) functionReferenceImpl).invoke(value)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIZ(Conversation conversation, FunctionReferenceImpl functionReferenceImpl) {
        if (conversation == null) {
            return false;
        }
        Object value = ((LinkedHashMap) LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation));
        if (value == null) {
            if (ConversationExtKt.LJLLJ(conversation)) {
                value = LJ.getValue();
            } else {
                value = LIZLLL.getValue();
            }
            if (value == null) {
                return false;
            }
        }
        return ((Boolean) ((Function2) functionReferenceImpl).invoke(value, conversation)).booleanValue();
    }

    @JvmStatic
    public static final String LJJJJJL(Conversation conversation, Integer num) {
        int iLJJJJJ;
        if (num != null) {
            iLJJJJJ = num.intValue();
        } else {
            iLJJJJJ = LJJJJJ(conversation);
        }
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114229, Integer.valueOf(iLJJJJJ));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static boolean LJJJJLI(GroupSettingItem groupSettingItem, Conversation conversation) {
        Integer numValueOf;
        Member member;
        List<Integer> editList = groupSettingItem.getEditList();
        if (editList != null) {
            if (conversation != null && (member = conversation.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(editList, numValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJJJLL(GroupSettingItem groupSettingItem, Conversation conversation) {
        Integer numValueOf;
        Member member;
        List<Integer> showList = groupSettingItem.getShowList();
        if (showList != null) {
            if (conversation != null && (member = conversation.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(showList, numValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJJ(Conversation conversation, Map data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!C18C9.LIZ()) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canShowInviteAIDouble2Group: false, not hit IMAIDoubleInviteSetting exp", null);
            return false;
        }
        if (ConversationExtKt.LLILZ(conversation) && !ConversationExtKt.LLILL(conversation)) {
            if (SettingsManager.getInstance().getIntValue("im_group_aidouble_invite_strategy_opt", 0) == 1) {
                if (!ConversationExtKt.LJIIJJI(conversation)) {
                    IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canPublicGroupMemberShowEntrance: false, botSize = 0", null);
                    return false;
                }
            } else {
                IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canPublicGroupMemberShowEntrance: false, hit IMAidoubleManageStrategyOptSetting exp", null);
                return false;
            }
        }
        if ((!C3179015a.LIZ() && !ConversationExtKt.LJIIJJI(conversation)) || !LJJJI("70", conversation, 0, null, new ALambdaS879S0100000_48(conversation, 251))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJJ(com.bytedance.im.core.model.Conversation r9, java.lang.String r10, kotlin.jvm.functions.Function0 r11, kotlin.jvm.functions.Function1 r12) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJJ(com.bytedance.im.core.model.Conversation, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
    }

    public static boolean LJJJI(String str, Conversation conversation, int i, Function1 function1, Function0 function0) {
        GroupSettingConfig groupSettingConfig;
        GroupSettingItem groupSettingItem;
        int role;
        Member member;
        if (!ImGroupConfigFromServerSetting.LIZ()) {
            IMLog.i("the setting is close  call local");
            return ((Boolean) function0.invoke()).booleanValue();
        }
        if (LLILL(conversation)) {
            return C1833720xi3.LJI(str, conversation, i, function1, function0);
        }
        GroupConfig groupConfigLIZIZ = MessageConfManager.LIZIZ();
        if (groupConfigLIZIZ == null) {
            IMLog.LIZJ("the config from server is null call local");
            return ((Boolean) function0.invoke()).booleanValue();
        }
        String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversation);
        if (strLJJIJIIJIL == null) {
            strLJJIJIIJIL = "0";
        }
        Object[] objArr = (Object[]) ImGroupConfigBlackListSetting.LIZIZ.getValue();
        if (objArr != null && ArraysKt___ArraysKt.contains((String[]) objArr, strLJJIJIIJIL)) {
            IMLog.LIZJ("the groupType in black list and call local ");
            return ((Boolean) function0.invoke()).booleanValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the group create type is ");
        sb.append(strLJJIJIIJIL);
        sb.append(" featureType ");
        sb.append(str);
        sb.append(" actionType ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        Map<String, GroupSettingConfig> groupConfigMap = groupConfigLIZIZ.getGroupConfigMap();
        if (groupConfigMap != null && (groupSettingConfig = groupConfigMap.get(strLJJIJIIJIL)) != null) {
            Map<String, GroupSettingItem> configItemMap = groupSettingConfig.getConfigItemMap();
            if (configItemMap == null || (groupSettingItem = configItemMap.get(str)) == null) {
                return false;
            }
            if (conversation != null && (member = conversation.getMember()) != null) {
                role = member.getRole();
            } else {
                role = -1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the role is ");
            sb2.append(role);
            IMLog.i(StringBuilderCache.release(sb2));
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return ((Boolean) function0.invoke()).booleanValue();
                    }
                    if (function1 != null) {
                        return ((Boolean) function1.invoke(groupSettingItem.getExt())).booleanValue();
                    }
                    return false;
                }
                List<Integer> editList = groupSettingItem.getEditList();
                if (editList != null && editList.contains(Integer.valueOf(role))) {
                    return true;
                }
                return false;
            }
            List<Integer> showList = groupSettingItem.getShowList();
            if (showList != null && showList.contains(Integer.valueOf(role))) {
                return true;
            }
            return false;
        }
        IMLog.LIZJ("the featureConfig from server is null call local ");
        return ((Boolean) function0.invoke()).booleanValue();
    }
}
