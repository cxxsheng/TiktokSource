package com.ss.android.ugc.aweme.sidebar;

import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class LiteComponentManager<T extends ILiteComponentLifeCycle> implements ILiteComponentLifeCycle {
    public int a;
    public final ReentrantReadWriteLock.ReadLock b;
    public final ReentrantReadWriteLock.WriteLock c;
    public final ArrayMap<String, T> d;

    public LiteComponentManager() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.b = reentrantReadWriteLock.readLock();
        this.c = reentrantReadWriteLock.writeLock();
        this.d = new ArrayMap<>();
    }

    public void LIZJ() {
        this.c.lock();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(this.d);
            this.c.unlock();
            this.a = 0;
        } catch (Throwable th) {
            this.c.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public void LJII() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator<Map.Entry<String, T>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LJII();
            }
            this.b.unlock();
            this.a = 5;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public void LJIIIZ() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator<Map.Entry<String, T>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LJIIIZ();
            }
            this.b.unlock();
            this.a = 6;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIJJI() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator<Map.Entry<String, T>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LJIIJJI();
            }
            this.b.unlock();
            this.a = 4;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIILIIL() {
        if (this.a == 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator<Map.Entry<String, T>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LJIILIIL();
            }
            this.b.unlock();
            this.a = 1;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIJ() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator<Map.Entry<String, T>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LJIJ();
            }
            this.b.unlock();
            this.a = 3;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final T LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.b.lock();
        try {
            return this.d.get(id);
        } finally {
            this.b.unlock();
        }
    }

    public void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.c.lock();
        try {
        } finally {
            this.c.unlock();
        }
    }

    public final void LIZ(String id, T component) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(component, "component");
        this.c.lock();
        try {
            this.d.put(id, component);
        } finally {
            this.c.unlock();
        }
    }
}
