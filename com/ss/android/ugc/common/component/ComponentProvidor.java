package com.ss.android.ugc.common.component;

import android.util.SparseArray;

/* loaded from: classes23.dex */
public interface ComponentProvidor<T> {
    T getComponent(int i);

    SparseArray<T> getComponents();

    SparseArray<T> registerComponents();
}
