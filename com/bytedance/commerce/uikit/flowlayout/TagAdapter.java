package com.bytedance.commerce.uikit.flowlayout;

import X.C0O3M;
import android.view.View;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class TagAdapter<T> {
    public C0O3M onDataChangedListener;
    public final HashSet<Integer> selectedList = new HashSet<>();
    public List<? extends T> tagData;

    public abstract View getView(FlowLayout flowLayout, int i, T t2);

    public void onSelected(int i, View view) {
    }

    public final boolean setSelected(int i, T t2) {
        return false;
    }

    public void unSelected(int i, View view) {
    }

    public final HashSet<Integer> getSelectedList() {
        return this.selectedList;
    }

    private final void notifyDataChanged() {
        C0O3M c0o3m = this.onDataChangedListener;
        if (c0o3m != null) {
            c0o3m.onChanged();
        }
    }

    public final int getCount() {
        List<? extends T> list = this.tagData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setOnDataChangedListener(C0O3M c0o3m) {
        this.onDataChangedListener = c0o3m;
    }

    public TagAdapter(List<? extends T> list) {
        this.tagData = list;
    }

    public final T getItem(int i) {
        List<? extends T> list = this.tagData;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    public final void setSelectedList(HashSet<Integer> hashSet) {
        this.selectedList.clear();
        if (hashSet != null) {
            this.selectedList.addAll(hashSet);
        }
        notifyDataChanged();
    }
}
