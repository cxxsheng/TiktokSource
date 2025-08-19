package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes15.dex */
public class SearchObserver implements Observer<Integer> {
    public boolean isFirstVisible = true;
    public SearchStateListener listener;

    public final void LIZ(SearchStateListener searchStateListener) {
        this.listener = searchStateListener;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 5) {
                this.listener.LIZIZ();
                return;
            }
            if (num.intValue() == 6) {
                this.listener.onPageResume();
                return;
            }
            if (num.intValue() == 3) {
                this.listener.LIZ(false);
            } else if (this.isFirstVisible) {
                this.isFirstVisible = false;
            } else {
                this.listener.LIZ(true);
            }
        }
    }
}
