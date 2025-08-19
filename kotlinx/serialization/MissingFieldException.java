package kotlinx.serialization;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MissingFieldException extends SerializationException {
    public final List<String> missingFields;

    public final List<String> getMissingFields() {
        return this.missingFields;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MissingFieldException(String missingField) {
        Intrinsics.checkNotNullParameter(missingField, "missingField");
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(missingField);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Field '");
        sb.append(missingField);
        sb.append("' is required, but it was missing");
        this(listListOf, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MissingFieldException(String missingField, String serialName) {
        Intrinsics.checkNotNullParameter(missingField, "missingField");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(missingField);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Field '");
        sb.append(missingField);
        sb.append("' is required for type with serial name '");
        sb.append(serialName);
        sb.append("', but it was missing");
        this(listListOf, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MissingFieldException(List<String> missingFields, String serialName) {
        String strRelease;
        Intrinsics.checkNotNullParameter(missingFields, "missingFields");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        if (missingFields.size() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Field '");
            sb.append(missingFields.get(0));
            sb.append("' is required for type with serial name '");
            sb.append(serialName);
            sb.append("', but it was missing");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Fields ");
            sb2.append(missingFields);
            sb2.append(" are required for type with serial name '");
            sb2.append(serialName);
            sb2.append("', but they were missing");
            strRelease = StringBuilderCache.release(sb2);
        }
        this(missingFields, strRelease, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingFieldException(List<String> missingFields, String str, Throwable th) {
        super(str, th);
        Intrinsics.checkNotNullParameter(missingFields, "missingFields");
        this.missingFields = missingFields;
    }
}
