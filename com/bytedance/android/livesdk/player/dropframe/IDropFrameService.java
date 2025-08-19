package com.bytedance.android.livesdk.player.dropframe;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.player.dropframe.DropFrameServiceImpl")
/* loaded from: classes16.dex */
public interface IDropFrameService extends IService {
    void init();

    void setDropFrame(int i, int i2, int i3);
}
