package com.ss.android.ugc.aweme.feed.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedDataOperation {
    public final String business;
    public final String eventType;
    public final String operation;
    public final Map<String, String> params;
    public String result;
    public long startTime;

    public final String getBusiness() {
        return this.business;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final Map<String, String> getParams$common_feed_release() {
        return this.params;
    }

    public final String getResult() {
        return this.result;
    }

    public final void setFail$common_feed_release() {
        setResultInternal("fail");
    }

    public final void setSuccess$common_feed_release() {
        setResultInternal("success");
    }

    public final void setUnKnown$common_feed_release() {
        setResultInternal("unknown");
    }

    public final boolean isSuccess() {
        return Intrinsics.areEqual(this.result, "success");
    }

    public final void start$common_feed_release() {
        this.startTime = System.currentTimeMillis();
        setFail$common_feed_release();
    }

    public final void end$common_feed_release() {
        appendParam("cost", String.valueOf((int) (System.currentTimeMillis() - this.startTime)));
    }

    public final String toBusinessInfo() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.business);
        sb.append('-');
        sb.append(this.operation);
        sb.append('-');
        sb.append(this.eventType);
        return StringBuilderCache.release(sb);
    }

    private final void setResultInternal(String str) {
        this.result = str;
        appendParam("result", str);
    }

    public final void setResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.result = str;
    }

    public final FeedDataOperation appendParam(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.params.put(key, value);
        return this;
    }

    public FeedDataOperation(String operation, String business, String eventType) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.operation = operation;
        this.business = business;
        this.eventType = eventType;
        this.result = "none";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.params = linkedHashMap;
        linkedHashMap.put("business", business);
        linkedHashMap.put("operation", operation);
        linkedHashMap.put("event_type", eventType);
    }
}
