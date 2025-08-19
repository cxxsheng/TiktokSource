package com.ss.android.ugc.playerkit.simapicommon.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DashStrVideoModelCache extends CopyOnWriteArrayList<Pair<? extends String, ? extends Object>> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(Pair<String, ? extends Object> pair) {
        return super.contains((Object) pair);
    }

    public /* bridge */ int indexOf(Pair<String, ? extends Object> pair) {
        return super.indexOf((Object) pair);
    }

    public /* bridge */ int lastIndexOf(Pair<String, ? extends Object> pair) {
        return super.lastIndexOf((Object) pair);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ Pair<String, Object> remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ Pair<String, Object> removeAt(int i) {
        return (Pair) remove(i);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof Pair)) {
            return false;
        }
        return contains((Pair<String, ? extends Object>) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj != null && !(obj instanceof Pair)) {
            return -1;
        }
        return indexOf((Pair<String, ? extends Object>) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj != null && !(obj instanceof Pair)) {
            return -1;
        }
        return lastIndexOf((Pair<String, ? extends Object>) obj);
    }

    public /* bridge */ boolean remove(Pair<String, ? extends Object> pair) {
        return super.remove((Object) pair);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof Pair)) {
            return false;
        }
        return remove((Pair<String, ? extends Object>) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public boolean add(Pair<String, ? extends Object> pair) {
        if (size() > 50) {
            try {
                remove(size() - 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.das5", "a", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (pair == null) {
            return false;
        }
        return super.add((DashStrVideoModelCache) pair);
    }

    public final Object get(String str) {
        if (str == null) {
            return null;
        }
        ListIterator<Pair<? extends String, ? extends Object>> listIterator = listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (listIterator.hasNext()) {
            Pair<? extends String, ? extends Object> next = listIterator.next();
            if (next.getFirst() == str) {
                return next.getSecond();
            }
        }
        return null;
    }
}
