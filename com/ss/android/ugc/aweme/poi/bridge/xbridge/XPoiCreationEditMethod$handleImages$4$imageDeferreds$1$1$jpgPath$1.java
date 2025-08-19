package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C520030KKw;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1$jpgPath$1", f = "XPoiCreationEditMethod.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1$jpgPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $dir;
    public final /* synthetic */ C520030KKw $entity;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1$jpgPath$1(C520030KKw c520030KKw, String str, Continuation<? super XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1$jpgPath$1> continuation) {
        super(2, continuation);
        this.$entity = c520030KKw;
        this.$dir = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1$jpgPath$1(this.$entity, this.$dir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0122  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1$jpgPath$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
