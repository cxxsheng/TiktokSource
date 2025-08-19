package com.bytedance.bdp.netapi.apt.meta.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MetaModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public String LIZ;
    public final JSONObject _rawJson_;

    public MetaModel(JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this._rawJson_ = _rawJson_;
    }
}
