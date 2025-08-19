package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;

@ABKey("balance_execution_normal_high_type0")
/* loaded from: classes21.dex */
public final class BalanceExecutionNormalHighType0 {

    @Group(isDefault = true, value = "默认值")
    public static final BalanceExecution DEFAULT;
    public static final int ID = 96;
    public static final BalanceExecutionNormalHighType0 INSTANCE = new BalanceExecutionNormalHighType0();

    static {
        BalanceExecution balanceExecution = new BalanceExecution();
        balanceExecution.setId(96);
        DEFAULT = balanceExecution;
    }

    public final BalanceExecution config() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return DEFAULT;
        }
        ABManager aBManager = ABManager.getInstance();
        BalanceExecution balanceExecution = DEFAULT;
        BalanceExecution balanceExecution2 = (BalanceExecution) aBManager.getValueSafely(true, "balance_execution_normal_high_type0", 31744, BalanceExecution.class, balanceExecution);
        if (balanceExecution2 != null) {
            balanceExecution2.setId(96);
            return balanceExecution2;
        }
        return balanceExecution;
    }
}
