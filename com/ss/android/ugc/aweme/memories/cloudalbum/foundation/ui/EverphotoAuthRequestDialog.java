package com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui;

import X.C1273304ro;
import X.C20593415bN;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui.EverphotoAuthRequestDialog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class EverphotoAuthRequestDialog extends BottomSheetDialog {
    public static final C20593415bN Companion = new Object() { // from class: X.15bN
    };
    public final boolean autoDismiss;
    public ImageView closeIV;
    public Button grantedBt;
    public TextView hintTv;
    public Button notGrantedBt;
    public final Function0<Unit> onGranted;
    public final Function0<Unit> onNotGranted;
    public TextView titleTv;

    private final void initWidgets() {
        View viewFindViewById = findViewById(R.id._1x__res_0x7f0ab591);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new DebounceOnClickListener() { // from class: X.15Kt
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C20592715bG.LIZ(context);
                }
            });
        }
        Button button = (Button) findViewById(R.id.ccb);
        this.notGrantedBt = button;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new DebounceOnClickListener() { // from class: X.15bM
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    C0LAZ.LIZ(this.a);
                    Function0<Unit> function0 = this.a.onNotGranted;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        Button button2 = (Button) findViewById(R.id.ccc);
        this.grantedBt = button2;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new DebounceOnClickListener() { // from class: X.15bL
                {
                    super(1100L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    EverphotoAuthRequestDialog everphotoAuthRequestDialog = this.a;
                    if (everphotoAuthRequestDialog.autoDismiss) {
                        C0LAZ.LIZ(everphotoAuthRequestDialog);
                    }
                    this.a.onGranted.invoke();
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        setContentView(R.layout.__res_0x7f0d1f16);
        View viewFindViewById = findViewById(R.id.whq);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        initWidgets();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EverphotoAuthRequestDialog(Context context, Function0<Unit> onGranted, Function0<Unit> function0, boolean z) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        this.onGranted = onGranted;
        this.onNotGranted = function0;
        this.autoDismiss = z;
    }
}
