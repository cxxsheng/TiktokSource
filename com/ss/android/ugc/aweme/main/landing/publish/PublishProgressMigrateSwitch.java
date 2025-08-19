package com.ss.android.ugc.aweme.main.landing.publish;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("publish_progress_migrate_switch")
/* loaded from: classes.dex */
public final class PublishProgressMigrateSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PublishProgressMigrateSwitch$isOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.main.landing.publish.PublishProgressMigrateSwitch$isOpen$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_progress_migrate_switch", 31744, false));
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
