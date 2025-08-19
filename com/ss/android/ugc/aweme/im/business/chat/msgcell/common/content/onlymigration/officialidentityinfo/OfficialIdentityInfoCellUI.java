package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.officialidentityinfo;

import X.C05I4;
import X.C0FF8;
import X.C0MKB;
import X.C0MXR;
import X.C1707880uR5;
import X.C1854550yFe;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.exview.ExTextView;
import java.util.List;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OfficialIdentityInfoCellUI extends AbsCellUI<OfficialIdentityInfoState> implements Observer<ChatRoomState> {
    public AvatarImageView avatarIv;
    public OfficialIdentityInfoContent content;
    public Message currentMessage;
    public IMUser imUser;
    public TextView infoTv;
    public boolean isSelfMessage;
    public DuxImageView nameRoleIv;
    public DmtTextView nameTv;
    public ExTextView roleTv;
    public Long roleType;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    public final IMUser getImUser() {
        return this.imUser;
    }

    public final Long getRoleType() {
        return this.roleType;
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

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(OfficialIdentityInfoCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    public final void setImUser(IMUser iMUser) {
        this.imUser = iMUser;
    }

    public final void setRoleType(Long l) {
        this.roleType = l;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    public final void logIMChatInforLogeClick(IMUser iMUser) {
        if (iMUser == null) {
            return;
        }
        String uid = iMUser.getUid();
        if (uid == null) {
            uid = "";
        }
        C1854550yFe.LJJZZIII(Boolean.TRUE, uid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindClickListener(C0MKB c0mkb) {
        DuxImageView duxImageView = this.nameRoleIv;
        AvatarImageView avatarImageView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
            duxImageView = null;
        }
        BaseContent baseContent = (BaseContent) c0mkb.LIZIZ;
        if (baseContent != null) {
            int type = baseContent.getType();
            if (type != 10301) {
                if (type == 10302) {
                    AvatarImageView avatarImageView2 = this.avatarIv;
                    if (avatarImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
                    } else {
                        avatarImageView = avatarImageView2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS26S0200000_13(this, c0mkb, 31));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS50S0100000_13(this, 115));
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS50S0100000_13(this, 114));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logIMChatInforLogeShow(com.ss.android.ugc.aweme.im.service.model.IMUser r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            java.util.List r2 = r6.getRoleIds()
            r4 = 0
            r3 = 1
            if (r2 == 0) goto L2a
            r0 = 1003(0x3eb, double:4.955E-321)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != r3) goto L2a
            java.lang.String r2 = "EAccountMPlus"
        L19:
            r4 = 1
        L1a:
            java.lang.String r1 = r6.getUid()
            if (r1 != 0) goto L22
            java.lang.String r1 = ""
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            X.C1854550yFe.LJL(r0, r1, r2)
            return
        L2a:
            java.util.List r2 = r6.getRoleIds()
            if (r2 == 0) goto L3f
            r0 = 1002(0x3ea, double:4.95E-321)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != r3) goto L3f
            java.lang.String r2 = "EAccountS"
            goto L19
        L3f:
            java.lang.String r2 = "EAccount"
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.officialidentityinfo.OfficialIdentityInfoCellUI.logIMChatInforLogeShow(com.ss.android.ugc.aweme.im.service.model.IMUser):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sg__res_0x7f0a7a16);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.avatarIv = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.shb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.nameTv = dmtTextView;
        ExTextView exTextView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameTv");
            dmtTextView = null;
        }
        dmtTextView.setFontType("medium");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.shd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ExTextView exTextView2 = (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.roleTv = exTextView2;
        if (exTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roleTv");
        } else {
            exTextView = exTextView2;
        }
        exTextView.setFontType("medium");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.infoTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.shc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.nameRoleIv = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1992, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((OfficialIdentityInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(OfficialIdentityInfoState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(getCurrentMessage().getSender());
        c0ff8.LIZ.LIZIZ = getCurrentMessage().getSecSender();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "OfficialIdentityInfoViewHolder-bindCommon";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 280));
        OfficialIdentityInfoContent officialIdentityInfoContent = this.content;
        C0MXR<?> c0mxr = null;
        if (officialIdentityInfoContent != null) {
            ExTextView exTextView = this.roleTv;
            if (exTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                exTextView = null;
            }
            C1707880uR5.LIZLLL(exTextView);
            DuxImageView duxImageView = this.nameRoleIv;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                duxImageView = null;
            }
            C1707880uR5.LJFF(duxImageView);
            switch (officialIdentityInfoContent.getType()) {
                case 10300:
                    ExTextView exTextView2 = this.roleTv;
                    if (exTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                        exTextView2 = null;
                    }
                    exTextView2.setText(officialIdentityInfoContent.getRole());
                    TextView textView = this.infoTv;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView = null;
                    }
                    textView.setText(officialIdentityInfoContent.getIntro());
                    TextView textView2 = this.infoTv;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView2 = null;
                    }
                    textView2.setVisibility(0);
                    Drawable drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f08284f);
                    DuxImageView duxImageView2 = this.nameRoleIv;
                    if (duxImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                        duxImageView2 = null;
                    }
                    duxImageView2.setBackground(drawable);
                    break;
                case 10301:
                    ExTextView exTextView3 = this.roleTv;
                    if (exTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                        exTextView3 = null;
                    }
                    exTextView3.setText(officialIdentityInfoContent.getRole());
                    TextView textView3 = this.infoTv;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView3 = null;
                    }
                    textView3.setVisibility(8);
                    Drawable drawable2 = ResUtilKt.getDrawable(R.drawable.im_common_feed_enterprise_verify_blue_icon);
                    DuxImageView duxImageView3 = this.nameRoleIv;
                    if (duxImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                        duxImageView3 = null;
                    }
                    duxImageView3.setBackground(drawable2);
                    break;
                case 10302:
                    ServiceChatManager.LIZIZ(this.imUser, new ALambdaS1000S0100000_13(this, 2));
                    break;
                default:
                    ExTextView exTextView4 = this.roleTv;
                    if (exTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                        exTextView4 = null;
                    }
                    exTextView4.setVisibility(8);
                    TextView textView4 = this.infoTv;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView4 = null;
                    }
                    textView4.setVisibility(8);
                    DuxImageView duxImageView4 = this.nameRoleIv;
                    if (duxImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                        duxImageView4 = null;
                    }
                    duxImageView4.setVisibility(8);
                    break;
            }
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoData");
        bindClickListener((C0MKB) c0mxr);
    }
}
