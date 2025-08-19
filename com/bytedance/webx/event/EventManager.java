package com.bytedance.webx.event;

import X.AbstractC822490W8e;
import X.AbstractC822500W8f;
import X.C0H2Q;
import X.C0W8Q;
import X.C0W92;
import com.bytedance.webx.WebXEnv;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public final class EventManager {
    public static final Set<C0W8Q> LIZ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    public static class MyTreeMap<K, V> extends TreeMap<K, V> {
        public int mId;

        public int getId() {
            return this.mId;
        }

        public MyTreeMap() {
            this.mId = -1;
        }

        public void addId() {
            int i = this.mId + 1;
            this.mId = i;
            if (i != 10000) {
            } else {
                throw new Error("listener id > 999");
            }
        }
    }

    public static AbstractC822490W8e LIZIZ(C0W92 c0w92, String str) {
        TreeMap<Integer, AbstractC822490W8e> treeMap;
        if (c0w92 == null) {
            C0H2Q.LIZ("EventManager");
            return null;
        }
        Map<String, TreeMap<Integer, AbstractC822490W8e>> map = c0w92.LJFF;
        if (map == null || (treeMap = map.get(str)) == null || treeMap.size() <= 0) {
            return null;
        }
        AbstractC822490W8e value = treeMap.firstEntry().getValue();
        AbstractC822500W8f abstractC822500W8fLIZJ = value.LIZJ();
        if (abstractC822500W8fLIZJ.b && abstractC822500W8fLIZJ.LIZIZ()) {
            WebXEnv.LIZIZ();
            return value;
        }
        WebXEnv.LIZIZ();
        return LIZ(c0w92, value, str);
    }

    public static AbstractC822490W8e LIZ(C0W8Q c0w8q, AbstractC822490W8e abstractC822490W8e, String str) {
        TreeMap<Integer, AbstractC822490W8e> treeMap;
        Map<String, TreeMap<Integer, AbstractC822490W8e>> map = ((C0W92) c0w8q).LJFF;
        if (map == null || (treeMap = map.get(str)) == null || treeMap.size() <= 0) {
            return null;
        }
        Iterator<AbstractC822490W8e> it = treeMap.values().iterator();
        while (it.hasNext()) {
            if (abstractC822490W8e == it.next()) {
                while (it.hasNext()) {
                    AbstractC822490W8e next = it.next();
                    AbstractC822500W8f abstractC822500W8fLIZJ = next.LIZJ();
                    if (abstractC822500W8fLIZJ.b && abstractC822500W8fLIZJ.LIZIZ()) {
                        WebXEnv.LIZIZ();
                        return next;
                    }
                    WebXEnv.LIZIZ();
                }
                WebXEnv.LIZIZ();
                return null;
            }
        }
        WebXEnv.LIZIZ();
        return null;
    }

    public static void LIZJ(C0W8Q c0w8q, String str, AbstractC822490W8e abstractC822490W8e, int i) {
        if (c0w8q == null) {
            return;
        }
        C0W92 c0w92 = (C0W92) c0w8q;
        Map<String, TreeMap<Integer, AbstractC822490W8e>> mapSynchronizedMap = c0w92.LJFF;
        if (mapSynchronizedMap == null) {
            mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
            c0w92.LJFF = mapSynchronizedMap;
            LIZ.add(c0w8q);
        }
        MyTreeMap myTreeMap = (MyTreeMap) mapSynchronizedMap.get(str);
        if (myTreeMap == null) {
            myTreeMap = new MyTreeMap();
            mapSynchronizedMap.put(str, myTreeMap);
        }
        if (myTreeMap.containsValue(abstractC822490W8e)) {
            return;
        }
        synchronized (EventManager.class) {
            myTreeMap.addId();
            myTreeMap.put(Integer.valueOf((i * 10000) + myTreeMap.getId()), abstractC822490W8e);
        }
    }
}
