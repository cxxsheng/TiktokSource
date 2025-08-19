package com.bytedance.kmp.live.ug.livetab.skylight;

import X.AbstractC384490Evc;
import X.C2005307ma;
import X.C370440EXn;
import X.C384140Ev3;
import X.C384210EvA;
import X.C384320EvL;
import X.C384370EvQ;
import X.C384410EvU;
import X.C384470Eva;
import X.InterfaceC384180Ev7;
import X.InterfaceC384220EvB;
import X.InterfaceC384440EvX;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.bean.base.LiveResponse;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.LiveTabData;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelSetting;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS35S2200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class LiveTabSkylightViewModel extends ISkylightViewModel implements InterfaceC384180Ev7 {
    public final MutableStateFlow<C384320EvL> LIZ;
    public final C384470Eva LIZIZ;
    public final SkyLightOftenWatchViewModel LIZJ;
    public final SkyLightPasterViewModel LIZLLL;
    public final SkylightTabsViewModel LJ;
    public final SkyLightAppointmentViewModel LJFF;
    public final Lazy LJI;
    public final LiveTabTimeRefreshViewModel LJII;
    public final C384410EvU LJIIIIZZ;
    public Job LJIIIZ;
    public final CoroutineScope LJIIJ;
    public final Lazy LJIIJJI;
    public Deferred<LiveResponse<LiveTabData>> LJIIL;
    public final List<AbstractC384490Evc> LJIILIIL;
    public C384210EvA LJIILJJIL;

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel
    public final SkylightTabsViewModel LJIIIZ() {
        return this.LJ;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel
    public final void LJIIJ() {
        BuildersKt__Builders_commonKt.launch$default(this.LJIIJ, null, null, new LiveTabSkylightViewModel$preloadTabs$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new LiveTabSkylightViewModel$preloadTabs$2(this, null), 3, null);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel
    public final void LJII() {
        try {
            Job job = this.LJIIIZ;
            if (job != null && (!job.isCompleted())) {
                job.cancel(new CancellationException("cancel refresh by user"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.sky.LiveTabSkylightViewModel", "cancelRefresh", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            LJIILL(message);
        }
    }

    public static void LJIILL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTabALogger_");
        sb.append("kmp_skylight");
        C370440EXn.LIZJ(StringBuilderCache.release(sb), msg);
    }

    public LiveTabSkylightViewModel(LiveTabSkylightEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.LIZ = StateFlowKt.MutableStateFlow(new C384320EvL(false, NitaOptAB.OPEN_ALL));
        C384470Eva c384470Eva = new C384470Eva();
        this.LIZIZ = c384470Eva;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 105));
        this.LJI = lazy;
        this.LJIIJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(124));
        ArrayList arrayList = new ArrayList();
        this.LJIILIIL = arrayList;
        C384140Ev3 c384140Ev3 = C384140Ev3.LIZIZ;
        KClass<?> kClass = Reflection.getOrCreateKotlinClass(InterfaceC384180Ev7.class);
        c384140Ev3.getClass();
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        synchronized (C384140Ev3.LIZJ) {
            c384140Ev3.LIZ.put(kClass, this);
        }
        c384470Eva.LIZIZ = environment;
        SkyLightOftenWatchViewModel skyLightOftenWatchViewModel = new SkyLightOftenWatchViewModel(c384470Eva);
        this.LIZJ = skyLightOftenWatchViewModel;
        SkyLightPasterViewModel skyLightPasterViewModel = new SkyLightPasterViewModel(c384470Eva);
        this.LIZLLL = skyLightPasterViewModel;
        SkylightTabsViewModel skylightTabsViewModel = new SkylightTabsViewModel(c384470Eva);
        this.LJ = skylightTabsViewModel;
        SkyLightAppointmentViewModel skyLightAppointmentViewModel = new SkyLightAppointmentViewModel(c384470Eva);
        this.LJFF = skyLightAppointmentViewModel;
        this.LJII = new LiveTabTimeRefreshViewModel(this);
        C384410EvU c384410EvU = LiveTabSkyLightTopLabelSetting.LIZ().LIZ ? new C384410EvU(c384470Eva) : null;
        this.LJIIIIZZ = c384410EvU;
        arrayList.add(skyLightOftenWatchViewModel);
        SkyLightHistoryViewModel skyLightHistoryViewModel = skyLightOftenWatchViewModel.LJII;
        if (skyLightHistoryViewModel != null) {
            arrayList.add(skyLightHistoryViewModel);
        }
        arrayList.add(skyLightPasterViewModel);
        arrayList.add(skylightTabsViewModel);
        arrayList.add(skyLightAppointmentViewModel);
        arrayList.add(lazy.getValue());
        if (c384410EvU != null) {
            arrayList.add(c384410EvU);
        }
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel
    public final KMPTabUIInfo LJIIL(int i) {
        Object next;
        Object next2;
        String str;
        SkylightTabsViewModel skylightTabsViewModel = this.LJ;
        Iterator<T> it = skylightTabsViewModel.LJI.LIZ.getValue().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((KMPTabUIInfo) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) next;
        Iterator<T> it2 = skylightTabsViewModel.LJI.LIZ.getValue().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((KMPTabUIInfo) next2).LIZJ == skylightTabsViewModel.LJI.LIZIZ) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        KMPTabUIInfo kMPTabUIInfo2 = (KMPTabUIInfo) next2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update select tab by Id , cur selected tab is ");
        if (kMPTabUIInfo != null) {
            str = kMPTabUIInfo.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        skylightTabsViewModel.LIZIZ(StringBuilderCache.release(sb));
        if (kMPTabUIInfo == null || Intrinsics.areEqual(kMPTabUIInfo, kMPTabUIInfo2)) {
            return null;
        }
        skylightTabsViewModel.LJI.LIZIZ = kMPTabUIInfo.LIZJ;
        kMPTabUIInfo.LJFF.setValue(Boolean.TRUE);
        if (kMPTabUIInfo2 != null) {
            kMPTabUIInfo2.LJFF.setValue(Boolean.FALSE);
        }
        return kMPTabUIInfo;
    }

    public final void LJIILIIL(C384320EvL c384320EvL) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        InterfaceC384440EvX interfaceC384440EvX;
        boolean z = c384320EvL.LIZIZ;
        int i7 = 0;
        int i8 = 12;
        if (z) {
            i = 0;
        } else {
            i = 12;
        }
        c384320EvL.LJIILL = i;
        if (z) {
            i2 = 0;
        } else {
            i2 = 12;
        }
        c384320EvL.LJIJ = i2;
        if (c384320EvL.LIZLLL || c384320EvL.LJ) {
            i8 = 0;
        }
        c384320EvL.LJIJJLI = i8;
        this.LIZ.setValue(c384320EvL);
        if (!c384320EvL.LIZIZ) {
            i3 = 0;
        } else {
            i3 = c384320EvL.LJIIIIZZ + c384320EvL.LJIIIZ + c384320EvL.LJIIJ;
        }
        if (!c384320EvL.LIZLLL) {
            i4 = 0;
        } else {
            i4 = c384320EvL.LJIILJJIL + c384320EvL.LJIILL + c384320EvL.LJIILLIIL;
        }
        int i9 = i3 + i4;
        if (!c384320EvL.LJ) {
            i5 = 0;
        } else {
            i5 = c384320EvL.LJIIZILJ + c384320EvL.LJIJ + c384320EvL.LJIJI;
        }
        int i10 = i9 + i5;
        if (!c384320EvL.LJFF) {
            i6 = 0;
        } else {
            i6 = c384320EvL.LJIJJ;
        }
        int i11 = i10 + i6;
        if (c384320EvL.LIZ) {
            i7 = c384320EvL.LJII;
        }
        int i12 = i11 + i7;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.LIZIZ.LIZIZ;
        if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
            interfaceC384440EvX.LJ(i12);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustSkylightHeight --- ");
        sb.append(c384320EvL);
        C370440EXn.LIZJ("kmp_skylight", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel
    public final void LJIIIIZZ(C384370EvQ refreshInfo, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        if (this.LJIIL != null) {
            LJIILL("preLoadTask has created, return");
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.LJIIJ, null, null, new LiveTabSkylightViewModel$doSkyLightPreLoad$1(this, refreshInfo, map, null), 3, null);
        }
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel
    public final void LJIIJJI(C384370EvQ refreshInfo, Map<String, String> map) {
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        InterfaceC384220EvB interfaceC384220EvB;
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        Job job = this.LJIIIZ;
        boolean z = true;
        if (job != null && job.isActive()) {
            return;
        }
        try {
            if (!Intrinsics.areEqual(refreshInfo.LIZ, "preload") && (liveTabSkylightEnvironment = this.LIZIZ.LIZIZ) != null && (interfaceC384220EvB = liveTabSkylightEnvironment.LIZLLL) != null) {
                Pair<Integer, String> pairLJI = this.LJ.LJI();
                if (this.LJIIL == null) {
                    z = false;
                }
                interfaceC384220EvB.LIZLLL(new C2005307ma(z, pairLJI));
            }
            this.LJIIIZ = BuildersKt__Builders_commonKt.launch$default(this.LJIIJ, null, null, new LiveTabSkylightViewModel$refreshSkyLight$1(this, refreshInfo, map, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.sky.LiveTabSkylightViewModel", "refreshSkyLight", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSkyLight exception: ");
            sb.append(e.getMessage());
            LJIILL(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04f9 A[PHI: r1
      0x04f9: PHI (r1v22 java.lang.String) = (r1v12 java.lang.String), (r1v23 java.lang.String) binds: [B:253:0x04f7, B:251:0x04f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04fd A[PHI: r1
      0x04fd: PHI (r1v21 java.lang.String) = (r1v12 java.lang.String), (r1v22 java.lang.String) binds: [B:253:0x04f7, B:255:0x04fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0541 A[PHI: r1
      0x0541: PHI (r1v19 java.lang.String) = (r1v14 java.lang.String), (r1v20 java.lang.String) binds: [B:284:0x053f, B:282:0x053c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.kmp.live.bean.live_tab.LiveTabData r25, X.C384370EvQ r26) {
        /*
            Method dump skipped, instructions count: 1646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel.LJIILJJIL(com.bytedance.kmp.live.bean.live_tab.LiveTabData, X.0EvQ):void");
    }

    @Override // X.InterfaceC384180Ev7
    public final void LIZ(String str, String str2, List feedItems) {
        Intrinsics.checkNotNullParameter(feedItems, "feedItems");
        if (feedItems.isEmpty()) {
            return;
        }
        LiveKMPWrapperKt.LIZ(new ALambdaS35S2200000_8(feedItems, (List<FeedItem>) this, (LiveTabSkylightViewModel) str, str2, (String) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098 A[Catch: Exception -> 0x00d6, TryCatch #1 {Exception -> 0x00d6, blocks: (B:37:0x008f, B:38:0x0092, B:39:0x0094, B:41:0x0098, B:43:0x009c, B:46:0x00a4, B:49:0x00bf, B:30:0x0075, B:31:0x0078), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[Catch: Exception -> 0x00d6, TryCatch #1 {Exception -> 0x00d6, blocks: (B:37:0x008f, B:38:0x0092, B:39:0x0094, B:41:0x0098, B:43:0x009c, B:46:0x00a4, B:49:0x00bf, B:30:0x0075, B:31:0x0078), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4 A[Catch: Exception -> 0x00d6, TryCatch #1 {Exception -> 0x00d6, blocks: (B:37:0x008f, B:38:0x0092, B:39:0x0094, B:41:0x0098, B:43:0x009c, B:46:0x00a4, B:49:0x00bf, B:30:0x0075, B:31:0x0078), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf A[Catch: Exception -> 0x00d6, TRY_LEAVE, TryCatch #1 {Exception -> 0x00d6, blocks: (B:37:0x008f, B:38:0x0092, B:39:0x0094, B:41:0x0098, B:43:0x009c, B:46:0x00a4, B:49:0x00bf, B:30:0x0075, B:31:0x0078), top: B:58:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(X.C384370EvQ r15, java.util.Map<java.lang.String, java.lang.String> r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel.LJIILLIIL(X.0EvQ, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(X.C384370EvQ r11, java.util.Map<java.lang.String, java.lang.String> r12, kotlin.coroutines.Continuation<? super com.bytedance.kmp.live.bean.base.LiveResponse<com.bytedance.kmp.live.bean.live_tab.LiveTabData>> r13) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel.LJIIZILJ(X.0EvQ, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
