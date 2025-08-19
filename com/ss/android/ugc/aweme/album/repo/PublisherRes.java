package com.ss.android.ugc.aweme.album.repo;

import X.C099G;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PublisherRes {
    public final List<C099G> LIZ;
    public final int LIZIZ;
    public final Status LIZJ;
    public final Throwable LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublisherRes)) {
            return false;
        }
        PublisherRes publisherRes = (PublisherRes) obj;
        return Intrinsics.areEqual(this.LIZ, publisherRes.LIZ) && this.LIZIZ == publisherRes.LIZIZ && this.LIZJ == publisherRes.LIZJ && Intrinsics.areEqual(this.LIZLLL, publisherRes.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Throwable th = this.LIZLLL;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublisherRes(data=");
        sb.append(this.LIZ);
        sb.append(", size=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", exception=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status END;
        public static final Status END_WITH_EMPTY;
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
            Status status3 = new Status("END_WITH_EMPTY", 2);
            END_WITH_EMPTY = status3;
            Status[] statusArr = {status, status2, status3};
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
    public PublisherRes(List<? extends C099G> data, int i, Status status, Throwable th) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = status;
        this.LIZLLL = th;
    }
}
