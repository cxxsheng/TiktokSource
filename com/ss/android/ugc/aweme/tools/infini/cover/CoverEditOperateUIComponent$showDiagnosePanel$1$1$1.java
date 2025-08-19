package com.ss.android.ugc.aweme.tools.infini.cover;

import android.app.Activity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$showDiagnosePanel$1$1$1", f = "CoverEditOperateUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CoverEditOperateUIComponent$showDiagnosePanel$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $context;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ CoverEditOperateUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverEditOperateUIComponent$showDiagnosePanel$1$1$1(CoverEditOperateUIComponent coverEditOperateUIComponent, Activity activity, String str, Continuation<? super CoverEditOperateUIComponent$showDiagnosePanel$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = coverEditOperateUIComponent;
        this.$context = activity;
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverEditOperateUIComponent$showDiagnosePanel$1$1$1(this.this$0, this.$context, this.$path, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0156  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$showDiagnosePanel$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
