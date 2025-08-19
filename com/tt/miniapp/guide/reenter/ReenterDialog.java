package com.tt.miniapp.guide.reenter;

import X.C0XNL;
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
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.helper.AlertDialogHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.dialog.BdpDialogFragment;
import com.tt.miniapp.dialog.NoLeakDialog;
import com.tt.miniapp.event.Event;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class ReenterDialog extends BdpDialogFragment {
    public static boolean sNotFirstShown;
    public BdpAppContext mAppContext;
    public TextView mBtn;
    public View mButtonDivider;
    public TextView mDesc;
    public DismissCallback mDismissCallback;
    public ImageView mImage;
    public TextView mSecondBtn;
    public View.OnClickListener mSecondButtonClickListener;
    public int mStyleCode;

    public interface DismissCallback {
        void onDismiss();
    }

    /* loaded from: classes23.dex */
    public static final class NoBackKeyListener implements DialogInterface.OnKeyListener {
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return 4 == i;
        }

        public NoBackKeyListener() {
        }
    }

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

    public void onDialogClose() {
        Event.builder("mp_retain_guide_done", this.mAppContext, null, null).flush();
        if (this.mDismissCallback != null) {
            this.mAppContext.getAppInfo();
            this.mDismissCallback.onDismiss();
        }
        sNotFirstShown = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("__Reenter__Dialog", "r64091: onStart");
        }
        super.onStart();
    }

    public void setAppContext(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public void setDismissCallback(DismissCallback dismissCallback) {
        this.mDismissCallback = dismissCallback;
    }

    public void setOnSecondButtonClickListener(View.OnClickListener onClickListener) {
        this.mSecondButtonClickListener = onClickListener;
    }

    @Override // com.tt.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        onDialogClose();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.__res_0x7f120974);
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
        noLeakDialog.setOnKeyListener(new NoBackKeyListener());
        return noLeakDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final View view = getView();
        if (view != null) {
            final Context context = view.getContext();
            int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(context, true);
            int i = adjustWidthAndHeight[0];
            final int i2 = adjustWidthAndHeight[1];
            view.getLayoutParams().width = (int) UIUtils.dip2Px(context, i);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08j4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iDip2Px = (int) UIUtils.dip2Px(context, i2);
                    if (view.getMeasuredHeight() > iDip2Px) {
                        view.getLayoutParams().height = iDip2Px;
                        view.requestLayout();
                    }
                }
            });
        }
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
            float fDip2Px = (dimensionPixelSize2 / dimensionPixelSize) * UIUtils.dip2Px(this.mImage.getContext(), adjustWidthAndHeight[0]);
            float fDip2Px2 = UIUtils.dip2Px(this.mImage.getContext(), adjustWidthAndHeight[0]);
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context = this.mImage.getContext();
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(string2);
            bdpLoadImageOptions.placeholder(new ColorDrawable(0));
            bdpLoadImageOptions.resize((int) fDip2Px2, (int) fDip2Px);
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
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree1.ree5", "ovcr", "java/lang/RuntimeException", ProfileManager.VERSION);
            BdpLogger.e("__Reenter__Dialog", "r49403 dialog error", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d24d5, viewGroup, false);
        if (1 == this.mStyleCode) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no__res_0x7f0a5be3).setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no__res_0x7f0a5be2).setVisibility(0);
        }
        this.mImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nmg);
        this.mDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nqy);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nqw);
        this.mBtn = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.guide.reenter.ReenterDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_reenter_ReenterDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_guide_reenter_ReenterDialog$1__onClick$___twin___(View view) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("__Reenter__Dialog", "r64091: click guide dialog btn");
                }
                ReenterDialog.this.dismissAllowingStateLoss();
            }

            public static void com_tt_miniapp_guide_reenter_ReenterDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_reenter_ReenterDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_guide_reenter_ReenterDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_guide_reenter_ReenterDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_guide_reenter_ReenterDialog$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree1.ReenterDialog$1", "com_tt_miniapp_guide_reenter_ReenterDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.mSecondBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nlr);
        this.mButtonDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nlq);
        this.mSecondBtn.setVisibility(8);
        this.mButtonDivider.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSecondBtn, new View.OnClickListener() { // from class: com.tt.miniapp.guide.reenter.ReenterDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_reenter_ReenterDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_guide_reenter_ReenterDialog$2__onClick$___twin___(View view) {
                View.OnClickListener onClickListener = ReenterDialog.this.mSecondButtonClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }

            public static void com_tt_miniapp_guide_reenter_ReenterDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_reenter_ReenterDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_guide_reenter_ReenterDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_guide_reenter_ReenterDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_guide_reenter_ReenterDialog$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree1.ReenterDialog$2", "com_tt_miniapp_guide_reenter_ReenterDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
