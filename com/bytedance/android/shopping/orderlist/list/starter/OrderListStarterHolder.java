package com.bytedance.android.shopping.orderlist.list.starter;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class OrderListStarterHolder extends HashMap<String, OrderListStarter> {
    public static final OrderListStarterHolder INSTANCE = new OrderListStarterHolder();

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, OrderListStarter>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, OrderListStarter>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<OrderListStarter> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<OrderListStarter> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(OrderListStarter orderListStarter) {
        return super.containsValue((Object) orderListStarter);
    }

    public /* bridge */ OrderListStarter get(String str) {
        return (OrderListStarter) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof OrderListStarter)) {
            return false;
        }
        return containsValue((OrderListStarter) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ OrderListStarter get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ OrderListStarter remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ OrderListStarter remove(String str) {
        return (OrderListStarter) super.remove((Object) str);
    }

    public /* bridge */ OrderListStarter getOrDefault(String str, OrderListStarter orderListStarter) {
        return (OrderListStarter) super.getOrDefault((Object) str, (String) orderListStarter);
    }

    public /* bridge */ boolean remove(String str, OrderListStarter orderListStarter) {
        return super.remove((Object) str, (Object) orderListStarter);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (OrderListStarter) obj2);
    }

    public final /* bridge */ OrderListStarter getOrDefault(Object obj, OrderListStarter orderListStarter) {
        if (!(obj instanceof String)) {
            return orderListStarter;
        }
        return getOrDefault((String) obj, orderListStarter);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof OrderListStarter)) {
            return false;
        }
        return remove((String) obj, (OrderListStarter) obj2);
    }
}
