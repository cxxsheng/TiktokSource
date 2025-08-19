package com.ss.android.ugc.aweme.ml.video.channel.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil$preloadDiskBitmapFilesToMemory$2", f = "CoverUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverUtil$preloadDiskBitmapFilesToMemory$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ File $file;
    public final /* synthetic */ int $height;
    public final /* synthetic */ String $md5Name;
    public final /* synthetic */ String $md5WHName;
    public final /* synthetic */ int $width;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverUtil$preloadDiskBitmapFilesToMemory$2(String str, File file, int i, int i2, String str2, Continuation<? super CoverUtil$preloadDiskBitmapFilesToMemory$2> continuation) {
        super(2, continuation);
        this.$md5Name = str;
        this.$file = file;
        this.$width = i;
        this.$height = i2;
        this.$md5WHName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoverUtil$preloadDiskBitmapFilesToMemory$2 coverUtil$preloadDiskBitmapFilesToMemory$2 = new CoverUtil$preloadDiskBitmapFilesToMemory$2(this.$md5Name, this.$file, this.$width, this.$height, this.$md5WHName, continuation);
        coverUtil$preloadDiskBitmapFilesToMemory$2.L$0 = obj;
        return coverUtil$preloadDiskBitmapFilesToMemory$2;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            String str = this.$md5Name;
            try {
                Result.m1866constructorimpl(CoverUtil.LJ.put(str, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1(this.$file, this.$width, this.$height, this.$md5WHName, null), 3, null)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil$preloadDiskBitmapFilesToMemory$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
