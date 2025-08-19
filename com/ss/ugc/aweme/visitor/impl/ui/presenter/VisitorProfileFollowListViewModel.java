package com.ss.ugc.aweme.visitor.impl.ui.presenter;

import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes2.dex */
public final class VisitorProfileFollowListViewModel extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public String b = "";
    public final MutableLiveData<List<User>> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<LogPbBean> h = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.dispose();
    }

    public final void loadMore() {
        VisitorNetworkApi.Companion companion = VisitorNetworkApi.LIZ;
        String str = this.b;
        if (str == null) {
            str = "";
        }
        this.a.add(companion.fetchFollowAuthorList(str, 15).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1184), 110), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1185), 110)));
    }

    public final void refresh() {
        this.b = "";
        this.a.add(VisitorNetworkApi.LIZ.fetchFollowAuthorList("", 15).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1186), 110), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1187), 110)));
    }
}
