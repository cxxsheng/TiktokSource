package com.bytedance.ies.ui_for_d.view.virtualRole;

import X.C0B6K;
import X.C0HDS;
import X.C1671700tUj;
import X.C18BW;
import X.C21687819nV;
import X.C2186471Aaw;
import X.C2186491Aay;
import X.C2186601Ab9;
import X.C2186631AbC;
import X.C2187251AcC;
import X.C439090H3o;
import X.C685560Qo3;
import X.C706780RhB;
import X.InterfaceC1671720tUl;
import X.InterfaceC21565819Lh;
import X.InterfaceC439100H3p;
import X.RunnableC2186441Aat;
import Y.ACListenerS54S0200000_42;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.customView.InteractView.NaviLightInteractView;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleViewModel;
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
import com.ss.android.ugc.aweme.services.clonex.IShare;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS1029S0100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ProfileNaviVirtualRoleFragment extends Fragment implements JediView, SceneInterface {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f7824t = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public String d = "";
    public long e;
    public LightInteractModel f;
    public Bitmap g;
    public final TransmitHandler h;
    public final RunnableC2186441Aat j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7825m;
    public final Lazy n;
    public CompositeDisposable o;
    public C2186491Aay p;
    public Dialog q;
    public final C2186601Ab9 r;
    public final ProfileNaviVirtualRoleFragment$screenCaptureListener$1 s;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ui_for_d/view/virtualRole/ProfileNaviVirtualRoleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileNaviVirtualRoleFragment";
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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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
        return (ProfileNaviEditorViewModel) this.n.getValue();
    }

    public final ProfileNaviViewModel getNaviViewModel() {
        return (ProfileNaviViewModel) this.l.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ProfileNaviVirtualRoleViewModel uV() {
        return (ProfileNaviVirtualRoleViewModel) this.k.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
        editorViewModel.getClass();
        MessageCenter.removeListener(editorViewModel);
        MessageCenter.setListener(editorViewModel);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(this.h, this.j);
        this.r.LIZJ(0, null, null);
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJ();
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.r.LIZIZ();
        C439090H3o c439090H3o = C0HDS.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0HDS.LIZIZ(contextRequireContext);
        getEditorViewModel().a = false;
        getEditorViewModel().getClass();
        C2186471Aaw.LIZ.clear();
        C2186471Aaw.LIZIZ = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.r.LJ();
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJFF();
        ((ImageView) _$_findCachedViewById(R.id.mo2)).setVisibility(8);
        C439090H3o c439090H3o = C0HDS.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0HDS.LIZ(contextRequireContext, this.s);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$screenCaptureListener$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Aat] */
    public ProfileNaviVirtualRoleFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileNaviVirtualRoleFragment_<init>_mHandler");
        this.h = transmitHandler;
        this.j = new Runnable() { // from class: X.1Aat
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventHelper.LJFF(3, "space", "render time out of 7s", null);
                C2186491Aay c2186491Aay = this.a.p;
                if (c2186491Aay != null) {
                    c2186491Aay.LIZ();
                }
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 135));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 134));
        this.f7825m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 133));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 129));
        this.r = new C2186601Ab9("space");
        this.s = new InterfaceC439100H3p() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$screenCaptureListener$1
            @Override // X.InterfaceC439100H3p
            public final void onChange(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                Dialog dialog = this.LIZ.q;
                if (dialog != null && dialog.isShowing()) {
                    return;
                }
                CreativeMonitorExperiment.LJII("avatar_screenshot", AFLambdaS401S0000000_42.get$arr$(12));
                View view_$_findCachedViewById = this.LIZ._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
                final ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = this.LIZ;
                TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.15JO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (profileNaviVirtualRoleFragment.uV().Yk1(profileNaviVirtualRoleFragment).isMyself()) {
                            ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment2 = profileNaviVirtualRoleFragment;
                            if (profileNaviVirtualRoleFragment2.g != null) {
                                profileNaviVirtualRoleFragment2.d = "screenshot";
                                ProfileNaviService profileNaviService = ProfileNaviService.LIZ;
                                IShare iShare = ProfileNaviService.LJI;
                                Dialog dialogShare = null;
                                String string = null;
                                if (iShare != null) {
                                    FragmentActivity fragmentActivityRequireActivity = profileNaviVirtualRoleFragment2.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment3 = profileNaviVirtualRoleFragment;
                                    Bitmap bitmap = profileNaviVirtualRoleFragment3.g;
                                    String str = profileNaviVirtualRoleFragment3.d;
                                    Bundle arguments = profileNaviVirtualRoleFragment3.getArguments();
                                    if (arguments != null) {
                                        string = arguments.getString("enter_from");
                                    }
                                    dialogShare = iShare.share(fragmentActivityRequireActivity, bitmap, "avatar_detail", str, string);
                                }
                                profileNaviVirtualRoleFragment2.q = dialogShare;
                            }
                        }
                    }
                });
            }
        };
    }

    public final void vV() {
        Long uid;
        String emotionData;
        boolean z;
        ProfileNaviVirtualRoleViewModel profileNaviVirtualRoleViewModelUV = uV();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        boolean zIsMyself = profileNaviVirtualRoleViewModelUV.Yk1(fragmentActivityRequireActivity).isMyself();
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity2).getSelfUserConfig();
        if (selfUserConfig != null && (uid = selfUserConfig.getUid()) != null) {
            long jLongValue = uid.longValue();
            if (zIsMyself) {
                getEditorViewModel().getClass();
                String strTl1 = ProfileNaviEditorViewModel.tl1(3, jLongValue);
                ProfileNaviViewModel naviViewModel2 = getNaviViewModel();
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                ProfileNaviUserConfigureModel selfUserConfig2 = naviViewModel2.Yk1(fragmentActivityRequireActivity3).getSelfUserConfig();
                if (selfUserConfig2 != null) {
                    emotionData = selfUserConfig2.getEmotionData();
                } else {
                    emotionData = null;
                }
                if (emotionData != null && emotionData.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && strTl1.length() != 0) {
                    C2186491Aay c2186491Aay = this.p;
                    if (c2186491Aay != null) {
                        c2186491Aay.LIZJ(strTl1, "type_person");
                        return;
                    }
                    return;
                }
                getEditorViewModel().getClass();
                String strTl12 = ProfileNaviEditorViewModel.tl1(2, jLongValue);
                if (strTl12.length() == 0) {
                    C2186491Aay c2186491Aay2 = this.p;
                    if (c2186491Aay2 == null) {
                        return;
                    }
                    c2186491Aay2.LIZJ(null, "type_small_logo");
                    return;
                }
                C2186491Aay c2186491Aay3 = this.p;
                if (c2186491Aay3 == null) {
                    return;
                }
                c2186491Aay3.LIZJ(strTl12, "type_person");
                return;
            }
            C2186491Aay c2186491Aay4 = this.p;
            if (c2186491Aay4 == null) {
                return;
            }
            c2186491Aay4.LIZJ(null, "type_small_logo");
        }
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

    public final void wV(final Function0<Unit> function0) {
        NaviRenderView naviRenderView = (NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
        if (naviRenderView != null) {
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(naviRenderView.getMeasuredWidth(), naviRenderView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            C1671700tUj.LIZ(naviRenderView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new InterfaceC1671720tUl() { // from class: X.15JQ
                @Override // X.InterfaceC1671720tUl
                public final void onFailure() {
                    ImageView imageView = (ImageView) this.LIZ._$_findCachedViewById(R.id.mo2);
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    function0.invoke();
                }

                @Override // X.InterfaceC1671720tUl
                public final void onSuccess() {
                    ImageView imageView = (ImageView) this.LIZ._$_findCachedViewById(R.id.mo2);
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    }
                    ImageView imageView2 = (ImageView) this.LIZ._$_findCachedViewById(R.id.mo2);
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    function0.invoke();
                }
            });
        }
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
        ProfileNaviVirtualRoleViewModel profileNaviVirtualRoleViewModelUV = uV();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (profileNaviVirtualRoleViewModelUV.Yk1(fragmentActivityRequireActivity).isMyself()) {
            ((ImageView) _$_findCachedViewById(R.id.uz4)).setVisibility(0);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.uz4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS54S0200000_42(view_$_findCachedViewById, this, 13));
        }
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.rzt).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C706780RhB.LIZIZ(requireContext());
        ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.uz4).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = C706780RhB.LIZIZ(requireContext());
        if (!C18BW.LIZ("space")) {
            C2186631AbC c2186631AbC = this.r.LIZ;
            c2186631AbC.LIZLLL = true;
            c2186631AbC.LIZIZ = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NaviRenderView naviRenderView = (NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        naviRenderView.setFps(C21687819nV.LIZ(30, contextRequireContext, "p_creative_fps"));
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setPreviewSize(new Pair<>(Integer.valueOf(UIUtils.getScreenWidth(requireContext())), Integer.valueOf(UIUtils.getScreenHeight(requireContext()))));
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setEnableTouch(true);
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LIZLLL();
        this.r.LIZ.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
        ProfileNaviVirtualRoleState profileNaviVirtualRoleStateYk1 = uV().Yk1(this);
        ((TextView) _$_findCachedViewById(R.id.rzu)).setText(profileNaviVirtualRoleStateYk1.getUserName());
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.rzt);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS54S0200000_42(this, profileNaviVirtualRoleStateYk1, 14));
        }
        NaviLightInteractView naviLightInteractView = (NaviLightInteractView) _$_findCachedViewById(R.id.orc);
        Point point = new Point();
        point.set(540, 920);
        naviLightInteractView.setInteractPoint(point);
        naviLightInteractView.setMIsMyself(profileNaviVirtualRoleStateYk1.isMyself());
        naviLightInteractView.setInteractList(profileNaviVirtualRoleStateYk1.getInteractList());
        naviLightInteractView.setOnBtnClickListener(new C0B6K() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initUIElements$3$2
            @Override // X.C0B6K
            public final void LIZ() {
                if (!NetworkUtils.isNetworkAvailable(this.LIZ.requireContext())) {
                    C685560Qo3.LIZ();
                    EventHelper.LJFF(1, "space", "network error", null);
                } else {
                    EventHelper.LJIIJJI("enter_method", "avatar_detail_costume");
                    this.LIZ.r.LIZJ(1, null, null);
                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = this.LIZ;
                    profileNaviVirtualRoleFragment.wV(new ALambdaS877S0100000_46(profileNaviVirtualRoleFragment, 130));
                }
            }

            @Override // X.C0B6K
            public final void LIZIZ() {
                if (!NetworkUtils.isNetworkAvailable(this.LIZ.requireContext())) {
                    C685560Qo3.LIZ();
                    EventHelper.LJFF(1, "space", "network error", null);
                } else {
                    EventHelper.LJIIJJI("enter_method", "avatar_detail_emotion");
                    this.LIZ.r.LIZJ(1, null, null);
                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = this.LIZ;
                    profileNaviVirtualRoleFragment.wV(new ALambdaS877S0100000_46(profileNaviVirtualRoleFragment, 131));
                }
            }

            @Override // X.C0B6K
            public final void LIZJ() {
                if (!NetworkUtils.isNetworkAvailable(this.LIZ.requireContext())) {
                    C685560Qo3.LIZ();
                    EventHelper.LJFF(1, "space", "network error", null);
                } else {
                    this.LIZ.r.LIZJ(1, null, null);
                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = this.LIZ;
                    profileNaviVirtualRoleFragment.wV(new ALambdaS877S0100000_46(profileNaviVirtualRoleFragment, 132));
                }
            }

            @Override // X.C0B6K
            public final void onSendMsg() {
                if (!NetworkUtils.isNetworkAvailable(this.LIZ.requireContext())) {
                    C685560Qo3.LIZ();
                    EventHelper.LJFF(1, "space", "network error", null);
                    return;
                }
                Function1<? super String, Unit> function1 = ProfileNaviService.LIZJ;
                if (function1 != null) {
                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = this.LIZ;
                    ProfileNaviViewModel naviViewModel = profileNaviVirtualRoleFragment.getNaviViewModel();
                    FragmentActivity fragmentActivityRequireActivity2 = profileNaviVirtualRoleFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    List<UserStruct> users = naviViewModel.Yk1(fragmentActivityRequireActivity2).getUsers();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(users, 10));
                    Iterator<T> it = users.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((UserStruct) it.next()).getUid());
                    }
                    if (arrayList.size() > 1) {
                        Object obj = arrayList.get(1);
                        Intrinsics.checkNotNull(obj);
                        function1.invoke(obj);
                    }
                }
            }
        });
        naviLightInteractView.setOnInteractListener(new InterfaceC21565819Lh() { // from class: X.15JP
            @Override // X.InterfaceC21565819Lh
            public final void LIZ(LightInteractModel lightInteractModel) {
                Intrinsics.checkNotNullParameter(lightInteractModel, "lightInteractModel");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if ((!Intrinsics.areEqual(this.LIZ.f, lightInteractModel)) || TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime - this.LIZ.e) > 10000) {
                    Function2<? super String, ? super String, Unit> function2 = ProfileNaviService.LIZLLL;
                    if (function2 != null) {
                        ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = this.LIZ;
                        ProfileNaviViewModel naviViewModel = profileNaviVirtualRoleFragment.getNaviViewModel();
                        FragmentActivity fragmentActivityRequireActivity2 = profileNaviVirtualRoleFragment.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                        List<UserStruct> users = naviViewModel.Yk1(fragmentActivityRequireActivity2).getUsers();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(users, 10));
                        Iterator<T> it = users.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((UserStruct) it.next()).getUid());
                        }
                        if (arrayList.size() > 1) {
                            String strValueOf = String.valueOf(lightInteractModel.getName());
                            Object obj = arrayList.get(1);
                            Intrinsics.checkNotNull(obj);
                            function2.invoke(strValueOf, obj);
                        }
                    }
                    ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment2 = this.LIZ;
                    profileNaviVirtualRoleFragment2.e = jElapsedRealtime;
                    profileNaviVirtualRoleFragment2.f = lightInteractModel;
                }
            }
        });
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.o = compositeDisposable;
        Intrinsics.checkNotNull(compositeDisposable);
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEffectLoadingFinish();
            }
        }, null, new ALambdaS982S0100000_46(this, 49), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getHeadStickerPath();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setHeadStickerPath((String) obj2);
            }
        }, null, new ALambdaS979S0100000_42(this, 7), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviEditorState) obj).isNaviModelReady());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setNaviModelReady(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 50), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getCurrentMessage();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setCurrentMessage((C2187251AcC) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 51), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getNaviViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$9
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getSelfUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setSelfUserConfig((ProfileNaviUserConfigureModel) obj2);
            }
        }, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getOtherUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setOtherUserConfig((List) obj2);
            }
        }, null, new ALambdaS1029S0100000_46(this, 7), 4, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment$initViewModelObservers$12
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getBodyPictureKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setBodyPictureKey((String) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 48), 2, null));
        ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
        ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 52);
        editorViewModel.getClass();
        editorViewModel.j = aLambdaS982S0100000_46;
        getEditorViewModel().init("AvatarCreation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ProfileNaviVirtualRoleViewModel profileNaviVirtualRoleViewModelUV2 = uV();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        if (profileNaviVirtualRoleViewModelUV2.Yk1(fragmentActivityRequireActivity2).isMyself()) {
            ((ImageView) _$_findCachedViewById(R.id.uz4)).setVisibility(0);
            linkedHashMap.put("is_host", ProfileManager.VERSION);
        }
        EventHelper.LJIIJ("enter_personal_avatar_detail", linkedHashMap);
        this.p = new C2186491Aay(view, R.id._4u__res_0x7f0ac802);
        vV();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2b82, viewGroup, false);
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
