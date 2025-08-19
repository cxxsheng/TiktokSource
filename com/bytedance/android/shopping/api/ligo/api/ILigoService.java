package com.bytedance.android.shopping.api.ligo.api;

import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public interface ILigoService {
    ILigoViewManager LIZ(LifecycleOwner lifecycleOwner, Map map, ILigoContext iLigoContext, Function0 function0, Function0 function02);

    ILigoContext<?> createLigoContext(ILigoContainerAbility iLigoContainerAbility);

    ILigoComponentRegistry getLigoComponentRegistry();
}
