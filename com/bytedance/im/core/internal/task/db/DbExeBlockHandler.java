package com.bytedance.im.core.internal.task.db;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;

/* loaded from: classes37.dex */
public class DbExeBlockHandler<T> extends MultiInstanceBaseObject {
    public volatile T a;
    public final String b;
    public final ITaskRunnable<T> c;
    public final DbExePriority d;
    public final boolean e;
    public final DbExecutors f;
    public final DbType g;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T g3() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.task.db.DbExeBlockHandler.g3():java.lang.Object");
    }

    public DbExeBlockHandler(IMSdkContext iMSdkContext, String str, boolean z, DbExecutors dbExecutors, DbType dbType, ITaskRunnable<T> iTaskRunnable, DbExePriority dbExePriority, T t2) {
        super(iMSdkContext);
        this.b = str;
        this.c = iTaskRunnable;
        this.f = dbExecutors;
        this.g = dbType;
        this.d = dbExePriority;
        this.e = z;
        this.a = t2;
    }
}
