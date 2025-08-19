package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09GT;
import X.C09GZ;
import X.C09HE;
import X.C09HI;
import X.C09I3;
import X.C09KK;
import X.C09KM;
import X.C09KR;
import X.C09KZ;
import X.C09L7;
import X.C09LB;
import X.C1220130hkO;
import X.C1697090u9g;
import X.C19405010pB;
import X.C19863112gs;
import X.C1G07;
import X.C1G0A;
import X.C2203591B6c;
import X.C2394009Jn;
import X.C2397409Kv;
import X.InterfaceC1123140fDx;
import X.InterfaceC2383809Fp;
import X.InterfaceC853900XUz;
import X.InterfaceC880270YYk;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskFlowerAB;
import com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2;
import com.ss.android.ugc.aweme.lvideo.theater.collect.LVTCollectViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.layoutmanager.TheaterGridLayoutManager;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockStyle;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository;
import com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.lvideo.theater.view.SkeletonShimmerView;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.VideoTaskFlowerImpl;
import com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitHelper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2 extends Fragment implements InterfaceC1123140fDx, C09KZ, C09GZ, SceneInterface {
    public AnalysisStayTimeFragmentComponent A;
    public boolean B;
    public long C;
    public int D;
    public int E;
    public boolean F;
    public SkeletonShimmerView d;
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public String f11134m;
    public String z;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LVTServiceImpl.LJJI().LJIIZILJ(this);
    public final Lazy f = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(LVTCollectViewModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4((Fragment) this, 498), (Function0<Unit>) 926), null);
    public final Lazy g = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C09LB.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4((Fragment) this, 499), (Function0<Unit>) 927), null);
    public final Lazy h = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4((Fragment) this, LivePhotoEditExperiments.DEFAULT), (Function0<Unit>) 928), null);
    public final Lazy j = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C2394009Jn.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4((Fragment) this, 501), (Function0<Unit>) 929), null);
    public final Lazy k = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(TheaterPageVM.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4((Fragment) this, 502), (Function0<Unit>) 924), null);
    public PageEntityType n = PageEntityType.Channel;
    public final Lazy o = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(LVTheaterPageStateViewModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4((Fragment) this, 497), (Function0<Unit>) 925), null);
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(725));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 490));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 494));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 493));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11135t = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 491));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 503));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 496));
    public final C2203591B6c w = new C2203591B6c(this);
    public int x = -1;
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 492));
    public boolean G = true;

    @Override // X.C09KZ
    public final void Fv() {
        this.x = 1;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/lvideo/theater/LVTheaterPageFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LVTheaterPageFragmentV2";
    }

    public final String getPreviousPage() {
        return (String) this.r.getValue();
    }

    public final void refresh() {
        vV().Zk1(new ALambdaS835S0100000_4(this, 495));
    }

    public final LVTheaterPageStateViewModel vV() {
        return (LVTheaterPageStateViewModel) this.o.getValue();
    }

    public final C2397409Kv wV() {
        return (C2397409Kv) this.y.getValue();
    }

    public final C09HI xV() {
        return (C09HI) this.h.getValue();
    }

    public final boolean zV() {
        return ((Boolean) this.f11135t.getValue()).booleanValue();
    }

    public final boolean uV() {
        if (getContext() != null && getActivity() != null && !requireActivity().isFinishing()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((InterfaceC880270YYk) this.e.getValue()).gD();
        ((RecyclerView) _$_findCachedViewById(R.id.sy5)).setAdapter(null);
        SkeletonShimmerView skeletonShimmerView = this.d;
        if (skeletonShimmerView != null) {
            skeletonShimmerView.LIZJ();
        }
        WeakReference<Context> weakReference = C19405010pB.LIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        C19405010pB.LIZ = null;
        ((LinkedHashMap) this.c).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Boolean boolValueOf;
        boolean z;
        super.onResume();
        if (!zV() && !this.G) {
            Collection<InterfaceC2383809Fp> collection = wV().mItems;
            Boolean boolValueOf2 = null;
            boolean z2 = true;
            if (collection != null) {
                if ((collection instanceof Collection) && collection.isEmpty()) {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    for (InterfaceC2383809Fp interfaceC2383809Fp : collection) {
                        if ((interfaceC2383809Fp instanceof BlockBeanInfo) && ((BlockBeanInfo) interfaceC2383809Fp).getBlockStyle() == BlockStyle.History.getValue()) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                vV().al1(new ALambdaS888S0100000_4(this, 548));
            }
            Collection<InterfaceC2383809Fp> collection2 = wV().mItems;
            if (collection2 != null) {
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    z2 = false;
                    boolValueOf2 = Boolean.valueOf(z2);
                } else {
                    for (InterfaceC2383809Fp interfaceC2383809Fp2 : collection2) {
                        if ((interfaceC2383809Fp2 instanceof BlockBeanInfo) && ((BlockBeanInfo) interfaceC2383809Fp2).getBlockStyle() == BlockStyle.GuideEntrance.getValue()) {
                            break;
                        }
                    }
                    z2 = false;
                    boolValueOf2 = Boolean.valueOf(z2);
                }
            }
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf2, bool)) {
                C09L7.LIZ.getClass();
                if (C09L7.LJ) {
                    ((C09LB) this.g.getValue()).a.postValue(bool);
                }
            }
        }
        this.G = false;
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

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (zV()) {
            if (this.x == 0 && z) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str = xV().g;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("previous_page", getPreviousPage());
                String str3 = xV().g;
                if (str3 != null) {
                    str2 = str3;
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(str2, "enter_lvideo_page", null, null, null, Boolean.FALSE);
                if (mapLJII != null) {
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lvideo_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2", "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2", "mobEnterLVideoPageInFeedShare", "(Z)V", "0");
            }
            this.x = 0;
        }
        C2203591B6c c2203591B6c = this.w;
        c2203591B6c.d = z;
        c2203591B6c.LIZ();
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.A;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.LIZIZ(z);
        }
    }

    @Override // X.C09GZ
    public final void Yq(Aweme aweme) {
        Object next;
        boolean z;
        String aid;
        String aid2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String aid3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Collection collection = wV().mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj instanceof PreviewLVideo) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String aid4 = aweme.getAid();
                Aweme awemeLIZ = ((PreviewLVideo) next).getPreviewInfo().LIZ();
                if (awemeLIZ != null) {
                    aid3 = awemeLIZ.getAid();
                } else {
                    aid3 = null;
                }
                if (Intrinsics.areEqual(aid4, aid3)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PreviewLVideo previewLVideo = (PreviewLVideo) next;
        if (previewLVideo != null) {
            int iIndexOf = wV().mItems.indexOf(previewLVideo);
            C09KK c09kk = new C09KK(previewLVideo.getPreviewInfo().LIZIZ(), aweme);
            LogPbBean logPbBean = aweme.logPb;
            Aweme awemeLIZ2 = c09kk.LIZ();
            if (awemeLIZ2 != null && (lVideoBriefStruct = awemeLIZ2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.isCollect == 1) {
                z = true;
            } else {
                z = false;
            }
            PreviewLVideo previewLVideo2 = new PreviewLVideo(c09kk, logPbBean, z);
            wV().mItems.set(iIndexOf, previewLVideo2);
            LVTheaterPageStateViewModel lVTheaterPageStateViewModelVV = vV();
            lVTheaterPageStateViewModelVV.getClass();
            LVTheaterPageRepository lVTheaterPageRepository = lVTheaterPageStateViewModelVV.a;
            lVTheaterPageRepository.getClass();
            C09I3 c09i3 = lVTheaterPageRepository.LIZLLL;
            c09i3.getClass();
            List list = (List) ResultKt.LIZJ(c09i3.LIZ.getValue());
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof PreviewLVideo) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    PreviewLVideo previewLVideo3 = (PreviewLVideo) next2;
                    Aweme awemeLIZ3 = previewLVideo2.getPreviewInfo().LIZ();
                    if (awemeLIZ3 == null || (aid = awemeLIZ3.getAid()) == null) {
                        aid = "";
                    }
                    Aweme awemeLIZ4 = previewLVideo3.getPreviewInfo().LIZ();
                    if (awemeLIZ4 != null) {
                        aid2 = awemeLIZ4.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid, aid2)) {
                        if (next2 != null) {
                            list.set(list.indexOf(next2), previewLVideo2);
                        }
                    }
                }
            }
            wV().notifyItemChanged(iIndexOf);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        int i;
        String str;
        String str2;
        String string4;
        String string5;
        Map<String, String> mapLIZ;
        String str3;
        super.onCreate(bundle);
        C1G0A c1g0a = new C1G0A(getActivity());
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("channel_id")) != null) {
            c1g0a.b = PageEntityType.Channel;
        } else {
            string = null;
        }
        if (arguments != null && (string2 = arguments.getString("page_id")) != null) {
            c1g0a.b = PageEntityType.Page;
        } else {
            string2 = null;
        }
        String str4 = "";
        if (arguments == null || ((string3 = arguments.getString("from_page")) == null && (string3 = arguments.getString("entrance", "")) == null)) {
            string3 = "";
        }
        boolean z = false;
        if (arguments != null) {
            i = arguments.getInt("theater_from", 0);
        } else {
            i = 0;
        }
        c1g0a.c = i;
        if (string == null) {
            if (string2 == null) {
                str = "";
            } else {
                str = string2;
            }
        } else {
            str = string;
        }
        C19863112gs c19863112gs = new C19863112gs(str);
        c19863112gs.LIZ(string, "channel_id");
        c19863112gs.LIZ(string2, "page_id");
        c19863112gs.LIZ(string3, "from_page");
        Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
        PageEntityType pageEntityType = c1g0a.b;
        PageEntityType pageEntityType2 = PageEntityType.Channel;
        if (pageEntityType == pageEntityType2) {
            str2 = "theater_main";
        } else {
            str2 = "theater_sub_page";
        }
        c19863112gs.LIZ(str2, Scene.SCENE_SERVICE);
        Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
        c1g0a.a = c19863112gs;
        c19863112gs.LIZJ = System.currentTimeMillis();
        getLifecycle().addObserver(c1g0a);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            String string6 = arguments2.getString("channel_id", null);
            if (string6 != null) {
                this.f11134m = string6;
                this.n = pageEntityType2;
            }
            String string7 = arguments2.getString("page_id", null);
            if (string7 != null) {
                this.f11134m = string7;
                this.n = PageEntityType.Page;
            }
            this.z = arguments2.getString(MiPushMessage.KEY_TITLE, "放映厅");
            C09HI c09hiXV = xV();
            int i2 = C09KR.LIZ[this.n.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    str3 = "native_sub_page";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str3 = "lvideo_page";
            }
            c09hiXV.g = str3;
        }
        xV().Zk1(getArguments());
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string4 = arguments3.getString("token");
        } else {
            string4 = null;
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string5 = arguments4.getString(Scene.SCENE_SERVICE);
        } else {
            string5 = null;
        }
        if (string4 != null) {
            TheaterPageVM theaterPageVM = (TheaterPageVM) this.k.getValue();
            if (string5 == null) {
                string5 = "";
            }
            theaterPageVM.getClass();
            CoroutinesUitlsKt.LIZIZ(ResultKt.LJI(theaterPageVM.g.LIZIZ(new C09GT(string4, string5)), new ALambdaS928S0100000_44(this, 164)), LifecycleOwnerKt.getLifecycleScope(this));
        }
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(vV().f, new LVTheaterPageFragmentV2$initBackground$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        if (!zV()) {
            ((C09LB) this.g.getValue()).b.observe(this, new AObserverS238S0100000_4(this, 91));
        }
        if (!zV()) {
            Lazy lazy = LVTheaterRevisitHelper.LIZ;
            String previousPage = getPreviousPage();
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            if (Intrinsics.areEqual(previousPage, "homepage_line")) {
                LVTheaterRevisitHelper.LIZIZ().storeInt("revisit_count", 100);
            }
            vV().g.observe(this, new C09KM(AFLambdaS356S0000000_4.get$arr$(428)));
        }
        this.C = System.currentTimeMillis();
        xV().h = getPreviousPage();
        xV().e = (String) this.s.getValue();
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = new AnalysisStayTimeFragmentComponent(this, false, zV(), (AnalysisProvider) this.q.getValue());
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        String str5 = xV().g;
        if (str5 == null) {
            str5 = "";
        }
        mapCreateMapBuilder.put("enter_from", str5);
        mapCreateMapBuilder.put("previous_page", getPreviousPage());
        analysisStayTimeFragmentComponent.f = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        this.A = analysisStayTimeFragmentComponent;
        if (!zV()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str6 = xV().g;
            if (str6 == null) {
                str6 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str6);
            eventMapBuilderNewBuilder.appendParam("previous_page", getPreviousPage());
            InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
            if (interfaceC853900XUzLJIILIIL != null && interfaceC853900XUzLJIILIIL.LIZ() != null) {
                z = true;
            }
            eventMapBuilderNewBuilder.appendParam("is_red_dot", Boolean.valueOf(z));
            C09HI c09hiXV2 = xV();
            if (c09hiXV2 != null && (mapLIZ = new C09HE(c09hiXV2).LIZ()) != null) {
                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                    eventMapBuilderNewBuilder.appendParamIfNotNull(entry.getKey(), entry.getValue());
                }
            }
            String str7 = xV().g;
            if (str7 != null) {
                str4 = str7;
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(str4, "enter_lvideo_page", null, null, null, Boolean.FALSE);
            if (mapLJII != null) {
                for (Map.Entry<String, String> entry2 : mapLJII.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lvideo_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2", "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2", "onCreate", "(Landroid/os/Bundle;)V", "0");
        }
    }

    @Override // X.InterfaceC1123140fDx
    public final void nb(String blockId, String rawData) {
        Object next;
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Collection collection = wV().mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj instanceof BlockBeanInfo) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                BlockBeanInfo blockBeanInfo = (BlockBeanInfo) next;
                if (blockBeanInfo.getLynxInfo() != null && Intrinsics.areEqual(blockBeanInfo.getBlockId(), blockId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BlockBeanInfo blockBeanInfo2 = (BlockBeanInfo) next;
        if (blockBeanInfo2 != null) {
            int iIndexOf = wV().mItems.indexOf(blockBeanInfo2);
            LynxInfo lynxInfo = blockBeanInfo2.getLynxInfo();
            if (lynxInfo != null) {
                lynxInfo.setRawData(rawData);
            }
            wV().notifyItemChanged(iIndexOf, "api_data");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        int i;
        TheaterGridLayoutManager theaterGridLayoutManager;
        Uri data;
        Context contextLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.syj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS16S0200000_2(view_$_findCachedViewById, this, 775));
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.sy3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS18S0200000_4(view_$_findCachedViewById2, this, 245));
        ((AppBarLayout) _$_findCachedViewById(R.id.syi)).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.09KQ
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i2) {
                int i3;
                View view_$_findCachedViewById3;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                if (totalScrollRange <= 0) {
                    return;
                }
                float f = 1.0f - (((totalScrollRange + i2) * 1.0f) / totalScrollRange);
                this.a._$_findCachedViewById(R.id.sy3).setAlpha(f);
                ImageView imageView = (ImageView) this.a._$_findCachedViewById(R.id.sy3);
                if (i2 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
                LVTheaterPageFragmentV2 lVTheaterPageFragmentV2 = this.a;
                if (!lVTheaterPageFragmentV2.F && C19404910pA.LIZ(lVTheaterPageFragmentV2.getContext()) && (view_$_findCachedViewById3 = this.a._$_findCachedViewById(R.id.sze)) != null) {
                    view_$_findCachedViewById3.setAlpha(1.0f - f);
                }
                LVTheaterPageFragmentV2 lVTheaterPageFragmentV22 = this.a;
                if (lVTheaterPageFragmentV22.F) {
                    lVTheaterPageFragmentV22.E = i2;
                    if (lVTheaterPageFragmentV22.D == 0) {
                        lVTheaterPageFragmentV22._$_findCachedViewById(R.id.yhb).setTranslationY(this.a.E * 1.0f);
                        this.a._$_findCachedViewById(R.id._0m1_res_0x7f0aad71).setAlpha((-this.a.E) / (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.0f));
                    }
                }
            }
        });
        C1220130hkO.LIZLLL(_$_findCachedViewById(R.id.sy__res_0x7f0a7ceb));
        TextView textView = (TextView) _$_findCachedViewById(R.id.sza);
        String str = this.z;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.sy__res_0x7f0a7cee)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.09KW
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.a.refresh();
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(C19405010pB.LIZIZ(contextRequireContext));
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.LJFF("网络错误");
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.LIZ(buttonStyle, "重试", new ACListenerS40S0100000_2(this, 3092));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(C19405010pB.LIZIZ(contextRequireContext2));
        builder2.LIZLLL(R.drawable.__res_0x7f0840be);
        builder2.LJFF("暂时没有内容");
        builder2.LIZJ("请尝试刷新获取内容");
        builder2.LIZ(buttonStyle, "刷新", new ACListenerS40S0100000_2(this, 3091));
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(C19405010pB.LIZIZ(contextRequireContext3)), R.layout.__res_0x7f0d2380, this.l, false);
        this.d = (SkeletonShimmerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sy9);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sy__res_0x7f0a7ced);
        this.l = dmtStatusView;
        if (dmtStatusView != null) {
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            DmtStatusView.Builder builder3 = new DmtStatusView.Builder(C19405010pB.LIZIZ(contextRequireContext4));
            builder3.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            builder3.setErrorViewStatus(dmtDefaultStatusBuild);
            builder3.setEmptyViewStatus(dmtDefaultStatusBuild2);
            dmtStatusView.setBuilder(builder3);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R.id.sy7);
        if (this.n == PageEntityType.Channel) {
            i = 0;
        } else {
            i = 8;
        }
        constraintLayout.setVisibility(i);
        TrackUtils.LJIIIIZZ(xV().g, getPreviousPage());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS18S0200000_4(constraintLayout, this, 244));
        ((RecyclerView) _$_findCachedViewById(R.id.sy5)).setAdapter(wV());
        Context context = getContext();
        if (context != null && (contextLIZIZ = C19405010pB.LIZIZ(context)) != null) {
            theaterGridLayoutManager = new TheaterGridLayoutManager(contextLIZIZ, 3);
            theaterGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.09KS
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    int size;
                    List<T> list;
                    List<T> list2;
                    C2397409Kv c2397409KvWV = this.LIZ.wV();
                    if (c2397409KvWV != null && (list2 = c2397409KvWV.mItems) != 0) {
                        size = list2.size();
                    } else {
                        size = 0;
                    }
                    if (size > i2) {
                        C2397409Kv c2397409KvWV2 = this.LIZ.wV();
                        InterfaceC2383809Fp interfaceC2383809Fp = null;
                        if (c2397409KvWV2 != null && (list = c2397409KvWV2.mItems) != 0) {
                            interfaceC2383809Fp = (InterfaceC2383809Fp) list.get(i2);
                        }
                        if ((interfaceC2383809Fp instanceof BlockItem) && interfaceC2383809Fp != null) {
                            return 1;
                        }
                        return 3;
                    }
                    return 3;
                }
            });
        } else {
            theaterGridLayoutManager = null;
        }
        ((RecyclerView) _$_findCachedViewById(R.id.sy5)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.09KT
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                int size;
                C2397409Kv c2397409KvWV;
                List<T> list;
                Object obj;
                List<T> list2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                int childLayoutPosition = parent.getChildLayoutPosition(view2);
                C2397409Kv c2397409KvWV2 = this.a.wV();
                if (c2397409KvWV2 != null && (list2 = c2397409KvWV2.mItems) != 0) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                if (size > childLayoutPosition && (c2397409KvWV = this.a.wV()) != null && (list = c2397409KvWV.mItems) != 0 && (obj = list.get(childLayoutPosition)) != null && (obj instanceof BlockItem)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                    int spanIndex = ((GridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
                    int iDp2px = UnitUtils.dp2px(16.0d);
                    if (spanIndex != 0) {
                        if (spanIndex != 2) {
                            outRect.left = UnitUtils.dp2px(8.0d);
                            outRect.right = UnitUtils.dp2px(8.0d);
                        } else {
                            outRect.right = iDp2px;
                        }
                    } else {
                        outRect.left = iDp2px;
                    }
                    outRect.bottom = UnitUtils.dp2px(20.0d);
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.sy5)).setLayoutManager(theaterGridLayoutManager);
        LVTheaterPageStateViewModel lVTheaterPageStateViewModelVV = vV();
        String str3 = this.f11134m;
        if (str3 != null) {
            lVTheaterPageStateViewModelVV.Yk1(str3, this.n, ((Number) this.u.getValue()).intValue(), (String) this.v.getValue());
        }
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(lVTheaterPageStateViewModelVV.c, new LVTheaterPageFragmentV2$observePageState$1$2(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(lVTheaterPageStateViewModelVV.d, new LVTheaterPageFragmentV2$observePageState$1$3(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(lVTheaterPageStateViewModelVV.e, new LVTheaterPageFragmentV2$observePageState$1$4(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(((LVTCollectViewModel) this.f.getValue()).mQ(), new LVTheaterPageFragmentV2$observeCollectEvent$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        if (zV()) {
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.szc));
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.w6t));
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.sy8));
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id._0m1_res_0x7f0aad71));
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.sy__res_0x7f0a7ceb));
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.syi);
            ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.syr).getLayoutParams();
            if (layoutParams2 != null && (layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
                layoutParams2.height = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.syr), layoutParams2);
            }
        }
        InterfaceC880270YYk interfaceC880270YYk = (InterfaceC880270YYk) this.e.getValue();
        Pair[] pairArr = new Pair[3];
        String str4 = xV().g;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str4);
        String str5 = xV().h;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[1] = TuplesKt.to("previous_page", str2);
        pairArr[2] = TuplesKt.to("is_landscape_status", "0");
        interfaceC880270YYk.f00(MapsKt__MapsKt.mapOf(pairArr));
        Intent intent = requireActivity().getIntent();
        if (intent != null && (data = intent.getData()) != null && data.toString() != null) {
            VideoTaskFlowerImpl.LIZIZ.getClass();
            Lazy lazy = VideoTaskFlowerAB.LIZ;
        }
        ((InterfaceC880270YYk) this.e.getValue()).vT();
        EventBusWrapper.post(new C1G07("page_ui_end"));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null) {
            return C19405010pB.LIZJ(R.layout.__res_0x7f0d237e, viewGroup);
        }
        return null;
    }
}
