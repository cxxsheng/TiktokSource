package com.facebook.drawee.components;

import X.C198900iu;
import android.app.Activity;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.internal.Preconditions;
import com.facebook.drawee.components.DeferredReleaser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes32.dex */
public class DeferredReleaser {
    public static boolean opt;
    public static int releasedCount;
    public static DeferredReleaser sInstance;
    public static final boolean shouldCheck;
    public final Handler mUiHandler;
    public final Runnable releaseRunnable = new Runnable() { // from class: X.0z2w
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (!DeferredReleaser.opt) {
                DeferredReleaser.ensureOnUiThread();
            }
            Iterator<DeferredReleaser.Releasable> it = this.a.mPendingReleasables.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            this.a.mPendingReleasables.clear();
            if (DeferredReleaser.opt) {
                int i = DeferredReleaser.releasedCount - 1;
                DeferredReleaser.releasedCount = i;
                if (i < 0) {
                    DeferredReleaser.releasedCount = 0;
                }
            }
        }
    };
    public final Set<Releasable> mPendingReleasables = new HashSet();

    public interface Releasable {
        void release();
    }

    public static void ensureOnUiThread() {
        com_facebook_drawee_components_DeferredReleaser_com_ss_android_ugc_aweme_lancet_FrescoLancet_ensureOnUiThread();
    }

    public void scheduleDeferredRelease(Releasable releasable) {
        com_facebook_drawee_components_DeferredReleaser_com_ss_android_ugc_aweme_lancet_FrescoLancet_scheduleDeferredRelease(this, releasable);
    }

    static {
        boolean z;
        if (new Random().nextFloat() < 0.005f) {
            z = true;
        } else {
            z = false;
        }
        shouldCheck = z;
    }

    public static void com_facebook_drawee_components_DeferredReleaser__ensureOnUiThread$___twin___() {
        boolean z;
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
    }

    public static synchronized DeferredReleaser getInstance() {
        if (sInstance == null) {
            sInstance = new DeferredReleaser();
        }
        return sInstance;
    }

    public DeferredReleaser() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DeferredReleaser_<init>_mUiHandler");
        this.mUiHandler = transmitHandler;
    }

    public static void com_facebook_drawee_components_DeferredReleaser_com_ss_android_ugc_aweme_lancet_FrescoLancet_ensureOnUiThread() {
        Activity topActivity;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            com_facebook_drawee_components_DeferredReleaser__ensureOnUiThread$___twin___();
            return;
        }
        if (C198900iu.LIZ && (topActivity = ActivityStack.getTopActivity()) != null) {
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            if (ISearchService.Companion.LIZ(companion).LJLLJ(topActivity)) {
                return;
            }
        }
        com_facebook_drawee_components_DeferredReleaser__ensureOnUiThread$___twin___();
    }

    public void cancelDeferredRelease(Releasable releasable) {
        if (!opt || shouldCheck) {
            ensureOnUiThread();
        }
        this.mPendingReleasables.remove(releasable);
    }

    public void com_facebook_drawee_components_DeferredReleaser__scheduleDeferredRelease$___twin___(Releasable releasable) {
        if (!opt || shouldCheck) {
            ensureOnUiThread();
        }
        if (this.mPendingReleasables.add(releasable) && this.mPendingReleasables.size() == 1) {
            if (opt) {
                int i = releasedCount;
                if (i > 0) {
                    return;
                } else {
                    releasedCount = i + 1;
                }
            }
            this.mUiHandler.post(this.releaseRunnable);
        }
    }

    public static void com_facebook_drawee_components_DeferredReleaser_com_ss_android_ugc_aweme_lancet_FrescoLancet_scheduleDeferredRelease(DeferredReleaser deferredReleaser, Releasable releasable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            deferredReleaser.com_facebook_drawee_components_DeferredReleaser__scheduleDeferredRelease$___twin___(releasable);
            return;
        }
        if (C198900iu.LIZ && !FrescoLancet.replaceSet) {
            synchronized (deferredReleaser) {
                if (!FrescoLancet.replaceSet) {
                    FrescoLancet.replaceSet = true;
                    try {
                        FrescoLancet.mPendingReleasablesField.set(deferredReleaser, new CopyOnWriteArraySet());
                    } catch (IllegalAccessException e) {
                        ALog.e("FrescoLancet", "scheduleDeferredRelease init: ", e);
                    }
                }
            }
        }
        deferredReleaser.com_facebook_drawee_components_DeferredReleaser__scheduleDeferredRelease$___twin___(releasable);
    }
}
