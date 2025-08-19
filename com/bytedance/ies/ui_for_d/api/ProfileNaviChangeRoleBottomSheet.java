package com.bytedance.ies.ui_for_d.api;

import X.C0XNL;
import X.C15OD;
import X.C2185981Aa9;
import X.C2186281Aad;
import X.InterfaceC1272304re;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.clonex.ChosenUser;
import com.ss.android.ugc.aweme.services.clonex.FontEndInfo;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS1029S0100000_46;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes42.dex */
public final class ProfileNaviChangeRoleBottomSheet extends BottomSheetDialogFragment implements JediView {
    public static final C2185981Aa9 Companion = new Object() { // from class: X.1Aa9
    };
    public Map<Integer, View> _$_findViewCache;
    public final Function1<ArrayList<ChosenUser>, Unit> callBack;
    public final FontEndInfo fontEndInfo;
    public final Lazy viewModel$delegate;

    public final Function1<ArrayList<ChosenUser>, Unit> getCallBack() {
        return this.callBack;
    }

    public final FontEndInfo getFontEndInfo() {
        return this.fontEndInfo;
    }

    public ProfileNaviChangeRoleBottomSheet() {
        this(null, null);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final ProfileNaviMultipleRolesViewModel getViewModel() {
        return (ProfileNaviMultipleRolesViewModel) this.viewModel$delegate.getValue();
    }

    public final boolean isSupporrtSinge() {
        String enableMultipleSelection;
        FontEndInfo fontEndInfo = this.fontEndInfo;
        if (fontEndInfo != null) {
            enableMultipleSelection = fontEndInfo.getEnableMultipleSelection();
        } else {
            enableMultipleSelection = null;
        }
        return !Intrinsics.areEqual(enableMultipleSelection, ProfileManager.VERSION);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ProfileNaviMultipleRolesViewModel viewModel = getViewModel();
        viewModel.getClass();
        viewModel.setStateImmediate(new ALambdaS930S0100000_46(viewModel, 56));
        _$_clearFindViewByIdCache();
    }

    private final void initViewModelObservers() {
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.api.ProfileNaviChangeRoleBottomSheet.initViewModelObservers.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSearchedRoles();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.api.ProfileNaviChangeRoleBottomSheet.initViewModelObservers.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSelectedRoles();
            }
        }, null, new ALambdaS1029S0100000_46(this, 0), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.api.ProfileNaviChangeRoleBottomSheet.initViewModelObservers.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSelectedRoles();
            }
        }, null, new ALambdaS982S0100000_46(this, 3), 2, null);
    }

    private final void skipCollapsed() {
        ViewGroup.LayoutParams layoutParams;
        BottomSheetBehavior bottomSheetBehavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View viewFindViewById;
        Dialog dialog = getDialog();
        CoordinatorLayout.Behavior behavior = null;
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setSkipCollapsed(true);
            bottomSheetBehavior.setState(3);
        }
    }

    private final void initUI() {
        skipCollapsed();
        FontEndInfo fontEndInfo = this.fontEndInfo;
        if (fontEndInfo != null) {
            String buttonName = fontEndInfo.getButtonName();
            if (buttonName != null) {
                ((TextView) _$_findCachedViewById(R.id.uzq)).setText(buttonName);
            }
            String tittleName = fontEndInfo.getTittleName();
            if (tittleName != null) {
                ((TextView) _$_findCachedViewById(R.id.uz__res_0x7f0a89a3)).setText(tittleName);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uz3), new ACListenerS40S0100000_2(this, 1128));
        ((TextView) _$_findCachedViewById(R.id.uzy)).addTextChangedListener(new TextWatcher() { // from class: X.1Aa7
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                ProfileNaviMultipleRolesViewModel viewModel = this.a.getViewModel();
                String keyWord = String.valueOf(editable);
                viewModel.getClass();
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                viewModel.setState(new ALambdaS170S1100000_46(viewModel, keyWord, 0));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uzq), new View.OnClickListener() { // from class: com.bytedance.ies.ui_for_d.api.ProfileNaviChangeRoleBottomSheet.initUI.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                anonymousClass4.getClass();
                C2186281Aad.LIZ("点击确定");
                String simpleName = null;
                EventHelper.LIZ.onEvent("change_avatar_duet_character", null);
                ProfileNaviChangeRoleBottomSheet profileNaviChangeRoleBottomSheet = ProfileNaviChangeRoleBottomSheet.this;
                profileNaviChangeRoleBottomSheet.withState(profileNaviChangeRoleBottomSheet.getViewModel(), new ALambdaS930S0100000_46(ProfileNaviChangeRoleBottomSheet.this, 47));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.api.ProfileNaviChangeRoleBottomSheet$initUI$4", "com_bytedance_ies_ui_for_d_api_ProfileNaviChangeRoleBottomSheet$initUI$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f120a5c);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileNaviChangeRoleBottomSheet(FontEndInfo fontEndInfo, Function1<? super ArrayList<ChosenUser>, Unit> function1) {
        this.fontEndInfo = fontEndInfo;
        this.callBack = function1;
        this._$_findViewCache = new LinkedHashMap();
        this.viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 92));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initUI();
        initViewModelObservers();
        ProfileNaviMultipleRolesViewModel viewModel = getViewModel();
        String keyWord = ((EditText) _$_findCachedViewById(R.id.uzy)).getText().toString();
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        viewModel.setState(new ALambdaS170S1100000_46(viewModel, keyWord, 0));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Aa8] */
    public final void updateListView(List<UserStruct> showRoles, Set<UserStruct> selectedRoles) {
        if (((RecyclerView) _$_findCachedViewById(R.id.uz9)).getAdapter() == null) {
            ((RecyclerView) _$_findCachedViewById(R.id.uz9)).setLayoutManager(new LinearLayoutManager(requireContext()));
            ((RecyclerView) _$_findCachedViewById(R.id.uz9)).setAdapter(new C15OD(new InterfaceC1272304re() { // from class: X.1Aa8
                @Override // X.InterfaceC1272304re
                public final void LIZ(boolean z, UserStruct role) {
                    Intrinsics.checkNotNullParameter(role, "role");
                    this.LIZ.getViewModel().fl1(z, !this.LIZ.isSupporrtSinge(), role);
                }
            }));
        }
        RecyclerView.Adapter adapter = ((RecyclerView) _$_findCachedViewById(R.id.uz9)).getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviMultipleRolesListAdapter");
        C15OD c15od = (C15OD) adapter;
        c15od.getClass();
        Intrinsics.checkNotNullParameter(showRoles, "showRoles");
        Intrinsics.checkNotNullParameter(selectedRoles, "selectedRoles");
        c15od.b = showRoles;
        c15od.c = selectedRoles;
        c15od.notifyDataSetChanged();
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2b6c, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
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
