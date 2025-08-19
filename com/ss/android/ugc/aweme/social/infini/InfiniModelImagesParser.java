package com.ss.android.ugc.aweme.social.infini;

import X.C0L7O;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class InfiniModelImagesParser {
    public final C0L7O LIZ;
    public final String LIZIZ;

    public InfiniModelImagesParser(C0L7O modelWrapper, String creationId) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = modelWrapper;
        this.LIZIZ = creationId;
    }

    public final Object LIZ(Activity activity, Intent intent, boolean z, Continuation<? super InfiniComposer> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (this.LIZ.LJI == null) {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(safeContinuation.getContext()), null, null, new InfiniModelImagesParser$parseImages$2$1(this, safeContinuation, activity, intent, z, null), 3, null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
