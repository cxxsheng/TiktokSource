package com.bytedance.android.livesdk.viewmodel;

import X.C1487670ohu;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class CommonGuideViewModel extends ViewModel {
    public final C1487670ohu a;
    public Disposable b;
    public final CompositeDisposable c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (!this.c.isDisposed()) {
            this.c.dispose();
        }
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public CommonGuideViewModel() {
        C1487670ohu c1487670ohu = new C1487670ohu();
        this.a = c1487670ohu;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        compositeDisposable.add(RxUtilKt.LIZLLL(c1487670ohu.LIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1171), 564)));
    }
}
