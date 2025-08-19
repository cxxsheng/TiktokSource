package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FilterData {
    public final Key LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterData)) {
            return false;
        }
        FilterData filterData = (FilterData) obj;
        return this.LIZ == filterData.LIZ && Intrinsics.areEqual(this.LIZIZ, filterData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, filterData.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterData(key=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", mobKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Key {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Key[] $VALUES;
        public static final Key MY_ALL_GROUP;
        public static final Key MY_OWNED_GROUP;
        public static final Key NONE;

        public static EnumEntries<Key> getEntries() {
            return $ENTRIES;
        }

        public static Key[] values() {
            return (Key[]) $VALUES.clone();
        }

        static {
            Key key = new Key("NONE", 0);
            NONE = key;
            Key key2 = new Key("MY_ALL_GROUP", 1);
            MY_ALL_GROUP = key2;
            Key key3 = new Key("MY_OWNED_GROUP", 2);
            MY_OWNED_GROUP = key3;
            Key[] keyArr = {key, key2, key3};
            $VALUES = keyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(keyArr);
        }

        public static Key valueOf(String str) {
            return (Key) Enum.valueOf(Key.class, str);
        }

        public Key(String str, int i) {
        }
    }

    public FilterData(Key key, String text, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = key;
        this.LIZIZ = text;
        this.LIZJ = str;
    }
}
