package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import X.AbstractC2372409Bf;
import X.C1224900hs5;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class QViewPager2Fragment extends AbstractC2372409Bf implements QViewModelOwner {
    public final QUIManager e = new QUIManager();
    public QUIModule f;
    public Function1<? super QUIManager, Unit> g;

    @Override // X.AbstractC2372409Bf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/kiwi/viewpager/internal/QViewPager2Fragment";
    }

    @Override // X.AbstractC2372409Bf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "QViewPager2Fragment";
    }

    public static final class EmptyUIModule extends QUIModule {
        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "QViewPager2Fragment$EmptyUIModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            return null;
        }

        public EmptyUIModule() {
            super(-1, null);
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new FrameLayout(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Function1<? super QUIManager, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(this.e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        QUIManager qUIManager = this.e;
        QUIModule qUIModule = this.f;
        Intrinsics.checkNotNull(qUIModule);
        qUIManager.unbind(qUIModule.getClass());
    }

    @Override // X.AbstractC2372409Bf
    public final void onPageSelected() {
        ((C1224900hs5) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(C1224900hs5.class)).e.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        ((C1224900hs5) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(C1224900hs5.class)).b.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ((C1224900hs5) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(C1224900hs5.class)).a.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ((C1224900hs5) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(C1224900hs5.class)).c.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((C1224900hs5) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(C1224900hs5.class)).d.setValue(Boolean.TRUE);
    }

    @Override // X.AbstractC2372409Bf
    public final void uV() {
        ((C1224900hs5) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(C1224900hs5.class)).f.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f == null) {
            this.f = new EmptyUIModule();
        }
        QUIManager qUIManager = this.e;
        QUIModule qUIModule = this.f;
        Intrinsics.checkNotNull(qUIModule);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        qUIManager.init(qUIModule, context, this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager qUIManager = this.e;
        QUIModule qUIModule = this.f;
        Intrinsics.checkNotNull(qUIModule);
        qUIManager.bind(qUIModule.getClass(), this.c);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.e.rootView();
    }
}
