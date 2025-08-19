package com.ss.android.ugc.aweme.choosemusic.adapter;

import X.C1DQ3;
import X.C409950Fva;
import X.C409960Fvb;
import android.util.LongSparseArray;
import androidx.lifecycle.ViewModel;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public final class BulletMusicPlayHelper extends ViewModel {
    public static final C409960Fvb f = new C409960Fvb(-1, 0, 0);
    public final NextLiveData<Pair<C409960Fvb, String>> a = new NextLiveData<>();
    public final String b = GeckoXAdapter.INVALID_BUCKET_ID;
    public final C1DQ3 c = new C1DQ3(null);
    public final NextLiveData<C409950Fva> d = new NextLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 76));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Yk1(1);
        this.c.release();
    }

    public BulletMusicPlayHelper() {
        new LongSparseArray();
    }

    public final void Yk1(int i) {
        this.a.setValue(new Pair<>(new C409960Fvb(0, System.currentTimeMillis() - 0, i), this.b));
    }
}
