package com.ss.android.ugc.aweme.partshow.helper;

import X.C0YVY;
import X.C0YVZ;
import X.C1170560gSR;
import X.C1690690tzM;
import X.InterfaceC873500Y8j;
import X.InterfaceC873680Y9b;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalViewHolderLynx;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPartShowPlayHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(384));

    @JvmStatic
    public static final boolean LIZ(Context context) {
        C0YVY c0yvyLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        if (C1170560gSR.LIZIZ(context) && (c0yvyLIZ = C0YVZ.LIZ(context)) != null && (mutableLiveData = c0yvyLIZ.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    public static ISimPlayer LIZIZ(Context context) {
        if (C1170560gSR.LIZIZ(context)) {
            return (ISimPlayer) LIZ.getValue();
        }
        C1690690tzM.LIZJ().getClass();
        return DPlayerFeedUtilsKt.LJI();
    }

    @JvmStatic
    public static final void LIZJ(SearchScrollStateManager searchScrollStateManager) {
        SearchMultiVideoAladdinCard searchMultiVideoAladdinCard;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ;
        SearchHorizontalViewHolderLynx searchHorizontalViewHolderLynx;
        if (searchScrollStateManager == null) {
            return;
        }
        IHittingArea iHittingArea = searchScrollStateManager.LJII;
        if (iHittingArea instanceof SearchHittingArea) {
            ((SearchHittingArea) iHittingArea).g = true;
        }
        searchScrollStateManager.LJIILL();
        ScrollStateObserver scrollStateObserverLJIIJ = searchScrollStateManager.LJIIJ();
        if (scrollStateObserverLJIIJ instanceof SearchMultiVideoScrollObserver) {
            InterfaceC873680Y9b interfaceC873680Y9b = ((SearchMultiVideoScrollObserver) scrollStateObserverLJIIJ).k;
            InterfaceC873500Y8j interfaceC873500Y8j = null;
            if ((interfaceC873680Y9b instanceof SearchHorizontalViewHolderLynx) && (searchHorizontalViewHolderLynx = (SearchHorizontalViewHolderLynx) interfaceC873680Y9b) != null) {
                interfaceC873500Y8j = searchHorizontalViewHolderLynx.i;
            }
            if ((interfaceC873500Y8j instanceof SearchMultiVideoAladdinCard) && (searchMultiVideoAladdinCard = (SearchMultiVideoAladdinCard) interfaceC873500Y8j) != null && (searchMultiVideoSubHolderLJIJ = searchMultiVideoAladdinCard.LJIJ()) != null && searchMultiVideoSubHolderLJIJ.f) {
                searchMultiVideoSubHolderLJIJ.LIZ().LJIILL();
            }
        }
    }
}
