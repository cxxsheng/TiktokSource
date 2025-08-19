package com.ss.android.ugc.aweme.lancet.view;

import X.C01K0;
import X.C997103oM;
import android.content.Context;
import android.view.View;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.random.Random;

/* loaded from: classes21.dex */
public class ViewPreloadMonitor {
    public Context appContext;
    public final View.OnAttachStateChangeListener monitorListener = new View.OnAttachStateChangeListener() { // from class: com.ss.android.ugc.aweme.lancet.view.ViewPreloadMonitor.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Object tag = view.getTag(R.id._4qd_res_0x7f0ac73d);
            if (tag != null) {
                ViewPreloadMonitor.this.use(((Integer) tag).intValue(), view);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    public final long start = C997103oM.LIZ.LJIIIIZZ;
    public final ConcurrentHashMap<ViewKey, CreateInfo> createMap = new ConcurrentHashMap<>();
    public final AtomicLong lastCheckTime = new AtomicLong(0);
    public final long mainTid = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId();

    public static class Inner {
        public static final ViewPreloadMonitor instance = new ViewPreloadMonitor();
    }

    public static class CreateInfo implements Cloneable {
        public static final Pools.SynchronizedPool<CreateInfo> pool = new Pools.SynchronizedPool<>(50);
        public String extraInfo;
        public boolean isMainThread = true;
        public ViewKey key;
        public boolean markUnused;
        public long start;
        public long useTime;

        public boolean isMarkUnused() {
            return this.markUnused;
        }

        public synchronized long getDuration() {
            return this.useTime - this.start;
        }

        public synchronized void recycle() {
            this.key = null;
            this.extraInfo = null;
            this.start = 0L;
            this.useTime = 0L;
            this.markUnused = false;
            this.isMainThread = true;
            pool.release(this);
        }

        public synchronized boolean isRemoved(long j) {
            boolean z;
            if (j - this.start <= 7200000) {
                z = false;
            } else {
                z = true;
            }
            return z;
        }

        public synchronized boolean markUnused(long j) {
            if (!this.markUnused && j - this.start > 30000) {
                this.markUnused = true;
                return true;
            }
            return false;
        }

        public synchronized void use(long j) {
            if (this.start == 0) {
                this.start = j;
                this.useTime = j;
                this.isMainThread = true;
                return;
            }
            this.useTime = j;
        }

        public CreateInfo(ViewKey viewKey, String str) {
            init(viewKey, str);
        }

        public synchronized void create(long j, boolean z) {
            this.start = j;
            this.isMainThread = z;
        }

        public synchronized void init(ViewKey viewKey, String str) {
            this.key = viewKey;
            this.extraInfo = str;
        }

        public static CreateInfo create(ViewKey viewKey, String str) {
            CreateInfo createInfoAcquire = pool.acquire();
            if (createInfoAcquire == null) {
                return new CreateInfo(viewKey, str);
            }
            createInfoAcquire.init(viewKey, str);
            return createInfoAcquire;
        }
    }

    public static ViewPreloadMonitor get() {
        return Inner.instance;
    }

    public static class ViewKey {
        public static final Pools.SynchronizedPool<ViewKey> sSimplePool = new Pools.SynchronizedPool<>(100);
        public int hash;
        public int id;

        public void release() {
            sSimplePool.release(this);
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.hash), Integer.valueOf(this.id));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ViewKey{hash=");
            sb.append(Integer.toHexString(this.hash));
            sb.append(", id=");
            sb.append(Integer.toHexString(this.id));
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ViewKey viewKey = (ViewKey) obj;
            if (this.hash == viewKey.hash && this.id == viewKey.id) {
                return true;
            }
            return false;
        }

        public static ViewKey obtain(int i, int i2) {
            ViewKey viewKeyAcquire = sSimplePool.acquire();
            if (viewKeyAcquire == null) {
                viewKeyAcquire = new ViewKey();
            }
            viewKeyAcquire.hash = i;
            viewKeyAcquire.id = i2;
            return viewKeyAcquire;
        }
    }

    private long getNow() {
        return getNow(System.currentTimeMillis());
    }

    public boolean isMainThread() {
        if (ThreadMethodProxy.currentThread().getId() == this.mainTid) {
            return true;
        }
        return false;
    }

    public void checkUnused() {
        long now = getNow(System.currentTimeMillis());
        for (Map.Entry<ViewKey, CreateInfo> entry : this.createMap.entrySet()) {
            if (entry != null) {
                CreateInfo value = entry.getValue();
                ViewKey viewKey = value.key;
                if (viewKey != null && value.markUnused(now)) {
                    ViewInflateLancet.report("unused", viewKey.id, value.getDuration(), null, false);
                } else if (value.isRemoved(now) && viewKey != null && this.createMap.remove(viewKey, value)) {
                    value.recycle();
                }
            }
        }
    }

    private String getExtraInfo(int i) {
        return null;
    }

    private long getNow(long j) {
        return j - this.start;
    }

    private void log(String str) {
        System.currentTimeMillis();
    }

    private String getAction(CreateInfo createInfo) {
        if (createInfo.isMarkUnused()) {
            return "fused";
        }
        if (createInfo.isMainThread) {
            return "nopre";
        }
        return "pre";
    }

    public void use(int i, View view) {
        if (view == null) {
            return;
        }
        if (this.appContext == null) {
            this.appContext = view.getContext().getApplicationContext();
        }
        int iHashCode = view.hashCode();
        String extraInfo = getExtraInfo(i);
        long now = getNow();
        CreateInfo createInfo = getCreateInfo(i, iHashCode, extraInfo);
        createInfo.use(now);
        report(createInfo, view.getContext());
    }

    private void report(CreateInfo createInfo, Context context) {
        ViewKey viewKey = createInfo.key;
        if (viewKey != null && this.createMap.remove(viewKey, createInfo)) {
            ViewInflateLancet.report(getAction(createInfo), viewKey.id, createInfo.getDuration(), context, false);
            createInfo.recycle();
            long now = getNow(System.currentTimeMillis());
            if (now - this.lastCheckTime.get() > 5000) {
                this.lastCheckTime.set(now);
                LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.0jeG
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.checkUnused();
                    }
                });
            }
        }
    }

    public void create(int i, View view) {
        if (view != null && C01K0.LIZ().LIZ() && C01K0.LIZ().LIZJ() && Random.Default.nextFloat() < C01K0.LIZ().LJ()) {
            if (this.appContext == null) {
                this.appContext = view.getContext().getApplicationContext();
            }
            if (view.isAttachedToWindow()) {
                use(i, view);
                return;
            }
            int iHashCode = view.hashCode();
            view.setTag(R.id._4qd_res_0x7f0ac73d, Integer.valueOf(i));
            view.addOnAttachStateChangeListener(this.monitorListener);
            createInner(i, iHashCode, getExtraInfo(i));
        }
    }

    private void createInner(int i, int i2, String str) {
        getCreateInfo(i, i2, str).create(getNow(), isMainThread());
    }

    private CreateInfo getCreateInfo(int i, int i2, String str) {
        ViewKey viewKeyObtain = ViewKey.obtain(i2, i);
        CreateInfo createInfo = this.createMap.get(viewKeyObtain);
        if (createInfo == null) {
            CreateInfo createInfoCreate = CreateInfo.create(viewKeyObtain, str);
            CreateInfo createInfoPutIfAbsent = this.createMap.putIfAbsent(viewKeyObtain, createInfoCreate);
            if (createInfoPutIfAbsent != null) {
                viewKeyObtain.release();
                return createInfoPutIfAbsent;
            }
            return createInfoCreate;
        }
        viewKeyObtain.release();
        return createInfo;
    }
}
