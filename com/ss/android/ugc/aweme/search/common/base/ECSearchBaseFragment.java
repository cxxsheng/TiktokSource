package com.ss.android.ugc.aweme.search.common.base;

import X.C1199480hD5;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes20.dex */
public abstract class ECSearchBaseFragment<VM extends ViewModel> extends Fragment implements QViewModelOwner, SceneInterface {
    public boolean c;
    public final Lazy d;
    public final QUIManager e;
    public final Lazy f;
    public boolean g;
    public QUIModule h;

    public abstract QUIModule createRootModule(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.c = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Object objCreateFailure;
        super.onDestroy();
        this.c = false;
        QUIModule qUIModule = this.h;
        if (qUIModule != null) {
            try {
                this.e.unbind(qUIModule.getClass());
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ba.ecs114", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = false;
    }

    public ECSearchBaseFragment(KClass<VM> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.d = FragmentViewModelLazyKt.createViewModelLazy(this, clazz, new ALambdaS857S0100000_26((ECSearchBaseFragment) this, 799), new ALambdaS857S0100000_26((ECSearchBaseFragment) this, 800));
        this.e = new QUIManager();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((ECSearchBaseFragment) this, 798));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = true;
        this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.g) {
            QUIManager qUIManager = this.e;
            QUIModule qUIModuleCreateRootModule = createRootModule(inflater, viewGroup);
            this.h = qUIModuleCreateRootModule;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C1199480hD5.LIZ(qUIManager, qUIModuleCreateRootModule, contextRequireContext, this);
            this.g = true;
        }
        return this.e.rootView();
    }
}
