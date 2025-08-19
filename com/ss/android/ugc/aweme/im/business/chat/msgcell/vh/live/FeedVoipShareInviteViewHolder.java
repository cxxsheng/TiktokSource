package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live;

import X.C0FF8;
import X.C0G0D;
import X.C0MU8;
import X.C1722590uoo;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C555440Ljf;
import X.C571770MNw;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1722610uoq;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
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
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FeedVoipShareInviteViewHolder extends BasicViewHolder<C0MU8> {
    public final Lazy M4;
    public final DmtTextView N4;
    public final DmtTextView O4;
    public final SmartImageView P4;
    public final AppCompatButton Q4;
    public FeedVoipShareContent R4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, false, false, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams] */
    public final void q4() {
        boolean z;
        String singleChatFromUserId;
        String conversationId;
        String secUid;
        IMUser singleChatFromUser;
        IMUser singleChatFromUser2;
        XrMobEnterFrom xrMobEnterFrom;
        Map<String, String> ext;
        String str;
        if (!((Boolean) this.M4.getValue()).booleanValue()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f111221, 0, 12);
            return;
        }
        SessionInfo sessionInfo = this.n4;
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
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
            if (conversationLJII != null) {
                SessionInfo sessionInfo2 = this.n4;
                if (sessionInfo2 != null && sessionInfo2.getLoadingByHalfScreen()) {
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
                    xrtcProxy.LJJIIZI(longOrNull, conversationLJII.getConversationShortId(), (StartIMGroupFeedShareParams) objectRef.element, "chat_card", new ALambdaS257S0300000_34(longOrNull, (Long) this, (FeedVoipShareInviteViewHolder) objectRef, (Ref.ObjectRef<StartIMGroupFeedShareParams>) 19));
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1722610uoq xrtcAwemeService = PlatformAbility.LIZIZ.getXrtcAwemeService();
        SessionInfo sessionInfo3 = this.n4;
        if (sessionInfo3 != null) {
            singleChatFromUserId = sessionInfo3.getSingleChatFromUserId();
        } else {
            singleChatFromUserId = null;
        }
        SessionInfo sessionInfo4 = this.n4;
        if (sessionInfo4 != null) {
            conversationId = sessionInfo4.getConversationId();
        } else {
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
        SessionInfo sessionInfo5 = this.n4;
        if (sessionInfo5 != null && (singleChatFromUser2 = sessionInfo5.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser2.getUid();
        }
        c0ff8.LIZ.LIZ = uid;
        SessionInfo sessionInfo6 = this.n4;
        if (sessionInfo6 == null || (singleChatFromUser = sessionInfo6.getSingleChatFromUser()) == null || (secUid = singleChatFromUser.getSecUid()) == null) {
            secUid = "";
        }
        c0ff8.LIZ.LIZIZ = secUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "FeedVoipShareInviteViewHolder-startCallFeedShareClick";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 645));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.u2).LJIIJ);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1722590uoo e) {
        Long longOrNull;
        FeedVoipShareContent feedVoipShareContent;
        String roomIdV2;
        Intrinsics.checkNotNullParameter(e, "e");
        long j = e.LIZ;
        BaseContent baseContent = this.C1;
        FeedVoipShareContent feedVoipShareContent2 = null;
        if (!(baseContent instanceof FeedVoipShareContent) || (feedVoipShareContent = (FeedVoipShareContent) baseContent) == null || (roomIdV2 = feedVoipShareContent.getRoomIdV2()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomIdV2)) == null) {
            longOrNull = 0L;
        }
        if (j == longOrNull.longValue()) {
            BaseContent baseContent2 = this.C1;
            if (baseContent2 instanceof FeedVoipShareContent) {
                feedVoipShareContent2 = (FeedVoipShareContent) baseContent2;
            }
            if (feedVoipShareContent2 != null) {
                feedVoipShareContent2.setRemoteRoomAlive(false);
            }
            o4(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVoipShareInviteViewHolder(View itemView) {
        GenericDraweeHierarchy hierarchy;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(397));
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_e_res_0x7f0ab7ca);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_d_res_0x7f0ab7c9);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.na9);
        if (ABIMExperienceOptPart1.LJFF() && smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
        }
        this.P4 = smartImageView;
        this.Q4 = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cjo);
    }

    public final void o4(boolean z) {
        if (z) {
            AppCompatButton appCompatButton = this.Q4;
            if (appCompatButton != null) {
                appCompatButton.setEnabled(true);
            }
            AppCompatButton appCompatButton2 = this.Q4;
            if (appCompatButton2 != null) {
                appCompatButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.white));
            }
            AppCompatButton appCompatButton3 = this.Q4;
            if (appCompatButton3 != null) {
                appCompatButton3.setText(R.string.__res_0x7f114d88);
            }
            this.O4.setText(R.string.__res_0x7f114d8a);
            this.O4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060180));
            return;
        }
        AppCompatButton appCompatButton4 = this.Q4;
        if (appCompatButton4 != null) {
            appCompatButton4.setEnabled(false);
        }
        AppCompatButton appCompatButton5 = this.Q4;
        if (appCompatButton5 != null) {
            appCompatButton5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060192));
        }
        this.Q4.setBackgroundResource(R.color.BGInputReverse);
        AppCompatButton appCompatButton6 = this.Q4;
        int i = R.string.__res_0x7f114d89;
        if (appCompatButton6 != null) {
            appCompatButton6.setText(R.string.__res_0x7f114d89);
        }
        if (((Boolean) this.M4.getValue()).booleanValue()) {
            i = R.string.__res_0x7f114d8b;
        }
        this.O4.setText(i);
        this.O4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060198));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIY
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p4(com.bytedance.im.core.model.Message r16, boolean r17) {
        /*
            r15 = this;
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.15AS r1 = r0.getNetwork()
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            boolean r0 = r1.LJIIJJI(r0)
            r4 = 0
            if (r0 != 0) goto L20
            android.app.Activity r2 = X.C1740710vI2.LJ()
            if (r2 == 0) goto L1f
            r1 = 2131845460(0x7f116154, float:1.9324342E38)
            r0 = 12
            X.C1745020vOz.LJII(r2, r1, r4, r0)
        L1f:
            return
        L20:
            r5 = r15
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r5.n4
            boolean r0 = X.C962700b3B.LIZJ
            r2 = 1
            if (r0 == 0) goto L42
            if (r1 == 0) goto L42
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r1.getSingleChatFromUser()
            if (r0 == 0) goto L42
            int r1 = r0.getFollowStatus()
            r0 = 2
            if (r1 == r0) goto L42
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131836847(0x7f113faf, float:1.9306872E38)
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
            return
        L42:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = r5.C1
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent
            r1 = 0
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent r3 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent) r3
            if (r3 == 0) goto L8c
            java.lang.String r0 = r3.getRoomIdV2()
            if (r0 == 0) goto L8c
            long r7 = java.lang.Long.parseLong(r0)
        L57:
            if (r17 == 0) goto Lcc
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.n4
            if (r0 == 0) goto L89
            int r3 = r0.getEnterFrom()
            r0 = 21
            if (r3 == r0) goto L86
            r0 = 22
            if (r3 != r0) goto L89
            com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom r12 = com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom.IN_APP_PUSH
        L6b:
            kotlin.jvm.internal.ALambdaS67S0200100_34 r6 = new kotlin.jvm.internal.ALambdaS67S0200100_34
            r14 = 1
            r9 = r6
            r10 = r7
            r13 = r5
            r9.<init>(r10, r12, r13, r14)
            r9 = r16
            if (r9 == 0) goto L85
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.n4
            if (r0 == 0) goto L8f
            boolean r0 = r0.isGroupChat()
            if (r0 != r2) goto L8f
            r6.invoke()
        L85:
            return
        L86:
            com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom r12 = com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom.OUT_APP_PUSH
            goto L6b
        L89:
            com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom r12 = com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom.CHAT_CARD
            goto L6b
        L8c:
            r7 = 0
            goto L57
        L8f:
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.n4
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            if (r0 == 0) goto La2
            java.lang.String r1 = r0.getUid()
        La2:
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.n4
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.getSecUid()
            if (r1 != 0) goto Lb8
        Lb6:
            java.lang.String r1 = ""
        Lb8:
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            java.lang.String r1 = "FeedVoipShareInviteViewHolder-clickCard"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            kotlin.jvm.internal.ALambdaS22S0300100_34 r4 = new kotlin.jvm.internal.ALambdaS22S0300100_34
            r10 = 2
            r4.<init>(r5, r6, r7, r9, r10)
            com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r0, r4)
            return
        Lcc:
            r5.o4(r4)
            r5.q4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder.p4(com.bytedance.im.core.model.Message, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) throws Resources.NotFoundException {
        DmtTextView dmtTextView;
        String string;
        long jLongValue;
        FeedVoipShareContent feedVoipShareContent;
        String roomIdV2;
        Long longOrNull;
        UrlModel coverUrl;
        List<String> urlList;
        String string2;
        C0MU8 item = (C0MU8) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        FeedVoipShareContent feedVoipShareContent2 = (FeedVoipShareContent) item.LIZIZ;
        this.R4 = feedVoipShareContent2;
        DmtTextView dmtTextView2 = this.N4;
        if (dmtTextView2 != null) {
            if (feedVoipShareContent2 == null || (string2 = feedVoipShareContent2.getTitle()) == null) {
                string2 = this.itemView.getResources().getString(R.string.__res_0x7f114d91);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            dmtTextView2.setText(string2);
        }
        DmtTextView dmtTextView3 = this.O4;
        if ((dmtTextView3 == null || dmtTextView3.getText() == null) && (dmtTextView = this.O4) != null) {
            FeedVoipShareContent feedVoipShareContent3 = this.R4;
            if (feedVoipShareContent3 == null || (string = feedVoipShareContent3.getSubTitle()) == null) {
                string = this.itemView.getResources().getString(R.string.__res_0x7f114d90);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            dmtTextView.setText(string);
        }
        FeedVoipShareContent feedVoipShareContent4 = this.R4;
        if (feedVoipShareContent4 != null && (coverUrl = feedVoipShareContent4.getCoverUrl()) != null) {
            if (C0G0D.LIZIZ(coverUrl.getUrlList()).size() > 1 && (urlList = coverUrl.getUrlList()) != null) {
                urlList.remove(0);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.P4);
            c555440Ljf.LIZ.setUrlModel(coverUrl);
            c555440Ljf.LIZ("cause_FeedVoipShareInviteViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof FeedVoipShareContent) && (feedVoipShareContent = (FeedVoipShareContent) baseContent) != null && (roomIdV2 = feedVoipShareContent.getRoomIdV2()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomIdV2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        FeedVoipShareContent feedVoipShareContent5 = this.R4;
        if (feedVoipShareContent5 != null && feedVoipShareContent5.getRemoteRoomAlive()) {
            IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
            if (iIMXRtcProxyLJJJLZIJ != null) {
                iIMXRtcProxyLJJJLZIJ.LJII(jLongValue, new ALambdaS475S0200000_2(this, item, 32));
            }
        } else {
            o4(false);
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZLLL(new ACListenerS16S0200000_2(this, item, 643));
            }
        }
        this.V1.LJIIL(this.x);
        this.V1.LJIIJ(this.Q4);
    }
}
