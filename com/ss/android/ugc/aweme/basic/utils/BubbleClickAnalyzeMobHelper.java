package com.ss.android.ugc.aweme.basic.utils;

import X.C1002310c54;
import X.C1004600c8l;
import X.C972830bJW;
import X.C978850bTE;
import X.C989900bl3;
import X.C993790brK;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BubbleClickAnalyzeMobHelper {
    public static final C972830bJW<BubbleClickAnalyzeMobHelper> LJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(108));
    public final NearbyPageType LIZ;
    public long LIZIZ;
    public int LIZJ;
    public NearbyBubbleStruct LIZLLL;

    public BubbleClickAnalyzeMobHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = -1L;
        this.LIZJ = -1;
    }

    public final void LIZ(int i) {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        String str;
        String extraFeedTrackParam;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3;
        String bubbleTypeCategory;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct4;
        String bubbleText;
        if (this.LIZIZ != -1 && this.LIZJ != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            NearbyBubbleStruct nearbyBubbleStruct = this.LIZLLL;
            if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct4 = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null && (bubbleText = nearbyGeneralBubbleStruct4.getBubbleText()) != null) {
                eventMapBuilderNewBuilder.appendParam("bubble_type", bubbleText);
            }
            NearbyBubbleStruct nearbyBubbleStruct2 = this.LIZLLL;
            if (nearbyBubbleStruct2 != null && (nearbyGeneralBubbleStruct3 = nearbyBubbleStruct2.nearbyGeneralBubbleStruct) != null && (bubbleTypeCategory = nearbyGeneralBubbleStruct3.getBubbleTypeCategory()) != null) {
                eventMapBuilderNewBuilder.appendParam("bubble_type_category", bubbleTypeCategory);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            NearbyBubbleStruct nearbyBubbleStruct3 = this.LIZLLL;
            if (nearbyBubbleStruct3 != null) {
                nearbyGeneralBubbleStruct = nearbyBubbleStruct3.nearbyGeneralBubbleStruct;
            } else {
                nearbyGeneralBubbleStruct = null;
            }
            C1004600c8l.LIZ(eventMapBuilderNewBuilder, nearbyGeneralBubbleStruct);
            eventMapBuilderNewBuilder.appendParam("type", this.LIZJ);
            eventMapBuilderNewBuilder.appendParam("page_type", this.LIZ);
            eventMapBuilderNewBuilder.appendParam("source", i);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("nearby_bubble_first_click_analyze", mapBuilder);
            C978850bTE c978850bTE = new C978850bTE(this.LIZ);
            HashMap map = new HashMap();
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.LIZ);
            if (c993790brKLJIIL != null) {
                str = c993790brKLJIIL.LJI;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            map.put("notice_category", str);
            NearbyBubbleStruct nearbyBubbleStruct4 = this.LIZLLL;
            if (nearbyBubbleStruct4 != null && (nearbyGeneralBubbleStruct2 = nearbyBubbleStruct4.nearbyGeneralBubbleStruct) != null) {
                extraFeedTrackParam = nearbyGeneralBubbleStruct2.getExtraFeedTrackParam();
            } else {
                extraFeedTrackParam = null;
            }
            c978850bTE.LIZ(2, "resource_entrance_click", extraFeedTrackParam, map);
        }
        this.LIZIZ = -1L;
        this.LIZJ = -1;
        this.LIZLLL = null;
    }
}
