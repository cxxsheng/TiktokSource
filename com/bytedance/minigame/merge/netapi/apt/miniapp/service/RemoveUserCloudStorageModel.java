package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoveUserCloudStorageModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final long errno;
    public String errtips;

    @JvmStatic
    public static final RemoveUserCloudStorageModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final RemoveUserCloudStorageModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            RemoveUserCloudStorageModel removeUserCloudStorageModel = new RemoveUserCloudStorageModel(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
            removeUserCloudStorageModel.errtips = json.optString("err_tips", null);
            return removeUserCloudStorageModel;
        }
    }

    public RemoveUserCloudStorageModel(long j, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this._rawJson_ = _rawJson_;
    }
}
