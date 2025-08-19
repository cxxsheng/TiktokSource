package com.bytedance.android.shopping.orderlist.common.utils;

import X.C08KY;
import X.C0E2S;
import X.C0E2T;
import X.C0E2U;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS101S0201000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonViewUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static C0E2T LIZ(final String str, final String str2, final Function0 function0) {
        return C0E2S.LIZ(str2, new Function2<C0E2U, Object, Unit>() { // from class: com.bytedance.android.shopping.orderlist.common.utils.OrderCommonViewUtils$getInflateTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C0E2U c0e2u, Object obj) {
                Object objCreateFailure;
                String message;
                C0E2U c0e2u2 = c0e2u;
                try {
                    function0.invoke();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.com.ut.OrderCommonViewUtils$getInflateTask$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append('-');
                    sb.append(str2);
                    sb.append('-');
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        message = thM1869exceptionOrNullimpl.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    OrderCommonErrorMonitorKt.LIZ(null, "CRASH", sb.toString(), MapsKt__MapsKt.emptyMap());
                    if (c0e2u2 != null) {
                        c0e2u2.LIZ(null);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(InflaterPriority priority, String tag, Context context, int i, ViewGroup root) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        int i2 = C08KY.LIZ[priority.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    C0E2S.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0E2U[]{LIZ(tag, "ContextInflateExt", new ALambdaS101S0201000_7(context, i, root, 7)), LIZ(tag, "OriginInflater", new ALambdaS101S0201000_7(context, i, root, 8)), LIZ(tag, "AsyncInflater", new ALambdaS101S0201000_7(context, i, root, 9))}));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C0E2S.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0E2U[]{LIZ(tag, "AsyncInflater", new ALambdaS101S0201000_7(context, i, root, 4)), LIZ(tag, "OriginInflater", new ALambdaS101S0201000_7(context, i, root, 5)), LIZ(tag, "ContextInflateExt", new ALambdaS101S0201000_7(context, i, root, 6))}));
            return;
        }
        C0E2S.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0E2U[]{LIZ(tag, "OriginInflater", new ALambdaS101S0201000_7(context, i, root, 1)), LIZ(tag, "AsyncInflater", new ALambdaS101S0201000_7(context, i, root, 2)), LIZ(tag, "ContextInflateExt", new ALambdaS101S0201000_7(context, i, root, 3))}));
    }
}
