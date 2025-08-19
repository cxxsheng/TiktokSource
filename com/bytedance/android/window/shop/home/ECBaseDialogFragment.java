package com.bytedance.android.window.shop.home;

import X.C0NMK;
import X.C337620D5h;
import X.C608830Nna;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.window.base.shop.ECStoreBottomDialog;
import com.bytedance.android.shopping.api.event.RouteToHomepageMallEvent;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class ECBaseDialogFragment<VM extends ViewModel> extends DialogFragment implements QViewModelOwner, SceneInterface {
    public final Lazy bindModuleForOnlyOnce$delegate;
    public boolean flagDisplayed;
    public boolean hasInflate;
    public QUIModule rootModule;
    public Uri schema;
    public final QUIManager uiManager;
    public final Lazy viewModel$delegate;

    public abstract QUIModule createRootModule(LayoutInflater layoutInflater, ViewGroup viewGroup);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/ECBaseDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECBaseDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public final Uri getSchema() {
        return this.schema;
    }

    private final Unit getBindModuleForOnlyOnce() {
        this.bindModuleForOnlyOnce$delegate.getValue();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        this.flagDisplayed = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public final VM getViewModel() {
        return (VM) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        IFragmentDispatcher fragmentDispatcher;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onDestroy(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        super.onDestroyView();
        QUIModule qUIModule = this.rootModule;
        if (qUIModule != null) {
            this.uiManager.unbind(qUIModule.getClass());
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C608830Nna.LIZ.remove(Integer.valueOf(activity.hashCode()));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C608830Nna.LIZIZ.remove(Integer.valueOf(activity2.hashCode()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        IFragmentDispatcher fragmentDispatcher;
        super.onPause();
        View viewRootView = this.uiManager.rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout rootView = (FrameLayout) viewRootView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onPause(this, rootView);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        int i;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (this.flagDisplayed) {
                i = R.style.__res_0x7f120768;
            } else {
                i = R.style.__res_0x7f120766;
            }
            window.setWindowAnimations(i);
        }
        super.onStart();
        if (!this.flagDisplayed) {
            this.flagDisplayed = true;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        IFragmentDispatcher fragmentDispatcher;
        super.onStop();
        View viewRootView = this.uiManager.rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout rootView = (FrameLayout) viewRootView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onStop(this, rootView);
        }
    }

    public final void setSchema(Uri uri) {
        this.schema = uri;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseProductFeedPageEvent(RouteToHomepageMallEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new ECStoreBottomDialog(contextRequireContext, R.style.__res_0x7f12046c);
    }

    public ECBaseDialogFragment(KClass<VM> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, clazz, new ALambdaS845S0100000_14((ECBaseDialogFragment) this, 621), new ALambdaS845S0100000_14((ECBaseDialogFragment) this, 622));
        this.uiManager = new QUIManager();
        this.bindModuleForOnlyOnce$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14((ECBaseDialogFragment) this, 620));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("entrance_info");
        } else {
            string = null;
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(string);
        if (jSONObjectLJIJI != null && activity != null) {
            C608830Nna.LIZ.put(Integer.valueOf(activity.hashCode()), jSONObjectLJIJI);
        }
        FragmentActivity activity2 = getActivity();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("ec_shop_inner_info");
        }
        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(string2);
        if (jSONObjectLJIJI2 != null && activity2 != null) {
            C608830Nna.LIZIZ.put(Integer.valueOf(activity2.hashCode()), jSONObjectLJIJI2);
        }
    }

    private final QUIModule innerCreateRootModule(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        QUIModule qUIModuleCreateRootModule = createRootModule(layoutInflater, viewGroup);
        this.rootModule = qUIModuleCreateRootModule;
        return qUIModuleCreateRootModule;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getBindModuleForOnlyOnce();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.hasInflate) {
            QUIManager qUIManager = this.uiManager;
            QUIModule qUIModuleInnerCreateRootModule = innerCreateRootModule(inflater, viewGroup);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0NMK.LIZ(qUIManager, qUIModuleInnerCreateRootModule, contextRequireContext, this);
            this.hasInflate = true;
        }
        return this.uiManager.rootView();
    }
}
