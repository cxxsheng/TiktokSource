package com.bytedance.android.push.permission.boot.component;

import X.AbstractC452850Hia;
import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C452230Hha;
import X.C452310Hhi;
import X.InterfaceC452280Hhf;
import X.InterfaceC452910Hig;
import X.RunnableC452590HiA;
import Y.ARunnableS346S0100000_10;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class GoogleTopSysActivity extends Activity implements InterfaceC452910Hig {
    public static WeakReference<GoogleTopSysActivity> h;
    public C452230Hha a;
    public boolean b = true;
    public final GoogleTopSysActivity c = this;
    public LinearLayout d;
    public boolean e;
    public InterfaceC452280Hhf f;
    public AbstractC452850Hia g;

    @Override // X.InterfaceC452910Hig
    public final void LIZ() {
        C0HZA.LJI("GoogleTopSysActivity", "[onUserClickDialog]do nothing");
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZJ() {
        C0HZA.LJI("GoogleTopSysActivity", "[onUserClickHostView]");
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        LJFF("user_click_back", false);
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZLLL() {
        C0HZA.LJI("GoogleTopSysActivity", "[onUserClickReject]");
        LJFF("user_click_reject", false);
    }

    @Override // android.app.Activity
    public final void finish() {
        C0HZA.LJI("GoogleTopSysActivity", "[finish]");
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GoogleTopSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleTopSysActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GoogleTopSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleTopSysActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPause]isFirstShow:");
        sb.append(this.b);
        C0HZA.LJI("GoogleTopSysActivity", StringBuilderCache.release(sb));
        if (this.b) {
            Intent intent = new Intent(this, (Class<?>) GoogleTopSysActivity.class);
            intent.addFlags(131072);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            overridePendingTransition(0, 0);
            this.b = false;
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
            GoogleTstSysActivity.LJIILJJIL().LJIIIZ();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.e) {
            this.e = false;
            if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
                GoogleTstSysActivity googleTstSysActivityLJIILJJIL = GoogleTstSysActivity.LJIILJJIL();
                googleTstSysActivityLJIILJJIL.getClass();
                if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
                    TimonTransmit.android_view_View_post(googleTstSysActivityLJIILJJIL.q, new RunnableC452590HiA(googleTstSysActivityLJIILJJIL));
                }
            }
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
            GoogleTstSysActivity.LJIILJJIL().LJIIIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x011e  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.component.GoogleTopSysActivity.onDestroy():void");
    }

    @Override // X.InterfaceC452910Hig
    public final void LIZIZ(String str) {
        C0HZA.LJI("GoogleTopSysActivity", "[onUserClickAgree]");
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C0HZA.LJI("GoogleTopSysActivity", "[onNewIntent]");
        AbstractC452850Hia abstractC452850HiaLIZLLL = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LIZLLL();
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 4) {
            Iterator it = ((ArrayList) abstractC452850HiaLIZLLL.b).iterator();
            while (it.hasNext()) {
                ((ImageView) it.next()).setVisibility(0);
            }
        }
        this.e = true;
    }

    public static void LJ(GoogleTopSysActivity googleTopSysActivity) {
        GoogleBottomSysActivity googleBottomSysActivity;
        googleTopSysActivity.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showOriginAndroid13GoogleDialogFromBottomActivity]dialogMode:");
        sb.append(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ);
        C0HZA.LJI("GoogleTopSysActivity", StringBuilderCache.release(sb));
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 4) {
            WeakReference<GoogleBottomSysActivity> weakReference = GoogleBottomSysActivity.p;
            if (weakReference != null) {
                googleBottomSysActivity = weakReference.get();
            } else {
                googleBottomSysActivity = null;
            }
            googleBottomSysActivity.LJIIIIZZ();
            return;
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ != 8) {
            return;
        }
        GoogleTstSysActivity.LJIILJJIL().LJIIIIZZ();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleTopSysActivity", "INVOKESPECIAL_com_bytedance_android_push_permission_boot_component_GoogleTopSysActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C0HZA.LJI("GoogleTopSysActivity", "[onCreate]");
        h = new WeakReference<>(this);
        InterfaceC452280Hhf interfaceC452280HhfLIZ = C452310Hhi.LIZ();
        this.f = interfaceC452280HhfLIZ;
        this.g = ((GoogleCustomSysDialogServiceImpl) interfaceC452280HhfLIZ).LIZLLL();
        this.a = ((GoogleCustomSysDialogServiceImpl) this.f).LJ(this);
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 4) {
            this.g.LJIILIIL(this, ((GoogleCustomSysDialogServiceImpl) this.f).LIZLLL, this.c);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GoogleTopSysActivity_onCreate");
            transmitHandler.post(new ARunnableS346S0100000_10(this, 23));
            return;
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ != 8) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fe);
        if (this.a.LJIIJ > 0.0f) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = this.a.LJIIJ;
            window.setAttributes(attributes);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onCreate]set dimAmount:");
            sb.append(this.a.LJIIJ);
            C0HZA.LJI("GoogleTopSysActivity", StringBuilderCache.release(sb));
        }
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.root_view);
        Bitmap bitmap = ((GoogleCustomSysDialogServiceImpl) this.f).LJIIL;
        if (bitmap != null) {
            ImageView imageView = new ImageView(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams(-2, -2));
            imageView.setImageBitmap(bitmap);
            this.d.addView(imageView);
            TimonTransmit.android_view_View_post(this.d, new ARunnableS346S0100000_10(this, 23));
            return;
        }
        throw new RuntimeException("lastTopActivityViewBitmap is null");
    }

    public final void LJFF(String str, boolean z) {
        Intent intent = new Intent(this, (Class<?>) GoogleBottomSysActivity.class);
        intent.setFlags(603979776);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        overridePendingTransition(0, 0);
        ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJII(str, false);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
