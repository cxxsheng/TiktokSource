package com.ss.android.ugc.aweme.editSticker.effectPlatform;

import O.O;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.File;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$2", f = "EffectExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EffectExtKt$unzipEffectRes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $this_unzipEffectRes;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectExtKt$unzipEffectRes$2(Effect effect, Continuation<? super EffectExtKt$unzipEffectRes$2> continuation) {
        super(2, continuation);
        this.$this_unzipEffectRes = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectExtKt$unzipEffectRes$2(this.$this_unzipEffectRes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File file;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                file = new File(this.$this_unzipEffectRes.getZipPath());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.eff24.EffectExtKt$unzipEffectRes$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                CukaieManifest.LJFF().e(O.C("EffectExt unzipEffectRes, effect id : ", this.$this_unzipEffectRes.getEffectId(), " , exception : ", Log.getStackTraceString(e)));
            }
            try {
                try {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    fileUtils.removeDir(this.$this_unzipEffectRes.getUnzipPath());
                    fileUtils.unZip(this.$this_unzipEffectRes.getZipPath(), this.$this_unzipEffectRes.getUnzipPath());
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.eff24.EffectExtKt$unzipEffectRes$2", "invokeSuspend", "java/io/IOException", ProfileManager.VERSION);
                    CukaieManifest.LJFF().e(Log.getStackTraceString(e2));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                throw th;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
