package com.taobao.accs.net;

import android.content.Context;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class f extends i {
    public Future<?> c;

    public f(Context context) {
        super(context);
    }

    @Override // com.taobao.accs.net.i
    public void a(long j) {
        Future<?> future = this.c;
        if (future != null && !future.isDone()) {
            this.c.cancel(false);
        }
        this.c = ThreadPoolExecutorFactory.schedule(new g(this), j, TimeUnit.SECONDS);
    }
}
