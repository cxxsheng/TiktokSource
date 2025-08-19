package kotlinx.datetime.internal.format;

import X.C11I8;
import X.C11IG;
import X.C1F42;
import X.C1F4G;
import X.C1F4S;
import X.C1F4U;
import X.C2304831F3m;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective;

/* loaded from: classes47.dex */
public abstract class NamedUnsignedIntFieldFormatDirective<Target> implements C1F4G<Target> {
    public final C1F4U<Target> LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    @Override // X.C1F4G
    public final /* bridge */ /* synthetic */ C1F4S LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C1F4G
    public final C11IG<Target> LIZ() {
        final NamedUnsignedIntFieldFormatDirective$formatter$1 namedUnsignedIntFieldFormatDirective$formatter$1 = new NamedUnsignedIntFieldFormatDirective$formatter$1(this);
        return (C11IG<Target>) new C11IG<T>(namedUnsignedIntFieldFormatDirective$formatter$1) { // from class: X.1F4W
            public final Function1<T, String> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(namedUnsignedIntFieldFormatDirective$formatter$1, "string");
                this.LIZ = namedUnsignedIntFieldFormatDirective$formatter$1;
            }
        };
    }

    @Override // X.C1F4G
    public final C1F42<Target> parser() {
        List<String> list = this.LIZIZ;
        C11I8<Target, String> c11i8 = new C11I8<Target, String>() { // from class: X.1F4R
            @Override // X.C11I8
            public final String getName() {
                return this.LIZ.LIZJ;
            }

            @Override // X.C11I8
            public final String LIZJ(Object obj, String newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                NamedUnsignedIntFieldFormatDirective<Target> namedUnsignedIntFieldFormatDirective = this.LIZ;
                Integer numLIZJ = namedUnsignedIntFieldFormatDirective.LIZ.LIZ.LIZJ(obj, Integer.valueOf(namedUnsignedIntFieldFormatDirective.LIZIZ.indexOf(newValue) + this.LIZ.LIZ.LIZIZ));
                if (numLIZJ != null) {
                    NamedUnsignedIntFieldFormatDirective<Target> namedUnsignedIntFieldFormatDirective2 = this.LIZ;
                    return namedUnsignedIntFieldFormatDirective2.LIZIZ.get(numLIZJ.intValue() - namedUnsignedIntFieldFormatDirective2.LIZ.LIZIZ);
                }
                return null;
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("one of ");
        sb.append(this.LIZIZ);
        sb.append(" for ");
        sb.append(this.LIZJ);
        return new C1F42<>(CollectionsKt__CollectionsJVMKt.listOf(new C2304831F3m(list, c11i8, StringBuilderCache.release(sb))), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NamedUnsignedIntFieldFormatDirective(C1F4U<? super Target> field, List<String> values, String name) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = field;
        this.LIZIZ = values;
        this.LIZJ = name;
        if (values.size() == (field.LIZJ - field.LIZIZ) + 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The number of values (");
        sb.append(values.size());
        sb.append(") in ");
        sb.append(values);
        sb.append(" does not match the range of the field (");
        sb.append((field.LIZJ - field.LIZIZ) + 1);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
