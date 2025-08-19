package com.ss.android.ugc.aweme.sticker.handler;

import X.C533280Kp1;
import X.C539780KzV;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1", f = "EffectUGCDataHandler.kt", i = {}, l = {177, 181}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $uid;
    public int label;
    public final /* synthetic */ EffectUGCDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1(EffectUGCDataHandler effectUGCDataHandler, String str, Continuation<? super EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1> continuation) {
        super(2, continuation);
        this.this$0 = effectUGCDataHandler;
        this.$uid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectUGCDataHandler$handleAvatarRequest$1$resultPath$1(this.this$0, this.$uid, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            EffectUGCDownloader effectUGCDownloader = (EffectUGCDownloader) this.this$0.i.getValue();
            String str = this.$uid;
            Intrinsics.checkNotNull(str);
            this.label = 1;
            obj = effectUGCDownloader.LIZLLL(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = (String) obj;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            EffectUGCDataHandler effectUGCDataHandler = this.this$0;
            this.label = 2;
            effectUGCDataHandler.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C539780KzV c539780KzV = C533280Kp1.LIZ;
            FileUrlModel fileUrlModel = new FileUrlModel(0, CollectionsKt__CollectionsKt.arrayListOf(str2));
            Bundle bundle = new Bundle();
            bundle.putInt("parse_query", 1);
            C533280Kp1.LIZ(fileUrlModel, bundle, new DownloadCallback() { // from class: X.0KoN
                @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                public final void onProgress(int i2) {
                }

                @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                public final void onFailed(Throwable throwable, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    C970540bFp c970540bFp = C970540bFp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download UserAvatar onFailed, cause = ");
                    sb.append(throwable);
                    C1G59.LJI(c970540bFp, StringBuilderCache.release(sb));
                    Continuation<String> continuation = safeContinuation;
                    Result.m1866constructorimpl("");
                    continuation.resumeWith("");
                }

                @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                public final void onSuccess(String filePath, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    C970540bFp c970540bFp = C970540bFp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download UserAvatar onSuccess, path = ");
                    sb.append(filePath);
                    C1G59.LJIILIIL(c970540bFp, StringBuilderCache.release(sb));
                    if (FileUtils.LIZJ(filePath)) {
                        Continuation<String> continuation = safeContinuation;
                        Result.m1866constructorimpl(filePath);
                        continuation.resumeWith(filePath);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download avatar failed! path = ");
                    sb2.append(filePath);
                    C1G59.LJI(c970540bFp, StringBuilderCache.release(sb2));
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl("");
                    continuation2.resumeWith("");
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj != coroutine_suspended) {
                return obj;
            }
            return coroutine_suspended;
        }
        return null;
    }
}
