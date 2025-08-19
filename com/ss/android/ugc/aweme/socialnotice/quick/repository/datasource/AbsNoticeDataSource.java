package com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource;

import X.C14G8;
import X.C20277214Fr;
import X.InterfaceC2240921CgZ;
import X.InterfaceC2240971Cge;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsNoticeDataSource<T extends C14G8> {
    public final int LIZ;
    public final int LIZIZ;
    public boolean LIZLLL;
    public String LJ;
    public Disposable LJFF;
    public InterfaceC2240971Cge<T> LJI;
    public T LJII;
    public int LIZJ = 1;
    public final List<InterfaceC2240921CgZ<T>> LJIIIIZZ = new ArrayList();

    public abstract String LJFF();

    public boolean LIZIZ() {
        String str;
        boolean z = false;
        this.LIZLLL = false;
        Disposable disposable = this.LJFF;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LJFF;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelFetch detailType: ");
        sb.append(this.LIZ);
        sb.append(" type: ");
        sb.append(LJFF());
        sb.append(" reqSubType: ");
        sb.append(this.LJ);
        sb.append(' ');
        if (z) {
            str = "success";
        } else {
            str = "none";
        }
        sb.append(str);
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        return z;
    }

    public final void LIZ(InterfaceC2240921CgZ processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ((ArrayList) this.LJIIIIZZ).add(processor);
    }

    public final Single<List<BaseNotice>> LIZLLL(Single<T> single) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Single map = single.map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 442), 31));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Single LIZJ(Single single) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Single singleTimeout = single.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(10L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleTimeout, "timeout(...)");
        return singleTimeout;
    }

    public final Disposable LJ(Single<List<BaseNotice>> single) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Disposable disposableSubscribe = single.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 443), 94), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 444), 94));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public AbsNoticeDataSource(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
