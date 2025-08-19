package com.ss.android.ugc.aweme.c2recommend.vm;

import Y.AConsumerS112S0100000_25;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.c2recommend.api.C2RecHeaderSearchApi;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class C2HeaderVM extends ViewModel {
    public int b;
    public long e;
    public Disposable f;
    public final MutableLiveData<Integer> a = new MutableLiveData<>(0);
    public final MutableLiveData<Word> c = new MutableLiveData<>(null);
    public final MutableLiveData<Boolean> d = new MutableLiveData<>(Boolean.FALSE);

    public final void Yk1(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (System.currentTimeMillis() - this.e <= 5000) {
            return;
        }
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            MutableLiveData<Word> mutableLiveData = this.c;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            if (!Intrinsics.areEqual((Object) null, mutableLiveData.getValue())) {
                mutableLiveData.setValue(null);
                return;
            }
            return;
        }
        this.e = System.currentTimeMillis();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        C2RecHeaderSearchApi.SearchApi searchApi = C2RecHeaderSearchApi.LIZ;
        this.f = RxExtKt.LIZ(C2RecHeaderSearchApi.LIZ.sugWordsObservable("90612", null)).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 52), 29), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 53), 29));
    }
}
