package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.AbstractC525330KcC;
import android.widget.ImageView;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity$setupClicker$1", f = "FilePreviewActivity.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FilePreviewActivity$setupClicker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FilePreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePreviewActivity$setupClicker$1(FilePreviewActivity filePreviewActivity, Continuation<? super FilePreviewActivity$setupClicker$1> continuation) {
        super(2, continuation);
        this.this$0 = filePreviewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilePreviewActivity$setupClicker$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<AbstractC525330KcC> mutableStateFlow = this.this$0.d;
            if (mutableStateFlow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
                mutableStateFlow = null;
            }
            final FilePreviewActivity filePreviewActivity = this.this$0;
            FlowCollector<? super AbstractC525330KcC> flowCollector = new FlowCollector() { // from class: X.0Khq
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ImageView imageView;
                    FilePreviewActivity filePreviewActivity2 = filePreviewActivity;
                    C536140Ktd c536140Ktd = filePreviewActivity2.h;
                    if (c536140Ktd != null && (imageView = c536140Ktd.LIZJ) != null) {
                        int i2 = 0;
                        if (((obj2 instanceof C525310KcA) || (obj2 instanceof C525300Kc9)) && !filePreviewActivity2.Y3() && !filePreviewActivity2.X3()) {
                            i2 = 4;
                        }
                        imageView.setVisibility(i2);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
