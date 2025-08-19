package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C848320X9n;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat$mobResultDanmaku$1$1", f = "DanmakuStaticCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuStaticCompat$mobResultDanmaku$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $maskSwitch;
    public final /* synthetic */ C848320X9n $statics;
    public final /* synthetic */ boolean $supportMask;
    public final /* synthetic */ String $switchStatus;
    public final /* synthetic */ C848320X9n $this_apply;
    public int label;
    public final /* synthetic */ DanmakuStaticCompat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuStaticCompat$mobResultDanmaku$1$1(C848320X9n c848320X9n, DanmakuStaticCompat danmakuStaticCompat, C848320X9n c848320X9n2, boolean z, boolean z2, String str, Continuation<? super DanmakuStaticCompat$mobResultDanmaku$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = c848320X9n;
        this.this$0 = danmakuStaticCompat;
        this.$statics = c848320X9n2;
        this.$supportMask = z;
        this.$maskSwitch = z2;
        this.$switchStatus = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuStaticCompat$mobResultDanmaku$1$1(this.$this_apply, this.this$0, this.$statics, this.$supportMask, this.$maskSwitch, this.$switchStatus, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cb A[LOOP:2: B:67:0x01c5->B:69:0x01cb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0262  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat$mobResultDanmaku$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
