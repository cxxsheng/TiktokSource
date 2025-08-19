package com.bytedance.android.livesdk.player.roisr;

import android.graphics.RectF;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;

@ServiceLookup("com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl")
/* loaded from: classes16.dex */
public interface IRoiSrService extends IService {
    void forceClose(boolean z);

    void init();

    void update(ILivePlayerClient iLivePlayerClient, boolean z, RectF rectF);

    void update(ILivePlayerClient iLivePlayerClient, boolean z, RectF rectF, Long l);
}
