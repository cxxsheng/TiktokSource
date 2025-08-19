package com.bytedance.android.shopping.mall.homepage.tools;

import X.C0N4M;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StorageItemDataProvider {
    public final Context LIZ;

    public static final class FrequencyRecordItem {

        @SerializedName("close_timestamp")
        public final List<Long> close_timestamp;

        @SerializedName("frequency_key_list")
        public final List<String> frequency_key_list;

        @SerializedName("plan_id")
        public final Long plan_id;

        @SerializedName("show_timestamp")
        public final List<Long> show_timestamp;

        public final FrequencyRecordItem copy(Long l, List<String> list, List<Long> list2, List<Long> list3) {
            return new FrequencyRecordItem(l, list, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrequencyRecordItem)) {
                return false;
            }
            FrequencyRecordItem frequencyRecordItem = (FrequencyRecordItem) obj;
            return Intrinsics.areEqual(this.plan_id, frequencyRecordItem.plan_id) && Intrinsics.areEqual(this.frequency_key_list, frequencyRecordItem.frequency_key_list) && Intrinsics.areEqual(this.show_timestamp, frequencyRecordItem.show_timestamp) && Intrinsics.areEqual(this.close_timestamp, frequencyRecordItem.close_timestamp);
        }

        public int hashCode() {
            Long l = this.plan_id;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            List<String> list = this.frequency_key_list;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Long> list2 = this.show_timestamp;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<Long> list3 = this.close_timestamp;
            return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FrequencyRecordItem(plan_id=");
            sb.append(this.plan_id);
            sb.append(", frequency_key_list=");
            sb.append(this.frequency_key_list);
            sb.append(", show_timestamp=");
            sb.append(this.show_timestamp);
            sb.append(", close_timestamp=");
            sb.append(this.close_timestamp);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<Long> getClose_timestamp() {
            return this.close_timestamp;
        }

        public final List<String> getFrequency_key_list() {
            return this.frequency_key_list;
        }

        public final Long getPlan_id() {
            return this.plan_id;
        }

        public final List<Long> getShow_timestamp() {
            return this.show_timestamp;
        }

        public FrequencyRecordItem() {
            this(0L, null, null, null);
        }

        public FrequencyRecordItem(Long l, List<String> list, List<Long> list2, List<Long> list3) {
            this.plan_id = l;
            this.frequency_key_list = list;
            this.show_timestamp = list2;
            this.close_timestamp = list3;
        }
    }

    public static final class StorageValue {

        @SerializedName("expired_time")
        public final Long expiredTime;

        @SerializedName("type")
        public final String type;

        @SerializedName("value")
        public final String value;

        public final StorageValue copy(String type, String value, Long l) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return new StorageValue(type, value, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StorageValue)) {
                return false;
            }
            StorageValue storageValue = (StorageValue) obj;
            return Intrinsics.areEqual(this.type, storageValue.type) && Intrinsics.areEqual(this.value, storageValue.value) && Intrinsics.areEqual(this.expiredTime, storageValue.expiredTime);
        }

        public int hashCode() {
            int iHashCode = ((this.type.hashCode() * 31) + this.value.hashCode()) * 31;
            Long l = this.expiredTime;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StorageValue(type=");
            sb.append(this.type);
            sb.append(", value=");
            sb.append(this.value);
            sb.append(", expiredTime=");
            sb.append(this.expiredTime);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Long getExpiredTime() {
            return this.expiredTime;
        }

        public final String getType() {
            return this.type;
        }

        public final String getValue() {
            return this.value;
        }

        public StorageValue(String type, String value, Long l) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            this.type = type;
            this.value = value;
            this.expiredTime = l;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XReadableType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XReadableType[] $VALUES;
        public static final XReadableType Null = new XReadableType("Null", 0);
        public static final XReadableType Boolean = new XReadableType("Boolean", 1);
        public static final XReadableType Number = new XReadableType("Number", 2);
        public static final XReadableType Int = new XReadableType("Int", 3);
        public static final XReadableType String = new XReadableType("String", 4);
        public static final XReadableType Map = new XReadableType("Map", 5);
        public static final XReadableType Array = new XReadableType("Array", 6);
        public static final XReadableType Long = new XReadableType("Long", 7);

        public static final /* synthetic */ XReadableType[] $values() {
            return new XReadableType[]{Null, Boolean, Number, Int, String, Map, Array, Long};
        }

        public static EnumEntries<XReadableType> getEntries() {
            return $ENTRIES;
        }

        public static XReadableType[] values() {
            return (XReadableType[]) $VALUES.clone();
        }

        static {
            XReadableType[] xReadableTypeArr$values = $values();
            $VALUES = xReadableTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(xReadableTypeArr$values);
        }

        public static XReadableType valueOf(String str) {
            return (XReadableType) Enum.valueOf(XReadableType.class, str);
        }

        public XReadableType(String str, int i) {
        }
    }

    public StorageItemDataProvider(Context context) {
        this.LIZ = context;
    }

    public final Map<String, Object> LIZ(List<String> list) {
        if (this.LIZ == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (list == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (list.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.LIZ, "xbridge-storage", 0);
            if (sharedPreferences == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            Gson gson = new Gson();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : list) {
                Object objLIZIZ = LIZIZ(sharedPreferences, str, gson);
                if (objLIZIZ != null) {
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put(str, objLIZIZ);
                }
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.sto59", "gsto2d", "java/lang/Exception", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public static Object LIZIZ(SharedPreferences sharedPreferences, String str, Gson gson) {
        if (str == null || !sharedPreferences.contains(str)) {
            return null;
        }
        String string = sharedPreferences.getString(str, "");
        if (string != null && string.length() == 0) {
            return null;
        }
        StorageValue storageValue = (StorageValue) GsonProtectorUtils.fromJson(gson, string, StorageValue.class);
        String value = storageValue.getValue();
        switch (C0N4M.LIZ[XReadableType.valueOf(storageValue.getType()).ordinal()]) {
            case 6:
                if (Intrinsics.areEqual(str, "popup_frequency_record")) {
                    break;
                }
                break;
        }
        return null;
    }
}
