package com.ss.android.ugc.aweme.im.streak.fake.net;

import X.C15NO;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes54.dex */
public final class FakeFlameReportBody extends BaseResponse {

    @SerializedName("conversation_id")
    public final String a;

    @SerializedName("conversation_short_id")
    public final Long b;

    @SerializedName("trigger_time")
    public final long c;

    @SerializedName("use_new_flame_protocol")
    public final Boolean d;

    @SerializedName("fake_flame_infos")
    public final List<C15NO> e;

    public FakeFlameReportBody(String str, Long l, long j, Boolean bool, List<C15NO> list) {
        this.a = str;
        this.b = l;
        this.c = j;
        this.d = bool;
        this.e = list;
    }
}
