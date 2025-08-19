package com.bytedance.bdp.netapi.apt.meta.service;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BatchGameMetaModel {
    public static final /* synthetic */ int LIZ = 0;
    public final List<String> data;

    public BatchGameMetaModel(List<String> data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
    }
}
