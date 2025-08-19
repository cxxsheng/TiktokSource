package com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2;

import X.C0TEA;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SettingsUseMobTask implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final List<C0TEA> b;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            CreativeMonitorExperiment.LJII("publish_settings_common_mob", new ALambdaS491S0200000_18((C0TEA) it.next(), this, 82));
        }
    }

    public SettingsUseMobTask(String businessName, List<C0TEA> settingsMobData) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(settingsMobData, "settingsMobData");
        this.a = businessName;
        this.b = settingsMobData;
    }
}
