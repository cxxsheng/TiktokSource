package com.ss.android.ugc.aweme.teen.homepage.api.viewmodel;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes22.dex */
public final class MainPageDataViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Aweme> g = new MutableLiveData<>();
    public final MutableLiveData<Aweme> h = new MutableLiveData<>();

    public final MutableLiveData<Aweme> getCurrentAweme() {
        return this.h;
    }

    public final MutableLiveData<Aweme> getFeedConsumeContent() {
        return this.g;
    }

    public final LiveData<Boolean> getHasHotContent() {
        return this.f;
    }

    public final LiveData<String> getRefreshTab() {
        return this.b;
    }

    public final LiveData<String> getRefreshTabEnd() {
        return this.c;
    }

    public final LiveData<String> getRepeatClickTab() {
        return this.d;
    }

    public final LiveData<Boolean> getShowToRecommendGuide() {
        return this.e;
    }

    public final LiveData<Boolean> getTopLeftBallAnimateVisible() {
        return this.a;
    }

    public final void hasHotContent(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void refreshTab(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.b.setValue(tabName);
    }

    public final void refreshTabEnd(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.c.setValue(tabName);
    }

    public final void repeatClickTab(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.d.setValue(tabName);
    }

    public final void setCurrentAweme(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.h.setValue(aweme);
    }

    public final void showToRecommendGuide(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    public final void visibleTopLeftBallAnimate(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }

    public static final class Companion {
        @JvmStatic
        public final MainPageDataViewModel get(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return (MainPageDataViewModel) new ViewModelProvider(activity, new ViewModelProvider.Factory() { // from class: X.0jpV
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
                    return new MainPageDataViewModel();
                }
            }).get(MainPageDataViewModel.class);
        }
    }
}
