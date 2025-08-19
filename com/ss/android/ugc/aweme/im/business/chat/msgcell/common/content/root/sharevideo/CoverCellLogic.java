package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.AbstractC1714740uc9;
import X.C0FQE;
import X.C0MFH;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1707040uPj;
import X.C1707580uQb;
import X.C1709040uSx;
import X.C1712170uY0;
import X.C1727220uwH;
import X.C1732530v4q;
import X.C1732570v4u;
import X.C1732610v4y;
import X.C1732630v50;
import X.C1732650v52;
import X.C1732760v5D;
import X.C1732790v5G;
import X.C1746200vQt;
import X.C1748690vUu;
import X.C1750010vX2;
import X.C1750020vX3;
import X.C1847680y4Z;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C575930Mbc;
import X.C577040MdP;
import X.C581680Mkt;
import X.ComponentCallbacks2C1729540v01;
import X.InterfaceC1732470v4k;
import X.InterfaceC1849290y7A;
import X.InterfaceC559030LpS;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheOnCardClick;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.InvalidCoverCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ContentFuncExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public class CoverCellLogic extends AbsCellLogic<CoverState, CoverCellUI> {
    public final AdapterController<Message> adapterController;
    public final ShareAwemeContent content;
    public final C1727220uwH mAwemeStateReporterViewModel;
    public final AbstractC1714740uc9 messageModel;
    public final Lazy mobMap$delegate;
    public final C1732610v4y onClickListener;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Function0<Unit> reportCallback;
    public String toUserId;
    public final Lazy userDigMap$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final HashMap<Long, Boolean> getMobMap() {
        return (HashMap) this.mobMap$delegate.getValue();
    }

    private final HashMap<String, Integer> getUserDigMap() {
        return (HashMap) this.userDigMap$delegate.getValue();
    }

    public void reportAwemeState() {
        this.mAwemeStateReporterViewModel.Yk1(getCurrentMessage());
    }

    private final boolean checkMemberExp() {
        if (!Intrinsics.areEqual(ConversationExtKt.LJJJJZ(getConversation()), C0FQE.LIZ())) {
            return true;
        }
        return false;
    }

    private final boolean checkOwnerExp() {
        if (Intrinsics.areEqual(ConversationExtKt.LJJJJZ(getConversation()), C0FQE.LIZ())) {
            return true;
        }
        return false;
    }

    private final boolean isOwnerMsg() {
        String strLJJJJZ;
        Conversation conversation = getConversation();
        if (conversation != null) {
            strLJJJJZ = ConversationExtKt.LJJJJZ(conversation);
        } else {
            strLJJJJZ = null;
        }
        return Intrinsics.areEqual(strLJJJJZ, String.valueOf(getCurrentMessage().getSender()));
    }

    public final boolean isStory() {
        if (!this.content.isStory() && !getCurrentMessage().isStoryWork().booleanValue()) {
            return false;
        }
        return true;
    }

    private final boolean coverTopTipShow() {
        String text;
        C581680Mkt stateReference;
        CoverTopTipsState coverTopTipsState;
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(CoverTopTipsCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (coverTopTipsState = (CoverTopTipsState) stateReference.LIZ) != null) {
            text = coverTopTipsState.getText();
        } else {
            text = null;
        }
        return C1748690vUu.LIZ(text);
    }

    private final void reportClick() {
        ShareAwemeContent shareAwemeContent = this.content;
        if (!(shareAwemeContent instanceof ShareAwemeContent) || shareAwemeContent == null || shareAwemeContent.getLongVideoInfo() == null) {
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String singleChatFromUserId = getSessionInfo().getSingleChatFromUserId();
        if (singleChatFromUserId == null) {
            singleChatFromUserId = getSessionInfo().getConversationId();
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_user_id", singleChatFromUserId);
        if (getSessionInfo().isSingleChat()) {
            c1849320y7D.LJJIFFI("chat_type", "private");
        } else {
            c1849320y7D.LJJIFFI("chat_type", "group");
        }
        c1849320y7D.LJIJJLI(getCurrentMessage().getConversationShortId(), "conversation_id");
        c1849320y7D.LJIJJLI(getCurrentMessage().getMsgId(), "message_id");
        c1849320y7D.LJJIFFI("scene_type", "medium_video");
        c1849320y7D.LJJIFFI("card_key", "share_medium_video");
        c1849320y7D.LJJIFFI("card_type", "share_medium_video_normal");
        c1849320y7D.LJJIFFI("author_id", shareAwemeContent.getUser());
        C1866710yZG.LJFF("sdk_share_card_click", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        String strLIZ;
        String string;
        int i;
        int i2;
        List<C1746200vQt> listLJIIJJI;
        boolean z;
        CoverState coverState;
        List<String> urlList;
        C577040MdP c577040MdP;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Integer numLJIIJ = platformAbility.getFamiliarFeed().LJIIJ();
        if (isSelfMessage()) {
            strLIZ = "IMShareAwemeSend";
        } else {
            strLIZ = "IMShareAwemeRecv";
        }
        if (!getSessionInfo().isGroupChat()) {
            String str = "";
            if (Intrinsics.areEqual(this.toUserId, "")) {
                String strLJIL = ConversationExtKt.LJIL(getConversation());
                if (strLJIL != null) {
                    str = strLJIL;
                }
                this.toUserId = str;
            }
        }
        UrlModel coverUrl = null;
        if (!C1732630v50.LIZ(this.content) && this.content.isHotSpotVideo() && !coverTopTipShow()) {
            string = getContext().getString(R.string.__res_0x7f11427c);
        } else {
            string = null;
        }
        if (!platformAbility.getBusinessCommon().LJIIIZ(this.content)) {
            if (ContentFuncExtKt.isLongArticle(this.content)) {
                numLJIIJ = Integer.valueOf(R.drawable.__res_0x7f082848);
                i = 8;
                i2 = 0;
            } else {
                i2 = 8;
                i = 0;
            }
        } else {
            i = 8;
            i2 = 0;
        }
        C575930Mbc.LJI(getCurrentMessage());
        C0MXR<? extends BaseContent> splitData = getSplitData();
        if ((splitData instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitData) != null) {
            listLJIIJJI = c577040MdP.LJIIJJI();
        } else {
            listLJIIJJI = null;
        }
        if (listLJIIJJI != null && (!listLJIIJJI.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1746200vQt c1746200vQt = listLJIIJJI.get(0);
            c1746200vQt.LIZJ = Integer.valueOf(C1732530v4q.LIZIZ);
            c1746200vQt.LIZLLL = Integer.valueOf(C1732530v4q.LIZ);
            coverState = new CoverState(this.reportCallback, c1746200vQt, null, C1732650v52.LIZ(strLIZ, "preload"), string, i, i2, numLJIIJ, Integer.valueOf(R.drawable.im_video_loading_background_with_icon_opt), null, Integer.valueOf(this.content.getType()), this.onClickListener);
        } else {
            UrlModel coverUrl2 = this.content.getCoverUrl();
            if (coverUrl2 != null && (urlList = coverUrl2.getUrlList()) != null && C1748690vUu.LIZIZ(urlList)) {
                coverUrl = getCoverUrl(this.content);
                strLIZ = C1732650v52.LIZ(strLIZ, LiveAudienceAvatarConfig.DEFAULT);
            }
            coverState = new CoverState(this.reportCallback, null, coverUrl, strLIZ, string, i, i2, numLJIIJ, Integer.valueOf(R.drawable.im_video_loading_background_with_icon_opt), null, Integer.valueOf(this.content.getType()), this.onClickListener);
        }
        setState(new ALambdaS918S0100000_34(coverState, 599));
    }

    public final void logVideoPlayFailed(String str) {
        C1847680y4Z.LIZIZ.LJIIJJI("chat", "click", C1712170uY0.LIZ(getCurrentMessage()), getCurrentMessage(), Boolean.TRUE, str, "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        if (r0.isEmpty() != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.base.model.UrlModel getCoverUrl(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent) r4
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r4.getCoverUrlV2()
            if (r1 == 0) goto L23
            java.util.List r0 = r1.getUrlList()
            if (r0 == 0) goto L23
            java.util.List r0 = r1.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2f
        L23:
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r4.getCoverUrl()
        L27:
            if (r1 != 0) goto L2f
            return r2
        L2a:
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r4.getCoverUrl()
            goto L27
        L2f:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r1.copy()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.C0MYH.LIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverCellLogic.getCoverUrl(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    private final String parseDiggText(String str) {
        Aweme awemeLIZ;
        if (!checkOwnerExp() && !checkMemberExp()) {
            return null;
        }
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            awemeLIZ = ComponentCallbacks2C1729540v01.a.LIZ(str);
        } else {
            awemeLIZ = AwemePreloadMemoryCacheModel.a.LIZ(str);
        }
        if (awemeLIZ == null || awemeLIZ.fansGroupDigCount < 0 || !isOwnerMsg()) {
            return null;
        }
        return getDiggText(awemeLIZ);
    }

    private final String parseDiggTextV2(String str) {
        Long longOrNull;
        if ((checkOwnerExp() || checkMemberExp()) && str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0 && isOwnerMsg() && !coverTopTipShow()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("位群友已点赞");
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public void handleClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (IMVideoPlayCacheOnCardClick.LIZ()) {
            PlatformAbility.LIZIZ.getCommonFeed().LJIJJLI(getCurrentMessage(), "click_CoverCellLogic");
        }
        C1732570v4u.LIZJ(v, this.content.getItemId(), getCurrentMessage(), getSessionInfo(), this.messageModel, this.adapterController, C1732570v4u.LIZ(getCurrentMessage(), this.content), new InterfaceC1732470v4k() { // from class: X.0v54
            @Override // X.InterfaceC1732470v4k
            public final void onFailed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.logVideoPlayFailed(reason);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0v4y] */
    public CoverCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.messageModel = (AbstractC1714740uc9) getInjectionAware().LIZ(AbstractC1714740uc9.class, null);
        this.adapterController = (AdapterController) getInjectionAware().LIZ(AdapterController.class, null);
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
        this.content = (ShareAwemeContent) t2;
        this.userDigMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(591));
        this.mobMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(590));
        this.toUserId = "";
        this.reportCallback = new ALambdaS844S0100000_13(this, 408);
        this.onClickListener = new C0MFH() { // from class: X.0v4y
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                InvalidCoverCellLogic invalidCoverCellLogic = (InvalidCoverCellLogic) this.a.getCellInteract().LJIJI(InvalidCoverCellLogic.class);
                if (invalidCoverCellLogic != null && !invalidCoverCellLogic.isCardValid()) {
                    this.a.logVideoPlayFailed("card_invalid");
                } else {
                    this.a.handleClick(view, sessionInfo);
                }
            }
        };
        float f = C1727220uwH.b;
        this.mAwemeStateReporterViewModel = C1707040uPj.LIZ(getActivity());
    }

    private final String getDiggText(Aweme aweme) {
        long j;
        String strLJJJJZ = ConversationExtKt.LJJJJZ(getConversation());
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        if (Intrinsics.areEqual(strLJJJJZ, strLIZ)) {
            j = aweme.fansGroupDigCount;
        } else {
            Integer num = getUserDigMap().get(aweme.getAid());
            int userDigg = aweme.getUserDigg();
            if (num != null) {
                aweme.fansGroupDigCount += userDigg - num.intValue();
            }
            j = aweme.fansGroupDigCount;
        }
        HashMap<String, Integer> userDigMap = getUserDigMap();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        userDigMap.put(aid, Integer.valueOf(aweme.getUserDigg()));
        return j + "位群友已点赞";
    }

    private final void mobDigShow(Message message) {
        String str;
        Boolean bool = getMobMap().get(Long.valueOf(message.getMsgId()));
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            getMobMap().put(Long.valueOf(message.getMsgId()), bool2);
            boolean zAreEqual = Intrinsics.areEqual(ConversationExtKt.LJJJJZ(getConversation()), C0FQE.LIZ());
            HashMap map = new HashMap();
            if (zAreEqual) {
                str = "host";
            } else {
                str = "member";
            }
            map.put("show_character", str);
            C1866710yZG.LJFF("chat_video_card_like_notice_show", map);
        }
    }

    public final void appendParam(Map<String, String> map) {
        String str;
        boolean zIsAwemeMention = this.content.isAwemeMention();
        String str2 = ProfileManager.VERSION;
        if (zIsAwemeMention) {
            map.put("is_publish_with_mention", ProfileManager.VERSION);
        }
        if (!C1709040uSx.LJII(getCurrentMessage())) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_from_group_ai", str);
        map.put("from_user_id", C1709040uSx.LIZ(getCurrentMessage()));
        map.put("aweme_type", String.valueOf(this.content.getAwemeType()));
        if (PlatformAbility.LIZIZ.getShare().isMarkTimeShareReceiverEnable()) {
            if (this.content.getShareWithTime() <= 0) {
                str2 = "0";
            }
            map.put("share_with_timestamp", str2);
            map.put("percent_duration", String.valueOf(this.content.getShareWithTime() * 1000));
            map.put("enter_from", "chat");
            map.put(PushMessageHelper.MESSAGE_TYPE, "share_video");
        }
    }

    public final void handleClick(View view, SessionInfo sessionInfo) {
        int conversationType;
        String conversationId;
        String str;
        String str2;
        boolean z;
        ShareAwemeContent shareAwemeContent = this.content;
        if ((shareAwemeContent instanceof ShareAwemeContent) && shareAwemeContent != null) {
            reportClick();
            EventBusWrapper.post(new C1707580uQb(getCurrentMessage(), "chat", null));
            InterfaceC1849290y7A shopping = PlatformAbility.LIZIZ.getShopping();
            String strLIZIZ = C1732760v5D.LIZIZ(shareAwemeContent, null, getCurrentMessage(), UGCMonitor.TYPE_VIDEO);
            if (getCurrentMessage() != null) {
                conversationType = getCurrentMessage().getConversationType();
            } else {
                conversationType = IMEnum.ConversationType.SINGLE_CHAT;
            }
            if (getCurrentMessage() == null) {
                conversationId = "";
            } else {
                conversationId = getCurrentMessage().getConversationId();
            }
            Intrinsics.checkNotNull(conversationId);
            shopping.LJI(conversationType, strLIZIZ, UGCMonitor.TYPE_VIDEO, null, conversationId);
            handleClick(view);
            C1854550yFe.LLILIL(System.currentTimeMillis() - 0, shareAwemeContent.getItemId());
            String strValueOf = String.valueOf(getCurrentMessage().getSender());
            ShareAwemeContent.PoiTrackParams poiTrackParams = shareAwemeContent.getPoiTrackParams();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            appendParam(linkedHashMap);
            if (C1709040uSx.LJI(getCurrentMessage())) {
                str = "ai_clone";
            } else {
                str = "share_video";
            }
            if (sessionInfo.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            String conversationId2 = getCurrentMessage().getConversationId();
            boolean zIsSelfMessage = isSelfMessage();
            String str3 = this.toUserId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getCurrentMessage().getMsgId());
            sb.append("");
            String strRelease = StringBuilderCache.release(sb);
            String itemId = shareAwemeContent.getItemId();
            Boolean boolIsGraphicOrVideoSync = getCurrentMessage().isGraphicOrVideoSync();
            Intrinsics.checkNotNullExpressionValue(boolIsGraphicOrVideoSync, "isGraphicOrVideoSync(...)");
            boolean zBooleanValue = boolIsGraphicOrVideoSync.booleanValue();
            String strLIZIZ2 = C575930Mbc.LIZIZ(getCurrentMessage());
            if (!shareAwemeContent.isStory() && !getCurrentMessage().isStoryWork().booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            C1750010vX2.LIZ(new C1750020vX3("chat_video_share_click", str2, "0", conversationId2, str, zIsSelfMessage, str3, strRelease, false, itemId, strValueOf, sessionInfo, poiTrackParams, false, "0", zBooleanValue, strLIZIZ2, z, C575930Mbc.LIZ(sessionInfo), Boolean.valueOf(C575930Mbc.LIZLLL(getCurrentMessage())), linkedHashMap, false, C1732790v5G.LIZJ(getCurrentMessage()), C1709040uSx.LJIILL(getCurrentMessage())));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        String diggTextV2 = parseDiggTextV2(getCurrentMessage().getLocalExt().get("l:fans_group_dig_count"));
        setState(new ALambdaS85S1000000_34(diggTextV2, 10));
        if (diggTextV2 != null) {
            mobDigShow(getCurrentMessage());
        }
    }
}
