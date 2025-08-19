package com.ss.android.ugc.aweme.teen.base.extensions;

import Y.AConsumerS112S0100000_25;
import android.widget.RemoteViews;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ObservableExtKt {
    public static final void LIZ(Observable<TeenCollectAlbumsResponse> observable, Function1<? super Boolean, Unit> handleResponse) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(handleResponse, "handleResponse");
        observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(handleResponse, (Function1<? super RemoteViews, Unit>) 218), 122), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(561), 122));
    }
}
