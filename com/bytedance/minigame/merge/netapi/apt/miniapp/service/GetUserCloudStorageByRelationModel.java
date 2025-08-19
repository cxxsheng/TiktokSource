package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GetUserCloudStorageByRelationModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final String data;
    public final long errno;
    public String errtips;

    @JvmStatic
    public static final GetUserCloudStorageByRelationModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final GetUserCloudStorageByRelationModel parseModel(JSONObject json) throws RespParamError {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            String dataPm = JSONObjectProtectorUtils.getString(json, "data");
            Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
            if (dataPm.length() == 0) {
                throw new RespParamError("server data:data is empty!");
            }
            GetUserCloudStorageByRelationModel getUserCloudStorageByRelationModel = new GetUserCloudStorageByRelationModel(j, dataPm, json);
            getUserCloudStorageByRelationModel.errtips = json.optString("err_tips", null);
            return getUserCloudStorageByRelationModel;
        }
    }

    public GetUserCloudStorageByRelationModel(long j, String data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
