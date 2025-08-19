package com.ss.android.ugc.aweme.ml.video.channel.newarch.data;

import X.C1B4R;
import X.C2186041AaF;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DataProcessManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(469));

    public static void LIZ(List awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 644));
    }

    public static void LIZIZ(List awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 645));
    }

    public static void LIZJ(List awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 646));
    }

    public static void LIZLLL(ProcessType processType, List awemes) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        if (processType == ProcessType.REPLACE) {
            LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 647));
        } else {
            if (processType != ProcessType.APPEND) {
                return;
            }
            LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 648));
        }
    }

    public static void LJ(RequestType requestType, List awemes) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        if (requestType == RequestType.REFRESH) {
            LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 649));
        } else {
            if (requestType != RequestType.LOAD_MORE) {
                return;
            }
            LJFF(awemes, new ALambdaS930S0100000_46(awemes, (List<C2186041AaF>) 650));
        }
    }

    public static void LJFF(List list, Function1 function1) {
        int size = list.size();
        for (Object obj : (List) LIZ.getValue()) {
            if (obj != null) {
                function1.invoke(obj);
            }
        }
        C1B4R.LIZLLL = list.size() - size;
    }
}
