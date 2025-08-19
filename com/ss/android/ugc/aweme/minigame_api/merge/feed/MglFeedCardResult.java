package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MglFeedCardResult {
    public int code;
    public String errMsg;
    public int errNo;
    public int feedCount;
    public JSONObject originData;
    public String schema;
    public int showNum;

    public final MglFeedCardResult copy(int i, int i2, String errMsg, JSONObject jSONObject, String str, int i3, int i4) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return new MglFeedCardResult(i, i2, errMsg, jSONObject, str, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MglFeedCardResult)) {
            return false;
        }
        MglFeedCardResult mglFeedCardResult = (MglFeedCardResult) obj;
        return this.code == mglFeedCardResult.code && this.errNo == mglFeedCardResult.errNo && Intrinsics.areEqual(this.errMsg, mglFeedCardResult.errMsg) && Intrinsics.areEqual(this.originData, mglFeedCardResult.originData) && Intrinsics.areEqual(this.schema, mglFeedCardResult.schema) && this.feedCount == mglFeedCardResult.feedCount && this.showNum == mglFeedCardResult.showNum;
    }

    public int hashCode() {
        int iHashCode = ((((this.code * 31) + this.errNo) * 31) + this.errMsg.hashCode()) * 31;
        JSONObject jSONObject = this.originData;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.schema;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.feedCount) * 31) + this.showNum;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MglFeedCardResult(code=");
        sb.append(this.code);
        sb.append(", errNo=");
        sb.append(this.errNo);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(", originData=");
        sb.append(this.originData);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", feedCount=");
        sb.append(this.feedCount);
        sb.append(", showNum=");
        sb.append(this.showNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getErrNo() {
        return this.errNo;
    }

    public final int getFeedCount() {
        return this.feedCount;
    }

    public final JSONObject getOriginData() {
        return this.originData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getShowNum() {
        return this.showNum;
    }

    public MglFeedCardResult() {
        this(0, 0, "", null, null, 0, 0);
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setErrNo(int i) {
        this.errNo = i;
    }

    public final void setFeedCount(int i) {
        this.feedCount = i;
    }

    public final void setOriginData(JSONObject jSONObject) {
        this.originData = jSONObject;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowNum(int i) {
        this.showNum = i;
    }

    public final void setErrMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errMsg = str;
    }

    public MglFeedCardResult(int i, int i2, String errMsg, JSONObject jSONObject, String str, int i3, int i4) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.code = i;
        this.errNo = i2;
        this.errMsg = errMsg;
        this.originData = jSONObject;
        this.schema = str;
        this.feedCount = i3;
        this.showNum = i4;
    }
}
