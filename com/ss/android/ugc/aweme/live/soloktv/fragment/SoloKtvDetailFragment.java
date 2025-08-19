package com.ss.android.ugc.aweme.live.soloktv.fragment;

import X.AbstractC1330750kco;
import X.C04A0;
import X.C0G80;
import X.C0R1K;
import X.C1331950kek;
import X.C1342470kvi;
import X.C1EWD;
import X.C2244551CmQ;
import X.C2258008mF;
import X.C259960A0p;
import X.C433070Grm;
import X.C433080Grn;
import X.C693630R2o;
import X.InterfaceC1299620job;
import X.InterfaceC1330820kcv;
import X.InterfaceC1331770keS;
import X.InterfaceC433090Gro;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.live.soloktv.api.SoloKtvApi;
import com.ss.android.ugc.aweme.live.soloktv.viewmodel.SoloKtvDetailState;
import com.ss.android.ugc.aweme.live.soloktv.viewmodel.SoloKtvPropDetailViewModel;
import com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget;
import com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvTitleBarWidget;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ttvideoengine.TTVideoEngine;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty1;

/* loaded from: classes22.dex */
public abstract class SoloKtvDetailFragment extends BaseDetailFragment implements InterfaceC433090Gro, BaseJediView, InterfaceC1331770keS {
    public Long e;
    public String f;
    public C433070Grm j;
    public C433080Grn k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f11060m;
    public InterfaceC1299620job n;
    public SoloKtvHeaderInfoWidget o;
    public C1331950kek q;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(374));
    public final MutableLiveData<C259960A0p> g = new MutableLiveData<>();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, Reflection.getOrCreateKotlinClass(SoloKtvPropDetailViewModel.class), 73));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 369));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 368));

    @Override // X.AbstractC1330750kco
    public final InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return null;
    }

    @Override // X.AbstractC1330750kco
    public final String getLabelName(int i) {
        return "prop_page";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/soloktv/fragment/SoloKtvDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SoloKtvDetailFragment";
    }

    @Override // X.AbstractC1330750kco
    public final String getShootWayLabel() {
        return "";
    }

    public void installWidgets() {
    }

    @Override // X.InterfaceC1331770keS
    public final /* synthetic */ void onFirstLoadCount(int i) {
    }

    public void onLoadResult(boolean z, int i) {
    }

    public void xV() {
    }

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.p.getValue();
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget = this.o;
        if (soloKtvHeaderInfoWidget != null) {
            soloKtvHeaderInfoWidget.LIZIZ();
        }
    }

    public final SoloKtvPropDetailViewModel wV() {
        return (SoloKtvPropDetailViewModel) this.h.getValue();
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget = this.o;
        if (soloKtvHeaderInfoWidget != null) {
            soloKtvHeaderInfoWidget.LIZIZ();
            ((TTVideoEngine) soloKtvHeaderInfoWidget.d.getValue()).release();
        }
        this.o = null;
        _$_clearFindViewByIdCache();
    }

    public DmtStatusView.Builder createStatusViewBuilder() {
        MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getContext());
        if (mtEmptyViewLIZ != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LJFF("歌曲信息出错");
            builder.LIZJ("歌曲信息出错");
            mtEmptyViewLIZ.setStatus(builder.build());
        }
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 3053));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(mtEmptyViewLIZ);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        return builderCreateDefaultBuilder;
    }

    @Override // X.AbstractC1330750kco
    public final String getCurId() {
        KtvMusic ktvMusicLIZ;
        String string;
        C259960A0p value = this.g.getValue();
        if (value == null || (ktvMusicLIZ = value.LIZ()) == null || (string = Long.valueOf(ktvMusicLIZ.getId()).toString()) == null) {
            return "";
        }
        return string;
    }

    public void refresh() {
        boolean zShowOnRefresh = getStatusView().showOnRefresh(true);
        this.l = zShowOnRefresh;
        if (zShowOnRefresh) {
            C433070Grm c433070Grm = this.j;
            if (c433070Grm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailPresenter");
                c433070Grm = null;
            }
            c433070Grm.sendRequest(this.e);
        }
    }

    @Override // X.AbstractC1330750kco
    public final FragmentPagerAdapter getFragmentPagerAdapter() {
        Long lValueOf;
        String title;
        String strLJIIJ;
        KtvMusic ktvMusicLIZ;
        KtvMusic ktvMusicLIZ2;
        KtvMusic ktvMusicLIZ3;
        KtvMusic ktvMusicLIZ4;
        String uid;
        String title2;
        String strLJIIJ2;
        boolean z;
        KtvMusic ktvMusicLIZ5;
        KtvMusic ktvMusicLIZ6;
        User author;
        this.mFragments = new ArrayList();
        this.mFragmentList = new ArrayList();
        this.mFragmentTypes = new ArrayList();
        C1331950kek c1331950kek = null;
        strLJIJ = null;
        String strLJIJ = null;
        c1331950kek = null;
        c1331950kek = null;
        c1331950kek = null;
        if (this.g.getValue() != null && getActivity() != null && isAdded()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AbstractC1330750kco.FRAGMENT_TAG);
            sb.append('0');
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
            boolean z2 = fragmentFindFragmentByTag instanceof C1331950kek;
            Fragment fragment = fragmentFindFragmentByTag;
            if (!z2) {
                Bundle bundle = new Bundle();
                bundle.putString("solo_ktv_song_id", String.valueOf(this.e));
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.f);
                Long l = this.e;
                String str = this.f;
                if (awemeById != null && (author = awemeById.getAuthor()) != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                C259960A0p value = this.g.getValue();
                if (value != null && (ktvMusicLIZ6 = value.LIZ()) != null) {
                    title2 = ktvMusicLIZ6.getTitle();
                } else {
                    title2 = null;
                }
                C259960A0p value2 = this.g.getValue();
                if (value2 != null && (ktvMusicLIZ5 = value2.LIZ()) != null) {
                    strLJIIJ2 = ktvMusicLIZ5.LJIIJ();
                } else {
                    strLJIIJ2 = null;
                }
                SoloKtvDetailAwemeListProvider soloKtvDetailAwemeListProvider = new SoloKtvDetailAwemeListProvider(l, str, uid, title2, strLJIIJ2);
                C1331950kek c1331950kek2 = new C1331950kek();
                c1331950kek2.setArguments(bundle);
                c1331950kek2.M = soloKtvDetailAwemeListProvider;
                if (this.mCurPos == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1331950kek2.D = z;
                c1331950kek2.E = true;
                fragment = c1331950kek2;
            }
            C1331950kek c1331950kek3 = (C1331950kek) fragment;
            if (c1331950kek3 != null) {
                this.mFragments.add(c1331950kek3);
                this.mFragmentList.add(c1331950kek3);
                xV();
                C259960A0p value3 = this.g.getValue();
                if (value3 != null && (ktvMusicLIZ4 = value3.LIZ()) != null) {
                    lValueOf = Long.valueOf(ktvMusicLIZ4.getId());
                } else {
                    lValueOf = null;
                }
                c1331950kek3.P = String.valueOf(lValueOf);
                C259960A0p value4 = this.g.getValue();
                if (value4 != null && (ktvMusicLIZ3 = value4.LIZ()) != null) {
                    title = ktvMusicLIZ3.getTitle();
                } else {
                    title = null;
                }
                c1331950kek3.Q = title;
                C259960A0p value5 = this.g.getValue();
                if (value5 != null && (ktvMusicLIZ2 = value5.LIZ()) != null) {
                    strLJIIJ = ktvMusicLIZ2.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                c1331950kek3.R = strLJIIJ;
                C259960A0p value6 = this.g.getValue();
                if (value6 != null && (ktvMusicLIZ = value6.LIZ()) != null) {
                    strLJIJ = ktvMusicLIZ.LJIJ();
                }
                c1331950kek3.S = strLJIJ;
                c1331950kek3.f3216O = this.f;
                c1331950kek = c1331950kek3;
            }
        }
        this.q = c1331950kek;
        this.mFragmentTypes.add(31);
        final FragmentManager childFragmentManager2 = getChildFragmentManager();
        final List<AmeBaseFragment> list = this.mFragmentList;
        return new FragmentPagerAdapter(childFragmentManager2, list) { // from class: X.0BKd
            public final List<T> a;

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final long getItemId(int i) {
                return i;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i);
            }

            {
                this.a = list;
            }
        };
    }

    @Override // X.InterfaceC433090Gro
    public final void FQ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        if (getActivity() == null) {
            return;
        }
        wV().Zk1(music);
    }

    public void i70(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (isViewValid()) {
            getStatusView().showError(true);
        }
        wV().bl1(false);
    }

    @Override // X.AbstractC1330750kco
    public final void initArguments(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.e = Long.valueOf(bundle.getLong("solo_ktv_song_id", 0L));
        this.f = bundle.getString("aweme_id");
    }

    @Override // X.InterfaceC433090Gro
    public final void Am(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        music.LJJJ(!music.LJJIIZI());
        if (music.LJJIIZI()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                DuxToast.showText(activity, activity.getString(R.string.__res_0x7f115383));
            }
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                DuxToast.showText(activity2, activity2.getString(R.string.__res_0x7f115381));
            }
        }
        wV().Zk1(music);
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        selectNonNullSubscribe(wV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment$observerState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SoloKtvDetailState) obj).getShareClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 16));
        selectNonNullSubscribe(wV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment$observerState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SoloKtvDetailState) obj).getFavoriteClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 17));
    }

    public void gH(C1342470kvi response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C259960A0p c259960A0pLIZ = response.LIZ();
        C433080Grn c433080Grn = null;
        if (c259960A0pLIZ != null && c259960A0pLIZ.LIZ() != null) {
            this.g.setValue(response.LIZ());
            C433080Grn c433080Grn2 = this.k;
            if (c433080Grn2 != null) {
                c433080Grn = c433080Grn2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("favoritePresenter");
            }
            c433080Grn.a = response.LIZ().LIZ();
            if (getActivity() != null && isAdded()) {
                super.initData();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delayInitData error, activity: ");
                sb.append(getActivity());
                sb.append("  isAdded: ");
                sb.append(isAdded());
                C1EWD.LIZJ(6, "SoloKtvDetailFragment", StringBuilderCache.release(sb));
            }
            getStatusView().reset(true);
            wV().bl1(((Boolean) this.d.getValue()).booleanValue());
            return;
        }
        getStatusView().reset(false);
        getStatusView().showEmpty();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        Object next;
        int bottom;
        C04A0 c04a0;
        C04A0 c04a02;
        super.onScroll(i, i2);
        InterfaceC1299620job interfaceC1299620job = this.n;
        Object obj = null;
        if (interfaceC1299620job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetInstaller");
            interfaceC1299620job = null;
        }
        Iterator<T> it = interfaceC1299620job.A5().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SoloKtvTitleBarWidget) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof SoloKtvTitleBarWidget) {
            obj = next;
        }
        SoloKtvTitleBarWidget soloKtvTitleBarWidget = (SoloKtvTitleBarWidget) obj;
        int bottom2 = ((View) this.r.getValue()).getBottom();
        if (soloKtvTitleBarWidget != null && (c04a02 = soloKtvTitleBarWidget.c) != null) {
            bottom = c04a02.getBottom();
        } else {
            bottom = 0;
        }
        this.f11060m = bottom2 - bottom;
        ((View) this.r.getValue()).setAlpha((float) (1 - (r5 / this.f11060m)));
        float f = 0.0f;
        float f2 = (i - 0.0f) / (this.f11060m - 0.0f);
        if (f2 >= 0.0f) {
            f = f2;
            if (f > 1.0f) {
                f = 1.0f;
            }
        }
        if (soloKtvTitleBarWidget != null && (c04a0 = soloKtvTitleBarWidget.c) != null) {
            c04a0.setAlpha(f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Grm] */
    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        installWidgets();
        View rootView = view.getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0kve
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    View rootView2;
                    ViewTreeObserver viewTreeObserver2;
                    if (this.a.getStatusView().hasLoadSuccess() && (rootView2 = view.getRootView()) != null && (viewTreeObserver2 = rootView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        super.onViewCreated(view, bundle);
        getStatusView().setBuilder(createStatusViewBuilder());
        this.j = new C2244551CmQ<C0G80<C1342470kvi>, InterfaceC433090Gro>() { // from class: X.0Grm
            {
                bindModel(new C0G80<C1342470kvi>() { // from class: X.0G34
                    @Override // X.C0G80
                    public final boolean checkParams(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return true;
                    }

                    @Override // X.C0G80
                    public final boolean sendRequest(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
                            return false;
                        }
                        C433070Grm c433070Grm = this.a;
                        WeakHandler mHandler = this.mHandler;
                        Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
                        Object obj = params[0];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                        final long jLongValue = ((Long) obj).longValue();
                        c433070Grm.getClass();
                        if (!C10W6.LJIIIZ()) {
                            C1008460cEz.LIZIZ().LIZ(mHandler, new Callable() { // from class: X.0ajp
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    SoloKtvApi.LIZ.getClass();
                                    return C950520ajX.LIZ().anchorGetSongInfo(jLongValue).get();
                                }
                            }, 0);
                            return true;
                        }
                        return true;
                    }
                });
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                InterfaceC433090Gro interfaceC433090Gro = (InterfaceC433090Gro) this.mView;
                if (interfaceC433090Gro != null) {
                    Object data = this.mModel.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    interfaceC433090Gro.gH((C1342470kvi) data);
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC433090Gro interfaceC433090Gro = (InterfaceC433090Gro) this.mView;
                if (interfaceC433090Gro != null) {
                    interfaceC433090Gro.i70(e);
                }
            }
        };
        this.k = new C433080Grn();
        C433070Grm c433070Grm = this.j;
        C433080Grn c433080Grn = null;
        if (c433070Grm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailPresenter");
            c433070Grm = null;
        }
        c433070Grm.LJJ(this);
        C433080Grn c433080Grn2 = this.k;
        if (c433080Grn2 != null) {
            c433080Grn = c433080Grn2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("favoritePresenter");
        }
        c433080Grn.LJJ(this);
        refresh();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
