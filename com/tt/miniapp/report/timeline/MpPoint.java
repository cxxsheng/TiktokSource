package com.tt.miniapp.report.timeline;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MpPoint {
    public static final Companion Companion = new Companion();
    public final long cpuTime;
    public final Lazy extra$delegate;
    public final String name;
    public final boolean serializeCpuTime;
    public final long timestamp;
    public final int type;

    public static final class Companion {
    }

    public final JSONObject getExtra() {
        return (JSONObject) this.extra$delegate.getValue();
    }

    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJSON());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJSON().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.name);
            jSONObject.put("timestamp", this.timestamp);
            if (this.serializeCpuTime) {
                JSONObject extra = getExtra();
                Iterator<String> itKeys = getExtra().keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "extra.keys()");
                JSONObject jSONObject2 = new JSONObject(extra, (String[]) SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence(itKeys)).toArray(new String[0]));
                jSONObject2.put("cpu_time", this.cpuTime);
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                return jSONObject;
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, getExtra());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ti.mpp", "tjson", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("MpPoint", "", e);
            return jSONObject;
        }
    }

    public MpPoint(String name, int i, long j, long j2, Callable<JSONObject> callable, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.type = i;
        this.timestamp = j;
        this.cpuTime = j2;
        this.serializeCpuTime = z;
        this.extra$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(callable, (Callable<JSONObject>) 563));
    }
}
