package com.bytedance.iesgurd.model;

import X.C1560200qat;
import com.bytedance.iesgurd.core.ReqType;
import com.coremedia.iso.boxes.AuthorBox;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes26.dex */
public class RequestBodyBase {

    @SerializedName(AuthorBox.TYPE)
    public final Auth auth;

    @SerializedName("common")
    public final Common common;

    @SerializedName("custom")
    public final Map<String, Map<String, String>> custom;

    @SerializedName("req_info")
    public final ReqInfo reqInfo;

    public static final class Auth {

        @SerializedName("random")
        public final String random = String.valueOf(System.currentTimeMillis() / 1000);

        @SerializedName("sign")
        public String sign = "x_gecko_sign_placeholder";

        public final String getRandom() {
            return this.random;
        }

        public final String getSign() {
            return this.sign;
        }

        public final void setSign(String str) {
            this.sign = str;
        }
    }

    public static final class ReqInfo {

        @SerializedName("is_retry")
        public boolean isRetry;

        @SerializedName("req_type")
        public ReqType reqType = ReqType.NORMAL;

        @SerializedName("sync_task_id")
        public int syncTaskId;

        @SerializedName("business_tag")
        public String tag;

        public final ReqType getReqType() {
            return this.reqType;
        }

        public final int getSyncTaskId() {
            return this.syncTaskId;
        }

        public final String getTag() {
            return this.tag;
        }

        public final boolean isRetry() {
            return this.isRetry;
        }

        public final void setReqType(ReqType reqType) {
            this.reqType = reqType;
        }

        public final void setRetry(boolean z) {
            this.isRetry = z;
        }

        public final void setSyncTaskId(int i) {
            this.syncTaskId = i;
        }

        public final void setTag(String str) {
            this.tag = str;
        }
    }

    public final Auth getAuth() {
        return this.auth;
    }

    public final Common getCommon() {
        return this.common;
    }

    public final Map<String, Map<String, String>> getCustom() {
        return this.custom;
    }

    public final ReqInfo getReqInfo() {
        return this.reqInfo;
    }

    public final ReqType getReqType() {
        return this.reqInfo.getReqType();
    }

    public RequestBodyBase(ReqType reqType) {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        this.common = C1560200qat.LJ;
        ReqInfo reqInfo = new ReqInfo();
        this.reqInfo = reqInfo;
        this.custom = new HashMap();
        this.auth = new Auth();
        reqInfo.setReqType(reqType);
    }
}
