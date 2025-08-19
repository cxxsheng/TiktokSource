package com.bytedance.novel.novelevent;

import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NovelJsEventSubscriber implements JsEventSubscriber {
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String strMap2json;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        if (params == null || (map = params.toMap()) == null || map.isEmpty() || (strMap2json = Json.INSTANCE.map2json(map)) == null) {
            strMap2json = "{}";
        }
        NovelServiceProxy.LIZ().dispatchNovelJsEvent(jsEvent.getEventName(), strMap2json);
    }
}
