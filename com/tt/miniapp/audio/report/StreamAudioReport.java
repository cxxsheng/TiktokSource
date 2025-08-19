package com.tt.miniapp.audio.report;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class StreamAudioReport {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Lazy pageTimeline$delegate;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final PageTimeline getPageTimeline() {
        return (PageTimeline) this.pageTimeline$delegate.getValue();
    }

    public StreamAudioReport(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.pageTimeline$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 402));
    }

    public final void reportCreate(Integer num) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "audioId", num);
        companion.safePutObj(jSONObject, "type", "create");
        diagnosePointEvent(jSONObject);
    }

    public final void reportDestroy(Integer num) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "audioId", num);
        companion.safePutObj(jSONObject, "type", "destroy");
        diagnosePointEvent(jSONObject);
    }

    private final void diagnosePointEvent(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject2, "name", "na_api_stream_audio");
        companion.safePutObj(jSONObject2, "timestamp", Long.valueOf(System.currentTimeMillis()));
        companion.safePutObj(jSONObject2, "collectName", "diagnose_point");
        companion.safePutObj(jSONObject2, "param", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        companion.safePutObj(jSONObject3, "na_diagnose_type", "feedback");
        companion.safePutObj(jSONObject2, "common", jSONObject3);
        getPageTimeline().diagnosePointEvent(getPageTimeline().getCurRouteId(), jSONObject2);
    }

    public final void reportSetState(Integer num, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject2, "audioId", num);
        companion.safePutObj(jSONObject2, "type", "setState");
        companion.safePutObj(jSONObject2, "state", jSONObject);
        diagnosePointEvent(jSONObject2);
    }

    public final void reportStateChange(Integer num, String state, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "audioId", num);
        companion.safePutObj(jSONObject, "type", "onStateChange");
        companion.safePutObj(jSONObject, "state", state);
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                JsonUtils.Companion.safePutObj(jSONObject, entry.getKey(), entry.getValue());
            }
        }
        diagnosePointEvent(jSONObject);
    }

    public final void reportAddAudio(Integer num, boolean z, int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "audioId", num);
        companion.safePutObj(jSONObject, "type", "addAudioData");
        companion.safePutObj(jSONObject, "enableSizeLimit", Boolean.valueOf(z));
        companion.safePutObj(jSONObject, "dataSize", Integer.valueOf(i));
        companion.safePutObj(jSONObject, "totalDataSize", Integer.valueOf(i2));
        companion.safePutObj(jSONObject, "dataLimit", Integer.valueOf(i3));
        companion.safePutObj(jSONObject, "totalDataLimit", Integer.valueOf(i4));
        diagnosePointEvent(jSONObject);
    }
}
