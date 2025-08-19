package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting;

import X.C853520XTn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommitAlertDialog extends BottomSheetDialog {
    public final String alertDescStr;
    public final String confirmBtnText;
    public Function0<Unit> onConfirmClickListener;
    public final String title;

    public final Function0<Unit> getOnConfirmClickListener() {
        return this.onConfirmClickListener;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setOnConfirmClickListener(Function0<Unit> function0) {
        this.onConfirmClickListener = function0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        setContentView(R.layout.__res_0x7f0d1777);
        View viewFindViewById = getDelegate().findViewById(R.id.ehu);
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        ((TextView) findViewById(R.id._0mf_res_0x7f0aad5b)).setText(this.title);
        ((TextView) findViewById(R.id.b98)).setText(this.confirmBtnText);
        ((TextView) findViewById(R.id.aiv)).setText(this.alertDescStr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.kyt), new ACListenerS40S0100000_2(this, 2753));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b96), new ACListenerS40S0100000_2(this, 2754));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b98), new ACListenerS40S0100000_2(this, 2755));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommitAlertDialog(Context context, String title, String alertDescStr, String confirmBtnText) {
        super(context, R.style.__res_0x7f120718);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(alertDescStr, "alertDescStr");
        Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
        this.title = title;
        this.alertDescStr = alertDescStr;
        this.confirmBtnText = confirmBtnText;
    }
}
