package com.umeng.mc.p;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes43.dex */
public abstract class c extends Service {
    public final ArrayList<d> mCompatQueue;
    public h mCompatWorkEnqueuer;
    public a mCurProcessor;
    public boolean mDestroyed;
    public boolean mInterruptIfStopped;
    public b mJobImpl;
    public boolean mStopped;
    public static final Object sLock = new Object();
    public static final HashMap<ComponentName, h> sClassWorkEnqueuer = new HashMap<>();

    public interface b {
        IBinder a();

        e b();
    }

    public interface e {
        Intent a();

        void b();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_mc_p_c_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_mc_p_c__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public abstract void onHandleWork(Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_umeng_mc_p_c_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public final class d implements e {
        public final Intent a;
        public final int b;

        @Override // com.umeng.mc.p.c.e
        public Intent a() {
            return this.a;
        }

        @Override // com.umeng.mc.p.c.e
        public void b() {
            try {
                c.this.stopSelf(this.b);
            } catch (Throwable unused) {
            }
        }

        public d(Intent intent, int i) {
            this.a = intent;
            this.b = i;
        }
    }

    public static final class f extends JobServiceEngine implements b {
        public final c a;
        public final Object b;
        public JobParameters c;

        public final class a implements e {
            public final JobWorkItem a;

            @Override // com.umeng.mc.p.c.e
            public Intent a() {
                return this.a.getIntent();
            }

            @Override // com.umeng.mc.p.c.e
            public void b() {
                try {
                    synchronized (f.this.b) {
                        JobParameters jobParameters = f.this.c;
                        if (jobParameters != null) {
                            try {
                                jobParameters.completeWork(this.a);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }

            public a(JobWorkItem jobWorkItem) {
                this.a = jobWorkItem;
            }
        }

        @Override // com.umeng.mc.p.c.b
        public IBinder a() {
            return getBinder();
        }

        @Override // com.umeng.mc.p.c.b
        public e b() {
            try {
                synchronized (this.b) {
                    JobParameters jobParameters = this.c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                }
            } catch (Throwable unused) {
                return null;
            }
        }

        public f(c cVar) {
            super(cVar);
            this.b = new Object();
            this.a = cVar;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.c = jobParameters;
            this.a.ensureProcessorRunningLocked(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zDoStopCurrentWork = this.a.doStopCurrentWork();
            synchronized (this.b) {
                this.c = null;
            }
            return zDoStopCurrentWork;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        init();
    }

    /* renamed from: com.umeng.mc.p.c$c, reason: collision with other inner class name */
    public static final class C0474c extends h {
        public boolean a;
        public boolean b;
        public final Context f;
        public final PowerManager.WakeLock g;
        public final PowerManager.WakeLock h;

        @Override // com.umeng.mc.p.c.h
        public void a() {
            synchronized (this) {
                this.a = false;
            }
        }

        @Override // com.umeng.mc.p.c.h
        public void b() {
            try {
                synchronized (this) {
                    if (!this.b) {
                        this.b = true;
                        this.h.acquire(600000L);
                        this.g.release();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.umeng.mc.p.c.h
        public void c() {
            try {
                synchronized (this) {
                    if (this.b) {
                        if (this.a) {
                            this.g.acquire(60000L);
                        }
                        this.b = false;
                        this.h.release();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.umeng.mc.p.c.h
        public void a(Intent intent) {
            try {
                Intent intent2 = new Intent(intent);
                intent2.setComponent(this.c);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.f, intent2) != null) {
                    synchronized (this) {
                        if (!this.a) {
                            this.a = true;
                            if (!this.b) {
                                this.g.acquire(60000L);
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }

        public C0474c(Context context, ComponentName componentName) {
            super(componentName);
            this.f = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(componentName.getClassName());
            sb.append(":launch");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, StringBuilderCache.release(sb));
            this.g = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(componentName.getClassName());
            sb2.append(":run");
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, StringBuilderCache.release(sb2));
            this.h = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }
    }

    public c() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.mCompatQueue = null;
        } else {
            this.mCompatQueue = new ArrayList<>();
        }
    }

    public boolean doStopCurrentWork() {
        a aVar = this.mCurProcessor;
        if (aVar != null) {
            aVar.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = true;
        return onStopCurrentWork();
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            super.onDestroy();
            ArrayList<d> arrayList = this.mCompatQueue;
            if (arrayList != null) {
                synchronized (arrayList) {
                    this.mDestroyed = true;
                    this.mCompatWorkEnqueuer.c();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void init() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                this.mJobImpl = new f(this);
                this.mCompatWorkEnqueuer = null;
            } else {
                this.mJobImpl = null;
                this.mCompatWorkEnqueuer = getWorkEnqueuer(this, new ComponentName(this, getClass()), false, 0);
            }
        } catch (Throwable unused) {
        }
    }

    public e dequeueWork() {
        b bVar = this.mJobImpl;
        if (bVar != null) {
            return bVar.b();
        }
        ArrayList<d> arrayList = this.mCompatQueue;
        d dVarRemove = null;
        if (arrayList == null) {
            return null;
        }
        synchronized (arrayList) {
            if (this.mCompatQueue.size() > 0) {
                dVarRemove = this.mCompatQueue.remove(0);
            }
        }
        return dVarRemove;
    }

    public void processorFinished() {
        try {
            ArrayList<d> arrayList = this.mCompatQueue;
            if (arrayList != null) {
                synchronized (arrayList) {
                    this.mCurProcessor = null;
                    if (this.mCompatQueue.size() > 0) {
                        ensureProcessorRunningLocked(false);
                    } else if (!this.mDestroyed) {
                        this.mCompatWorkEnqueuer.c();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final class a extends PthreadAsyncTask<Void, Void, Void> {
        public a() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r2) {
            try {
                c.this.processorFinished();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r2) {
            try {
                c.this.processorFinished();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                try {
                    e eVarDequeueWork = c.this.dequeueWork();
                    if (eVarDequeueWork != null) {
                        c.this.onHandleWork(eVarDequeueWork.a());
                        eVarDequeueWork.b();
                    } else {
                        return null;
                    }
                } catch (Throwable unused) {
                    return null;
                }
            }
        }
    }

    public static abstract class h {
        public final ComponentName c;
        public boolean d;
        public int e;

        public void a() {
        }

        public abstract void a(Intent intent);

        public void b() {
        }

        public void c() {
        }

        public h(ComponentName componentName) {
            this.c = componentName;
        }

        public void a(int i) {
            if (!this.d) {
                this.d = true;
                this.e = i;
            } else {
                if (this.e == i) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Given job ID ");
                sb.append(i);
                sb.append(" is different than previous ");
                sb.append(this.e);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
    }

    public static final class g extends h {
        public final JobInfo a;
        public final JobScheduler b;

        @Override // com.umeng.mc.p.c.h
        public void a(Intent intent) {
            try {
                this.b.enqueue(this.a, new JobWorkItem(intent));
            } catch (Throwable unused) {
            }
        }

        public g(Context context, ComponentName componentName, int i) {
            super(componentName);
            a(i);
            this.a = new JobInfo.Builder(i, this.c).setOverrideDeadline(0L).build();
            this.b = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent != null) {
            try {
                b bVar = this.mJobImpl;
                if (bVar != null) {
                    return bVar.a();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public void ensureProcessorRunningLocked(boolean z) {
        try {
            if (this.mCurProcessor == null) {
                this.mCurProcessor = new a();
                h hVar = this.mCompatWorkEnqueuer;
                if (hVar != null && z) {
                    hVar.b();
                }
                AsyncTaskHook.executeOnExecutor(this.mCurProcessor, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), new Void[0]);
            }
        } catch (Throwable unused) {
        }
    }

    public static void com_umeng_mc_p_c_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(c cVar, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        cVar.com_umeng_mc_p_c__attachBaseContext$___twin___(context);
    }

    public int com_umeng_mc_p_c__onStartCommand$___twin___(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if (this.mCompatQueue != null) {
                    if (this.mCompatWorkEnqueuer == null) {
                        init();
                    }
                    this.mCompatWorkEnqueuer.a();
                    synchronized (this.mCompatQueue) {
                        this.mCompatQueue.add(new d(intent, i2));
                        ensureProcessorRunningLocked(true);
                    }
                    return 3;
                }
            } catch (Throwable unused) {
            }
        }
        return 2;
    }

    public static void enqueueWork(Context context, Class<?> cls, int i, Intent intent) {
        if (context != null && cls != null && intent != null) {
            try {
                enqueueWork(context, new ComponentName(context, cls), i, intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void enqueueWork(Context context, ComponentName componentName, int i, Intent intent) {
        if (intent != null) {
            if (context != null && componentName != null) {
                try {
                    synchronized (sLock) {
                        h workEnqueuer = getWorkEnqueuer(context, componentName, true, i);
                        workEnqueuer.a(i);
                        workEnqueuer.a(intent);
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("work must not be null");
    }

    public static h getWorkEnqueuer(Context context, ComponentName componentName, boolean z, int i) {
        HashMap<ComponentName, h> map = sClassWorkEnqueuer;
        h c0474c = map.get(componentName);
        if (c0474c == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (z) {
                    c0474c = new g(context, componentName, i);
                } else {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
            } else {
                c0474c = new C0474c(context, componentName);
            }
            map.put(componentName, c0474c);
        }
        return c0474c;
    }

    public static int com_umeng_mc_p_c_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(c cVar, Intent intent, int i, int i2) {
        int iCom_umeng_mc_p_c__onStartCommand$___twin___ = cVar.com_umeng_mc_p_c__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(cVar.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cVar.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(cVar.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_mc_p_c__onStartCommand$___twin___;
    }
}
