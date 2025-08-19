package com.bytedance.im.core.internal.task;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public class DbTaskParams<T> {
    public final String LIZ;
    public final DbType LIZIZ;
    public final DbAction LIZJ;
    public final DbExePriority LIZLLL;
    public final ITaskRunnable<T> LJ;
    public ITaskCallback<T> LJFF;
    public Executor LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ = true;
    public boolean LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;

    public DbTaskParams(String str, DbType dbType, DbAction dbAction, DbExePriority dbExePriority, ITaskRunnable<T> iTaskRunnable) {
        this.LIZ = str;
        this.LIZIZ = dbType;
        this.LIZJ = dbAction;
        this.LIZLLL = dbExePriority;
        this.LJ = iTaskRunnable;
    }
}
