package com.ss.android.ugc.aweme.im.b2c.config;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerModeManager$tryFetchConfig$1", f = "ServiceContainerModeManager.kt", i = {}, l = {193, 195, 222}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class ServiceContainerModeManager$tryFetchConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $deep;
    public final /* synthetic */ boolean $isColdStartRequest;
    public final /* synthetic */ boolean $newTitleBarExpOpen;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceContainerModeManager$tryFetchConfig$1(boolean z, boolean z2, int i, Continuation<? super ServiceContainerModeManager$tryFetchConfig$1> continuation) {
        super(2, continuation);
        this.$isColdStartRequest = z;
        this.$newTitleBarExpOpen = z2;
        this.$deep = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceContainerModeManager$tryFetchConfig$1(this.$isColdStartRequest, this.$newTitleBarExpOpen, this.$deep, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0164 A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #0 {Exception -> 0x017a, blocks: (B:31:0x007a, B:32:0x007d, B:35:0x0085, B:37:0x0091, B:42:0x009a, B:44:0x00c3, B:45:0x00cb, B:47:0x00f6, B:49:0x00fa, B:68:0x0130, B:70:0x014e, B:72:0x0154, B:80:0x0164, B:53:0x0106, B:54:0x010a, B:56:0x0110, B:58:0x011c, B:33:0x0080, B:34:0x0083, B:12:0x0028, B:14:0x003c, B:16:0x0042, B:21:0x004d, B:24:0x0057, B:28:0x0065), top: B:89:0x000c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerModeManager$tryFetchConfig$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
