package com.ss.android.ugc.aweme.longvideo.vm;

import X.C1366190lXy;
import X.C2337008yz;
import X.C2337708z6;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class LongVideoFeedItemFragmentVM extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public boolean g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(710));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(709));
    public final QLiveData<Boolean> c = new QLiveData<>();
    public final NextLiveData<C2337008yz> d = new NextLiveData<>();
    public final NextLiveData<C1366190lXy> e = new NextLiveData<>();
    public final NextLiveData<C2337708z6> f = new NextLiveData<>();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(711));

    public final QLiveData<Boolean> Yk1() {
        return (QLiveData) this.b.getValue();
    }

    public final QLiveData<Boolean> Zk1() {
        return (QLiveData) this.a.getValue();
    }
}
