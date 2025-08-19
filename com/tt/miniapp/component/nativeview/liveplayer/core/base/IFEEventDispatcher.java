package com.tt.miniapp.component.nativeview.liveplayer.core.base;

import com.tt.miniapp.component.Event;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface IFEEventDispatcher {
    JSONObject addCommonParams(JSONObject jSONObject);

    void handleEvent(Event event, JSONObject jSONObject);

    void onEvent(Event event);

    public static final class DefaultImpls {
        public static JSONObject addCommonParams(IFEEventDispatcher iFEEventDispatcher, JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            return jsonObject;
        }

        public static void onEvent(IFEEventDispatcher iFEEventDispatcher, Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            iFEEventDispatcher.handleEvent(event, iFEEventDispatcher.addCommonParams(event.toJson(new JSONObject())));
        }
    }
}
