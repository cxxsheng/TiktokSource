package com.lynx.tasm.behavior;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes16.dex */
public class BehaviorRegistry {
    public final Map<String, Behavior> mBehaviorMap;
    public Map<String, Behavior> mBuiltInBehaviorsMap;

    public BehaviorRegistry() {
        this.mBehaviorMap = new HashMap();
    }

    public Set<String> getAllBehaviorRegistryName() {
        HashSet hashSet = new HashSet();
        Iterator<Behavior> it = this.mBehaviorMap.values().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getName());
        }
        Map<String, Behavior> map = this.mBuiltInBehaviorsMap;
        if (map != null) {
            Iterator<Behavior> it2 = map.values().iterator();
            while (it2.hasNext()) {
                hashSet.add(it2.next().getName());
            }
        }
        return hashSet;
    }

    public void add(List<Behavior> list) {
        addBehaviors(list);
    }

    public void setBuiltInBehaviors(Map<String, Behavior> map) {
        this.mBuiltInBehaviorsMap = map;
    }

    public BehaviorRegistry(List<Behavior> list) {
        this.mBehaviorMap = new HashMap();
        addBehaviors(list);
    }

    public BehaviorRegistry(Map<String, Behavior> map) {
        if (map == null) {
            this.mBehaviorMap = new HashMap();
        } else {
            this.mBehaviorMap = new HashMap(map);
        }
    }

    public void addBehavior(Behavior behavior) {
        if (behavior == null) {
            return;
        }
        String name = behavior.getName();
        this.mBehaviorMap.get(name);
        this.mBehaviorMap.put(name, behavior);
    }

    public void addBehaviors(List<Behavior> list) {
        if (list == null) {
            return;
        }
        Iterator<Behavior> it = list.iterator();
        while (it.hasNext()) {
            addBehavior(it.next());
        }
    }

    public Behavior get(String str) {
        Behavior behavior;
        Map<String, Behavior> map = this.mBuiltInBehaviorsMap;
        if ((map == null || (behavior = map.get(str)) == null) && (behavior = this.mBehaviorMap.get(str)) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No BehaviorController defined for class ");
            sb.append(str);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return behavior;
    }
}
