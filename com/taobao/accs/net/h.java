package com.taobao.accs.net;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.taobao.accs.internal.AccsJobService;

/* loaded from: classes3.dex */
public class h extends i {
    public JobScheduler c;

    public h(Context context) {
        super(context);
    }

    @Override // com.taobao.accs.net.i
    public void a(long j) {
        if (this.c == null) {
            this.c = (JobScheduler) this.a.getSystemService("jobscheduler");
        }
        this.c.cancel(2050);
        long j2 = j * 1000;
        this.c.schedule(new JobInfo.Builder(2050, new ComponentName(this.a.getPackageName(), AccsJobService.class.getName())).setMinimumLatency(j2).setOverrideDeadline(j2).setRequiredNetworkType(1).build());
    }
}
