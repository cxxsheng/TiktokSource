package com.ss.android.ugc.aweme.memories.component.data;

import X.AbstractC767230TwU;
import X.C0SKJ;
import X.C1346500l2D;
import X.C1346540l2H;
import X.C1374970lm8;
import X.C1383300lzZ;
import X.C1386670m50;
import X.C1386710m54;
import X.C1387700m6f;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1374890lm0;
import X.InterfaceC1374940lm5;
import X.InterfaceC1386740m57;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.share.ShareLocalData;
import com.ss.android.ugc.aweme.feed.utils.ShareVideoDownloader;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.memories.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniSurfaceCompanionView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS190S1200000_29;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public final class MemoriesDataComponent extends LogicComponent<InterfaceC1374940lm5> implements InterfaceC1374940lm5, C0SKJ, InterfaceC1386740m57, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final QLiveData<Pair<Integer, Boolean>> b;
    public final QLiveData<Integer> c;
    public final QLiveData<Unit> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public long j;
    public PlaceholderAweme k;
    public final C1374970lm8 l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f11220m;
    public final HashMap<String, List<PackComposer>> n;
    public final List<Aweme> o;
    public final Map<ShareVideoDownloader, Pair<C1386670m50, VEFileDownloadListener>> p;
    public final Lazy q;
    public final Lazy r;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1374940lm5
    public final QLiveData<Integer> getMemoriesShowLoadingEvent() {
        return this.c;
    }

    @Override // X.InterfaceC1374940lm5
    public final QLiveData<Unit> ri0() {
        return this.d;
    }

    @Override // X.InterfaceC1374940lm5
    public final QLiveData<Pair<Integer, Boolean>> yP() {
        return this.b;
    }

    public final InfiniComposer t0() {
        return (InfiniComposer) this.g.getValue(this, s[2]);
    }

    public final LaunchConfig u0() {
        return (LaunchConfig) this.i.getValue(this, s[4]);
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, s[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        MemoriesDataCenter.LJ(this);
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 407));
        }
    }

    public final void B0() {
        String aid;
        Aweme aweme = this.f11220m;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1374970lm8 c1374970lm8 = this.l;
            String str = String.format("player_%s", Arrays.copyOf(new Object[]{aid}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            c1374970lm8.LIZJ = str;
            String str2 = this.l.LIZJ;
            if (str2 == null) {
                return;
            }
            MemoriesTimer.LIZ(str2).LIZJ();
        }
    }

    public final void z0() {
        View viewLIZ;
        C1387700m6f.LIZIZ("MemoriesDataComponent", "[hidePlaceHolder][data]");
        Iterator<T> it = x0().Ky().iterator();
        while (it.hasNext()) {
            InfiniSurfaceCompanionView infiniSurfaceCompanionView = ((InfiniWindow) it.next()).f13228t;
            if (infiniSurfaceCompanionView != null && (viewLIZ = InfiniSurfaceCompanionView.LIZ(infiniSurfaceCompanionView)) != null) {
                viewLIZ.setVisibility(8);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesDataComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesDataComponent.class, "memoriesTarotFlowLogicApi", "getMemoriesTarotFlowLogicApi()Lcom/ss/android/ugc/aweme/memories/component/tarotflow/MemoriesTarotFlowLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesDataComponent.class, "composer", "getComposer()Lcom/ss/android/ugc/aweme/services/composer/editor/InfiniComposer;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesDataComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MemoriesDataComponent.class, "playerConfig", "getPlayerConfig()Lcom/ss/android/ugc/aweme/services/social/memories/sharememories/model/LaunchConfig;", 0);
        Reflection.property1(propertyReference1Impl5);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void I0() {
        boolean zIsPlaying;
        InterfaceC741680SwN interfaceC741680SwNR5 = x0().r5();
        InterfaceC1374890lm0 interfaceC1374890lm0 = (InterfaceC1374890lm0) this.f.getValue(this, s[1]);
        String uuid = ((PackComposer) CollectionsKt___CollectionsKt.first((List) t0().getPacks())).getUuid();
        if (uuid == null) {
            uuid = "";
        }
        if (Intrinsics.areEqual(interfaceC1374890lm0.K00(uuid), Boolean.TRUE)) {
            zIsPlaying = false;
        } else {
            zIsPlaying = x0().isPlaying();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updatePackData1][data] curPack:");
        sb.append(interfaceC741680SwNR5.getData().getUuid());
        sb.append(" isPlay:");
        sb.append(zIsPlaying);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        x0().K81(InfiniWindowsPreviewApi.PackFrom.UPDATE_PACKS, true, zIsPlaying, new ALambdaS491S0200000_18(this, interfaceC741680SwNR5, 16));
    }

    public final void A0() {
        C1386710m54 c1386710m54;
        long jLongValue;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesDataService iMemoriesDataServiceDataService;
        String str = this.l.LIZJ;
        if (str != null && (c1386710m54 = (C1386710m54) ((LinkedHashMap) MemoriesTimer.LIZ).get(str)) != null) {
            long jLIZ = c1386710m54.LIZ();
            IExternalService orNull = IExternalService.Companion.getOrNull();
            long jLongValue2 = 0;
            if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesDataServiceDataService = iMemoriesServiceMemoriesService.dataService()) != null) {
                Long l = iMemoriesDataServiceDataService.totalCountOf(MemoryType.LOCAL);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l2 = iMemoriesDataServiceDataService.totalCountOf(MemoryType.AWEME);
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
            } else {
                jLongValue = 0;
                jLongValue2 = 0;
            }
            List<Aweme> list = MemoriesDataCenter.LIZ;
            int size = MemoriesDataCenter.LIZLLL(AFLambdaS387S0000000_29.get$arr$(115)).size();
            int size2 = MemoriesDataCenter.LIZLLL(AFLambdaS387S0000000_29.get$arr$(114)).size();
            LaunchConfig launchConfigU0 = u0();
            int size3 = this.l.LIZ.size();
            C1374970lm8 c1374970lm8 = this.l;
            boolean z = c1374970lm8.LIZIZ;
            long j = jLongValue + jLongValue2;
            List<Memento> list2 = c1374970lm8.LIZLLL;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!(((Memento) next).getPlayerAweme() instanceof LocalThemeVideoMemoryAweme)) {
                    arrayList.add(next);
                }
            }
            int size4 = arrayList.size();
            List<Memento> list3 = this.l.LIZLLL;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) list3).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((Memento) next2).getPlayerAweme() instanceof LocalThemeVideoMemoryAweme) {
                    arrayList2.add(next2);
                }
            }
            MemoriesPlayerMob.LJJII(launchConfigU0, jLIZ, size3, z, jLongValue, jLongValue2, j, size4, arrayList2.size(), size2, size);
            C1374970lm8 c1374970lm82 = this.l;
            c1374970lm82.LIZ.clear();
            c1374970lm82.LIZIZ = false;
            c1374970lm82.LIZJ = null;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        MemoriesDataCenter.LJIIIIZZ(this);
        Iterator<Map.Entry<String, List<PackComposer>>> it = this.n.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
        this.n.clear();
        ((ArrayList) this.o).clear();
        t0().getPacks().clear();
        Map<ShareVideoDownloader, Pair<C1386670m50, VEFileDownloadListener>> map = this.p;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            ShareVideoDownloader shareVideoDownloader = (ShareVideoDownloader) entry.getKey();
            C1386670m50 videoDownloadResultInfo = (C1386670m50) ((Pair) entry.getValue()).getFirst();
            VEFileDownloadListener listener = (VEFileDownloadListener) ((Pair) entry.getValue()).getSecond();
            shareVideoDownloader.getClass();
            Intrinsics.checkNotNullParameter(videoDownloadResultInfo, "videoDownloadResultInfo");
            Intrinsics.checkNotNullParameter(listener, "listener");
            IStoryService iStoryService = (IStoryService) shareVideoDownloader.LIZ.getValue();
            String str = videoDownloadResultInfo.LIZLLL;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            iStoryService.removeVEFileDownloadListener(str, listener);
            ShareVideoDownloader shareVideoDownloader2 = (ShareVideoDownloader) entry.getKey();
            C1386670m50 videoDownloadResultInfo2 = (C1386670m50) ((Pair) entry.getValue()).getFirst();
            shareVideoDownloader2.getClass();
            Intrinsics.checkNotNullParameter(videoDownloadResultInfo2, "videoDownloadResultInfo");
            IStoryService iStoryService2 = (IStoryService) shareVideoDownloader2.LIZ.getValue();
            String str3 = videoDownloadResultInfo2.LIZLLL;
            if (str3 != null) {
                str2 = str3;
            }
            iStoryService2.destroyFileDownloader(str2);
            linkedHashMap.put(Unit.INSTANCE, entry.getValue());
        }
        A0();
        this.f11220m = null;
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
    }

    @Override // X.InterfaceC1374940lm5
    public final Aweme sG0(int i) {
        if (i >= 0 && i < ((ArrayList) this.o).size()) {
            return (Aweme) ((ArrayList) this.o).get(i);
        }
        return null;
    }

    public final void E0(MemoriesPlaceHolderView.StatusType statusType) {
        View viewLIZ;
        Object next;
        InfiniSurfaceCompanionView infiniSurfaceCompanionView;
        InterfaceC741680SwN interfaceC741680SwNR5 = x0().r5();
        Iterator<T> it = x0().Ky().iterator();
        while (true) {
            viewLIZ = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbstractC767230TwU) next).k, interfaceC741680SwNR5)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniWindow infiniWindow = (InfiniWindow) next;
        if (infiniWindow != null && (infiniSurfaceCompanionView = infiniWindow.f13228t) != null && (viewLIZ = InfiniSurfaceCompanionView.LIZ(infiniSurfaceCompanionView)) != null) {
            viewLIZ.setVisibility(0);
        }
        ((C1346500l2D) this.r.getValue()).LIZ.invoke(new Pair<>(statusType, viewLIZ));
    }

    @Override // X.InterfaceC1374940lm5
    public final Aweme mY(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Iterator<Map.Entry<String, List<PackComposer>>> it = this.n.entrySet().iterator();
        while (true) {
            Aweme aweme = null;
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<String, List<PackComposer>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<String, List<PackComposer>> entry = next;
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            List<PackComposer> value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            Iterator<T> it2 = value.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((PackComposer) next2).getUuid(), pack.getData().getUuid())) {
                        if (next2 != null) {
                            Iterator<Aweme> it3 = this.o.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Aweme next3 = it3.next();
                                if (Intrinsics.areEqual(next3.getAid(), key)) {
                                    aweme = next3;
                                    break;
                                }
                            }
                            return aweme;
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1374940lm5
    public final void vd1(PlaceholderAweme.StatusType status) {
        Intrinsics.checkNotNullParameter(status, "status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[addOrUpdatePlaceHolder][data] status:");
        sb.append(status);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        Iterator<T> it = t0().getPacks().iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (CommonUtilsKt.LIZJ((PackComposer) next)) {
                if (next != null) {
                    Iterator it2 = ((ArrayList) this.o).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof PlaceholderAweme) {
                            obj = next2;
                            break;
                        }
                    }
                    Aweme aweme = (Aweme) obj;
                    if (aweme != null) {
                        ((PlaceholderAweme) aweme).setType(status);
                        return;
                    }
                    return;
                }
            }
        }
        this.k.setType(status);
        LLJJJJ(CollectionsKt__CollectionsKt.arrayListOf(this.k), false);
    }

    public MemoriesDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new QLiveData<>();
        this.c = new QLiveData<>();
        this.d = new QLiveData<>();
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC1374890lm0.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniComposer.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.i = C680170QfM.LIZ(diContainer, LaunchConfig.class);
        this.k = new PlaceholderAweme();
        this.l = new C1374970lm8();
        this.n = new HashMap<>();
        this.o = new ArrayList();
        this.p = new LinkedHashMap();
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(389));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 414));
    }

    public final void F0(PlaceholderAweme.StatusType status) {
        MemoriesPlaceHolderView.StatusType statusType;
        View viewLIZ;
        Object next;
        InfiniSurfaceCompanionView infiniSurfaceCompanionView;
        Intrinsics.checkNotNullParameter(status, "status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showPlaceHolder][data] status:");
        sb.append(status);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        vd1(status);
        int i = C1346540l2H.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    statusType = MemoriesPlaceHolderView.StatusType.DEFAULT;
                } else {
                    statusType = MemoriesPlaceHolderView.StatusType.REQUEST_PERMISSION;
                }
            } else {
                statusType = MemoriesPlaceHolderView.StatusType.NET_ERROR;
            }
        } else {
            statusType = MemoriesPlaceHolderView.StatusType.EMPTY;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = x0().r5();
        Iterator<T> it = x0().Ky().iterator();
        while (true) {
            viewLIZ = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbstractC767230TwU) next).k, interfaceC741680SwNR5)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniWindow infiniWindow = (InfiniWindow) next;
        if (infiniWindow != null && (infiniSurfaceCompanionView = infiniWindow.f13228t) != null && (viewLIZ = InfiniSurfaceCompanionView.LIZ(infiniSurfaceCompanionView)) != null) {
            viewLIZ.setVisibility(0);
        }
        ((C1346500l2D) this.r.getValue()).LIZ.invoke(new Pair<>(statusType, viewLIZ));
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onAwemeDataRemovedFromDeleteCheck][data] awemeId=");
        sb.append(str);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onAwemeDataRemovedFromDeleteCheck][data] before deleteData awemeList:");
        sb2.append(((ArrayList) this.o).size());
        sb2.append(" awemePackMap:");
        sb2.append(this.n.size());
        sb2.append(" composer.packs:");
        sb2.append(t0().getPacks().size());
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb2));
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), str)) {
                it.remove();
            }
        }
        List<PackComposer> listRemove = this.n.remove(str);
        if (listRemove == null) {
            return;
        }
        Iterator<T> it2 = listRemove.iterator();
        while (it2.hasNext()) {
            t0().getPacks().remove(it2.next());
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[onAwemeDataRemovedFromDeleteCheck][data] after deleteData awemeList:");
        sb3.append(((ArrayList) this.o).size());
        sb3.append(" awemePackMap:");
        sb3.append(this.n.size());
        sb3.append(" composer.packs:");
        sb3.append(t0().getPacks().size());
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb3));
        if (t0().getPacks().isEmpty()) {
            F0(PlaceholderAweme.StatusType.EMPTY);
            this.b.setValue(new Pair<>(0, Boolean.FALSE));
        }
        I0();
    }

    @Override // X.InterfaceC1374940lm5
    public final Pair<Integer, Integer> gu(InterfaceC741680SwN pack) {
        int i;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Aweme awemeMY = mY(pack);
        int i2 = 0;
        if (awemeMY == null) {
            return TuplesKt.to(0, 0);
        }
        Iterator it = ((ArrayList) this.o).iterator();
        int i3 = 0;
        while (true) {
            i = -1;
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), awemeMY.getAid())) {
                    break;
                }
                i3++;
            } else {
                i3 = -1;
                break;
            }
        }
        HashMap<String, List<PackComposer>> map = this.n;
        String aid = awemeMY.getAid();
        if (aid == null) {
            aid = "";
        }
        List<PackComposer> list = map.get(aid);
        if (list != null) {
            Iterator<PackComposer> it2 = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getUuid(), pack.getData().getUuid())) {
                    i = i4;
                    break;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i >= 0) {
            i2 = i;
        }
        return TuplesKt.to(Integer.valueOf(i3), Integer.valueOf(i2));
    }

    @Override // X.C0SKJ
    public final void LJLJLLL(InfiniWindowsDealerView dealerView, List<InfiniWindow> windows) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(windows, "windows");
        for (InfiniWindow infiniWindow : windows) {
            MemoriesPlaceHolderView memoriesPlaceHolderView = new MemoriesPlaceHolderView(C2274291DtI.LJFF(this), null, -1);
            memoriesPlaceHolderView.D1(this, (MutableStateContainer) this.q.getValue(), (C1346500l2D) this.r.getValue());
            InfiniSurfaceCompanionView infiniSurfaceCompanionView = infiniWindow.f13228t;
            if (infiniSurfaceCompanionView != null) {
                infiniSurfaceCompanionView.addView(memoriesPlaceHolderView, -1, new FrameLayout.LayoutParams(-1, -1));
            }
            InfiniSurfaceCompanionView infiniSurfaceCompanionView2 = infiniWindow.f13228t;
            if (infiniSurfaceCompanionView2 != null && (viewLIZ = InfiniSurfaceCompanionView.LIZ(infiniSurfaceCompanionView2)) != null) {
                viewLIZ.setVisibility(8);
            }
        }
    }

    public final void D0(Aweme aweme, InterfaceC741680SwN interfaceC741680SwN) {
        String aid;
        InfiniPackData data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showOrHidePlaceHolder][data] aweme:");
        String uuid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" curPack:");
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null) {
            uuid = data.getUuid();
        }
        sb.append(uuid);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        if (aweme instanceof PlaceholderAweme) {
            C1387700m6f.LIZIZ("MemoriesDataComponent", "[showOrHidePlaceHolder1][data]");
            F0(((PlaceholderAweme) aweme).getType());
            return;
        }
        if (interfaceC741680SwN != null && (CommonUtilsKt.LJ(interfaceC741680SwN) || CommonUtilsKt.LJFF(interfaceC741680SwN))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[showOrHidePlaceHolder2][data] isPlaceHolderDownloadImage:");
            sb2.append(CommonUtilsKt.LJ(interfaceC741680SwN));
            sb2.append(" isPlaceHolderDownloadVideo:");
            sb2.append(CommonUtilsKt.LJFF(interfaceC741680SwN));
            C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb2));
            E0(MemoriesPlaceHolderView.StatusType.DOWNLOAD);
            return;
        }
        if (interfaceC741680SwN != null) {
            List<InfiniClipOriginalData> originDataList = interfaceC741680SwN.getData().getOriginDataList();
            if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                    Intrinsics.checkNotNullParameter(infiniClipOriginalData, "<this>");
                    if (Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), "place_holder_download_image_fail")) {
                        C1387700m6f.LIZIZ("MemoriesDataComponent", "[showOrHidePlaceHolder3][data] isPlaceHolderDownloadImageFail");
                        E0(MemoriesPlaceHolderView.StatusType.IMAGE_DOWNLOAD_FAIL);
                        return;
                    }
                }
            }
            List<InfiniClipOriginalData> originDataList2 = interfaceC741680SwN.getData().getOriginDataList();
            if (!(originDataList2 instanceof Collection) || !originDataList2.isEmpty()) {
                for (InfiniClipOriginalData infiniClipOriginalData2 : originDataList2) {
                    Intrinsics.checkNotNullParameter(infiniClipOriginalData2, "<this>");
                    if (Intrinsics.areEqual(infiniClipOriginalData2.getOriginResourcePath(), "place_holder_download_video_fail")) {
                        C1387700m6f.LIZIZ("MemoriesDataComponent", "[showOrHidePlaceHolder4][data] isPlaceHolderDownloadVideoFail");
                        E0(MemoriesPlaceHolderView.StatusType.VIDEO_DOWNLOAD_FAIL);
                        return;
                    }
                }
            }
        }
        C1387700m6f.LIZIZ("MemoriesDataComponent", "[showOrHidePlaceHolder5][data] hidePlaceHolder");
        z0();
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onAwemeDataRemoved][data] startPos=");
        sb.append(i);
        sb.append(" size=");
        sb.append(i2);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        if (i != -1 && i < ((ArrayList) this.o).size() && i + i2 <= ((ArrayList) this.o).size()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onAwemeDataRemoved][data] before deleteData awemeList:");
            sb2.append(((ArrayList) this.o).size());
            sb2.append(" awemePackMap:");
            sb2.append(this.n.size());
            sb2.append(" composer.packs:");
            sb2.append(t0().getPacks().size());
            C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb2));
            Iterator it = ((ArrayList) this.o).iterator();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            int i4 = 0;
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (i <= i3 && i4 <= i2) {
                    it.remove();
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    arrayList.add(aid);
                    i4++;
                }
                i3++;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List<PackComposer> listRemove = this.n.remove(it2.next());
                if (listRemove != null) {
                    Iterator<T> it3 = listRemove.iterator();
                    while (it3.hasNext()) {
                        t0().getPacks().remove(it3.next());
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[onAwemeDataRemoved][data] after deleteData awemeList:");
            sb3.append(((ArrayList) this.o).size());
            sb3.append(" awemePackMap:");
            sb3.append(this.n.size());
            sb3.append(" composer.packs:");
            sb3.append(t0().getPacks().size());
            C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb3));
            if (t0().getPacks().isEmpty()) {
                F0(PlaceholderAweme.StatusType.EMPTY);
                this.b.setValue(new Pair<>(0, Boolean.FALSE));
            }
            I0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Object next;
        PlaceholderAweme placeholderAweme;
        boolean z2;
        VideoUrlModel playAddrH264;
        FragmentActivity fragmentActivity;
        String enterFrom;
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onAwemeDataAdded][data] size:");
        sb.append(awemes.size());
        sb.append(" fromInit=");
        sb.append(z);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onAwemeDataAdded][data] fetchTime:");
            sb2.append(jCurrentTimeMillis);
            C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb2));
        }
        Iterator it = ((ArrayList) this.o).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof PlaceholderAweme) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof PlaceholderAweme) || (placeholderAweme = (PlaceholderAweme) next) == null) {
            placeholderAweme = new PlaceholderAweme();
        }
        this.k = placeholderAweme;
        ?? r12 = 1;
        if (z && awemes.isEmpty()) {
            F0(PlaceholderAweme.StatusType.EMPTY);
            Activity activityLJ = C2274291DtI.LJ(this);
            if (!(activityLJ instanceof FragmentActivity)) {
                activityLJ = null;
            }
            IMemoriesService iMemoriesServiceMemoriesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService();
            if ((!u0().getHasAweme() || u0().getForceVerifyAuthorizationInner()) && !iMemoriesServiceMemoriesService.localMemoryHelper().checkLocalMemoryPermission(activityLJ)) {
                Activity activityLJ2 = C2274291DtI.LJ(this);
                if ((activityLJ2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ2) != null) {
                    Mob mob = u0().getMob();
                    if (mob == null || (enterFrom = mob.getEnterFrom()) == null) {
                        enterFrom = "local_start_play";
                    }
                    s0(new ALambdaS913S0100000_29(this, 406), fragmentActivity, enterFrom, new ALambdaS860S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
                    return;
                }
                return;
            }
            return;
        }
        if (PastMemoryThemeVideo.LIZ() && !IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().isMemoryTypeAdded(MemoryType.LOCAL)) {
            this.c.setValue(0);
        }
        if (z || t0().getPacks().isEmpty()) {
            this.b.setValue(new Pair<>(0, Boolean.TRUE));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[onAwemeDataAdded][data] initData awemeList:");
        sb3.append(((ArrayList) this.o).size());
        sb3.append(" awemePackMap:");
        sb3.append(this.n.size());
        sb3.append(" composer.packs:");
        sb3.append(t0().getPacks().size());
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb3));
        if (awemes.size() == 1 && (CollectionsKt___CollectionsKt.first(awemes) instanceof PlaceholderAweme)) {
            z2 = false;
        } else {
            z2 = true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[onAwemeDataAdded][data] deletePlaceHolder:");
        sb4.append(z2);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb4));
        if (z2) {
            Iterator it2 = ((ArrayList) this.o).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (next2 instanceof PlaceholderAweme) {
                    if (next2 != null) {
                        ((ArrayList) this.o).remove(next2);
                    }
                }
            }
            HashMap<String, List<PackComposer>> map = this.n;
            String aid = this.k.getAid();
            if (aid == null) {
                aid = "";
            }
            map.remove(aid);
            Iterator<T> it3 = t0().getPacks().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (CommonUtilsKt.LIZJ((PackComposer) next3)) {
                    if (next3 != null) {
                        t0().getPacks().remove(next3);
                    }
                }
            }
            z0();
        }
        C1387700m6f.LIZIZ("MemoriesDataComponent", "[onAwemeDataAdded][data] before addData awemeList:" + ((ArrayList) this.o).size() + " awemePackMap:" + this.n.size() + " composer.packs:" + t0().getPacks().size());
        ((ArrayList) this.o).addAll(awemes);
        ArrayList arrayList = new ArrayList();
        Iterator it4 = awemes.iterator();
        while (it4.hasNext()) {
            final Aweme aweme = (Aweme) it4.next();
            ArrayList arrayList2 = new ArrayList();
            if (aweme instanceof LocalThemeVideoMemoryAweme) {
                LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme;
                String aid2 = localThemeVideoMemoryAweme.getAid();
                if (aid2 == null) {
                    aid2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                InfiniComposer infiniComposerQueryVideoComposer = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, r12, null).memoriesService().themeVideoService().queryVideoComposer(localThemeVideoMemoryAweme.getServerInfo());
                if (infiniComposerQueryVideoComposer != null) {
                    PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) infiniComposerQueryVideoComposer.getPacks());
                    if (packComposer != 0) {
                        packComposer.setMemory(r12);
                        if (packComposer.getUuid() == null) {
                            packComposer.setUuid(UUID.randomUUID().toString());
                        }
                    }
                    arrayList2.addAll(infiniComposerQueryVideoComposer.getPacks());
                    ((InterfaceC1374890lm0) this.f.getValue(this, s[r12])).u41(aid2, infiniComposerQueryVideoComposer, localThemeVideoMemoryAweme);
                }
            } else if (aweme instanceof LocalVideoMemoryAweme) {
                PackComposer packComposer2 = new PackComposer();
                packComposer2.setType(InfiniPackMode.SINGLE_VIDEO);
                packComposer2.clip(new ALambdaS902S0100000_18(aweme, 62));
                arrayList2.add(packComposer2);
            } else if (aweme instanceof LocalImagesMemoryAweme) {
                PackComposer packComposer3 = new PackComposer();
                packComposer3.setType(InfiniPackMode.SINGLE_IMAGE);
                packComposer3.clip(new ALambdaS896S0100000_12(aweme, 539));
                arrayList2.add(packComposer3);
            } else if (aweme instanceof PlaceholderAweme) {
                arrayList2.add(CommonUtilsKt.LIZIZ());
            } else if (aweme.getAwemeType() == 68) {
                List<ImageUrlStruct> list = aweme.images;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it5 = list.iterator();
                    while (it5.hasNext()) {
                        it5.next();
                        PackComposer packComposer4 = new PackComposer();
                        packComposer4.setType(InfiniPackMode.SINGLE_IMAGE);
                        packComposer4.clip(AFLambdaS375S0000000_18.get$arr$(24));
                        arrayList2.add(packComposer4);
                        arrayList3.add(packComposer4);
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesDataComponent$toPackComposer$5(list, this, arrayList3, null), 2, null);
                } else {
                    arrayList2 = new ArrayList();
                }
            } else if (aweme.getVideo() != null) {
                Video video = aweme.getVideo();
                if (video != null) {
                    playAddrH264 = video.getPlayAddrH264();
                } else {
                    playAddrH264 = null;
                }
                Intrinsics.checkNotNull(playAddrH264);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(DigestUtils.md5Hex(playAddrH264.toString()));
                sb5.append(".mp4");
                String strRelease = StringBuilderCache.release(sb5);
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(playAddrH264.getUri());
                absDownloadTaskWith.name(strRelease);
                absDownloadTaskWith.needCommonParams(r12);
                IExternalService.Companion companion = IExternalService.Companion;
                absDownloadTaskWith.savePath(IExternalService.Companion.getOrDefault$default(companion, null, r12, null).configService().cacheConfig().cacheDir());
                absDownloadTaskWith.retryCount(3);
                absDownloadTaskWith.autoRemoveListener(r12);
                absDownloadTaskWith.autoDeleteAfterFailed(r12);
                ShareVideoDownloader shareVideoDownloader = new ShareVideoDownloader();
                C1386670m50 videoDownloadResultInfo = shareVideoDownloader.LIZIZ(IExternalService.Companion.getOrDefault$default(companion, null, r12, null).configService().cacheConfig().cacheDir(), strRelease, playAddrH264, aweme).blockingFirst();
                final PackComposer packComposer5 = new PackComposer();
                packComposer5.setType(InfiniPackMode.SINGLE_VIDEO);
                packComposer5.clip(new ALambdaS491S0200000_18(videoDownloadResultInfo, aweme, 15));
                VEFileDownloadListener vEFileDownloadListener = new VEFileDownloadListener() { // from class: com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent$toPackComposer$listener$1
                    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                    public final void onConnected(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                    public final void onFinished(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                    public final void onOpenResult(String str, boolean z3) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                    public final void onProgress(String str, float f) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
                    public final void onError(String str, int i, int i2, String str2) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[toPackComposer][data] url:");
                        sb6.append(str);
                        sb6.append(" errorCode=");
                        sb6.append(i);
                        sb6.append(" msg:");
                        sb6.append(str2);
                        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb6));
                        packComposer5.getClips().clear();
                        packComposer5.clip(new ALambdaS893S0100000_9(aweme, 226));
                    }
                };
                Intrinsics.checkNotNull(videoDownloadResultInfo);
                Intrinsics.checkNotNullParameter(videoDownloadResultInfo, "videoDownloadResultInfo");
                IStoryService iStoryService = (IStoryService) shareVideoDownloader.LIZ.getValue();
                String str = videoDownloadResultInfo.LIZLLL;
                if (str == null) {
                    str = "";
                }
                iStoryService.addVEFileDownloadListener(str, vEFileDownloadListener);
                this.p.put(shareVideoDownloader, new Pair<>(videoDownloadResultInfo, vEFileDownloadListener));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("build video composer path:");
                sb6.append(videoDownloadResultInfo);
                C1387700m6f.LJII("MemoriesDataComponent", StringBuilderCache.release(sb6));
                arrayList2.add(packComposer5);
            }
            HashMap<String, List<PackComposer>> map2 = this.n;
            String aid3 = aweme.getAid();
            if (aid3 == null) {
                aid3 = "";
            }
            map2.put(aid3, arrayList2);
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            r12 = 1;
        }
        t0().getPacks().addAll(arrayList);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("[onAwemeDataAdded][data] after addData awemeList:");
        sb7.append(((ArrayList) this.o).size());
        sb7.append(" awemePackMap:");
        sb7.append(this.n.size());
        sb7.append(" composer.packs:");
        sb7.append(t0().getPacks().size());
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb7));
        I0();
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> pair, int i, IThumbnailFling.FlingStatus flingStatus) {
        C1383300lzZ.LIZ(pair, flingStatus);
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i, int i2, Pair curAwemePos) {
        String uuid;
        InfiniPackData data;
        ShareLocalData shareLocalData;
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        Aweme awemeSG0 = sG0(((Number) curAwemePos.getFirst()).intValue());
        if (awemeSG0 instanceof LocalThemeVideoMemoryAweme) {
            ((InterfaceC1374890lm0) this.f.getValue(this, s[1])).af1();
        }
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(x0().Ae().LJJIJLIJ(), i2);
        if (awemeSG0 != null && (shareLocalData = awemeSG0.getShareLocalData()) != null) {
            shareLocalData.setDailyPhotosSharePos(((Number) curAwemePos.getSecond()).intValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCurPosChanged][data] pack:");
        String aid = null;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null) {
            uuid = data.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(" curAweme:");
        if (awemeSG0 != null) {
            aid = awemeSG0.getAid();
        }
        sb.append(aid);
        sb.append(" curAwemePos:");
        sb.append(curAwemePos);
        sb.append(" curMementoPos:");
        sb.append(i2);
        C1387700m6f.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
        D0(awemeSG0, interfaceC741680SwN);
    }

    public final void s0(Function1 function1, FragmentActivity fragmentActivity, String str, Function0 function0) {
        IExternalService.Companion companion = IExternalService.Companion;
        if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().dataService().isMemoryTypeAdded(MemoryType.LOCAL)) {
            function0.invoke();
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().localMemoryHelper().ensureLocalMemoryCanShow(fragmentActivity, str, u0(), new ALambdaS190S1200000_29(function1, (Function1<? super Boolean, Unit>) this, (MemoriesDataComponent) str, (String) 0));
            LaunchConfig launchConfigU0 = u0();
            MemoriesPlayerMob.LJJIIZI(u0());
            MemoriesPlayerMob.LJII(str, launchConfigU0);
        }
    }
}
