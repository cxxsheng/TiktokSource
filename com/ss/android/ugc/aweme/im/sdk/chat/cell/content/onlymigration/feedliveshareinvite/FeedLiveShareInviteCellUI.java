package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MZ8;
import X.C14BS;
import X.C14K2;
import X.C1703780uKT;
import X.C1719980ukb;
import X.C1723450uqC;
import X.C1754620veT;
import X.C19273510Lq;
import X.C2000007lj;
import X.C20465414vp;
import X.C20465514vq;
import X.C568800MCl;
import X.InterfaceC581950MlK;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarListView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FeedLiveShareInviteCellUI extends AbsCellUI<FeedLiveShareInviteState> {
    public FeedLiveShareContent content;
    public Message currentMessage;
    public boolean isInviteeJoinRoom;
    public boolean isSelfMessage;
    public C1703780uKT itemData;
    public View mAvatarContainer;
    public DmtTextView mAvatarCount;
    public AvatarListView mAvatarListListView;
    public FeedLiveShareContent mContent;
    public Context mContext;
    public DmtTextView mDescriptionTv;
    public DmtTextView mInviteTips;
    public DmtTextView mInviteTv;
    public DmtTextView mNameTv;
    public View titleLayout;
    public final Lazy canCreateFsRoom$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(266));
    public final Set<String> roomIdSet = new LinkedHashSet();
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final int getIsInviteeJoinValue() {
        return this.isInviteeJoinRoom ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final String getBeforeUserType() {
        if (getCurrentMessage().isSelf()) {
            return "anchor";
        }
        return "guest";
    }

    private final boolean getCanCreateFsRoom() {
        return ((Boolean) this.canCreateFsRoom$delegate.getValue()).booleanValue();
    }

    private final int getConversationType() {
        if (getCurrentMessage().getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return 1;
        }
        return 0;
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(FeedLiveShareInviteCellLogic.class);
        }
        return null;
    }

    private final boolean isRoomOpen() {
        FeedLiveShareContent feedLiveShareContent = this.mContent;
        if (feedLiveShareContent != null && feedLiveShareContent.getStatus() == 1) {
            return true;
        }
        FeedLiveShareContent feedLiveShareContent2 = this.mContent;
        if (feedLiveShareContent2 != null && feedLiveShareContent2.getStatus() == 0) {
            return true;
        }
        return false;
    }

    private final void initBtnState() throws Resources.NotFoundException {
        int i;
        int i2;
        int i3;
        String string;
        refreshRoomStatus(false);
        boolean zIsRoomOpen = isRoomOpen();
        DmtTextView dmtTextView = this.mDescriptionTv;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDescriptionTv");
            dmtTextView = null;
        }
        dmtTextView.setEnabled(zIsRoomOpen);
        Resources resources = dmtTextView.getResources();
        if (zIsRoomOpen) {
            i = R.string.__res_0x7f1149cf;
        } else {
            i = R.string.__res_0x7f114a52;
        }
        dmtTextView.setText(resources.getString(i));
        Resources resources2 = dmtTextView.getResources();
        if (zIsRoomOpen) {
            i2 = R.color.__res_0x7f060180;
        } else {
            i2 = R.color.__res_0x7f060198;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, i2));
        if (zIsRoomOpen) {
            DmtTextView dmtTextView3 = this.mDescriptionTv;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDescriptionTv");
            } else {
                dmtTextView2 = dmtTextView3;
            }
            if (getCurrentMessage().isSelf()) {
                string = dmtTextView2.getResources().getString(R.string.__res_0x7f113fa0);
            } else {
                string = dmtTextView2.getResources().getString(R.string.__res_0x7f11435a);
            }
            dmtTextView2.setText(string);
            return;
        }
        DmtTextView dmtTextView4 = this.mDescriptionTv;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDescriptionTv");
        } else {
            dmtTextView2 = dmtTextView4;
        }
        if (getCanCreateFsRoom()) {
            i3 = R.string.__res_0x7f114ade;
        } else {
            i3 = R.string.__res_0x7f114adf;
        }
        dmtTextView2.setText(dmtTextView2.getResources().getString(i3));
    }

    public final void clickEnterRoom() {
        ConversationCoreInfo coreInfo;
        String name;
        String uid;
        String displayName;
        DefaultFlavorService.LIZIZ().LJIILJJIL();
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null && iIMXRtcProxyLJJJLZIJ.LJIIJJI()) {
            DmtToast.makeNeutralToast(getItemView().getContext(), R.string.__res_0x7f11babb).show();
            return;
        }
        FeedLiveShareContent feedLiveShareContent = this.mContent;
        if (feedLiveShareContent != null && feedLiveShareContent.getStatus() == 1) {
            return;
        }
        FeedLiveShareContent feedLiveShareContent2 = this.mContent;
        if (feedLiveShareContent2 != null && feedLiveShareContent2.getStatus() == 0) {
            return;
        }
        String conversationId = null;
        Context context = null;
        if (!getCanCreateFsRoom()) {
            Context context2 = this.mContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context = context2;
            }
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f111221).show();
            return;
        }
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        }
        C1719980ukb.LIZIZ(11, conversationId);
        IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
        C14K2 c14k2 = new C14K2();
        SessionInfo mSessionInfo2 = getMSessionInfo();
        String str = "";
        if (mSessionInfo2 instanceof SingleSessionInfo) {
            SingleSessionInfo singleSessionInfo = (SingleSessionInfo) mSessionInfo2;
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
        } else if (mSessionInfo2 instanceof GroupSessionInfo) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(mSessionInfo2.getConversationId());
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                str = name;
            }
            c14k2.LJIILLIIL = str;
            mSessionInfo2.getConversationId();
            c14k2.LJJIIZ = "group";
        }
        C19273510Lq c19273510Lq = new C19273510Lq();
        c19273510Lq.LIZ = "chat_card";
        getBeforeUserType();
        c14k2.LIZIZ = c19273510Lq;
        getBeforeUserType();
        iManageRoomServiceLJIIJJI.LIZJ(ViewUtils.getActivity(getItemView()), c14k2);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void updateContentBg(Message message) {
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(MessageCellStyleHelper.LIZ(message.isSelf()).LJIIJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getPrivacy(com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L1b
            long r3 = r7.getRoomType()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lf
            java.lang.String r5 = "friends"
        Le:
            return r5
        Lf:
            long r3 = r7.getRoomType()
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.String r5 = "private"
            if (r0 != 0) goto Le
            if (r7 == 0) goto Le
            long r3 = r7.getRoomType()
            r1 = 3
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L36
            long r3 = r7.getRoomType()
            r1 = 4
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Le
        L36:
            java.lang.String r5 = "double"
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite.FeedLiveShareInviteCellUI.getPrivacy(com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent):java.lang.String");
    }

    private final void refreshRoomStatus(boolean z) {
        FragmentActivity fragmentActivity;
        long jLJ;
        long jLIZLLL;
        String roomId;
        DmtTextView dmtTextView = this.mNameTv;
        Integer numValueOf = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
            dmtTextView = null;
        }
        Activity activity = ViewUtils.getActivity(dmtTextView);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            if (getCurrentMessage().isSelf()) {
                jLJ = C568800MCl.LIZLLL();
                jLIZLLL = C1754620veT.LJ(getCurrentMessage().getConversationId());
            } else {
                jLJ = C1754620veT.LJ(getCurrentMessage().getConversationId());
                jLIZLLL = C568800MCl.LIZLLL();
            }
            C20465414vp c20465414vpLIZ = C20465514vq.LIZ(fragmentActivity);
            String conversationId = getCurrentMessage().getConversationId();
            String uuid = getCurrentMessage().getUuid();
            FeedLiveShareContent feedLiveShareContent = this.mContent;
            if (feedLiveShareContent != null) {
                roomId = feedLiveShareContent.getRoomId();
            } else {
                roomId = null;
            }
            FeedLiveShareContent feedLiveShareContent2 = this.mContent;
            if (feedLiveShareContent2 != null) {
                numValueOf = Integer.valueOf(feedLiveShareContent2.getStatus());
            }
            c20465414vpLIZ.Yk1(numValueOf, Integer.valueOf(getConversationType()), 10, Long.valueOf(jLJ), Long.valueOf(getCurrentMessage().getCreatedAt()), Long.valueOf(jLIZLLL), conversationId, uuid, roomId, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mContext = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mNameTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.l78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mInviteTips = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ehv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mDescriptionTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.be__res_0x7f0a0db0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mAvatarContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mAvatarListListView = (AvatarListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bdk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mAvatarCount = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.l7__res_0x7f0a5234);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mInviteTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._0mc_res_0x7f0aad58);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.titleLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        DmtTextView dmtTextView = this.mInviteTv;
        View view = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTv");
            dmtTextView = null;
        }
        C2000007lj.LIZ(dmtTextView);
        DmtTextView dmtTextView2 = this.mInviteTv;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTv");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2647));
        if (this.isSelfMessage) {
            DmtTextView dmtTextView3 = this.mNameTv;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
                dmtTextView3 = null;
            }
            dmtTextView3.setVisibility(8);
            DmtTextView dmtTextView4 = this.mInviteTips;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                dmtTextView4 = null;
            }
            Context context2 = this.mContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            dmtTextView4.setText(context2.getString(R.string.__res_0x7f113fa3));
        } else {
            DmtTextView dmtTextView5 = this.mInviteTips;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                dmtTextView5 = null;
            }
            Context context3 = this.mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context3 = null;
            }
            dmtTextView5.setText(context3.getString(R.string.__res_0x7f113fa3));
        }
        View view2 = this.titleLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
        } else {
            view = view2;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1Cs1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view3 = this.a.titleLayout;
                DmtTextView dmtTextView6 = null;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                    view3 = null;
                }
                int measuredWidth = view3.getMeasuredWidth();
                DmtTextView dmtTextView7 = this.a.mInviteTips;
                if (dmtTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                    dmtTextView7 = null;
                }
                int measuredWidth2 = dmtTextView7.getMeasuredWidth();
                DmtTextView dmtTextView8 = this.a.mNameTv;
                if (dmtTextView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
                } else {
                    dmtTextView6 = dmtTextView8;
                }
                dmtTextView6.setMaxWidth(measuredWidth - measuredWidth2);
            }
        });
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1958, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((FeedLiveShareInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FeedLiveShareInviteState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C1703780uKT c1703780uKT;
        String string;
        String str;
        Long linkSeconds;
        String string2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        DmtTextView dmtTextView = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1703780uKT) {
            c1703780uKT = (C1703780uKT) c0mxr;
        } else {
            c1703780uKT = null;
        }
        this.itemData = c1703780uKT;
        Message msg$im_douyin_only_impl_release = state.getMsg$im_douyin_only_impl_release();
        Intrinsics.checkNotNull(msg$im_douyin_only_impl_release);
        setCurrentMessage(msg$im_douyin_only_impl_release);
        this.content = state.getContent$im_douyin_only_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        this.mContent = this.content;
        initBtnState();
        DmtTextView dmtTextView2 = this.mNameTv;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
            dmtTextView2 = null;
        }
        dmtTextView2.setVisibility(8);
        DmtTextView dmtTextView3 = this.mInviteTips;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
            dmtTextView3 = null;
        }
        if (this.isSelfMessage) {
            Context context = this.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            string = context.getString(R.string.__res_0x7f113fa2);
        } else {
            Context context2 = this.mContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            string = context2.getString(R.string.__res_0x7f113fa3);
        }
        dmtTextView3.setText(string);
        FeedLiveShareContent feedLiveShareContent = this.mContent;
        if (feedLiveShareContent != null) {
            Long linkDays = feedLiveShareContent.getLinkDays();
            long jLongValue = 0;
            if ((linkDays == null || linkDays.longValue() != 0) && ((linkSeconds = feedLiveShareContent.getLinkSeconds()) == null || linkSeconds.longValue() != 0)) {
                this.isInviteeJoinRoom = true;
                DmtTextView dmtTextView4 = this.mInviteTips;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                    dmtTextView4 = null;
                }
                dmtTextView4.setSingleLine(false);
                DmtTextView dmtTextView5 = this.mInviteTips;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                    dmtTextView5 = null;
                }
                dmtTextView5.setMaxLines(2);
                DmtTextView dmtTextView6 = this.mInviteTips;
                if (dmtTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInviteTips");
                    dmtTextView6 = null;
                }
                Long linkSeconds2 = feedLiveShareContent.getLinkSeconds();
                if (linkSeconds2 != null && linkSeconds2.longValue() >= 60) {
                    Context context3 = this.mContext;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context3 = null;
                    }
                    Object[] objArr = new Object[2];
                    objArr[0] = feedLiveShareContent.getLinkDays();
                    Long linkSeconds3 = feedLiveShareContent.getLinkSeconds();
                    if (linkSeconds3 != null) {
                        jLongValue = linkSeconds3.longValue();
                    }
                    objArr[1] = Long.valueOf(jLongValue / 60);
                    string2 = context3.getString(R.string.__res_0x7f114d04, objArr);
                } else {
                    Context context4 = this.mContext;
                    if (context4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context4 = null;
                    }
                    string2 = context4.getString(R.string.__res_0x7f114d05, feedLiveShareContent.getLinkDays(), feedLiveShareContent.getLinkSeconds());
                }
                dmtTextView6.setText(string2);
            }
        }
        FeedLiveShareContent feedLiveShareContent2 = this.mContent;
        if (feedLiveShareContent2 != null) {
            DmtTextView dmtTextView7 = this.mNameTv;
            if (dmtTextView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
            } else {
                dmtTextView = dmtTextView7;
            }
            dmtTextView.setText(feedLiveShareContent2.getOwnerName());
            if (!CollectionsKt___CollectionsKt.contains(this.roomIdSet, feedLiveShareContent2.getRoomId())) {
                Set<String> set = this.roomIdSet;
                String roomId = feedLiveShareContent2.getRoomId();
                String str2 = "";
                if (roomId == null) {
                    roomId = "";
                }
                set.add(roomId);
                if (isRoomOpen()) {
                    str = "on";
                } else {
                    str = "off";
                }
                IMobService mobService = C14BS.LIZIZ.getMobService();
                String roomOwnerId = feedLiveShareContent2.getRoomOwnerId();
                if (roomOwnerId == null) {
                    roomOwnerId = "";
                }
                String strValueOf = String.valueOf(getCurrentMessage().getSender());
                String roomId2 = feedLiveShareContent2.getRoomId();
                if (roomId2 != null) {
                    str2 = roomId2;
                }
                mobService.LIZIZ("chat", roomOwnerId, strValueOf, str2, getPrivacy(this.mContent), "co_play_watch", "chat", "live_cover", str, Integer.valueOf(getIsInviteeJoinValue()), Long.valueOf(getCurrentMessage().getCreatedAt()));
            }
        }
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS971S0100000_34 aLambdaS971S0100000_34 = new ALambdaS971S0100000_34(this, 41);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS971S0100000_34));
    }
}
