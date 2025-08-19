package com.monitor.cloudmessage.callback;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface ITemplateConsumer extends IConsumerResultCallback {
    String handleTemplateMessage(JSONObject jSONObject);
}
