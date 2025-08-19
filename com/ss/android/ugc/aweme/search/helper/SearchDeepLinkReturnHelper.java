package com.ss.android.ugc.aweme.search.helper;

import X.C1272600j71;
import android.app.Activity;
import android.os.Process;
import com.ss.android.ugc.aweme.search.event.SearchResultDeepLinkReturnEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultActivityDeepLinkReturnMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchDeepLinkReturnHelper {
    public static final SearchDeepLinkReturnHelper INSTANCE = new SearchDeepLinkReturnHelper();

    public final void deepLinkReturnStart(boolean z, Integer num, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (z) {
            EventBusWrapper.postSticky(new SearchResultDeepLinkReturnEvent(num));
            C1272600j71.LIZ(activity);
        }
    }

    public final void mobSearchResultDeepLinkReturn(Integer num, Integer num2, String str, SearchResultDeepLinkReturnEvent searchResultDeepLinkReturnEvent) {
        if (searchResultDeepLinkReturnEvent != null) {
            Integer num3 = searchResultDeepLinkReturnEvent.LIZ;
            int iMyPid = Process.myPid();
            if (num3 == null || num3.intValue() != iMyPid) {
                return;
            }
        }
        SearchResultActivityDeepLinkReturnMobEvent searchResultActivityDeepLinkReturnMobEvent = new SearchResultActivityDeepLinkReturnMobEvent();
        searchResultActivityDeepLinkReturnMobEvent.appendCustomParams("previous_pid", String.valueOf(num));
        searchResultActivityDeepLinkReturnMobEvent.appendCustomParams("current_pid", String.valueOf(num2));
        searchResultActivityDeepLinkReturnMobEvent.appendCustomParams("period", str);
        searchResultActivityDeepLinkReturnMobEvent.post();
    }
}
