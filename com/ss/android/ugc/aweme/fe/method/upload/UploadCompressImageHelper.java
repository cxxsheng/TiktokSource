package com.ss.android.ugc.aweme.fe.method.upload;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS14S1100100_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UploadCompressImageHelper {
    public final String LIZ;
    public final CompositeDisposable LIZIZ;
    public String LIZJ;

    public UploadCompressImageHelper() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadImage_");
        sb.append(hashCode());
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = new CompositeDisposable();
    }

    public final void LIZ(long j, String photoPath, WeakHandler handler, String hostUrl) {
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
        this.LIZIZ.add(Observable.just(photoPath).subscribeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) new ALambdaS137S1100000_12(this, photoPath, 21), 10)).map(new AFunctionS445S0100000_12((Function1) new ALambdaS14S1100100_12(this, photoPath, j, 1), 10)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS94S1200000_12(this, handler, hostUrl, 11), 35), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(this, 341), 35)));
    }
}
