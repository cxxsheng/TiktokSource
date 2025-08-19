package com.ss.android.ugc.aweme.tools.cutsamemv.detail;

import X.C19815812Yf;
import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes2.dex */
public final class DetailViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(646));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(645));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(958));
    public boolean d;
    public long e;
    public int f;
    public final MutableLiveData<C19815812Yf> g;
    public final MutableLiveData h;
    public final MutableLiveData<Boolean> i;

    public final MutableLiveData<NewMvItem> Yk1() {
        return (MutableLiveData) this.b.getValue();
    }

    public DetailViewModel() {
        MutableLiveData<C19815812Yf> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.i = new MutableLiveData<>();
    }

    public final void Zk1() {
        ((MvApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", MvApi.class, 1202, null)).getVideoCutComplianceInfoObservable("douyin_dl_lv2_tr").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 697), 78), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 698), 78));
    }
}
