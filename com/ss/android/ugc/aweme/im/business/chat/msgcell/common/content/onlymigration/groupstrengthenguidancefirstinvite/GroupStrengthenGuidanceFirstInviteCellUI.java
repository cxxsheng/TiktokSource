package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupstrengthenguidancefirstinvite;

import X.C05I4;
import X.C0MXE;
import X.C0MXR;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C581160Mk3;
import X.C581170Mk4;
import X.C581180Mk5;
import X.C581190Mk6;
import X.InterfaceC581200Mk7;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS3S0002000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupStrengthenGuidanceFirstInviteCellUI extends AbsCellUI<GroupStrengthenGuidanceFirstInviteState> implements Observer<ChatRoomState> {
    public static final C581160Mk3 Companion = new Object() { // from class: X.0Mk3
    };
    public GroupNoticeContent currentContent;
    public Message currentMessage;
    public Conversation mConversation;
    public String mConversationID;
    public Message mCurMsg;
    public PasswordDetail mCurPasswordDetail;
    public GroupChatComponent mGroupChatComponent;
    public InterfaceC581200Mk7 mGroupInviteConfig;
    public boolean mIsOwner;
    public Message mLastMsg;
    public volatile String needClipText = "";
    public int retryTimes;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    public final String getNeedClipText() {
        return this.needClipText;
    }

    public final int getRetryTimes() {
        return this.retryTimes;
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

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final boolean isWallpaperFinalSet() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    private final void bindFirstPart() {
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bck)).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j9l).setVisibility(8);
    }

    private final void bindThirdPart() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.os2).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._0mf_res_0x7f0aad5b).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.os3).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.n_).setVisibility(8);
    }

    private final void setNoticeTvColor() {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo);
        if (textView != null) {
            textView.setTextColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060198));
        }
        MessageViewHelper.LJIILL(getItemView().getContext(), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo), isWallpaperFinalSet());
    }

    public final void setRetryTimes(int i) {
        this.retryTimes = i;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setNeedClipText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.needClipText = str;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchConstraintLayout interceptTouchConstraintLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchConstraintLayout) && (interceptTouchConstraintLayout = (InterceptTouchConstraintLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchConstraintLayout.setIntercept(z);
        }
    }

    private final InterfaceC581200Mk7 getConfig(Conversation conversation) {
        String strLJJJLZIJ;
        if (conversation != null && (strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversation)) != null) {
            int iHashCode = strLJJJLZIJ.hashCode();
            if (iHashCode != -1165154881) {
                if (iHashCode != -1039745817) {
                    if (iHashCode == 266299583 && strLJJJLZIJ.equals("nearby_group")) {
                        return new C581190Mk6();
                    }
                } else if (strLJJJLZIJ.equals(LiveAudienceAvatarConfig.DEFAULT)) {
                    return new C581180Mk5();
                }
            } else if (strLJJJLZIJ.equals("face_to_face")) {
                return new C581170Mk4();
            }
        }
        return new C581180Mk5();
    }

    private final void updateContentBg(Message message) {
        if (isWallpaperFinalSet()) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLJ = ZoomUtils.LJ(context, 10.0d);
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ALambdaS3S0002000_13 aLambdaS3S0002000_13 = new ALambdaS3S0002000_13(iLJ, ZoomUtils.LJ(context2, 4.0d), 2);
            aLambdaS3S0002000_13.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j9l));
            aLambdaS3S0002000_13.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo));
            setNoticeTvColor();
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j9l).setBackgroundColor(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j9l)).setPadding(0, 0, 0, 0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.j9l)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.TextPrimary));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo).setBackgroundColor(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo)).setPadding(0, 0, 0, 0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060198));
        setNoticeTvColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindGroupFirstInviteInf(C0MXE c0mxe) throws Resources.NotFoundException {
        boolean zContainsKey;
        GroupNoticeContent groupNoticeContent = (GroupNoticeContent) c0mxe.LIZIZ;
        if (groupNoticeContent != null) {
            Map<String, String> ext = getCurrentMessage().getExt();
            if (ext != null) {
                zContainsKey = ext.containsKey("group_notice_show");
            } else {
                zContainsKey = false;
            }
            groupNoticeContent.setHasShow(zContainsKey);
            if (!groupNoticeContent.getHasShow() && ImAddOrUpdateMsgOptExperiment.LIZ()) {
                groupNoticeContent.setHasShow(getCurrentMessage().getLocalExt().containsKey("group_notice_show"));
            }
            int iLJI = MessageViewHelper.LJI(getItemView().getContext(), isWallpaperFinalSet());
            String noticeText = groupNoticeContent.getNoticeText(c0mxe.LIZ.getConversationId());
            switch (groupNoticeContent.getType()) {
                case 100121:
                    MessageViewHelper.LJIIL(getItemView().getContext(), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo), noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114196), groupNoticeContent, groupNoticeContent.getType(), c0mxe.LIZ.getConversationId(), iLJI);
                    break;
                case 100122:
                    MessageViewHelper.LJIIL(getItemView().getContext(), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo), noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143c7), groupNoticeContent, groupNoticeContent.getType(), c0mxe.LIZ.getConversationId(), iLJI);
                    break;
                case 100123:
                    MessageViewHelper.LJIIL(getItemView().getContext(), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo), noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111206), groupNoticeContent, groupNoticeContent.getType(), c0mxe.LIZ.getConversationId(), iLJI);
                    break;
                default:
                    MessageViewHelper.LJIIL(getItemView().getContext(), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo), noticeText, null, groupNoticeContent, groupNoticeContent.getType(), c0mxe.LIZ.getConversationId(), iLJI);
                    break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sbo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (!groupNoticeContent.getHasShow()) {
                if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
                    getCurrentMessage().addLocalExt("group_notice_show", "show");
                } else {
                    Map<String, String> ext2 = getCurrentMessage().getExt();
                    if (ext2 == null) {
                        ext2 = new HashMap<>();
                    }
                    ext2.put("group_notice_show", "show");
                    getCurrentMessage().setExt(ext2);
                }
                c0mxe.LIZ.setContent(GsonUtil.LJIIJJI(c0mxe.LIZIZ));
                Message message = c0mxe.LIZ;
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZJ = true;
                builder.LIZLLL = true;
                C1736770vBg.LJJIFFI(message, builder.LIZ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d195b, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((GroupStrengthenGuidanceFirstInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupStrengthenGuidanceFirstInviteState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        CellInteract cellInteractLIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.currentContent = state.getContent$im_chatroom_base_release();
        updateContentBg(getCurrentMessage());
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        C0MXR<?> c0mxr = null;
        if (!Intrinsics.areEqual(this.mLastMsg, getCurrentMessage())) {
            this.mCurPasswordDetail = null;
        }
        this.mLastMsg = getCurrentMessage();
        this.mCurMsg = getCurrentMessage();
        boolean z = false;
        this.retryTimes = 0;
        this.mConversationID = getCurrentMessage().getConversationId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mConversationID);
        this.mConversation = conversationLJII;
        if (conversationLJII != null && conversationLJII.isMember()) {
            Conversation conversation = this.mConversation;
            Intrinsics.checkNotNull(conversation);
            Member member = conversation.getMember();
            if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                z = true;
            }
        }
        this.mIsOwner = z;
        this.mGroupChatComponent = (GroupChatComponent) getComponent(GroupChatComponent.class);
        this.mGroupInviteConfig = getConfig(this.mConversation);
        bindFirstPart();
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        if (mHolderContext != null && (cellInteractLIZ = mHolderContext.LIZ()) != null) {
            c0mxr = cellInteractLIZ.b;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.GroupStrengthenGuidanceFirstInviteData");
        bindGroupFirstInviteInf((C0MXE) c0mxr);
        bindThirdPart();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e67);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ae3));
        sb.append(", ");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._4___res_0x7f0aca8b);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d13));
        sb2.append(", ");
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, StringBuilderCache.release(sb2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.u_9_res_0x7f0a8b5c);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114708));
        sb3.append(", ");
        sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, StringBuilderCache.release(sb3));
    }
}
