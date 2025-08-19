package com.ss.android.ugc.aweme.feed.vm;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* loaded from: classes23.dex */
public final class SearchVTagViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final NextLiveData<Pair<String, Boolean>> a = new NextLiveData<>();

    public final NextLiveData<Pair<String, Boolean>> getSearchVTagVisible() {
        return this.a;
    }

    public static final class Companion {
        @JvmStatic
        public final SearchVTagViewModel get(Fragment fragment) {
            if (fragment != null && fragment.getActivity() != null) {
                return (SearchVTagViewModel) ViewModelProviders.of(fragment).get(SearchVTagViewModel.class);
            }
            return null;
        }
    }
}
