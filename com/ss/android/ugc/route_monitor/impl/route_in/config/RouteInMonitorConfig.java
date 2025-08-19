package com.ss.android.ugc.route_monitor.impl.route_in.config;

import java.util.ArrayList;

/* loaded from: classes21.dex */
public final class RouteInMonitorConfig extends ArrayList<SingleRouteInMonitorConfig> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(SingleRouteInMonitorConfig singleRouteInMonitorConfig) {
        return super.contains((Object) singleRouteInMonitorConfig);
    }

    public /* bridge */ int indexOf(SingleRouteInMonitorConfig singleRouteInMonitorConfig) {
        return super.indexOf((Object) singleRouteInMonitorConfig);
    }

    public /* bridge */ int lastIndexOf(SingleRouteInMonitorConfig singleRouteInMonitorConfig) {
        return super.lastIndexOf((Object) singleRouteInMonitorConfig);
    }

    public /* bridge */ boolean remove(SingleRouteInMonitorConfig singleRouteInMonitorConfig) {
        return super.remove((Object) singleRouteInMonitorConfig);
    }

    public /* bridge */ SingleRouteInMonitorConfig removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof SingleRouteInMonitorConfig) {
            return contains((SingleRouteInMonitorConfig) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof SingleRouteInMonitorConfig) {
            return indexOf((SingleRouteInMonitorConfig) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof SingleRouteInMonitorConfig) {
            return lastIndexOf((SingleRouteInMonitorConfig) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ SingleRouteInMonitorConfig remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof SingleRouteInMonitorConfig) {
            return remove((SingleRouteInMonitorConfig) obj);
        }
        return false;
    }
}
