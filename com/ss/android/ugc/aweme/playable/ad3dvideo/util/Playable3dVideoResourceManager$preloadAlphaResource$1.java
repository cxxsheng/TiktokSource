package com.ss.android.ugc.aweme.playable.ad3dvideo.util;

import X.C12EZ;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.ad3dvideo.util.Playable3dVideoResourceManager$preloadAlphaResource$1", f = "Playable3dVideoResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class Playable3dVideoResourceManager$preloadAlphaResource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C12EZ $downloadListener;
    public final /* synthetic */ Map<String, Object> $extraLog;
    public final /* synthetic */ List<String> $urls;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Playable3dVideoResourceManager$preloadAlphaResource$1(List<String> list, Map<String, ? extends Object> map, C12EZ c12ez, Continuation<? super Playable3dVideoResourceManager$preloadAlphaResource$1> continuation) {
        super(2, continuation);
        this.$urls = list;
        this.$extraLog = map;
        this.$downloadListener = c12ez;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Playable3dVideoResourceManager$preloadAlphaResource$1(this.$urls, this.$extraLog, this.$downloadListener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.ad3dvideo.util.Playable3dVideoResourceManager$preloadAlphaResource$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
