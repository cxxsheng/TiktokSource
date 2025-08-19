package com.ss.android.ugc.aweme.lancet.activities;

import android.util.ArrayMap;
import java.util.Collection;
import java.util.Map;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public class ActivitiesArrayMapLancet {
    public void clear() {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                Origin.callVoid();
            }
            return;
        }
        Origin.callVoid();
    }

    public void erase() {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                Origin.callVoid();
            }
            return;
        }
        Origin.callVoid();
    }

    public void putAll(ArrayMap<?, ?> arrayMap) {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                Origin.callVoid();
            }
            return;
        }
        Origin.callVoid();
    }

    public Object remove(Object obj) {
        Object objCall;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                objCall = Origin.call();
            }
            return objCall;
        }
        return Origin.call();
    }

    public boolean removeAll(Collection<?> collection) {
        boolean zBooleanValue;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                zBooleanValue = ((Boolean) Origin.call()).booleanValue();
            }
            return zBooleanValue;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public Object removeAt(int i) {
        Object objCall;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                objCall = Origin.call();
            }
            return objCall;
        }
        return Origin.call();
    }

    public boolean retainAll(Collection<?> collection) {
        boolean zBooleanValue;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                zBooleanValue = ((Boolean) Origin.call()).booleanValue();
            }
            return zBooleanValue;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void putAll(Map<?, ?> map) {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                Origin.callVoid();
            }
            return;
        }
        Origin.callVoid();
    }

    public void append(Object obj, Object obj2) {
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                Origin.callVoid();
            }
            return;
        }
        Origin.callVoid();
    }

    public Object put(Object obj, Object obj2) {
        Object objCall;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                objCall = Origin.call();
            }
            return objCall;
        }
        return Origin.call();
    }

    public Object setValueAt(int i, Object obj) {
        Object objCall;
        if (ActivitiesArrayMap.getInstance().isTargetArrayMap(This.get())) {
            synchronized (ActivitiesArrayMap.getInstance().getResourcesManager()) {
                objCall = Origin.call();
            }
            return objCall;
        }
        return Origin.call();
    }
}
