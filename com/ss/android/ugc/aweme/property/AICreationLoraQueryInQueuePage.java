package com.ss.android.ugc.aweme.property;

import X.C418230GLi;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_creation_lora_query_in_queue_page")
/* loaded from: classes2.dex */
public final class AICreationLoraQueryInQueuePage {

    @Group(isDefault = true, value = "默认")
    public static final C418230GLi LIZ = new C418230GLi(Boolean.FALSE, Boolean.FALSE, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), 60000L);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(388));

    public static long LIZ() {
        Long lLIZJ;
        C418230GLi c418230GLi = (C418230GLi) LIZIZ.getValue();
        if (c418230GLi != null && (lLIZJ = c418230GLi.LIZJ()) != null) {
            return lLIZJ.longValue();
        }
        return 60000L;
    }

    public static long LIZIZ() {
        Long lLIZLLL;
        C418230GLi c418230GLi = (C418230GLi) LIZIZ.getValue();
        if (c418230GLi != null && (lLIZLLL = c418230GLi.LIZLLL()) != null) {
            return lLIZLLL.longValue();
        }
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }
}
