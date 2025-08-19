package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C525060Kbl;
import X.InterfaceC525100Kbp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$onCancel$1", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$Uploader$onCancel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$onCancel$1(FileMessageSender.Uploader uploader, Continuation<? super FileMessageSender$Uploader$onCancel$1> continuation) {
        super(2, continuation);
        this.this$0 = uploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$Uploader$onCancel$1(this.this$0, continuation);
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
            this.this$0.c.setValue(new C525060Kbl("upload_canceled"));
            this.this$0.LJIILJJIL(new Triple<>(Boxing.boxBoolean(false), Boxing.boxInt(-1001), "upload_canceled"));
            Iterator it = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.this$0.f).values()).iterator();
            while (it.hasNext()) {
                ((InterfaceC525100Kbp) it.next()).LIZLLL();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cancel upload ");
            sb.append(this.this$0.a);
            IMLog.i("FileMessageSender", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
