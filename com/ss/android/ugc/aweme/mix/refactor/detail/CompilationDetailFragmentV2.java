package com.ss.android.ugc.aweme.mix.refactor.detail;

import X.AbstractC20800816Lb;
import X.C03FA;
import X.C0JXY;
import X.C0YRM;
import X.C1230970i1s;
import X.C1296900jkD;
import X.C1296910jkE;
import X.C1321610kO4;
import X.C1398880mOh;
import X.C1681230tk6;
import X.C1681480tkV;
import X.C1693620u45;
import X.C1693640u47;
import X.C1694080u4p;
import X.C1694890u68;
import X.C1696580u8r;
import X.C1696590u8s;
import X.C1696600u8t;
import X.C1697090u9g;
import X.C1699030uCo;
import X.C1699090uCu;
import X.C1699130uCy;
import X.C1699210uD6;
import X.C1699230uD8;
import X.C1699310uDG;
import X.C1699330uDI;
import X.C1699350uDK;
import X.C1699410uDQ;
import X.C1699430uDS;
import X.C1699440uDT;
import X.C1699530uDc;
import X.C1699560uDf;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C1699670uDq;
import X.C1699700uDt;
import X.C20800916Lc;
import X.C20801016Ld;
import X.C793202wZ;
import X.InterfaceC1364630lVS;
import X.InterfaceC1699600uDj;
import X.InterfaceC1699710uDu;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS70S0100000_33;
import Y.AObjectS170S0100000_33;
import Y.AObjectS280S0000000_1;
import Y.AObjectS65S0110000_33;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.CompilationFlowParam;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.dialog.SCENE;
import com.ss.android.ugc.aweme.mix.dialog.UIMode;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.detail.CompilationDetailFragmentV2;
import com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment;
import com.ss.android.ugc.aweme.mix.refactor.detail.viewpresenter.CompilationDetailTitlePresenter;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;
import com.ss.android.ugc.aweme.payment.mix.MixPaymentSetting;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class CompilationDetailFragmentV2 extends AmeBaseFragment implements InterfaceC1699710uDu, C0JXY, InterfaceC1364630lVS {
    public CompilationFlow A;
    public boolean F;
    public ViewGroup d;
    public AppBarLayout e;
    public View f;
    public long h;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public CompilationListFragment f11302m;
    public C1699310uDG n;
    public CompilationDetailTitlePresenter o;
    public C1398880mOh p;
    public C1699530uDc q;
    public C1699560uDf r;
    public CompilationCollectInteractFragment s;
    public C1699660uDp z;
    public String c = "compilation_detail";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(499));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11303t = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 416));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 560));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 561));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 418));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 417));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 349));
    public final AObjectS170S0100000_33 B = new AObjectS170S0100000_33(this, 276);
    public final AObjectS170S0100000_33 C = new AObjectS170S0100000_33(this, 277);
    public final AObjectS170S0100000_33 D = new AObjectS170S0100000_33(this, 280);
    public final AObjectS170S0100000_33 E = new AObjectS170S0100000_33(this, 275);
    public final AObjectS170S0100000_33 G = new AObjectS170S0100000_33(this, 278);
    public final AObjectS280S0000000_1 H = new AObjectS280S0000000_1(this, 6);

    @Override // X.InterfaceC1699710uDu
    public final C1699700uDt SM() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/detail/CompilationDetailFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CompilationDetailFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1364630lVS
    public final String LJI() {
        return this.c;
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699660uDp lE() {
        return this.z;
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699210uD6 H2() {
        return uV();
    }

    @Override // X.InterfaceC1364630lVS
    public final C1699350uDK r9() {
        return vV();
    }

    @Override // X.InterfaceC1364630lVS
    public final void bV() {
        C1699310uDG c1699310uDG = this.n;
        if (c1699310uDG != null) {
            c1699310uDG.LJFF(true);
        }
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699650uDo tr() {
        return uV().Yk1(null);
    }

    public final C1699210uD6 uV() {
        return (C1699210uD6) this.u.getValue();
    }

    public final C1699350uDK vV() {
        return (C1699350uDK) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1699310uDG c1699310uDG = this.n;
        if (c1699310uDG != null) {
            C1699090uCu c1699090uCu = c1699310uDG.LJJJJ;
            if (c1699090uCu != null) {
                EventBusWrapper.unregister(c1699090uCu);
            }
            C1699090uCu c1699090uCu2 = c1699310uDG.LJJJJI;
            if (c1699090uCu2 != null) {
                EventBusWrapper.unregister(c1699090uCu2);
            }
            if (EventBusWrapper.isRegistered(c1699310uDG)) {
                EventBusWrapper.unregister(c1699310uDG);
            }
        }
        MobTracker.INSTANCE.removeMobContext(this.c);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (MobExp.LIZ()) {
            C1697090u9g.LJIJI(getArguments(), this.c);
        } else {
            MobTracker mobTracker = MobTracker.INSTANCE;
            String str = this.c;
            AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = AFLambdaS386S0000000_28.get$arr$(85);
            mobTracker.getClass();
            MobTracker.LJIIIZ(str, aFLambdaS386S0000000_28);
        }
        this.h = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        CompilationFlow compilationFlowLIZ;
        String uid;
        MixStruct mixStructZk1;
        User user;
        User user2;
        super.onResume();
        MixStruct mixStructZk12 = uV().Zk1();
        if (mixStructZk12 != null && C1699130uCy.LJIJJLI(mixStructZk12)) {
            MixStruct mixStructZk13 = uV().Zk1();
            if (mixStructZk13 != null && (user2 = mixStructZk13.author) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId()) && C1694080u4p.LIZIZ.LJIIIZ() && (mixStructZk1 = uV().Zk1()) != null && (user = mixStructZk1.author) != null && Intrinsics.areEqual(user.isSubscribeMember, Boolean.FALSE)) {
                this.j = true;
                this.F = true;
            }
        }
        if (this.j) {
            this.j = false;
            this.k = false;
            C1699660uDp c1699660uDp = this.z;
            if (c1699660uDp != null && (compilationFlowLIZ = c1699660uDp.LIZ()) != null) {
                compilationFlowLIZ.qU(MapsKt__MapsKt.hashMapOf(TuplesKt.to("reload", Boolean.TRUE)));
            }
            CompilationListFragment compilationListFragment = this.f11302m;
            if (compilationListFragment != null) {
                compilationListFragment.o = true;
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        String str;
        String uid;
        Integer numValueOf;
        String str2;
        String gameContentCollectionId;
        Aweme second;
        User user;
        super.onStop();
        String str3 = this.c;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.h;
        C1699350uDK param = vV();
        MixStruct mixStructZk1 = uV().Zk1();
        C1699210uD6 dataVM = uV();
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", str3);
        Integer numValueOf2 = null;
        if (mixStructZk1 != null) {
            str = mixStructZk1.mixId;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("compilation_id", str);
        if (mixStructZk1 != null && (user = mixStructZk1.author) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        pairArr[2] = TuplesKt.to("author_id", uid);
        pairArr[3] = TuplesKt.to("previous_page", param.LIZLLL);
        pairArr[4] = TuplesKt.to("pre_compilation_id", param.LJIIJ);
        if (mixStructZk1 != null) {
            numValueOf = Integer.valueOf(mixStructZk1.mixPicType);
        } else {
            numValueOf = null;
        }
        pairArr[5] = TuplesKt.to("mix_pic_type", C1699330uDI.LIZ(numValueOf));
        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, null, mixStructZk1, 1);
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        if (mixStructZk1 != null) {
            str2 = mixStructZk1.mixId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("playlist_id", str2);
        if (mixStructZk1 != null) {
            gameContentCollectionId = mixStructZk1.getGameContentCollectionId();
        } else {
            gameContentCollectionId = null;
        }
        eventMapBuilderNewBuilder.appendParam("game_content_collection_id", gameContentCollectionId);
        if (mixStructZk1 != null && C1694890u68.LIZJ(mixStructZk1)) {
            eventMapBuilderNewBuilder.appendParam("mix_id", mixStructZk1.mixId);
            eventMapBuilderNewBuilder.appendParam("mix_category", "compilation");
            eventMapBuilderNewBuilder.appendParam("mix_name", mixStructZk1.mixName);
            Pair<? extends Source, ? extends Aweme> value = dataVM.d.getValue();
            if (value != null && (second = value.getSecond()) != null) {
                numValueOf2 = Integer.valueOf(second.getSeriesPaidStatus());
            }
            eventMapBuilderNewBuilder.appendParam("payment_status", numValueOf2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "detailStayTime", "(Ljava/lang/String;JLcom/ss/android/ugc/aweme/mix/model/MixDetailParam;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Lcom/ss/android/ugc/aweme/mix/refactor/CompilationDataViewModel;)V", ProfileManager.VERSION);
    }

    @Override // X.InterfaceC1364630lVS
    public final void wr(boolean z) {
        CompilationListFragment compilationListFragment = this.f11302m;
        if (compilationListFragment != null) {
            compilationListFragment.MV(1L, z, false, false);
        }
    }

    public final void zV(final long j) {
        if (!isAdded()) {
            return;
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            viewGroup = null;
        }
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0uDa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CompilationListFragment compilationListFragment = this.a.f11302m;
                if (compilationListFragment != null) {
                    compilationListFragment.MV(j, false, false, false);
                }
            }
        });
    }

    @Subscribe
    public final void onAppMixOperation(AbstractC20800816Lb event) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C20801016Ld) {
            if (Intrinsics.areEqual(event.LIZ, vV().LIZ)) {
                this.j = true;
                CompilationListFragment compilationListFragment = this.f11302m;
                if (compilationListFragment != null) {
                    compilationListFragment.o = true;
                    return;
                }
                return;
            }
            return;
        }
        if (!(event instanceof C20800916Lc) || !Intrinsics.areEqual(event.LIZ, vV().LIZ) || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Subscribe
    public final void onFullFeedVideoChangeEvent(C1681480tkV event) {
        String str;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null) {
            String mixId = aweme.getMixId();
            MixStruct mixStructZk1 = uV().Zk1();
            if (mixStructZk1 != null) {
                str = mixStructZk1.mixId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(mixId, str) && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                long j = mixStatisStruct.currentEpisode;
                CompilationListFragment compilationListFragment = this.f11302m;
                if (compilationListFragment != null) {
                    compilationListFragment.MV(j, false, false, false);
                }
            }
        }
    }

    public final void xV(String str, String str2) {
        CompilationCollectInteractFragment compilationCollectInteractFragment;
        CompilationCollectInteractFragment compilationCollectInteractFragment2;
        long j;
        MixStatisStruct mixStatisStruct;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("compilation_collect_interact");
        if (fragmentFindFragmentByTag instanceof CompilationCollectInteractFragment) {
            compilationCollectInteractFragment = (CompilationCollectInteractFragment) fragmentFindFragmentByTag;
        } else {
            compilationCollectInteractFragment = null;
        }
        this.s = compilationCollectInteractFragment;
        if (compilationCollectInteractFragment == null) {
            CompilationCollectInteractFragment compilationCollectInteractFragment3 = new CompilationCollectInteractFragment();
            Bundle bundle = new Bundle();
            bundle.putString("mix_id", vV().LIZ);
            bundle.putString("nid", vV().LJI);
            MixStruct mixStructZk1 = uV().Zk1();
            if (mixStructZk1 != null && (mixStatisStruct = mixStructZk1.statis) != null) {
                j = mixStatisStruct.collectNum;
            } else {
                j = -1;
            }
            bundle.putLong("collect_num", j);
            bundle.putString("previous_page", vV().LIZLLL);
            bundle.putString("collected_uids", vV().LJII);
            compilationCollectInteractFragment3.setArguments(bundle);
            this.s = compilationCollectInteractFragment3;
        }
        CompilationCollectInteractFragment compilationCollectInteractFragment4 = this.s;
        if (compilationCollectInteractFragment4 != null) {
            compilationCollectInteractFragment4.setEnterMethod(str);
        }
        CompilationCollectInteractFragment compilationCollectInteractFragment5 = this.s;
        if (compilationCollectInteractFragment5 != null) {
            compilationCollectInteractFragment5.setEnterFrom(str2);
        }
        CompilationCollectInteractFragment compilationCollectInteractFragment6 = this.s;
        if (compilationCollectInteractFragment6 != null && !compilationCollectInteractFragment6.isAdded() && (compilationCollectInteractFragment2 = this.s) != null) {
            compilationCollectInteractFragment2.show(getChildFragmentManager(), "compilation_collect_interact");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        CompilationListFragment compilationListFragment;
        String str;
        Aweme awemeById;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(view, "view");
        C1296900jkD.LIZJ(vV().LIZ, "mix_video_detail").LJFF();
        super.onViewCreated(view, bundle);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(CompilationListFragment.class.getSimpleName());
        String str6 = null;
        if (fragmentFindFragmentByTag instanceof CompilationListFragment) {
            compilationListFragment = (CompilationListFragment) fragmentFindFragmentByTag;
        } else {
            compilationListFragment = null;
        }
        this.f11302m = compilationListFragment;
        String str7 = "";
        if (compilationListFragment == null) {
            C1699430uDS c1699430uDS = new C1699430uDS();
            c1699430uDS.LIZIZ = true;
            UIMode uIMode = UIMode.AUTO;
            Intrinsics.checkNotNullParameter(uIMode, "<set-?>");
            c1699430uDS.LJI = uIMode;
            SCENE scene = SCENE.DETAIL;
            Intrinsics.checkNotNullParameter(scene, "<set-?>");
            c1699430uDS.LIZ = scene;
            c1699430uDS.LJ = false;
            c1699430uDS.LIZLLL = true;
            c1699430uDS.LJIIJ = this;
            if (C793202wZ.LIZ) {
                c1699430uDS.LJIIL = new ALambdaS917S0100000_33(this, 404);
            }
            String str8 = vV().LIZLLL;
            if (str8 == null) {
                str8 = "";
            }
            long j = vV().LJIIIIZZ;
            long j2 = vV().LJIIIZ;
            String str9 = vV().LJIIJ;
            if (str9 == null) {
                str9 = "";
            }
            C1699440uDT c1699440uDT = new C1699440uDT(j, j2, "compilation_detail", str8, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_compilation_id", str9)));
            CompilationListFragment compilationListFragment2 = new CompilationListFragment();
            compilationListFragment2.g = c1699430uDS;
            compilationListFragment2.h = c1699440uDT;
            compilationListFragment2.f11304m = this;
            ((ArrayList) compilationListFragment2.f11305t).add(new InterfaceC1699600uDj() { // from class: X.0uDV
                @Override // X.InterfaceC1699600uDj
                public final void LIZ() {
                    RecyclerView recyclerViewJV;
                    final CompilationDetailFragmentV2 compilationDetailFragmentV2 = this.LIZ;
                    CompilationListFragment compilationListFragment3 = compilationDetailFragmentV2.f11302m;
                    if (compilationListFragment3 != null && (recyclerViewJV = compilationListFragment3.JV()) != null) {
                        recyclerViewJV.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0uDW
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                if (i2 - i4 != i6 - i8) {
                                    int height = view2.getHeight();
                                    ViewGroup viewGroup = compilationDetailFragmentV2.d;
                                    AppBarLayout appBarLayout = null;
                                    if (viewGroup == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                        viewGroup = null;
                                    }
                                    int height2 = viewGroup.getHeight();
                                    AppBarLayout appBarLayout2 = compilationDetailFragmentV2.e;
                                    if (appBarLayout2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                                    } else {
                                        appBarLayout = appBarLayout2;
                                    }
                                    if (height < height2 - appBarLayout.getHeight()) {
                                        C1699310uDG c1699310uDG = compilationDetailFragmentV2.n;
                                        if (c1699310uDG != null) {
                                            c1699310uDG.LIZ(false);
                                            return;
                                        }
                                        return;
                                    }
                                    C1699310uDG c1699310uDG2 = compilationDetailFragmentV2.n;
                                    if (c1699310uDG2 == null) {
                                        return;
                                    }
                                    c1699310uDG2.LIZ(true);
                                }
                            }
                        });
                        recyclerViewJV.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.mix.refactor.detail.CompilationDetailFragmentV2$registerRecyclerView$1$2
                            public final Lazy a;

                            {
                                this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this.b, 350));
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                                Integer numValueOf;
                                CompilationListFragment compilationListFragment4;
                                CompilationFlow compilationFlowLIZ;
                                List<Aweme> listNl1;
                                LinearLayoutManager linearLayoutManager;
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                CompilationDetailFragmentV2 compilationDetailFragmentV22 = this.b;
                                CompilationDetailTitlePresenter compilationDetailTitlePresenter = compilationDetailFragmentV22.o;
                                if (compilationDetailTitlePresenter != null) {
                                    compilationDetailTitlePresenter.LJFF = i;
                                }
                                C1321610kO4 c1321610kO4 = (C1321610kO4) compilationDetailFragmentV22.f11303t.getValue();
                                if (c1321610kO4 != null) {
                                    c1321610kO4.a.setValue(Boolean.TRUE);
                                }
                                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                                Integer numValueOf2 = null;
                                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                    numValueOf = Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition());
                                } else {
                                    numValueOf = null;
                                }
                                C1699660uDp c1699660uDp = this.b.z;
                                if (c1699660uDp != null && (compilationFlowLIZ = c1699660uDp.LIZ()) != null && (listNl1 = compilationFlowLIZ.nl1()) != null) {
                                    numValueOf2 = Integer.valueOf(((ArrayList) listNl1).size());
                                }
                                if (Intrinsics.areEqual(numValueOf, numValueOf2) && (compilationListFragment4 = this.b.f11302m) != null) {
                                    compilationListFragment4.loadMore();
                                }
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                                CompilationDetailTitlePresenter compilationDetailTitlePresenter;
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerView) > ((Number) this.a.getValue()).intValue() / 2 && (compilationDetailTitlePresenter = this.b.o) != null) {
                                    compilationDetailTitlePresenter.LIZ();
                                }
                            }
                        });
                    }
                }
            });
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.lwo, compilationListFragment2, CompilationListFragment.class.getSimpleName());
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            this.f11302m = compilationListFragment2;
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.show(compilationListFragment);
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1699310uDG c1699310uDG = new C1699310uDG(activity, view, this.c, this.f11302m, this, this);
            c1699310uDG.LJJJJZ = new ACListenerS40S0100000_2(this, 3170);
            c1699310uDG.LJJJJZI = new ACListenerS70S0100000_33(this, 9);
            this.n = c1699310uDG;
            this.o = new CompilationDetailTitlePresenter(activity, view, this);
            this.p = new C1398880mOh(activity, view, this, this);
            this.q = new C1699530uDc(view, this);
            this.r = new C1699560uDf(view);
        }
        C1699350uDK c1699350uDKVV = vV();
        if (c1699350uDKVV != null && (str5 = c1699350uDKVV.LJI) != null && str5.length() != 0) {
            xV("auto", "message");
        }
        C1699410uDQ c1699410uDQ = vV().LJIIJJI;
        if (c1699410uDQ != null && (str = c1699410uDQ.LIZIZ) != null && (awemeById = ((IAwemeService) this.g.getValue()).getAwemeById(str)) != null) {
            C1699410uDQ c1699410uDQ2 = vV().LJIIJJI;
            if (c1699410uDQ2 != null) {
                str2 = c1699410uDQ2.LIZLLL;
            } else {
                str2 = null;
            }
            String str10 = vV().LIZLLL;
            C1699410uDQ c1699410uDQ3 = vV().LJIIJJI;
            if (c1699410uDQ3 != null) {
                str3 = c1699410uDQ3.LIZJ;
            } else {
                str3 = null;
            }
            C1699410uDQ c1699410uDQ4 = vV().LJIIJJI;
            if (c1699410uDQ4 != null) {
                str6 = c1699410uDQ4.LIZ;
            }
            boolean zLJI = C0YRM.LJI();
            String xiguaAuthorUid = awemeById.getXiguaAuthorUid();
            String authorUid = awemeById.getAuthorUid();
            if (str10 == null) {
                str4 = "";
            } else {
                str4 = str10;
            }
            String aid = awemeById.getAid();
            if (aid != null) {
                str7 = aid;
            }
            C0YRM.LJFF(awemeById, 0, C0YRM.LIZIZ(str3, str6, zLJI, xiguaAuthorUid, authorUid, str2, str4, str7, null), str2, str10);
        }
        C1296900jkD.LIZJ(vV().LIZ, "mix_video_detail").LJ();
    }

    public final void wV(Aweme aweme, Map<String, ? extends Object> map) {
        Object obj;
        String str;
        MixStruct mixInfo;
        String str2;
        String str3;
        String str4;
        String str5;
        Object obj2;
        List list;
        String str6;
        long j;
        String str7;
        String str8;
        String str9;
        String str10;
        MixStatisStruct mixStatisStruct;
        String str11 = null;
        if (map != null) {
            obj = map.get("enter_method");
        } else {
            obj = null;
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "compilation_detail";
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            MixStruct mixInfo2 = aweme.getMixInfo();
            if ((mixInfo2 == null || mixInfo2.author == null) && (mixInfo = aweme.getMixInfo()) != null) {
                mixInfo.author = aweme.getAuthor();
            }
            MixStruct mixInfo3 = aweme.getMixInfo();
            if (mixInfo3 != null) {
                str2 = mixInfo3.mixId;
            } else {
                str2 = null;
            }
            C1699230uD8 c1699230uD8LIZ = C1296900jkD.LIZ(str2, "mix_video_play");
            c1699230uD8LIZ.LJIIIIZZ();
            String aid = aweme.getAid();
            if (aid != null && !Intrinsics.areEqual(c1699230uD8LIZ, C1296900jkD.LIZJ) && c1699230uD8LIZ.LJIIIZ()) {
                c1699230uD8LIZ.LIZ = aid;
            }
            MixStruct mixInfo4 = aweme.getMixInfo();
            if (mixInfo4 != null) {
                str3 = mixInfo4.mixId;
            } else {
                str3 = null;
            }
            c1699230uD8LIZ.LJI(str3);
            MixStruct mixInfo5 = aweme.getMixInfo();
            if (mixInfo5 != null) {
                str4 = mixInfo5.mixId;
            } else {
                str4 = null;
            }
            C1296910jkE c1296910jkELIZIZ = C1296900jkD.LIZIZ(str4, "mix_video_play");
            c1296910jkELIZIZ.LIZIZ();
            String aid2 = aweme.getAid();
            if (aid2 != null && !Intrinsics.areEqual(c1296910jkELIZIZ, C1296900jkD.LIZLLL) && c1296910jkELIZIZ.LIZLLL > 0) {
                c1296910jkELIZIZ.LIZ = aid2;
            }
            MixStruct mixInfo6 = aweme.getMixInfo();
            if (mixInfo6 != null) {
                str5 = mixInfo6.mixId;
            } else {
                str5 = null;
            }
            c1296910jkELIZIZ.LIZ(str5);
            if (map != null) {
                obj2 = map.get("awemeList");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof List) {
                list = (List) obj2;
            } else {
                list = null;
            }
            MixVideoParam mixVideoParam = new MixVideoParam();
            mixVideoParam.setMixId(aweme.getMixId());
            mixVideoParam.originCompilationEntrance = vV().LJIIL;
            mixVideoParam.setMixInfo(aweme.getMixInfo());
            mixVideoParam.setPreviousPage(this.c);
            String aid3 = aweme.getAid();
            String str12 = "";
            if (aid3 == null) {
                aid3 = "";
            }
            mixVideoParam.setAid(aid3);
            MixStruct mixStructZk1 = uV().Zk1();
            if (mixStructZk1 != null) {
                str6 = mixStructZk1.mixId;
            } else {
                str6 = null;
            }
            mixVideoParam.preMixId = str6;
            MixStruct mixInfo7 = aweme.getMixInfo();
            if (mixInfo7 != null && (mixStatisStruct = mixInfo7.statis) != null) {
                j = mixStatisStruct.currentEpisode;
            } else {
                j = 1;
            }
            mixVideoParam.enterEpisode = j;
            mixVideoParam.enterMethod = str;
            mixVideoParam.setShowDialogMixList(false);
            mixVideoParam.setStructureEnterMethod(str);
            mixVideoParam.compilationEnterMethod = str;
            C1699410uDQ c1699410uDQ = vV().LJIIJJI;
            if (c1699410uDQ != null) {
                str7 = c1699410uDQ.LIZJ;
            } else {
                str7 = null;
            }
            mixVideoParam.setSearchId(str7);
            C1699410uDQ c1699410uDQ2 = vV().LJIIJJI;
            if (c1699410uDQ2 != null) {
                str8 = c1699410uDQ2.LIZLLL;
            } else {
                str8 = null;
            }
            mixVideoParam.setSearchKeyword(str8);
            C1699410uDQ c1699410uDQ3 = vV().LJIIJJI;
            if (c1699410uDQ3 != null) {
                str9 = c1699410uDQ3.LIZ;
            } else {
                str9 = null;
            }
            mixVideoParam.setSearchResultId(str9);
            C1699410uDQ c1699410uDQ4 = vV().LJIIJJI;
            if (c1699410uDQ4 != null) {
                str10 = c1699410uDQ4.LJ;
            } else {
                str10 = null;
            }
            mixVideoParam.setSearchListId(str10);
            C1699410uDQ c1699410uDQ5 = vV().LJIIJJI;
            if (c1699410uDQ5 != null) {
                str11 = c1699410uDQ5.LIZIZ;
            }
            mixVideoParam.setListItemId(str11);
            HashMap<String, String> map2 = new HashMap<>();
            String str13 = vV().LIZLLL;
            if (str13 != null) {
                str12 = str13;
            }
            map2.put("previous_second_page", str12);
            mixVideoParam.logExtraMap = map2;
            C1699030uCo.LIZ(activity, mixVideoParam, aweme, list, null, new LinkedHashMap());
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String mixId;
        NextLiveData<C1693640u47> nextLiveData;
        NextLiveData<C1693640u47> nextLiveData2;
        NextLiveData<C1693640u47> nextLiveData3;
        CompilationFlow compilationFlowLIZ;
        C1699670uDq c1699670uDq;
        CompilationFlow compilationFlowLIZ2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CompilationFlowParam compilationFlowParam = uV().e;
        if (compilationFlowParam != null) {
            mixId = compilationFlowParam.getMixId();
        } else {
            mixId = null;
        }
        C1296900jkD.LIZJ(mixId, "mix_video_detail").LIZLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a10, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.et3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rc__res_0x7f0a7322);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rc__res_0x7f0a7321);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2sx_res_0x7f0abb05), "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.back_btn), new ACListenerS40S0100000_2(this, 3169));
        uV().Yk1(null).LIZJ.LIZIZ.observe(this, new AObjectS65S0110000_33(this, 0));
        uV().d.observeForever(new C03FA(new ALambdaS917S0100000_33(this, 406)));
        uV().b.observe(this, new AObjectS170S0100000_33(this, 279));
        C1699660uDp c1699660uDpLIZ = C1699650uDo.LIZ(uV().Yk1(null), vV().LIZJ, null, null, 6);
        this.z = c1699660uDpLIZ;
        if (c1699660uDpLIZ != null && (compilationFlowLIZ2 = c1699660uDpLIZ.LIZ()) != null) {
            String str = this.c;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            compilationFlowLIZ2.u = str;
        }
        C1699660uDp c1699660uDp = this.z;
        if (c1699660uDp != null && (c1699670uDq = c1699660uDp.LIZ) != null) {
            c1699670uDq.observeForever(new C03FA(new ALambdaS917S0100000_33(this, 407)));
        }
        C1699660uDp c1699660uDp2 = this.z;
        if (c1699660uDp2 != null && (compilationFlowLIZ = c1699660uDp2.LIZ()) != null) {
            compilationFlowLIZ.qU(null);
        }
        if (MixPaymentSetting.LIZ()) {
            ((C1696590u8s) this.w.getValue()).a.observe(this, new AObjectS170S0100000_33(this, 281));
            C1696600u8t c1696600u8t = (C1696600u8t) this.w.getValue();
            c1696600u8t.getClass();
            C1696580u8r c1696580u8rYk1 = c1696600u8t.Yk1();
            c1696600u8t.c.put("ent_mix_pay_success", c1696580u8rYk1);
            EventCenter.registerJsEventSubscriber("ent_mix_pay_success", c1696580u8rYk1);
            C1681230tk6 c1681230tk6 = (C1681230tk6) this.x.getValue();
            if (c1681230tk6 != null && (nextLiveData3 = c1681230tk6.b) != null) {
                nextLiveData3.observe(this, new AObjectS170S0100000_33(this, 282));
            }
            C1681230tk6 c1681230tk62 = (C1681230tk6) this.x.getValue();
            if (c1681230tk62 != null && (nextLiveData2 = c1681230tk62.d) != null) {
                nextLiveData2.observe(this, new C03FA(new ALambdaS917S0100000_33(this, 405)));
            }
            C1693620u45 c1693620u45 = (C1693620u45) this.x.getValue();
            if (c1693620u45 != null) {
                c1693620u45.gl1("ent_bill_pay_status_change");
            }
            C1693620u45 c1693620u452 = (C1693620u45) this.x.getValue();
            if (c1693620u452 != null) {
                c1693620u452.fl1();
            }
            C1681230tk6 c1681230tk63 = (C1681230tk6) this.y.getValue();
            if (c1681230tk63 != null && (nextLiveData = c1681230tk63.b) != null) {
                nextLiveData.observe(this, new AObjectS170S0100000_33(this, 283));
            }
            C1693620u45 c1693620u453 = (C1693620u45) this.y.getValue();
            if (c1693620u453 != null) {
                c1693620u453.gl1("ent_bill_pay_status_change");
            }
            C1693620u45 c1693620u454 = (C1693620u45) this.y.getValue();
            if (c1693620u454 != null) {
                c1693620u454.fl1();
            }
        }
        C1296900jkD.LIZJ(vV().LIZ, "mix_video_detail").LIZJ();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C0JXY
    public final void zC(View view, Aweme item, String str, Map<String, ? extends Object> map) {
        MixStruct mixInfo;
        Object obj;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        if (str != null) {
            switch (str.hashCode()) {
                case -2076770877:
                    if (str.equals("compilation")) {
                        Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                        FragmentActivity activity = getActivity();
                        Intrinsics.checkNotNull(activity);
                        C1230970i1s.LIZ(activity, CompilationInnerActivity.class);
                        wV(item, map);
                        break;
                    }
                    break;
                case -1880221419:
                    if (str.equals("recommend_title")) {
                        wV(item, map);
                        break;
                    }
                    break;
                case -1878389960:
                    if (str.equals("recommend_video")) {
                        wV(item, map);
                        break;
                    }
                    break;
                case -1030686472:
                    if (str.equals("recommend_more") && (mixInfo = item.getMixInfo()) != null) {
                        String uid = null;
                        if (map != null) {
                            obj = map.get("enter_method");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str2 = (String) obj;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "compilation_detail";
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://mix/detail");
                        smartRouteBuildRoute.withParam("enter_from", "compilation_detail");
                        smartRouteBuildRoute.withParam("event_type", "compilation_detail");
                        smartRouteBuildRoute.withParam("mix_id", mixInfo.mixId);
                        MixStruct mixStructZk1 = uV().Zk1();
                        if (mixStructZk1 != null) {
                            str3 = mixStructZk1.mixId;
                        } else {
                            str3 = null;
                        }
                        smartRouteBuildRoute.withParam("pre_compilation_id", str3);
                        MixStruct mixStructZk12 = uV().Zk1();
                        if (mixStructZk12 != null) {
                            str4 = mixStructZk12.mixId;
                        } else {
                            str4 = null;
                        }
                        smartRouteBuildRoute.withParam("previous_mix_id", str4);
                        smartRouteBuildRoute.withParam("enter_method", str2);
                        smartRouteBuildRoute.withParam("watched_episode", mixInfo.watchedEpisode);
                        User user = mixInfo.author;
                        if (user != null) {
                            uid = user.getUid();
                        }
                        smartRouteBuildRoute.withParam("author_id", uid);
                        smartRouteBuildRoute.withParam("previous_page", "compilation_detail");
                        smartRouteBuildRoute.withParam("event_type", "compilation_detail");
                        smartRouteBuildRoute.withParam("origin_compilation_entrance", vV().LJIIL);
                        smartRouteBuildRoute.open();
                        break;
                    }
                    break;
            }
        }
        MixStruct mixStructZk13 = uV().Zk1();
        if (mixStructZk13 != null && C1699130uCy.LJIJJLI(mixStructZk13)) {
            C1699330uDI.onVipCompilationActionEvent(uV().Zk1(), "click", "profile", "video_detail");
        }
    }
}
