package com.ss.android.ugc.aweme.search.smart.feature;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchSmartFeatureConfig {
    public final FeatureType LIZ;
    public final LinkedHashMap<String, List<String>> LIZIZ;

    public final LinkedHashMap<String, List<String>> getConfig() {
        return this.LIZIZ;
    }

    public final FeatureType getFeatureType() {
        return this.LIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeatureType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeatureType[] $VALUES;
        public static final FeatureType BIZS_AND_KEYS;
        public static final FeatureType KEYS;
        public static final FeatureType SINGLE;

        public static EnumEntries<FeatureType> getEntries() {
            return $ENTRIES;
        }

        public static FeatureType[] values() {
            return (FeatureType[]) $VALUES.clone();
        }

        static {
            FeatureType featureType = new FeatureType("SINGLE", 0);
            SINGLE = featureType;
            FeatureType featureType2 = new FeatureType("KEYS", 1);
            KEYS = featureType2;
            FeatureType featureType3 = new FeatureType("BIZS_AND_KEYS", 2);
            BIZS_AND_KEYS = featureType3;
            FeatureType[] featureTypeArr = {featureType, featureType2, featureType3};
            $VALUES = featureTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(featureTypeArr);
        }

        public static FeatureType valueOf(String str) {
            return (FeatureType) Enum.valueOf(FeatureType.class, str);
        }

        public FeatureType(String str, int i) {
        }
    }

    public SearchSmartFeatureConfig(FeatureType featureType) {
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        this.LIZ = featureType;
        this.LIZIZ = new LinkedHashMap<>();
    }

    public final SearchSmartFeatureConfig add(String businessName, List<String> keys) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(keys, "keys");
        List<String> arrayList = this.LIZIZ.get(businessName);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZIZ.put(businessName, arrayList);
        }
        arrayList.addAll(keys);
        return this;
    }
}
