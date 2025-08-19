package com.ss.android.ugc.aweme.ad.runtime.depend;

import android.location.Location;
import com.bytedance.android.ad.sdk.api.location.IAdLocationDepend;
import com.ss.android.ugc.aweme.commercialize.ab.EnableLokiRegionCacheAB;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes50.dex */
public final class BDASdkAdLocationDepend implements IAdLocationDepend {
    @Override // com.bytedance.android.ad.sdk.api.location.IAdLocationDepend
    public final Location getLastKnownLocation() {
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.location.IAdLocationDepend
    public final String getRegion() {
        return EnableLokiRegionCacheAB.LIZ(AFLambdaS332S0000000_34.get$arr$(15));
    }
}
