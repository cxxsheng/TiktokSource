package com.bytedance.ies.ugc.aweme.novelapi.jsb;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.platform.web.WebPlatform;
import java.util.HashMap;

/* loaded from: classes17.dex */
public final class NovelJSBUtil {
    public static final NovelJSBUtil INSTANCE = new NovelJSBUtil();

    public final void sendGlobalEventToJS(String str, HashMap<String, String> map) {
        if (str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            WebPlatform webPlatform = new WebPlatform();
            if (map == null) {
                map = new HashMap<>();
            }
            EventCenter.enqueueEvent(new Event(str, jCurrentTimeMillis, webPlatform.createXReadableMap(map)));
        }
    }
}
