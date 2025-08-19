package com.ss.android.ugc.aweme.ml.video.viewmodel;

import X.C952780anB;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.network.EpisodeMetaApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS73S1000000_22;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class EpisodeMetaViewModel extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public Disposable a;
    public final QLiveData<C952780anB> b = new QLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
    }

    /* loaded from: classes20.dex */
    public static final class Companion {
        public static EpisodeMetaViewModel LIZ(Fragment fragment) {
            if (fragment == null || fragment.getActivity() == null) {
                return null;
            }
            return (EpisodeMetaViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(EpisodeMetaViewModel.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment, 430), 431), null).getValue();
        }
    }

    public final void Yk1(String albumId, String episodeId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        EpisodeMetaApi.LIZ.getClass();
        EpisodeMetaApi value = EpisodeMetaApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        this.a = value.getEpisodeMeta(albumId, episodeId).map(new AFunctionS465S0100000_33(new ALambdaS73S1000000_22(episodeId, 5), 13)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 486), 61), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(450), 61));
    }
}
