package com.ss.android.ugc.aweme.live.feedpage;

import X.C941220aUX;
import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public class LiveStateResponse extends BaseResponse implements InterfaceC1331780keT {
    public String a;

    @SerializedName("data")
    public C941220aUX b;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.a;
    }

    public final Map<Long, Long> LJJLIIIJLJLI() {
        C941220aUX c941220aUX = this.b;
        if (c941220aUX == null) {
            return new HashMap(0);
        }
        Map<Long, Long> map = c941220aUX.LIZ;
        if (map == null) {
            return new HashMap(0);
        }
        return map;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.a = str;
    }
}
