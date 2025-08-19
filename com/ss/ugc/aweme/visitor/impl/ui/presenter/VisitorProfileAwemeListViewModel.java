package com.ss.ugc.aweme.visitor.impl.ui.presenter;

import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes2.dex */
public final class VisitorProfileAwemeListViewModel extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public String b = "";
    public final MutableLiveData<List<Aweme>> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.dispose();
    }

    public final void refresh() {
        this.b = "";
        this.a.add(VisitorNetworkApi.LIZ.fetchDiggAwemeList("", 15).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1182), 109), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1183), 109)));
    }

    public final void Yk1(Function1<? super List<? extends Aweme>, Unit> function1) {
        VisitorNetworkApi.Companion companion = VisitorNetworkApi.LIZ;
        String str = this.b;
        if (str == null) {
            str = "";
        }
        this.a.add(companion.fetchDiggAwemeList(str, 15).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (VisitorProfileAwemeListViewModel) function1, (Function1<? super List<? extends Aweme>, Unit>) 278), 109), new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (VisitorProfileAwemeListViewModel) function1, (Function1<? super List<? extends Aweme>, Unit>) 279), 109)));
    }
}
