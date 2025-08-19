package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live;

import X.C14K2;
import X.C1703780uKT;
import X.C1719980ukb;
import X.C1723450uqC;
import X.C19273510Lq;
import X.C2000007lj;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FeedLiveShareInviteViewHolder extends BasicViewHolder<C1703780uKT> {
    public Context M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public View Q4;
    public DmtTextView R4;
    public View S4;
    public boolean T4;
    public FeedLiveShareContent U4;
    public final Lazy V4;
    public final Set<String> W4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    public final boolean p4() {
        FeedLiveShareContent feedLiveShareContent = this.U4;
        if (feedLiveShareContent != null && feedLiveShareContent.getStatus() == 1) {
            return true;
        }
        FeedLiveShareContent feedLiveShareContent2 = this.U4;
        if (feedLiveShareContent2 != null && feedLiveShareContent2.getStatus() == 0) {
            return true;
        }
        return false;
    }

    public final void o4() {
        ConversationCoreInfo coreInfo;
        String name;
        String uid;
        String displayName;
        DefaultFlavorService.LIZIZ().LJIILJJIL();
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null && iIMXRtcProxyLJJJLZIJ.LJIIJJI()) {
            DmtToast.makeNeutralToast(this.itemView.getContext(), R.string.__res_0x7f11babb).show();
            return;
        }
        FeedLiveShareContent feedLiveShareContent = this.U4;
        if (feedLiveShareContent != null && feedLiveShareContent.getStatus() == 1) {
            return;
        }
        FeedLiveShareContent feedLiveShareContent2 = this.U4;
        if (feedLiveShareContent2 != null && feedLiveShareContent2.getStatus() == 0) {
            return;
        }
        String conversationId = null;
        Context context = null;
        if (!((Boolean) this.V4.getValue()).booleanValue()) {
            Context context2 = this.M4;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context = context2;
            }
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f111221).show();
            return;
        }
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        }
        C1719980ukb.LIZIZ(11, conversationId);
        IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
        C14K2 c14k2 = new C14K2();
        SessionInfo sessionInfo2 = this.n4;
        String str = "";
        if (sessionInfo2 instanceof SingleSessionInfo) {
            SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo2;
            IMUser fromUser = singleSessionInfo.getFromUser();
            if (fromUser == null || (uid = fromUser.getUid()) == null) {
                uid = "";
            }
            c14k2.LJIILL = uid;
            IMUser fromUser2 = singleSessionInfo.getFromUser();
            if (fromUser2 != null) {
                fromUser2.getSecUid();
            }
            IMUser fromUser3 = singleSessionInfo.getFromUser();
            if (fromUser3 != null && (displayName = fromUser3.getDisplayName()) != null) {
                str = displayName;
            }
            c14k2.LJIILLIIL = str;
            IMUser fromUser4 = singleSessionInfo.getFromUser();
            if (fromUser4 != null) {
                fromUser4.getFollowStatus();
            }
            c14k2.LJJIIZ = "personal";
        } else if (sessionInfo2 instanceof GroupSessionInfo) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo2.getConversationId());
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                str = name;
            }
            c14k2.LJIILLIIL = str;
            sessionInfo2.getConversationId();
            c14k2.LJJIIZ = "group";
        }
        C19273510Lq c19273510Lq = new C19273510Lq();
        c19273510Lq.LIZ = "chat_card";
        Z2().isSelf();
        c14k2.LIZIZ = c19273510Lq;
        Z2().isSelf();
        iManageRoomServiceLJIIJJI.LIZJ(ViewUtils.getActivity(this.itemView), c14k2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.M4 = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ehv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.P4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.be__res_0x7f0a0db0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.Q4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bac), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bdk), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l7__res_0x7f0a5234);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.R4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0mc_res_0x7f0aad58);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.S4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        DmtTextView dmtTextView = this.R4;
        View view = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTv");
            dmtTextView = null;
        }
        C2000007lj.LIZ(dmtTextView);
        DmtTextView dmtTextView2 = this.R4;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTv");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2664));
        if (this.g2) {
            DmtTextView dmtTextView3 = this.N4;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
                dmtTextView3 = null;
            }
            dmtTextView3.setVisibility(8);
            DmtTextView dmtTextView4 = this.O4;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                dmtTextView4 = null;
            }
            Context context2 = this.M4;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            dmtTextView4.setText(context2.getString(R.string.__res_0x7f113fa3));
        } else {
            DmtTextView dmtTextView5 = this.O4;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                dmtTextView5 = null;
            }
            Context context3 = this.M4;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context3 = null;
            }
            dmtTextView5.setText(context3.getString(R.string.__res_0x7f113fa3));
        }
        View view2 = this.S4;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
        } else {
            view = view2;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1Cs2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view3 = this.a.S4;
                DmtTextView dmtTextView6 = null;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                    view3 = null;
                }
                int measuredWidth = view3.getMeasuredWidth();
                DmtTextView dmtTextView7 = this.a.O4;
                if (dmtTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                    dmtTextView7 = null;
                }
                int measuredWidth2 = dmtTextView7.getMeasuredWidth();
                DmtTextView dmtTextView8 = this.a.N4;
                if (dmtTextView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
                } else {
                    dmtTextView6 = dmtTextView8;
                }
                dmtTextView6.setMaxWidth(measuredWidth - measuredWidth2);
            }
        });
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLiveShareInviteViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.V4 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(274));
        this.W4 = new LinkedHashSet();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(msg.isSelf()).LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIg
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0259  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v11 */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r29, int r30, java.util.List r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.FeedLiveShareInviteViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
