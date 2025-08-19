package com.bytedance.bdp.appbase.change;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BreakingChangeService extends ContextService<BdpAppContext> {
    public abstract String getJsBreakingChangeType(String str, String str2);

    public abstract String getNativeBreakingChangeType(String str, String str2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BreakingChangeService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public static /* synthetic */ String getNativeBreakingChangeType$default(BreakingChangeService breakingChangeService, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = "unchanged";
            }
            return breakingChangeService.getNativeBreakingChangeType(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNativeBreakingChangeType");
    }
}
