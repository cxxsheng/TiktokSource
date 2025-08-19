package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class GReporterV2$reportReleaseAweme$1 extends Lambda implements Function0<JSONObject> {
    public final /* synthetic */ long $cacheTimeToNow;
    public final /* synthetic */ int $count;
    public final /* synthetic */ int $reason;
    public final /* synthetic */ int $remainCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GReporterV2$reportReleaseAweme$1(int i, int i2, long j, int i3) {
        super(0);
        this.$count = i;
        this.$reason = i2;
        this.$cacheTimeToNow = j;
        this.$remainCount = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("count", this.$count).put(MiPushCommandMessage.KEY_REASON, this.$reason).put("cached_time_util_now", this.$cacheTimeToNow).put("remain_count", this.$remainCount);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
