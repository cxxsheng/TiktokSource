package com.ss.android.ugc.aweme.video.simplayer;

import X.C19948612uf;
import X.C595102Dq;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SmartFeatureImpl implements ISmartFeature {
    @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature
    public boolean getIsBackground() {
        return AppMonitor.INSTANCE.isAppBackground();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature
    public String getFeature(String name) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(name, "name");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("static");
        if (c19948612ufLJIIL == null || (objLJFF = c19948612ufLJIIL.LJFF(name, null)) == null) {
            return null;
        }
        return objLJFF.toString();
    }
}
