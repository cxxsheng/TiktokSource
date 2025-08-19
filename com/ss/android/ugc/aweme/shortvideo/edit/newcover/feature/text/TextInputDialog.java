package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TextInputDialog extends Dialog {
    public final View contentView;
    public final Function0<Unit> hideDialog;
    public ImageView mCompletedView;

    public void com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final Function0<Unit> getHideDialog() {
        return this.hideDialog;
    }

    public final void initView() {
        ImageView imageView;
        this.mCompletedView = (ImageView) findViewById(R.id.nw0);
        if (VideoCoverEditUsePixelTemplateAB.LIZ() && (imageView = this.mCompletedView) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08330c);
        }
        ImageView imageView2 = this.mCompletedView;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 3920));
        }
    }

    private final void initWindow() {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            attributes = window3.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
            }
        } else {
            attributes = null;
        }
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            if (attributes != null) {
                attributes.height = (int) UIUtils.dip2Px(getContext(), 106.0f);
            }
        } else if (attributes != null) {
            attributes.height = (int) UIUtils.dip2Px(getContext(), 64.0f);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setAttributes(attributes);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setDimAmount(0.0f);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(TextInputDialog textInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(textInputDialog, false);
        }
        textInputDialog.com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(TextInputDialog textInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(textInputDialog, true);
        }
        textInputDialog.com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(TextInputDialog textInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(textInputDialog, false);
        }
        textInputDialog.com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextInputDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.contentView);
        initWindow();
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputDialog(Context context, View contentView, Function0<Unit> hideDialog) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(hideDialog, "hideDialog");
        this.contentView = contentView;
        this.hideDialog = hideDialog;
    }
}
