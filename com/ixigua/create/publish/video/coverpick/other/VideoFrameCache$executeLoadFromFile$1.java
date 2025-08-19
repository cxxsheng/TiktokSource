package com.ixigua.create.publish.video.coverpick.other;

import X.C0LW6;
import X.C2317371Fga;
import X.C548240LVj;
import X.C548330LVs;
import android.app.Application;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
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

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.VideoFrameCache$executeLoadFromFile$1", f = "VideoFrameCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VideoFrameCache$executeLoadFromFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ VideoFrameCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameCache$executeLoadFromFile$1(VideoFrameCache videoFrameCache, Continuation<? super VideoFrameCache$executeLoadFromFile$1> continuation) {
        super(2, continuation);
        this.this$0 = videoFrameCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoFrameCache$executeLoadFromFile$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C548240LVj c548240LVj;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            while (true) {
                VideoFrameCache videoFrameCache = this.this$0;
                synchronized (videoFrameCache.e) {
                    C548240LVj c548240LVjPoll = videoFrameCache.e.poll();
                    if (c548240LVjPoll == null) {
                        videoFrameCache.f--;
                    }
                    c548240LVj = c548240LVjPoll;
                }
                if (c548240LVj == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.getClass();
                C548330LVs c548330LVsLIZ = C0LW6.LIZ();
                if (c548330LVsLIZ != null) {
                    Application application = C2317371Fga.LIZ;
                    String path = c548240LVj.LIZIZ;
                    Intrinsics.checkNotNullParameter(path, "path");
                    if (application != null && c548330LVsLIZ.LIZ != 0 && c548330LVsLIZ.LIZIZ != 0 && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path)) != null) {
                        this.this$0.LIZ(c548240LVj.LIZ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    }
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
