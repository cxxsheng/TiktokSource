package com.ss.android.ugc.aweme.tools.infini.effect.effectugc;

import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent$startUploadUGCFile$1$result$1", f = "InfiniEffectUGCDataComponent.kt", i = {}, l = {192, CameraPositionSearchWaitTime.DEFAULT, 206}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEffectUGCDataComponent$startUploadUGCFile$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends ApiException>>, Object> {
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ String $finalZipPath;
    public final /* synthetic */ String $md5;
    public int label;
    public final /* synthetic */ InfiniEffectUGCDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEffectUGCDataComponent$startUploadUGCFile$1$result$1(InfiniEffectUGCDataComponent infiniEffectUGCDataComponent, String str, String str2, String str3, Continuation<? super InfiniEffectUGCDataComponent$startUploadUGCFile$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniEffectUGCDataComponent;
        this.$effectId = str;
        this.$finalZipPath = str2;
        this.$md5 = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEffectUGCDataComponent$startUploadUGCFile$1$result$1(this.this$0, this.$effectId, this.$finalZipPath, this.$md5, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends ApiException>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, ? extends ApiException>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, ? extends ApiException>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x019f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent$startUploadUGCFile$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
