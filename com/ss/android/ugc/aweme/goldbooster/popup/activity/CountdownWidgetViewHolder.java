package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.InterfaceC1144460fmL;
import X.InterfaceC1145050fnI;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeServerTimeServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.popup.CountdownWidget;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CountdownWidgetViewHolder implements InterfaceC1144460fmL {
    public final CountdownWidget LIZ;
    public final InterfaceC1145050fnI LIZIZ;
    public Disposable LIZJ;

    @Override // X.InterfaceC1144460fmL
    public final void onDismiss() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1144460fmL
    public final View LIZ() {
        DowngradeServerTimeServiceImpl.LIZJ().getServerTime();
        return null;
    }

    @Override // X.InterfaceC1144460fmL
    public final void onShow() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = Observable.interval(0L, 1L, TimeUnit.SECONDS, Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 113), 67), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(384), 67));
    }

    public CountdownWidgetViewHolder(Context context, CountdownWidget countdownWidget, InterfaceC1145050fnI popup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(countdownWidget, "countdownWidget");
        Intrinsics.checkNotNullParameter(popup, "popup");
        this.LIZ = countdownWidget;
        this.LIZIZ = popup;
    }
}
