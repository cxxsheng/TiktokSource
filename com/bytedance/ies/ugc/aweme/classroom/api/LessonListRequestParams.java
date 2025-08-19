package com.bytedance.ies.ugc.aweme.classroom.api;

import X.C780850UdM;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LessonListRequestParams extends HashMap<String, Object> {
    public static final C780850UdM Companion = new Object() { // from class: X.0UdM
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnchorPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorPosition[] $VALUES;
        public static final AnchorPosition CENTER;
        public static final AnchorPosition HEAD;
        public static final AnchorPosition UNKNOWN;
        public final int position;

        public static EnumEntries<AnchorPosition> getEntries() {
            return $ENTRIES;
        }

        public final int getPosition() {
            return this.position;
        }

        public static AnchorPosition[] values() {
            return (AnchorPosition[]) $VALUES.clone();
        }

        static {
            AnchorPosition anchorPosition = new AnchorPosition("UNKNOWN", 0, 0);
            UNKNOWN = anchorPosition;
            AnchorPosition anchorPosition2 = new AnchorPosition("HEAD", 1, 1);
            HEAD = anchorPosition2;
            AnchorPosition anchorPosition3 = new AnchorPosition("CENTER", 2, 2);
            CENTER = anchorPosition3;
            AnchorPosition[] anchorPositionArr = {anchorPosition, anchorPosition2, anchorPosition3};
            $VALUES = anchorPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorPositionArr);
        }

        public static AnchorPosition valueOf(String str) {
            return (AnchorPosition) Enum.valueOf(AnchorPosition.class, str);
        }

        public AnchorPosition(String str, int i, int i2) {
            this.position = i2;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public final LessonListRequestParams courseId(Long l) {
        put("course_id", l);
        return this;
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    public final LessonListRequestParams snapshotId(String str) {
        put("snapshot_id", str);
        return this;
    }

    public final LessonListRequestParams anchorId(long j) {
        put("anchor_id", Long.valueOf(j));
        return this;
    }

    public final LessonListRequestParams anchorType(int i) {
        put("anchor_type", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public final LessonListRequestParams count(int i) {
        put("count", Integer.valueOf(i));
        return this;
    }

    public final LessonListRequestParams cursor(long j) {
        put("cursor", Long.valueOf(j));
        return this;
    }

    public final LessonListRequestParams direction(int i) {
        put("direction", Integer.valueOf(i));
        return this;
    }

    public final LessonListRequestParams filterType(int i) {
        put("filter_type", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final LessonListRequestParams anchorPosition(AnchorPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        put("anchor_position", Integer.valueOf(position.getPosition()));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return false;
        }
        return remove((String) obj, obj2);
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
