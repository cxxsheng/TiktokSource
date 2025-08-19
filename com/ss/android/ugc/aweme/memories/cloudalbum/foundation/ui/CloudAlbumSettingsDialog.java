package com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui;

import X.C1273304ro;
import X.C1302304wU;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumSettingsCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloudAlbumSettingsDialog extends BottomSheetDialog {
    public static final C1302304wU Companion = new Object() { // from class: X.04wU
    };
    public final ViewOnTouchListenerC1302204wT alphaOnTouchListener;
    public final ICloudAlbumSettingsCallback callback;
    public ImageView closeIV;
    public Button directShutdownBt;
    public Button downloadSrcShutdownBt;
    public TextView hintTv;
    public TextView titleTv;

    private final void initWidgets() {
        TextPaint paint;
        TextView textView = (TextView) findViewById(R.id._1x__res_0x7f0ab592);
        this.titleTv = textView;
        if (textView != null && (paint = textView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        this.hintTv = (TextView) findViewById(R.id._1x9_res_0x7f0ab590);
        this.downloadSrcShutdownBt = (Button) findViewById(R.id.ccb);
        this.directShutdownBt = (Button) findViewById(R.id.ccc);
        this.closeIV = (ImageView) findViewById(R.id.mrs);
        TextView textView2 = this.titleTv;
        if (textView2 != null) {
            textView2.setText(getContext().getString(R.string.__res_0x7f11153d));
        }
        View viewFindViewById = findViewById(R.id.whq);
        if (viewFindViewById != null) {
            viewFindViewById.setContentDescription(viewFindViewById.getContext().getString(R.string.__res_0x7f11153d));
        }
        Button button = this.downloadSrcShutdownBt;
        if (button != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(button, this.alphaOnTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 3122));
        }
        Button button2 = this.directShutdownBt;
        if (button2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(button2, this.alphaOnTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS16S0200000_2(this, button2, 783));
        }
        ImageView imageView = this.closeIV;
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, this.alphaOnTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3123));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        setContentView(R.layout.__res_0x7f0d0b6d);
        View viewFindViewById = findViewById(R.id.whq);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        initWidgets();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumSettingsDialog(Context context, ICloudAlbumSettingsCallback callback) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.alphaOnTouchListener = new ViewOnTouchListenerC1302204wT(0L);
    }
}
