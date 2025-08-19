package com.ss.android.ugc.aweme.teen.homepage.content_preference;

import Y.ACallableS123S0200000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.homepage.api.TeenHomeApi;
import com.ss.android.ugc.aweme.teen.homepage.model.ContentPreferWeightState;
import com.ss.android.ugc.aweme.teen.homepage.model.TeenContentPreferWeightStateResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TeenContentPreferenceViewModel extends ViewModel {
    public static final Keva c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_content_preference", 0);
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.dispose();
    }

    public final void Yk1() {
        Observable<TeenContentPreferWeightStateResponse> observableObserveOn = TeenHomeApi.LIZ.getContentPreferWeightState().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<TeenContentPreferWeightStateResponse, Unit> function1 = new Function1<TeenContentPreferWeightStateResponse, Unit>() { // from class: com.ss.android.ugc.aweme.teen.homepage.content_preference.TeenContentPreferenceViewModel$fetchContentPreferenceData$disposable$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TeenContentPreferWeightStateResponse teenContentPreferWeightStateResponse) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                TeenContentPreferWeightStateResponse teenContentPreferWeightStateResponse2 = teenContentPreferWeightStateResponse;
                if (teenContentPreferWeightStateResponse2.status_code == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("【内容偏好】从 Server 拉取数据成功，内容偏好权重状态=");
                    ContentPreferWeightState data = teenContentPreferWeightStateResponse2.getData();
                    Boolean boolValueOf3 = null;
                    if (data != null) {
                        boolValueOf = Boolean.valueOf(data.isUpdated());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    CrashlyticsWrapper.log(3, "TeenContentPreferenceViewModel", StringBuilderCache.release(sb));
                    TeenContentPreferenceViewModel teenContentPreferenceViewModel = this.this$0;
                    ContentPreferWeightState data2 = teenContentPreferWeightStateResponse2.getData();
                    if (data2 != null) {
                        boolValueOf2 = Boolean.valueOf(data2.isUpdated());
                    } else {
                        boolValueOf2 = null;
                    }
                    teenContentPreferenceViewModel.a.setValue(boolValueOf2);
                    TeenContentPreferenceViewModel teenContentPreferenceViewModel2 = this.this$0;
                    ContentPreferWeightState data3 = teenContentPreferWeightStateResponse2.getData();
                    if (data3 != null) {
                        boolValueOf3 = Boolean.valueOf(data3.isUpdated());
                    }
                    teenContentPreferenceViewModel2.getClass();
                    Task.callInBackground(new ACallableS123S0200000_28(teenContentPreferenceViewModel2, boolValueOf3, 23));
                }
                return Unit.INSTANCE;
            }
        };
        Consumer<? super TeenContentPreferWeightStateResponse> consumer = new Consumer(function1) { // from class: X.022v
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final TeenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2 teenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2 = (TeenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.teen.homepage.content_preference.TeenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("【内容偏好】从 Server 拉取数据失败, ");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(3, "TeenContentPreferenceViewModel", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        this.b.add(observableObserveOn.subscribe(consumer, new Consumer(teenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2) { // from class: X.022v
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(teenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2, "function");
                this.a = teenContentPreferenceViewModel$fetchContentPreferenceData$disposable$2;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        }));
    }
}
