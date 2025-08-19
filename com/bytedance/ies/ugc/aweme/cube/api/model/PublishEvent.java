package com.bytedance.ies.ugc.aweme.cube.api.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes38.dex */
public final class PublishEvent {
    public static final Companion Companion = new Companion();
    public final HashMap<String, Object> content;

    public static final class Companion {
    }

    public final String name() {
        return PublishEventKt.getString(this.content, "eventName");
    }

    public final Map<String, Object> params() {
        return PublishEventKt.getMap(this.content, "params");
    }

    public PublishEvent(HashMap<String, Object> map) {
        this.content = map;
    }
}
