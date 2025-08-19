package com.ss.android.ugc.aweme.location;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LocationException implements Serializable {
    public final List<Throwable> causes;
    public final String code;
    public final String detailMessage;
    public final ExceptionFrom from;

    public final LocationException copy(String str, List<? extends Throwable> list, String str2, ExceptionFrom exceptionFrom) {
        return new LocationException(str, list, str2, exceptionFrom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationException)) {
            return false;
        }
        LocationException locationException = (LocationException) obj;
        return Intrinsics.areEqual(this.code, locationException.code) && Intrinsics.areEqual(this.causes, locationException.causes) && Intrinsics.areEqual(this.detailMessage, locationException.detailMessage) && this.from == locationException.from;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Throwable> list = this.causes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.detailMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ExceptionFrom exceptionFrom = this.from;
        return iHashCode3 + (exceptionFrom != null ? exceptionFrom.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationException(code=");
        sb.append(this.code);
        sb.append(", causes=");
        sb.append(this.causes);
        sb.append(", detailMessage=");
        sb.append(this.detailMessage);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Throwable> getCauses() {
        return this.causes;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDetailMessage() {
        return this.detailMessage;
    }

    public final ExceptionFrom getFrom() {
        return this.from;
    }

    public LocationException() {
        this(null, null, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocationException(AwemeLocationError error) {
        this(error.getCode(), null, error.getDesc(), null);
        Intrinsics.checkNotNullParameter(error, "error");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocationException(String str, List<? extends Throwable> list, String str2, ExceptionFrom exceptionFrom) {
        this.code = str;
        this.causes = list;
        this.detailMessage = str2;
        this.from = exceptionFrom;
    }
}
