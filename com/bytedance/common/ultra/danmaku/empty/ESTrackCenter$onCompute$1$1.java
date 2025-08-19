package com.bytedance.common.ultra.danmaku.empty;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.empty.ESTrackCenter$onCompute$1$1", f = "ESTrackCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ESTrackCenter$onCompute$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $caller;
    public final /* synthetic */ EError $eError;
    public final /* synthetic */ ESHolderKey $key;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ESTrackCenter$onCompute$1$1(ESHolderKey eSHolderKey, EError eError, String str, Continuation<? super ESTrackCenter$onCompute$1$1> continuation) {
        super(2, continuation);
        this.$key = eSHolderKey;
        this.$eError = eError;
        this.$caller = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ESTrackCenter$onCompute$1$1(this.$key, this.$eError, this.$caller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final ESHolderInfo eSHolderInfo = ESTrackCenter.esHolderMap.get(this.$key);
            if (eSHolderInfo == null) {
                return Unit.INSTANCE;
            }
            ESSceneContainer currentSceneSet = eSHolderInfo.getCurrentSceneSet();
            ESTrackCenter eSTrackCenter = ESTrackCenter.INSTANCE;
            if (eSTrackCenter.getEsSetGlobal().isEmptyScene() || currentSceneSet.isEmptyScene()) {
                ESSceneContainer esSetGlobal = eSTrackCenter.getEsSetGlobal();
                final EError eError = this.$eError;
                esSetGlobal.invokeOnAbuse(new Function1<EScene, Unit>() { // from class: com.bytedance.common.ultra.danmaku.empty.ESTrackCenter$onCompute$1$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EScene eScene) {
                        invoke2(eScene);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(EScene scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Map<EScene, Set<EError>> abuseCases = eSHolderInfo.getAbuseCases();
                        Set<EError> linkedHashSet = abuseCases.get(scene);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet<>();
                            abuseCases.put(scene, linkedHashSet);
                        }
                        linkedHashSet.add(eError);
                    }
                });
                final EError eError2 = this.$eError;
                currentSceneSet.invokeOnAbuse(new Function1<EScene, Unit>() { // from class: com.bytedance.common.ultra.danmaku.empty.ESTrackCenter$onCompute$1$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EScene eScene) {
                        invoke2(eScene);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(EScene scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Map<EScene, Set<EError>> abuseCases = eSHolderInfo.getAbuseCases();
                        Set<EError> linkedHashSet = abuseCases.get(scene);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet<>();
                            abuseCases.put(scene, linkedHashSet);
                        }
                        linkedHashSet.add(eError2);
                    }
                });
                if (eSHolderInfo.getAbuseMethods().size() < 100) {
                    eSHolderInfo.getAbuseMethods().add(this.$caller);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
