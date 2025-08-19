package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C1729970v0i;
import X.C525130Kbs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.ConcurrentHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$doStart$cacheModel$1", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$Uploader$doStart$cacheModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImResCacheModel>, Object> {
    public int label;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$doStart$cacheModel$1(FileMessageSender.Uploader uploader, Continuation<? super FileMessageSender$Uploader$doStart$cacheModel$1> continuation) {
        super(2, continuation);
        this.this$0 = uploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$Uploader$doStart$cacheModel$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImResCacheModel> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
            String md5 = this.this$0.b;
            Intrinsics.checkNotNullParameter(md5, "md5");
            ImResCacheModel imResCacheModelLIZ = C525130Kbs.LIZ(4, md5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEncryptedFileItem from cacheData ");
            sb.append(md5);
            sb.append(' ');
            sb.append(imResCacheModelLIZ);
            IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb));
            if (imResCacheModelLIZ != null && imResCacheModelLIZ.isValid()) {
                return imResCacheModelLIZ;
            }
            ImResCacheModel imResCacheModelLIZLLL = C1729970v0i.LIZLLL(4, md5);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getEncryptedFileItem from db ");
            sb2.append(md5);
            sb2.append(' ');
            sb2.append(imResCacheModelLIZ);
            IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb2));
            C525130Kbs.LIZLLL(md5, imResCacheModelLIZLLL, 4);
            return imResCacheModelLIZLLL;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
