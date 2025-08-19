package com.ss.android.ugc.aweme.im.business.readedpage;

import X.C1706820uPN;
import android.os.SystemClock;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DataCenter {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 702));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(548));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(440));

    public final NextLiveData<C1706820uPN> LIZ() {
        return (NextLiveData) this.LIZJ.getValue();
    }

    public final boolean LIZIZ(int i, Message message, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("up1 uuid = ");
        sb.append(message.getUuid());
        sb.append(" state = ");
        sb.append(i);
        sb.append(" from = ");
        sb.append(from);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (i != 0 && i != 1) {
            IMLog2.LJIIJ(iMModuleTag, "up msg readed status", null);
            CommonExtKt.LJJJJIZL(message);
        } else {
            IMLog.i("updateSpotReadState");
        }
        C1706820uPN value = LIZ().getValue();
        if (value != null && Intrinsics.areEqual(message, value.LIZ)) {
            IMLog2.LJIIJ(iMModuleTag, "vm value == lastsend up state", null);
            value.LIZ = message;
            if (value.LIZIZ <= i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateSpotReadState update state, state: ");
                sb2.append(i);
                IMLog.i(StringBuilderCache.release(sb2));
                NextLiveData<C1706820uPN> nextLiveDataLIZ = LIZ();
                value.LIZIZ = i;
                if (i == 0) {
                    SystemClock.uptimeMillis();
                }
                nextLiveDataLIZ.setValue(value);
            }
            return false;
        }
        IMLog2.LJIIJ(iMModuleTag, "up1 return true", null);
        return true;
    }
}
