package com.bytedance.bdp.serviceapi.hostimpl.facialverify;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.HashMap;

/* loaded from: classes3.dex */
public interface BdpFacialVerifyService extends IBdpService {
    void startFaceLive(Activity activity, HashMap<String, String> map, FaceLiveCallback faceLiveCallback);
}
