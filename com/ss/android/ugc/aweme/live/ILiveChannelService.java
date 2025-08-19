package com.ss.android.ugc.aweme.live;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import java.util.Map;

/* loaded from: classes16.dex */
public interface ILiveChannelService {
    void LIZ(Bundle bundle);

    void enterLiveChannel(Context context, Map<String, String> map, String str, Bundle bundle, boolean z, boolean z2, LiveTabForceRefreshStyle liveTabForceRefreshStyle);
}
