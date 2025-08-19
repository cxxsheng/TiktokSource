package com.ss.android.ugc.aweme.lancet;

import X.C02EY;
import X.C1268490j0O;
import X.C1289590jYQ;
import X.C1ECT;
import X.C1ECV;
import X.C974000bLP;
import Y.AConsumerS185S0000000_27;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptConfig;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lancet.pad.PadBoostSetting;
import com.ss.android.ugc.aweme.legoImp.task.MemOptTask;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes46.dex */
public class JatoBoostLancet {
    public static List<String> ignoreActionList;
    public static ConcurrentHashMap<String, Long> lastJatoTime;
    public static ViewPager.SimpleOnPageChangeListener pagerJatoListener;
    public static RecyclerView.OnScrollListener recyclerViewJatoScrollListener;
    public static Thread sMainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());

    public static void releaseBoost() {
        C1268490j0O.LIZ.getClass();
        Origin.callVoid();
    }

    public void notifyPagerAdapterDataSetChanged() {
        if (isEnable("notifyPagerAdapterDataSetChanged")) {
            PlayerJatoHelper.onViewPagerSetAdapter("notifyDataSetChanged");
        }
        Origin.callVoid();
    }

    static {
        ArrayList arrayList = new ArrayList();
        ignoreActionList = arrayList;
        arrayList.add("android.intent.action.BATTERY_CHANGED");
        ignoreActionList.add("android.net.wifi.RSSI_CHANGED");
        pagerJatoListener = new ViewPager.SimpleOnPageChangeListener() { // from class: com.ss.android.ugc.aweme.lancet.JatoBoostLancet.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                if (i == 1) {
                    PlayerJatoHelper.onViewPagerScroll();
                }
            }
        };
        recyclerViewJatoScrollListener = new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.lancet.JatoBoostLancet.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 1) {
                    PlayerJatoHelper.onViewScroll();
                }
            }
        };
        lastJatoTime = new ConcurrentHashMap<>();
    }

    public static void monitorFps() {
        if (sMainThread != ThreadMethodProxy.currentThread()) {
            return;
        }
        int i = C1289590jYQ.LIZIZ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity topResumeActivity = appMonitor.getTopResumeActivity();
        if (topResumeActivity != null) {
            if (!C1289590jYQ.LJIJ) {
                appMonitor.getActivityResumedOb().subscribe(new AConsumerS185S0000000_27(8));
                C1289590jYQ.LJIJ = true;
            }
            if (!C1289590jYQ.LJIIZILJ) {
                C1289590jYQ.LJIIZILJ = true;
                C1289590jYQ.LJIILJJIL = null;
                C1289590jYQ.LJIILL = topResumeActivity.getClass().getSimpleName();
                FpsMonitorFactory.LIZ("activity_switch").setMonitorListener(C1289590jYQ.LJIJI).LJIIIIZZ(5000L);
            }
        }
    }

    public static void load(String str) {
        Origin.callVoid();
        checkIfLoadTTMPlayer(str);
    }

    public static void tryGpuBoost(long j) {
        PadBoostSetting.INSTANCE.getConfig().getGpuFactor();
        Origin.callVoid();
    }

    public static void checkIfLoadTTMPlayer(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("ttmplayer")) {
            PlayerJatoHelper.onTTMPlayerLoaded();
        }
    }

    public static void tryGpuBoostXL(long j) {
        C1268490j0O.LIZ.getClass();
        PadBoostSetting.INSTANCE.getConfig().getGpuFactor();
        Origin.callVoid();
    }

    public boolean dispatchScrollViewTouchEvent(MotionEvent motionEvent) {
        if (isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void serviceAttachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        Origin.callVoid();
    }

    public void startActivityForApplication(Intent intent) {
        monitorFps();
        PlayerJatoHelper.onStartActivity();
        Origin.callVoid();
    }

    public static void loadLibrary(String str) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        try {
            C974000bLP.LIZIZ(str);
            Origin.callVoid();
            C974000bLP.LIZ(str, true);
            checkIfLoadTTMPlayer(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.jat9", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            C974000bLP.LIZ(str, false);
            throw th;
        }
    }

    public void setHandyViewPagerAdapter(PagerAdapter pagerAdapter) {
        PhotosFpsOptConfig photosFpsOptConfig = PhotosFpsOptAB.LIZ;
        if (PhotosFpsOptAB.LIZJ) {
            HandyViewPager handyViewPager = (HandyViewPager) This.get();
            if (handyViewPager != null) {
                handyViewPager.LJJII(pagerJatoListener);
                handyViewPager.LJII(pagerJatoListener);
            }
            if (isEnable("setHandyViewPagerAdapter")) {
                PlayerJatoHelper.onViewPagerSetAdapter("setAdapter");
            }
        }
        Origin.callVoid();
    }

    public void setRecyclerViewAdapter(RecyclerView.Adapter adapter) {
        RecyclerView recyclerView = (RecyclerView) This.get();
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(recyclerViewJatoScrollListener);
            recyclerView.addOnScrollListener(recyclerViewJatoScrollListener);
        }
        if (isEnable("setRecyclerViewAdapter")) {
            PlayerJatoHelper.onRecyclerViewSetAdapter("setAdapter");
        }
        Origin.callVoid();
    }

    public void setViewPagerAdapter(PagerAdapter pagerAdapter) {
        ViewPager viewPager = (ViewPager) This.get();
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener(pagerJatoListener);
            viewPager.addOnPageChangeListener(pagerJatoListener);
        }
        if (isEnable("setViewPagerAdapter")) {
            PlayerJatoHelper.onViewPagerSetAdapter("setAdapter");
        }
        Origin.callVoid();
    }

    public static boolean isEnable(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (lastJatoTime.containsKey(str)) {
            if (SystemClock.elapsedRealtime() - lastJatoTime.get(str).longValue() <= C02EY.LIZ.getValue().longValue()) {
                return false;
            }
            lastJatoTime.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            return true;
        }
        lastJatoTime.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        return true;
    }

    public static void tryCpuBoost(long j) {
        C1ECV c1ecv;
        long cpuFactor = (long) (j * PadBoostSetting.INSTANCE.getConfig().getCpuFactor());
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 256) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, (int) cpuFactor);
        }
        Origin.callVoid();
    }

    public static void tryCpuBoostXL(long j) {
        C1ECV c1ecv;
        C1268490j0O.LIZ.getClass();
        long cpuFactor = (long) (j * PadBoostSetting.INSTANCE.getConfig().getCpuFactor());
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 256) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, (int) cpuFactor);
        }
        C1ECT c1ect = (C1ECT) ABManager.getInstance().getValueSafely(true, "douyin_qualcom_native_perflock_extend_ab", 31744, C1ECT.class, null);
        if (c1ect != null && c1ect.LIZ && c1ect.LIZLLL) {
            MemOptTask.LIZLLL((int) cpuFactor, null);
        }
        Origin.callVoid();
    }

    public void startActivityForApplication(Intent intent, Bundle bundle) {
        monitorFps();
        PlayerJatoHelper.onStartActivity();
        Origin.callVoid();
    }

    public void onBroadcastReceiverReceive(Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !ignoreActionList.contains(intent.getAction()) && isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        Origin.callVoid();
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        monitorFps();
        if (FixActivityJatoErrExp.isEnable()) {
            PlayerJatoHelper.onStartActivity();
        }
        Origin.callVoid();
    }
}
