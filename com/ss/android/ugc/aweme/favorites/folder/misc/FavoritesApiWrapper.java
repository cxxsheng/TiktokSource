package com.ss.android.ugc.aweme.favorites.folder.misc;

import X.C19252810Dr;
import X.C19252910Ds;
import X.C19253010Dt;
import X.C382470EsM;
import X.C970150bFC;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.exp.LongVideoHighLightIdsExp;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FavoritesApiWrapper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Observable<FavoritesFolderInfo.UrlStruct> LIZ() {
        Video video;
        UrlModel cover;
        List<String> urlList;
        String strLIZIZ;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null && (strLIZIZ = C382470EsM.LIZIZ(urlList)) != null) {
            Observable<FavoritesFolderInfo.UrlStruct> observableFlatMap = FavoritesFolderApi.LIZ(strLIZIZ).flatMap(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(168), 12));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            return observableFlatMap;
        }
        Observable<FavoritesFolderInfo.UrlStruct> observableError = Observable.error(new FavoritesFolderException(-1, "aweme cover url is null", null));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static Pair LIZLLL(List list) {
        Object next;
        String highlightItemId;
        if (!((Boolean) LongVideoHighLightIdsExp.LIZ.getValue()).booleanValue()) {
            return null;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : mutableList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Iterator<T> it = C19252910Ds.LIZ().LJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), obj)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ((Aweme) next);
            if (videoHighLightIdsLIZ != null) {
                mutableList.set(i, videoHighLightIdsLIZ.getParentAid());
                highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
            } else {
                highlightItemId = "0";
            }
            arrayList.add(highlightItemId);
            i = i2;
        }
        return new Pair(mutableList, arrayList);
    }

    @JvmStatic
    public static final Observable<C19252810Dr> LIZIZ(int i, int i2) {
        return FavoritesFolderApi.LIZJ(i2, i, Long.valueOf(C19252910Ds.LIZ().LJIIJJI), Long.valueOf(C19252910Ds.LIZ().LJIIL), (String) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LIZLLL), null, null, 96);
    }

    @JvmStatic
    public static final Observable LJI(boolean z, FavoritesFolderInfo folderInfo) {
        Object second;
        Object obj;
        long jLongValue;
        FavoritesFolderInfo favoritesFolderInfo;
        Intrinsics.checkNotNullParameter(folderInfo, "folderInfo");
        C19252910Ds.LIZ().LJII = folderInfo;
        if (folderInfo.isValid()) {
            List<String> list = C19252910Ds.LIZ().LIZLLL;
            Pair pairLIZLLL = LIZLLL(list);
            Long id = null;
            if (pairLIZLLL != null) {
                Object first = pairLIZLLL.getFirst();
                second = pairLIZLLL.getSecond();
                obj = first;
            } else {
                second = null;
                obj = list;
            }
            List<String> list2 = (List) obj;
            if (!z && (favoritesFolderInfo = C19252910Ds.LIZ().LJFF) != null) {
                id = favoritesFolderInfo.getId();
            }
            Long id2 = folderInfo.getId();
            if (id2 != null) {
                jLongValue = id2.longValue();
            } else {
                jLongValue = 0;
            }
            Observable<R> observableFlatMap = FavoritesFolderApi.LJI(list2, id, Long.valueOf(jLongValue), C19252910Ds.LIZ().LJIIJ, (List) second).flatMap(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(171), 12));
            Intrinsics.checkNotNull(observableFlatMap);
            return observableFlatMap;
        }
        Observable<R> observableFlatMap2 = LIZ().flatMap(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(folderInfo, 299), 12), new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(folderInfo, 300), 12), new Callable() { // from class: X.0BRe
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Observable.empty();
            }
        });
        Intrinsics.checkNotNull(observableFlatMap2);
        return observableFlatMap2;
    }

    @JvmStatic
    public static final void LJII(FavoritesFolderInfo favoritesFolderInfo, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        if (favoritesFolderInfo == null) {
            return;
        }
        FavoritesFolderApi.LJFF(FavoritesMaintainAction.MODIFY, null, favoritesFolderInfo.getId(), null, null, Boolean.valueOf(z), null, null, 218).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(function0, (Function0<Unit>) 301), 44), new AConsumerS125S0100000_38((Function1) new ALambdaS888S0100000_4(function02, (Function0<Unit>) 193), 44));
    }

    @JvmStatic
    public static final Observable<C970150bFC<FavoritesFolderInfo>> LJFF(FavoritesMaintainAction action, String str, String str2, Boolean bool, Long l) {
        Object second;
        Object obj;
        Intrinsics.checkNotNullParameter(action, "action");
        FavoritesApiWrapper$maintainFavorites$removeAction$1 favoritesApiWrapper$maintainFavorites$removeAction$1 = new Action() { // from class: com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper$maintainFavorites$removeAction$1
            @Override // io.reactivex.functions.Action
            public final void run() {
                Long id;
                if (C19252910Ds.LIZ().LJI != null) {
                    List<String> list = C19252910Ds.LIZ().LIZLLL;
                    FavoritesFolderInfo favoritesFolderInfo = C19252910Ds.LIZ().LJI;
                    if (favoritesFolderInfo != null) {
                        id = favoritesFolderInfo.getId();
                    } else {
                        id = null;
                    }
                    FavoritesFolderApi.LJI(list, id, null, false, null).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(170), 44), new AConsumerS125S0100000_38((Function1) AFLambdaS353S0000000_1.get$arr$(157), 44));
                }
            }
        };
        List listReversed = CollectionsKt___CollectionsKt.reversed(C19252910Ds.LIZ().LIZLLL);
        Pair pairLIZLLL = LIZLLL(listReversed);
        if (pairLIZLLL != null) {
            Object first = pairLIZLLL.getFirst();
            second = pairLIZLLL.getSecond();
            obj = first;
        } else {
            second = null;
            obj = listReversed;
        }
        Observable<C970150bFC<FavoritesFolderInfo>> observableDoOnComplete = FavoritesFolderApi.LJFF(action, str, l, str2, (List) obj, bool, null, (List) second, 64).flatMap(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(169), 12)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(action, 298), 44)).doOnComplete(favoritesApiWrapper$maintainFavorites$removeAction$1);
        Intrinsics.checkNotNullExpressionValue(observableDoOnComplete, "doOnComplete(...)");
        return observableDoOnComplete;
    }

    @JvmStatic
    public static final Observable<C19253010Dt> LJ(FavoritesMaintainAction action, String collectsName, String itemId, Boolean bool, Long l, int i, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(collectsName, "collectsName");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Observable<C19253010Dt> observableDoOnNext = FavoritesFolderApi.LJ(i, action, collectsName, l, itemId, z, bool).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(action, 297), 44));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
