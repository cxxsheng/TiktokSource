package com.ss.android.ugc.aweme.download;

import com.ss.android.ugc.aweme.services.download.DuetResourceDownloadListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload3$1", f = "DownloadImageManager.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DownloadImageManager$startDownload3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DuetResourceDownloadListener $duetResourceDownloadListener;
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $outPutDir;
    public final /* synthetic */ String $url;
    public Object L$0;
    public int label;
    public final /* synthetic */ DownloadImageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadImageManager$startDownload3$1(DuetResourceDownloadListener duetResourceDownloadListener, DownloadImageManager downloadImageManager, String str, String str2, String str3, Continuation<? super DownloadImageManager$startDownload3$1> continuation) {
        super(2, continuation);
        this.$duetResourceDownloadListener = duetResourceDownloadListener;
        this.this$0 = downloadImageManager;
        this.$url = str;
        this.$fileName = str2;
        this.$outPutDir = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadImageManager$startDownload3$1(this.$duetResourceDownloadListener, this.this$0, this.$url, this.$fileName, this.$outPutDir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DuetResourceDownloadListener duetResourceDownloadListener;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                duetResourceDownloadListener = (DuetResourceDownloadListener) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            duetResourceDownloadListener = this.$duetResourceDownloadListener;
            if (duetResourceDownloadListener != null) {
                DownloadImageManager downloadImageManager = this.this$0;
                String str = this.$url;
                String str2 = this.$fileName;
                String str3 = this.$outPutDir;
                this.L$0 = duetResourceDownloadListener;
                this.label = 1;
                obj = downloadImageManager.LIZ(str, str2, str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        duetResourceDownloadListener.onDownload((String) obj);
        return Unit.INSTANCE;
    }
}
