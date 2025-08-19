package com.bytedance.ies.ui_for_d.view.mutipleRoles;

import X.C18BW;
import X.C21687819nV;
import X.C2186041AaF;
import X.C2186471Aaw;
import X.C2186491Aay;
import X.C2186601Ab9;
import X.C2186631AbC;
import X.C2187251AcC;
import X.C963230b42;
import X.RunnableC2186411Aaq;
import Y.ACListenerS18S0101000_46;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.customView.SpinnerProgressDialog;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS1029S0100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes42.dex */
public final class ProfileNaviMultipleRolesFragment extends Fragment implements JediView, CoroutineScope, SceneInterface {
    public CompositeDisposable j;
    public SpinnerProgressDialog k;

    /* renamed from: m, reason: collision with root package name */
    public C2186491Aay f7821m;
    public final TransmitHandler n;
    public final RunnableC2186411Aaq o;
    public final C2186601Ab9 p;
    public boolean q;
    public Map<Integer, View> c = new LinkedHashMap();
    public final MainCoroutineDispatcher d = Dispatchers.getMain();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 119));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, BuildConfig.VERSION_CODE));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 117));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 120));
    public String l = "type_empty";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ui_for_d/view/mutipleRoles/ProfileNaviMultipleRolesFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileNaviMultipleRolesFragment";
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final ProfileNaviEditorViewModel getEditorViewModel() {
        return (ProfileNaviEditorViewModel) this.g.getValue();
    }

    public final ProfileNaviViewModel getNaviViewModel() {
        return (ProfileNaviViewModel) this.h.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ProfileNaviMultipleRolesViewModel wV() {
        return (ProfileNaviMultipleRolesViewModel) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.p.LJ();
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJFF();
    }

    public final SpinnerProgressDialog vV() {
        if (this.k == null) {
            if (getContext() == null) {
                return null;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.k = new SpinnerProgressDialog(context, R.style.__res_0x7f120999);
        }
        return this.k;
    }

    public final void xV() {
        SpinnerProgressDialog spinnerProgressDialogVV = vV();
        if (spinnerProgressDialogVV == null) {
            return;
        }
        if (spinnerProgressDialogVV.isShowing()) {
            spinnerProgressDialogVV.finishLoading(new ALambdaS877S0100000_46(this, 118));
            return;
        }
        C2186491Aay c2186491Aay = this.f7821m;
        if (c2186491Aay == null) {
            return;
        }
        c2186491Aay.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(this.n, this.o);
        this.p.LIZJ(0, null, null);
        wV().resetData();
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJ();
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        SpinnerProgressDialog spinnerProgressDialog;
        super.onPause();
        ((TextView) _$_findCachedViewById(R.id.ck4)).setEnabled(true);
        SpinnerProgressDialog spinnerProgressDialog2 = this.k;
        if (spinnerProgressDialog2 != null && spinnerProgressDialog2.isShowing() && (spinnerProgressDialog = this.k) != null) {
            spinnerProgressDialog.dismiss();
        }
        this.p.LIZIZ();
        getEditorViewModel().a = false;
        getEditorViewModel().getClass();
        C2186471Aaw.LIZ.clear();
        C2186471Aaw.LIZIZ = null;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1Aaq] */
    public ProfileNaviMultipleRolesFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileNaviMultipleRolesFragment_<init>_mHandler");
        this.n = transmitHandler;
        this.o = new Runnable() { // from class: X.1Aaq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventHelper.LJFF(3, "duet", "render time out of 7s", null);
                this.a.xV();
            }
        };
        this.p = new C2186601Ab9("duet");
        this.q = true;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0125  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(java.util.List<com.ss.android.ugc.aweme.services.clonex.PublishMentionUser> r23) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment.uV(java.util.List):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.j = compositeDisposable;
        Intrinsics.checkNotNull(compositeDisposable);
        getNaviViewModel().Zk1(this, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getUserStuffResponse();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setUserStuffResponse((C963230b42) obj2);
            }
        }, new SubscriptionConfig(), new ALambdaS930S0100000_46(this, 64));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEffectLoadingFinish();
            }
        }, null, new ALambdaS982S0100000_46(this, 31), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getHeadStickerPath();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setHeadStickerPath((String) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 32), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getCurrentMessage();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setCurrentMessage((C2187251AcC) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 33), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getAllActions();
            }
        }, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSelectedAction();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviMultipleRolesState) obj).setSelectedAction((C2186041AaF) obj2);
            }
        }, null, new ALambdaS1029S0100000_46(this, 4), 4, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getLastAction();
            }
        }, null, new ALambdaS982S0100000_46(this, 25), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$14
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSelectedAction();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviMultipleRolesState) obj).setSelectedAction((C2186041AaF) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 26), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$16
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviMultipleRolesState) obj).getRolesChangeFinished());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviMultipleRolesState) obj).setRolesChangeFinished(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 27), 2, null));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSelectedBg();
            }
        }, null, new ALambdaS982S0100000_46(this, 28), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getResetBg();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getSelectedBg();
            }
        }, null, new ALambdaS1029S0100000_46(this, 5), 4, null);
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviMultipleRolesState) obj).getChangeFriendsVisible());
            }
        }, null, new ALambdaS982S0100000_46(this, 29), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviMultipleRolesState) obj).getChangeBackgroundVisible());
            }
        }, null, new ALambdaS982S0100000_46(this, 30), 2, null));
        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModelWV = wV();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        compositeDisposable.add(BaseJediViewModel.bl1(profileNaviMultipleRolesViewModelWV, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModelObservers$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getFetchExtraUsers();
            }
        }, new ALambdaS930S0100000_46(this, 63)));
        if (!C18BW.LIZ("duet")) {
            C2186631AbC c2186631AbC = this.p.LIZ;
            c2186631AbC.LIZLLL = true;
            c2186631AbC.LIZIZ = System.currentTimeMillis();
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iLIZ = C21687819nV.LIZ(30, contextRequireContext, "p_coshooting_fps");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setFps(iLIZ);
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setPreviewSize(new Pair<>(Integer.valueOf(UIUtils.getScreenWidth(requireContext())), Integer.valueOf(UIUtils.getScreenHeight(requireContext()))));
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LIZLLL();
        this.p.LIZ.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ck4), new ACListenerS18S0101000_46(this, iLIZ, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._20w_res_0x7f0abc48), new ACListenerS53S0100000_16(this, 27));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._20y_res_0x7f0abc4a), new ACListenerS53S0100000_16(this, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._20x_res_0x7f0abc49), new ACListenerS53S0100000_16(this, 29));
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        C2186491Aay c2186491Aay = new C2186491Aay(viewRequireView, R.id._4nu_res_0x7f0ac6d5);
        this.f7821m = c2186491Aay;
        c2186491Aay.LIZJ(null, this.l);
        getEditorViewModel().init("AvatarCoShooting");
        wV().init();
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getNaviViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModels$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getSelfUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setSelfUserConfig((ProfileNaviUserConfigureModel) obj2);
            }
        }, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModels$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getOtherUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setOtherUserConfig((List) obj2);
            }
        }, null, new ALambdaS1029S0100000_46(this, 6), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModels$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviMultipleRolesState) obj).getAllRoles();
            }
        }, null, new ALambdaS982S0100000_46(this, 34), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModels$6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviEditorState) obj).getAnimationStarted());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setAnimationStarted(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 35), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment$initViewModels$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEffectChannelResponse();
            }
        }, null, new ALambdaS982S0100000_46(this, 36), 2, null);
        ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
        ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 37);
        editorViewModel.getClass();
        editorViewModel.j = aLambdaS982S0100000_46;
        JediView.DefaultImpls.withState(this, wV(), AFLambdaS405S0000000_46.get$arr$(64));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2b7d, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
