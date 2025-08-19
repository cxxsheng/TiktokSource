package com.bytedance.livesdk.profile;

import X.C925570a5I;
import X.C930750aDe;
import X.C931000aE3;
import X.C931020aE5;
import X.C931050aE8;
import X.C931060aE9;
import X.C931080aEB;
import X.C931110aEE;
import X.C931180aEL;
import X.C931270aEU;
import X.InterfaceC923340a1h;
import X.InterfaceC925580a5J;
import X.InterfaceC931010aE4;
import X.InterfaceC931070aEA;
import Y.ACListenerS59S0100000_22;
import Y.AObjectS160S0100000_22;
import Y.ASListenerS13S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.livesdk.WrapLinearLayoutManager;
import com.bytedance.livesdk.profile.VSProgramListFragment;
import com.bytedance.livesdk.profile.enterlocation.ItemPosition;
import com.bytedance.livesdk.profile.view.VSProgramAdapter;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;

/* loaded from: classes16.dex */
public final class VSProgramListFragment extends AbsFragment {
    public final Function1<? super Integer, Unit> A;
    public final Lazy B;
    public C931050aE8 C;
    public final InterfaceC931010aE4 c;
    public RecyclerView d;
    public RecyclerView e;
    public View f;
    public C931110aEE g;
    public boolean h;
    public ViewStub j;
    public View k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public VSProgramViewModel f7910m;
    public VSProgramAdapter n;
    public String o;
    public String p;
    public boolean q;
    public long r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7911t;
    public String u;
    public String v;
    public int w;
    public C931060aE9 x;
    public boolean y;
    public C931020aE5 z;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/livesdk/profile/VSProgramListFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VSProgramListFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.y = false;
    }

    public final View uV() {
        View view = this.k;
        if (view == null) {
            ViewStub viewStub = this.j;
            if (viewStub != null) {
                return viewStub.inflate();
            }
            return null;
        }
        return view;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        VSProgramViewModel vSProgramViewModel = this.f7910m;
        if (vSProgramViewModel != null) {
            vSProgramViewModel.dl1(false);
        }
        C931020aE5 c931020aE5 = this.z;
        if (c931020aE5 != null) {
            c931020aE5.LIZJ.clear();
            c931020aE5.LIZLLL.clear();
            c931020aE5.LJ = false;
        }
    }

    public VSProgramListFragment() {
        this.u = "";
        this.v = "";
        this.A = new ALambdaS906S0100000_22(this, 289);
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(632));
        this.c = new InterfaceC931010aE4() { // from class: X.0a0r
            @Override // X.InterfaceC931010aE4
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZJ() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC931010aE4
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC931010aE4
            public final void LJFF() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LJI(C930690aDY enterRoom, Bundle bundle) {
                Intrinsics.checkNotNullParameter(enterRoom, "enterRoom");
            }

            @Override // X.InterfaceC931010aE4
            public final void LJII() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIIZ(RecyclerView recyclerView) {
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC931010aE4
            public final int LJIILJJIL() {
                return 0;
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIILL() {
            }

            @Override // X.InterfaceC931010aE4
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIZILJ() {
            }

            @Override // X.InterfaceC931010aE4
            public final boolean isLiveAvailable() {
                return false;
            }

            @Override // X.InterfaceC931010aE4
            public final boolean isNightMode() {
                return true;
            }

            @Override // X.InterfaceC931010aE4
            public final void showToast(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
            }

            @Override // X.InterfaceC931010aE4
            public final void LJIIL(long j, Function1<? super Boolean, Unit> onCheckAction) {
                Intrinsics.checkNotNullParameter(onCheckAction, "onCheckAction");
                onCheckAction.invoke(Boolean.FALSE);
            }
        };
    }

    public final void DP() {
        if (!this.l && isViewValid()) {
            InterfaceC931010aE4 interfaceC931010aE4 = this.c;
            if (interfaceC931010aE4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                interfaceC931010aE4 = null;
            }
            interfaceC931010aE4.LJIIJ();
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            AV(4);
            View viewUV = uV();
            if (viewUV != null) {
                viewUV.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r3 = this;
            super.onResume()
            boolean r0 = r3.getUserVisibleHint()
            r2 = 1
            if (r0 == 0) goto L11
            com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel r0 = r3.f7910m
            if (r0 == 0) goto L11
            r0.dl1(r2)
        L11:
            X.0aE8 r1 = r3.C
            if (r1 == 0) goto L2f
            boolean r0 = r3.h
            if (r0 != 0) goto L30
            boolean r0 = r3.l
            if (r0 != 0) goto L30
            X.0aE4 r0 = r3.c
            if (r0 != 0) goto L27
            java.lang.String r0 = "mHostService"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L27:
            boolean r0 = r0.isLiveAvailable()
            if (r0 == 0) goto L30
        L2d:
            r1.LJII = r2
        L2f:
            return
        L30:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.livesdk.profile.VSProgramListFragment.onResume():void");
    }

    public final void LLILZLL() {
        VSProgramViewModel vSProgramViewModel;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        InterfaceC931010aE4 interfaceC931010aE4 = this.c;
        InterfaceC931010aE4 interfaceC931010aE42 = null;
        if (interfaceC931010aE4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
            interfaceC931010aE4 = null;
        }
        if (!interfaceC931010aE4.isLiveAvailable()) {
            InterfaceC931010aE4 interfaceC931010aE43 = this.c;
            if (interfaceC931010aE43 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
            } else {
                interfaceC931010aE42 = interfaceC931010aE43;
            }
            interfaceC931010aE42.LJIIJJI();
            return;
        }
        String str = this.o;
        if (str != null && !this.l && !this.h && (vSProgramViewModel = this.f7910m) != null && vSProgramViewModel.B) {
            C931050aE8 c931050aE8 = this.C;
            if (c931050aE8 != null && c931050aE8.LIZIZ <= 0) {
                c931050aE8.LIZIZ = System.currentTimeMillis();
            }
            if (!this.y) {
                xV();
            }
            View viewUV = uV();
            if (viewUV != null) {
                viewUV.setVisibility(4);
            }
            VSProgramViewModel vSProgramViewModel2 = this.f7910m;
            if (vSProgramViewModel2 != null) {
                vSProgramViewModel2.Zk1(str, this.A);
            }
            VSProgramViewModel vSProgramViewModel3 = this.f7910m;
            if (vSProgramViewModel3 != null) {
                vSProgramViewModel3.cl1(str, this.p, this.A);
            }
        }
    }

    public final void xV() {
        MutableLiveData<Boolean> mutableLiveData;
        VSProgramViewModel vSProgramViewModel = this.f7910m;
        if (vSProgramViewModel != null) {
            vSProgramViewModel.b.observe(vSProgramViewModel.a, new AObjectS160S0100000_22(this, 187));
        }
        VSProgramViewModel vSProgramViewModel2 = this.f7910m;
        if (vSProgramViewModel2 != null) {
            vSProgramViewModel2.d.observe(vSProgramViewModel2.a, new AObjectS160S0100000_22(this, 188));
        }
        VSProgramViewModel vSProgramViewModel3 = this.f7910m;
        if (vSProgramViewModel3 != null && (mutableLiveData = vSProgramViewModel3.k) != null) {
            mutableLiveData.observe(this, new AObjectS160S0100000_22(this, 189));
        }
        VSProgramViewModel vSProgramViewModel4 = this.f7910m;
        if (vSProgramViewModel4 != null) {
            vSProgramViewModel4.e.observe(vSProgramViewModel4.a, new AObjectS160S0100000_22(this, BuildConfig.VERSION_CODE));
        }
        VSProgramViewModel vSProgramViewModel5 = this.f7910m;
        if (vSProgramViewModel5 != null) {
            vSProgramViewModel5.c.observe(vSProgramViewModel5.a, new AObjectS160S0100000_22(this, 191));
        }
        this.y = true;
    }

    public final void clearData() {
        VSProgramViewModel vSProgramViewModel = this.f7910m;
        if (vSProgramViewModel != null) {
            vSProgramViewModel.A.clear();
            vSProgramViewModel.b = new MutableLiveData<>();
            vSProgramViewModel.j = false;
            vSProgramViewModel.d = new MutableLiveData<>();
            vSProgramViewModel.c = new MutableLiveData<>();
            vSProgramViewModel.k.setValue(Boolean.FALSE);
            vSProgramViewModel.e.setValue("");
            vSProgramViewModel.f7916t = false;
            vSProgramViewModel.B = true;
            vSProgramViewModel.b.removeObservers(vSProgramViewModel.a);
            vSProgramViewModel.e.removeObservers(vSProgramViewModel.a);
            vSProgramViewModel.k.removeObservers(vSProgramViewModel.a);
            vSProgramViewModel.d.removeObservers(vSProgramViewModel.a);
            vSProgramViewModel.c.removeObservers(vSProgramViewModel.a);
        }
        this.y = false;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        AV(8);
        C931050aE8 c931050aE8 = this.C;
        if (c931050aE8 != null && c931050aE8.LJII && !c931050aE8.LJI) {
            HashMap map = new HashMap();
            long j = c931050aE8.LIZIZ;
            long j2 = c931050aE8.LIZ;
            long j3 = j - j2;
            long j4 = c931050aE8.LIZJ;
            long j5 = j4 - j;
            long j6 = c931050aE8.LIZLLL;
            map.put("initial_duration", String.valueOf(j3));
            map.put("request_data_duration", String.valueOf(j5));
            map.put("render_duration", String.valueOf(j6 - j4));
            map.put("duration", String.valueOf(j6 - j2));
            map.put("list_duration", String.valueOf(c931050aE8.LJ));
            map.put("preview_duration", String.valueOf(c931050aE8.LJFF));
            Lazy lazy = ServiceCache.LIZ;
            InterfaceC925580a5J interfaceC925580a5J = (InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class);
            if (interfaceC925580a5J != null) {
                interfaceC925580a5J.sendEvent("vs_program_tab_performance", map);
            }
            c931050aE8.LJI = true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSProgramListFragment(C931270aEU hostService) {
        this();
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        this.c = hostService;
    }

    public final void AV(int i) {
        View view = this.f;
        if (view != null) {
            view.setVisibility(i);
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setVisibility(i);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        VSProgramViewModel vSProgramViewModel;
        RecyclerView recyclerView;
        C931020aE5 c931020aE5;
        super.setUserVisibleHint(z);
        VSProgramViewModel vSProgramViewModel2 = this.f7910m;
        if (vSProgramViewModel2 != null) {
            vSProgramViewModel2.dl1(z);
        }
        if (!z) {
            C931020aE5 c931020aE52 = this.z;
            if (c931020aE52 != null) {
                c931020aE52.LIZJ.clear();
                c931020aE52.LIZLLL.clear();
                c931020aE52.LJ = false;
                return;
            }
            return;
        }
        if (!isViewValid() || this.d == null || (vSProgramViewModel = this.f7910m) == null || !vSProgramViewModel.al1() || (recyclerView = this.d) == null || (c931020aE5 = this.z) == null) {
            return;
        }
        c931020aE5.LIZ(recyclerView);
    }

    public final void vV(long j) {
        List<AlbumItem> listLLLLJI;
        VSProgramAdapter vSProgramAdapter = this.n;
        if (vSProgramAdapter != null && (listLLLLJI = vSProgramAdapter.LLLLJI()) != null) {
            int i = 0;
            for (Object obj : listLLLLJI) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (C930750aDe.LIZIZ((AlbumItem) obj) == j) {
                    C931060aE9 c931060aE9 = this.x;
                    if (c931060aE9 != null) {
                        c931060aE9.LJFF();
                        c931060aE9.LJI();
                        c931060aE9.LJFF = true;
                    }
                    zV(i, true);
                    return;
                }
                i = i2;
            }
        }
    }

    public final boolean wV(String str) {
        List<AlbumItem> listLLLLJI;
        String str2;
        String strSeasonId;
        IEpisodeExtraInfo episodeExtra;
        VSProgramAdapter vSProgramAdapter = this.n;
        if (vSProgramAdapter != null && (listLLLLJI = vSProgramAdapter.LLLLJI()) != null) {
            int i = 0;
            for (Object obj : listLLLLJI) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AlbumItem albumItem = (AlbumItem) obj;
                VSProgramViewModel vSProgramViewModel = this.f7910m;
                if (vSProgramViewModel == null || !vSProgramViewModel.j || i != 0) {
                    Episode episode = albumItem.episode;
                    InterfaceC931010aE4 interfaceC931010aE4 = null;
                    if (episode != null) {
                        str2 = episode.seasonId;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.equals(str2, str)) {
                        IRoom iRoom = albumItem.room;
                        if (iRoom != null && (episodeExtra = iRoom.getEpisodeExtra()) != null) {
                            strSeasonId = episodeExtra.seasonId();
                        } else {
                            strSeasonId = null;
                        }
                        if (TextUtils.equals(strSeasonId, str)) {
                        }
                    }
                    if (i != 0) {
                        InterfaceC931010aE4 interfaceC931010aE42 = this.c;
                        if (interfaceC931010aE42 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                        } else {
                            interfaceC931010aE4 = interfaceC931010aE42;
                        }
                        interfaceC931010aE4.LIZLLL();
                    }
                    zV(i, true);
                    return true;
                }
                i = i2;
            }
        }
        return false;
    }

    public final void qF0(String str, String str2) {
        VSProgramViewModel vSProgramViewModel;
        if (!TextUtils.equals(this.o, str) && !TextUtils.equals(this.p, str2) && (vSProgramViewModel = this.f7910m) != null) {
            vSProgramViewModel.B = true;
        }
        this.o = str;
        this.p = str2;
        VSProgramViewModel vSProgramViewModel2 = this.f7910m;
        if (vSProgramViewModel2 != null) {
            vSProgramViewModel2.n = str;
        }
    }

    public final void zV(int i, boolean z) {
        RecyclerView recyclerView;
        LinearLayoutManager linearLayoutManager;
        if (isViewValid() && this.d != null && (recyclerView = this.d) != null) {
            if (z) {
                ((C931180aEL) this.B.getValue()).LIZ(recyclerView, i);
                return;
            }
            this.B.getValue().getClass();
            if (i == -1) {
                return;
            }
            recyclerView.scrollToPosition(i);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                return;
            }
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [X.0aE1] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewInflate;
        C931000aE3 c931000aE3;
        C931000aE3 c931000aE32;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        VSProgramViewModel vSProgramViewModel = (VSProgramViewModel) ViewModelProviders.of(this, new ViewModelProvider.Factory(this) { // from class: X.0aEK
            public final LifecycleOwner a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                this.a = this;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new VSProgramViewModel(this.a);
            }
        }).get("VSProgramViewModel", VSProgramViewModel.class);
        vSProgramViewModel.p = this.v;
        vSProgramViewModel.n = this.o;
        vSProgramViewModel.q = this.r;
        vSProgramViewModel.r = this.s;
        vSProgramViewModel.s = this.q;
        InterfaceC931010aE4 interfaceC931010aE4 = this.c;
        InterfaceC931010aE4 interfaceC931010aE42 = null;
        if (interfaceC931010aE4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
            interfaceC931010aE4 = null;
        }
        vSProgramViewModel.g = interfaceC931010aE4;
        vSProgramViewModel.h = this.C;
        vSProgramViewModel.f7915m = this.w;
        this.f7910m = vSProgramViewModel;
        InterfaceC931010aE4 interfaceC931010aE43 = this.c;
        if (interfaceC931010aE43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
            interfaceC931010aE43 = null;
        }
        C925570a5I.LIZ = interfaceC931010aE43.isNightMode();
        VSProgramViewModel vSProgramViewModel2 = this.f7910m;
        Intrinsics.checkNotNull(vSProgramViewModel2);
        this.n = new VSProgramAdapter(vSProgramViewModel2);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity()));
        }
        C931060aE9 c931060aE9 = this.x;
        if (c931060aE9 != null && (((c931000aE3 = c931060aE9.LIZ) == null || (c931000aE3.LJII == null && c931060aE9 != null)) && (c931000aE32 = c931060aE9.LIZ) != null)) {
            c931000aE32.LJII = this.d;
        }
        if (getContext() != null) {
            C931080aEB c931080aEB = new C931080aEB(this.f7910m);
            C931020aE5 c931020aE5 = new C931020aE5(new InterfaceC931070aEA() { // from class: X.0aE1
                @Override // X.InterfaceC931070aEA
                public final void LIZJ() {
                    C931050aE8 c931050aE8 = this.LIZ.C;
                    if (c931050aE8 != null && c931050aE8.LIZLLL <= 0) {
                        c931050aE8.LIZLLL = System.currentTimeMillis();
                    }
                }

                @Override // X.InterfaceC931070aEA
                public final void LIZ(int i) {
                    AbstractViewOnAttachStateChangeListenerC930770aDg abstractViewOnAttachStateChangeListenerC930770aDg;
                    RecyclerView recyclerView2 = this.LIZ.d;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (recyclerView2 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC930770aDg) && (abstractViewOnAttachStateChangeListenerC930770aDg = (AbstractViewOnAttachStateChangeListenerC930770aDg) viewHolderFindViewHolderForAdapterPosition) != null) {
                        abstractViewOnAttachStateChangeListenerC930770aDg.j2();
                    }
                }

                @Override // X.InterfaceC931070aEA
                public final void LIZIZ(int i, boolean z) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    AbstractViewOnAttachStateChangeListenerC930770aDg abstractViewOnAttachStateChangeListenerC930770aDg;
                    RecyclerView.LayoutManager layoutManager;
                    ItemPosition itemPosition;
                    int i2;
                    RecyclerView.LayoutManager layoutManager2;
                    RecyclerView.LayoutManager layoutManager3;
                    List<AlbumItem> listLLLLJI;
                    boolean z2;
                    VSProgramViewModel vSProgramViewModel3;
                    RecyclerView recyclerView2 = this.LIZ.d;
                    RecyclerView.LayoutManager layoutManager4 = null;
                    if (recyclerView2 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC930770aDg) {
                        abstractViewOnAttachStateChangeListenerC930770aDg = (AbstractViewOnAttachStateChangeListenerC930770aDg) viewHolderFindViewHolderForAdapterPosition;
                    } else {
                        abstractViewOnAttachStateChangeListenerC930770aDg = null;
                    }
                    if (abstractViewOnAttachStateChangeListenerC930770aDg != null) {
                        if (z && (vSProgramViewModel3 = this.LIZ.f7910m) != null && vSProgramViewModel3.al1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        abstractViewOnAttachStateChangeListenerC930770aDg.i2(z2);
                    }
                    C931060aE9 c931060aE92 = this.LIZ.x;
                    if (c931060aE92 != null) {
                        C931000aE3 c931000aE33 = c931060aE92.LIZ;
                        if (c931000aE33.LIZIZ != null && c931000aE33.LIZLLL) {
                            RecyclerView recyclerView3 = c931000aE33.LJII;
                            if (recyclerView3 != null && recyclerView3.getLayoutManager() != null) {
                                RecyclerView recyclerView4 = c931060aE92.LIZ.LJII;
                                if (recyclerView4 != null) {
                                    layoutManager2 = recyclerView4.getLayoutManager();
                                } else {
                                    layoutManager2 = null;
                                }
                                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type com.bytedance.livesdk.WrapLinearLayoutManager");
                                int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findFirstCompletelyVisibleItemPosition();
                                RecyclerView recyclerView5 = c931060aE92.LIZ.LJII;
                                if (recyclerView5 != null) {
                                    layoutManager3 = recyclerView5.getLayoutManager();
                                } else {
                                    layoutManager3 = null;
                                }
                                Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type com.bytedance.livesdk.WrapLinearLayoutManager");
                                int iFindLastCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager3).findLastCompletelyVisibleItemPosition();
                                int i3 = C930750aDe.LIZ;
                                C931000aE3 c931000aE34 = c931060aE92.LIZ;
                                long j = c931000aE34.LIZJ;
                                VSProgramAdapter vSProgramAdapter = c931000aE34.LJIIIIZZ;
                                if (vSProgramAdapter != null) {
                                    listLLLLJI = vSProgramAdapter.LLLLJI();
                                } else {
                                    listLLLLJI = null;
                                }
                                int iLIZLLL = C930750aDe.LIZLLL(j, listLLLLJI);
                                if (iLIZLLL < 0) {
                                    itemPosition = ItemPosition.BELOW;
                                } else if (iLIZLLL < iFindFirstCompletelyVisibleItemPosition) {
                                    itemPosition = ItemPosition.UPON;
                                } else if (iLIZLLL > iFindLastCompletelyVisibleItemPosition) {
                                    itemPosition = ItemPosition.BELOW;
                                } else {
                                    itemPosition = ItemPosition.IN;
                                }
                            } else {
                                itemPosition = ItemPosition.BELOW;
                            }
                            int i4 = C931030aE6.LIZ[itemPosition.ordinal()];
                            if (i4 != 1) {
                                if (i4 != 2 && i4 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!c931060aE92.LIZLLL && !c931060aE92.LIZJ && !c931060aE92.LJFF) {
                                    C931000aE3 c931000aE35 = c931060aE92.LIZ;
                                    if (c931000aE35.LIZIZ != null && c931000aE35.LIZLLL && c931000aE35.LIZJ != 0) {
                                        C931000aE3 c931000aE36 = c931060aE92.LIZ;
                                        String str = c931000aE36.LJ;
                                        String str2 = c931000aE36.LJFF;
                                        String str3 = c931000aE36.LJI;
                                        HashMap map = new HashMap();
                                        map.put("enter_from", "others_homepage");
                                        map.put("enter_method", "click");
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        map.put("previous_page", str3);
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        map.put("to_user_id", str2);
                                        map.put("is_vs", ProfileManager.VERSION);
                                        map.put("tab_name", "vs_show");
                                        if (str == null) {
                                            str = "";
                                        }
                                        map.put("video_id", str);
                                        C925570a5I.LIZJ("show_profile_just_watched_tag", map);
                                        InterfaceC931010aE4 interfaceC931010aE44 = c931060aE92.LIZ.LIZ;
                                        if (itemPosition == ItemPosition.BELOW) {
                                            i2 = 0;
                                        } else {
                                            i2 = 1;
                                        }
                                        interfaceC931010aE44.LIZ(i2);
                                        c931060aE92.LIZ.LIZ.LJIIZILJ();
                                        VSProgramListFragment vSProgramListFragment = c931060aE92.LIZ.LJIIIZ;
                                        C931110aEE c931110aEE = vSProgramListFragment.g;
                                        if (c931110aEE != null) {
                                            c931110aEE.LIZIZ(new ACListenerS59S0100000_22(vSProgramListFragment, 24));
                                        }
                                    }
                                }
                            } else {
                                c931060aE92.LJI();
                            }
                        } else {
                            c931060aE92.LJI();
                        }
                    }
                    RecyclerView recyclerView6 = this.LIZ.d;
                    if (recyclerView6 != null) {
                        layoutManager = recyclerView6.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof WrapLinearLayoutManager) {
                        RecyclerView recyclerView7 = this.LIZ.d;
                        if (recyclerView7 != null) {
                            layoutManager4 = recyclerView7.getLayoutManager();
                        }
                        Intrinsics.checkNotNull(layoutManager4, "null cannot be cast to non-null type com.bytedance.livesdk.WrapLinearLayoutManager");
                        if (((LinearLayoutManager) layoutManager4).findFirstVisibleItemPosition() >= 12) {
                            C931110aEE c931110aEE2 = this.LIZ.g;
                            if (c931110aEE2 != null) {
                                c931110aEE2.LIZJ(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    C931110aEE c931110aEE3 = this.LIZ.g;
                    if (c931110aEE3 == null) {
                        return;
                    }
                    c931110aEE3.LIZJ(true, false);
                }
            });
            c931020aE5.LIZIZ = new InterfaceC923340a1h() { // from class: X.0a1g
                public final int[] LIZ = new int[2];
                public final int[] LIZIZ = new int[2];

                @Override // X.InterfaceC923340a1h
                public final boolean LIZ(View itemView, RecyclerView parent) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(parent, this.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView, this.LIZIZ);
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(parent.getHeight() + this.LIZ[1], C913390Zle.LIZ(itemView.getContext()));
                    int i = this.LIZIZ[1];
                    if (i >= this.LIZ[1] && i + itemView.getHeight() <= iCoerceAtMost) {
                        return true;
                    }
                    return false;
                }
            };
            this.z = c931020aE5;
            c931080aEB.b = c931020aE5;
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 != null) {
                recyclerView2.addItemDecoration(c931080aEB);
            }
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.n);
        }
        RecyclerView recyclerView4 = this.d;
        Intrinsics.checkNotNull(recyclerView4);
        recyclerView4.addOnScrollListener(new ASListenerS13S0100000_22(this, 0));
        ViewStub viewStub = this.j;
        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
            viewInflate.setVisibility(4);
        } else {
            viewInflate = null;
        }
        this.k = viewInflate;
        xV();
        if (this.h) {
            DP();
        } else if (this.l) {
            View viewUV = uV();
            if (viewUV != null) {
                viewUV.setVisibility(4);
            }
            InterfaceC931010aE4 interfaceC931010aE44 = this.c;
            if (interfaceC931010aE44 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                interfaceC931010aE44 = null;
            }
            interfaceC931010aE44.LJIIJJI();
            clearData();
        } else {
            View viewUV2 = uV();
            if (viewUV2 != null) {
                viewUV2.setVisibility(4);
            }
            InterfaceC931010aE4 interfaceC931010aE45 = this.c;
            if (interfaceC931010aE45 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                interfaceC931010aE45 = null;
            }
            interfaceC931010aE45.LJIILIIL();
            LLILZLL();
        }
        InterfaceC931010aE4 interfaceC931010aE46 = this.c;
        if (interfaceC931010aE46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
        } else {
            interfaceC931010aE42 = interfaceC931010aE46;
        }
        interfaceC931010aE42.LJII();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC931010aE4 interfaceC931010aE4 = this.c;
        InterfaceC931010aE4 interfaceC931010aE42 = null;
        if (interfaceC931010aE4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
            interfaceC931010aE4 = null;
        }
        if (interfaceC931010aE4.LJ()) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d228d, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.li.pr.vsp2", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                Context context = getContext();
                if (context != null) {
                    InterfaceC931010aE4 interfaceC931010aE43 = this.c;
                    if (interfaceC931010aE43 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                        interfaceC931010aE43 = null;
                    }
                    context.setTheme(interfaceC931010aE43.LJIILJJIL());
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(getContext()), R.layout.__res_0x7f0d228d, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                e.toString();
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d228d, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ggv);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrk);
        this.j = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zaq);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wp7);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xjc);
        LiveNestedScrollCoordinatorLayout liveNestedScrollCoordinatorLayout = (LiveNestedScrollCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2__res_0x7f0a7732);
        if (liveNestedScrollCoordinatorLayout != null) {
            InterfaceC931010aE4 interfaceC931010aE44 = this.c;
            if (interfaceC931010aE44 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostService");
                interfaceC931010aE44 = null;
            }
            liveNestedScrollCoordinatorLayout.setProfileRefactorEnable(interfaceC931010aE44.LJIILLIIL());
        }
        InterfaceC931010aE4 interfaceC931010aE45 = this.c;
        if (interfaceC931010aE45 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostService");
        } else {
            interfaceC931010aE42 = interfaceC931010aE45;
        }
        interfaceC931010aE42.LJIIIZ(this.d);
        C931050aE8 c931050aE8 = new C931050aE8();
        this.C = c931050aE8;
        if (c931050aE8.LIZ <= 0) {
            c931050aE8.LIZ = System.currentTimeMillis();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
