package com.ss.android.ugc.aweme.praise;

import X.C01Z8;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.global.config.settings.pojo.AppStoreMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PraiseGuideDialog extends AppCompatDialog {
    public final IPraiseDialogController controller;
    public final boolean isActiveDialog;

    private final void initView() {
        setContentView(R.layout.__res_0x7f0d336d);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id.il5);
        IPraiseDialogController iPraiseDialogController = this.controller;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(iPraiseDialogController.LJFF(context));
        TextView textView2 = (TextView) findViewById(R.id._0bd_res_0x7f0aab9b);
        IPraiseDialogController iPraiseDialogController2 = this.controller;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(iPraiseDialogController2.LIZLLL(context2));
        TextView textView3 = (TextView) findViewById(R.id.d_f);
        IPraiseDialogController iPraiseDialogController3 = this.controller;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setText(iPraiseDialogController3.LJI(context3));
        TextView textView4 = (TextView) findViewById(R.id._2j6_res_0x7f0ab9a2);
        IPraiseDialogController iPraiseDialogController4 = this.controller;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView4.setText(iPraiseDialogController4.LJII(context4));
        TextView textView5 = (TextView) findViewById(R.id._1_i_res_0x7f0ab7f6);
        IPraiseDialogController iPraiseDialogController5 = this.controller;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        textView5.setText(iPraiseDialogController5.LIZIZ(context5));
        try {
            AppStoreMessage appStoreScore = C01Z8.LIZIZ.LIZ.getAppStoreScore();
            if (!TextUtils.isEmpty(appStoreScore.getTitle())) {
                ((TextView) findViewById(R.id._0bd_res_0x7f0aab9b)).setText(appStoreScore.getTitle());
            }
            if (!TextUtils.isEmpty(appStoreScore.getText())) {
                ((TextView) findViewById(R.id.d_f)).setText(appStoreScore.getText());
            }
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pra.pra4", "inv", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.il5), new ACListenerS40S0100000_2(this, 3443));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._2j6_res_0x7f0ab9a2), new ACListenerS40S0100000_2(this, 3444));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1_i_res_0x7f0ab7f6), new ACListenerS40S0100000_2(this, 3445));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        this.controller.LJIIJJI(this.isActiveDialog);
    }

    public final void clickFeedback(View view, boolean z) {
        this.controller.LJ(view, z);
        dismiss();
    }

    public final void clickLater(View view, boolean z) {
        this.controller.LIZJ(view, z);
        dismiss();
    }

    public final void clickSubmit(View view, boolean z) {
        this.controller.LJIIIIZZ(view, z);
        dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PraiseGuideDialog(Context context, boolean z, IPraiseDialogController controller) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.isActiveDialog = z;
        this.controller = controller;
    }
}
