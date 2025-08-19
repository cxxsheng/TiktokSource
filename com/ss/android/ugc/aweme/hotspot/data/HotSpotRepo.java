package com.ss.android.ugc.aweme.hotspot.data;

import X.AbstractC1320420kM9;
import X.C1320120kLf;
import X.C1320410kM8;
import X.C1320430kMA;
import X.C1320480kMF;
import X.C1320520kMJ;
import X.C1321460kNp;
import X.C1339310kqc;
import X.C776000UPj;
import Y.AFunctionS461S0100000_28;
import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.discover.model.SearchTimeLineResponse;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType;
import com.ss.android.ugc.aweme.hotspot.api.HotSearchApi;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotRepo {
    public final HotSpotsFetcher LIZ = new HotSpotsFetcher(2);
    public final HotSpotsFetcher LIZIZ = new HotSpotsFetcher(3);
    public final HotSpotsFetcher LIZJ = new HotSpotsFetcher(5);
    public final C1320430kMA LIZLLL = new AbstractC1320420kM9<C776000UPj, SearchTimeLineResponse>() { // from class: X.0kMA
    };

    public static Single LJII(Observable observable) {
        Single singleSubscribeOn = Single.fromObservable(observable).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public final Single<HotSearchListResponse> LIZ(C1320120kLf param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Observable<R> map = this.LIZIZ.LIZ(param).map(new AFunctionS461S0100000_28(new ALambdaS501S0200000_28(this, param, 31), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return LJII(map);
    }

    public final Single<SearchTimeLineResponse> LIZJ(C776000UPj param) {
        Intrinsics.checkNotNullParameter(param, "param");
        getClass();
        HotSearchApi.LIZ.getClass();
        Observable<R> map = C1320410kM8.LIZIZ.getSearchTimeLineList(param.LIZ, param.LIZIZ, param.LIZJ).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(65), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return LJII(map);
    }

    public final Single<HotSearchListResponse> LIZLLL(C1320120kLf param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Observable<R> map = this.LIZJ.LIZ(param).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(66), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return LJII(map);
    }

    public static void LJ(Aweme aweme) {
        boolean z;
        Integer type;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 10000) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            aweme.setRelationLabel(null);
        }
        if (ArraysKt___ArraysKt.contains(new MusicAnchorType[]{MusicAnchorType.QISHUI_MUSIC, MusicAnchorType.QISHUI_MUSIC_V2, MusicAnchorType.MUSIC_PROMOTION}, C1339310kqc.LIZJ(aweme))) {
            aweme.relatedMusicAnchor = null;
        }
    }

    public static void LJI(HotSpotAwemes response, C1320480kMF request) {
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        C1320520kMJ c1320520kMJ = request.LIZIZ;
        if (c1320520kMJ.LIZ == 0) {
            HotSpotRequestType hotSpotRequestType = c1320520kMJ.LIZIZ;
            Intrinsics.checkNotNullParameter(hotSpotRequestType, "<this>");
            if (hotSpotRequestType == HotSpotRequestType.NORMAL_VIDEO_LIST) {
                List<Aweme> list = C1321460kNp.LIZJ;
                C1321460kNp.LIZJ = null;
                if (list != null && !list.isEmpty() && (awemeList = response.getAwemeList()) != null) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) awemeList);
                    mutableList.addAll(0, list);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mutableList) {
                        if (hashSet.add(((Aweme) obj).getAid())) {
                            arrayList.add(obj);
                        }
                    }
                    response.setAwemeList(arrayList);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes r11, X.C1320480kMF r12) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo.LJFF(com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes, X.0kMF):void");
    }

    public final Single<HotSearchListResponse> LIZIZ(String hotword, String str, String visibleId, String cityCode, HotSpotBoardTabStruct hotSpotBoardTabStruct) {
        Intrinsics.checkNotNullParameter(hotword, "hotword");
        Intrinsics.checkNotNullParameter(visibleId, "visibleId");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        HotSpotsFetcher hotSpotsFetcher = this.LIZ;
        hotSpotsFetcher.getClass();
        hotSpotsFetcher.LIZIZ = visibleId;
        Observable<R> map = this.LIZ.LIZ(new C1320120kLf(hotword, cityCode, str, null, hotSpotBoardTabStruct, false, null, 0, 0, 1000)).map(new AFunctionS461S0100000_28(new ALambdaS909S0100000_25(hotSpotBoardTabStruct, 124), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return LJII(map);
    }
}
