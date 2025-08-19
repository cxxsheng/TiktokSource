package kotlinx.serialization.protobuf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ProtoIntegerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProtoIntegerType[] $VALUES;
    public final long signature;
    public static final ProtoIntegerType DEFAULT = new ProtoIntegerType("DEFAULT", 0, 0);
    public static final ProtoIntegerType SIGNED = new ProtoIntegerType("SIGNED", 1, 8589934592L);
    public static final ProtoIntegerType FIXED = new ProtoIntegerType("FIXED", 2, 17179869184L);

    public static final /* synthetic */ ProtoIntegerType[] $values() {
        return new ProtoIntegerType[]{DEFAULT, SIGNED, FIXED};
    }

    public static EnumEntries<ProtoIntegerType> getEntries() {
        return $ENTRIES;
    }

    public final long getSignature$kotlinx_serialization_protobuf() {
        return this.signature;
    }

    public static ProtoIntegerType[] values() {
        return (ProtoIntegerType[]) $VALUES.clone();
    }

    static {
        ProtoIntegerType[] protoIntegerTypeArr$values = $values();
        $VALUES = protoIntegerTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(protoIntegerTypeArr$values);
    }

    public static ProtoIntegerType valueOf(String str) {
        return (ProtoIntegerType) Enum.valueOf(ProtoIntegerType.class, str);
    }

    public ProtoIntegerType(String str, int i, long j) {
        this.signature = j;
    }
}
