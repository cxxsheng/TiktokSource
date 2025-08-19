package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C444470HOg;
import X.C525150Kbu;
import X.C529510Kiw;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.security.PetAIEncryptUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$storeConvMemory$2", f = "MemoryStorageHelper.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryStorageHelper$storeConvMemory$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C529510Kiw $memoryData;
    public final /* synthetic */ String $shortId;
    public int label;
    public final /* synthetic */ MemoryStorageHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryStorageHelper$storeConvMemory$2(C529510Kiw c529510Kiw, MemoryStorageHelper memoryStorageHelper, String str, Continuation<? super MemoryStorageHelper$storeConvMemory$2> continuation) {
        super(2, continuation);
        this.$memoryData = c529510Kiw;
        this.this$0 = memoryStorageHelper;
        this.$shortId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryStorageHelper$storeConvMemory$2(this.$memoryData, this.this$0, this.$shortId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C529510Kiw c529510Kiw = this.$memoryData;
                Gson gson = this.this$0.LIZJ();
                c529510Kiw.getClass();
                Intrinsics.checkNotNullParameter(gson, "gson");
                String json = GsonProtectorUtils.toJson(gson, c529510Kiw);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                byte[] bArrLIZJ = PetAIEncryptUtil.LIZJ("d58534306fc138068f3c7941e029f67c261b9e8b1bfa1ee51d2e4999220ade3e", C444470HOg.LIZ(json));
                Keva kevaLJI = this.this$0.LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("memory_data_");
                sb.append(this.$shortId);
                kevaLJI.storeBytesJustDisk(StringBuilderCache.release(sb), bArrLIZJ);
                MemoryStorageHelper memoryStorageHelper = this.this$0;
                String str = this.$shortId;
                this.label = 1;
                if (memoryStorageHelper.LIZIZ(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryStorageHelper$storeConvMemory$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storeConvMemory error,e=");
            sb2.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
            C525150Kbu.LIZIZ("MemoryStorage", "storeConvMemory error", e);
            z = false;
        }
        return Boxing.boxBoolean(z);
    }
}
