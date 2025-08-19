package defpackage;

import X.C966390b98;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("zaid_config")
/* loaded from: classes17.dex */
public final class ZAIDABConfig {

    @Group(isDefault = true, value = "关闭")
    public static final C966390b98 LIZ = new C966390b98(false, false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ;

    static {
        new C966390b98(true, false, CollectionsKt__CollectionsKt.emptyList());
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(0));
    }
}
