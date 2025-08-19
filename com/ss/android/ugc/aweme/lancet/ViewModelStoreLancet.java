package com.ss.android.ugc.aweme.lancet;

import androidx.lifecycle.ViewModel;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public class ViewModelStoreLancet {
    public final void clear() {
        synchronized (This.get()) {
            Origin.callVoid();
        }
    }

    public final ViewModel get(String str) {
        ViewModel viewModel;
        synchronized (This.get()) {
            viewModel = (ViewModel) Origin.call();
        }
        return viewModel;
    }

    public final void put(String str, ViewModel viewModel) {
        synchronized (This.get()) {
            Origin.callVoid();
        }
    }
}
