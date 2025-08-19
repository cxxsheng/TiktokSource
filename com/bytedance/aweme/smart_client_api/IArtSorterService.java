package com.bytedance.aweme.smart_client_api;

import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IArtSorterService {
    ArtSorterConfig registerArtSorterConfig(String str, String str2, ArtServiceType artServiceType);

    void runArtSorter(ArtSorterConfig artSorterConfig, Object obj, JSONObject jSONObject, PTYTaskResultCallback pTYTaskResultCallback);

    public static final class ArtSorterConfig {
        public final String aid;
        public final String serviceName;
        public final ArtServiceType serviceType;

        private Object[] getObjects() {
            return new Object[]{this.aid, this.serviceName, this.serviceType};
        }

        public final ArtSorterConfig copy(String aid, String serviceName, ArtServiceType serviceType) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
            Intrinsics.checkNotNullParameter(serviceType, "serviceType");
            return new ArtSorterConfig(aid, serviceName, serviceType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ArtSorterConfig) {
                return CheckNpe.checkEqual(((ArtSorterConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IArtSorterService$ArtSorterConfig:%s,%s,%s", getObjects());
        }

        public final String getAid() {
            return this.aid;
        }

        public final String getServiceName() {
            return this.serviceName;
        }

        public final ArtServiceType getServiceType() {
            return this.serviceType;
        }

        public ArtSorterConfig(String aid, String serviceName, ArtServiceType serviceType) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
            Intrinsics.checkNotNullParameter(serviceType, "serviceType");
            this.aid = aid;
            this.serviceName = serviceName;
            this.serviceType = serviceType;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class ArtServiceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ArtServiceType[] $VALUES;
        public static final ArtServiceType NONE = new ArtServiceType("NONE", 0);
        public static final ArtServiceType PORN = new ArtServiceType("PORN", 1);

        public static final /* synthetic */ ArtServiceType[] $values() {
            return new ArtServiceType[]{NONE, PORN};
        }

        public static EnumEntries<ArtServiceType> getEntries() {
            return $ENTRIES;
        }

        public static ArtServiceType[] values() {
            return (ArtServiceType[]) $VALUES.clone();
        }

        static {
            ArtServiceType[] artServiceTypeArr$values = $values();
            $VALUES = artServiceTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(artServiceTypeArr$values);
        }

        public static ArtServiceType valueOf(String str) {
            return (ArtServiceType) Enum.valueOf(ArtServiceType.class, str);
        }

        public ArtServiceType(String str, int i) {
        }
    }
}
