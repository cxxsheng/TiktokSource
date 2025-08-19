package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api;

import X.C1318000kIF;
import java.util.ArrayList;

/* loaded from: classes22.dex */
public final class AddictionMaskStructList extends ArrayList<C1318000kIF> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(C1318000kIF c1318000kIF) {
        return super.contains((Object) c1318000kIF);
    }

    public /* bridge */ int indexOf(C1318000kIF c1318000kIF) {
        return super.indexOf((Object) c1318000kIF);
    }

    public /* bridge */ int lastIndexOf(C1318000kIF c1318000kIF) {
        return super.lastIndexOf((Object) c1318000kIF);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C1318000kIF remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ C1318000kIF removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof C1318000kIF)) {
            return false;
        }
        return contains((C1318000kIF) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof C1318000kIF)) {
            return -1;
        }
        return indexOf((C1318000kIF) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof C1318000kIF)) {
            return -1;
        }
        return lastIndexOf((C1318000kIF) obj);
    }

    public /* bridge */ boolean remove(C1318000kIF c1318000kIF) {
        return super.remove((Object) c1318000kIF);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof C1318000kIF)) {
            return false;
        }
        return remove((C1318000kIF) obj);
    }
}
