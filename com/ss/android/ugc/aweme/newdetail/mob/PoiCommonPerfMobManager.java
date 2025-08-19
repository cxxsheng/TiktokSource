package com.ss.android.ugc.aweme.newdetail.mob;

import X.C1002310c54;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PoiCommonPerfMobManager {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContainerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContainerType[] $VALUES;
        public static final ContainerType LYNX;
        public static final ContainerType NATIVE;
        public final String value;

        public static EnumEntries<ContainerType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ContainerType[] values() {
            return (ContainerType[]) $VALUES.clone();
        }

        static {
            ContainerType containerType = new ContainerType("LYNX", 0, "lynx");
            LYNX = containerType;
            ContainerType containerType2 = new ContainerType("NATIVE", 1, "native");
            NATIVE = containerType2;
            ContainerType[] containerTypeArr = {containerType, containerType2};
            $VALUES = containerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr);
        }

        public static ContainerType valueOf(String str) {
            return (ContainerType) Enum.valueOf(ContainerType.class, str);
        }

        public ContainerType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type DELEGATE;
        public static final Type ERROR;
        public static final Type MODEL;
        public static final Type RENDER;
        public final String value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("MODEL", 0, "model");
            MODEL = type;
            Type type2 = new Type("DELEGATE", 1, "delegate");
            DELEGATE = type2;
            Type type3 = new Type("RENDER", 2, "render");
            RENDER = type3;
            Type type4 = new Type("ERROR", 3, "error");
            ERROR = type4;
            Type[] typeArr = {type, type2, type3, type4};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", Type.ERROR.getValue());
        eventMapBuilderNewBuilder.appendParam("container_type", ContainerType.LYNX.getValue());
        eventMapBuilderNewBuilder.appendParam("message", "poi_preload_status_error");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_recycler_perf_info", mapBuilder);
    }
}
