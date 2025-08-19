package com.ss.android.ugc.aweme.challenge.ui;

import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.challenge.api.SimilarChallengeSearchApi;
import com.ss.android.ugc.aweme.challenge.model.SearchChallenge;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class SimilarChallengeViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final List<SearchChallenge> a = new ArrayList();
    public final MutableLiveData<Integer> b;
    public final MutableLiveData<Integer> c;
    public Disposable d;
    public long e;
    public String f;

    public SimilarChallengeViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.f = "";
    }

    public final void Yk1() {
        if (this.e == 0) {
            this.b.setValue(3);
        } else {
            this.b.setValue(7);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable;
        super.onCleared();
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
    }

    public final void loadData(String str) {
        SimilarChallengeSearchApi.RealApi realApi = SimilarChallengeSearchApi.LIZ;
        this.d = SimilarChallengeSearchApi.LIZ(this.e, str, this.f).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 15), 16), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 16), 16));
    }
}
