package com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput;

import X.C0XNL;
import X.C1797540wlh;
import X.C492840JEh;
import X.C496360JRv;
import X.C496460JSf;
import X.InterfaceC1797360wlP;
import X.InterfaceC1797370wlQ;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RotateDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VerifyResultDialog extends AbsCloseBtnDialog {
    public BdpAppContext baseAppContext;
    public CharSequence mBtnLTxt;
    public String mFrom;
    public InterfaceC1797370wlQ mLeftBtnListener;
    public View mScrollAnchor;
    public ProgressBar mSubmitPro;
    public TextView mSubmitTxt;
    public View mSureBtn;
    public C1797540wlh mToastManager;
    public String mUid;
    public Integer mVerifiedRespCode;
    public JSONObject response;
    public String resultContent;
    public int verifyState = 1;

    @Override // com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog, com.minigame.merge.miniapp.game.health.ui.AbsDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public VerifyResultDialog() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C496460JSf.LIZ(getActivity());
    }

    private void cLoseDialog() {
        int i = this.verifyState;
        if (4 == i) {
            this.mVerifiedRespCode = 0;
        } else if (5 == i) {
            this.mVerifiedRespCode = 1;
        }
        if (invalidState(false)) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && getView() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 1792);
            window.setSoftInputMode(48);
        }
    }

    private void reSizeDialog() {
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawable(null);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (2 == getContext().getResources().getConfiguration().orientation) {
            attributes.width = C492840JEh.LIZ(getContext(), 390.0f);
        } else {
            attributes.width = C492840JEh.LIZ(getContext(), 300.0f);
        }
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
    }

    public VerifyResultDialog clickLeft(InterfaceC1797370wlQ interfaceC1797370wlQ) {
        this.mLeftBtnListener = interfaceC1797370wlQ;
        return this;
    }

    public void setFrom(String str) {
        this.mFrom = str;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public /* bridge */ /* synthetic */ AbsDialog runOnDismiss(InterfaceC1797360wlP interfaceC1797360wlP) {
        runOnDismiss(interfaceC1797360wlP);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public /* bridge */ /* synthetic */ AbsDialog show(FragmentActivity fragmentActivity) {
        show(fragmentActivity);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public VerifyResultDialog runOnDismiss(InterfaceC1797360wlP interfaceC1797360wlP) {
        super.runOnDismiss(interfaceC1797360wlP);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public VerifyResultDialog show(FragmentActivity fragmentActivity) {
        super.show(fragmentActivity);
        return this;
    }

    public VerifyResultDialog(BdpAppContext bdpAppContext) {
        this.baseAppContext = bdpAppContext;
    }

    private void setRBtnState(int i) {
        this.mSureBtn.setTag(R.id.co4, Integer.valueOf(i));
        this.mSureBtn.setAlpha(1.0f);
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.mUid = arguments.getString("KEY_UID", "");
        this.mBtnLTxt = arguments.getCharSequence("KEY_L_BTN_TXT", C496360JRv.LJIJJLI(R.string.__res_0x7f115895));
        this.mFrom = arguments.getString("KEY_FROM", "duration");
        this.verifyState = arguments.getInt("VERIFY_STATUS", 1);
        this.resultContent = arguments.getString("VERIFY_RESULT_KEY", "");
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        DialogInterface.OnKeyListener onKeyListener;
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme()) { // from class: com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyResultDialog.1
            @Override // android.app.Dialog
            public boolean onTouchEvent(MotionEvent motionEvent) {
                Window window = getWindow();
                if (window != null && motionEvent.getAction() == 1) {
                    motionEvent.getX();
                    motionEvent.getY();
                    ViewConfiguration.get(getContext()).getScaledWindowTouchSlop();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    return super.onTouchEvent(motionEvent);
                }
                return super.onTouchEvent(motionEvent);
            }
        };
        boolean z2 = false;
        if ((this.mCloseSetting & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        noLeakDialog.setCancelable(z);
        if (z) {
            onKeyListener = null;
        } else {
            onKeyListener = new DialogInterface.OnKeyListener() { // from class: X.0wlX
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return 4 == i;
                }
            };
        }
        noLeakDialog.setOnKeyListener(onKeyListener);
        if ((this.mCloseSetting & 1) != 0) {
            z2 = true;
        }
        noLeakDialog.setCanceledOnTouchOutside(z2);
        return noLeakDialog;
    }

    public void com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog__onClick$___twin___(View view) {
        if (this.mToastManager.LIZ()) {
            return;
        }
        int id = view.getId();
        if (R.id.co4 == id) {
            cLoseDialog();
            return;
        }
        if (R.id.chx == id) {
            InterfaceC1797370wlQ interfaceC1797370wlQ = this.mLeftBtnListener;
            if (interfaceC1797370wlQ != null) {
                interfaceC1797370wlQ.LIZ(this);
                return;
            }
            if ("duration".equals(this.mFrom)) {
                ((HealthUtil) this.baseAppContext.getService(HealthUtil.class)).exitMiniGame(((AntiAddictionMgr) this.baseAppContext.getService(GameHealthService.class)).getCurrentActivity());
            }
            dismissAllowingStateLoss();
            return;
        }
        super.onClick(view);
    }

    public static void com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VerifyResultDialog verifyResultDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(verifyResultDialog, view);
        } else {
            OperateMonitor.onClick(view, verifyResultDialog.getClass().getName());
            com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(verifyResultDialog, view);
        }
    }

    public static void com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VerifyResultDialog verifyResultDialog, View view) {
        String simpleName;
        verifyResultDialog.com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(verifyResultDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ui.di.ver22.VerifyResultDialog", "com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyResultDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mToastManager = new C1797540wlh(view);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3f0_res_0x7f0abf48);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14l_res_0x7f0ab690);
        this.mScrollAnchor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._38v_res_0x7f0ac3da);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chx);
        textView3.setText(this.mBtnLTxt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglNegativeTextColor()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        view.getContext();
        gradientDrawable.setStroke((int) C496360JRv.LIZIZ(0.5f), 436207616);
        gradientDrawable.setColor(ContextCompat.getColor(textView3.getContext(), R.color.__res_0x7f061372));
        view.getContext();
        gradientDrawable.setCornerRadius(C496360JRv.LIZIZ(8.0f));
        textView3.setBackground(gradientDrawable);
        this.mSureBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.co4);
        this.mSubmitPro = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.co3);
        this.mSubmitTxt = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.co6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSureBtn, this);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveItemNegativeTextColor());
        this.mSubmitTxt.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        Drawable drawable = view.getContext().getDrawable(R.drawable.__res_0x7f08483c);
        if (drawable instanceof RotateDrawable) {
            RotateDrawable rotateDrawable = (RotateDrawable) drawable;
            rotateDrawable.setToDegrees(360.0f);
            Drawable drawable2 = rotateDrawable.getDrawable();
            if (drawable2 != null) {
                drawable2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.MULTIPLY);
            }
            this.mSubmitPro.setIndeterminateDrawable(drawable);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveColor()));
        view.getContext();
        gradientDrawable2.setCornerRadius(C496360JRv.LIZIZ(8.0f));
        this.mSureBtn.setBackground(gradientDrawable2);
        setRBtnState(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3f0_res_0x7f0abf48), this);
        view.getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(68.0f);
        view.getContext();
        int iLIZIZ2 = (int) C496360JRv.LIZIZ(68.0f);
        view.getContext();
        int iLIZIZ3 = (int) C496360JRv.LIZIZ(20.0f);
        int i = this.verifyState;
        if (i != 4) {
            if (i == 5) {
                textView3.setVisibility(8);
                Drawable drawable3 = view.getContext().getDrawable(R.drawable.__res_0x7f0845e2);
                drawable3.setBounds(0, 0, iLIZIZ, iLIZIZ2);
                textView.setCompoundDrawables(null, drawable3, null, null);
                textView.setCompoundDrawablePadding(iLIZIZ3);
                if (textView.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    view.getContext();
                    layoutParams.topMargin = (int) C496360JRv.LIZIZ(50.0f);
                }
                textView.setText(R.string.__res_0x7f115807);
                textView2.setText(R.string.__res_0x7f115808);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                textView2.setTextSize(2, 12.0f);
                textView2.setGravity(17);
                if (textView2.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                    view.getContext();
                    layoutParams2.bottomMargin = (int) C496360JRv.LIZIZ(60.0f);
                }
                this.mSubmitTxt.setText(R.string.__res_0x7f115895);
                return;
            }
            return;
        }
        textView3.setVisibility(8);
        Drawable drawable4 = view.getContext().getDrawable(R.drawable.__res_0x7f0845e3);
        drawable4.setBounds(0, 0, iLIZIZ, iLIZIZ2);
        textView.setCompoundDrawables(null, drawable4, null, null);
        if (textView.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView.getLayoutParams();
            view.getContext();
            layoutParams3.topMargin = (int) C496360JRv.LIZIZ(50.0f);
        }
        textView.setText(R.string.__res_0x7f115809);
        textView.setCompoundDrawablePadding(iLIZIZ3);
        textView2.setText(this.resultContent);
        textView2.setGravity(17);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        textView2.setTextSize(2, 12.0f);
        this.mSubmitTxt.setText(R.string.__res_0x7f11588d);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d248c, viewGroup, false);
    }

    public static VerifyResultDialog newInst(BdpAppContext bdpAppContext, String str, CharSequence charSequence, String str2, byte b, int i, String str3) {
        VerifyResultDialog verifyResultDialog = new VerifyResultDialog(bdpAppContext);
        Bundle bundle = new Bundle();
        bundle.putString("KEY_UID", str);
        bundle.putByte("key_close_setting", b);
        bundle.putCharSequence("KEY_L_BTN_TXT", charSequence);
        bundle.putInt("VERIFY_STATUS", i);
        bundle.putString("KEY_FROM", str2);
        bundle.putString("VERIFY_RESULT_KEY", str3);
        verifyResultDialog.setArguments(bundle);
        return verifyResultDialog;
    }
}
