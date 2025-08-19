package com.ss.android.ugc.playerkit.exp.model;

import java.util.ArrayList;

/* loaded from: classes22.dex */
public final class FloatList extends ArrayList<Float> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(Float f) {
        return super.contains((Object) f);
    }

    public /* bridge */ int indexOf(Float f) {
        return super.indexOf((Object) f);
    }

    public /* bridge */ int lastIndexOf(Float f) {
        return super.lastIndexOf((Object) f);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ Float remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ Float removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Float)) {
            return false;
        }
        return contains((Float) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        return indexOf((Float) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        return lastIndexOf((Float) obj);
    }

    public /* bridge */ boolean remove(Float f) {
        return super.remove((Object) f);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof Float)) {
            return false;
        }
        return remove((Float) obj);
    }
}
