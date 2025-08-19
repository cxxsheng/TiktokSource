package com.bytedance.ies.sdk.widgets.inflater;

import android.content.Context;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;

/* loaded from: classes39.dex */
public final class AsyncLayoutInflater implements IAsyncInflater {
    public androidx.asynclayoutinflater.view.AsyncLayoutInflater realInflater;

    public AsyncLayoutInflater(Context context) {
        this.realInflater = new androidx.asynclayoutinflater.view.AsyncLayoutInflater(context);
    }

    @Override // com.bytedance.ies.sdk.widgets.inflater.IAsyncInflater
    public void inflate(int i, ViewGroup viewGroup, AsyncLayoutInflater.OnInflateFinishedListener onInflateFinishedListener) {
        this.realInflater.LIZ(i, viewGroup, onInflateFinishedListener);
    }
}
