package com.bytedance.android.shopping.visualsearch;

import X.C0DXA;
import X.C0WE7;
import X.C20628715h4;
import X.C20628815h5;
import X.C2271981DpZ;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.model.VisualSearchParam;
import com.bytedance.android.shopping.visualsearch.view.module.VisualSearchResultGroupModule;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes38.dex */
public final class VisualSearchResultFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public static final C20628815h5 Companion = new Object() { // from class: X.15h5
    };
    public Context ctx;
    public final QUIManager uiManager = new QUIManager();
    public final Lazy viewModel$delegate = C0DXA.LIZ(this, Reflection.getOrCreateKotlinClass(VisualSearchResultFragmentViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 481), 482), new ALambdaS873S0100000_42(this, 73));
    public final Lazy eventViewModel$delegate = C0DXA.LIZ(this, Reflection.getOrCreateKotlinClass(C2271981DpZ.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 481), 482), new ALambdaS873S0100000_42(this, 72));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/visualsearch/VisualSearchResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VisualSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    private final C2271981DpZ getEventViewModel() {
        return (C2271981DpZ) this.eventViewModel$delegate.getValue();
    }

    private final VisualSearchResultFragmentViewModel getViewModel() {
        return (VisualSearchResultFragmentViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (this.ctx == null) {
            Context context = super.getContext();
            Context contextPluginContext = null;
            if (context != null) {
                contextPluginContext = PluginResourcesKt.pluginContext(context, true);
            }
            this.ctx = contextPluginContext;
        }
        return this.ctx;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        getEventViewModel().Yk1("click_blank");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        VisualSearchParam visualSearchParam;
        super.onActivityCreated(bundle);
        QUIManager qUIManager = this.uiManager;
        Bundle arguments = getArguments();
        VisualSearchParam visualSearchParam2 = null;
        if (arguments != null) {
            visualSearchParam = (VisualSearchParam) arguments.getParcelable("argument_param");
        } else {
            visualSearchParam = null;
        }
        if (visualSearchParam instanceof VisualSearchParam) {
            visualSearchParam2 = visualSearchParam;
        }
        qUIManager.bind(VisualSearchResultGroupModule.class, new C20628715h4(visualSearchParam2));
        QLiveData<C0WE7<Unit>> qLiveData = getViewModel().n;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 103);
        qLiveData.observe(viewLifecycleOwner, new Observer<C0WE7<? extends T>>(aLambdaS926S0100000_42) { // from class: X.0WH1
            public final Function1<T, Unit> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS926S0100000_42, "onActionUnhandledContent");
                this.a = aLambdaS926S0100000_42;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C0WE7 c0we7 = (C0WE7) obj;
                if (c0we7 != null && !c0we7.LIZIZ) {
                    c0we7.LIZIZ = true;
                    T t2 = c0we7.LIZ;
                    if (t2 != null) {
                        this.a.invoke(t2);
                    }
                }
            }
        });
        QLiveData<C0WE7<String>> qLiveData2 = getViewModel().o;
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        final ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 104);
        qLiveData2.observe(viewLifecycleOwner2, new Observer<C0WE7<? extends T>>(aLambdaS926S0100000_422) { // from class: X.0WH1
            public final Function1<T, Unit> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS926S0100000_422, "onActionUnhandledContent");
                this.a = aLambdaS926S0100000_422;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C0WE7 c0we7 = (C0WE7) obj;
                if (c0we7 != null && !c0we7.LIZIZ) {
                    c0we7.LIZIZ = true;
                    T t2 = c0we7.LIZ;
                    if (t2 != null) {
                        this.a.invoke(t2);
                    }
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.uiManager;
        VisualSearchResultGroupModule visualSearchResultGroupModule = new VisualSearchResultGroupModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(visualSearchResultGroupModule, contextRequireContext, this);
        return this.uiManager.rootView();
    }
}
