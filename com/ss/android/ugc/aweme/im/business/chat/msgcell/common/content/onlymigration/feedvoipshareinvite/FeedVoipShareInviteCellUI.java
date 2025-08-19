package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite;

import X.C05I4;
import X.C0FF8;
import X.C0G0D;
import X.C0MFH;
import X.C0MZ8;
import X.C1722570uom;
import X.C1722590uoo;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C20433414qf;
import X.C555440Ljf;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC1722610uoq;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FeedVoipShareInviteCellUI extends AbsCellUI<FeedVoipShareInviteState> implements InterfaceC1702450uIK {
    public static final C1722570uom Companion = new Object() { // from class: X.0uom
    };
    public AppCompatButton btnJoinFeedShare;
    public FeedVoipShareContent currentContent;
    public Message currentMessage;
    public SmartImageView ivPlaceHolder;
    public DmtTextView tvHint;
    public DmtTextView tvTitle;
    public final Lazy canCreateFsRoom$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(373));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final Lazy roomLiveClickListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 440));
    public final Lazy roomDeadClickListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 439));
    public final Lazy startActionClickListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 441));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final boolean getCanCreateFsRoom() {
        return ((Boolean) this.canCreateFsRoom$delegate.getValue()).booleanValue();
    }

    private final C0MFH getRoomDeadClickListener() {
        return (C0MFH) this.roomDeadClickListener$delegate.getValue();
    }

    public final C0MFH getRoomLiveClickListener() {
        return (C0MFH) this.roomLiveClickListener$delegate.getValue();
    }

    public final C0MFH getStartActionClickListener() {
        return (C0MFH) this.startActionClickListener$delegate.getValue();
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c_b_res_0x7f0a1945, false, false, 6);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1722590uoo e) {
        Long longOrNull;
        String roomIdV2;
        Intrinsics.checkNotNullParameter(e, "e");
        long j = e.LIZ;
        FeedVoipShareContent feedVoipShareContent = this.currentContent;
        if (feedVoipShareContent == null || (roomIdV2 = feedVoipShareContent.getRoomIdV2()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomIdV2)) == null) {
            longOrNull = 0L;
        }
        if (j == longOrNull.longValue()) {
            FeedVoipShareContent feedVoipShareContent2 = this.currentContent;
            if (feedVoipShareContent2 != null) {
                feedVoipShareContent2.setRemoteRoomAlive(false);
            }
            checkButtonState(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        SmartImageView smartImageView;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.tvTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._1_e_res_0x7f0ab7ca);
        this.tvHint = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._1_d_res_0x7f0ab7c9);
        this.ivPlaceHolder = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.na9);
        this.btnJoinFeedShare = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.cjo);
        if (ABIMExperienceOptPart1.LJFF() && (smartImageView = this.ivPlaceHolder) != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
        }
    }

    public final void checkButtonState(boolean z) {
        if (z) {
            AppCompatButton appCompatButton = this.btnJoinFeedShare;
            if (appCompatButton != null) {
                appCompatButton.setEnabled(true);
            }
            AppCompatButton appCompatButton2 = this.btnJoinFeedShare;
            if (appCompatButton2 != null) {
                appCompatButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.white));
            }
            AppCompatButton appCompatButton3 = this.btnJoinFeedShare;
            if (appCompatButton3 != null) {
                appCompatButton3.setText(R.string.__res_0x7f114d88);
            }
            DmtTextView dmtTextView = this.tvHint;
            if (dmtTextView != null) {
                dmtTextView.setText(R.string.__res_0x7f114d8a);
            }
            DmtTextView dmtTextView2 = this.tvHint;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060180));
                return;
            }
            return;
        }
        AppCompatButton appCompatButton4 = this.btnJoinFeedShare;
        if (appCompatButton4 != null) {
            appCompatButton4.setEnabled(false);
        }
        AppCompatButton appCompatButton5 = this.btnJoinFeedShare;
        if (appCompatButton5 != null) {
            appCompatButton5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060192));
        }
        AppCompatButton appCompatButton6 = this.btnJoinFeedShare;
        if (appCompatButton6 != null) {
            appCompatButton6.setBackgroundResource(R.color.BGInputReverse);
        }
        AppCompatButton appCompatButton7 = this.btnJoinFeedShare;
        int i = R.string.__res_0x7f114d89;
        if (appCompatButton7 != null) {
            appCompatButton7.setText(R.string.__res_0x7f114d89);
        }
        if (getCanCreateFsRoom()) {
            i = R.string.__res_0x7f114d8b;
        }
        DmtTextView dmtTextView3 = this.tvHint;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(i);
        }
        DmtTextView dmtTextView4 = this.tvHint;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060198));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams] */
    public final void startCallFeedShareClick(SessionInfo sessionInfo) {
        boolean z;
        String singleChatFromUserId;
        String conversationId;
        String secUid;
        IMUser singleChatFromUser;
        IMUser singleChatFromUser2;
        String conversationId2;
        XrMobEnterFrom xrMobEnterFrom;
        Map<String, String> ext;
        String str;
        if (!getCanCreateFsRoom()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f111221, 0, 12);
            return;
        }
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            z = true;
        } else {
            z = false;
        }
        String uid = null;
        longOrNull = null;
        longOrNull = null;
        Long longOrNull = null;
        uid = null;
        if (z) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Message message = this.currentMessage;
            if (message != null) {
                conversationId2 = message.getConversationId();
            } else {
                conversationId2 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
            if (conversationLJII != null) {
                if (sessionInfo != null && sessionInfo.getLoadingByHalfScreen()) {
                    xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
                } else {
                    xrMobEnterFrom = XrMobEnterFrom.CHAT;
                }
                XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_CALL_CARD.getValue(), null, null);
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:voip_room_id")) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                PlatformAbility.LIZIZ.getFeedLiveShare().LJII();
                objectRef.element = new StartIMGroupFeedShareParams("chat", "chat_card", "chat_feed_invite_message_card", "group", xrMobParams);
                IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy != null) {
                    xrtcProxy.LJJIIZI(longOrNull, conversationLJII.getConversationShortId(), (StartIMGroupFeedShareParams) objectRef.element, "chat_card", new ALambdaS111S0400000_34(longOrNull, (Long) this, (FeedVoipShareInviteCellUI) objectRef, (Ref.ObjectRef<StartIMGroupFeedShareParams>) sessionInfo, (SessionInfo) 2));
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1722610uoq xrtcAwemeService = PlatformAbility.LIZIZ.getXrtcAwemeService();
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
            conversationId = sessionInfo.getConversationId();
        } else {
            singleChatFromUserId = null;
            conversationId = null;
        }
        if (!xrtcAwemeService.LJJJI(singleChatFromUserId, conversationId, "FeedVoipShareInviteViewHolder")) {
            Activity activityLJ = C1740710vI2.LJ();
            if (activityLJ != null) {
                C1745020vOz.LJII(activityLJ, R.string.__res_0x7f114d8f, 0, 12);
                return;
            }
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        if (sessionInfo != null && (singleChatFromUser2 = sessionInfo.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser2.getUid();
        }
        c0ff8.LIZ.LIZ = uid;
        if (sessionInfo == null || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || (secUid = singleChatFromUser.getSecUid()) == null) {
            secUid = "";
        }
        c0ff8.LIZ.LIZIZ = secUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "FeedVoipShareInviteViewHolder-startCallFeedShareClick";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(sessionInfo, 570));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1959, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((FeedVoipShareInviteState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clickCard(com.bytedance.im.core.model.Message r14, boolean r15, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r16) throws java.lang.NumberFormatException {
        /*
            r13 = this;
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.15AS r1 = r0.getNetwork()
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            boolean r0 = r1.LJIIJJI(r0)
            r3 = 0
            if (r0 != 0) goto L20
            android.app.Activity r2 = X.C1740710vI2.LJ()
            if (r2 == 0) goto L1f
            r1 = 2131845460(0x7f116154, float:1.9324342E38)
            r0 = 12
            X.C1745020vOz.LJII(r2, r1, r3, r0)
        L1f:
            return
        L20:
            boolean r0 = X.C962700b3B.LIZJ
            r2 = 1
            r7 = r16
            if (r0 == 0) goto L41
            if (r7 == 0) goto L41
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r7.getSingleChatFromUser()
            if (r0 == 0) goto L41
            int r1 = r0.getFollowStatus()
            r0 = 2
            if (r1 == r0) goto L41
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131836847(0x7f113faf, float:1.9306872E38)
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
            return
        L41:
            r8 = r13
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent r0 = r8.currentContent
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getRoomIdV2()
            if (r0 == 0) goto L7d
            long r4 = java.lang.Long.parseLong(r0)
        L50:
            if (r15 == 0) goto Lbe
            if (r7 == 0) goto L7a
            int r1 = r7.getEnterFrom()
            r0 = 21
            if (r1 == r0) goto L77
            r0 = 22
            if (r1 != r0) goto L7a
            com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom r6 = com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom.IN_APP_PUSH
        L62:
            kotlin.jvm.internal.ALambdaS37S0300100_34 r3 = new kotlin.jvm.internal.ALambdaS37S0300100_34
            r9 = 1
            r3.<init>(r4, r6, r7, r8, r9)
            r11 = r14
            if (r11 == 0) goto L76
            if (r7 == 0) goto L80
            boolean r0 = r7.isGroupChat()
            if (r0 != r2) goto L80
            r3.invoke()
        L76:
            return
        L77:
            com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom r6 = com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom.OUT_APP_PUSH
            goto L62
        L7a:
            com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom r6 = com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom.CHAT_CARD
            goto L62
        L7d:
            r4 = 0
            goto L50
        L80:
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            if (r7 == 0) goto Lbc
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r7.getSingleChatFromUser()
            if (r0 == 0) goto Lbc
            java.lang.String r1 = r0.getUid()
        L91:
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            if (r7 == 0) goto La3
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r7.getSingleChatFromUser()
            if (r0 == 0) goto La3
            java.lang.String r1 = r0.getSecUid()
            if (r1 != 0) goto La5
        La3:
            java.lang.String r1 = ""
        La5:
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            java.lang.String r1 = "FeedVoipShareInviteViewHolder-clickCard"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            kotlin.jvm.internal.ALambdaS22S0300100_34 r6 = new kotlin.jvm.internal.ALambdaS22S0300100_34
            r12 = 1
            r7 = r7
            r8 = r3
            r9 = r4
            r6.<init>(r7, r8, r9, r11, r12)
            com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r0, r6)
            return
        Lbc:
            r1 = 0
            goto L91
        Lbe:
            r8.checkButtonState(r3)
            r8.startCallFeedShareClick(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite.FeedVoipShareInviteCellUI.clickCard(com.bytedance.im.core.model.Message, boolean, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }

    public void onBindState(FeedVoipShareInviteState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        DmtTextView dmtTextView;
        String string;
        long jLongValue;
        String roomIdV2;
        Long longOrNull;
        UrlModel coverUrl;
        List<String> urlList;
        String string2;
        View contentView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg = state.getMsg();
        if (msg != null && (contentView = getMHolderContext().getContentView()) != null) {
            contentView.setBackgroundResource(MessageCellStyleHelper.LIZ(msg.isSelf()).LJIIJ);
        }
        this.currentMessage = state.getMsg();
        FeedVoipShareContent content = state.getContent();
        this.currentContent = content;
        DmtTextView dmtTextView2 = this.tvTitle;
        if (dmtTextView2 != null) {
            if (content == null || (string2 = content.getTitle()) == null) {
                string2 = getItemView().getResources().getString(R.string.__res_0x7f114d91);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            dmtTextView2.setText(string2);
        }
        DmtTextView dmtTextView3 = this.tvHint;
        if ((dmtTextView3 == null || dmtTextView3.getText() == null) && (dmtTextView = this.tvHint) != null) {
            FeedVoipShareContent feedVoipShareContent = this.currentContent;
            if (feedVoipShareContent == null || (string = feedVoipShareContent.getSubTitle()) == null) {
                string = getItemView().getResources().getString(R.string.__res_0x7f114d90);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            dmtTextView.setText(string);
        }
        FeedVoipShareContent feedVoipShareContent2 = this.currentContent;
        if (feedVoipShareContent2 != null && (coverUrl = feedVoipShareContent2.getCoverUrl()) != null) {
            if (C0G0D.LIZIZ(coverUrl.getUrlList()).size() > 1 && (urlList = coverUrl.getUrlList()) != null) {
                urlList.remove(0);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.ivPlaceHolder);
            c555440Ljf.LIZ.setUrlModel(coverUrl);
            c555440Ljf.LIZ("cause_FeedVoipShareInviteViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        FeedVoipShareContent content2 = state.getContent();
        if (content2 != null && (roomIdV2 = content2.getRoomIdV2()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomIdV2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        FeedVoipShareContent feedVoipShareContent3 = this.currentContent;
        if (feedVoipShareContent3 != null && feedVoipShareContent3.getRemoteRoomAlive()) {
            IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
            if (iIMXRtcProxyLJJJLZIJ != null) {
                iIMXRtcProxyLJJJLZIJ.LJII(jLongValue, new ALambdaS918S0100000_34(this, 569));
            }
        } else {
            checkButtonState(false);
            getMHolderContext().LIZLLL(getRoomDeadClickListener());
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        this.alphaAnimTouchHandle.LJIIJ(this.btnJoinFeedShare);
    }
}
