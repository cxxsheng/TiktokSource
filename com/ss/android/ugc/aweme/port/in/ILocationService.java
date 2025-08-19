package com.ss.android.ugc.aweme.port.in;

import X.C1A0Q;
import X.C1A0U;
import X.C1A0W;
import X.C1A0X;
import android.content.Context;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;

/* loaded from: classes47.dex */
public interface ILocationService extends C1A0W {
    @Override // X.C1A0W
    /* synthetic */ boolean checkLocationPermission();

    /* synthetic */ boolean checkLocationSystemPermission();

    /* synthetic */ String getCurrentCityCode();

    /* synthetic */ AVLocationBundle getLocation(Context context, Cert cert);

    /* synthetic */ void getLocationAsynchronously(Context context, C1A0U c1a0u, Cert cert);

    /* synthetic */ String getLocationString(Cert cert);

    String getRegion();

    /* synthetic */ void requestLocationPermission(Context context, C1A0X c1a0x, Cert cert);

    /* synthetic */ void reverseLocationToPoiInfo(double d, double d2, Cert cert, C1A0Q c1a0q);

    /* synthetic */ void tryRefreshLocation(Cert cert);
}
