package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C427210GiK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil$getLongCoverPath$1", f = "LongPictureLoadUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LongPictureLoadUtil$getLongCoverPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $path;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPictureLoadUtil$getLongCoverPath$1(String str, Continuation<? super LongPictureLoadUtil$getLongCoverPath$1> continuation) {
        super(2, continuation);
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongPictureLoadUtil$getLongCoverPath$1(this.$path, continuation);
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
            File file = new File(this.$path);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file.canWrite() && jCurrentTimeMillis - file.lastModified() >= 86400000) {
                file.setLastModified(jCurrentTimeMillis);
                IMModuleTag iMModuleTag = IMModuleTag.LONG_PICTURE_COVER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" longCover 修改文件最新改动时间 = ");
                sb.append(C427210GiK.LIZ(file.lastModified()));
                sb.append(' ');
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
