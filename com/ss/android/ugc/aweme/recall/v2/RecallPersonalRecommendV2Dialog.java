package com.ss.android.ugc.aweme.recall.v2;

import X.C1297804vl;
import X.C1297904vm;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recall.BaseRecallPersonalRecommendDialog;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class RecallPersonalRecommendV2Dialog extends BaseRecallPersonalRecommendDialog {
    public final String enterFrom;
    public final RecallPersonalRecommendScene scene;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d153a);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
            View viewFindViewById = findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(new ColorDrawable(0));
            }
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, ViewCompat.MEASURED_STATE_MASK);
        }
        View viewFindViewById2 = findViewById(R.id.mou);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3621));
        }
        View viewFindViewById3 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 3622));
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        RecallPersonalRecommendV2Config recallPersonalRecommendV2Config = C1297804vl.LIZ;
        RecallPersonalRecommendV2Config recallPersonalRecommendV2Config2 = (RecallPersonalRecommendV2Config) settingsManager.getValueSafely("recall_personal_recommend_settings_v2", RecallPersonalRecommendV2Config.class, recallPersonalRecommendV2Config);
        if (recallPersonalRecommendV2Config2 != null) {
            recallPersonalRecommendV2Config = recallPersonalRecommendV2Config2;
        }
        C1297904vm popupSettings = recallPersonalRecommendV2Config.getPopupSettings();
        if (popupSettings == null) {
            popupSettings = C1297804vl.LIZIZ;
        }
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            textView.setText(popupSettings.LIZIZ());
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_subtitle);
        if (textView2 != null) {
            textView2.setText(popupSettings.LIZ());
        }
        TextView textView3 = (TextView) findViewById(R.id.clh);
        if (textView3 != null) {
            textView3.setText(popupSettings.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 3623));
        }
        final View viewFindViewById4 = findViewById(R.id.ehu);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackgroundColor(0);
            TimonTransmit.android_view_View_post(viewFindViewById4, new Runnable() { // from class: X.04vp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BottomSheetBehavior.from(viewFindViewById4).setHideable(false);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallPersonalRecommendV2Dialog(Context context, String enterFrom, RecallPersonalRecommendScene scene) {
        super(context, enterFrom, scene);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.enterFrom = enterFrom;
        this.scene = scene;
    }
}
