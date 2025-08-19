package com.ss.android.ugc.aweme.bizmodule.common.detail;

import X.C975750bOE;
import X.C988060bi5;
import Y.ACallableS4S0101100_23;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyInnerCacheAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerMobUtils {
    public static long LIZ;
    public static boolean LIZIZ = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class InnerCacheCanUseReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InnerCacheCanUseReason[] $VALUES;
        public static final InnerCacheCanUseReason FAIL_CACHE_POOL_EMPTY;
        public static final InnerCacheCanUseReason FAIL_CACHE_POOL_EXPIRED;
        public static final InnerCacheCanUseReason FAIL_NOT_ENABLE_CACHE;
        public static final InnerCacheCanUseReason SUCCESS;
        public final String value;

        public static EnumEntries<InnerCacheCanUseReason> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static InnerCacheCanUseReason[] values() {
            return (InnerCacheCanUseReason[]) $VALUES.clone();
        }

        static {
            InnerCacheCanUseReason innerCacheCanUseReason = new InnerCacheCanUseReason("SUCCESS", 0, "cache_success");
            SUCCESS = innerCacheCanUseReason;
            InnerCacheCanUseReason innerCacheCanUseReason2 = new InnerCacheCanUseReason("FAIL_NOT_ENABLE_CACHE", 1, "not_enable_cache");
            FAIL_NOT_ENABLE_CACHE = innerCacheCanUseReason2;
            InnerCacheCanUseReason innerCacheCanUseReason3 = new InnerCacheCanUseReason("FAIL_CACHE_POOL_EMPTY", 2, "cache_pool_empty");
            FAIL_CACHE_POOL_EMPTY = innerCacheCanUseReason3;
            InnerCacheCanUseReason innerCacheCanUseReason4 = new InnerCacheCanUseReason("FAIL_CACHE_POOL_EXPIRED", 3, "cache_pool_expired");
            FAIL_CACHE_POOL_EXPIRED = innerCacheCanUseReason4;
            InnerCacheCanUseReason[] innerCacheCanUseReasonArr = {innerCacheCanUseReason, innerCacheCanUseReason2, innerCacheCanUseReason3, innerCacheCanUseReason4};
            $VALUES = innerCacheCanUseReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(innerCacheCanUseReasonArr);
        }

        public static InnerCacheCanUseReason valueOf(String str) {
            return (InnerCacheCanUseReason) Enum.valueOf(InnerCacheCanUseReason.class, str);
        }

        public InnerCacheCanUseReason(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZIZ(int i) {
        InnerCacheCanUseReason innerCacheCanUseReason;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        NearbyInnerCacheManager nearbyInnerCacheManager = NearbyInnerCacheManager.a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (!((Boolean) NearbyInnerCacheAB.LIZJ.getValue()).booleanValue()) {
            innerCacheCanUseReason = InnerCacheCanUseReason.FAIL_NOT_ENABLE_CACHE;
        } else if (NearbyInnerCacheManager.LIZLLL().size() == 0) {
            innerCacheCanUseReason = InnerCacheCanUseReason.FAIL_CACHE_POOL_EMPTY;
        } else if (!NearbyInnerCacheManager.LIZIZ(jElapsedRealtime2, (Aweme) NearbyInnerCacheManager.LIZLLL().get(0))) {
            innerCacheCanUseReason = InnerCacheCanUseReason.FAIL_CACHE_POOL_EXPIRED;
        } else {
            innerCacheCanUseReason = InnerCacheCanUseReason.SUCCESS;
        }
        Task.callInBackground(new ACallableS4S0101100_23(innerCacheCanUseReason, i, jElapsedRealtime, 0));
    }

    public static void LIZ(NearbyPageType pageType, Map map) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(map, "map");
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType);
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            String str = c988060bi5LIZ.LIZJ;
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                map.put("previous_enter_from", str);
            }
            String str2 = c988060bi5LIZ.LIZLLL;
            if (StringUtilKt.isNotNullOrEmpty(str2)) {
                map.put("previous_enter_method", str2);
            }
        }
    }
}
