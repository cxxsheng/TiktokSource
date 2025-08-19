package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.C1121080fAd;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes23.dex */
public final class MomentDeleteConfirmDialog extends BottomSheetDialog {
    public View.OnClickListener onConfirmClickListener;

    public final View.OnClickListener getOnConfirmClickListener() {
        return this.onConfirmClickListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        EventBusWrapper.post(new C1121080fAd(false, 2));
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        EventBusWrapper.post(new C1121080fAd(true, 2));
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_MomentDeleteConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public final void setOnConfirmClickListener(View.OnClickListener onClickListener) {
        this.onConfirmClickListener = onClickListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_MomentDeleteConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MomentDeleteConfirmDialog(android.content.Context r5, X.C1402430mUQ r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 2131887995(0x7f12077b, float:1.9410613E38)
            r4.<init>(r5, r0)
            r0 = 2131562504(0x7f0d1008, float:1.8750439E38)
            r4.setContentView(r0)
            r0 = 2131372547(0x7f0a2a03, float:1.836516E38)
            android.view.View r2 = r4.findViewById(r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 0
            if (r2 == 0) goto L30
            r1 = 1
            if (r6 == 0) goto L79
            boolean r0 = r6.LJIIJ()
            if (r0 != r1) goto L6f
            r0 = 2131832141(0x7f112d4d, float:1.9297327E38)
        L29:
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            r2.setText(r0)
        L30:
            r0 = 2131400400(0x7f0a96d0, float:1.8421653E38)
            android.view.View r2 = r4.findViewById(r0)
            if (r2 == 0) goto L43
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1569(0x621, float:2.199E-42)
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L43:
            r0 = 2131400191(0x7f0a95ff, float:1.8421229E38)
            android.view.View r2 = r4.findViewById(r0)
            if (r2 == 0) goto L56
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1570(0x622, float:2.2E-42)
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L56:
            android.view.Window r1 = r4.getWindow()
            if (r1 == 0) goto L64
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r3)
            r1.setBackgroundDrawable(r0)
        L64:
            android.view.Window r1 = r4.getWindow()
            if (r1 == 0) goto L6e
            r0 = 0
            r1.setDimAmount(r0)
        L6e:
            return
        L6f:
            boolean r0 = r6.LJIILJJIL()
            if (r0 != r1) goto L79
            r0 = 2131832146(0x7f112d52, float:1.9297338E38)
            goto L29
        L79:
            r0 = 2131832143(0x7f112d4f, float:1.9297332E38)
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentDeleteConfirmDialog.<init>(android.content.Context, X.0mUQ):void");
    }
}
