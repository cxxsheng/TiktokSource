package com.ss.android.ugc.aweme.profile.model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.UnPeekLiveData;
import java.util.List;

/* loaded from: classes5.dex */
public class ProfileShareAwemeListViewModel extends ViewModel {
    public MutableLiveData<List<Aweme>> awemeListLiveData = new MutableLiveData<>();
    public String[] awemeAidList = null;
    public UnPeekLiveData<List<Aweme>> awemePostListLiveEvent = new UnPeekLiveData<>();

    public ProfileShareAwemeListViewModel() {
        this.awemeListLiveData.setValue(null);
        this.awemePostListLiveEvent.setValue(null);
    }
}
