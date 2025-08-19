package com.minigame.merge.miniapp.report.timeline;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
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
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final Lazy LJFF;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJSON().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.LIZ);
            jSONObject.put("timestamp", this.LIZJ);
            if (this.LJ) {
                JSONObject jSONObject2 = (JSONObject) this.LJFF.getValue();
                Iterator<String> itKeys = ((JSONObject) this.LJFF.getValue()).keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "mExtra.keys()");
                JSONObject jSONObject3 = new JSONObject(jSONObject2, (String[]) SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence(itKeys)).toArray(new String[0]));
                jSONObject3.put("cpu_time", this.LIZLLL);
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject3);
                return jSONObject;
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, this.LJFF.getValue());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.ti.mpp", "tjson", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("MpPoint", "", e);
            return jSONObject;
        }
    }

    public MpPoint(String mName, int i, long j, long j2, Callable<JSONObject> callable, boolean z) {
        Intrinsics.checkNotNullParameter(mName, "mName");
        this.LIZ = mName;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(callable, (Callable<JSONObject>) 84));
    }
}
