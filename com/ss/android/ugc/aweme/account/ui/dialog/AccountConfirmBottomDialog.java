package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C1247404nd;
import X.C1247504ne;
import X.C1273304ro;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public final class AccountConfirmBottomDialog extends BottomSheetDialog {
    public static final C1247504ne Companion = new Object() { // from class: X.04ne
    };
    public final C1247404nd builder;

    @Override // android.app.Dialog
    public void onBackPressed() {
        dismissFrom(4);
    }

    private final void initView() {
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        int i = 0;
        setCanceledOnTouchOutside(false);
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1351));
        }
        String str = this.builder.LIZIZ;
        if (str != null) {
            ((TextView) findViewById(R.id.tv_title)).setText(str);
        }
        String str2 = this.builder.LIZJ;
        if (str2 != null) {
            ((TextView) findViewById(R.id.xpe)).setText(str2);
        }
        this.builder.getClass();
        View viewFindViewById2 = findViewById(R.id.cp2);
        if (!this.builder.LIZLLL) {
            i = 4;
        }
        viewFindViewById2.setVisibility(i);
        Function0<Unit> function0 = this.builder.LJ;
        if (function0 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cp2), new ACListenerS16S0200000_2(this, function0, 283));
        }
        for (Map.Entry entry : ((LinkedHashMap) this.builder.LJI).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    ((TextView) findViewById(R.id.bph)).setText(getContext().getString(((Number) ((Pair) entry.getValue()).getFirst()).intValue()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bph), new ACListenerS16S0200000_2(this, entry, 285));
                }
            } else {
                ((TextView) findViewById(R.id.b1w)).setText(getContext().getString(((Number) ((Pair) entry.getValue()).getFirst()).intValue()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b1w), new ACListenerS16S0200000_2(this, entry, 284));
            }
        }
    }

    public AccountConfirmBottomDialog(C1247404nd c1247404nd) {
        super(c1247404nd.LIZ, R.style.__res_0x7f120ccc);
        this.builder = c1247404nd;
    }

    public final void dismissFrom(int i) {
        Function1<? super Integer, Unit> function1 = this.builder.LJFF;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d038b);
        C1273304ro.LIZ(this, findViewById(R.id.ktz));
        initView();
    }
}
