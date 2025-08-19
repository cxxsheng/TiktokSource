package com.ss.android.ugc.aweme.teen.homepage.api.viewmodel;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes22.dex */
public class ScrollSwitchViewModel extends BaseScrollSwitchViewModel {
    public static final Companion Companion = new Companion();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f12977m = new MutableLiveData<>(1);

    public final LiveData<Integer> getScreenOrientation() {
        return this.f12977m;
    }

    public final void setScreenOrientation(int i) {
        this.f12977m.setValue(Integer.valueOf(i));
    }

    /* loaded from: classes13.dex */
    public static final class Companion {
        @JvmStatic
        public final ScrollSwitchViewModel get(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return (ScrollSwitchViewModel) new ViewModelProvider(activity, new ViewModelProvider.Factory() { // from class: X.0X0L
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new ScrollSwitchViewModel();
                }
            }).get(ScrollSwitchViewModel.class);
        }
    }
}
