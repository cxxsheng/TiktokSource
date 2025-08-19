package com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.view;

import X.C1261570ipE;
import X.C2254981D7t;
import X.C2254991D7u;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes44.dex */
public class MicroAppDialog extends Dialog {
    public C2254981D7t builder;
    public View.OnClickListener dismissOnClickListener;
    public RemoteRoundImageView imgContent;
    public RemoteImageView ivBgTop;
    public TextView txtCaution;
    public TextView txtDesc;
    public TextView txtNo;
    public TextView txtSubTitle;
    public TextView txtTitle;
    public TextView txtYes;

    public void com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void initIcon() {
        C2254981D7t c2254981D7t = this.builder;
        if (c2254981D7t.LJIIIZ) {
            FrescoHelper.bindImage((RemoteImageView) this.imgContent, c2254981D7t.LIZJ);
        } else {
            this.imgContent.setVisibility(8);
        }
    }

    private void initView() {
        initTitle();
        initSubtitle();
        initDescription();
        initLeftText();
        initRightText();
        initIcon();
        initBgIcon();
        initCaution();
    }

    private void setOnClickListener() {
        View.OnClickListener onClickListener = this.builder.LJIIJ;
        if (onClickListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtNo, onClickListener);
        }
        View.OnClickListener onClickListener2 = this.builder.LJIIJJI;
        if (onClickListener2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtYes, onClickListener2);
        }
    }

    private void initCaution() {
        this.builder.getClass();
        if (!TextUtils.isEmpty(null)) {
            this.txtCaution.setVisibility(0);
            TextView textView = this.txtCaution;
            this.builder.getClass();
            textView.setText((CharSequence) null);
            this.builder.getClass();
            return;
        }
        this.txtCaution.setVisibility(8);
    }

    private void initLeftText() {
        if (!TextUtils.isEmpty(this.builder.LIZLLL)) {
            this.txtNo.setText(this.builder.LIZLLL);
            C2254991D7u c2254991D7u = this.builder.LJII;
            if (c2254991D7u != null) {
                if (c2254991D7u.LIZ) {
                    this.txtNo.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = c2254991D7u.LIZIZ;
                if (i != -1) {
                    this.txtNo.setTextColor(i);
                    return;
                }
                return;
            }
            return;
        }
        this.txtNo.setVisibility(8);
        this.txtYes.setBackgroundResource(R.drawable.__res_0x7f080d58);
    }

    private void initRightText() {
        if (!TextUtils.isEmpty(this.builder.LJ)) {
            this.txtYes.setText(this.builder.LJ);
            C2254991D7u c2254991D7u = this.builder.LJIIIIZZ;
            if (c2254991D7u != null) {
                if (c2254991D7u.LIZ) {
                    this.txtYes.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = c2254991D7u.LIZIZ;
                if (i != -1) {
                    this.txtYes.setTextColor(i);
                    return;
                }
                return;
            }
            return;
        }
        this.txtYes.setVisibility(8);
    }

    private void initSubtitle() {
        this.builder.getClass();
        if (!TextUtils.isEmpty(null)) {
            TextView textView = this.txtSubTitle;
            this.builder.getClass();
            textView.setText((CharSequence) null);
            this.txtSubTitle.setVisibility(0);
            this.builder.getClass();
            return;
        }
        this.txtSubTitle.setVisibility(8);
    }

    private void initTitle() {
        if (!TextUtils.isEmpty(this.builder.LIZ)) {
            this.txtTitle.setText(this.builder.LIZ);
            C2254991D7u c2254991D7u = this.builder.LJFF;
            if (c2254991D7u != null) {
                if (c2254991D7u.LIZ) {
                    this.txtTitle.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = c2254991D7u.LIZIZ;
                if (i != -1) {
                    this.txtTitle.setTextColor(i);
                    return;
                }
                return;
            }
            return;
        }
        this.txtTitle.setVisibility(8);
    }

    private void initBgIcon() {
        this.builder.getClass();
        if (!TextUtils.isEmpty(null)) {
            RemoteImageView remoteImageView = this.ivBgTop;
            this.builder.getClass();
            FrescoHelper.bindImage(remoteImageView, (String) null);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.imgContent.getLayoutParams();
            layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 80.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.imgContent, layoutParams);
            this.ivBgTop.setVisibility(0);
            return;
        }
        this.ivBgTop.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.imgContent.getLayoutParams();
        layoutParams2.topMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.imgContent, layoutParams2);
    }

    private void initDescription() {
        if (!TextUtils.isEmpty(this.builder.LIZIZ)) {
            this.txtDesc.setText(this.builder.LIZIZ);
            this.txtDesc.setMovementMethod(new ScrollingMovementMethod());
            C2254991D7u c2254991D7u = this.builder.LJI;
            if (c2254991D7u != null) {
                if (c2254991D7u.LIZ) {
                    this.txtDesc.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = c2254991D7u.LIZIZ;
                if (i != -1) {
                    this.txtDesc.setTextColor(i);
                    return;
                }
                return;
            }
            return;
        }
        this.txtDesc.setVisibility(8);
    }

    public void setBuilder(C2254981D7t c2254981D7t) {
        this.builder = c2254981D7t;
    }

    public MicroAppDialog(Context context) {
        super(context, R.style.__res_0x7f120990);
        this.dismissOnClickListener = new ACListenerS40S0100000_2(this, 3152);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MicroAppDialog microAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppDialog, false);
        }
        microAppDialog.com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MicroAppDialog microAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppDialog, true);
        }
        microAppDialog.com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MicroAppDialog microAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppDialog, false);
        }
        microAppDialog.com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_view_MicroAppDialog__onStop$___twin___();
    }

    public void setLeftButtonListener(View.OnClickListener onClickListener) {
        C2254981D7t c2254981D7t = this.builder;
        if (c2254981D7t != null) {
            c2254981D7t.LJIIJ = onClickListener;
            return;
        }
        throw new IllegalStateException("You must init Builder first !");
    }

    public void setRightButtonListener(View.OnClickListener onClickListener) {
        C2254981D7t c2254981D7t = this.builder;
        if (c2254981D7t != null) {
            c2254981D7t.LJIIJJI = onClickListener;
            return;
        }
        throw new IllegalStateException("You must init Builder first !");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d25b1);
        this.txtDesc = (TextView) findViewById(R.id.txt_desc);
        this.txtCaution = (TextView) findViewById(R.id.caution);
        this.txtTitle = (TextView) findViewById(R.id.txt_title);
        this.txtSubTitle = (TextView) findViewById(R.id.txt_subtitle);
        this.txtNo = (TextView) findViewById(R.id.txt_no);
        this.txtYes = (TextView) findViewById(R.id.txt_yes);
        this.imgContent = (RemoteRoundImageView) findViewById(R.id.img_content);
        this.ivBgTop = (RemoteImageView) findViewById(R.id.top_bg);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtNo, this.dismissOnClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtYes, this.dismissOnClickListener);
        initView();
        setOnClickListener();
    }
}
