package com.ss.android.ugc.aweme.manager;

import X.C0SDB;
import X.C0SDR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.manager.VEImageBufferManager$save$3$1", f = "VEImageBufferManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class VEImageBufferManager$save$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ Map<String, C0SDB> $map;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEImageBufferManager$save$3$1(Map<String, C0SDB> map, String str, Continuation<? super VEImageBufferManager$save$3$1> continuation) {
        super(2, continuation);
        this.$map = map;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VEImageBufferManager$save$3$1 vEImageBufferManager$save$3$1 = new VEImageBufferManager$save$3$1(this.$map, this.$creationId, continuation);
        vEImageBufferManager$save$3$1.L$0 = obj;
        return vEImageBufferManager$save$3$1;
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
            Map<String, C0SDB> map = this.$map;
            String str = this.$creationId;
            try {
                String json = VEImageBufferManager.LJ.toJson(map);
                StringBuilder sb = StringBuilderCache.get();
                C0SDR c0sdr = C0SDR.LIZ;
                sb.append(C0SDR.LIZ(str));
                sb.append("/buffer_meta.json");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        Boxing.boxBoolean(parentFile.mkdirs());
                    }
                    file.createNewFile();
                }
                Intrinsics.checkNotNull(json);
                FilesKt__FileReadWriteKt.writeText$default(file, json, null, 2, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.man.VEImageBufferManager$save$3$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
