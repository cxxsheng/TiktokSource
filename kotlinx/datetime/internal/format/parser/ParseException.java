package kotlinx.datetime.internal.format.parser;

import X.C1097040eXr;
import Y.AObjectS119S0000000_25;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ParseException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public ParseException(List<C1097040eXr> errors) {
        String string;
        Intrinsics.checkNotNullParameter(errors, "errors");
        if (errors.size() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Position ");
            sb.append(errors.get(0).LIZ);
            sb.append(": ");
            sb.append(errors.get(0).LIZIZ.invoke());
            string = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = new StringBuilder(errors.size() * 33);
            CollectionsKt.joinTo$default(errors, sb2, ", ", "Errors: ", null, 0, null, new AObjectS119S0000000_25(4), 56, null);
            string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        super(string);
    }
}
