package com.ss.android.ugc.aweme.closefriends;

import X.C1301904wQ;
import X.C1302004wR;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloseFriendsFunctionDialog extends BottomSheetDialog {
    public static final C1302004wR Companion = new Object() { // from class: X.04wR
    };

    private final void initDialogStyle() {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            View viewFindViewById = findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setImportantForAccessibility(1);
                viewFindViewById.setClickable(true);
                viewFindViewById.setFocusable(true);
            }
            View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setContentDescription("返回");
                viewFindViewById2.setImportantForAccessibility(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1552));
            }
        }
    }

    private final void initView() {
        TextView textView = (TextView) findViewById(R.id._0mj_res_0x7f0aad5f);
        if (textView != null) {
            String str = C1301904wQ.LIZ;
            textView.setText(C1301904wQ.LIZIZ);
        }
        TextView textView2 = (TextView) findViewById(R.id._0mk_res_0x7f0aad60);
        if (textView2 != null) {
            String str2 = C1301904wQ.LIZ;
            textView2.setText(C1301904wQ.LIZJ);
        }
        TextView textView3 = (TextView) findViewById(R.id._0ml_res_0x7f0aad61);
        if (textView3 != null) {
            String str3 = C1301904wQ.LIZ;
            textView3.setText(C1301904wQ.LIZLLL);
        }
        TextView textView4 = (TextView) findViewById(R.id.fxb);
        if (textView4 != null) {
            String str4 = C1301904wQ.LIZ;
            textView4.setText(C1301904wQ.LJ);
        }
        TextView textView5 = (TextView) findViewById(R.id.fxc);
        if (textView5 != null) {
            String str5 = C1301904wQ.LIZ;
            textView5.setText(C1301904wQ.LJFF);
        }
        TextView textView6 = (TextView) findViewById(R.id.fxd);
        if (textView6 != null) {
            String str6 = C1301904wQ.LIZ;
            textView6.setText(C1301904wQ.LJI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsFunctionDialog(Context context) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d12e2);
        initDialogStyle();
        initView();
        if (TiktokSkinHelper.isNightMode()) {
            findViewById(R.id.root_view).setBackgroundResource(R.drawable.__res_0x7f0820b6);
        }
    }
}
