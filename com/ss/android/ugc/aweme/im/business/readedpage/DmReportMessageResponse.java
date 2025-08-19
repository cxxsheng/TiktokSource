package com.ss.android.ugc.aweme.im.business.readedpage;

import X.C1712460uYT;
import Y.AConsumerS121S0100000_34;
import android.os.SystemClock;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS16S0101100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DmReportMessageResponse {
    public static final ConcurrentHashMap<String, C1712460uYT> LIZ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void LIZ(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        Intrinsics.checkNotNullParameter(modifyMsgPropertyMsg, "modifyMsgPropertyMsg");
        C1712460uYT c1712460uYT = LIZ.get(modifyMsgPropertyMsg.getClientMessageId());
        if (c1712460uYT == null) {
            return;
        }
        Single.just(c1712460uYT).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS16S0101100_34(i, SystemClock.uptimeMillis() - c1712460uYT.LIZJ, modifyMsgPropertyMsg, 1), 71), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(202), 71));
    }
}
