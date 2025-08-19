package com.ss.android.ugc.aweme.commerce.sdk.hostimpl;

import com.ss.android.ugc.aweme.commerce.service.IECDowngradeStrategyService;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsECDowngradeStrategyDouyin;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class ECDowngradeStrategyDouyinImpl implements IECDowngradeStrategyService {
    public static volatile ECDowngradeStrategyDouyinImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(92));

    public static ECDowngradeStrategyDouyinImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (ECDowngradeStrategyDouyinImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECDowngradeStrategyDouyinImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.IECDowngradeStrategyService
    public final boolean isEcNeedDowngrade() {
        IToolsECDowngradeStrategyDouyin iToolsECDowngradeStrategyDouyin = (IToolsECDowngradeStrategyDouyin) this.LIZ.getValue();
        if (iToolsECDowngradeStrategyDouyin != null) {
            return iToolsECDowngradeStrategyDouyin.isEcNeedDowngrade();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.IECDowngradeStrategyService
    public final boolean isEcNeedDowngradeImmediately() {
        IToolsECDowngradeStrategyDouyin iToolsECDowngradeStrategyDouyin = (IToolsECDowngradeStrategyDouyin) this.LIZ.getValue();
        if (iToolsECDowngradeStrategyDouyin != null) {
            return iToolsECDowngradeStrategyDouyin.isEcNeedDowngradeImmediately();
        }
        return false;
    }
}
