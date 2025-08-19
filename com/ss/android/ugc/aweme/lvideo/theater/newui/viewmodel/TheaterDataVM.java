package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09HY;
import X.C2383509Fm;
import X.C2387509Ha;
import X.C2388309Hi;
import X.C939970aSW;
import X.InterfaceC2383809Fp;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterFilterLiveDataSettings;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterDynamicABExp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterSkinConfig;
import com.ss.android.ugc.aweme.lvideo.theater.newui.utils.TheaterRecommendFilterUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class TheaterDataVM extends C09HY<EntTheaterResp, EntRecommendFeedResp> {
    public EntTheaterResp k;
    public EntRecommendFeedResp l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<InterfaceC2383809Fp> f11160m = new ArrayList<>();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(739));

    @Override // X.C09HY
    public final List<Object> Yk1() {
        return this.f11160m;
    }

    @Override // X.C09HY
    public final String al1() {
        EntTheaterResp entTheaterResp = this.k;
        if (entTheaterResp != null) {
            return entTheaterResp.getPageTitle();
        }
        return null;
    }

    @Override // X.C09HY
    public final EntTheaterSkinConfig bl1() {
        EntTheaterResp entTheaterResp = this.k;
        if (entTheaterResp != null) {
            return entTheaterResp.getSkinConfig();
        }
        return null;
    }

    public final void gl1(Function0<Unit> function0) {
        EntRecommendFeedResp entRecommendFeedResp;
        Boolean hasMore;
        if (this.i.getValue() != LoadState.Refreshing) {
            LoadState value = this.i.getValue();
            LoadState loadState = LoadState.Loading;
            if (value != loadState && (entRecommendFeedResp = this.l) != null && (hasMore = entRecommendFeedResp.getHasMore()) != null && hasMore.booleanValue()) {
                this.i.setValue(loadState);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.j), null, new TheaterDataVM$loadMoreRecommend$1(this, function0, null), 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hl1(kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp>> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$1
            if (r0 == 0) goto L65
            r4 = r12
            com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L6b
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r0 = r2.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            r4.L$0 = r11
            r4.label = r1
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r2.<init>(r0, r1)
            r2.initCancellability()
            kotlinx.coroutines.CoroutineScope r5 = androidx.lifecycle.ViewModelKt.getViewModelScope(r11)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            X.09HZ r0 = r11.j
            kotlin.coroutines.CoroutineContext r6 = r1.plus(r0)
            r7 = 0
            com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$2$1 r8 = new com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$2$1
            r8.<init>(r11, r2, r7)
            r9 = 2
            r10 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            java.lang.Object r2 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L62
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L62:
            if (r2 != r3) goto L22
            return r3
        L65:
            com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$1
            r4.<init>(r11, r12)
            goto L12
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM.hl1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Boolean] */
    public static void fl1(EntTheaterResp entTheaterResp) {
        Object next;
        Object next2;
        ArrayList arrayList;
        List<EntItemStruct> itemList;
        if (entTheaterResp == null) {
            return;
        }
        Lazy lazy = TheaterFilterLiveDataSettings.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && !LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            List<EntTheaterBlockStruct> blockList = entTheaterResp.getBlockList();
            if (blockList != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : blockList) {
                    EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) obj;
                    Intrinsics.checkNotNullParameter(entTheaterBlockStruct, "<this>");
                    if (entTheaterBlockStruct instanceof EntTheaterBlockStruct) {
                        Integer blockType = entTheaterBlockStruct.getBlockType();
                        int value = EntEntityBlockType.BANNER.getValue();
                        if (blockType != null && blockType.intValue() == value && (itemList = entTheaterBlockStruct.getItemList()) != null && !itemList.isEmpty()) {
                            arrayList2.add(obj);
                        }
                    }
                }
                entTheaterResp.setBlockList(arrayList2);
            }
            List<EntTheaterBlockStruct> blockList2 = entTheaterResp.getBlockList();
            ArrayList arrayList3 = null;
            if (blockList2 != null) {
                Iterator<T> it = blockList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (C2388309Hi.LIZ((EntTheaterBlockStruct) next2)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                EntTheaterBlockStruct entTheaterBlockStruct2 = (EntTheaterBlockStruct) next2;
                if (entTheaterBlockStruct2 != null) {
                    List<EntItemStruct> itemList2 = entTheaterBlockStruct2.getItemList();
                    if (itemList2 != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : itemList2) {
                            EntItemStruct entItemStruct = (EntItemStruct) obj2;
                            if (!C2388309Hi.LIZLLL(entItemStruct) && !C2388309Hi.LJ(entItemStruct)) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    entTheaterBlockStruct2.setItemList(arrayList);
                }
            }
            List<EntTheaterBlockStruct> blockList3 = entTheaterResp.getBlockList();
            if (blockList3 != null) {
                Iterator<T> it2 = blockList3.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (C2388309Hi.LIZIZ((EntTheaterBlockStruct) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                EntTheaterBlockStruct entTheaterBlockStruct3 = (EntTheaterBlockStruct) next;
                if (entTheaterBlockStruct3 != null) {
                    List<EntItemStruct> itemList3 = entTheaterBlockStruct3.getItemList();
                    if (itemList3 != null) {
                        arrayList3 = new ArrayList();
                        for (Object obj3 : itemList3) {
                            Integer itemType = ((EntItemStruct) obj3).getItemType();
                            int value2 = EntBannerItemType.LIVE.getValue();
                            if (itemType == null || itemType.intValue() != value2) {
                                arrayList3.add(obj3);
                            }
                        }
                    }
                    entTheaterBlockStruct3.setItemList(arrayList3);
                }
            }
        }
    }

    @Override // X.C09HY
    public final void cl1(Function0 function0, Function0 afterRefresh, boolean z) {
        Intrinsics.checkNotNullParameter(afterRefresh, "afterRefresh");
        if (!LvTheaterDynamicABExp.LIZ()) {
            PageState value = this.h.getValue();
            PageState pageState = PageState.Loading;
            if (value != pageState) {
                PageState value2 = this.h.getValue();
                PageState pageState2 = PageState.Refresh;
                if (value2 != pageState2) {
                    if (!z) {
                        pageState = pageState2;
                    }
                    if (this.h.getValue() == pageState) {
                        return;
                    }
                    this.h.setValue(pageState);
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.j), null, new TheaterDataVM$refreshPage$1(this, afterRefresh, function0, null), 2, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public final void el1(boolean z, Object obj, boolean z2, Function0<Unit> function0) {
        ?? EmptyList;
        LoadState loadState;
        C2383509Fm c2383509Fm;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        List<EntFeedItemInfo> list;
        LogPbBean logPB;
        EntRecommendFeedResp entRecommendFeedResp = this.l;
        String title = null;
        if (entRecommendFeedResp != null && (list = entRecommendFeedResp.getList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((EntFeedItemInfo) obj2).getType() != EntFeedItemType.UNKNOWN) {
                    arrayList.add(obj2);
                }
            }
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                EntFeedItemInfo entFeedItemInfo = (EntFeedItemInfo) it.next();
                entFeedItemInfo.setAweme(AwemeService.LJIJI().LLIIIZ(entFeedItemInfo.getAweme()));
                EntRecommendFeedResp entRecommendFeedResp2 = this.l;
                if (entRecommendFeedResp2 != null) {
                    logPB = entRecommendFeedResp2.getLogPB();
                } else {
                    logPB = null;
                }
                EmptyList.add(entFeedItemInfo.convertTo(logPB));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (z && (!EmptyList.isEmpty())) {
            ArrayList<InterfaceC2383809Fp> arrayList2 = this.f11160m;
            EntRecommendFeedResp entRecommendFeedResp3 = this.l;
            if (entRecommendFeedResp3 != null) {
                title = entRecommendFeedResp3.getTitle();
            }
            arrayList2.add(new C2387509Ha(title));
        }
        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
        if (TheaterRecommendLayoutStyleExperiment.LIZ().LIZJ()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : EmptyList) {
                InterfaceC2383809Fp interfaceC2383809Fp = (InterfaceC2383809Fp) obj3;
                if ((interfaceC2383809Fp instanceof C2383509Fm) && (c2383509Fm = (C2383509Fm) interfaceC2383809Fp) != null && (aweme = c2383509Fm.b) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null) {
                    TheaterRecommendFilterUtil theaterRecommendFilterUtil = (TheaterRecommendFilterUtil) this.n.getValue();
                    theaterRecommendFilterUtil.getClass();
                    if (!((List) theaterRecommendFilterUtil.LIZJ.getValue()).contains(str)) {
                        if (((List) theaterRecommendFilterUtil.LIZJ.getValue()).size() >= theaterRecommendFilterUtil.LIZ && (!((List) theaterRecommendFilterUtil.LIZIZ.getValue()).isEmpty())) {
                            ((List) theaterRecommendFilterUtil.LIZJ.getValue()).remove(((List) theaterRecommendFilterUtil.LIZIZ.getValue()).remove(0));
                        }
                        ((List) theaterRecommendFilterUtil.LIZIZ.getValue()).add(str);
                        ((List) theaterRecommendFilterUtil.LIZJ.getValue()).add(str);
                        arrayList3.add(obj3);
                    }
                }
            }
            this.f11160m.addAll(arrayList3);
        } else {
            this.f11160m.addAll(EmptyList);
        }
        MutableLiveData<LoadState> mutableLiveData = this.i;
        if (Result.m1872isFailureimpl(obj)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend api error: ");
            sb.append(Result.m1869exceptionOrNullimpl(obj));
            CrashlyticsWrapper.log(6, "BaseTheaterDataVM", StringBuilderCache.release(sb));
            loadState = LoadState.Error;
        } else if (EmptyList.isEmpty() && !z2) {
            CrashlyticsWrapper.log(6, "BaseTheaterDataVM", "recommend api empty");
            loadState = LoadState.Empty;
        } else {
            loadState = LoadState.Normal;
        }
        mutableLiveData.setValue(loadState);
        if (!Result.m1872isFailureimpl(obj)) {
            String str2 = "refrsh";
            if (this.e > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/aweme/v1/long/video/ent/theater", "/aweme/v1/long/video/ent/theater/feed"});
                if (!z) {
                    str2 = "load_more";
                }
                C939970aSW.LIZ(jCurrentTimeMillis, str2, listListOf, linkedHashMap);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.g;
                List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("/aweme/v1/long/video/ent/theater/feed");
                if (!z) {
                    str2 = "load_more";
                }
                C939970aSW.LIZ(jCurrentTimeMillis2, str2, listListOf2, linkedHashMap2);
            }
            this.e = 0L;
            this.f = 0L;
            this.g = 0L;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
