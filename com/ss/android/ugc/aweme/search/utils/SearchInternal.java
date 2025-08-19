package com.ss.android.ugc.aweme.search.utils;

import X.AnonymousClass0136;
import X.C018T;
import X.C01AP;
import X.C1694890u68;
import X.C1699130uCy;
import X.C21416018kl;
import X.C223400mr;
import X.C223500ms;
import X.C860140Xhx;
import X.C862270XlO;
import X.C867720XuB;
import X.C879910YXa;
import X.C930390aD4;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.module.photoalbum2.GeneralSearchSoAlbumExp;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.egg.impl.service.CommerceEggServiceImpl;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNativeLayoutOptAB;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerStackedShadows;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutInflateOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderOtherOptimize;
import com.ss.android.ugc.aweme.discover.model.CompilationEntranceParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.mix.model.MixPageConfig;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMixSlidePerfOpt;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchInternal {
    public static final /* synthetic */ int LIZ = 0;

    public static Collection LIZIZ() {
        int i;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3207));
        if (C862270XlO.LIZ) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f80));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f7f));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f81));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f82));
        } else {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d30fd));
        }
        if (GeneralSearchVideoPlayerNative.LIZ() && ((Boolean) GeneralSearchVideoPlayerNativeLayoutOptAB.LIZ.getValue()).booleanValue()) {
            if (GeneralSearchVideoPlayerStackedShadows.LIZ()) {
                i = R.layout.__res_0x7f0d320e;
            } else {
                i = R.layout.__res_0x7f0d320d;
            }
        } else if (SearchUiQualityNativeCardExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d320c;
        } else {
            i = R.layout.__res_0x7f0d320b;
        }
        arrayList.add(Integer.valueOf(i));
        if (GeneralSearchVideoPlayerNative.LIZ() && ((Boolean) GeneralSearchVideoPlayerNativeLayoutOptAB.LIZ.getValue()).booleanValue()) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3209));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31af));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3586));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31d4));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3208));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31b1));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31b2));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31b0));
        }
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3211));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3110));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3111));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3113));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3168));
        if (!C223500ms.LIZ && !AnonymousClass0136.LIZ && !C223400mr.LIZ) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3105));
        } else {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f9b));
        }
        if (C018T.LIZ) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f83));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f7e));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f7d));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f85));
        } else {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11a4));
        }
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1180));
        CommentService.LIZ.getClass();
        arrayList.addAll(CommentServiceImpl.LLLL().LJJZZI());
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2fec));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3027));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d310c));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3106));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d312d));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d312c));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31c7));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d30dd));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3114));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3169));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11a7));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11a8));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11a9));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f3a));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3139));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d30e5));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d30dc));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2fec));
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d318e));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3190));
        } else {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d318d));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d318f));
        }
        if (C01AP.LIZ) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d31a1));
        }
        if (GeneralSearchSoAlbumExp.LIZ()) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3031));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3032));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3033));
        }
        if (SearchAlbumStyleAB.LIZ()) {
            if (SearchAlbumStyleAB.LIZLLL()) {
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d316f));
            } else {
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d3170));
            }
        }
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f79));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2f87));
        return arrayList;
    }

    public static boolean LJIIIIZZ(SearchResultParam searchResultParam) {
        String targetTabName;
        if (!Intrinsics.areEqual(searchResultParam.targetTab, "goods")) {
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam != null) {
                targetTabName = searchEnterParam.getTargetTabName();
            } else {
                targetTabName = null;
            }
            if (!Intrinsics.areEqual(targetTabName, "goods")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Deprecated(message = "For非组件化使用")
    public static Collection LIZ(boolean z) {
        int i;
        int i2;
        Integer[] numArr = new Integer[5];
        if (SearchMixVideoViewHolderOtherOptimize.LIZ()) {
            i = R.layout.__res_0x7f0d117b;
        } else {
            i = R.layout.__res_0x7f0d1178;
        }
        numArr[0] = Integer.valueOf(i);
        numArr[1] = Integer.valueOf(R.layout.__res_0x7f0d30fd);
        numArr[2] = Integer.valueOf(R.layout.__res_0x7f0d118c);
        if (SearchMixVideoCardLayoutInflateOptimize.LIZ()) {
            i2 = R.layout.__res_0x7f0d11a4;
        } else {
            i2 = R.layout.__res_0x7f0d117e;
        }
        numArr[3] = Integer.valueOf(i2);
        numArr[4] = Integer.valueOf(R.layout.__res_0x7f0d1180);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(numArr);
        if (C860140Xhx.LIZ()) {
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d3173));
        }
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d3172));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d1187));
        if (SearchMixSlidePerfOpt.xmlEnable) {
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d310c));
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d3113));
        }
        if (!z) {
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d3110));
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d3111));
        }
        if (SearchAlbumStyleAB.LIZ()) {
            if (SearchAlbumStyleAB.LIZLLL()) {
                listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d316f));
            } else {
                listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d3170));
            }
        }
        CommentService.LIZ.getClass();
        return CollectionsKt___CollectionsKt.plus((Collection) listMutableListOf, (Iterable) CommentServiceImpl.LLLL().LJJZZI());
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (android.text.TextUtils.equals(r1, "general") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00da, code lost:
    
        if (LJIIIIZZ(r7) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e1, code lost:
    
        if (LJIIIIZZ(r7) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam r7) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.utils.SearchInternal.LJIIIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam):void");
    }

    public static void LIZLLL(Context context, EasterEggPageParams pageParams) {
        ICommerceEggService iCommerceEggServiceLJIIIZ;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        if (context != null && pageParams.getEasterEggInfo() != null && (iCommerceEggServiceLJIIIZ = CommerceEggServiceImpl.LJIIIZ()) != null) {
            iCommerceEggServiceLJIIIZ.LJII();
            C21416018kl.LIZ.LIZJ(pageParams.getEasterEggInfo());
            iCommerceEggServiceLJIIIZ.LIZLLL(context, pageParams, -1);
        }
    }

    public static void LJ(FragmentActivity fragmentActivity, EasterEggPageParams easterEggPageParams) {
        ICommerceEggService iCommerceEggServiceLJIIIZ;
        Intrinsics.checkNotNullParameter(easterEggPageParams, "easterEggPageParams");
        if (fragmentActivity != null && easterEggPageParams.getEasterEggInfo() != null && (iCommerceEggServiceLJIIIZ = CommerceEggServiceImpl.LJIIIZ()) != null) {
            iCommerceEggServiceLJIIIZ.LJII();
            C21416018kl.LIZ.LIZJ(easterEggPageParams.getEasterEggInfo());
            iCommerceEggServiceLJIIIZ.LIZLLL(fragmentActivity, easterEggPageParams, -1);
        }
    }

    public static void LJII(Context context, AwemeRawAd rawAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawAd, "rawAd");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", rawAd.getClickTrackUrlList(), rawAd.getCreativeId(), rawAd.getLogExtra());
    }

    public static Bundle LIZJ(Context context, HotSpotParam param, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        return HotSpotFeedService.LIZ().intent(context, param, str).getExtras();
    }

    public static void LJFF(Context context, HotSpotParam param, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        C879910YXa.a.LIZLLL("unknown");
        HotSpotFeedService.LIZ().launchHotSpot(context, param, str, false, null, false);
    }

    public static void LJI(Context context, CompilationEntranceParam param, List list, boolean z) {
        long jLJFF;
        MixStatisStruct mixStatisStruct;
        String aid;
        Intrinsics.checkNotNullParameter(param, "param");
        if (context == null) {
            return;
        }
        MixVideoParam mixVideoParam = new MixVideoParam();
        mixVideoParam.setMixInfo(param.LJI());
        mixVideoParam.flowStartPositionInGeneralSearch = param.LJFF();
        Aweme awemeLIZIZ = param.LIZIZ();
        if (awemeLIZIZ != null) {
            jLJFF = C1694890u68.LJFF(awemeLIZIZ);
        } else {
            MixStruct mixStructLJI = param.LJI();
            if (mixStructLJI != null && (mixStatisStruct = mixStructLJI.statis) != null) {
                jLJFF = mixStatisStruct.currentEpisode;
            } else {
                jLJFF = 1;
            }
        }
        mixVideoParam.enterEpisode = jLJFF;
        Aweme awemeLIZIZ2 = param.LIZIZ();
        String str = null;
        if (awemeLIZIZ2 != null) {
            aid = awemeLIZIZ2.getAid();
        } else {
            aid = null;
        }
        mixVideoParam.setAid(aid);
        mixVideoParam.setPreviousPage(param.LJ());
        String strLJIIJ = param.LJIIJ();
        if (strLJIIJ == null) {
            MixStruct mixStructLJI2 = param.LJI();
            if (mixStructLJI2 != null) {
                str = mixStructLJI2.mixId;
            }
        } else {
            str = strLJIIJ;
        }
        mixVideoParam.setSearchResultId(str);
        mixVideoParam.setSearchId(param.LJIIIIZZ());
        mixVideoParam.setSearchKeyword(param.LJIIIZ());
        mixVideoParam.setShowDialogMixList(Intrinsics.areEqual("opened", param.LJII()));
        mixVideoParam.setReportPlayTimeInDetail(param.LJIILIIL());
        mixVideoParam.setAdapterHashCode(param.LIZ());
        mixVideoParam.setWatchedMonitor(param.LJIIL());
        Bundle bundle = new Bundle();
        VideoViewLocation videoViewLocationLJIIJJI = param.LJIIJJI();
        if (videoViewLocationLJIIJJI != null) {
            C867720XuB.LIZ(videoViewLocationLJIIJJI, bundle);
        }
        bundle.putInt("page_type", 9);
        bundle.putString("column_type", param.LIZJ());
        mixVideoParam.extra = bundle;
        mixVideoParam.setPhotoPosition(param.LIZLLL());
        mixVideoParam.compensateVideoPlayEvent = z;
        C1699130uCy.LIZ.LIZJ(context, mixVideoParam, param.LIZIZ(), list, new MixPageConfig(new ALambdaS905S0100000_21(param, 208), false, 0, 6, null));
        C879910YXa.a.LIZLLL("unknown");
    }
}
