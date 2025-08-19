package com.ss.android.ugc.aweme.setting.ui;

import X.C0LM3;
import X.C0LM4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class ChatControlSettingActivity extends C0LM4 implements WeakHandler.IHandler {
    public int i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f12283m;

    @Override // X.C0LM4
    public final String Y3() {
        return "";
    }

    @Override // X.C0LM4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0LM4, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0LM4
    public final void X3() {
        CommonItemView commonItemView = this.b;
        if (commonItemView != null) {
            commonItemView.setTag(1);
        }
        CommonItemView commonItemView2 = this.c;
        if (commonItemView2 != null) {
            commonItemView2.setTag(2);
        }
        CommonItemView commonItemView3 = this.d;
        if (commonItemView3 != null) {
            commonItemView3.setTag(3);
        }
    }

    @Override // X.C0LM4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.ChatControlSettingActivity", "com_ss_android_ugc_aweme_setting_ui_ChatControlSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.ChatControlSettingActivity", "com_ss_android_ugc_aweme_setting_ui_ChatControlSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0LM4
    public final void initData() {
        int intExtra = getIntent().getIntExtra("chat_set", 2);
        this.i = intExtra;
        if (-1 == intExtra || intExtra == 0) {
            intExtra = 1;
        }
        this.i = intExtra;
        this.f = intExtra;
        this.j = getIntent().getBooleanExtra("from_parental_platform", false);
        this.k = getIntent().getStringExtra("user_id");
        this.l = getIntent().getStringExtra("sec_user_id");
        this.f12283m = getIntent().getIntExtra("chat_enabled", 0);
        QmiHandler.setName2(new WeakHandler(this), "ChatControlSettingActivity_initData_mHandler");
    }

    @Override // X.C0LM4
    public final void initView() {
        if (this.j) {
            if (this.f12283m == 2) {
                this.b.getTvwLeft().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060ceb));
                this.c.getTvwLeft().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060ceb));
            }
            this.a.setText(getString(R.string.__res_0x7f112ee8));
            this.d.setLeftText(getString(R.string.__res_0x7f116470));
        } else {
            this.a.setText(R.string.__res_0x7f11b8b6);
        }
        this.b.setVisibility(0);
        if (1 == this.i) {
            a4(this.b);
        }
        int i = this.i;
        if (3 == i) {
            a4(this.d);
        } else if (2 == i) {
            a4(this.c);
        }
        if (IMProxy.get().getXPlanService().LIZIZ() && !this.j) {
            String string = getString(R.string.__res_0x7f117b08);
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                this.e.setText(string);
            }
        }
    }

    @Override // X.C0LM4
    public final void c4(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    a4(this.d);
                    return;
                }
                return;
            }
            a4(this.c);
            return;
        }
        a4(this.b);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof ApiServerException) {
            onChangeFailed();
        } else if (obj instanceof Exception) {
            onChangeFailed();
        }
    }

    @Override // X.C0LM4, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            d4(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            d4(this, view);
        }
    }

    @Override // X.C0LM4
    public final void Z3(int i) {
        if (this.j) {
            HashMap map = new HashMap();
            map.put("chat_set", String.valueOf(i));
            ListenableFuture<BaseResponse> listenableFutureModifySetting = ComplianceServiceProvider.parentalService().modifySetting(this.k, this.l, map);
            if (listenableFutureModifySetting != null) {
                Futures.LIZ(listenableFutureModifySetting, new C0LM3(this));
            }
        }
    }

    public void com_ss_android_ugc_aweme_setting_ui_ChatControlSettingActivity__onClick$___twin___(View view) {
        if (view == null) {
            return;
        }
        if (this.f12283m == 2 && (view.getId() == R.id.hzm || view.getId() == R.id.jl__res_0x7f0a41ba)) {
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f110092).show();
        } else {
            super.onClick(view);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void d4(ChatControlSettingActivity chatControlSettingActivity, View view) {
        String simpleName;
        chatControlSettingActivity.com_ss_android_ugc_aweme_setting_ui_ChatControlSettingActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(chatControlSettingActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.ChatControlSettingActivity", "com_ss_android_ugc_aweme_setting_ui_ChatControlSettingActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
