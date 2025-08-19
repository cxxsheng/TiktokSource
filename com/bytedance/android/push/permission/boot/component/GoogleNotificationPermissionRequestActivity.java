package com.bytedance.android.push.permission.boot.component;

import X.AbstractC452850Hia;
import X.C0HZA;
import X.C440770HAa;
import X.C452230Hha;
import X.C452260Hhd;
import X.C452310Hhi;
import X.InterfaceC452280Hhf;
import X.RunnableC452450Hhw;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class GoogleNotificationPermissionRequestActivity extends Activity {

    /* renamed from: m, reason: collision with root package name */
    public static final List<String> f6996m = Arrays.asList("user_click_app_dialog_agree", "user_click_tst_dialog_agree", "user_click_sys_dialog_agree");
    public boolean a = true;
    public boolean b = true;
    public volatile long c;
    public long d;
    public boolean e;
    public boolean f;
    public int g;
    public AbstractC452850Hia h;
    public C452230Hha i;
    public InterfaceC452280Hhf j;
    public boolean k;
    public int l;

    public String LJ() {
        return "GoogleNotificationPermissionRequestActivity";
    }

    public String LJFF() {
        return "GoogleNotificationPermissionRequestActivity";
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        C0HZA.LJI("GoogleNotificationPermissionRequestActivity", "[onBackPressed]intercept onBackPressed");
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPause]mHasInvokeRequestPermission:");
        sb.append(this.k);
        sb.append(" mLastOnPauseTimeStamp:");
        sb.append(this.c);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        LJIIIZ();
    }

    @Override // android.app.Activity
    public void onStop() {
        this.c = 0L;
        this.d = 0L;
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GoogleNotificationPermissionRequestActivity", "com_bytedance_android_push_permission_boot_component_GoogleNotificationPermissionRequestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJIIIZ() {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPause]mHasInvokeRequestPermission:");
        sb.append(this.k);
        sb.append(" mLastOnPauseTimeStamp:");
        sb.append(this.c);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        if (this.k) {
            if (this.c == 0) {
                if (((GoogleCustomSysDialogServiceImpl) this.j).LJIILIIL == 2) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onPause]show dialog success,sysDialogEnterAnimDuration:");
                    sb2.append(this.i.LJII);
                    C0HZA.LJI(strLJ2, StringBuilderCache.release(sb2));
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GoogleNotificationPermissionRequestActivity_topActivityOnPause");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0HiE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0HZA.LJI(this.a.LJ(), "[onPause]callback show success");
                            this.a.LJII(true, "success");
                        }
                    }, this.i.LJII);
                }
                C440770HAa.LIZJ().LJ(new RunnableC452450Hhw(this), this.i.LJI);
            }
            this.c = System.currentTimeMillis();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onResume]mHasInvokeRequestPermission:");
        sb.append(this.k);
        sb.append(" mLastOnResumeTimeStamp:");
        sb.append(this.d);
        sb.append(" mLastOnPauseTimeStamp:");
        sb.append(this.c);
        sb.append(" activity:");
        sb.append(this);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        String strLJ2 = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onResume]mHasInvokeRequestPermission:");
        sb2.append(this.k);
        sb2.append(" mLastOnResumeTimeStamp:");
        sb2.append(this.d);
        C0HZA.LIZIZ(strLJ2, StringBuilderCache.release(sb2));
        if (this.c > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            String strLJ3 = LJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[onResume]pauseToResumeTimeCost:");
            sb3.append(jCurrentTimeMillis);
            C0HZA.LIZIZ(strLJ3, StringBuilderCache.release(sb3));
            if (jCurrentTimeMillis >= this.i.LJI) {
                C0HZA.LIZIZ(LJ(), "[onResume]find user click");
                LJI("activity_on_resume", true);
            }
        }
        this.d = System.currentTimeMillis();
    }

    public final void LJIIIIZZ() {
        int i;
        int i2;
        C452260Hhd c452260HhdLJI = ((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI();
        if (c452260HhdLJI == null) {
            i = 61520;
        } else {
            i = 61521;
        }
        this.l = i;
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAndroid13NotificationPermission]invoke requestPermissions,request code:");
        sb.append(this.l);
        sb.append(" runningDialogAbilityConfig:");
        sb.append(c452260HhdLJI);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        try {
            this.k = true;
            List listLJIJ = ToolUtils.LJIJ((ActivityManager) getSystemService("activity"));
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[requestAndroid13NotificationPermission]runningTasks size:");
            sb2.append(listLJIJ.size());
            C0HZA.LIZIZ(strLJ2, StringBuilderCache.release(sb2));
            Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
            Iterator it = listLJIJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) it.next();
                ComponentName componentName = runningTaskInfo.topActivity;
                if (componentName != null && TextUtils.equals(componentName.getClassName(), topActivity.getClass().getName())) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        this.g = runningTaskInfo.taskId;
                    }
                }
            }
            PushCommonSupport.getInstance().getIPushCommonConfiguration().requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, this.l);
            if (c452260HhdLJI != null && (i2 = c452260HhdLJI.LIZ) != 8 && i2 != 4) {
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hhx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.c == 0) {
                            GoogleNotificationPermissionRequestActivity googleNotificationPermissionRequestActivity = this.a;
                            if ((((GoogleCustomSysDialogServiceImpl) googleNotificationPermissionRequestActivity.j).LJIILIIL & C452230Hha.LJJIJL) != 0) {
                                googleNotificationPermissionRequestActivity.LJII(true, "sys_dialog_show_timeout");
                            } else {
                                googleNotificationPermissionRequestActivity.finish();
                                this.a.LJII(false, "sys_dialog_show_timeout");
                            }
                        }
                    }
                }, 2000L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GoogleNotificationPermissionRequestActivity", "showOriginAndroid13GoogleDialog", "java/lang/Throwable", ProfileManager.VERSION);
            String strLJ3 = LJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[requestAndroid13NotificationPermission]exception:");
            sb3.append(th.getLocalizedMessage());
            C0HZA.LJ(strLJ3, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception:");
            sb4.append(th.getLocalizedMessage());
            LJII(false, StringBuilderCache.release(sb4));
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleNotificationPermissionRequestActivity", "INVOKESPECIAL_com_bytedance_android_push_permission_boot_component_GoogleNotificationPermissionRequestActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        InterfaceC452280Hhf interfaceC452280HhfLIZ = C452310Hhi.LIZ();
        this.j = interfaceC452280HhfLIZ;
        this.i = ((GoogleCustomSysDialogServiceImpl) interfaceC452280HhfLIZ).LJ(this);
        this.h = ((GoogleCustomSysDialogServiceImpl) this.j).LIZLLL();
        Intent intent = getIntent();
        this.a = intent.getBooleanExtra("auto_finish_after_show_failed", true);
        this.b = intent.getBooleanExtra("auto_show_google_dialog", true);
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreate]mAutoFinishAfterShowFailed:");
        sb.append(this.a);
        sb.append(" mAutoShowGoogleDialog:");
        sb.append(this.b);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        if (this.b) {
            LJIIIIZZ();
        }
    }

    public void LJI(String str, boolean z) {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUserCloseDialog]closeSource:");
        sb.append(str);
        sb.append(" mHasFinished:");
        sb.append(this.e);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        if (!this.e) {
            this.e = true;
            finish();
            ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJII(str, z);
        }
    }

    public void LJII(boolean z, String str) {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onShowResult]result:");
        sb.append(z);
        sb.append(" msg:");
        sb.append(str);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        if (!this.f) {
            this.f = true;
            if (this.a && !z) {
                finish();
            }
            GoogleCustomSysDialogServiceImpl googleCustomSysDialogServiceImpl = (GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ();
            googleCustomSysDialogServiceImpl.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onShowResult]showResult:");
            sb2.append(z);
            sb2.append(" msg:");
            sb2.append(str);
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
            googleCustomSysDialogServiceImpl.LJIIIIZZ = z;
            final AbstractC452850Hia abstractC452850Hia = googleCustomSysDialogServiceImpl.LJI;
            if (abstractC452850Hia != null) {
                String strLJIIIZ = abstractC452850Hia.LJIIIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[onOriginDialogShowResult]result:");
                sb3.append(z);
                sb3.append(" msg:");
                sb3.append(str);
                C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb3));
                if (z) {
                    if (abstractC452850Hia.r != null && abstractC452850Hia.s != null) {
                        final ImageView imageView = (ImageView) ((HashMap) abstractC452850Hia.a).get(5);
                        final ImageView imageView2 = (ImageView) ((HashMap) abstractC452850Hia.a).get(6);
                        if (imageView != null && imageView2 != null) {
                            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0HiB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0HZA.LIZIZ(abstractC452850Hia.LJIIIZ(), "[onOriginDialogShowResult]update agreeButtonLeftImageView to mAgreeButtonLeftWithRadiusBitmap");
                                    imageView.setImageBitmap(abstractC452850Hia.r);
                                    C0HZA.LIZIZ(abstractC452850Hia.LJIIIZ(), "[onOriginDialogShowResult]update agreeButtonRightImageView to mAgreeButtonRightWithRadiusBitmap");
                                    imageView2.setImageBitmap(abstractC452850Hia.s);
                                }
                            });
                        }
                    }
                    if (((ArrayList) abstractC452850Hia.c).size() > 0 && ((ArrayList) abstractC452850Hia.d).size() == 0) {
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                        Iterator it = ((ArrayList) abstractC452850Hia.c).iterator();
                        while (it.hasNext()) {
                            final ImageView imageView3 = (ImageView) it.next();
                            TimonTransmit.android_view_View_post(imageView3, new Runnable() { // from class: X.04WY
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    imageView3.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    imageView3.setVisibility(4);
                                }
                            });
                        }
                    }
                }
            }
            IOriginSysDialog iOriginSysDialog = googleCustomSysDialogServiceImpl.LJ;
            if (iOriginSysDialog != null) {
                iOriginSysDialog.onRequestResult(z, str);
            }
            if (!z) {
                googleCustomSysDialogServiceImpl.LJIIJJI();
            }
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onActivityResult]requestCode:");
        sb.append(i);
        sb.append(" resultCode:");
        sb.append(i2);
        C0HZA.LIZIZ(strLJ, StringBuilderCache.release(sb));
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0121  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r17, java.lang.String[] r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
