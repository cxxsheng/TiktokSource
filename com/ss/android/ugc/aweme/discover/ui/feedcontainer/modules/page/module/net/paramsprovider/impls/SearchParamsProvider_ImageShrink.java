package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls;

import X.AbstractC1172060gUr;
import X.C10K4;
import X.C1172020gUn;
import X.C860140Xhx;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecShrinkCoverOpt;
import com.ss.android.ugc.aweme.helper.imagex.experiment.SearchImageShrinkExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AlignMultiColumnSubTypeExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchParamsProvider_ImageShrink extends AbstractC1172060gUr {
    public static final SearchParamsProvider_ImageShrink LIZIZ = new SearchParamsProvider_ImageShrink();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(280));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(279));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(254));

    @Override // X.InterfaceC1172110gUw
    public final String[] LIZJ() {
        return new String[]{"user_avatar_shrink", "user_avatar_shrink_double", "video_cover_shrink", "video_cover_shrink_double"};
    }

    @Override // X.InterfaceC1172110gUw
    public final String[] LIZLLL() {
        return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "homepage_search_result"};
    }

    @Override // X.InterfaceC1172110gUw
    public final Map LIZIZ(C1172020gUn env, Map dependParams) {
        int[] iArrLIZ;
        String strRelease;
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(dependParams, "dependParams");
        if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
            int iIntValue = ((Number) C2RecShrinkCoverOpt.LIZ.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    iArrLIZ = C10K4.LIZ(201);
                } else {
                    iArrLIZ = (int[]) LIZJ.getValue();
                }
            } else {
                iArrLIZ = (int[]) LIZLLL.getValue();
            }
            if (iArrLIZ != null && iArrLIZ.length >= 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append('_');
                sb.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("video_cover_shrink", strRelease));
        }
        if (Intrinsics.areEqual(env.LJIILLIIL, "life_service_video")) {
            HashMap map = new HashMap();
            int[] iArrLIZ2 = C10K4.LIZ(100);
            if (iArrLIZ2 != null && iArrLIZ2.length >= 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ2[0]);
                sb2.append('_');
                sb2.append(iArrLIZ2[1]);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (strRelease2 != null) {
                    map.put("user_avatar_shrink", strRelease2);
                }
            }
            int[] iArrLIZ3 = C10K4.LIZ(201);
            if (iArrLIZ3 != null && iArrLIZ3.length >= 2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(iArrLIZ3[0]);
                sb3.append('_');
                sb3.append(iArrLIZ3[1]);
                String strRelease3 = StringBuilderCache.release(sb3);
                if (strRelease3 != null) {
                    map.put("video_cover_shrink", strRelease3);
                }
            }
            if (!C860140Xhx.LIZ()) {
                return map;
            }
            map.put("is_quality_style", ProfileManager.VERSION);
            return map;
        }
        if (AlignMultiColumnSubTypeExperiment.LIZ()) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("user_avatar_shrink", SearchImageShrinkExperiment.LIZJ), TuplesKt.to("user_avatar_shrink_double", SearchImageShrinkExperiment.LJ), TuplesKt.to("video_cover_shrink", SearchImageShrinkExperiment.LIZLLL), TuplesKt.to("video_cover_shrink_double", SearchImageShrinkExperiment.LJFF));
        }
        if (MixMultiColumnExperiment.LIZ() != 0 && MixMultiColumnExperiment.LIZ() != 1) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("user_avatar_shrink", SearchImageShrinkExperiment.LJ), TuplesKt.to("video_cover_shrink", SearchImageShrinkExperiment.LJFF));
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("user_avatar_shrink", SearchImageShrinkExperiment.LIZJ), TuplesKt.to("video_cover_shrink", SearchImageShrinkExperiment.LIZLLL));
    }
}
