package com.bytedance.bdp.netapi.apt.strategy.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ImageXCertificateApiModel {
    public static final /* synthetic */ int LIZ = 0;
    public final DataModel data;

    public static final class DataModel {
        public static final /* synthetic */ int LIZ = 0;
        public String accesskeyid;
        public String secretaccesskey;
        public String serviceid;
        public String sessiontoken;

        public DataModel(JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        }
    }

    public ImageXCertificateApiModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
    }
}
