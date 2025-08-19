package kotlinx.datetime.format;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DayOfWeekNames {
    public static final DayOfWeekNames LIZIZ;
    public final List<String> LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, ", ", "DayOfWeekNames(", ")", 0, null, AnonymousClass1.INSTANCE, 24, null);
    }

    static {
        new DayOfWeekNames(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}));
        LIZIZ = new DayOfWeekNames(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"}));
    }

    /* renamed from: kotlinx.datetime.format.DayOfWeekNames$toString$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(String str) {
            String str2 = str;
            invoke2(str2);
            return str2;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final String invoke2(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            p0.toString();
            return p0;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof DayOfWeekNames) && Intrinsics.areEqual(this.LIZ, ((DayOfWeekNames) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public DayOfWeekNames(List<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.LIZ = names;
        if (names.size() == 7) {
            Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(names).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (this.LIZ.get(iNextInt).length() > 0) {
                    for (int i = 0; i < iNextInt; i++) {
                        if (!(!Intrinsics.areEqual(this.LIZ.get(iNextInt), this.LIZ.get(i)))) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Day-of-week names must be unique, but '");
                            sb.append(this.LIZ.get(iNextInt));
                            sb.append("' was repeated");
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalArgumentException(strRelease);
                        }
                    }
                } else {
                    "A day-of-week name can not be empty".toString();
                    throw new IllegalArgumentException("A day-of-week name can not be empty");
                }
            }
            return;
        }
        "Day of week names must contain exactly 7 elements".toString();
        throw new IllegalArgumentException("Day of week names must contain exactly 7 elements");
    }
}
