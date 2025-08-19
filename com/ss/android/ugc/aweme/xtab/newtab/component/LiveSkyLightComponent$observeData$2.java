package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C932890aH6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent$observeData$2", f = "LiveSkyLightComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveSkyLightComponent$observeData$2 extends SuspendLambda implements Function2<C932890aH6, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveSkyLightComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSkyLightComponent$observeData$2(LiveSkyLightComponent liveSkyLightComponent, Continuation<? super LiveSkyLightComponent$observeData$2> continuation) {
        super(2, continuation);
        this.this$0 = liveSkyLightComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveSkyLightComponent$observeData$2 liveSkyLightComponent$observeData$2 = new LiveSkyLightComponent$observeData$2(this.this$0, continuation);
        liveSkyLightComponent$observeData$2.L$0 = obj;
        return liveSkyLightComponent$observeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C932890aH6 c932890aH6, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c932890aH6, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent$observeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
