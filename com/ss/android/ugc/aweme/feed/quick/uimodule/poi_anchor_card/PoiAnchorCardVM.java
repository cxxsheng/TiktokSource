package com.ss.android.ugc.aweme.feed.quick.uimodule.poi_anchor_card;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class PoiAnchorCardVM extends QViewModel {
    public final List<Disposable> a = new ArrayList();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(497));

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        cancel();
    }

    public final void cancel() {
        for (Disposable disposable : this.a) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
    }
}
