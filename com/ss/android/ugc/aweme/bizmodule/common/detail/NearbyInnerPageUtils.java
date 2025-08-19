package com.ss.android.ugc.aweme.bizmodule.common.detail;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public final class NearbyInnerPageUtils {
    public static Aweme LIZ;
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static boolean LJ;
    public static long LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NearbyInnerRequestSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NearbyInnerRequestSource[] $VALUES;
        public static final NearbyInnerRequestSource AD;
        public static final NearbyInnerRequestSource GUESS_LIKE;
        public static final NearbyInnerRequestSource MALL;
        public static final NearbyInnerRequestSource NEARBY;
        public final int value;

        public static EnumEntries<NearbyInnerRequestSource> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static NearbyInnerRequestSource[] values() {
            return (NearbyInnerRequestSource[]) $VALUES.clone();
        }

        static {
            NearbyInnerRequestSource nearbyInnerRequestSource = new NearbyInnerRequestSource("NEARBY", 0, 1);
            NEARBY = nearbyInnerRequestSource;
            NearbyInnerRequestSource nearbyInnerRequestSource2 = new NearbyInnerRequestSource("MALL", 1, 2);
            MALL = nearbyInnerRequestSource2;
            NearbyInnerRequestSource nearbyInnerRequestSource3 = new NearbyInnerRequestSource("AD", 2, 3);
            AD = nearbyInnerRequestSource3;
            NearbyInnerRequestSource nearbyInnerRequestSource4 = new NearbyInnerRequestSource("GUESS_LIKE", 3, 4);
            GUESS_LIKE = nearbyInnerRequestSource4;
            NearbyInnerRequestSource[] nearbyInnerRequestSourceArr = {nearbyInnerRequestSource, nearbyInnerRequestSource2, nearbyInnerRequestSource3, nearbyInnerRequestSource4};
            $VALUES = nearbyInnerRequestSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(nearbyInnerRequestSourceArr);
        }

        public static NearbyInnerRequestSource valueOf(String str) {
            return (NearbyInnerRequestSource) Enum.valueOf(NearbyInnerRequestSource.class, str);
        }

        public NearbyInnerRequestSource(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
