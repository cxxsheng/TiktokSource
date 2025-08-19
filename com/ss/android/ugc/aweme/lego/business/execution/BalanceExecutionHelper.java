package com.ss.android.ugc.aweme.lego.business.execution;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecution;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalDefault;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType1;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BalanceExecutionHelper {
    public static final BalanceExecutionHelper INSTANCE = new BalanceExecutionHelper();
    public static final SchedulerDynamic UNKNOWN_BALANCE = new SchedulerDynamic() { // from class: com.ss.android.ugc.aweme.lego.business.execution.BalanceExecutionHelper$UNKNOWN_BALANCE$1
        @Override // com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic
        public final void transform(long j, SchedulerResult schedulerResult) {
            Intrinsics.checkNotNullParameter(schedulerResult, "<unused var>");
        }
    };
    public static final Lazy configMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(989));

    private final ConcurrentHashMap<String, SchedulerDynamic> getConfigMap() {
        return (ConcurrentHashMap) configMap$delegate.getValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        updateConfig(BalanceExecutionNormalHighType1.INSTANCE.config(), linkedHashSet);
        updateConfig(BalanceExecutionNormalHighType0.INSTANCE.config(), linkedHashSet);
        updateConfig(BalanceExecutionNormalDefault.INSTANCE.config(), linkedHashSet);
        updateConfig(BalanceExecutionNormalLow.INSTANCE.config(), linkedHashSet);
        Keva repoNameForW = TaskScheduleConfig.INSTANCE.getRepoNameForW();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        repoNameForW.storeStringArray("balance_execution_ids", (String[]) arrayList.toArray(new String[0]));
    }

    public final SchedulerDynamic getSchedulerDynamic(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SchedulerDynamic schedulerDynamic = getConfigMap().get(id);
        if (Intrinsics.areEqual(schedulerDynamic, UNKNOWN_BALANCE)) {
            SchedulerBalanceImpl schedulerBalanceImpl = new SchedulerBalanceImpl(id);
            getConfigMap().put(id, schedulerBalanceImpl);
            return schedulerBalanceImpl;
        }
        return schedulerDynamic;
    }

    private final void updateConfig(BalanceExecution balanceExecution, Set<Integer> set) {
        if (balanceExecution.getId() > 0) {
            set.add(Integer.valueOf(balanceExecution.getId()));
            Keva repoNameForW = TaskScheduleConfig.INSTANCE.getRepoNameForW();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(balanceExecution.getId());
            sb.append("_balance_i_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb), balanceExecution.getImmediatelyWeightHigh());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(balanceExecution.getId());
            sb2.append("_balance_i_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb2), balanceExecution.getImmediatelyWeightNormal());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(balanceExecution.getId());
            sb3.append("_balance_i_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb3), balanceExecution.getImmediatelyWeightLow());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(balanceExecution.getId());
            sb4.append("_balance_h_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb4), balanceExecution.getNormalHighWeightHigh());
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(balanceExecution.getId());
            sb5.append("_balance_h_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb5), balanceExecution.getNormalHighWeightNormal());
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(balanceExecution.getId());
            sb6.append("_balance_h_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb6), balanceExecution.getNormalHighWeightLow());
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(balanceExecution.getId());
            sb7.append("_balance_t1_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb7), balanceExecution.getNormalHighType1WeightHigh());
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(balanceExecution.getId());
            sb8.append("_balance_t1_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb8), balanceExecution.getNormalHighType1WeightNormal());
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(balanceExecution.getId());
            sb9.append("_balance_t1_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb9), balanceExecution.getNormalHighType1WeightLow());
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(balanceExecution.getId());
            sb10.append("_balance_t0_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb10), balanceExecution.getNormalHighType0WeightHigh());
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(balanceExecution.getId());
            sb11.append("_balance_t0_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb11), balanceExecution.getNormalHighType0WeightNormal());
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(balanceExecution.getId());
            sb12.append("_balance_t0_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb12), balanceExecution.getNormalHighType0WeightLow());
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(balanceExecution.getId());
            sb13.append("_balance_d_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb13), balanceExecution.getNormalDefaultWeightHigh());
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(balanceExecution.getId());
            sb14.append("_balance_d_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb14), balanceExecution.getNormalDefaultWeightNormal());
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(balanceExecution.getId());
            sb15.append("_balance_d_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb15), balanceExecution.getNormalDefaultWeightLow());
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append(balanceExecution.getId());
            sb16.append("_balance_l_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb16), balanceExecution.getNormalLowWeightHigh());
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append(balanceExecution.getId());
            sb17.append("_balance_l_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb17), balanceExecution.getNormalLowWeightNormal());
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append(balanceExecution.getId());
            sb18.append("_balance_l_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb18), balanceExecution.getNormalLowWeightLow());
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append(balanceExecution.getId());
            sb19.append("_balance_w_h");
            repoNameForW.storeDouble(StringBuilderCache.release(sb19), balanceExecution.getWeightHigh());
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append(balanceExecution.getId());
            sb20.append("_balance_w_n");
            repoNameForW.storeDouble(StringBuilderCache.release(sb20), balanceExecution.getWeightNormal());
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append(balanceExecution.getId());
            sb21.append("_balance_w_l");
            repoNameForW.storeDouble(StringBuilderCache.release(sb21), balanceExecution.getWeightLow());
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append(balanceExecution.getId());
            sb22.append("_balance_min");
            repoNameForW.storeLong(StringBuilderCache.release(sb22), balanceExecution.getMin());
            StringBuilder sb23 = StringBuilderCache.get();
            sb23.append(balanceExecution.getId());
            sb23.append("_balance_max");
            repoNameForW.storeLong(StringBuilderCache.release(sb23), balanceExecution.getMax());
            StringBuilder sb24 = StringBuilderCache.get();
            sb24.append(balanceExecution.getId());
            sb24.append("_balance_expiration");
            repoNameForW.storeLong(StringBuilderCache.release(sb24), balanceExecution.getExpiration());
        }
    }
}
