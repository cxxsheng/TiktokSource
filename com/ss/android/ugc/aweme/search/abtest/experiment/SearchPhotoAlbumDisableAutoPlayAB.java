package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_photo_album_disable_autoplay")
/* loaded from: classes15.dex */
public final class SearchPhotoAlbumDisableAutoPlayAB {
    public static final SearchPhotoAlbumDisableAutoPlayAB LIZ = new SearchPhotoAlbumDisableAutoPlayAB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(434));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(435));

    public static boolean LIZ(Aweme aweme) {
        if (((Number) LIZJ.getValue()).intValue() != 2 || !C21629519e6.LJJJIL(aweme) || C21629519e6.LJJJLL(aweme) || aweme == null || aweme.isAd() || aweme.getMixInfo() != null) {
            return false;
        }
        return true;
    }

    public final boolean fromSearch(FeedParam feedParam, String str) {
        String previousPage;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
            String eventType = feedParam.getEventType();
            if (eventType != null) {
                str = eventType;
            }
        } else {
            previousPage = null;
        }
        if (!Intrinsics.areEqual(str, "general_search")) {
            if (((!Intrinsics.areEqual(str, "trending_page") && !Intrinsics.areEqual(str, "compilation_play")) || !Intrinsics.areEqual(previousPage, "general_search")) && !Intrinsics.areEqual(str, "search_experience")) {
                return false;
            }
            return true;
        }
        return true;
    }
}
