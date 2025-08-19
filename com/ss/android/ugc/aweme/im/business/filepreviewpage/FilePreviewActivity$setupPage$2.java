package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.AbstractC525330KcC;
import X.C525300Kc9;
import X.C525310KcA;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity$setupPage$2", f = "FilePreviewActivity.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FilePreviewActivity$setupPage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FilePreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePreviewActivity$setupPage$2(FilePreviewActivity filePreviewActivity, Continuation<? super FilePreviewActivity$setupPage$2> continuation) {
        super(2, continuation);
        this.this$0 = filePreviewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilePreviewActivity$setupPage$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        MutableStateFlow mutableStateFlow = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FileDownloader fileDownloader = FileDownloader.LIZ;
            Message message = this.this$0.e;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                message = null;
            }
            this.label = 1;
            fileDownloader.getClass();
            obj = FileDownloader.LIZIZ(message, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((obj instanceof C525300Kc9) || (obj instanceof C525310KcA)) && obj != null) {
            MutableStateFlow<AbstractC525330KcC> mutableStateFlow2 = this.this$0.d;
            if (mutableStateFlow2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
            mutableStateFlow.setValue(obj);
        }
        return Unit.INSTANCE;
    }
}
