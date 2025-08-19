package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoteValidateModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final long errno;
    public String errtips;
    public final long result;
    public String toast;

    @JvmStatic
    public static final RemoteValidateModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final RemoteValidateModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            RemoteValidateModel remoteValidateModel = new RemoteValidateModel(JSONObjectProtectorUtils.getLong(json, "err_no"), JSONObjectProtectorUtils.getLong(json, "result"), json);
            remoteValidateModel.errtips = json.optString("err_tips", null);
            remoteValidateModel.toast = json.optString("toast", null);
            return remoteValidateModel;
        }
    }

    public RemoteValidateModel(long j, long j2, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.result = j2;
        this._rawJson_ = _rawJson_;
    }
}
