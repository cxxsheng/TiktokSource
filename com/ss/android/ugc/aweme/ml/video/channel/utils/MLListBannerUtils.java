package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.AbstractC542220L8f;
import X.C1B4M;
import X.C1B4N;
import X.C1B4O;
import X.C21331418Td;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerCoverPreloadExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerValidType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.ugc.aweme.BannerCardCover;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.GofeedBizStruct;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class MLListBannerUtils {
    public static List<C1B4M> LIZJ;
    public static Job LIZLLL;
    public static final MLListBannerUtils LIZ = new MLListBannerUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(490));
    public static final CoroutineScope LJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    public static final CopyOnWriteArrayList<String> LJFF = new CopyOnWriteArrayList<>();

    public static List LIZLLL() {
        Object objCreateFailure;
        List<C1B4M> list;
        if (LIZJ == null) {
            RealTimeBannerUtils.LJFF();
            List<C1B4M> listEmptyList = null;
            String string = ((Keva) LIZIZ.getValue()).getString("keva_banner_list_data_key", null);
            if (string != null) {
                try {
                    objCreateFailure = JsonParseUtils.LIZIZ(string, C1B4M.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.mll", "lobanlid", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                list = (List) objCreateFailure;
            } else {
                list = null;
            }
            if (list != null) {
                MLChannelFirstBannerUtils.LIZIZ("read_banner_in_keva_with_data", "");
                listEmptyList = list;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LIZJ = listEmptyList;
        }
        return LIZJ;
    }

    public static void LIZIZ() {
        Integer numValueOf;
        ArrayList arrayList;
        List<? extends Aweme> listEmptyList;
        List<MediumVideoBannerStruct> list;
        List<MediumVideoBannerStruct> list2;
        int iLIZ;
        String str;
        String str2;
        Map mapLIZ = LIZ(LIZLLL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化可用Banner列表 ");
        Integer numValueOf2 = null;
        if (mapLIZ != null) {
            numValueOf = Integer.valueOf(mapLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (mapLIZ != null) {
            ArrayList arrayList2 = new ArrayList(mapLIZ.size());
            for (Map.Entry entry : mapLIZ.entrySet()) {
                Aweme aweme = new Aweme();
                aweme.setAwemeType(161);
                GofeedBizStruct gofeedBizStruct = new GofeedBizStruct();
                gofeedBizStruct.mediumBannerList = (List) entry.getValue();
                aweme.gofeedBizFields = gofeedBizStruct;
                ChanFeedVideoStruct chanFeedVideoStruct = new ChanFeedVideoStruct();
                chanFeedVideoStruct.type = (String) entry.getKey();
                chanFeedVideoStruct.source = "op_config";
                aweme.chanFeedVideo = chanFeedVideoStruct;
                arrayList2.add(aweme);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Aweme aweme2 = (Aweme) next;
                GofeedBizStruct gofeedBizStruct2 = aweme2.gofeedBizFields;
                if (gofeedBizStruct2 != null && (list2 = gofeedBizStruct2.mediumBannerList) != null && !list2.isEmpty() && (iLIZ = MLVideoBannerValidType.LIZ()) != 0) {
                    if (iLIZ != 1) {
                        if (iLIZ != 2) {
                            if (iLIZ == 3) {
                                arrayList3.add(next);
                            }
                        } else {
                            ChanFeedVideoStruct chanFeedVideoStruct2 = aweme2.chanFeedVideo;
                            if (chanFeedVideoStruct2 != null) {
                                str = chanFeedVideoStruct2.type;
                            } else {
                                str = null;
                            }
                            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                                arrayList3.add(next);
                            }
                        }
                    } else {
                        ChanFeedVideoStruct chanFeedVideoStruct3 = aweme2.chanFeedVideo;
                        if (chanFeedVideoStruct3 != null) {
                            str2 = chanFeedVideoStruct3.type;
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                            arrayList3.add(next);
                        }
                    }
                }
            }
            arrayList = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Aweme aweme3 = (Aweme) next2;
                LIZJ(aweme3);
                GofeedBizStruct gofeedBizStruct3 = aweme3.gofeedBizFields;
                if (gofeedBizStruct3 != null && (list = gofeedBizStruct3.mediumBannerList) != null && !list.isEmpty()) {
                    arrayList.add(next2);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MLListBannerUtils initBanners realTimeAwemes ");
        if (arrayList != null) {
            numValueOf2 = Integer.valueOf(arrayList.size());
        }
        sb2.append(numValueOf2);
        Logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb2));
        if (arrayList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = arrayList;
        }
        BannerComponent.d = listEmptyList;
        if (MLBannerCoverPreloadExp.LIZ()) {
            LJII(arrayList);
        }
    }

    public static List LJ(Aweme aweme) {
        List<MediumVideoBannerStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        GofeedBizStruct gofeedBizStruct = aweme.gofeedBizFields;
        if (gofeedBizStruct != null && (list = gofeedBizStruct.mediumBannerList) != null) {
            return CollectionsKt___CollectionsKt.take(list, MLVBannerListExp.LIZIZ().LJ());
        }
        return null;
    }

    public static UrlModel LJIIIZ(BannerCardCover bannerCardCover) {
        List<String> list = bannerCardCover.urlList;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                String str = (String) obj;
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                UrlModel urlModel = new UrlModel();
                List<String> list2 = bannerCardCover.urlList;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        String str2 = (String) obj2;
                        Intrinsics.checkNotNull(str2);
                        if (str2.length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                }
                urlModel.setUrlList(arrayList);
                urlModel.setWidth(Integer.valueOf(bannerCardCover.width));
                urlModel.setHeight(Integer.valueOf(bannerCardCover.height));
                return urlModel;
            }
        }
        return null;
    }

    public final void LJIIIIZZ(List<C1B4M> list) {
        Integer numValueOf;
        String jSONString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLListBannerUtils storeBannerListData ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
        Keva keva = (Keva) LIZIZ.getValue();
        if (list == null || (jSONString = FormatExtensionKtKt.toJSONString(list)) == null) {
            jSONString = "";
        }
        keva.storeString("keva_banner_list_data_key", jSONString);
        if (MLBannerCoverPreloadExp.LIZ() && list != null) {
            LJI(this, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    public static void LJII(List list) {
        Integer numValueOf;
        List<MediumVideoBannerStruct> listEmptyList;
        ?? arrayList;
        Object objFirstOrNull;
        List<String> list2;
        Object objFirstOrNull2;
        UrlModel urlModel;
        List<String> urlList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerCover 开始预加载 banner 封面 size:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (MLChannelFirstBannerUtils.LJIIL(aweme)) {
                    ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct != null && (urlModel = chanFeedVideoStruct.smallCardUrl) != null && (urlList = urlModel.getUrlList()) != null) {
                        objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                    } else {
                        objFirstOrNull2 = null;
                    }
                    arrayList = CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull2);
                } else {
                    GofeedBizStruct gofeedBizStruct = aweme.gofeedBizFields;
                    if (gofeedBizStruct == null || (listEmptyList = gofeedBizStruct.mediumBannerList) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List listTake = CollectionsKt___CollectionsKt.take(listEmptyList, 2);
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                    Iterator it2 = listTake.iterator();
                    while (it2.hasNext()) {
                        BannerCardCover bannerCardCover = ((MediumVideoBannerStruct) it2.next()).cover;
                        if (bannerCardCover != null && (list2 = bannerCardCover.urlList) != null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2);
                        } else {
                            objFirstOrNull = null;
                        }
                        arrayList.add(objFirstOrNull);
                    }
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, (Iterable) arrayList);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (str != null) {
                    LJFF(str, true);
                }
            }
        }
    }

    public static Map LIZ(List list) {
        BannerCardCover bannerCardCoverLIZ;
        BannerCardCover bannerCardCoverLIZ2;
        BannerCardCover bannerCardCoverLIZ3;
        UrlModel urlModelLIZIZ;
        UrlModel urlModelLIZ;
        if (list == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String strLIZ = ((C1B4M) obj).LIZ();
            Object arrayList = linkedHashMap.get(strLIZ);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strLIZ, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        if (mutableMap == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(mutableMap.size());
        for (Map.Entry entry : mutableMap.entrySet()) {
            Object key = entry.getKey();
            Iterable<C1B4M> iterable = (Iterable) entry.getValue();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (C1B4M c1b4m : iterable) {
                Intrinsics.checkNotNullParameter(c1b4m, "<this>");
                MediumVideoBannerStruct mediumVideoBannerStruct = new MediumVideoBannerStruct();
                mediumVideoBannerStruct.confId = c1b4m.LIZIZ();
                mediumVideoBannerStruct.spotKey = c1b4m.LJIIJ();
                mediumVideoBannerStruct.confSource = c1b4m.LIZJ();
                mediumVideoBannerStruct.startTime = c1b4m.LJIIJJI();
                mediumVideoBannerStruct.endTime = c1b4m.LJFF();
                mediumVideoBannerStruct.desc = c1b4m.LJ();
                mediumVideoBannerStruct.landingSchema = c1b4m.LJI();
                mediumVideoBannerStruct.showActivityTags = c1b4m.LJII();
                mediumVideoBannerStruct.showStrategy = c1b4m.LJIIIIZZ();
                UrlModel urlModelLIZLLL = c1b4m.LIZLLL();
                if (urlModelLIZLLL != null) {
                    bannerCardCoverLIZ = C1B4O.LIZ(urlModelLIZLLL);
                } else {
                    bannerCardCoverLIZ = null;
                }
                mediumVideoBannerStruct.cover = bannerCardCoverLIZ;
                C1B4N c1b4nLJIIIZ = c1b4m.LJIIIZ();
                if (c1b4nLJIIIZ != null && (urlModelLIZ = c1b4nLJIIIZ.LIZ()) != null) {
                    bannerCardCoverLIZ2 = C1B4O.LIZ(urlModelLIZ);
                } else {
                    bannerCardCoverLIZ2 = null;
                }
                mediumVideoBannerStruct.horizontalCover = bannerCardCoverLIZ2;
                C1B4N c1b4nLJIIIZ2 = c1b4m.LJIIIZ();
                if (c1b4nLJIIIZ2 != null && (urlModelLIZIZ = c1b4nLJIIIZ2.LIZIZ()) != null) {
                    bannerCardCoverLIZ3 = C1B4O.LIZ(urlModelLIZIZ);
                } else {
                    bannerCardCoverLIZ3 = null;
                }
                mediumVideoBannerStruct.verticalCover = bannerCardCoverLIZ3;
                arrayList3.add(mediumVideoBannerStruct);
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                RealTimeBannerUtils.LIZIZ((MediumVideoBannerStruct) it.next());
            }
            arrayList2.add(TuplesKt.to(key, arrayList3));
        }
        return MapsKt__MapsKt.toMap(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r24) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LJFF(String str, boolean z) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LJFF;
        if (copyOnWriteArrayList.contains(str)) {
            return;
        }
        String strLJIIL = C2PreloadConfigExp.LIZJ.LJIIL();
        copyOnWriteArrayList.add(str);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilderLoad.LJJJJI = strLJIIL;
        lightenImageRequestBuilderLoad.callerId("ml_video_channel_banner_preload");
        if (z) {
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.1AV9
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }
            });
        } else {
            lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0wxi
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                }
            });
        }
    }

    public static void LJI(MLListBannerUtils mLListBannerUtils, List list) {
        mLListBannerUtils.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        Job job = LIZLLL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LIZLLL = BuildersKt__Builders_commonKt.launch$default(LJ, null, null, new MLListBannerUtils$preloadCacheBannerDelay$1(-1L, list, null), 3, null);
    }
}
