package com.huawei.updatesdk.service.d.a;

import android.os.AsyncTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class b {
    public static List<AsyncTask> a = new CopyOnWriteArrayList();

    public static com.huawei.updatesdk.a.b.d.b a(com.huawei.updatesdk.service.a.c cVar, com.huawei.updatesdk.a.b.d.a.a aVar) {
        com.huawei.updatesdk.a.b.d.b bVar = new com.huawei.updatesdk.a.b.d.b(cVar, aVar);
        a(bVar, cVar);
        return bVar;
    }

    public static List<AsyncTask> a() {
        return a;
    }

    public static void a(AsyncTask asyncTask) {
        if (asyncTask == null) {
            return;
        }
        for (AsyncTask asyncTask2 : a) {
            if (asyncTask2 != null && (asyncTask2.getStatus() == AsyncTask.Status.FINISHED || asyncTask2.isCancelled())) {
                a.remove(asyncTask);
            }
        }
        a.add(asyncTask);
    }

    public static void a(com.huawei.updatesdk.a.b.d.b bVar, com.huawei.updatesdk.service.a.c cVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeTask, ActiveCount:");
        ThreadPoolExecutor threadPoolExecutor = c.a;
        sb.append(threadPoolExecutor.getActiveCount());
        sb.append(", TaskCount:");
        sb.append(threadPoolExecutor.getTaskCount());
        com.huawei.updatesdk.a.a.b.a.a.a.a("StoreAgent", StringBuilderCache.release(sb));
        bVar.a(threadPoolExecutor);
    }
}
