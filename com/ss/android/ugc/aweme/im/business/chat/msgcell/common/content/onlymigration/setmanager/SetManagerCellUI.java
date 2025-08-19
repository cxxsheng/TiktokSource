package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.setmanager;

import X.C05I4;
import X.C0FQE;
import X.C570910MKo;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.infra.view.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.setmanager.SetManagerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SetManagerCellUI extends AbsCellUI<SetManagerState> {
    public ImageView closeIv;
    public SetManagerContent content;
    public Message currentMessage;
    public DmtTextView groupOwnerNameTv;
    public DmtTextView hintTv;
    public boolean isSelfMessage;
    public C570910MKo itemData;
    public SmartAvatarBorderView ivHeadView;
    public DmtTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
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
            return cellInteractLIZ.LJJJJIZL(SetManagerCellLogic.class);
        }
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.closeIv = (ImageView) bindView(R.id.iv_close);
        this.titleTv = (DmtTextView) bindView(R.id.tv_title);
        this.groupOwnerNameTv = (DmtTextView) bindView(R.id._2dq_res_0x7f0ab89f);
        this.hintTv = (DmtTextView) bindView(R.id.tv_hint);
        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) bindView(R.id.kda);
        this.ivHeadView = smartAvatarBorderView;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060ee1);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = this.ivHeadView;
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setBorderWidth(5);
        }
        SmartAvatarBorderView smartAvatarBorderView3 = this.ivHeadView;
        if (smartAvatarBorderView3 != null && (hierarchy = smartAvatarBorderView3.getHierarchy()) != null) {
            hierarchy.setOverlayImage(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_bg_msg_exp1_card_fans_group_invite_paw_circle));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19ac, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SetManagerState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SetManagerState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C570910MKo c570910MKo = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C570910MKo) {
            c570910MKo = (C570910MKo) obj;
        }
        this.itemData = c570910MKo;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ImFrescoHelper.LIZ(this.ivHeadView, C0FQE.LIZIZ().getAvatarThumb(), "SetManagerViewHolder");
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 118));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getItemView(), new View.OnClickListener() { // from class: X.04ob
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1253404ob.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1253404ob viewOnClickListenerC1253404ob, View view) {
                String simpleName;
                viewOnClickListenerC1253404ob.getClass();
                C1726060uuP.LIZIZ("aweme://lynxview/?channel=im_commerce_reactlynx&bundle=react_page_fans_manage/template.js&dynamic=1&hide_nav_bar=1&should_full_screen=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_reactlynx%2Freact_page_fans_manage%2Ftemplate.js", "jump_open_live_page_empty");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1253404ob.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.setmanager.SetManagerCellUI$onBindState$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_setmanager_SetManagerCellUI$onBindState$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        DmtTextView dmtTextView = this.titleTv;
        if (dmtTextView != null) {
            dmtTextView.setText(getItemView().getContext().getResources().getString(R.string.__res_0x7f1149b0));
        }
        DmtTextView dmtTextView2 = this.hintTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(getItemView().getContext().getResources().getString(R.string.__res_0x7f1149af));
        }
    }
}
