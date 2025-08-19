package com.ss.android.ugc.aweme.hotspot.component;

import X.C1121870fBu;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetHalfScreenGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetSnackbarGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.hotsearch.widget.HotspotGuideHelperV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HotSpotWidgetGuideComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HotSpotWidgetGuideComponent";
    }

    public static void LJJZ() {
        if (HotspotWidgetSnackbarGuideExperiment.LIZ()) {
            HotspotGuideHelperV2 hotspotGuideHelperV2 = HotspotGuideHelperV2.LIZ;
            HotspotGuideHelperV2.LJFF("hotspot_tab_image_snackbar");
        } else {
            if (((Number) HotspotWidgetHalfScreenGuideExperiment.LIZ.getValue()).intValue() != 1) {
                return;
            }
            HotspotGuideHelperV2 hotspotGuideHelperV22 = HotspotGuideHelperV2.LIZ;
            HotspotGuideHelperV2.LJFF("hotspot_tab_half_screen");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotWidgetGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1121870fBu.LIZ = true;
        HotspotGuideHelperV2 hotspotGuideHelperV2 = HotspotGuideHelperV2.LIZ;
        HotspotGuideHelperV2.LIZJ = HotspotGuideHelperV2.LJII();
        if (HotspotGuideHelperV2.LJIIIZ != null) {
            if (HotspotGuideHelperV2.LIZJ < r0.intValue()) {
                HotspotGuideHelperV2.LIZLLL = System.currentTimeMillis();
            }
        }
        LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        HotspotGuideHelperV2 hotspotGuideHelperV2 = HotspotGuideHelperV2.LIZ;
        if (HotspotGuideHelperV2.LJIIIZ != null) {
            if (HotspotGuideHelperV2.LIZJ < r0.intValue()) {
                HotspotGuideHelperV2.LJ = System.currentTimeMillis();
                Keva keva = HotspotGuideHelperV2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((HotspotGuideHelperV2.LJ - HotspotGuideHelperV2.LIZLLL) + HotspotGuideHelperV2.LIZJ);
                sb.append(',');
                sb.append(HotspotGuideHelperV2.LJ);
                keva.storeString("hotspot_channel_stay_time", StringBuilderCache.release(sb));
                HotspotGuideHelperV2.LIZJ = 0L;
                HotspotGuideHelperV2.LIZLLL = 0L;
                HotspotGuideHelperV2.LJ = 0L;
            }
        }
        C1121870fBu.LIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        super.onPageSelected(i);
        LJJZ();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
            HotspotGuideHelperV2 hotspotGuideHelperV2 = HotspotGuideHelperV2.LIZ;
            HotspotGuideHelperV2.LJIIIZ();
            Integer num = HotspotGuideHelperV2.LJII;
            if (num != null) {
                int iIntValue = num.intValue();
                HashSet<String> hashSet = HotspotGuideHelperV2.LJFF;
                if (hashSet.size() < iIntValue) {
                    hashSet.add(aid);
                    StringBuilder sb = HotspotGuideHelperV2.LJI;
                    if (sb.length() == 0) {
                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    } else {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(aid);
                    }
                    Keva keva = HotspotGuideHelperV2.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((Object) sb);
                    sb2.append('-');
                    sb2.append(System.currentTimeMillis());
                    keva.storeString("hotspot_channel_video_view", StringBuilderCache.release(sb2));
                }
            }
        }
    }
}
