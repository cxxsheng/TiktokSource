package com.bytedance.locallife.aweme.groupon.guesslike.data;

import X.C975320bNX;
import X.InterfaceC975820bOL;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeDitoResponse implements InterfaceC975820bOL {

    @SerializedName("dito_data")
    public final C975320bNX ditoPage;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra logExtra;

    @SerializedName("log_pb")
    public final LogPbBean logPb;
    public final Map<String, String> mParameters = new HashMap();

    @SerializedName("status_code")
    public final int statusCode;

    public final C975320bNX getDitoPage() {
        return this.ditoPage;
    }

    public final Extra getLogExtra() {
        return this.logExtra;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Map<String, String> getMParameters() {
        return this.mParameters;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override // X.InterfaceC975820bOL
    public void setParameters(Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.mParameters.clear();
        this.mParameters.putAll(parameters);
    }
}
