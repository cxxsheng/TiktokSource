package com.xiaomi.push;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.dy;
import com.xiaomi.push.service.XMJobService;

/* loaded from: classes3.dex */
public class ea implements dy.a {
    public JobScheduler a;

    /* renamed from: a, reason: collision with other field name */
    public Context f454a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f455a;

    @Override // com.xiaomi.push.dy.a
    /* renamed from: a */
    public boolean mo1446a() {
        return this.f455a;
    }

    @Override // com.xiaomi.push.dy.a
    public void a() {
        this.f455a = false;
        this.a.cancel(1);
    }

    public ea(Context context) {
        this.f454a = context;
        this.a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.dy.a
    public void a(boolean z) {
        if (!z && !this.f455a) {
            return;
        }
        long jB = ff.b();
        if (z) {
            a();
            jB -= SystemClock.elapsedRealtime() % jB;
        }
        this.f455a = true;
        a(jB);
    }

    public void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f454a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        JobInfo jobInfoBuild = builder.build();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schedule Job = ");
        sb.append(jobInfoBuild.getId());
        sb.append(" in ");
        sb.append(j);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        this.a.schedule(builder.build());
    }
}
