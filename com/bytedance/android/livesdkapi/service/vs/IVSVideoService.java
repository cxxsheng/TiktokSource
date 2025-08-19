package com.bytedance.android.livesdkapi.service.vs;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.Map;
import kotlin.Pair;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.vs.cache.VSVideoServiceImp")
/* loaded from: classes34.dex */
public interface IVSVideoService extends IService {
    void deleteCache(String str);

    Boolean enablePreviewPortraitFullScreen();

    String getCachedVideoId(long j);

    Map<String, Pair<String, String>> getLocalVideoPath(String str);

    Boolean isLocalVideoVertical(String str);
}
