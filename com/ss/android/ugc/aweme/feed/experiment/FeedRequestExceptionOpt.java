package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_request_exception_opt")
/* loaded from: classes.dex */
public final class FeedRequestExceptionOpt {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "feed_request_exception_opt", 31744, 0) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (LIZ()) {
            AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedRequestExceptionOpt$optRunInBackground$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    block.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            block.invoke();
        }
    }

    @JvmStatic
    public static final <R> R LIZLLL(Function0<? extends R> block) {
        R rInvoke;
        Intrinsics.checkNotNullParameter(block, "block");
        if (LIZ()) {
            try {
                rInvoke = block.invoke();
                Result.m1866constructorimpl(rInvoke);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.fee71", "rucat2r", "java/lang/Throwable", ProfileManager.VERSION);
                rInvoke = (R) ResultKt.createFailure(th);
                Result.m1866constructorimpl(rInvoke);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(rInvoke);
            if (thM1869exceptionOrNullimpl != null) {
                try {
                    AwemeAdRankUtilsKt.LIZJ(new FeedRequestExceptionOpt$report$1(thM1869exceptionOrNullimpl));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ex.fee71", "rucat2r", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            if (Result.m1872isFailureimpl(rInvoke)) {
                return null;
            }
            return rInvoke;
        }
        return block.invoke();
    }

    @JvmStatic
    public static final <T, R> R LIZJ(T t2, Function1<? super T, ? extends R> block) {
        R rInvoke;
        Intrinsics.checkNotNullParameter(block, "block");
        if (LIZ()) {
            try {
                rInvoke = block.invoke(t2);
                Result.m1866constructorimpl(rInvoke);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.fee71", "rucat2r", "java/lang/Throwable", ProfileManager.VERSION);
                rInvoke = (R) ResultKt.createFailure(th);
                Result.m1866constructorimpl(rInvoke);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(rInvoke);
            if (thM1869exceptionOrNullimpl != null) {
                try {
                    AwemeAdRankUtilsKt.LIZJ(new FeedRequestExceptionOpt$report$1(thM1869exceptionOrNullimpl));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ex.fee71", "rucat2r", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            if (Result.m1872isFailureimpl(rInvoke)) {
                return null;
            }
            return rInvoke;
        }
        return block.invoke(t2);
    }
}
