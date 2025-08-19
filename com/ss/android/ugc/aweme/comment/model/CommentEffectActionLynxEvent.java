package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentEffectActionLynxEvent implements IEvent {
    public final String name = "videoControl";
    public final JSONObject params;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.params;
    }

    public CommentEffectActionLynxEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", "stop");
        this.params = jSONObject;
    }
}
