package com.ss.android.ugc.aweme.discover.model;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes15.dex */
public final class AISearchBarStateViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public Integer preSearchBarState;
    public final NextLiveData<Integer> curPageState = new NextLiveData<>();
    public final NextLiveData<String> searchIdUpdate = new NextLiveData<>();
    public final NextLiveData<Integer> lastSwipeState = new NextLiveData<>();
    public final NextLiveData<Integer> _searchBarState = new NextLiveData<>();

    public final NextLiveData<Integer> Yk1() {
        return this.curPageState;
    }

    public final NextLiveData<Integer> Zk1() {
        return this.lastSwipeState;
    }

    public final Integer al1() {
        return this.preSearchBarState;
    }

    public final NextLiveData bl1() {
        return this._searchBarState;
    }

    public final NextLiveData<String> cl1() {
        return this.searchIdUpdate;
    }

    public static final class Companion {
        @JvmStatic
        public static AISearchBarStateViewModel LIZ(FragmentActivity fragmentActivity) {
            if (fragmentActivity == null) {
                return new AISearchBarStateViewModel();
            }
            return (AISearchBarStateViewModel) ViewModelProviders.of(fragmentActivity).get(AISearchBarStateViewModel.class);
        }
    }

    public final void dl1(int i) {
        this.preSearchBarState = this._searchBarState.getValue();
        this._searchBarState.setValue(Integer.valueOf(i));
    }
}
