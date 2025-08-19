package com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput;

import X.C0J9U;
import X.C0JED;
import X.C0XNL;
import X.C1797470wla;
import X.C1797540wlh;
import X.C1797550wli;
import X.C1797640wlr;
import X.C1797830wmA;
import X.C472780IZd;
import X.C483410Iqm;
import X.C492840JEh;
import X.C496360JRv;
import X.C496460JSf;
import X.InterfaceC1797360wlP;
import X.InterfaceC1797370wlQ;
import X.InterfaceC1797520wlf;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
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
import android.widget.EditText;
import android.widget.ImageView;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Objects;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class VerifyInputDialog extends AbsCloseBtnDialog {
    public BdpAppContext baseAppContext;
    public InterfaceC1797520wlf infoCallback;
    public CharSequence mBtnLTxt;
    public String mFrom;
    public InterfaceC1797370wlQ mLeftBtnListener;
    public C1797830wmA mProtocolManager;
    public View mScrollAnchor;
    public View mSubmit;
    public ProgressBar mSubmitPro;
    public TextView mSubmitTxt;
    public C1797470wla mTextManager;
    public C1797540wlh mToastManager;
    public String mUid;
    public Integer mVerifiedRespCode;
    public JSONObject response;
    public int verifyState = 1;

    @Override // com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog, com.minigame.merge.miniapp.game.health.ui.AbsDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public VerifyInputDialog() {
        dismissAllowingStateLoss();
    }

    public boolean invalid() {
        if (this.mTextManager != null && this.mProtocolManager != null && this.mToastManager != null) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C496460JSf.LIZ(getActivity());
        onKeyboardChanged(false, 0);
    }

    private boolean invalidInput() {
        if (!invalid() && !this.mTextManager.LIZIZ() && !this.mTextManager.LIZ()) {
            C1797830wmA c1797830wmA = this.mProtocolManager;
            if (!Boolean.TRUE.equals(Boolean.valueOf(c1797830wmA.LIZ()))) {
                VerifyInputDialog verifyInputDialog = c1797830wmA.LIZIZ;
                verifyInputDialog.showToast(verifyInputDialog.getString(R.string.__res_0x7f115b75));
            } else {
                return false;
            }
        }
        return true;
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

    private void clickSubmit() {
        EditText editText;
        if (invalid()) {
            return;
        }
        if (!Objects.equals(this.mSubmit.getTag(R.id.qt1), 1)) {
            invalidInput();
            return;
        }
        setRBtnState(2);
        final String string = this.mTextManager.LIZIZ.getText().toString();
        final String string2 = this.mTextManager.LIZJ.getText().toString();
        if (invalidInput()) {
            setRBtnState(1);
            return;
        }
        C1797470wla c1797470wla = this.mTextManager;
        if (c1797470wla.LIZIZ.hasFocus()) {
            editText = c1797470wla.LIZIZ;
        } else {
            editText = c1797470wla.LIZJ;
        }
        C496460JSf.LIZIZ(editText, editText.getContext());
        final C1797550wli c1797550wli = new C1797550wli(this, string, string2);
        C0J9U.LJFF(new Runnable() { // from class: X.0wlY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = this.d.verifyState;
                int i2 = 1;
                if (1 != i && !C1797640wlr.LIZ(i)) {
                    VerifyInputDialog verifyInputDialog = this.d;
                    if (3 == verifyInputDialog.verifyState) {
                        AntiAddictionMgr antiAddictionMgr = (AntiAddictionMgr) verifyInputDialog.baseAppContext.getService(GameHealthService.class);
                        VerifyInputDialog verifyInputDialog2 = this.d;
                        antiAddictionMgr.submitGuardianConfirm(verifyInputDialog2.mUid, string, string2, verifyInputDialog2.mFrom, c1797550wli);
                        return;
                    }
                    return;
                }
                if (C1797640wlr.LIZ(this.d.verifyState)) {
                    i2 = 2;
                }
                AntiAddictionMgr antiAddictionMgr2 = (AntiAddictionMgr) this.d.baseAppContext.getService(GameHealthService.class);
                VerifyInputDialog verifyInputDialog3 = this.d;
                antiAddictionMgr2.submitVerifyInfo(verifyInputDialog3.mUid, string, string2, verifyInputDialog3.mFrom, c1797550wli, i2);
            }
        }, ThreadPools.longIO(), true);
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

    public void onValidStateChanged() {
        if (invalid()) {
            return;
        }
        if (3 == this.verifyState && this.mProtocolManager.LIZ()) {
            setRBtnState(1);
        } else if (this.mProtocolManager.LIZ() && Boolean.TRUE.equals(this.mTextManager.LIZIZ.getTag(R.id.qt1)) && String.valueOf(this.mTextManager.LIZJ.getText()).length() >= 15) {
            setRBtnState(1);
        } else {
            setRBtnState(0);
        }
    }

    public VerifyInputDialog clickLeft(InterfaceC1797370wlQ interfaceC1797370wlQ) {
        this.mLeftBtnListener = interfaceC1797370wlQ;
        return this;
    }

    public void markShowRetainDialog(Integer num) {
        this.mVerifiedRespCode = num;
    }

    public void setFrom(String str) {
        this.mFrom = str;
    }

    public VerifyInputDialog setInfoCallback(InterfaceC1797520wlf interfaceC1797520wlf) {
        this.infoCallback = interfaceC1797520wlf;
        return this;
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
    public VerifyInputDialog runOnDismiss(InterfaceC1797360wlP interfaceC1797360wlP) {
        super.runOnDismiss(interfaceC1797360wlP);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public VerifyInputDialog show(FragmentActivity fragmentActivity) {
        super.show(fragmentActivity);
        return this;
    }

    public VerifyInputDialog(BdpAppContext bdpAppContext) {
        this.baseAppContext = bdpAppContext;
    }

    public void showToast(String str) {
        final C1797540wlh c1797540wlh = this.mToastManager;
        if (c1797540wlh != null) {
            c1797540wlh.LIZIZ.setText(str);
            TimonTransmit.android_view_View_post(c1797540wlh.LIZ, new Runnable() { // from class: X.0wlg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view = c1797540wlh.LIZ;
                    if (view == null) {
                        return;
                    }
                    view.getContext();
                    int iLIZIZ = (int) C496360JRv.LIZIZ(168.0f);
                    if (view.getMeasuredWidth() > iLIZIZ) {
                        view.getLayoutParams().width = iLIZIZ;
                        view.requestLayout();
                    }
                    view.clearAnimation();
                    view.startAnimation(c1797540wlh.LIZJ);
                    TimonTransmit.android_view_View_removeCallbacks(view, c1797540wlh.LJ);
                    C1797540wlh c1797540wlh2 = c1797540wlh;
                    TimonTransmit.android_view_View_postDelayed(view, c1797540wlh2.LJ, c1797540wlh2.LIZJ.getDuration() + 2500);
                }
            });
        }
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
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        DialogInterface.OnKeyListener onKeyListener;
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme()) { // from class: com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog.1
            @Override // android.app.Dialog
            public boolean onTouchEvent(MotionEvent motionEvent) {
                EditText editText;
                Window window = getWindow();
                if (window != null && motionEvent.getAction() == 1 && !VerifyInputDialog.this.invalid()) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    int scaledWindowTouchSlop = ViewConfiguration.get(getContext()).getScaledWindowTouchSlop();
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    int i = -scaledWindowTouchSlop;
                    if (x < i || y < i || x > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop || y > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
                        C1797470wla c1797470wla = VerifyInputDialog.this.mTextManager;
                        if (c1797470wla.LIZIZ.hasFocus()) {
                            editText = c1797470wla.LIZIZ;
                        } else {
                            editText = c1797470wla.LIZJ;
                        }
                        C496460JSf.LIZIZ(editText, editText.getContext());
                    }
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
            onKeyListener = new DialogInterface.OnKeyListener() { // from class: X.0wle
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

    public void setRBtnState(int i) {
        this.mSubmit.setTag(R.id.qt1, Integer.valueOf(i));
        if (i == 0) {
            this.mSubmit.setAlpha(0.7f);
        } else {
            this.mSubmit.setAlpha(1.0f);
        }
        int i2 = this.verifyState;
        if (1 == i2 || C1797640wlr.LIZ(i2)) {
            if (i == 2) {
                this.mSubmitPro.setVisibility(0);
                this.mSubmitTxt.setText(R.string.__res_0x7f115b71);
            } else {
                this.mSubmitPro.setVisibility(8);
                this.mSubmitTxt.setText(R.string.__res_0x7f115b70);
            }
        }
    }

    public void com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog__onClick$___twin___(View view) {
        if (invalid() || this.mToastManager.LIZ()) {
            return;
        }
        int id = view.getId();
        if (R.id.qt1 == id) {
            clickSubmit();
            return;
        }
        if (R.id.j1_ != id && R.id.bf_ != id) {
            if (R.id.qx7 == id) {
                if (1 == this.verifyState) {
                    FragmentActivity activity = getActivity();
                    if (activity == null && (activity = ((AntiAddictionMgr) this.baseAppContext.getService(GameHealthService.class)).getCurrentActivity()) == null) {
                        return;
                    }
                    long j = ((AntiAddictionMgr) this.baseAppContext.getService(GameHealthService.class)).getAntiConfig().LIZIZ;
                    Intent intentLIZ = C0JED.LIZ(activity, this.baseAppContext);
                    JSONObject jSONObjectLIZJ = C472780IZd.LIZJ(GameSettings.FEEDBACK_PAGE_LINK.toString());
                    if (jSONObjectLIZJ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        C483410Iqm.LIZ().getClass();
                        sb.append("https://minigame.zijieapi.com/feedback/feedback/list");
                        sb.append("?feedback_id=");
                        sb.append(j);
                        intentLIZ.putExtra("key_direct_url", jSONObjectLIZJ.optString("auth_feedback_page", StringBuilderCache.release(sb)));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLIZ);
                    return;
                }
            } else if (R.id.mo6 == id || R.id.m_b_res_0x7f0a5937 == id) {
                C1797470wla c1797470wla = this.mTextManager;
                if (R.id.mo6 == id) {
                    c1797470wla.LIZJ.setText("");
                    return;
                } else if (R.id.m_b_res_0x7f0a5937 == id) {
                    c1797470wla.LIZIZ.setText("");
                    return;
                } else {
                    c1797470wla.getClass();
                    return;
                }
            }
            super.onClick(view);
            return;
        }
        InterfaceC1797370wlQ interfaceC1797370wlQ = this.mLeftBtnListener;
        if (interfaceC1797370wlQ != null) {
            interfaceC1797370wlQ.LIZ(this);
            return;
        }
        if ("duration".equals(this.mFrom)) {
            ((HealthUtil) this.baseAppContext.getService(HealthUtil.class)).exitMiniGame(((AntiAddictionMgr) this.baseAppContext.getService(GameHealthService.class)).getCurrentActivity());
        }
        dismissAllowingStateLoss();
    }

    public static void com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VerifyInputDialog verifyInputDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(verifyInputDialog, view);
        } else {
            OperateMonitor.onClick(view, verifyInputDialog.getClass().getName());
            com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(verifyInputDialog, view);
        }
    }

    public static void com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VerifyInputDialog verifyInputDialog, View view) {
        String simpleName;
        verifyInputDialog.com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(verifyInputDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ui.di.ver22.VerifyInputDialog", "com_minigame_merge_miniapp_game_health_ui_dialog_verifyinput_VerifyInputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public boolean onKeyboardChanged(boolean z, int i) {
        Window window;
        Dialog dialog = getDialog();
        FragmentActivity activity = getActivity();
        if (invalid()) {
            return false;
        }
        if (dialog != null && activity != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (z) {
                attributes.y = (-i) / 2;
            } else {
                attributes.y = 0;
            }
            window.setAttributes(attributes);
            if (ResUtils.getResources().getConfiguration().orientation == 2) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if (!z) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.scrollTo(0, 0);
                    return this.mTextManager.LIZJ();
                }
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight() - (C496360JRv.LJFF(activity) - i);
                if (measuredHeight > this.mScrollAnchor.getY() || measuredHeight < 0) {
                    measuredHeight = (int) this.mScrollAnchor.getY();
                }
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.scrollTo(0, measuredHeight);
            }
            return this.mTextManager.LIZJ();
        }
        return this.mTextManager.LIZJ();
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mTextManager = new C1797470wla(this, view, this.verifyState);
        this.mProtocolManager = new C1797830wmA(this, view, this.verifyState);
        this.mToastManager = new C1797540wlh(view);
        reSizeDialog();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx7);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx6);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_w);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwy);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwb);
        Drawable drawable = view.getContext().getDrawable(R.drawable.__res_0x7f0847fa);
        view.getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(14.0f);
        view.getContext();
        int iLIZIZ2 = (int) C496360JRv.LIZIZ(6.0f);
        drawable.setBounds(0, 0, iLIZIZ, iLIZIZ);
        textView.setCompoundDrawables(null, null, drawable, null);
        textView.setCompoundDrawablePadding(iLIZIZ2);
        this.mScrollAnchor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._38u_res_0x7f0ac3d9);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j1_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bf_);
        textView5.setText(this.mBtnLTxt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglNegativeTextColor()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        view.getContext();
        gradientDrawable.setStroke((int) C496360JRv.LIZIZ(0.5f), 436207616);
        gradientDrawable.setColor(ContextCompat.getColor(textView5.getContext(), R.color.__res_0x7f061372));
        view.getContext();
        gradientDrawable.setCornerRadius(C496360JRv.LIZIZ(8.0f));
        textView5.setBackground(gradientDrawable);
        this.mSubmit = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt1);
        this.mSubmitPro = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.co2);
        this.mSubmitTxt = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.co5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSubmit, this);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveItemNegativeTextColor());
        this.mSubmitTxt.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        Drawable drawable2 = view.getContext().getDrawable(R.drawable.__res_0x7f08483c);
        if (drawable2 instanceof RotateDrawable) {
            RotateDrawable rotateDrawable = (RotateDrawable) drawable2;
            rotateDrawable.setToDegrees(360.0f);
            Drawable drawable3 = rotateDrawable.getDrawable();
            if (drawable3 != null) {
                drawable3.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.MULTIPLY);
            }
            this.mSubmitPro.setIndeterminateDrawable(drawable2);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveColor()));
        view.getContext();
        gradientDrawable2.setCornerRadius(C496360JRv.LIZIZ(8.0f));
        this.mSubmit.setBackground(gradientDrawable2);
        setRBtnState(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx7), this);
        int i = this.verifyState;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    imageView.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qux).setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.quy).setVisibility(8);
                    textView.setCompoundDrawables(null, null, null, null);
                    textView2.setText(R.string.__res_0x7f115805);
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3000000"));
                    textView2.setTextSize(2, 14.0f);
                    textView5.setText(R.string.__res_0x7f115803);
                    this.mSubmitTxt.setText(R.string.__res_0x7f115800);
                    textView.setCompoundDrawables(null, null, null, null);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    return;
                }
                return;
            }
            textView.setText(R.string.__res_0x7f115806);
            textView.setCompoundDrawables(null, null, null, null);
            textView2.setText(R.string.__res_0x7f115802);
            textView3.setHint(R.string.__res_0x7f115804);
            textView4.setHint(R.string.__res_0x7f115801);
            textView5.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            return;
        }
        textView.setText(R.string.__res_0x7f1158a4);
        textView2.setText(R.string.__res_0x7f115b73);
        textView3.setHint(R.string.__res_0x7f11589d);
        textView4.setHint(R.string.__res_0x7f11589b);
        textView5.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2582, viewGroup, false);
    }

    public static VerifyInputDialog newInst(BdpAppContext bdpAppContext, String str, CharSequence charSequence, String str2, byte b, int i) {
        VerifyInputDialog verifyInputDialog = new VerifyInputDialog(bdpAppContext);
        Bundle bundle = new Bundle();
        bundle.putString("KEY_UID", str);
        bundle.putByte("key_close_setting", b);
        bundle.putCharSequence("KEY_L_BTN_TXT", charSequence);
        bundle.putInt("VERIFY_STATUS", i);
        bundle.putString("KEY_FROM", str2);
        verifyInputDialog.setArguments(bundle);
        return verifyInputDialog;
    }
}
