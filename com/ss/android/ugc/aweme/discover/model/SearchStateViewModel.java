package com.ss.android.ugc.aweme.discover.model;

import X.C893080Ytz;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.HashMap;

/* loaded from: classes15.dex */
public class SearchStateViewModel extends ViewModel {
    public MutableLiveData<Integer> searchState = new MutableLiveData<>();
    public boolean hasSearchContainerCreated = false;
    public HashMap<String, Boolean> hasTabSearchFragmentCreated = new HashMap<>();

    public static SearchStateViewModel Yk1(FragmentActivity fragmentActivity) {
        return (SearchStateViewModel) C893080Ytz.LIZIZ(fragmentActivity, false).get(SearchStateViewModel.class);
    }
}
