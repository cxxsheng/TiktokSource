package com.ss.android.ugc.aweme.legoImp.inflate;

import X.AbstractC20290914Ky;
import X.C0WE8;
import X.C20290814Kx;
import Y.ARunnableS376S0100000_40;
import Y.ARunnableS90S0300000_40;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LegoInflateLockAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes36.dex */
public abstract class BaseX2CParallelInflate extends X2CBaseInflate {
    public final C20290814Kx mGroup = new C20290814Kx();

    public int additionalCacheCount() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$inflate$0() {
        this.mGroup.doWork();
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public boolean threadSafe() {
        return isUseParallelInflate();
    }

    private boolean isMainThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public Class<? extends Activity> activity() {
        return MainPageServiceImpl.LIZJ().getMainActivityClass();
    }

    public boolean isMainWork() {
        if ((LegoInflateLockAB.LIZ() & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean isUseParallelInflate() {
        if ((LegoInflateLockAB.LIZ() & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public void recycleView() {
        super.recycleView();
        C20290814Kx c20290814Kx = this.mGroup;
        c20290814Kx.LJI.clear();
        c20290814Kx.LJFF.clear();
    }

    public int workThreadNum() {
        return (LegoInflateLockAB.LIZ() & 48) >> 4;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public void clearCache() {
        if (isUseParallelInflate()) {
            C20290814Kx c20290814Kx = this.mGroup;
            c20290814Kx.LJI.clear();
            c20290814Kx.LJFF.clear();
            return;
        }
        super.clearCache();
    }

    public void doWork(boolean z) {
        C20290814Kx c20290814Kx = this.mGroup;
        c20290814Kx.doWork();
        if (z) {
            c20290814Kx.LIZIZ();
        }
    }

    public View getParallelResult(int i) {
        return (View) this.mGroup.LJ(Integer.valueOf(i), true);
    }

    public void buildAdditionalCacheWorker(Activity activity) {
        int iAdditionalCacheCount = additionalCacheCount();
        if (iAdditionalCacheCount > 0) {
            synchronized (this) {
                int[] iArrLayoutResId = layoutResId();
                int i = 0;
                do {
                    for (int i2 : iArrLayoutResId) {
                        this.mGroup.LIZLLL(Integer.valueOf(i2), new C0WE8(this, activity, i2));
                    }
                    i++;
                } while (i < iAdditionalCacheCount);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public boolean hasView(int i) {
        C20290814Kx c20290814Kx = this.mGroup;
        ConcurrentLinkedQueue<AbstractC20290914Ky<?>> concurrentLinkedQueue = c20290814Kx.LJFF.get(Integer.valueOf(i));
        if (concurrentLinkedQueue != null) {
            Iterator<AbstractC20290914Ky<?>> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                if (it.next().LIZLLL != 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean buildWorker(Activity activity) {
        synchronized (this) {
            if (this.mGroup.LJI.size() > 0 || this.mGroup.LIZ.get() > 0) {
                return false;
            }
            int[] iArrLayoutResId = layoutResId();
            for (int i = 0; i < cacheCount(); i++) {
                for (int i2 : iArrLayoutResId) {
                    this.mGroup.LIZLLL(Integer.valueOf(i2), new C0WE8(this, activity, i2));
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$1(Context context, Activity activity) {
        inflate(context, activity);
    }

    public View createView(Activity activity, int i) {
        try {
            return onCallAndInflate(activity, i, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.bas213", "cv", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public View getView(Context context, int i) {
        View parallelResult;
        if (isUseParallelInflate() && isX2CAsyncInflateOpen() && (parallelResult = getParallelResult(i)) != null) {
            return parallelResult;
        }
        return super.getView(context, i);
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public void inflate(Context context, Activity activity) {
        System.currentTimeMillis();
        if (isUseParallelInflate()) {
            if (activity != null && isX2CAsyncInflateOpen()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildWorker, activity = ");
                sb.append(activity);
                CrashlyticsWrapper.log(6, "VHPreLoader", StringBuilderCache.release(sb));
                boolean zBuildWorker = buildWorker(activity);
                if (zBuildWorker) {
                    for (int i = 0; i < workThreadNum(); i++) {
                        LegoExecutor.INSTANCE.workExecutor(false).execute(new ARunnableS376S0100000_40(this, 4));
                    }
                }
                if (!isMainThread() || isMainWork()) {
                    this.mGroup.doWork();
                    if (zBuildWorker) {
                        addRecycleTask(activity);
                    }
                } else if (zBuildWorker) {
                    LegoExecutor.INSTANCE.getUIResource().post(new ARunnableS90S0300000_40(this, context, activity, 0));
                    addRecycleTask(activity);
                }
            }
        } else {
            super.inflate(context, activity);
        }
        System.currentTimeMillis();
    }
}
