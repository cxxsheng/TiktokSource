package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class Mix2BtnViewModel extends QViewModel {
    public static final /* synthetic */ int g = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(413));
    public final MutableLiveData<Boolean> b = new MutableLiveData<>(Boolean.FALSE);
    public final NextLiveData<String> c;
    public final NextLiveData<String> d;
    public final NextLiveData<Boolean> e;
    public final NextLiveData<Aweme> f;

    public Mix2BtnViewModel() {
        new NextLiveData();
        this.c = new NextLiveData<>();
        this.d = new NextLiveData<>();
        this.e = new NextLiveData<>();
        this.f = new NextLiveData<>();
    }
}
