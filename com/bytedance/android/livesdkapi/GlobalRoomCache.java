package com.bytedance.android.livesdkapi;

import X.C0ATR;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GlobalRoomCache {
    public static final GlobalRoomCache INSTANCE = new GlobalRoomCache();
    public static final ConcurrentLinkedQueue<C0ATR> LIZ;
    public static final ConcurrentHashMap<Long, TreeSet<C0ATR>> LIZIZ;

    static {
        new ConcurrentHashMap();
        LIZ = new ConcurrentLinkedQueue<>();
        LIZIZ = new ConcurrentHashMap<>();
    }

    public static IRoom LIZ(long j) {
        ConcurrentHashMap<Long, TreeSet<C0ATR>> concurrentHashMap = LIZIZ;
        TreeSet<C0ATR> treeSet = concurrentHashMap.get(Long.valueOf(j));
        if (treeSet == null) {
            treeSet = new TreeSet<>();
            concurrentHashMap.put(Long.valueOf(j), treeSet);
        }
        Iterator<C0ATR> it = LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0ATR next = it.next();
            IRoom iRoom = next.get();
            if (iRoom == null) {
                it.remove();
            } else if (iRoom.getStreamUrl() != null && j == iRoom.getRoomId()) {
                treeSet.add(next);
                it.remove();
            } else if (iRoom.getRoomId() == j) {
                it.remove();
            }
        }
        Iterator<C0ATR> itDescendingIterator = treeSet.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            C0ATR next2 = itDescendingIterator.next();
            if (next2.get() == null) {
                itDescendingIterator.remove();
            } else {
                return (IRoom) next2.get();
            }
        }
        return null;
    }
}
