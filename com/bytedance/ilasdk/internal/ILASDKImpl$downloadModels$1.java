package com.bytedance.ilasdk.internal;

import X.C1776020wCz;
import com.bytedance.ilasdk.jni.ABSettingManager;
import com.bytedance.ilasdk.jni.Scan;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ILASDKImpl$downloadModels$1", f = "ILASDKImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class ILASDKImpl$downloadModels$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Exception, Unit> $failed;
    public final /* synthetic */ Function0<Unit> $success;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ILASDKImpl$downloadModels$1(Function0<Unit> function0, Function1<? super Exception, Unit> function1, Continuation<? super ILASDKImpl$downloadModels$1> continuation) {
        super(2, continuation);
        this.$success = function0;
        this.$failed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILASDKImpl$downloadModels$1(this.$success, this.$failed, continuation);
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
            if (ILASDKImpl.LJIIIIZZ != null) {
                Function0<Unit> function0 = this.$success;
                C1776020wCz c1776020wCz = new C1776020wCz(function0, this.$failed);
                ModelManager modelManager = ILASDKImpl.LJIJ;
                if (modelManager != null) {
                    synchronized (modelManager) {
                        ((ArrayList) modelManager.LIZLLL).add(c1776020wCz);
                    }
                }
                Scan scan = ILASDKImpl.LJIIIIZZ;
                if (scan != null) {
                    scan.DownloadModels();
                }
                if (ABSettingManager.instance().EnableDownloadModelScene() && function0 != null) {
                    function0.invoke();
                }
            } else {
                ModelFetcher.LIZ(new String[]{"tt_porn_classifier", "tt_face", "tt_faceverify", "tt_face_attribute_exp", "tt_face_attribute_extra", "tt_face_extra", "tt_face_attribute_age", "tt_leader_db", "nodehub_clip_d128_ilasdk", "nodehub_c3_300_ilasdk", "tt_after_effect", "tt_sim", "tt_c1_small", "lens_vida_aes"}, this.$success, this.$failed);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
