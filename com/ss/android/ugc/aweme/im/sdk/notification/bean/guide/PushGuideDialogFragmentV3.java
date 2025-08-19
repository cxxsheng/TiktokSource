package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C0HDD;
import X.C15H0;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20534915Gu;
import X.InterfaceC20534715Gs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.exview.ImImageView;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideDialogFragmentV3 extends ImHintDialogFragment implements InterfaceC20534715Gs {
    public static final C20534915Gu Companion = new Object() { // from class: X.15Gu
    };
    public AvatarImageView avatarView;
    public boolean clickOpen;
    public Function1<? super String, Unit> doActionAfterCancel;
    public View guideCloseView;
    public DmtTextView guideConfirmView;
    public DmtTextView guideLaterDecide;
    public C15H0 jumpToOtherPage;
    public String permissionScene;
    public PushGuideMessage pushGuideMsg;
    public ImImageView smallIcon;
    public TextView subTitleView;
    public TextView titleView;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/notification/bean/guide/PushGuideDialogFragmentV3";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PushGuideDialogFragmentV3";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        Function1<? super String, Unit> function1;
        super.dismiss();
        if (!this.clickOpen && (function1 = this.doActionAfterCancel) != null) {
            function1.invoke("");
        }
    }

    private final void initArgument() {
        String string;
        Serializable serializable;
        Bundle arguments = getArguments();
        PushGuideMessage pushGuideMessage = null;
        if (arguments != null) {
            string = arguments.getString("key_permission_scene", null);
        } else {
            string = null;
        }
        this.permissionScene = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("key_push_guide_message");
        } else {
            serializable = null;
        }
        if (serializable instanceof PushGuideMessage) {
            pushGuideMessage = (PushGuideMessage) serializable;
        }
        this.pushGuideMsg = pushGuideMessage;
    }

    private final void setOnClickEvent() {
        View view = this.guideCloseView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2835));
        }
        DmtTextView dmtTextView = this.guideConfirmView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS49S0100000_12(this, 34));
        }
        DmtTextView dmtTextView2 = this.guideLaterDecide;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2836));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0HDD.LIZJ(C1740710vI2.LIZJ())) {
            this.clickOpen = true;
            Context contextLIZJ = C1740710vI2.LIZJ();
            DuxToast.showToast(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f1146fd), 0);
            dismiss();
            logPushGuideEvent$default(this, "open", null, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindView() {
        /*
            r6 = this;
            com.ss.android.ugc.awemepushapi.PushGuideMessage r0 = r6.pushGuideMsg
            r1 = 0
            r4 = 0
            if (r0 == 0) goto Lb9
            java.util.List r0 = r0.getSelections()
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.android.ugc.awemepushapi.PushGuideSelection r0 = (com.ss.android.ugc.awemepushapi.PushGuideSelection) r0
            if (r0 == 0) goto Lb9
            java.util.List r0 = r0.getPushGroups()
            if (r0 == 0) goto Lb9
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.android.ugc.awemepushapi.PushGuideGroups r5 = (com.ss.android.ugc.awemepushapi.PushGuideGroups) r5
        L20:
            com.ss.android.ugc.awemepushapi.PushGuideMessage r0 = r6.pushGuideMsg
            if (r0 == 0) goto Lb5
            java.util.List r0 = r0.getHeaderContentModels()
            if (r0 == 0) goto Lb5
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel r3 = (com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel) r3
            if (r3 == 0) goto Lb6
            java.lang.String r0 = r3.getAvatarUrl()
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lac
            if (r3 == 0) goto Lb3
            java.lang.String r2 = r3.getAvatarUrl()
        L42:
            com.ss.android.ugc.aweme.base.ui.AvatarImageView r1 = r6.avatarView
            java.lang.String r0 = "PushGuideDialogFragmentV3"
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LIZIZ(r1, r2, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r6.guideLaterDecide
            if (r1 == 0) goto L58
            com.ss.android.ugc.awemepushapi.PushGuideMessage r0 = r6.pushGuideMsg
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getLeftBtnText()
        L55:
            r1.setText(r0)
        L58:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r6.guideConfirmView
            if (r1 == 0) goto L67
            com.ss.android.ugc.awemepushapi.PushGuideMessage r0 = r6.pushGuideMsg
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getRightBtnText()
        L64:
            r1.setText(r0)
        L67:
            android.widget.TextView r1 = r6.titleView
            if (r1 == 0) goto L76
            if (r5 == 0) goto L9f
            java.lang.String r0 = r5.getPushTitle()
            if (r0 == 0) goto L9f
        L73:
            r1.setText(r0)
        L76:
            android.widget.TextView r1 = r6.subTitleView
            if (r1 == 0) goto L86
            if (r5 == 0) goto L98
            java.lang.String r0 = r5.getPushContent()
            if (r0 == 0) goto L98
            r4 = r0
        L83:
            r1.setText(r4)
        L86:
            com.ss.android.ugc.awemepushapi.PushGuideMessage r0 = r6.pushGuideMsg
            if (r0 == 0) goto L97
            int r1 = r0.getIconResId()
            if (r1 <= 0) goto L97
            com.ss.android.ugc.exview.ImImageView r0 = r6.smallIcon
            if (r0 == 0) goto L97
            r0.setImageResource(r1)
        L97:
            return
        L98:
            if (r3 == 0) goto L83
            java.lang.String r4 = r3.getContent()
            goto L83
        L9f:
            if (r3 == 0) goto La6
            java.lang.String r0 = r3.getTitle()
            goto L73
        La6:
            r0 = r4
            goto L73
        La8:
            r0 = r4
            goto L64
        Laa:
            r0 = r4
            goto L55
        Lac:
            if (r5 == 0) goto Lb3
            java.lang.String r2 = r5.getAvatarUrl()
            goto L42
        Lb3:
            r2 = r4
            goto L42
        Lb5:
            r3 = r4
        Lb6:
            r0 = r4
            goto L36
        Lb9:
            r5 = r4
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentV3.bindView():void");
    }

    @Override // X.InterfaceC20534715Gs
    public void doActionAfterCancel(Function1<? super String, Unit> onCancelAction) {
        Intrinsics.checkNotNullParameter(onCancelAction, "onCancelAction");
        this.doActionAfterCancel = onCancelAction;
    }

    @Override // X.InterfaceC20534715Gs
    public void setClickToJump(C15H0 jump) {
        Intrinsics.checkNotNullParameter(jump, "jump");
        this.jumpToOtherPage = jump;
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        AvatarImageView avatarImageView;
        ImImageView imImageView;
        TextView textView;
        TextView textView2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m4w);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.guideCloseView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._10m_res_0x7f0ab5f1);
        } else {
            dmtTextView = null;
        }
        this.guideConfirmView = dmtTextView;
        if (view != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2j7_res_0x7f0ab9a3);
        } else {
            dmtTextView2 = null;
        }
        this.guideLaterDecide = dmtTextView2;
        if (view != null) {
            avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        } else {
            avatarImageView = null;
        }
        this.avatarView = avatarImageView;
        if (view != null) {
            imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ylu);
        } else {
            imImageView = null;
        }
        this.smallIcon = imImageView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        } else {
            textView = null;
        }
        this.titleView = textView;
        if (view != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yb6);
        }
        this.subTitleView = textView2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initArgument();
        initView(view);
        setOnClickEvent();
        bindView();
    }

    private final void logPushGuideEvent(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("event_type", str);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getPoi().LIZJ();
        c1849320y7D.LJJIFFI("guide_type", "modal_view");
        c1849320y7D.LJJIFFI("selection_type", "only_friend");
        c1849320y7D.LJJIFFI("show_reason", "enter_im_chat");
        c1849320y7D.LJJIFFI("related_action", "enter_chat");
        if (Intrinsics.areEqual(str, "show_failed")) {
            c1849320y7D.LJJIFFI(platformAbility.getAvTools().LJJII(), str2);
        }
        C1866710yZG.LJFF("out_app_notify_guide", c1849320y7D.builder());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d16d9, viewGroup, false);
    }

    public static /* synthetic */ void logPushGuideEvent$default(PushGuideDialogFragmentV3 pushGuideDialogFragmentV3, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "unknown";
        }
        pushGuideDialogFragmentV3.logPushGuideEvent(str, str2);
    }
}
