package com.ss.android.ugc.aweme.memories.ui.guide;

import X.C1273304ro;
import X.C1362860lSb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PastMemoryGuideDialog extends BottomSheetDialog {
    public final Function0<Unit> onCancel;
    public final Function1<PastMemoryGuideDialog, Unit> onGranted;
    public final Function0<Unit> onNotGranted;

    private final void initWidgets() {
        TextView textView = (TextView) findViewById(R.id._2mx_res_0x7f0aba14);
        TextView textView2 = (TextView) findViewById(R.id._2my_res_0x7f0aba15);
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1181ed, "往年今日"));
        }
        if (textView2 != null) {
            textView2.setText(getContext().getString(R.string.__res_0x7f1181ef, "往年今日"));
        }
        View viewFindViewById = findViewById(R.id.kcs);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3128));
            C1362860lSb.LJ(0.75f, viewFindViewById);
        }
        View viewFindViewById2 = findViewById(R.id.ke3);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3129));
            C1362860lSb.LJ(0.75f, viewFindViewById2);
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.04oR
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.onCancel.invoke();
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        setContentView(R.layout.__res_0x7f0d20ec);
        View viewFindViewById = findViewById(R.id.wht);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        initWidgets();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PastMemoryGuideDialog(Context context, Function1<? super PastMemoryGuideDialog, Unit> onGranted, Function0<Unit> onNotGranted, Function0<Unit> onCancel) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        Intrinsics.checkNotNullParameter(onNotGranted, "onNotGranted");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        this.onGranted = onGranted;
        this.onNotGranted = onNotGranted;
        this.onCancel = onCancel;
    }
}
