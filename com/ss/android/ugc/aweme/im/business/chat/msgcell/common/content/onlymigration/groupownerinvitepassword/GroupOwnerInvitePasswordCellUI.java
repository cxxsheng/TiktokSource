package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupownerinvitepassword;

import O.O;
import X.C05I4;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C1749930vWu;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SetUpGroupInvitePasswordContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class GroupOwnerInvitePasswordCellUI extends AbsCellUI<GroupOwnerInvitePasswordState> {
    public View cardLayout;
    public Message curMsg;
    public PasswordDetail curPasswordDetail;
    public SetUpGroupInvitePasswordContent currentContent;
    public Message currentMessage;
    public Message lastMsg;
    public int retryTimes;
    public View rootLayout;
    public final String TAG = "GroupOwnerInvitePasswordViewHolder";
    public final int maxTimes = 5;

    private final void bindMsgChange() {
        this.curPasswordDetail = null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    public final Message getCurMsg() {
        return this.curMsg;
    }

    public final int getRetryTimes() {
        return this.retryTimes;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final void setOnClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.dwv), new ACListenerS40S0100000_2(this, 2412));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String conversationId;
        super.onAttachedToWindow();
        Message message = this.curMsg;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        C1866710yZG.LJFF("group_code_card_show", c1849320y7D.builder());
    }

    private final PasswordDetail getPswDetailFromLocalExt() {
        String str;
        Map<String, String> localExt;
        Message message = this.curMsg;
        if (message != null && (localExt = message.getLocalExt()) != null) {
            str = localExt.get("EXT_GROUP_INVITE_PSW_DETAIL");
        } else {
            str = null;
        }
        IMLog.LIZIZ(this.TAG, O.C("获取本地存储PswDetailJson：", str));
        try {
            return (PasswordDetail) GsonUtil.LJ(PasswordDetail.class, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.groupownerinvitepassword.GroupOwnerInvitePasswordCellUI", "gpswdetflocext1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(this.TAG, O.C("getPswDetailFromLocalExt GsonUtil.parse exception: ", e.getMessage()));
            return null;
        }
    }

    public final void bindImageView() {
        boolean zIsGroupChat;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getCurrentMessage().getConversationId());
        String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(conversationLJII);
        int i = this.retryTimes + 1;
        this.retryTimes = i;
        if (i >= this.maxTimes) {
            return;
        }
        if (TextUtils.isEmpty(strLJJIIJ)) {
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheet", "icon is empty");
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bck), new Runnable() { // from class: X.0MWd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.bindImageView();
                }
            }, 1000L);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindImageView:");
        sb.append(strLJJIIJ);
        sb.append(",currentTimes:");
        sb.append(this.retryTimes);
        CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheet", StringBuilderCache.release(sb));
        SimpleDraweeView avatarView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bck);
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        if (conversationLJII != null) {
            zIsGroupChat = conversationLJII.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        C1749930vWu.LIZ(avatarView, zIsGroupChat);
        ImFrescoHelper.LIZIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bck), strLJJIIJ, "GroupOwnerInvitePasswordViewHolder");
    }

    public final void setCurMsg(Message message) {
        this.curMsg = message;
    }

    public final void setRetryTimes(int i) {
        this.retryTimes = i;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void updateContentBg(Message message) {
        View view;
        if (message != null && (view = this.rootLayout) != null) {
            view.setBackgroundResource(R.drawable.im_bg_msg_exp1_card_opt);
        }
    }

    public final void initViewRefs(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.rootLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_layout);
        getMHolderContext().getContentView();
    }

    private final void savePasswordDetailToLocalExt(PasswordDetail passwordDetail) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("存储新请求的PswDetail：");
        sb.append(passwordDetail);
        IMLog.LIZIZ(str, StringBuilderCache.release(sb));
        Message message = this.curMsg;
        if (message != null) {
            message.addLocalExt("EXT_GROUP_INVITE_PSW_DETAIL", GsonUtil.LJIIJJI(passwordDetail));
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0MWe
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    IMLog.i(this.a.TAG, "存储成功");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    String statusMsg;
                    String logId;
                    String str2 = this.a.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("存储失败 fail!:code:");
                    String checkMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(", statusMsg: ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb2.append(statusMsg);
                    sb2.append(", logId: ");
                    if (iMError != null) {
                        logId = iMError.getLogId();
                    } else {
                        logId = null;
                    }
                    sb2.append(logId);
                    sb2.append(", checkMsg: ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    }
                    sb2.append(checkMsg);
                    IMLog.e(str2, StringBuilderCache.release(sb2));
                }
            };
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message, iRequestListener, UpdateMessageParam.LJIIJJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View mMyView = getMMyView();
        this.cardLayout = mMyView;
        if (mMyView != null) {
            mMyView.setVisibility(8);
        }
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        setOnClickListener();
    }

    private final void onPasswordDetailCallback(PasswordDetail passwordDetail) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("新请求的PswDetail：");
        sb.append(passwordDetail);
        IMLog.LIZIZ(str, StringBuilderCache.release(sb));
        if (passwordDetail != null && StringUtilKt.isNotNullOrEmpty(passwordDetail.getToken()) && StringUtilKt.isNotNullOrEmpty(passwordDetail.getDesc())) {
            savePasswordDetailToLocalExt(passwordDetail);
            return;
        }
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPasswordDetailCallback is error: ");
        sb2.append(passwordDetail);
        IMLog.e(str2, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1924, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupOwnerInvitePasswordState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupOwnerInvitePasswordState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.currentContent = state.getContent$im_chatroom_base_release();
        updateContentBg(getCurrentMessage());
        if (!Intrinsics.areEqual(this.lastMsg, getCurrentMessage())) {
            bindMsgChange();
        }
        this.lastMsg = getCurrentMessage();
        this.curMsg = getCurrentMessage();
        this.retryTimes = 0;
    }
}
