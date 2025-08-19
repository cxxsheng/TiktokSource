package com.ss.android.ugc.aweme.discover.model;

import X.C1175830gaw;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchRequestStateViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final Set<OnRefreshListener> mOnRefreshListeners = new LinkedHashSet();

    public interface OnRefreshListener {
        void LIZ(int i);
    }

    public final void Yk1(C1175830gaw onRefreshListener) {
        Intrinsics.checkNotNullParameter(onRefreshListener, "onRefreshListener");
        this.mOnRefreshListeners.add(onRefreshListener);
    }

    public static final class Companion {
        @JvmStatic
        public static SearchRequestStateViewModel LIZ(FragmentActivity fragmentActivity) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            return (SearchRequestStateViewModel) ViewModelProviders.of(fragmentActivity).get(SearchRequestStateViewModel.class);
        }
    }

    public final void Zk1(int i) {
        Iterator<OnRefreshListener> it = this.mOnRefreshListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i);
        }
    }
}
