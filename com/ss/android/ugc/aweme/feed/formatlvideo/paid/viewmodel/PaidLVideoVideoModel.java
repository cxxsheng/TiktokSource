package com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel;

import X.C09EO;
import Y.AConsumerS92S0100000_4;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.network.FeedPaidLongVideoApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PaidLVideoVideoModel extends QViewModel {
    public Disposable a;
    public boolean b;
    public final QLiveData<Pair<Boolean, Boolean>> c = new QLiveData<>();
    public final MutableLiveData<C09EO> d = new MutableLiveData<>();
    public final QLiveData<Aweme> e = new QLiveData<>();
    public final QLiveData<Boolean> f = new QLiveData<>();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        this.b = false;
    }

    public final void Yk1(String albumId) {
        String str;
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        C09EO value = this.d.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, albumId) && !this.b) {
            this.b = true;
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            FeedPaidLongVideoApi.LIZ.getClass();
            FeedPaidLongVideoApi value2 = FeedPaidLongVideoApi.Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "<get-api>(...)");
            this.a = SchedulerUtilKt.io2main(value2.getPayLVideoPlayDone(albumId)).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS130S1100000_4(this, albumId, 5), 16), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 207), 16));
        }
    }
}
