package kotlinx.datetime.internal.format;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Add missing generic type declarations: [Target] */
/* loaded from: classes47.dex */
public /* synthetic */ class NamedUnsignedIntFieldFormatDirective$formatter$1<Target> extends FunctionReferenceImpl implements Function1<Target, String> {
    public NamedUnsignedIntFieldFormatDirective$formatter$1(Object obj) {
        super(1, obj, NamedUnsignedIntFieldFormatDirective.class, "getStringValue", "getStringValue(Ljava/lang/Object;)Ljava/lang/String;", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Object obj) {
        return invoke((NamedUnsignedIntFieldFormatDirective$formatter$1<Target>) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(Target target) {
        NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective = (NamedUnsignedIntFieldFormatDirective) this.receiver;
        int iIntValue = namedUnsignedIntFieldFormatDirective.LIZ.LIZ.LIZIZ(target).intValue();
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(namedUnsignedIntFieldFormatDirective.LIZIZ, iIntValue - namedUnsignedIntFieldFormatDirective.LIZ.LIZIZ);
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The value ");
            sb.append(iIntValue);
            sb.append(" of ");
            sb.append(namedUnsignedIntFieldFormatDirective.LIZ.LIZLLL);
            sb.append(" does not have a corresponding string representation");
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
