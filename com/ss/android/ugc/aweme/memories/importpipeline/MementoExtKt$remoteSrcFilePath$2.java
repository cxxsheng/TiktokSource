package com.ss.android.ugc.aweme.memories.importpipeline;

import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.importpipeline.MementoExtKt$remoteSrcFilePath$2", f = "MementoExt.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MementoExtKt$remoteSrcFilePath$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ Memento $this_remoteSrcFilePath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MementoExtKt$remoteSrcFilePath$2(Memento memento, Continuation<? super MementoExtKt$remoteSrcFilePath$2> continuation) {
        super(2, continuation);
        this.$this_remoteSrcFilePath = memento;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MementoExtKt$remoteSrcFilePath$2(this.$this_remoteSrcFilePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MemoriesDownloader memoriesDownloader = new MemoriesDownloader();
            Memento memento = this.$this_remoteSrcFilePath;
            this.label = 1;
            obj = memoriesDownloader.LIZIZ(memento, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            this.$this_remoteSrcFilePath.setDownloadedCacheFile(str);
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
