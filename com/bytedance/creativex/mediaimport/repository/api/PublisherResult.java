package com.bytedance.creativex.mediaimport.repository.api;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PublisherResult<DATA> {
    public final List<DATA> LIZ;
    public final Status LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublisherResult)) {
            return false;
        }
        PublisherResult publisherResult = (PublisherResult) obj;
        return Intrinsics.areEqual(this.LIZ, publisherResult.LIZ) && this.LIZIZ == publisherResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, publisherResult.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Throwable th = this.LIZJ;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublisherResult(data=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", exception=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status END;
        public static final Status RUNNING;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("RUNNING", 0);
            RUNNING = status;
            Status status2 = new Status("END", 1);
            END = status2;
            Status[] statusArr = {status, status2};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublisherResult(List<? extends DATA> data, Status status, Throwable th) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = data;
        this.LIZIZ = status;
        this.LIZJ = th;
    }
}
