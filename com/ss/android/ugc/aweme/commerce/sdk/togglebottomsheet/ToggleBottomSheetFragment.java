package com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet;

import X.C0BMU;
import X.C0DZE;
import X.C0DZF;
import X.C618600O7z;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment;
import com.ss.android.ugc.aweme.commerce.sdk.widget.CompatFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public abstract class ToggleBottomSheetFragment extends BottomSheetDialogFragment implements JediView, ViewModelFactoryOwner<C0BMU>, SceneInterface {
    public static final C0DZE Companion = new Object() { // from class: X.0DZE
    };
    public Function0<Boolean> backCB;
    public boolean closeMethodEventLogged;
    public boolean hide;
    public BottomSheetBehavior<View> mBehavior;
    public boolean mPageActive;
    public View mSheetView;
    public C0BMU viewModelFactory = new C0BMU();
    public final Lazy designBottomSheet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1065));
    public boolean scrollEnable = true;
    public int backgroundResId = R.color.transparent;
    public LinkedList<C0DZF> onExpendStateChangedListeners = new LinkedList<>();

    public abstract int getDialogLayoutId();

    public Integer getHeight() {
        return null;
    }

    public int getInitialState() {
        return 3;
    }

    public abstract int getLayoutId();

    public Integer getPeekHeightImpl() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/togglebottomsheet/ToggleBottomSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ToggleBottomSheetFragment";
    }

    public abstract String getTAG();

    public void onDialogDismiss() {
    }

    public void onDialogStateChanged(int i) {
    }

    public void onDown() {
    }

    public void onOffset(float f) {
    }

    public boolean skipCollapsed() {
        return true;
    }

    public void stateChange(boolean z) {
    }

    public void whenRenderReady(int i) {
    }

    public final boolean getCloseMethodEventLogged() {
        return this.closeMethodEventLogged;
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public /* bridge */ /* synthetic */ ViewModelProvider.Factory getViewModelFactory() {
        return this.viewModelFactory;
    }

    public final BottomSheetBehavior<View> possibleBehavior() {
        return this.mBehavior;
    }

    public final View possibleSheet() {
        return this.mSheetView;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final C0BMU getViewModelFactory() {
        return this.viewModelFactory;
    }

    public final View getDesignBottomSheet() {
        return (View) this.designBottomSheet$delegate.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    private final void initDialog() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(this.backgroundResId);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment.initDialog.1
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(final DialogInterface dialogInterface) {
                    CompatFrameLayout compatFrameLayout;
                    View designBottomSheet = ToggleBottomSheetFragment.this.getDesignBottomSheet();
                    if (designBottomSheet != null) {
                        final ToggleBottomSheetFragment toggleBottomSheetFragment = ToggleBottomSheetFragment.this;
                        toggleBottomSheetFragment.mSheetView = designBottomSheet;
                        ViewGroup.LayoutParams layoutParams = designBottomSheet.getLayoutParams();
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        Integer height = toggleBottomSheetFragment.getHeight();
                        if (height != null) {
                            layoutParams.height = height.intValue();
                        }
                        toggleBottomSheetFragment.mBehavior = BottomSheetBehavior.from(designBottomSheet);
                        Integer peekHeightImpl = toggleBottomSheetFragment.getPeekHeightImpl();
                        if (peekHeightImpl != null) {
                            int iIntValue = peekHeightImpl.intValue();
                            BottomSheetBehavior<View> bottomSheetBehavior = toggleBottomSheetFragment.mBehavior;
                            if (bottomSheetBehavior != null) {
                                bottomSheetBehavior.setPeekHeight(iIntValue);
                            }
                        }
                        BottomSheetBehavior<View> bottomSheetBehavior2 = toggleBottomSheetFragment.mBehavior;
                        if (bottomSheetBehavior2 != null) {
                            bottomSheetBehavior2.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0DZB
                                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                                public final void onSlide(View p0, float f) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    toggleBottomSheetFragment.onOffset(f);
                                }

                                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                                public final void onStateChanged(View p0, int i) {
                                    BottomSheetBehavior<View> bottomSheetBehavior3;
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    toggleBottomSheetFragment.onDialogStateChanged(i);
                                    if (i == 1) {
                                        ToggleBottomSheetFragment toggleBottomSheetFragment2 = toggleBottomSheetFragment;
                                        if (!toggleBottomSheetFragment2.scrollEnable && (bottomSheetBehavior3 = toggleBottomSheetFragment2.mBehavior) != null) {
                                            bottomSheetBehavior3.setState(3);
                                            return;
                                        }
                                        return;
                                    }
                                    if (i == 5) {
                                        if (toggleBottomSheetFragment.hide) {
                                            return;
                                        }
                                        dialogInterface.dismiss();
                                        toggleBottomSheetFragment.onDialogDismiss();
                                        toggleBottomSheetFragment.setCloseMethodEventLogged(true);
                                        return;
                                    }
                                    if (i == 3) {
                                        toggleBottomSheetFragment.stateChange(true);
                                        Iterator<C0DZF> it = toggleBottomSheetFragment.onExpendStateChangedListeners.iterator();
                                        while (it.hasNext()) {
                                            it.next().LJJJZ(true);
                                        }
                                        return;
                                    }
                                    if (i != 4) {
                                        return;
                                    }
                                    toggleBottomSheetFragment.stateChange(false);
                                    Iterator<C0DZF> it2 = toggleBottomSheetFragment.onExpendStateChangedListeners.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().LJJJZ(false);
                                    }
                                }
                            });
                        }
                        BottomSheetBehavior<View> bottomSheetBehavior3 = toggleBottomSheetFragment.mBehavior;
                        if (bottomSheetBehavior3 != null) {
                            bottomSheetBehavior3.setSkipCollapsed(toggleBottomSheetFragment.skipCollapsed());
                        }
                        BottomSheetBehavior<View> bottomSheetBehavior4 = toggleBottomSheetFragment.mBehavior;
                        if (bottomSheetBehavior4 != null) {
                            bottomSheetBehavior4.setState(toggleBottomSheetFragment.getInitialState());
                        }
                        BottomSheetBehavior<View> bottomSheetBehavior5 = toggleBottomSheetFragment.mBehavior;
                        if (bottomSheetBehavior5 != null) {
                            bottomSheetBehavior5.setHideable(true);
                        }
                        if ((designBottomSheet instanceof CompatFrameLayout) && (compatFrameLayout = (CompatFrameLayout) designBottomSheet) != null) {
                            compatFrameLayout.a = new ALambdaS838S0100000_7(toggleBottomSheetFragment, 1066);
                        }
                        View view = toggleBottomSheetFragment.getView();
                        if (view != null) {
                            toggleBottomSheetFragment.whenRenderReady(view.getHeight());
                        }
                    }
                }
            });
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0DZD
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    Function0<Boolean> function0;
                    if (i != 4 || keyEvent.getAction() != 1 || (function0 = this.a.backCB) == null) {
                        return false;
                    }
                    return function0.invoke().booleanValue();
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.mPageActive = true;
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0DZC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(R.style.__res_0x7f120523);
                        }
                    }
                }, 300L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.togglebottomsheet.tog", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void setBackgroundDrawableResource(int i) {
        this.backgroundResId = i;
    }

    public final void setCloseMethodEventLogged(boolean z) {
        this.closeMethodEventLogged = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initDialog();
    }

    public final void setOnBackCB(Function0<Boolean> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.backCB = cb;
    }

    public final void setViewModelFactory(C0BMU c0bmu) {
        Intrinsics.checkNotNullParameter(c0bmu, "<set-?>");
        this.viewModelFactory = c0bmu;
    }

    public final void addExpendStateChangedListener(C0DZF onExpendStateChangedListener) {
        Intrinsics.checkNotNullParameter(onExpendStateChangedListener, "onExpendStateChangedListener");
        this.onExpendStateChangedListeners.add(onExpendStateChangedListener);
    }

    public final void enable(boolean z) {
        ToggleBottomSheetBehavior toggleBottomSheetBehavior;
        this.scrollEnable = z;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBehavior;
        if ((bottomSheetBehavior instanceof ToggleBottomSheetBehavior) && (toggleBottomSheetBehavior = (ToggleBottomSheetBehavior) bottomSheetBehavior) != null) {
            toggleBottomSheetBehavior.a = z;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        super.onCreate(bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        return new ToggleBottomSheetDialog(activity, getDialogLayoutId(), new ALambdaS838S0100000_7(this, 1067));
    }

    public final void showFragment(Activity activity, FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                if (activity != null && !activity.isFinishing()) {
                    super.show(fragmentManager, getTAG());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.togglebottomsheet.tog", "sfr", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return C618600O7z.LIZ(context, getLayoutId(), viewGroup, false);
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
