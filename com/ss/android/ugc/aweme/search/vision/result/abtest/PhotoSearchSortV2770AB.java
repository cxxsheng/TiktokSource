package com.ss.android.ugc.aweme.search.vision.result.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchHalfOptSettings;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("ecom_photo_search_filter_v3")
/* loaded from: classes20.dex */
public final class PhotoSearchSortV2770AB {
    public static final ArrayList<String> LIZ;
    public static final Lazy LIZIZ;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("video_to_mall_find_same_bubble");
        arrayList.add("video_to_mall_find_same_single");
        arrayList.add("video_to_mall_find_same_multi");
        arrayList.add("video_to_mall_find_same_loading");
        LIZ = arrayList;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(854));
    }

    public static boolean LIZ(String str, boolean z) {
        if (!z) {
            return false;
        }
        Set set = (Set) PhotoSearchHalfOptSettings.LIZIZ.getValue();
        if (set != null && !CollectionsKt___CollectionsKt.contains(set, str)) {
            return true;
        }
        if (((Number) LIZIZ.getValue()).intValue() != 1 || CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            return false;
        }
        return true;
    }
}
