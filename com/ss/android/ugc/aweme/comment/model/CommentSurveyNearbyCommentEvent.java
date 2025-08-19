package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentSurveyNearbyCommentEvent implements IEvent {
    public final String name;
    public final JSONObject params;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.params;
    }

    public CommentSurveyNearbyCommentEvent(String rawData) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.name = "nearbyCid";
        this.params = new JSONObject(rawData);
    }
}
