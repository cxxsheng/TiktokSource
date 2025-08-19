package com.minigame.merge.miniapp.guide.reenter;

import X.C0J9U;
import X.C1797240wlD;
import X.C473260IaP;
import X.C496360JRv;
import X.InterfaceC1797270wlG;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes30.dex */
public class ReenterDialog extends BdpDialogFragment {
    public static boolean sNotFirstShown;
    public BdpAppContext mAppContext;
    public TextView mBtn;
    public View mButtonDivider;
    public TextView mDesc;
    public InterfaceC1797270wlG mDismissCallback;
    public ImageView mImage;
    public TextView mSecondBtn;
    public View.OnClickListener mSecondButtonClickListener;
    public int mStyleCode;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        super.onDestroyView();
        this.mImage = null;
        this.mBtn = null;
        this.mDesc = null;
        this.mDismissCallback = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        AppBrandLogger.d("__Reenter__Dialog", "r64091: onStart");
        if (this.mAppContext.getAppInfo().isGame()) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            AlertDialogHelper.unfocused(window);
            super.onStart();
            AlertDialogHelper.focusable(window);
            return;
        }
        super.onStart();
    }

    public void onDialogClose() {
        new C473260IaP("mp_retain_guide_done", this.mAppContext, null, null).LIZ();
        if (this.mDismissCallback != null) {
            IAppInfo appInfo = this.mAppContext.getAppInfo();
            final InterfaceC1797270wlG interfaceC1797270wlG = this.mDismissCallback;
            if (appInfo != null && appInfo.isGame() && !sNotFirstShown) {
                C0J9U.LIZJ(new Runnable() { // from class: X.0wlE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1797270wlG interfaceC1797270wlG2 = interfaceC1797270wlG;
                        if (interfaceC1797270wlG2 != null) {
                            C1797240wlD c1797240wlD = (C1797240wlD) interfaceC1797270wlG2;
                            c1797240wlD.LIZJ.callback(c1797240wlD.LIZ);
                            ReenterGuideHelper reenterGuideHelper = c1797240wlD.LIZJ;
                            reenterGuideHelper.updateFileConfig(reenterGuideHelper.getAppContext().getApplicationContext(), c1797240wlD.LIZIZ);
                        }
                    }
                }, 220L);
            } else {
                C1797240wlD c1797240wlD = (C1797240wlD) this.mDismissCallback;
                c1797240wlD.LIZJ.callback(c1797240wlD.LIZ);
                ReenterGuideHelper reenterGuideHelper = c1797240wlD.LIZJ;
                reenterGuideHelper.updateFileConfig(reenterGuideHelper.getAppContext().getApplicationContext(), c1797240wlD.LIZIZ);
            }
        }
        sNotFirstShown = true;
    }

    public void setAppContext(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public void setDismissCallback(InterfaceC1797270wlG interfaceC1797270wlG) {
        this.mDismissCallback = interfaceC1797270wlG;
    }

    public void setOnSecondButtonClickListener(View.OnClickListener onClickListener) {
        this.mSecondButtonClickListener = onClickListener;
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        onDialogClose();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            AlertDialogHelper.adjustDialogViewSize(view.getContext(), view, true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.mStyleCode = arguments.getInt("key_layout_style", 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme());
        noLeakDialog.setCancelable(false);
        noLeakDialog.setCanceledOnTouchOutside(true);
        noLeakDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0wlF
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return 4 == i;
            }
        });
        return noLeakDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        String string = arguments.getString("key_text_title", "");
        String string2 = arguments.getString("key_image_uri", "");
        String string3 = arguments.getString("key_btn_color", "");
        String string4 = arguments.getString("key_btn_text", "");
        String string5 = arguments.getString("key_second_btn_text", "");
        String string6 = arguments.getString("key_second_btn_color", "");
        Resources resources = getResources();
        try {
            this.mDesc.setText(string);
            float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b5);
            float dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b4);
            int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(this.mImage.getContext(), true);
            this.mImage.getContext();
            float fLIZIZ = (dimensionPixelSize2 / dimensionPixelSize) * C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
            this.mImage.getContext();
            float fLIZIZ2 = C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context = this.mImage.getContext();
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(string2);
            bdpLoadImageOptions.placeholder(new ColorDrawable(0));
            bdpLoadImageOptions.resize((int) fLIZIZ2, (int) fLIZIZ);
            bdpLoadImageOptions.into(this.mImage);
            bdpImageService.loadImage(context, bdpLoadImageOptions);
            this.mBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string3));
            this.mBtn.setText(string4);
            if (!TextUtils.isEmpty(string5)) {
                this.mSecondBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string6));
                this.mSecondBtn.setText(string5);
                this.mSecondBtn.setVisibility(0);
                this.mButtonDivider.setVisibility(0);
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree1.ree5", "ovcr", "java/lang/RuntimeException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("__Reenter__Dialog", "r49403 dialog error", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d257e, viewGroup, false);
        if (1 == this.mStyleCode) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no__res_0x7f0a5be3).setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no__res_0x7f0a5be2).setVisibility(0);
        }
        this.mImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nmg);
        this.mDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nqy);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nqw);
        this.mBtn = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1226));
        this.mSecondBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nlr);
        this.mButtonDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nlq);
        this.mSecondBtn.setVisibility(8);
        this.mButtonDivider.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSecondBtn, new ACListenerS40S0100000_2(this, 1227));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
