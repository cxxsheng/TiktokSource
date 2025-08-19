package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C444470HOg;
import X.C525150Kbu;
import X.C529510Kiw;
import android.os.SystemClock;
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
import java.nio.charset.Charset;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$readMemoryFromDisk$2", f = "MemoryStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryStorageHelper$readMemoryFromDisk$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C529510Kiw>, Object> {
    public final /* synthetic */ boolean $catchException;
    public final /* synthetic */ String $shortId;
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ MemoryStorageHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryStorageHelper$readMemoryFromDisk$2(MemoryStorageHelper memoryStorageHelper, String str, long j, boolean z, Continuation<? super MemoryStorageHelper$readMemoryFromDisk$2> continuation) {
        super(2, continuation);
        this.this$0 = memoryStorageHelper;
        this.$shortId = str;
        this.$startTime = j;
        this.$catchException = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryStorageHelper$readMemoryFromDisk$2(this.this$0, this.$shortId, this.$startTime, this.$catchException, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C529510Kiw> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Keva kevaLJI = this.this$0.LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("memory_data_");
                sb.append(this.$shortId);
                byte[] bytesJustDisk = kevaLJI.getBytesJustDisk(StringBuilderCache.release(sb), new byte[0]);
                Intrinsics.checkNotNull(bytesJustDisk);
                if (bytesJustDisk.length == 0) {
                    return null;
                }
                Lazy lazy = PetAIEncryptUtil.LIZ;
                byte[] bArrLIZIZ = C444470HOg.LIZIZ(PetAIEncryptUtil.LIZIZ(bytesJustDisk, new SecretKeySpec(PetAIEncryptUtil.LJFF("d58534306fc138068f3c7941e029f67c261b9e8b1bfa1ee51d2e4999220ade3e"), "AES")));
                Gson gson = this.this$0.LIZJ();
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                String str = new String(bArrLIZIZ, charsetForName);
                Intrinsics.checkNotNullParameter(gson, "gson");
                C529510Kiw c529510Kiw = (C529510Kiw) GsonProtectorUtils.fromJson(gson, str, C529510Kiw.class);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("readMemoryStorage costTime=");
                sb2.append(jElapsedRealtime - this.$startTime);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return c529510Kiw;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemoryStorageHelper$readMemoryFromDisk$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("readMemoryStorage error,e=");
                sb3.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("readMemoryFromDisk error,catchException=");
                sb4.append(this.$catchException);
                C525150Kbu.LIZIZ("MemoryStorage", StringBuilderCache.release(sb4), e);
                if (this.$catchException) {
                    return null;
                }
                throw e;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
