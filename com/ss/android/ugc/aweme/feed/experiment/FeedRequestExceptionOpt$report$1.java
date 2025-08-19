package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FeedRequestExceptionOpt$report$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Throwable $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRequestExceptionOpt$report$1(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runCatchingReport:");
        sb.append(this.$it.getMessage());
        sb.append('=');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(this.$it));
        CrashlyticsWrapper.log("feed_request_exception_opt", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(this.$it);
        Ensure.ensureNotReachHere(this.$it);
        return Unit.INSTANCE;
    }
}
