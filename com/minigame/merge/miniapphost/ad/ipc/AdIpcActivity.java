package com.minigame.merge.miniapphost.ad.ipc;

import X.ActivityC489520J1n;
import X.C0J9U;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C21556219Hp;
import X.C484670Iso;
import X.C491450J8y;
import X.C491500J9d;
import X.RunnableC493530JGy;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.BaseNavBarUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdIpcActivity extends Activity {
    public static final List<String> j;
    public String f;
    public String g;
    public RunnableC493530JGy i;
    public final Object a = new Object();
    public boolean b = false;
    public boolean c = true;
    public boolean d = false;
    public boolean e = false;
    public boolean h = false;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        LJ();
    }

    @Override // android.app.Activity
    public final void finishAndRemoveTask() {
        LJ();
        super.finishAndRemoveTask();
    }

    static {
        ArrayList arrayList = new ArrayList();
        j = arrayList;
        arrayList.add("ec_goods_detail");
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        BdpLogger.i("AdIpcActivity", "onBackPressed");
        LJ();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void LIZJ() {
        if (isFinishing()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishCurrentActivity mFromAppId:");
        sb.append(this.f);
        BdpLogger.i("AdIpcActivity", StringBuilderCache.release(sb));
        if (C491450J8y.LJ(this)) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BdpLogger.i("AdIpcActivity", "onDestroy");
        if (this.b) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 8192);
        }
        LJ();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        BdpLogger.i("AdIpcActivity", "onResume");
        C491450J8y.LJIIIIZZ(this);
        if (this.c) {
            this.c = false;
            return;
        }
        this.d = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 8192);
        this.b = true;
        LIZJ();
    }

    public final void LIZIZ() {
        try {
            requestWindowFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
            getWindow().setSoftInputMode(16);
            if (DevicesUtil.hasNotchInScreen(this)) {
                DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(getWindow());
            }
            BaseNavBarUtils.hideNavigation(this);
            C491450J8y.LJIIIIZZ(this);
        } catch (AndroidRuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.ip.adi", "conwi", "android/util/AndroidRuntimeException", ProfileManager.VERSION);
            BdpLogger.e("AdIpcActivity", e.getMessage());
        }
    }

    public final void LJ() {
        if (!TextUtils.isEmpty(this.f) && this.h) {
            if (this.e) {
                BdpLogger.i("AdIpcActivity", "tryShowMiniAppActivity mMovingMiniAppActivity || isFinishing()");
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showMiniAppActivityOnFront mFromAppId:");
                sb.append(this.f);
                BdpLogger.d("AdIpcActivity", StringBuilderCache.release(sb));
                this.e = C491450J8y.LJI(this, this.f);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("moveMiniAppActivityToFront mFromAppId:");
                sb2.append(this.f);
                BdpLogger.i("AdIpcActivity", StringBuilderCache.release(sb2));
                if (!this.e) {
                    C491450J8y.LIZ(this);
                }
            }
            this.f = null;
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        BdpLogger.i("AdIpcActivity", "onStop");
        RunnableC493530JGy runnableC493530JGy = this.i;
        if (runnableC493530JGy != null) {
            BdpPool.cancelRunnable(runnableC493530JGy);
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.min1.ad.ip.adi", "com_minigame_merge_miniapphost_ad_ipc_AdIpcActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.min1.ad.ip.adi", "com_minigame_merge_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void forceMeasureContentView(final View view) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0JGz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.b.getWindow());
                view.measure(View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight(), Integer.MIN_VALUE));
                synchronized (this.b.a) {
                    this.b.a.notifyAll();
                }
            }
        }, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:25|(3:84|29|(2:31|(8:33|(2:34|(2:36|(1:38)(1:93))(4:92|42|(3:45|(1:95)(1:96)|43)|94))|47|48|78|49|(2:51|(3:80|53|58))|59)))|41|48|78|49|(0)|59) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0166, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0167, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.mi.me.min1.ad.ip.adi", "buadcla", "java/lang/ClassNotFoundException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0181, code lost:
    
        if (r10 == false) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014a  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapphost.ad.ipc.AdIpcActivity.onCreate(android.os.Bundle):void");
    }

    /* renamed from: com.minigame.merge.miniapphost.ad.ipc.AdIpcActivity$3, reason: invalid class name */
    public class AnonymousClass3 implements IpcBaseCallback<String> {
        public final /* synthetic */ View LIZ;

        public AnonymousClass3(View view) {
            this.LIZ = view;
        }

        /* JADX WARN: Type inference failed for: r0v16, types: [X.0JGy, java.lang.Runnable] */
        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
        public void onResponse(int i, String str, String str2) {
            final BitmapDrawable bitmapDrawable;
            if (i == 100) {
                BdpLogger.i("AdIpcActivity", "getSnapshotIpcCallback");
                if (str2 == null) {
                    BdpLogger.e("AdIpcActivity", "no ssFilePath in callback");
                    return;
                }
                try {
                    if (this.LIZ.getHeight() == 0) {
                        synchronized (AdIpcActivity.this.a) {
                            AdIpcActivity.this.forceMeasureContentView(this.LIZ);
                            AdIpcActivity.this.a.wait();
                        }
                    }
                    int width = this.LIZ.getWidth();
                    int height = this.LIZ.getHeight();
                    Resources resources = AdIpcActivity.this.getResources();
                    Bitmap bitmapLIZLLL = C491500J9d.LIZLLL(str2, true);
                    if (bitmapLIZLLL == null) {
                        bitmapDrawable = null;
                    } else {
                        int width2 = bitmapLIZLLL.getWidth();
                        int height2 = bitmapLIZLLL.getHeight();
                        if (width <= 0 || width >= width2) {
                            width = width2;
                        }
                        if (height <= 0 || height >= height2) {
                            height = height2;
                        }
                        if (width != width2 || height != height2) {
                            bitmapLIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZLLL, 0, 0, width, height);
                        }
                        bitmapDrawable = new BitmapDrawable(resources, bitmapLIZLLL);
                    }
                    BdpLogger.i("AdIpcActivity", "生成快照视图");
                    AdIpcActivity adIpcActivity = AdIpcActivity.this;
                    ?? r0 = new Runnable() { // from class: X.0JGy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BdpLogger.i("AdIpcActivity", "设置页面快照");
                            this.b.LIZ.setBackground(bitmapDrawable);
                        }
                    };
                    adIpcActivity.i = r0;
                    C0J9U.LIZLLL(r0, true);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.ip.AdIpcActivity$3", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setSnapshotAsBackground ");
                    sb.append(e);
                    BdpLogger.i("AdIpcActivity", StringBuilderCache.release(sb));
                    return;
                }
            }
            if (i == 104) {
                BdpLogger.e("AdIpcActivity", "onConnectError");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipc fail, message=");
            sb2.append(str);
            BdpLogger.e("AdIpcActivity", StringBuilderCache.release(sb2));
        }
    }

    public static <T extends BaseAd> T LIZ(Class<T> cls, String str) {
        try {
            return cls.getConstructor(JSONObject.class).newInstance(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.ip.adi", "buadmod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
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

    public static void LIZLLL(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject json;
        if (baseAd != null && baseAd.isValid()) {
            Activity activityLIZJ = C21556219Hp.LIZJ(context);
            if (activityLIZJ != null) {
                context = activityLIZJ;
            }
            Intent intent = new Intent(context, (Class<?>) AdIpcActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            Activity activityLIZJ2 = C21556219Hp.LIZJ(context);
            if (activityLIZJ2 instanceof ActivityC489520J1n) {
                C484670Iso c484670Iso = ((ActivityC489520J1n) activityLIZJ2).e;
                String appId = c484670Iso.e.getAppId();
                String uniqueId = c484670Iso.getUniqueId();
                intent.putExtra("from_app_id", appId);
                intent.putExtra("from_unique_id", uniqueId);
            }
            intent.putExtra("key.action", 2);
            intent.putExtra("key.open.url", str);
            intent.putExtra("key.web.url", str2);
            intent.putExtra("key.micro.app.url", str3);
            intent.putExtra("key.quick.app.url", str4);
            intent.putExtra("key.ad.class.name", baseAd.getClass().getName());
            JSONObject adJsonObject = baseAd.getAdJsonObject();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            if (adJsonObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adJsonObject);
            }
            intent.putExtra("key.ad.model", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (baseAd.getDownloadEvent() != null && (json = baseAd.getDownloadEvent().toJson()) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
            }
            intent.putExtra("key.ad.event.model", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
