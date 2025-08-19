package com.ss.android.ugc.aweme.openplatform.share.handler;

import X.C0LDP;
import X.C535900KtF;
import X.C537720KwB;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handleCoverPath$1", f = "ShareHandlerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareHandlerImpl$handleCoverPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ShareDataWrapService $wrap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareHandlerImpl$handleCoverPath$1(ShareDataWrapService shareDataWrapService, Continuation<? super ShareHandlerImpl$handleCoverPath$1> continuation) {
        super(2, continuation);
        this.$wrap = shareDataWrapService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareHandlerImpl$handleCoverPath$1(this.$wrap, continuation);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            ShareDataWrapService shareDataWrapService = this.$wrap;
            String str = shareDataWrapService.LIZIZ.LJJJZ;
            if (str != null && str.length() > 0) {
                try {
                    Uri uriLIZJ = C537720KwB.LIZJ(str);
                    if (C537720KwB.LJ(shareDataWrapService.LIZIZ.LIZ, uriLIZJ)) {
                        C0LDP c0ldpLIZLLL = shareDataWrapService.LIZLLL(uriLIZJ);
                        if (c0ldpLIZLLL != null) {
                            shareDataWrapService.LIZIZ.LJJL = c0ldpLIZLLL.LIZ;
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("coverPath file not exist path=");
                        sb.append(str);
                        C535900KtF.LJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.ShareHandlerImpl$handleCoverPath$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZLLL("SHARE_ShareHandlerImpl", e);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleCoverPath time=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C535900KtF.LIZ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
