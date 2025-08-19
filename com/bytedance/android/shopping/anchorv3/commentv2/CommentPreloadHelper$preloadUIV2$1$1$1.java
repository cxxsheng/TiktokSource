package com.bytedance.android.shopping.anchorv3.commentv2;

import X.C15UM;
import android.content.Context;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper$preloadUIV2$1$1$1", f = "CommentPreloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class CommentPreloadHelper$preloadUIV2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $layoutId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPreloadHelper$preloadUIV2$1$1$1(Context context, int i, Continuation<? super CommentPreloadHelper$preloadUIV2$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$layoutId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommentPreloadHelper$preloadUIV2$1$1$1(this.$context, this.$layoutId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                return ((ConcurrentHashMap) CommentPreloadHelper.LIZ.getValue()).put(Boxing.boxInt(this.$layoutId), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.$context).cloneInContext(this.$context), this.$layoutId, new FrameLayout(this.$context), false));
            } catch (InflateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.CommentPreloadHelper$preloadUIV2$1$1$1", "invokeSuspend", "android/view/InflateException", ProfileManager.VERSION);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentPreloadHelper");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadUIV2-");
                sb.append(e.getMessage());
                eCLoggerTag.e(StringBuilderCache.release(sb), e);
                ECExceptionMonitor.ensureNotReachHere(e);
                C15UM c15um = C15UM.LIZ;
                Context context = this.$context;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                c15um.getClass();
                C15UM.LJIIJJI(1, context, message);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
