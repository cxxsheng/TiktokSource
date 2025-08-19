package com.ss.android.ugc.aweme.bizlogic.follow.remindback;

import X.C0G0B;
import X.C1212670hYM;
import X.C19316110aq;
import X.C382420EsH;
import X.C430501fA;
import Y.AConsumerS125S0100000_38;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RemindFollowBackManager {
    public static final RemindFollowBackManager LIZ = new RemindFollowBackManager();

    public final boolean LIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && C430501fA.LIZIZ(str) < ((Number) RemindFollowBackSameUserMaxTimes.LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            int iLIZIZ = C430501fA.LIZIZ(str);
            Keva kevaLIZ = C430501fA.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_remind_times");
            kevaLIZ.storeInt(StringBuilderCache.release(sb), iLIZIZ + 1);
        }
    }

    public final void LIZJ(C19316110aq param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestRemindFollowBack: toUserId=");
        sb.append(param.LIZ);
        sb.append(", postScript=");
        sb.append(param.LIZIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("FamiliarRemindFollowBack", msg);
        String str = param.LIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            String str2 = param.LIZIZ;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                C430501fA.LIZ().storeString("postscript", str2);
            }
            C0G0B.LIZ(((RemindFollowBackApi) C382420EsH.LIZIZ.create(RemindFollowBackApi.class)).remind(str, param.LIZIZ, 901, param.LIZJ)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(param, 125), 18), new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(param, 104), 18));
            return;
        }
        C1212670hYM.LIZIZ("uid is blank!");
    }
}
