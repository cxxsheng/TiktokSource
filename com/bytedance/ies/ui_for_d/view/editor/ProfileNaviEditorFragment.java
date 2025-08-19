package com.bytedance.ies.ui_for_d.view.editor;

import X.C05HH;
import X.C0RKL;
import X.C18BW;
import X.C21687819nV;
import X.C2186471Aaw;
import X.C2186491Aay;
import X.C2186601Ab9;
import X.C2186631AbC;
import X.C2186741AbN;
import X.C2187001Abn;
import X.C2187041Abr;
import X.C2187251AcC;
import X.C706780RhB;
import X.InterfaceC2186311Aag;
import X.InterfaceC835340Wj3;
import X.RunnableC2186511Ab0;
import X.RunnableC2186541Ab3;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS82S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.logic.model.ProfileNaviTabPromotionType;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.customView.NaviTabLayout;
import com.bytedance.ies.ui_for_d.view.customView.SpinnerProgressDialog;
import com.bytedance.ies.ui_for_d.view.customView.TabHost;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel;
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
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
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
public final class ProfileNaviEditorFragment extends Fragment implements JediView, CoroutineScope, SceneInterface {
    public static final /* synthetic */ int y = 0;
    public CompositeDisposable e;
    public Animation g;
    public SpinnerProgressDialog h;
    public C2186491Aay j;
    public final ColorMatrixColorFilter l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f7819m;
    public String n;
    public String o;
    public Long p;
    public final C2186601Ab9 q;
    public final RunnableC2186511Ab0 r;
    public final RunnableC2186541Ab3 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7820t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public Map<Integer, View> c = new LinkedHashMap();
    public final MainCoroutineDispatcher d = Dispatchers.getMain();
    public boolean f = true;
    public String k = "type_empty";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ui_for_d/view/editor/ProfileNaviEditorFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileNaviEditorFragment";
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
        return (ProfileNaviEditorViewModel) this.u.getValue();
    }

    public final ProfileNaviViewModel getNaviViewModel() {
        return (ProfileNaviViewModel) this.v.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ProfileNaviPublishViewModel xV() {
        return (ProfileNaviPublishViewModel) this.f7820t.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.q.LIZIZ();
        getEditorViewModel().a = false;
        getEditorViewModel().getClass();
        C2186471Aaw.LIZ.clear();
        C2186471Aaw.LIZIZ = null;
    }

    public final SpinnerProgressDialog wV() {
        if (this.h == null) {
            if (getContext() == null) {
                return null;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.h = new SpinnerProgressDialog(context, R.style.__res_0x7f120999);
        }
        return this.h;
    }

    public final void zV() {
        SpinnerProgressDialog spinnerProgressDialogWV = wV();
        if (spinnerProgressDialogWV == null) {
            return;
        }
        if (spinnerProgressDialogWV.isShowing()) {
            spinnerProgressDialogWV.finishLoading(new ALambdaS877S0100000_46(this, 108));
            return;
        }
        C2186491Aay c2186491Aay = this.j;
        if (c2186491Aay == null) {
            return;
        }
        c2186491Aay.LIZ();
    }

    public final void BV() {
        ImageView imageView;
        int childCount = ((ViewGroup) _$_findCachedViewById(R.id.rza)).getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ((ViewGroup) _$_findCachedViewById(R.id.rza)).getChildAt(i);
            if ((childAt instanceof ImageView) && (imageView = (ImageView) childAt) != null) {
                imageView.setColorFilter(this.l);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(this.f7819m, this.r);
        this.q.LIZJ(0, null, null);
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJ();
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.q.LJ();
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LJFF();
        ((ImageView) _$_findCachedViewById(R.id._4qc_res_0x7f0ac73c)).setVisibility(8);
    }

    public final void vV() {
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null) {
            interfaceC2186311AagLIZJ = c2187041Abr.LIZJ();
        } else {
            interfaceC2186311AagLIZJ = null;
        }
        String str = "0";
        if (interfaceC2186311AagLIZJ == null) {
            linkedHashMap.put("status", "0");
        } else {
            ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            String enterEmotionKey = editorViewModel.Yk1(fragmentActivityRequireActivity).getEnterEmotionKey();
            String key = interfaceC2186311AagLIZJ.getKey();
            if (key != null) {
                if (enterEmotionKey == null) {
                    str = ProfileManager.VERSION;
                } else if (!Intrinsics.areEqual(key, enterEmotionKey)) {
                    str = "2";
                } else {
                    Intrinsics.areEqual(key, enterEmotionKey);
                    str = "3";
                }
            }
            linkedHashMap.put("emotion_id", interfaceC2186311AagLIZJ.LIZ().getName());
            linkedHashMap.put("status", str);
        }
        EventHelper.LIZ.onEvent("color_emotion_select_exit", linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1Ab0] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1Ab3] */
    public ProfileNaviEditorFragment() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.34f, 0.0f});
        this.l = new ColorMatrixColorFilter(colorMatrix);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileNaviEditorFragment_<init>_mHandler");
        this.f7819m = transmitHandler;
        this.q = new C2186601Ab9("creation");
        this.r = new Runnable() { // from class: X.1Ab0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventHelper.LJFF(3, "creation", "render time out of 7s", null);
                this.a.zV();
            }
        };
        this.s = new Runnable() { // from class: X.1Ab3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.uV();
            }
        };
        this.f7820t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 112));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 107));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 110));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 109));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 111));
    }

    public final void uV() {
        Object obj;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (getEditorViewModel().Yk1(activity).isClosePageAfterDone()) {
            getEditorViewModel().Zl1(3);
        } else {
            ProfileNaviViewModel naviViewModel = getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            boolean zIsFirstCreate = naviViewModel.Yk1(fragmentActivityRequireActivity).isFirstCreate();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel.Yk1(fragmentActivityRequireActivity2);
            if (zIsFirstCreate) {
                linkedHashMap.put("change_avatar", GeckoXAdapter.INVALID_BUCKET_ID);
                linkedHashMap.put("change_emotion", GeckoXAdapter.INVALID_BUCKET_ID);
            } else {
                boolean hasEdited = profileNaviEditorStateYk1.getHasEdited();
                String str = ProfileManager.VERSION;
                if (!hasEdited) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("change_avatar", obj);
                if (!profileNaviEditorStateYk1.getHasEditedEmotion()) {
                    str = "0";
                }
                linkedHashMap.put("change_emotion", str);
            }
            BaseJediViewModel baseJediViewModel = (BaseJediViewModel) this.x.getValue();
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            ProfileNaviOnboardingState profileNaviOnboardingState = (ProfileNaviOnboardingState) baseJediViewModel.Yk1(fragmentActivityRequireActivity3);
            if (profileNaviOnboardingState.getSelectedPosition() != -1) {
                linkedHashMap.put("initial_avatar_index", String.valueOf(profileNaviOnboardingState.getSelectedPosition() + 1));
                C2187001Abn starterAvatarSelected = profileNaviOnboardingState.getStarterAvatarSelected();
                if (starterAvatarSelected != null) {
                    linkedHashMap.put("initial_avatar_id", starterAvatarSelected.LIZ);
                }
            }
            EventHelper.LJIIJ("enter_avatar_post_page", linkedHashMap);
            this.q.LIZJ(1, null, null);
            xV().cl1();
        }
        Long l = this.p;
        if (l != null) {
            EventHelper.LJIIJ("save_avatar_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l.longValue()))));
        }
        this.p = null;
    }

    public final void CV() {
        Long uid;
        String emotionData;
        Integer curBusinessScene;
        Integer curBusinessScene2;
        C2186491Aay c2186491Aay = this.j;
        if (c2186491Aay == null) {
            return;
        }
        View view = c2186491Aay.LIZJ;
        if (view != null && view.getVisibility() == 0 && Intrinsics.areEqual(c2186491Aay.LJFF, this.k)) {
            return;
        }
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity).getSelfUserConfig();
        if (selfUserConfig != null && (uid = selfUserConfig.getUid()) != null) {
            long jLongValue = uid.longValue();
            ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel.Yk1(fragmentActivityRequireActivity2);
            if (profileNaviEditorStateYk1.isEmotionTab() || ((curBusinessScene = profileNaviEditorStateYk1.getCurBusinessScene()) != null && curBusinessScene.intValue() == 6)) {
                getEditorViewModel().getClass();
                String strTl1 = ProfileNaviEditorViewModel.tl1(1, jLongValue);
                ProfileNaviViewModel naviViewModel2 = getNaviViewModel();
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                ProfileNaviUserConfigureModel selfUserConfig2 = naviViewModel2.Yk1(fragmentActivityRequireActivity3).getSelfUserConfig();
                if (selfUserConfig2 != null && (emotionData = selfUserConfig2.getEmotionData()) != null && emotionData.length() != 0 && strTl1.length() != 0) {
                    c2186491Aay.LIZJ(strTl1, "type_person");
                    return;
                }
                getEditorViewModel().getClass();
                String strTl12 = ProfileNaviEditorViewModel.tl1(0, jLongValue);
                if (strTl12.length() != 0 && new File(new URI(strTl12)).exists()) {
                    c2186491Aay.LIZJ(strTl12, "type_person");
                    return;
                }
                C2186491Aay c2186491Aay2 = this.j;
                if (c2186491Aay2 == null) {
                    return;
                }
                c2186491Aay2.LIZJ(null, this.k);
                return;
            }
            getEditorViewModel().getClass();
            String strTl13 = ProfileNaviEditorViewModel.tl1(0, jLongValue);
            boolean zAreEqual = Intrinsics.areEqual(getEditorViewModel().rl1(), "cloth");
            if (strTl13.length() > 0 && new File(new URI(strTl13)).exists() && (zAreEqual || ((curBusinessScene2 = profileNaviEditorStateYk1.getCurBusinessScene()) != null && curBusinessScene2.intValue() == 7))) {
                c2186491Aay.LIZJ(strTl13, "type_person");
                return;
            }
            C2186491Aay c2186491Aay3 = this.j;
            if (c2186491Aay3 == null) {
                return;
            }
            c2186491Aay3.LIZJ(null, this.k);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.n = arguments.getString("enter_mode");
            this.o = arguments.getString("enter_second_tab");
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

    public final void AV(int i) {
        LinearLayout linearLayout;
        C05HH c05hh;
        ProfileNaviTab profileNaviTab;
        TabHost tabHost = (TabHost) _$_findCachedViewById(R.id.rzd);
        if (tabHost != null && (linearLayout = tabHost.e) != null && linearLayout.getChildCount() >= i && (c05hh = (C05HH) tabHost.e.getChildAt(i)) != null && c05hh.b.getVisibility() == 0) {
            c05hh.b.setVisibility(8);
            ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            List<ProfileNaviTab> tabList = editorViewModel.Yk1(fragmentActivityRequireActivity).getTabList();
            if (tabList != null && (profileNaviTab = tabList.get(i)) != null && profileNaviTab.S7() == ProfileNaviTabPromotionType.REDDOT) {
                String tabKey = profileNaviTab.getKey();
                int iJt = profileNaviTab.Jt();
                Intrinsics.checkNotNullParameter(tabKey, "tabKey");
                Keva repo = Keva.getRepo("clonex_kv_store");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tabKey);
                sb.append("_tab_reddot_version");
                repo.storeInt(StringBuilderCache.release(sb), iJt);
            }
        }
    }

    public final void onHighTabEvent(String str, String str2) {
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str4 = "face";
        if (!Intrinsics.areEqual(str, "face")) {
            if (Intrinsics.areEqual(str, "cloth")) {
                str4 = "clothes";
            } else {
                str4 = "emotion";
            }
        }
        linkedHashMap.put("tab_name", str4);
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (naviViewModel.Yk1(fragmentActivityRequireActivity).isFirstCreate()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("has_avatar", str3);
        linkedHashMap.put("enter_type", str2);
        EventHelper.LJIIJ("enter_avatar_edit_first_tab", linkedHashMap);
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
        this.e = compositeDisposable;
        Intrinsics.checkNotNull(compositeDisposable);
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getNaviViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getSelfUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setSelfUserConfig((ProfileNaviUserConfigureModel) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 22), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEffectLoadingFinish();
            }
        }, null, new ALambdaS982S0100000_46(this, 23), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getCurrentMessage();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setCurrentMessage((C2187251AcC) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 24), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getTabList();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setTabList((List) obj2);
            }
        }, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$8
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getHighTabList();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setHighTabList((List) obj2);
            }
        }, null, new ALambdaS1029S0100000_46(this, 2), 4, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getHeadStickerPath();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setHeadStickerPath((String) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 14), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$12
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviEditorState) obj).isShowSummerActivityButton());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setShowSummerActivityButton(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 15), 2, null));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$14
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).isForceToDisableCompleteButton();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setForceToDisableCompleteButton((Boolean) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 16), 2, null);
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEffectChannelResponse();
            }
        }, null, new ALambdaS982S0100000_46(this, 17), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$18
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEditorPlaceHolderKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setEditorPlaceHolderKey((String) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 18), 2, null));
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$20
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getEditorPlaceHolderWithEmotionKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setEditorPlaceHolderWithEmotionKey((String) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 19), 2, null));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$22
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviEditorState) obj).isDisableCompleteButton());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setDisableCompleteButton(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 20), 2, null);
        compositeDisposable.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, getEditorViewModel(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment$initViewModelObservers$24
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getAvatarPictureKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setAvatarPictureKey((String) obj2);
            }
        }, null, new ALambdaS982S0100000_46(this, 21), 2, null));
        getEditorViewModel().init("AvatarCreation");
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        getEditorViewModel().Tl1(naviViewModel.Yk1(fragmentActivityRequireActivity).isNightMode());
        ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
        ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 13);
        editorViewModel.getClass();
        editorViewModel.j = aLambdaS982S0100000_46;
        View view2 = getView();
        if (view2 != null) {
            this.j = new C2186491Aay(view2, R.id._4nu_res_0x7f0ac6d5);
            CV();
        }
        if (!C18BW.LIZ("creation")) {
            C2186631AbC c2186631AbC = this.q.LIZ;
            c2186631AbC.LIZLLL = true;
            c2186631AbC.LIZIZ = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setEnableTouch(true);
        NaviRenderView naviRenderView = (NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        naviRenderView.setFps(C21687819nV.LIZ(30, contextRequireContext, "p_creative_fps"));
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).setPreviewSize(new Pair<>(Integer.valueOf(UIUtils.getScreenWidth(requireContext())), Integer.valueOf((int) UIUtils.dip2Px(getContext(), 375.0f))));
        ((NaviRenderView) _$_findCachedViewById(R.id._4qb_res_0x7f0ac73b)).LIZLLL();
        this.q.LIZ.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
        ((TabHost) _$_findCachedViewById(R.id.rzd)).setOnIndexChangedListener(new C0RKL() { // from class: X.1Aaz
            @Override // X.C0RKL
            public final void LIZ(int i, boolean z) throws Resources.NotFoundException {
                ProfileNaviTab profileNaviTab;
                Object next;
                ProfileNaviEditorFragment profileNaviEditorFragment = this.LIZ;
                if (!profileNaviEditorFragment.f && z) {
                    ProfileNaviEditorViewModel editorViewModel2 = profileNaviEditorFragment.getEditorViewModel();
                    FragmentActivity fragmentActivityRequireActivity2 = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel2.Yk1(fragmentActivityRequireActivity2);
                    ProfileNaviEditorFragment profileNaviEditorFragment2 = this.LIZ;
                    ProfileNaviEditorState profileNaviEditorState = profileNaviEditorStateYk1;
                    List<ProfileNaviTab> tabList = profileNaviEditorState.getTabList();
                    if (tabList != null && (profileNaviTab = tabList.get(i)) != null) {
                        String name = profileNaviTab.getName();
                        List<InterfaceC2186531Ab2> highTabList = profileNaviEditorState.getHighTabList();
                        String name2 = null;
                        if (highTabList != null) {
                            Iterator<T> it = highTabList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((InterfaceC2186531Ab2) next).getKey(), profileNaviTab.pf())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            InterfaceC2186531Ab2 interfaceC2186531Ab2 = (InterfaceC2186531Ab2) next;
                            if (interfaceC2186531Ab2 != null) {
                                name2 = interfaceC2186531Ab2.getName();
                            }
                        }
                        profileNaviEditorFragment2.onSecondTabEvent(String.valueOf(name2), name, "click");
                    }
                }
                ProfileNaviEditorFragment profileNaviEditorFragment3 = this.LIZ;
                profileNaviEditorFragment3.f = false;
                ProfileNaviEditorViewModel editorViewModel3 = profileNaviEditorFragment3.getEditorViewModel();
                FragmentActivity fragmentActivityRequireActivity3 = this.LIZ.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                editorViewModel3.Yk1(fragmentActivityRequireActivity3).setCurSecondTabIndex(i);
                ((ViewPager) this.LIZ._$_findCachedViewById(R.id.rze)).setCurrentItem(i, false);
            }
        });
        ((ViewPager) _$_findCachedViewById(R.id.rze)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1Aax
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            /* JADX WARN: Removed duplicated region for block: B:68:0x01d6  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r12) {
                /*
                    Method dump skipped, instructions count: 486
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2186481Aax.onPageSelected(int):void");
            }
        });
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ry__res_0x7f0a7690);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS82S0100000_46(this, 5));
        }
        NaviTabLayout naviTabLayout = (NaviTabLayout) _$_findCachedViewById(R.id.ry8);
        if (naviTabLayout != null) {
            naviTabLayout.setOnTabSelectListener(new InterfaceC835340Wj3() { // from class: X.1AaM
                @Override // X.InterfaceC835340Wj3
                public final void LIZ(int i) throws Resources.NotFoundException {
                    InterfaceC2186531Ab2 interfaceC2186531Ab2;
                    ProfileNaviEditorViewModel editorViewModel2 = this.LIZ.getEditorViewModel();
                    FragmentActivity fragmentActivityRequireActivity2 = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    List<InterfaceC2186531Ab2> highTabList = editorViewModel2.Yk1(fragmentActivityRequireActivity2).getHighTabList();
                    if (highTabList != null && (interfaceC2186531Ab2 = highTabList.get(i)) != null) {
                        ProfileNaviEditorFragment profileNaviEditorFragment = this.LIZ;
                        profileNaviEditorFragment.getEditorViewModel().Pl1(interfaceC2186531Ab2.getKey());
                        profileNaviEditorFragment.onHighTabEvent(interfaceC2186531Ab2.getKey(), "click");
                        ((ViewPager) profileNaviEditorFragment._$_findCachedViewById(R.id.rze)).setCurrentItem(interfaceC2186531Ab2.LIZIZ(), false);
                    }
                }
            });
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.vz);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS57S0100000_20(this, 51));
        }
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.ry__res_0x7f0a7690).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C706780RhB.LIZIZ(requireContext());
        JediView.DefaultImpls.withState(this, getEditorViewModel(), new ALambdaS930S0100000_46(this, 61));
        this.g = AnimationUtils.loadAnimation(_$_findCachedViewById(R.id.vz).getContext(), R.anim.__res_0x7f0102e7);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2b77, viewGroup, false);
    }

    public final void onSecondTabEvent(String str, String str2, String str3) {
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("first_level_tab_name", str);
        linkedHashMap.put("second_level_tab_name", str2);
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (naviViewModel.Yk1(fragmentActivityRequireActivity).isFirstCreate()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("has_avatar", str4);
        linkedHashMap.put("enter_type", str3);
        EventHelper.LJIIJ("enter_avatar_edit_second_tab", linkedHashMap);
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
