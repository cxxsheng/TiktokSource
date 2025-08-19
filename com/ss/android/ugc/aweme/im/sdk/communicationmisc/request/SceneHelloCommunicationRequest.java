package com.ss.android.ugc.aweme.im.sdk.communicationmisc.request;

import X.C1867300yaD;
import X.C1867330yaG;
import com.bytedance.keva.Keva;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.ABRecHelloShowNumLimit;
import com.ss.android.ugc.aweme.im.abtest.ImSceneSayHelloConfigureExperiment;
import com.ss.android.ugc.aweme.im.abtest.SettingsRecHelloFrequencyDisable;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.CommunicationScene;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SceneHelloCommunicationRequest extends ICommunicationRequest {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(518));

    @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
    public final C1867330yaG LIZJ() {
        C1867330yaG c1867330yaG = new C1867330yaG();
        Lazy lazy = ImSceneSayHelloConfigureExperiment.LIZ;
        ((Number) ImSceneSayHelloConfigureExperiment.LIZ.getValue()).longValue();
        List<CommunicationScene> list = (List) this.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c1867330yaG.LIZ = list;
        return c1867330yaG;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
    public final boolean LIZ(C1867300yaD communicationRequest) {
        Intrinsics.checkNotNullParameter(communicationRequest, "communicationRequest");
        if (((Boolean) SettingsRecHelloFrequencyDisable.LIZ.getValue()).booleanValue()) {
            return true;
        }
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        Keva kevaLIZJ = ImSceneSayHelloHelper.LIZJ();
        long j = -1;
        if (kevaLIZJ != null) {
            j = kevaLIZJ.getLong("im_say_hello_next_request_time_key", -1L);
        }
        if (System.currentTimeMillis() - (j * 1000) > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0yaE] */
    @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
    public final boolean LIZIZ(C1867300yaD communicationRequest) {
        long j;
        Intrinsics.checkNotNullParameter(communicationRequest, "communicationRequest");
        ?? r7 = new Object() { // from class: X.0yaE

            @SerializedName("last_rec_hello_time")
            public long LIZ = -1;

            @SerializedName("rec_by_response")
            public boolean LIZIZ;

            @SerializedName("stable_show_num_limit")
            public Integer LIZJ;

            public final void LIZIZ() {
                this.LIZIZ = true;
            }

            public final void LIZ(long j2) {
                this.LIZ = j2;
            }

            public final void LIZJ(Integer num) {
                this.LIZJ = num;
            }
        };
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        Keva kevaLIZJ = ImSceneSayHelloHelper.LIZJ();
        long j2 = -1;
        if (kevaLIZJ != null) {
            j = kevaLIZJ.getLong("im_last_say_hello_time_key", -1L);
            if (j != 0) {
            }
            r7.LIZ(j2);
            r7.LIZIZ();
            r7.LIZJ(Integer.valueOf(((Number) ABRecHelloShowNumLimit.LIZ.getValue()).intValue()));
            communicationRequest.LIZLLL(r7);
            return true;
        }
        j = -1;
        j2 = j;
        r7.LIZ(j2);
        r7.LIZIZ();
        r7.LIZJ(Integer.valueOf(((Number) ABRecHelloShowNumLimit.LIZ.getValue()).intValue()));
        communicationRequest.LIZLLL(r7);
        return true;
    }
}
