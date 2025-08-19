package com.bytedance.locallife.aweme.groupon.basicmodule.preload;

import X.AbstractC974570bMK;
import X.InterfaceC974790bMg;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PreloadMediator {
    public static final Lazy<PreloadMediator> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(44));
    public final List<AbstractC974570bMK> LIZ = new ArrayList();
    public final List<InterfaceC974790bMg> LIZIZ = new ArrayList();

    public final boolean LIZ(PreloadTriggerType triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        List<AbstractC974570bMK> list = this.LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (AbstractC974570bMK abstractC974570bMK : list) {
                PreloadTriggerType preloadTriggerType = abstractC974570bMK.LIZ;
                if (preloadTriggerType != null) {
                    if (preloadTriggerType == triggerType && abstractC974570bMK.LIZJ) {
                        return true;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("preloadTriggerType");
                }
            }
        }
        return false;
    }
}
