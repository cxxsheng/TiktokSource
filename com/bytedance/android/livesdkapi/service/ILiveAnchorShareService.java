package com.bytedance.android.livesdkapi.service;

import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.service.LiveAnchorShareService")
/* loaded from: classes25.dex */
public interface ILiveAnchorShareService extends IService {
    void onMiniAppResume(String str);

    void onMiniAppStop(String str);

    Bundle onShareMiniApp(Bundle bundle);

    void reportEvent(String str, String str2, Map<String, String> map);
}
