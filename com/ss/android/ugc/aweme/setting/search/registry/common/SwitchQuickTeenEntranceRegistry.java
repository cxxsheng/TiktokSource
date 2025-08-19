package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import X.C855730Xaq;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchQuickTeenEntranceRegistry extends AbstractC761502rS {
    public static volatile SwitchQuickTeenEntranceRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchQuickTeenEntranceRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchQuickTeenEntranceRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchQuickTeenEntranceRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public SwitchQuickTeenEntranceRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117ee5);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_quick_teen_entrance";
        this.LIZLLL = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean z = false;
        if (C855730Xaq.LIZJ.LIZ(0, "quick_teen_switch_open_show") == 1) {
            z = true;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
