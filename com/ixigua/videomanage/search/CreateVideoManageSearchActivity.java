package com.ixigua.videomanage.search;

import X.AbstractViewOnClickListenerC2353101Gx7;
import X.C0L1O;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1345780l13;
import X.C1350210l8C;
import X.C2352821Gwf;
import X.C838680WoR;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ixigua.utility.GlobalHandler;
import com.ixigua.utility.ImmersedStatusBarUtils;
import com.ixigua.utility.XGUIUtils;
import com.ixigua.videomanage.search.CreateVideoManageSearchActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;

/* loaded from: classes22.dex */
public class CreateVideoManageSearchActivity extends C0L1O implements View.OnClickListener {
    public static final /* synthetic */ int l = 0;
    public FrameLayout b;
    public ImageView c;
    public EditText d;
    public ImageView e;
    public TextView f;
    public FrameLayout g;
    public C2352821Gwf h;
    public VideoManageSearchHistoryBlock i;
    public int a = 1;
    public final String j = "query_type";
    public final int[] k = {0, 0};

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C838680WoR.LIZ = "";
        if (this.a == 1) {
            super.onBackPressed();
        } else {
            Z3();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void Z3() {
        this.a = 1;
        if (this.i.getList() != null && this.i.getList().size() > 0) {
            UIUtils.setViewVisibility(this.i, 0);
        } else {
            UIUtils.setViewVisibility(this.i, 4);
        }
        UIUtils.setViewVisibility(this.g, 4);
    }

    @Override // X.C0L1O, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            Y3(this, view);
        }
    }

    public final boolean X3(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus != null && (currentFocus instanceof EditText)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(currentFocus, this.k);
                int[] iArr = this.k;
                int i = iArr[0];
                int i2 = iArr[1];
                int height = currentFocus.getHeight() + i2;
                int width = currentFocus.getWidth() + i;
                if (motionEvent.getX() <= i || motionEvent.getX() >= width || motionEvent.getY() <= i2 || motionEvent.getY() >= height) {
                    this.d.clearFocus();
                    try {
                        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getWindowToken(), 0);
                    } catch (Exception unused) {
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        if (getWindow().superDispatchTouchEvent(motionEvent)) {
            return true;
        }
        return onTouchEvent(motionEvent);
    }

    public void com_ixigua_videomanage_search_CreateVideoManageSearchActivity__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.bj8) {
            onBackPressed();
            return;
        }
        if (id == R.id.c2o) {
            this.d.setText("");
            return;
        }
        if (id != R.id.search_btn) {
            return;
        }
        String string = this.d.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String strTrim = string.trim();
        C838680WoR.LIZ = strTrim;
        this.i.LIZ(strTrim);
        this.a = 2;
        UIUtils.setViewVisibility(this.i, 4);
        UIUtils.setViewVisibility(this.g, 0);
        C2352821Gwf c2352821Gwf = this.h;
        c2352821Gwf.s = strTrim;
        c2352821Gwf.C = 0;
        c2352821Gwf.q = true;
        c2352821Gwf.EV();
    }

    @Override // X.C0L1O, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0aba);
        this.b = (FrameLayout) findViewById(R.id.xhf);
        this.c = (ImageView) findViewById(R.id.bj8);
        this.d = (EditText) findViewById(R.id.s0l);
        this.e = (ImageView) findViewById(R.id.c2o);
        this.g = (FrameLayout) findViewById(R.id.jj4);
        this.h = new C2352821Gwf();
        Bundle bundle2 = new Bundle();
        bundle2.putString(this.j, "搜索页");
        this.h.setArguments(bundle2);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.jj4, this.h);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.i = (VideoManageSearchHistoryBlock) findViewById(R.id.w9__res_0x7f0a97d9);
        this.f = (TextView) findViewById(R.id.search_btn);
        Z3();
        int iDp2Px = XGUIUtils.dp2Px(C1345780l13.LIZ().getApplication(), 54.0f);
        if (ImmersedStatusBarUtils.canUseTransparentStateBar()) {
            ImmersedStatusBarUtils.setStatusBarLightMode(this);
            int statusBarHeight = UIUtils.getStatusBarHeight(this);
            UIUtils.updateLayout(this.b, -3, iDp2Px + statusBarHeight);
            XGUIUtils.updatePadding(this.b, -3, statusBarHeight, -3, -3);
        } else {
            UIUtils.updateLayout(this.b, -3, iDp2Px);
        }
        this.d.requestFocus();
        GlobalHandler.getMainHandler().postDelayed(new Runnable() { // from class: X.0l8D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CreateVideoManageSearchActivity createVideoManageSearchActivity = this.a;
                try {
                    ((InputMethodManager) createVideoManageSearchActivity.getSystemService("input_method")).showSoftInput(createVideoManageSearchActivity.d, 0);
                } catch (Exception unused) {
                }
            }
        }, 50L);
        ImmersedStatusBarUtils.setStatusBarColorAdjustTextColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060919));
        this.i.setListener(new C1350210l8C(this));
        this.d.addTextChangedListener(new TextWatcher() { // from class: X.0l8E
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (i3 > 0) {
                    UIUtils.setViewVisibility(this.a.e, 0);
                } else {
                    UIUtils.setViewVisibility(this.a.e, 4);
                }
            }
        });
        this.d.setOnKeyListener(new View.OnKeyListener() { // from class: X.0l8B
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (66 != i || keyEvent.getAction() != 0) {
                    return false;
                }
                String string = this.a.d.getText().toString();
                if (!TextUtils.isEmpty(string)) {
                    String strTrim = string.trim();
                    C838680WoR.LIZ = strTrim;
                    this.a.i.LIZ(strTrim);
                    CreateVideoManageSearchActivity createVideoManageSearchActivity = this.a;
                    createVideoManageSearchActivity.a = 2;
                    UIUtils.setViewVisibility(createVideoManageSearchActivity.i, 4);
                    UIUtils.setViewVisibility(createVideoManageSearchActivity.g, 0);
                    C2352821Gwf c2352821Gwf = this.a.h;
                    c2352821Gwf.s = strTrim;
                    c2352821Gwf.C = 0;
                    c2352821Gwf.q = true;
                    c2352821Gwf.EV();
                }
                CreateVideoManageSearchActivity createVideoManageSearchActivity2 = this.a;
                try {
                    ((InputMethodManager) createVideoManageSearchActivity2.getSystemService("input_method")).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(createVideoManageSearchActivity2.getWindow()).getWindowToken(), 0);
                } catch (Exception unused) {
                }
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new AbstractViewOnClickListenerC2353101Gx7() { // from class: X.0l8F
            @Override // X.AbstractViewOnClickListenerC2353101Gx7
            public final void LIZ(View view) {
                this.onClick(view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(CreateVideoManageSearchActivity createVideoManageSearchActivity, View view) {
        String simpleName;
        createVideoManageSearchActivity.com_ixigua_videomanage_search_CreateVideoManageSearchActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(createVideoManageSearchActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }
}
