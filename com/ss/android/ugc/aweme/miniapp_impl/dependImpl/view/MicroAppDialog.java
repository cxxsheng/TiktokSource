package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.view;

import X.C1261570ipE;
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
    public b builder;
    public View.OnClickListener dismissOnClickListener;
    public RemoteRoundImageView imgContent;
    public RemoteImageView ivBgTop;
    public TextView txtCaution;
    public TextView txtDesc;
    public TextView txtNo;
    public TextView txtSubTitle;
    public TextView txtTitle;
    public TextView txtYes;

    public static class b {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public c LJFF;
        public c LJI;
        public c LJII;
        public c LJIIIIZZ;
        public boolean LJIIIZ = true;
        public View.OnClickListener LJIIJ;
        public View.OnClickListener LJIIJJI;
    }

    public void com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void initIcon() {
        b bVar = this.builder;
        if (bVar.LJIIIZ) {
            FrescoHelper.bindImage((RemoteImageView) this.imgContent, bVar.LIZJ);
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
            c cVar = this.builder.LJII;
            if (cVar != null) {
                if (cVar.LIZ) {
                    this.txtNo.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = cVar.LIZIZ;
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
            c cVar = this.builder.LJIIIIZZ;
            if (cVar != null) {
                if (cVar.LIZ) {
                    this.txtYes.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = cVar.LIZIZ;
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
            c cVar = this.builder.LJFF;
            if (cVar != null) {
                if (cVar.LIZ) {
                    this.txtTitle.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = cVar.LIZIZ;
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
            c cVar = this.builder.LJI;
            if (cVar != null) {
                if (cVar.LIZ) {
                    this.txtDesc.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int i = cVar.LIZIZ;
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

    public void setBuilder(b bVar) {
        this.builder = bVar;
    }

    public MicroAppDialog(Context context) {
        super(context, R.style.__res_0x7f120946);
        this.dismissOnClickListener = new ACListenerS40S0100000_2(this, 3137);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MicroAppDialog microAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppDialog, false);
        }
        microAppDialog.com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MicroAppDialog microAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppDialog, true);
        }
        microAppDialog.com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MicroAppDialog microAppDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(microAppDialog, false);
        }
        microAppDialog.com_ss_android_ugc_aweme_miniapp_impl_dependImpl_view_MicroAppDialog__onStop$___twin___();
    }

    public void setLeftButtonListener(View.OnClickListener onClickListener) {
        b bVar = this.builder;
        if (bVar != null) {
            bVar.LJIIJ = onClickListener;
            return;
        }
        throw new IllegalStateException("You must init Builder first !");
    }

    public void setRightButtonListener(View.OnClickListener onClickListener) {
        b bVar = this.builder;
        if (bVar != null) {
            bVar.LJIIJJI = onClickListener;
            return;
        }
        throw new IllegalStateException("You must init Builder first !");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d44be);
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

    public static class c {
        public final boolean LIZ;
        public final int LIZIZ;

        public c(boolean z, int i) {
            this.LIZ = z;
            this.LIZIZ = i;
        }
    }
}
