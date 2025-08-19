package com.bytedance.android.livesdk.livecommerce.model;

import java.util.ArrayList;

/* loaded from: classes35.dex */
public class FilterNullArrayList<E> extends ArrayList<E> {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        if (e == null) {
            return false;
        }
        return super.add(e);
    }
}
