package com.ss.android.ugc.aweme.editSticker.effectPlatform;

import O.O;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$isUnzipEffectResExistAsync$2", f = "EffectExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EffectExtKt$isUnzipEffectResExistAsync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Effect $this_isUnzipEffectResExistAsync;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectExtKt$isUnzipEffectResExistAsync$2(Effect effect, Continuation<? super EffectExtKt$isUnzipEffectResExistAsync$2> continuation) {
        super(2, continuation);
        this.$this_isUnzipEffectResExistAsync = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectExtKt$isUnzipEffectResExistAsync$2(this.$this_isUnzipEffectResExistAsync, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File[] fileArrListFiles;
        String name;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                File file = new File(this.$this_isUnzipEffectResExistAsync.getUnzipPath());
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            name = file2.getName();
                        } else {
                            name = null;
                        }
                        if (Intrinsics.areEqual(name, "config.json")) {
                            return Boxing.boxBoolean(true);
                        }
                    }
                }
                return Boxing.boxBoolean(false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.eff24.EffectExtKt$isUnzipEffectResExistAsync$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                CukaieManifest.LJFF().e(O.C("EffectExt isUnzipEffectResExistAsync, effect id : ", this.$this_isUnzipEffectResExistAsync.getEffectId(), " , exception : ", Log.getStackTraceString(e)));
                return Boxing.boxBoolean(false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
