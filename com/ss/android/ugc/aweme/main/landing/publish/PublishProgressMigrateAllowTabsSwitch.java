package com.ss.android.ugc.aweme.main.landing.publish;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("publish_progress_migrate_allow_tabs_switch")
/* loaded from: classes.dex */
public final class PublishProgressMigrateAllowTabsSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PublishProgressMigrateAllowTabsSwitch$whiteList$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.main.landing.publish.PublishProgressMigrateAllowTabsSwitch$whiteList$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = ABManager.getInstance().getStringValue(true, "publish_progress_migrate_allow_tabs_switch", 31744, "");
            }
            return (String) callScope.getCallResult().value;
        }
    });
}
