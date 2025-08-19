package com.ss.android.ugc.aweme.aicreation.utils;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public final class AICreationLoraJumpUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Deferred LIZ(String creationId, String modelId, boolean z, List list, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(coroutineContext), null, null, new AICreationLoraJumpUtils$generateLoadingCover$1(list, modelId, z, creationId, null), 3, null);
    }
}
