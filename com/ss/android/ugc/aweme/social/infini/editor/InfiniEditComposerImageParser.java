package com.ss.android.ugc.aweme.social.infini.editor;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumCompat;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class InfiniEditComposerImageParser {
    public final ImageAlbumCompat LIZ;
    public final String LIZIZ;

    public InfiniEditComposerImageParser(ImageAlbumCompat imageAlbumCompat, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = imageAlbumCompat;
        this.LIZIZ = creationId;
    }

    public final Object LIZ(Activity activity, Intent intent, boolean z, Continuation<? super InfiniComposer> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (this.LIZ == null) {
            Result.m1866constructorimpl(null);
            cancellableContinuationImpl.resumeWith(null);
        } else {
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS893S0100000_9(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(cancellableContinuationImpl.getContext()), null, null, new InfiniEditComposerImageParser$parseImages$2$1(cancellableContinuationImpl, new Ref.ObjectRef(), this, activity, intent, z, null), 3, null), 615));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
