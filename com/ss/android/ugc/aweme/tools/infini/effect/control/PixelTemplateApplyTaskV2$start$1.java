package com.ss.android.ugc.aweme.tools.infini.effect.control;

import X.C771160U6t;
import X.InterfaceC771180U6v;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$start$1", f = "PixelTemplateApplyTaskV2.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PixelTemplateApplyTaskV2$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC771180U6v $callback;
    public final /* synthetic */ GenericTemplate $currentGenericTemplate;
    public final /* synthetic */ C771160U6t $photoConfig;
    public int label;
    public final /* synthetic */ PixelTemplateApplyTaskV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelTemplateApplyTaskV2$start$1(PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2, GenericTemplate genericTemplate, InterfaceC771180U6v interfaceC771180U6v, C771160U6t c771160U6t, Continuation<? super PixelTemplateApplyTaskV2$start$1> continuation) {
        super(2, continuation);
        this.this$0 = pixelTemplateApplyTaskV2;
        this.$currentGenericTemplate = genericTemplate;
        this.$callback = interfaceC771180U6v;
        this.$photoConfig = c771160U6t;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelTemplateApplyTaskV2$start$1(this.this$0, this.$currentGenericTemplate, this.$callback, this.$photoConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
