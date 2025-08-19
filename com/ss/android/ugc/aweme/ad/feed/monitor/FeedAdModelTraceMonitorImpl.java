package com.ss.android.ugc.aweme.ad.feed.monitor;

import X.C215293197g;
import X.InterfaceC938200aPf;
import com.ss.android.ugc.aweme.ad.feed.UnshowAdMobAB;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedAdModelTraceMonitorImpl implements IFeedAdModelTraceMonitor {
    public static volatile FeedAdModelTraceMonitorImpl LIZ;

    public static FeedAdModelTraceMonitorImpl LJ() {
        if (LIZ == null) {
            synchronized (FeedAdModelTraceMonitorImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedAdModelTraceMonitorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZIZ(FeedItemList feedItemList, int i) {
        if (!EnableFeedAdModelTraceMonitor.LIZ() || feedItemList == null) {
            return;
        }
        LIZLLL(i, feedItemList.getItems());
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZLLL(int i, List list) {
        if (!EnableFeedAdModelTraceMonitor.LIZ() || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LIZJ(i, (Aweme) it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZ(FeedItemList feedItemList, int i) {
        List<Aweme> items;
        if (EnableFeedAdModelTraceMonitor.LIZ() && feedItemList != null && (items = feedItemList.getItems()) != null) {
            for (Aweme aweme : items) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    awemeRawAdLIZIZ.feedListType = i;
                }
                LIZJ(1, aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZJ(int i, final Aweme aweme) {
        String creativeIdStr;
        if (!EnableFeedAdModelTraceMonitor.LIZ() || aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (aweme.isAd() && awemeRawAdLIZIZ != null) {
            awemeRawAdLIZIZ.traceMask |= 1 << i;
            C215293197g.LIZIZ.LJIJI().LJ();
            if (UnshowAdMobAB.LIZ().getEnableNewUnshowMob()) {
                UnShowAdMobHelper unShowAdMobHelper = UnShowAdMobHelper.LIZ;
                InterfaceC938200aPf interfaceC938200aPfLJIIJJI = UnShowAdMobHelper.LJIIJJI();
                if (interfaceC938200aPfLJIIJJI != null) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    interfaceC938200aPfLJIIJJI.LIZJ(i, creativeIdStr, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.monitor.FeedAdModelTraceMonitorImpl$recordMask$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                            JSONObject it = jSONObject;
                            Intrinsics.checkNotNullParameter(it, "it");
                            it.put("request_id", aweme.getRequestId());
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }
}
