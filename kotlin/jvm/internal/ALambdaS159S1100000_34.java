package kotlin.jvm.internal;

import X.C15NB;
import X.C1719980ukb;
import X.C1737530vCu;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1747810vTU;
import X.C1747820vTV;
import X.C1747830vTW;
import X.C1748610vUm;
import X.C1866710yZG;
import X.C20568815Tv;
import X.C2185431AYg;
import X.C577040MdP;
import X.C970260bFN;
import X.InterfaceC1746250vQy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite.FeedVoipShareInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverTopTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverTopTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader.VideoDownloader;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.ActionbarDataPreloader;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS159S1100000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(Conversation conversation, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = conversation;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(AvatarCellLogic avatarCellLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = avatarCellLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(TagsCellLogic tagsCellLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tagsCellLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(SinglePetElfLogic singlePetElfLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = singlePetElfLogic;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        CoverTopTipsState setState = (CoverTopTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new CoverTopTipsState(((CoverTopTipsCellLogic) aLambdaS159S1100000_34.l1).getCurrentMessage(), aLambdaS159S1100000_34.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FileHelper.LJIJJ(aLambdaS159S1100000_34.s0);
        InterfaceC1746250vQy interfaceC1746250vQy = ((VideoDownloader) aLambdaS159S1100000_34.l1).LIZLLL;
        if (interfaceC1746250vQy != null) {
            interfaceC1746250vQy.LIZIZ(Reason.DECRYPT_ERROR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        ((SingleSessionInfo) aLambdaS159S1100000_34.l1).setFromUser((IMUser) obj);
        PlatformConfManager.LIZ((SingleSessionInfo) aLambdaS159S1100000_34.l1, new ALambdaS85S1000000_34(aLambdaS159S1100000_34.s0, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        String str = (String) obj;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            C2185431AYg.LIZ().LIZIZ(aLambdaS159S1100000_34.s0, str);
            ((BaseRedPacketNewStyleViewHolder) aLambdaS159S1100000_34.l1).q4(str);
        } else {
            ((BaseRedPacketNewStyleViewHolder) aLambdaS159S1100000_34.l1).u4();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114d8d, 0, 12);
            ((FeedVoipShareInviteCellUI) aLambdaS159S1100000_34.l1).checkButtonState(false);
            ((FeedVoipShareInviteCellUI) aLambdaS159S1100000_34.l1).getMHolderContext().LIZLLL(((FeedVoipShareInviteCellUI) aLambdaS159S1100000_34.l1).getStartActionClickListener());
        } else {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), aLambdaS159S1100000_34.s0, 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        String str = (String) obj;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            C2185431AYg.LIZ().LIZIZ(aLambdaS159S1100000_34.s0, str);
            ((BaseRedPacketNewStyleCellUI) aLambdaS159S1100000_34.l1).initVideoPlayer(str);
        } else {
            ((BaseRedPacketNewStyleCellUI) aLambdaS159S1100000_34.l1).releaseVideoCover();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS159S1100000_34 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r5 = (com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember) r5
            java.lang.String r0 = "member"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic) r0
            java.lang.String r3 = r0.parseRoleTag(r5)
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic) r1
            com.bytedance.im.core.model.Conversation r0 = r1.getConversation()
            r1.parseMemberTag(r0, r5)
            if (r3 != 0) goto L7b
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic) r1
            X.0url r0 = r1.mIdentifyState
            if (r0 != 0) goto L7b
            java.lang.String r0 = r1.mActiveStatusText
            if (r0 != 0) goto L7b
            X.0urm r0 = r1.mFansValueTag
            if (r0 != 0) goto L7b
            X.0urk r0 = r1.mClubState
            if (r0 != 0) goto L7b
            r2 = 0
        L31:
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic) r1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic$getMemberThenSetState$1$1 r0 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic$getMemberThenSetState$1$1
            r0.<init>()
            r1.setState(r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TagsCell/FindBug, getMemberThenSetState from = "
            r2.append(r0)
            java.lang.String r0 = r4.s0
            r2.append(r0)
            java.lang.String r0 = ", currentMessage = "
            r2.append(r0)
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic) r0
            com.bytedance.im.core.model.Message r0 = r0.getCurrentMessage()
            long r0 = r0.getMsgId()
            r2.append(r0)
            java.lang.String r0 = ", state = "
            r2.append(r0)
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic) r0
            X.0Mkt r0 = r0.getStateReference()
            S extends X.05I4 r0 = r0.LIZ
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7b:
            r2 = 1
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS159S1100000_34.invoke$2(kotlin.jvm.internal.ALambdaS159S1100000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        GroupSessionInfo groupSessionInfo;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ActionbarDataPreloader actionbarDataPreloader = ActionbarDataPreloader.LIZIZ;
            Conversation conversation = (Conversation) aLambdaS159S1100000_34.l1;
            actionbarDataPreloader.getClass();
            if (conversation.isSingleChat()) {
                SingleSessionInfo singleSessionInfo = new SingleSessionInfo();
                singleSessionInfo.setChatType(0);
                singleSessionInfo.setFromUser(iMUser);
                groupSessionInfo = singleSessionInfo;
            } else {
                GroupSessionInfo groupSessionInfo2 = new GroupSessionInfo();
                groupSessionInfo2.setChatType(3);
                groupSessionInfo = groupSessionInfo2;
            }
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            groupSessionInfo.setConversationId(conversationId);
            groupSessionInfo.setEnterFromForMob("message");
            groupSessionInfo.setPreloadTmp(true);
            groupSessionInfo.getExt().setNoEvent(true);
            String str = aLambdaS159S1100000_34.s0;
            ActionbarDataPreloader.LIZJ.put(str, C1719980ukb.LIZ.LJII(new InputPanelParams(groupSessionInfo), false));
            actionbarDataPreloader.LJII(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) throws JSONException {
        String str;
        String str2;
        JSONObject jsonObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        String str3 = aLambdaS159S1100000_34.s0;
        if (Intrinsics.areEqual(str3, "2")) {
            str = "touch";
        } else if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
            str = "profile";
        } else {
            str = null;
        }
        JSONObject jSONObjectPut = jsonObj.put("tanyitan_scene", str);
        if (((SessionInfo) aLambdaS159S1100000_34.l1).getLoadingByHalfScreen()) {
            str2 = "chat_half";
        } else {
            str2 = "chat";
        }
        C1866710yZG.LJI("streak_monster_ai_chat_tanyitan_pet", jSONObjectPut.put("enter_from", str2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        boolean z;
        UrlModel urlModel = (UrlModel) obj;
        UrlModel uri = ((AvatarState) ((AvatarCellLogic) aLambdaS159S1100000_34.l1).getStateReference().LIZ).getUri();
        if (urlModel == null) {
            IMLog2.LIZJ(IMModuleTag.PETAI, "wwwwww get urlModel failed, avatar is null");
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wwwwww get urlModel success, is need set: ");
            if (uri != null && !uri.equals(urlModel)) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", ");
            sb.append(Intrinsics.areEqual(aLambdaS159S1100000_34.s0, ((AvatarCellLogic) aLambdaS159S1100000_34.l1).getCurrentMessage().getSecSender()));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if ((uri == null || !uri.equals(urlModel)) && Intrinsics.areEqual(aLambdaS159S1100000_34.s0, ((AvatarCellLogic) aLambdaS159S1100000_34.l1).getCurrentMessage().getSecSender())) {
                ((AvatarCellLogic) aLambdaS159S1100000_34.l1).setState(new ALambdaS918S0100000_34(urlModel, 541));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS159S1100000_34 aLambdaS159S1100000_34, Object obj) {
        boolean z;
        long jLongValue;
        C1747810vTU c1747810vTU;
        C970260bFN dataContext = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        String strLIZLLL = null;
        C1748610vUm c1748610vUm = new C1748610vUm(0L, null, null, null, 0, null, null);
        C15NB c15nb = (C15NB) aLambdaS159S1100000_34.l1;
        Long lValueOf = Long.valueOf(C20568815Tv.LIZIZ(C1737530vCu.LIZJ()));
        lValueOf.longValue();
        if (C1747830vTW.LIZIZ(c15nb) != null) {
            z = true;
        } else {
            z = false;
        }
        if (Boolean.valueOf(z).booleanValue()) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        c1748610vUm.LJIIIZ(jLongValue);
        c1748610vUm.LJIIJJI(C1747830vTW.LIZ(c15nb));
        C1747820vTV c1747820vTV = c15nb.i;
        if (c1747820vTV != null && (c1747810vTU = c1747820vTV.LIZ) != null) {
            strLIZLLL = c1747810vTU.LIZLLL();
        }
        c1748610vUm.LJIIL(strLIZLLL);
        c1748610vUm.LJIIIIZZ(c15nb.c);
        ConcurrentHashMap<String, C1748610vUm> concurrentHashMap = ImStreakPetWidgetManager.LJFF;
        if (concurrentHashMap.get(aLambdaS159S1100000_34.s0) == null) {
            concurrentHashMap.put(aLambdaS159S1100000_34.s0, c1748610vUm);
        } else if (!Intrinsics.areEqual(concurrentHashMap.get(aLambdaS159S1100000_34.s0), c1748610vUm)) {
            ImStreakPetWidgetManager imStreakPetWidgetManager = ImStreakPetWidgetManager.LIZ;
            String conversationId = dataContext.LIZ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            imStreakPetWidgetManager.getClass();
            ImStreakPetWidgetManager.LJIIL(conversationId, false);
            concurrentHashMap.put(aLambdaS159S1100000_34.s0, c1748610vUm);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS159S1100000_34 r14, java.lang.Object r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS159S1100000_34.invoke$10(kotlin.jvm.internal.ALambdaS159S1100000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1100000_34(String str, String str2, BaseRedPacketNewStyleViewHolder<C577040MdP<? extends BaseRedPacketContent>> baseRedPacketNewStyleViewHolder) {
        super(1);
        this.$t = baseRedPacketNewStyleViewHolder;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(String str, VideoDownloader videoDownloader, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = videoDownloader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(String str, C15NB c15nb, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c15nb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(String str, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1100000_34(String str, String str2, BaseRedPacketNewStyleCellUI<S> baseRedPacketNewStyleCellUI) {
        super(1);
        this.$t = baseRedPacketNewStyleCellUI;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(CoverTopTipsCellLogic coverTopTipsCellLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = coverTopTipsCellLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(SingleSessionInfo singleSessionInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = singleSessionInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1100000_34(FeedVoipShareInviteCellUI feedVoipShareInviteCellUI, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVoipShareInviteCellUI;
        this.s0 = str;
    }
}
