package com.bytedance.bdp.netapi.apt.meta.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveMetaModel {
    public static final /* synthetic */ int LIZ = 0;
    public final JSONObject _rawJson_;
    public final JSONObject data;

    public LiveMetaModel(JSONObject data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
