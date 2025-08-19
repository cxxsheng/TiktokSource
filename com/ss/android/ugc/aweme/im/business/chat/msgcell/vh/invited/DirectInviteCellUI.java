package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.invited;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1726060uuP;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C19326410cV;
import X.C20465414vp;
import X.C20465514vq;
import X.C555440Ljf;
import X.C568800MCl;
import X.C576890MdA;
import X.C576900MdB;
import X.InterfaceC581950MlK;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DirectInviteCellUI extends AbsCellUI<DirectInviteState> {
    public DirectInviteContent content;
    public Message currentMessage;
    public C20465414vp imChatLiveViewModel;
    public RemoteImageView imgCover;
    public boolean isInviteeJoinedRoom;
    public boolean isSelfMessage;
    public C576900MdB itemData;
    public TextView txtAccept;
    public TextView txtSubTitlePart1;
    public TextView txtSubTitlePart2;
    public TextView txtTitlePart1;
    public TextView txtTitlePart2;
    public final int eventShow = 10;
    public final int eventClick = 20;
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final int getIsInviteeJoinValue() {
        return this.isInviteeJoinedRoom ? 1 : 0;
    }

    public final C20465414vp getImChatLiveViewModel() {
        return this.imChatLiveViewModel;
    }

    public final RemoteImageView getImgCover() {
        return this.imgCover;
    }

    public final TextView getTxtAccept() {
        return this.txtAccept;
    }

    public final TextView getTxtSubTitlePart1() {
        return this.txtSubTitlePart1;
    }

    public final TextView getTxtSubTitlePart2() {
        return this.txtSubTitlePart2;
    }

    public final TextView getTxtTitlePart1() {
        return this.txtTitlePart1;
    }

    public final TextView getTxtTitlePart2() {
        return this.txtTitlePart2;
    }

    public final String getUid() {
        return this.uid;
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

    private final boolean isFriendRoomCardUseNewStyle() {
        return this.itemData instanceof C576890MdA;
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

    private final C576900MdB getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.invited.DirectInviteData");
        return (C576900MdB) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(DirectInviteCellLogic.class);
        }
        return null;
    }

    private final String getRoomPrivacy() {
        String extValue = getCurrentMessage().getExtValue("a:s_ktv_room_privacy");
        if (extValue == null) {
            return "";
        }
        switch (extValue.hashCode()) {
            case 49:
                if (!extValue.equals(ProfileManager.VERSION)) {
                    return "";
                }
                return "friends";
            case 50:
                if (!extValue.equals("2")) {
                    return "";
                }
                return "private";
            case 51:
                if (!extValue.equals("3")) {
                    return "";
                }
                return "double";
            case 52:
                if (!extValue.equals("4")) {
                    return "";
                }
                return "double";
            default:
                return "";
        }
    }

    public final void setImChatLiveViewModel(C20465414vp c20465414vp) {
        this.imChatLiveViewModel = c20465414vp;
    }

    public final void setImgCover(RemoteImageView remoteImageView) {
        this.imgCover = remoteImageView;
    }

    public final void setTxtAccept(TextView textView) {
        this.txtAccept = textView;
    }

    public final void setTxtSubTitlePart1(TextView textView) {
        this.txtSubTitlePart1 = textView;
    }

    public final void setTxtSubTitlePart2(TextView textView) {
        this.txtSubTitlePart2 = textView;
    }

    public final void setTxtTitlePart1(TextView textView) {
        this.txtTitlePart1 = textView;
    }

    public final void setTxtTitlePart2(TextView textView) {
        this.txtTitlePart2 = textView;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    private final boolean hasRoomStateData(DirectInviteContent directInviteContent) {
        if (directInviteContent.getStatus() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final boolean isRoomOpen(DirectInviteContent directInviteContent) {
        if (directInviteContent != null) {
            if (directInviteContent.getStatus() == 1 || directInviteContent.getStatus() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void reportLiveShow(DirectInviteContent directInviteContent) {
        String ldiSchema;
        if (directInviteContent != null) {
            ldiSchema = directInviteContent.getLdiSchema();
        } else {
            ldiSchema = null;
        }
        String queryParameter = Uri.parse(ldiSchema).getQueryParameter("from_user_type");
        new C1854550yFe();
        C1854550yFe.LJIIIZ("chat", "live_cover", directInviteContent.getItemId(), directInviteContent.getOwnerId(), String.valueOf(getCurrentMessage().getSender()), null, null, null, queryParameter);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.txtTitlePart1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3oh_res_0x7f0ac0a4);
        this.txtTitlePart2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3oi_res_0x7f0ac0a5);
        this.txtSubTitlePart1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3oe_res_0x7f0ac0a1);
        this.txtSubTitlePart2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3of_res_0x7f0ac0a2);
        this.txtAccept = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3no_res_0x7f0ac083);
        this.imgCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.li_);
        Activity activity = ViewUtils.getActivity(this.txtTitlePart1);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            this.imChatLiveViewModel = C20465514vq.LIZ(fragmentActivity);
        }
    }

    private final void reportFamiliarKtvShow(DirectInviteContent directInviteContent) {
        String ownerId;
        String str;
        String itemIdStr = null;
        if (directInviteContent != null) {
            ownerId = directInviteContent.getOwnerId();
        } else {
            ownerId = null;
        }
        if (!isRoomOpen(directInviteContent)) {
            str = "off";
        } else {
            str = "on";
        }
        String strValueOf = String.valueOf(getCurrentMessage().getSender());
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("enter_from_merge", "chat");
        c1849320y7D.LJJIFFI("enter_method", "live_cover");
        c1849320y7D.LJJIFFI("action_type", "click");
        c1849320y7D.LJJIFFI("anchor_id", ownerId);
        if (directInviteContent != null) {
            itemIdStr = directInviteContent.getItemIdStr();
        }
        c1849320y7D.LJJIFFI("room_id", itemIdStr);
        c1849320y7D.LJJIFFI("user_id", strValueOf);
        c1849320y7D.LJJIFFI("function_type", "co_play_ktv");
        c1849320y7D.LJJIFFI("privacy_status", getRoomPrivacy());
        c1849320y7D.LJJIFFI("distribute_source", getDistributeSource(ownerId, strValueOf));
        c1849320y7D.LJJIFFI("open_status", str);
        if (Intrinsics.areEqual(str, "off")) {
            c1849320y7D.LJIL(getIsInviteeJoinValue(), "is_invitee_join");
        }
        c1849320y7D.LJIJJLI(getCurrentMessage().getCreatedAt(), "chat_card_create_ts");
        C1866710yZG.LJFF("livesdk_co_play_show", c1849320y7D.builder());
    }

    private final void updateContentBg(Message message) {
        if (message == null) {
            return;
        }
        if (isFriendRoomCardUseNewStyle()) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(MessageCellStyleHelper.LIZ(this.isSelfMessage).LJIIJ);
            }
            TextView textView = this.txtTitlePart1;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
            }
            TextView textView2 = this.txtTitlePart2;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.TextPrimary));
            }
            TextView textView3 = this.txtSubTitlePart1;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView3.getContext(), R.color.__res_0x7f060198));
            }
            TextView textView4 = this.txtSubTitlePart2;
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), R.color.__res_0x7f060198));
                return;
            }
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView2 = getMHolderContext().getContentView();
        if (contentView2 != null) {
            contentView2.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        TextView textView5 = this.txtTitlePart1;
        if (textView5 != null) {
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView5.getContext(), c0mysLIZ.LJIIJJI));
        }
        TextView textView6 = this.txtTitlePart2;
        if (textView6 != null) {
            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView6.getContext(), c0mysLIZ.LJIIJJI));
        }
        TextView textView7 = this.txtSubTitlePart1;
        if (textView7 != null) {
            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView7.getContext(), c0mysLIZ.LJIIL));
        }
        TextView textView8 = this.txtSubTitlePart2;
        if (textView8 == null) {
            return;
        }
        textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView8.getContext(), c0mysLIZ.LJIIL));
    }

    private final void initBtnState(DirectInviteContent directInviteContent) throws Resources.NotFoundException {
        String ldiBtnText;
        String string;
        TextView textView = this.txtAccept;
        if (textView != null) {
            textView.setEnabled(isRoomOpen(directInviteContent));
            if (textView.isEnabled()) {
                textView.setBackgroundResource(R.drawable.im_shape_red_corner_2dp);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.white));
                textView.setText(directInviteContent.getLdiBtnText());
            } else {
                textView.setBackgroundResource(R.drawable.im_shape_gray_corner_2dp);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.TextReverse3));
                if (!TextUtils.isEmpty(directInviteContent.getLdiBtnTextDisable())) {
                    ldiBtnText = directInviteContent.getLdiBtnTextDisable();
                } else {
                    ldiBtnText = directInviteContent.getLdiBtnText();
                }
                textView.setText(ldiBtnText);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, directInviteContent, 639));
            PlatformAbility.LIZIZ.getFeedLiveShare().LJIIIZ(this.txtAccept);
            if (textView.isEnabled()) {
                TextView textView2 = this.txtSubTitlePart1;
                if (textView2 != null) {
                    textView2.setText(textView2.getResources().getString(R.string.__res_0x7f1149cf));
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.__res_0x7f060180));
                }
                TextView textView3 = this.txtSubTitlePart2;
                if (textView3 != null) {
                    textView3.setText("");
                }
            } else {
                TextView textView4 = this.txtSubTitlePart1;
                if (textView4 != null) {
                    textView4.setText(textView4.getResources().getString(R.string.__res_0x7f114a52));
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView4.getResources(), R.color.__res_0x7f060198));
                }
                TextView textView5 = this.txtSubTitlePart2;
                if (textView5 != null) {
                    textView5.setText("");
                }
            }
            if (isFriendRoomCardUseNewStyle()) {
                if (textView.isEnabled()) {
                    TextView textView6 = this.txtSubTitlePart2;
                    if (textView6 != null) {
                        if (this.isSelfMessage) {
                            string = textView.getResources().getString(R.string.__res_0x7f114377);
                        } else {
                            string = textView.getResources().getString(R.string.__res_0x7f114353);
                        }
                        textView6.setText(string);
                    }
                } else {
                    TextView textView7 = this.txtSubTitlePart2;
                    if (textView7 != null) {
                        textView7.setText(textView.getResources().getString(R.string.__res_0x7f114ade));
                    }
                }
            }
        }
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS623S0200000_48 aLambdaS623S0200000_48 = new ALambdaS623S0200000_48(this, directInviteContent, 1);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS623S0200000_48));
    }

    private final String getDistributeSource(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.equals(str, str2)) {
            return "anchor";
        }
        return "chat_guest";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d194e, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void tryReport(int i, DirectInviteContent directInviteContent) {
        String str;
        if (!hasRoomStateData(directInviteContent)) {
            return;
        }
        if (i == this.eventShow) {
            long msgId = getCurrentMessage().getMsgId();
            if (this.imChatLiveViewModel != null && (!r0.a.contains(Long.valueOf(msgId)))) {
                C20465414vp c20465414vp = this.imChatLiveViewModel;
                if (c20465414vp != null) {
                    c20465414vp.a.add(Long.valueOf(msgId));
                }
            } else {
                return;
            }
        }
        if (directInviteContent.getType() == 7805) {
            reportFamiliarKtvShow(directInviteContent);
            return;
        }
        if (directInviteContent.getStatus() == 1) {
            str = "live";
        } else {
            str = "end";
        }
        if (i == this.eventShow) {
            PlatformAbility.LIZIZ.getRelation().LJJJJI(1, new C19326410cV(directInviteContent), getCurrentMessage(), str);
        } else {
            if (i != this.eventClick) {
                return;
            }
            PlatformAbility.LIZIZ.getRelation().LJJJJI(2, new C19326410cV(directInviteContent), getCurrentMessage(), str);
        }
    }

    public final void clickEnterRoom(View view, DirectInviteContent directInviteContent) {
        String ldiSchema;
        DefaultFlavorService.LIZIZ().LJIILJJIL();
        if (directInviteContent != null) {
            ldiSchema = directInviteContent.getLdiSchema();
        } else {
            ldiSchema = null;
        }
        if (!TextUtils.isEmpty(ldiSchema) && directInviteContent != null) {
            if (directInviteContent.getStatus() == 1 || directInviteContent.getStatus() == 0) {
                if (directInviteContent.getType() != 7805) {
                    C1726060uuP.LIZJ(directInviteContent.getLdiSchema(), "direct_invite", "smart_router");
                }
                tryReport(this.eventClick, directInviteContent);
                refreshRoomStatus(true, directInviteContent);
            }
        }
    }

    public final void refreshRoomStatus(boolean z, DirectInviteContent content) {
        FragmentActivity fragmentActivity;
        long jLJ;
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(content, "content");
        Activity activity = ViewUtils.getActivity(this.txtTitlePart1);
        String uuid = null;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            if (this.isSelfMessage) {
                jLJ = C568800MCl.LIZLLL();
                jLIZLLL = C1754620veT.LJ(getCurrentMessage().getConversationId());
            } else {
                jLJ = C1754620veT.LJ(getCurrentMessage().getConversationId());
                jLIZLLL = C568800MCl.LIZLLL();
            }
            C20465414vp c20465414vpLIZ = C20465514vq.LIZ(fragmentActivity);
            String conversationId = getCurrentMessage().getConversationId();
            Message currentMessage = getCurrentMessage();
            if (currentMessage != null) {
                uuid = currentMessage.getUuid();
            }
            c20465414vpLIZ.Yk1(Integer.valueOf(content.getStatus()), Integer.valueOf(getConversationType()), 11, Long.valueOf(jLJ), Long.valueOf(getCurrentMessage().getCreatedAt()), Long.valueOf(jLIZLLL), conversationId, uuid, content.getItemId(), z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((DirectInviteState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(DirectInviteState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Object obj;
        Long linkSeconds;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C576900MdB c576900MdB = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C576900MdB) {
            c576900MdB = (C576900MdB) obj;
        }
        this.itemData = c576900MdB;
        Message msg$im_single_impl_release = state.getMsg$im_single_impl_release();
        Intrinsics.checkNotNull(msg$im_single_impl_release);
        setCurrentMessage(msg$im_single_impl_release);
        this.content = state.getContent$im_single_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        DirectInviteContent directInviteContent = (DirectInviteContent) getItem().LIZIZ;
        if (directInviteContent != null) {
            TextView textView = this.txtTitlePart1;
            if (textView != null) {
                textView.setText(directInviteContent.getLdiTitlePart1());
            }
            TextView textView2 = this.txtTitlePart2;
            if (textView2 != null) {
                textView2.setText(directInviteContent.getLdiTitlePart2());
            }
            TextView textView3 = this.txtSubTitlePart1;
            if (textView3 != null) {
                textView3.setText(directInviteContent.getLdiSubTitlePart1());
            }
            TextView textView4 = this.txtSubTitlePart2;
            if (textView4 != null) {
                textView4.setText(directInviteContent.getLdiSubTitlePart2());
            }
            if (directInviteContent.getType() != 7805 && directInviteContent.getType() != 7802) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.imgCover);
                String ldiImgUrl = directInviteContent.getLdiImgUrl();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = ldiImgUrl;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_DirectInviteViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            } else {
                FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.imgCover);
                frescoLoadParams2.LJ = R.drawable.im_cover_familiar_ktv;
                frescoLoadParams2.setCallerId("cause_DirectInviteViewHolder1");
                ImFrescoHelper.loadFresco(frescoLoadParams2);
            }
            if (isFriendRoomCardUseNewStyle()) {
                FrescoLoadParams frescoLoadParams3 = new FrescoLoadParams(this.imgCover);
                frescoLoadParams3.LJ = R.drawable.im_cover_familiar_ktv;
                frescoLoadParams3.setCallerId("cause_DirectInviteViewHolder3");
                ImFrescoHelper.loadFresco(frescoLoadParams3);
            }
            refreshRoomStatus(false, directInviteContent);
        }
        if (isFriendRoomCardUseNewStyle()) {
            TextView textView5 = this.txtTitlePart1;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.txtTitlePart2;
            if (textView6 != null) {
                if (this.isSelfMessage) {
                    string2 = ViewUtils.getActivity(this.txtTitlePart1).getString(R.string.__res_0x7f114378);
                } else {
                    string2 = ViewUtils.getActivity(this.txtTitlePart1).getString(R.string.__res_0x7f114354);
                }
                textView6.setText(string2);
            }
            TextView textView7 = this.txtSubTitlePart1;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = this.txtSubTitlePart2;
            if (textView8 != null) {
                textView8.setText(ViewUtils.getActivity(this.txtTitlePart1).getString(R.string.__res_0x7f114ade));
            }
            if (directInviteContent != null) {
                TextView textView9 = this.txtTitlePart2;
                if (textView9 != null) {
                    textView9.setSingleLine(false);
                }
                TextView textView10 = this.txtTitlePart2;
                if (textView10 != null) {
                    textView10.setMaxLines(2);
                }
                Long linkDays = directInviteContent.getLinkDays();
                long jLongValue = 0;
                if ((linkDays == null || linkDays.longValue() != 0) && ((linkSeconds = directInviteContent.getLinkSeconds()) == null || linkSeconds.longValue() != 0)) {
                    this.isInviteeJoinedRoom = true;
                    TextView textView11 = this.txtTitlePart2;
                    if (textView11 != null) {
                        Long linkSeconds2 = directInviteContent.getLinkSeconds();
                        if (linkSeconds2 != null && linkSeconds2.longValue() >= 60) {
                            Activity activity = ViewUtils.getActivity(this.txtTitlePart1);
                            Object[] objArr = new Object[2];
                            objArr[0] = directInviteContent.getLinkDays();
                            Long linkSeconds3 = directInviteContent.getLinkSeconds();
                            if (linkSeconds3 != null) {
                                jLongValue = linkSeconds3.longValue();
                            }
                            objArr[1] = Long.valueOf(jLongValue / 60);
                            string = activity.getString(R.string.__res_0x7f114ae0, objArr);
                        } else {
                            string = ViewUtils.getActivity(this.txtTitlePart1).getString(R.string.__res_0x7f114ae1, directInviteContent.getLinkDays(), directInviteContent.getLinkSeconds());
                        }
                        textView11.setText(string);
                    }
                }
            } else {
                return;
            }
        } else if (directInviteContent == null) {
            return;
        }
        initBtnState(directInviteContent);
        tryReport(this.eventShow, directInviteContent);
        reportLiveShow(directInviteContent);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }
}
