package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787420wVN;
import X.InterfaceC1778310wGg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.property.EnableDRecordOutputSize;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RecordVideoOutputSizeHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RecordVideoOutputSizeHelper$recordOutputSize$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.bytebench.RecordVideoOutputSizeHelper$recordOutputSize$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C1787420wVN c1787420wVNLIZJ;
            InterfaceC1778310wGg interfaceC1778310wGgLIZ;
            ByteBenchStrategyRecordVideoSizeConfiguration byteBenchStrategyRecordVideoSizeConfiguration;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                T recordOutputSize = 0;
                recordOutputSize = 0;
                recordOutputSize = 0;
                recordOutputSize = 0;
                if (((Boolean) EnableDRecordOutputSize.LIZ.getValue()).booleanValue() && (c1787420wVNLIZJ = C1787420wVN.LIZJ()) != null && (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) != null && (byteBenchStrategyRecordVideoSizeConfiguration = (ByteBenchStrategyRecordVideoSizeConfiguration) interfaceC1778310wGgLIZ.LIZLLL(ByteBenchStrategyRecordVideoSizeConfiguration.class)) != null) {
                    recordOutputSize = byteBenchStrategyRecordVideoSizeConfiguration.getRecordOutputSize();
                }
                callResult.value = recordOutputSize;
            }
            return (String) callScope.getCallResult().value;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RecordVideoOutputSizeHelper$recordOutputSizeDowngradeType$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.property.bytebench.RecordVideoOutputSizeHelper$recordOutputSizeDowngradeType$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            String recordOutputSize;
            InterfaceC1778310wGg interfaceC1778310wGgLIZ;
            ByteBenchStrategyRecordVideoSizeConfiguration byteBenchStrategyRecordVideoSizeConfiguration;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
                String staticRecordOutputSize = null;
                if (c1787420wVNLIZJ != null && (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) != null && (byteBenchStrategyRecordVideoSizeConfiguration = (ByteBenchStrategyRecordVideoSizeConfiguration) interfaceC1778310wGgLIZ.LIZLLL(ByteBenchStrategyRecordVideoSizeConfiguration.class)) != null) {
                    recordOutputSize = byteBenchStrategyRecordVideoSizeConfiguration.getRecordOutputSize();
                    staticRecordOutputSize = byteBenchStrategyRecordVideoSizeConfiguration.getStaticRecordOutputSize();
                } else {
                    recordOutputSize = null;
                }
                callResult.value = Integer.valueOf(!Intrinsics.areEqual(recordOutputSize, staticRecordOutputSize) ? 1 : 0);
            }
            return (Integer) callScope.getCallResult().value;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((RecordVideoOutputSizeHelper$downgradeForEffectPreferUser$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.property.bytebench.RecordVideoOutputSizeHelper$downgradeForEffectPreferUser$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zEquals;
            String strIsDowngradeForEffectPreferUser;
            InterfaceC1778310wGg interfaceC1778310wGgLIZ;
            C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
            RecordVideoSizeDowngradeConfiguration recordVideoSizeDowngradeConfiguration = null;
            if (c1787420wVNLIZJ != null && (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) != null) {
                recordVideoSizeDowngradeConfiguration = (RecordVideoSizeDowngradeConfiguration) interfaceC1778310wGgLIZ.LIZLLL(RecordVideoSizeDowngradeConfiguration.class);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (recordVideoSizeDowngradeConfiguration != null && (strIsDowngradeForEffectPreferUser = recordVideoSizeDowngradeConfiguration.isDowngradeForEffectPreferUser()) != null) {
                    zEquals = strIsDowngradeForEffectPreferUser.equals(ProfileManager.VERSION);
                } else {
                    zEquals = false;
                }
                callResult.value = Boolean.valueOf(zEquals);
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
