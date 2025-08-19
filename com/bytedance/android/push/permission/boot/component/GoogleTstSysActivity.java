package com.bytedance.android.push.permission.boot.component;

import X.AbstractActivityC452480Hhz;
import X.AbstractC452850Hia;
import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C440770HAa;
import X.C452230Hha;
import X.C452260Hhd;
import X.C452490Hi0;
import X.C452880Hid;
import X.C837690Wmq;
import X.InterfaceC452670HiI;
import X.InterfaceC452910Hig;
import X.RunnableC452520Hi3;
import Y.ARunnableS147S0000000_10;
import Y.ARunnableS346S0100000_10;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.push.permission.boot.component.GoogleTopSysActivity;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class GoogleTstSysActivity extends AbstractActivityC452480Hhz implements InterfaceC452910Hig {
    public static WeakReference<GoogleTstSysActivity> B;
    public String A;
    public boolean s;
    public long w;
    public boolean z;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6997t = true;
    public final boolean u = true;
    public final GoogleTstSysActivity v = this;
    public final int x = 1230;
    public final C452490Hi0 y = new Handler.Callback() { // from class: X.0Hi0
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return LIZ(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public final boolean LIZ(Message message) {
            if (message.what == this.a.x) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GoogleTstSysActivity googleTstSysActivity = this.a;
                long j = jCurrentTimeMillis - googleTstSysActivity.w;
                if (j > googleTstSysActivity.i.LJJIIJZLJL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[detectNotificationStatus]exit because timeCost:");
                    sb.append(j);
                    sb.append(" > detectNotificationStatusTimeout:");
                    sb.append(this.a.i.LJJIIJZLJL);
                    C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
                    GoogleTstSysActivity googleTstSysActivity2 = this.a;
                    TimonTransmit.android_view_View_post(googleTstSysActivity2.q, new ARunnableS346S0100000_10(googleTstSysActivity2, 25));
                    C440770HAa.LIZJ().LJFF(this.a.y);
                    return true;
                }
                int iLIZLLL = ToolUtils.LIZLLL(googleTstSysActivity);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[detectNotificationStatus]result:");
                sb2.append(iLIZLLL);
                C0HZA.LIZIZ("GoogleTstSysActivity", StringBuilderCache.release(sb2));
                if (iLIZLLL == 1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[detectNotificationStatus]find notification status opened,invoke exitGoogleTstSysActivity,timeCost:");
                    sb3.append(j);
                    C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb3));
                    GoogleTstSysActivity googleTstSysActivity3 = this.a;
                    TimonTransmit.android_view_View_post(googleTstSysActivity3.q, new ARunnableS346S0100000_10(googleTstSysActivity3, 26));
                    C440770HAa.LIZJ().LJFF(this.a.y);
                    return true;
                }
                if (iLIZLLL == -1) {
                    C0HZA.LJIIIZ("GoogleTstSysActivity", "[detectNotificationStatus]exception because areNotificationsEnabled is -1");
                    GoogleTstSysActivity googleTstSysActivity4 = this.a;
                    TimonTransmit.android_view_View_post(googleTstSysActivity4.q, new ARunnableS346S0100000_10(googleTstSysActivity4, 27));
                    return true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[detectNotificationStatus]send next loop,interval:");
                sb4.append(this.a.i.LJJIIJ);
                C0HZA.LIZIZ("GoogleTstSysActivity", StringBuilderCache.release(sb4));
                WeakHandler weakHandler = C440770HAa.LIZJ().a;
                GoogleTstSysActivity googleTstSysActivity5 = this.a;
                weakHandler.sendEmptyMessageDelayed(googleTstSysActivity5.x, googleTstSysActivity5.i.LJJIIJ);
                return true;
            }
            return false;
        }
    };

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public final String LJ() {
        return "GoogleTstSysActivity";
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public final String LJFF() {
        return "GoogleTstSysActivity";
    }

    public static GoogleTstSysActivity LJIILJJIL() {
        WeakReference<GoogleTstSysActivity> weakReference = B;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZLLL() {
        C0HZA.LJI("GoogleTstSysActivity", "[onUserClickReject]");
        LJI("user_click_reject", false);
    }

    @Override // X.AbstractActivityC452480Hhz, com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void finish() {
        C0HZA.LJI("GoogleTstSysActivity", "[finish]");
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZJ() {
        C0HZA.LJI("GoogleTstSysActivity", "[onUserClickHostView]");
        TimonTransmit.android_view_View_post(this.q, new ARunnableS346S0100000_10(this, 24));
    }

    public final void LJIILL() {
        Intent intent = new Intent(this, (Class<?>) GoogleBackHelperActivity.class);
        intent.setFlags(603979776);
        intent.putExtra("need_finish_self", true);
        intent.putExtra("positive_click", this.z);
        intent.putExtra("close_reason", this.A);
        C0HZA.LJI("GoogleTstSysActivity", "[startBackHelperActivity]start GoogleBackHelperActivity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPause]mIsFirstPause:");
        sb.append(this.u);
        sb.append(" activity:");
        sb.append(this);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        super.onPause();
    }

    @Override // X.AbstractActivityC452480Hhz, com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GoogleTstSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleTstSysActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GoogleTstSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleTstSysActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUserClickDialog]dialogMode:");
        sb.append(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        if (C452230Hha.LJJIJIL.contains(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ))) {
            C0HZA.LJI("GoogleTstSysActivity", "[onUserClickDialog]close dialog now because cur is full toast dialog");
            TimonTransmit.android_view_View_postDelayed(this.q, new Runnable() { // from class: X.0HiH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI("user_click_toast_dialog", false);
                }
            }, 300L);
        }
    }

    @Override // X.AbstractActivityC452480Hhz
    public final void LJIIJ() {
        this.h.LJIILIIL(this, C837690Wmq.LIZ(this.q), this.v);
        C0HZA.LJI("GoogleTstSysActivity", "[showCustomDialogToast]success show tst dialog");
        if (C452230Hha.LJJIJIL.contains(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ))) {
            LJII(true, "success show tst");
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GoogleTstSysActivity_showCustomDialogToast");
            transmitHandler.post(new ARunnableS147S0000000_10(10));
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onStart]mNeedCloseDialog:");
        sb.append(this.s);
        sb.append(" mCloseReason:");
        sb.append(this.A);
        sb.append(" activity:");
        sb.append(this);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        if (this.s && TextUtils.equals(this.A, "user_click_multi_task")) {
            Intent intent = new Intent(this, (Class<?>) GoogleTstSysActivity.class);
            intent.setFlags(603979776);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            overridePendingTransition(0, 0);
        }
    }

    public final void LJIILIIL() {
        C452260Hhd c452260HhdLJI = ((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI();
        int i = c452260HhdLJI.LIZIZ;
        if (i == C452230Hha.LJJIJLIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[exitGoogleTstSysActivity]start GoogleTstSysActivity with FLAG_ACTIVITY_CLEAR_TOP:");
            sb.append(this);
            C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
            Intent intent = new Intent(this, (Class<?>) GoogleTstSysActivity.class);
            intent.setFlags(603979776);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            overridePendingTransition(0, 0);
            return;
        }
        if (i != C452230Hha.LJJIL) {
            return;
        }
        C0HZA.LJI("GoogleTstSysActivity", "[exitGoogleTstSysActivity]start GoogleTstSysActivity with FLAG_ACTIVITY_REORDER_TO_FRONT");
        if (c452260HhdLJI.LIZ == 8) {
            if (TextUtils.equals(this.A, "user_click_sys_dialog_agree")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.r, 4).setVisibility(4);
                this.h.LJFF();
            } else if (!TextUtils.equals(this.A, "user_click_app_dialog_agree") && !TextUtils.equals(this.A, "user_click_app_dialog_reject")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.q);
                AbstractC452850Hia abstractC452850Hia = this.h;
                C452880Hid c452880Hid = abstractC452850Hia.f1596t;
                Bitmap bitmap = c452880Hid.LIZ;
                int i2 = c452880Hid.LJII;
                View viewLIZJ = abstractC452850Hia.LIZJ(this, bitmap);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                viewLIZJ.setPadding(viewLIZJ.getPaddingLeft(), viewLIZJ.getPaddingTop(), viewLIZJ.getPaddingRight(), viewLIZJ.getPaddingBottom() + i2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onDialogClose]mCloseReason:");
                sb2.append(this.A);
                C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZJ, marginLayoutParams);
                this.q.addView(viewLIZJ);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[exitGoogleTstSysActivity]startBackHelperActivity because mCloseReason is ");
                sb3.append(this.A);
                C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb3));
                this.h.LJFF();
                LJIILL();
                return;
            }
        }
        Intent intent2 = new Intent(this, (Class<?>) GoogleTstSysActivity.class);
        intent2.setFlags(537001984);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent2);
        overridePendingTransition(0, 0);
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        C0HZA.LJI("GoogleTstSysActivity", "[onResume]mIsFirstResume:" + this.f6997t + " mNeedCloseDialog:" + this.s + " sysDialogEnterAnimDuration:" + this.i.LJII + " activity:" + this);
        super.onResume();
        if (this.f6997t) {
            this.f6997t = false;
            try {
                if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
                    C0HZA.LIZIZ("GoogleTstSysActivity", "[showLastTopActivityView]");
                    if (((GoogleCustomSysDialogServiceImpl) this.j).LJIIL != null) {
                        TimonTransmit.android_view_View_post(this.q, new Runnable() { // from class: X.0HiC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, new Intent(this.a, (Class<?>) GoogleTopSysActivity.class));
                                this.a.overridePendingTransition(0, 0);
                            }
                        });
                        return;
                    }
                    throw new RuntimeException("lastTopActivityViewBitmap is null");
                }
                LJIIL();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleTstSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleTstSysActivity__onResume$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("GoogleTstSysActivity", "[onResume]exception:" + e.getLocalizedMessage());
                finish();
                LJII(false, "exception:" + e.getLocalizedMessage());
                return;
            }
        }
        if (this.s) {
            long j = this.i.LJIIIIZZ;
            C0HZA.LJI("GoogleTstSysActivity", "[onResume]sysDialogExitAnimDuration:" + this.i.LJIIIIZZ + " delayTime:" + j);
            TimonTransmit.android_view_View_postDelayed(this.q, new Runnable() { // from class: X.0Hi2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZIZ == C452230Hha.LJJIL) {
                        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 2) {
                            this.a.h.LJFF();
                        }
                        this.a.LJIILL();
                    } else {
                        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZIZ != C452230Hha.LJJIJLIJ) {
                            return;
                        }
                        C0HZA.LJI("GoogleTstSysActivity", "[onResume]finish by finish self");
                        this.a.h.LJFF();
                        this.a.finish();
                        InterfaceC452280Hhf interfaceC452280HhfLIZ = C452310Hhi.LIZ();
                        GoogleTstSysActivity googleTstSysActivity = this.a;
                        GoogleCustomSysDialogServiceImpl googleCustomSysDialogServiceImpl = (GoogleCustomSysDialogServiceImpl) interfaceC452280HhfLIZ;
                        googleCustomSysDialogServiceImpl.LJII(googleTstSysActivity.A, googleTstSysActivity.z);
                    }
                }
            }, j);
        }
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZIZ(String str) {
        C0HZA.LJI("GoogleTstSysActivity", "[onUserClickAgree]");
        if (TextUtils.equals(str, "user_click_tst_dialog_agree")) {
            C0HZA.LJI("GoogleTstSysActivity", "[onUserClickAgree]callback show success because user click tst dialog");
            LJII(true, "force_callback_show_success_for_user_exit");
        }
        LJI(str, true);
    }

    @Override // X.AbstractActivityC452480Hhz
    public final void LJIIJJI(InterfaceC452670HiI interfaceC452670HiI) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showCustomDialogView]:");
        sb.append(this);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        TimonTransmit.android_view_View_post(this.q, new RunnableC452520Hi3(this, this, interfaceC452670HiI));
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreate]activity:");
        sb.append(this);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        B = new WeakReference<>(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fe);
        this.q = (LinearLayout) findViewById(R.id.root_view);
        if (this.i.LJIIJ > 0.0f) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = this.i.LJIIJ;
            window.setAttributes(attributes);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onCreate]set dimAmount:");
            sb2.append(this.i.LJIIJ);
            C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb2));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.AbstractActivityC452480Hhz, com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public final void LJI(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDialogClose]reason:");
        sb.append(str);
        sb.append(" mHasFinished:");
        sb.append(this.p);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        if (TextUtils.equals(str, "user_click_home") || TextUtils.equals(str, "user_click_multi_task")) {
            this.h.LJFF();
        }
        if (!this.p && !TextUtils.equals(str, "sys_callback_directly")) {
            this.p = true;
            this.s = true;
            this.z = z;
            this.A = str;
            if (TextUtils.equals(str, "user_click_home")) {
                this.h.LJFF();
                if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZIZ == C452230Hha.LJJIJLIJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onDialogClose]start GoogleTstSysActivity with FLAG_ACTIVITY_REORDER_TO_FRONT:");
                    sb2.append(this);
                    C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb2));
                    Intent intent = new Intent(this, (Class<?>) GoogleTstSysActivity.class);
                    intent.setFlags(603979776);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
                    overridePendingTransition(0, 0);
                    return;
                }
                if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZIZ != C452230Hha.LJJIL) {
                    return;
                }
                C0HZA.LJI("GoogleTstSysActivity", "[onDialogClose]start GoogleTstSysActivity with startBackHelperActivity");
                LJIILL();
                return;
            }
            if (TextUtils.equals(str, "user_click_multi_task")) {
                this.h.LJFF();
                return;
            }
            if (!TextUtils.equals(str, "user_click_sys_dialog_agree") && !TextUtils.equals(str, "user_click_toast_dialog")) {
                LJIILIIL();
            } else {
                if (this.i.LJJIII) {
                    this.w = System.currentTimeMillis();
                    C440770HAa.LIZJ().LIZ(this.y);
                    C440770HAa.LIZJ().a.sendEmptyMessage(this.x);
                    return;
                }
                LJIILIIL();
            }
        }
    }
}
