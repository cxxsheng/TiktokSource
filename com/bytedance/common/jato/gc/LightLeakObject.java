package com.bytedance.common.jato.gc;

import android.app.Application;
import com.bytedance.common.jato.gc.RefPath;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes49.dex */
public class LightLeakObject {
    public static volatile LightLeakObject sInstance;
    public boolean enable;
    public Executor executor;
    public volatile boolean isRunning;
    public LeakCallback leakCallback;
    public int sizeDeep;
    public int fetchPathTimeout = 30000;
    public boolean fetchPathFork = true;
    public int maxCount = 10;
    public int maxDeep = 100;
    public boolean catchAll = true;
    public boolean useSelfImpl = true;
    public int leakThreshold = 60000;
    public int checkInterval = 120000;
    public final SecureRandom random = new SecureRandom();
    public WeakHashMap<Object, LeakInfo> leakMap = new WeakHashMap<>();
    public AtomicInteger requestId = new AtomicInteger(0);
    public long lastCheckTime = 0;
    public ActivityLeakCheck activityLeakCheck = null;
    public Application applcation = null;
    public WeakReference<GcWatcher> gcWatcher = null;

    public interface LeakCallback {
        void onLeak(Object obj, LeakInfo leakInfo, RefPath.RefPathData refPathData);
    }

    public interface LeakChecker {
        LeakResult isLeaked(Object obj, LeakInfo leakInfo);

        int sampleRate();
    }

    public enum LeakResult {
        LEAK,
        NEXT_CHECK,
        REMOVE_CHECK
    }

    public boolean isEnable() {
        return this.enable;
    }

    public static class Config {
        public Application applcation;
        public boolean enable;
        public Executor executor;
        public LeakCallback leakCallback;
        public int sizeDeep;
        public int fetchPathTimeout = 30000;
        public boolean fetchPathFork = true;
        public int checkInterval = 120000;
        public int leakThreshold = 60000;
        public int maxCount = 10;
        public int maxDeep = 100;
        public boolean catchAll = true;
        public boolean useSelfImpl = true;

        public void config() {
            LightLeakObject.getInstance().init(this);
        }

        public Config enableActivityFragmentLeakCheck(Application application) {
            this.applcation = application;
            return this;
        }

        public Config setCatchAll(boolean z) {
            this.catchAll = z;
            return this;
        }

        public Config setCheckInterval(int i) {
            this.checkInterval = i;
            return this;
        }

        public Config setEnable(boolean z) {
            this.enable = z;
            return this;
        }

        public Config setFetchPathFork(boolean z) {
            this.fetchPathFork = z;
            return this;
        }

        public Config setFetchPathTimeout(int i) {
            this.fetchPathTimeout = i;
            return this;
        }

        public Config setLeakThreshold(int i) {
            this.leakThreshold = i;
            return this;
        }

        public Config setMaxCount(int i) {
            this.maxCount = i;
            return this;
        }

        public Config setMaxDeep(int i) {
            this.maxDeep = i;
            return this;
        }

        public Config setSizeDeep(int i) {
            this.sizeDeep = i;
            return this;
        }

        public Config setUseSelfImpl(boolean z) {
            this.useSelfImpl = z;
            return this;
        }

        public Config(Executor executor, LeakCallback leakCallback) {
            this.executor = executor;
            this.leakCallback = leakCallback;
        }
    }

    public static final class GcWatcher {
        public GcWatcher() {
        }

        public void finalize() {
            LightLeakObject.getInstance().onGC();
        }
    }

    public void onGC() {
        if (this.gcWatcher != null) {
            this.gcWatcher = null;
            checkTaskRunning();
            continueMonitorGc();
        }
    }

    public void stopActivityFragmentLeakCheck() {
        Application application;
        ActivityLeakCheck activityLeakCheck = this.activityLeakCheck;
        if (activityLeakCheck != null && (application = this.applcation) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLeakCheck);
            this.activityLeakCheck = null;
        }
    }

    public static class LeakInfo implements RefPath.Callback {
        public int checkCount;
        public final Object extraInfo;
        public boolean hasData;
        public final LeakChecker leakChecker;
        public long leakTime;
        public final WeakReference<Object> reference;

        public LeakResult isLeaked() {
            LeakChecker leakChecker = this.leakChecker;
            if (leakChecker != null) {
                return leakChecker.isLeaked(this.reference.get(), this);
            }
            return LeakResult.REMOVE_CHECK;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LeakInfo{reference=");
            sb.append(this.reference.get());
            sb.append(", \nextraInfo=");
            sb.append(this.extraInfo);
            sb.append(", \nleakChecker=");
            sb.append(this.leakChecker);
            sb.append(", \ncheckCount=");
            sb.append(this.checkCount);
            sb.append(", \nleakTime=");
            sb.append(this.leakTime);
            sb.append(", \nhasData=");
            sb.append(this.hasData);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        @Override // com.bytedance.common.jato.gc.RefPath.Callback
        public void onRefPath(RefPath.RefPathData refPathData) {
            this.hasData = true;
        }

        public LeakInfo(Object obj, Object obj2, LeakChecker leakChecker) {
            this(obj, obj2, leakChecker, System.currentTimeMillis());
        }

        public LeakInfo(Object obj, Object obj2, LeakChecker leakChecker, long j) {
            this.reference = new WeakReference<>(obj);
            this.extraInfo = obj2;
            this.leakChecker = leakChecker;
            this.leakTime = j;
        }
    }

    public static LightLeakObject getInstance() {
        if (sInstance == null) {
            synchronized (LightLeakObject.class) {
                if (sInstance == null) {
                    sInstance = new LightLeakObject();
                }
            }
        }
        return sInstance;
    }

    private void startMonitorGc() {
        if (this.enable && this.gcWatcher == null) {
            this.gcWatcher = new WeakReference<>(new GcWatcher());
        }
    }

    private void checkTaskRunning() {
        if (this.executor == null || this.isRunning) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastCheckTime < this.checkInterval * 2) {
            return;
        }
        this.lastCheckTime = jCurrentTimeMillis;
        final int iIncrementAndGet = this.requestId.incrementAndGet();
        this.executor.execute(new Runnable() { // from class: com.bytedance.common.jato.gc.LightLeakObject.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (iIncrementAndGet != LightLeakObject.this.requestId.get()) {
                    return;
                }
                LightLeakObject.this.checkLeak();
            }
        });
    }

    private void continueMonitorGc() {
        boolean zIsEmpty;
        if (this.enable) {
            synchronized (this) {
                zIsEmpty = this.leakMap.isEmpty();
            }
            if (!zIsEmpty && this.gcWatcher == null) {
                this.gcWatcher = new WeakReference<>(new GcWatcher());
            }
        }
    }

    private RefPath.Builder getBuilder() {
        RefPath.Builder builder = new RefPath.Builder(new RefPath.Callback() { // from class: com.bytedance.common.jato.gc.LightLeakObject.1
            @Override // com.bytedance.common.jato.gc.RefPath.Callback
            public void onRefPath(RefPath.RefPathData refPathData) {
                if (refPathData.size > 0) {
                    Object obj = refPathData.extraInfo;
                    if (obj instanceof LeakInfo) {
                        LeakInfo leakInfo = (LeakInfo) obj;
                        leakInfo.onRefPath(refPathData);
                        LeakCallback leakCallback = LightLeakObject.this.leakCallback;
                        if (leakCallback != null) {
                            leakCallback.onLeak(leakInfo.reference.get(), leakInfo, refPathData);
                        }
                    }
                }
            }
        });
        builder.setLimit(this.maxCount, this.maxDeep);
        builder.setFork(this.fetchPathFork);
        builder.setTimeout(this.fetchPathTimeout);
        builder.setCatchAll(this.catchAll);
        builder.setSizeDeep(this.sizeDeep);
        builder.setUseSelfImpl(this.useSelfImpl);
        return builder;
    }

    public boolean checkLeak() {
        boolean zIsEmpty;
        if (!this.enable) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            if (this.isRunning || this.leakMap.isEmpty()) {
                return false;
            }
            this.isRunning = true;
            Iterator<Map.Entry<Object, LeakInfo>> it = this.leakMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Object, LeakInfo> next = it.next();
                if (next.getKey() == null) {
                    it.remove();
                } else {
                    LeakInfo value = next.getValue();
                    if (!value.hasData) {
                        LeakResult leakResultIsLeaked = value.isLeaked();
                        if (leakResultIsLeaked == LeakResult.LEAK) {
                            if (jCurrentTimeMillis - value.leakTime > this.leakThreshold) {
                                arrayList.add(value);
                            }
                        } else if (leakResultIsLeaked == LeakResult.REMOVE_CHECK) {
                            it.remove();
                        }
                    }
                }
            }
            try {
                if (!arrayList.isEmpty()) {
                    RefPath.Builder builder = getBuilder();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        LeakInfo leakInfo = (LeakInfo) it2.next();
                        Object obj = leakInfo.reference.get();
                        if (obj != null) {
                            leakInfo.checkCount++;
                            builder.addObject(obj, leakInfo);
                        }
                    }
                    arrayList.clear();
                    builder.build();
                }
                synchronized (this) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        LeakInfo leakInfo2 = (LeakInfo) it3.next();
                        Object obj2 = leakInfo2.reference.get();
                        if (obj2 != null && (leakInfo2.hasData || leakInfo2.checkCount > 3)) {
                            this.leakMap.remove(obj2);
                        }
                    }
                    zIsEmpty = this.leakMap.isEmpty();
                }
                return zIsEmpty;
            } finally {
                this.isRunning = false;
            }
        }
    }

    public void setLeakCallback(LeakCallback leakCallback) {
        this.leakCallback = leakCallback;
    }

    public void addLeakObject(Object obj) {
        addLeakObject(obj, null, EmptyLeakChecker.INSTANCE);
    }

    private boolean isSample(int i) {
        if (i <= 0 || this.random.nextInt(i) == 0) {
            return true;
        }
        return false;
    }

    public void removeLeakObject(Object obj) {
        if (this.enable && this.executor != null) {
            synchronized (this) {
                this.leakMap.remove(obj);
            }
        }
    }

    public void startActivityFragmentLeakCheck(Application application) {
        if (application == null) {
            application = this.applcation;
            if (application == null) {
                return;
            }
        } else if (this.applcation == null) {
            this.applcation = application;
        }
        if (this.activityLeakCheck == null) {
            ActivityLeakCheck activityLeakCheck = new ActivityLeakCheck();
            this.activityLeakCheck = activityLeakCheck;
            application.registerActivityLifecycleCallbacks(activityLeakCheck);
        }
    }

    public void init(Config config) {
        this.enable = config.enable;
        this.fetchPathTimeout = config.fetchPathTimeout;
        this.fetchPathFork = config.fetchPathFork;
        this.maxCount = config.maxCount;
        this.maxDeep = config.maxDeep;
        this.catchAll = config.catchAll;
        this.useSelfImpl = config.useSelfImpl;
        this.executor = config.executor;
        this.leakThreshold = config.leakThreshold;
        this.checkInterval = config.checkInterval;
        this.leakCallback = config.leakCallback;
        Application application = config.applcation;
        if (application == null) {
            startActivityFragmentLeakCheck(application);
        }
        this.sizeDeep = config.sizeDeep;
    }

    public void addLeakObject(Object obj, LeakChecker leakChecker) {
        addLeakObject(obj, null, leakChecker);
    }

    public void addLeakObject(Object obj, LeakInfo leakInfo) {
        LeakChecker leakChecker;
        if (this.enable && this.executor != null && obj != null && leakInfo != null && (leakChecker = leakInfo.leakChecker) != null && this.leakCallback != null && isSample(leakChecker.sampleRate())) {
            synchronized (this) {
                this.leakMap.put(obj, leakInfo);
            }
            startMonitorGc();
        }
    }

    public void addLeakObject(Object obj, Object obj2, LeakChecker leakChecker) {
        if (this.enable && this.executor != null && obj != null && leakChecker != null && this.leakCallback != null && isSample(leakChecker.sampleRate())) {
            synchronized (this) {
                this.leakMap.put(obj, new LeakInfo(obj, obj2, leakChecker));
            }
            startMonitorGc();
        }
    }
}
