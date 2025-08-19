package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C525070Kbm;
import X.InterfaceC525100Kbp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$onProgress$1", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$Uploader$onProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ double $percent;
    public int label;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$onProgress$1(FileMessageSender.Uploader uploader, double d, Continuation<? super FileMessageSender$Uploader$onProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = uploader;
        this.$percent = d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$Uploader$onProgress$1(this.this$0, this.$percent, continuation);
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
            this.this$0.c.setValue(new C525070Kbm(this.$percent));
            List list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.this$0.f).values());
            double d = this.$percent;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC525100Kbp) it.next()).LIZIZ(d);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Uploading ");
            sb.append(this.this$0.a);
            sb.append(", percent: ");
            sb.append(this.$percent);
            IMLog.i("FileMessageSender", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
