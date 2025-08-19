package com.bytedance.android.xrsdk.api.model;

import X.C1821260xNx;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrXtmMsgModel {
    public Object content;
    public String msg_id;
    public int msg_type;
    public String sec_uid;
    public Long user_id;

    public final XrXtmMsgModel copy(Long l, String str, String str2, int i, Object obj) {
        return new XrXtmMsgModel(l, str, str2, i, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrXtmMsgModel)) {
            return false;
        }
        XrXtmMsgModel xrXtmMsgModel = (XrXtmMsgModel) obj;
        return Intrinsics.areEqual(this.user_id, xrXtmMsgModel.user_id) && Intrinsics.areEqual(this.sec_uid, xrXtmMsgModel.sec_uid) && Intrinsics.areEqual(this.msg_id, xrXtmMsgModel.msg_id) && this.msg_type == xrXtmMsgModel.msg_type && Intrinsics.areEqual(this.content, xrXtmMsgModel.content);
    }

    public int hashCode() {
        Long l = this.user_id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.sec_uid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.msg_id;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.msg_type) * 31;
        Object obj = this.content;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrXtmMsgModel(user_id=");
        sb.append(this.user_id);
        sb.append(", sec_uid=");
        sb.append(this.sec_uid);
        sb.append(", msg_id=");
        sb.append(this.msg_id);
        sb.append(", msg_type=");
        sb.append(this.msg_type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object getContent() {
        return this.content;
    }

    public final String getMsg_id() {
        return this.msg_id;
    }

    public final int getMsg_type() {
        return this.msg_type;
    }

    public final String getSec_uid() {
        return this.sec_uid;
    }

    public final Long getUser_id() {
        return this.user_id;
    }

    public final C1821260xNx toChatMsgModel() {
        return new C1821260xNx(this.user_id, this.sec_uid, null, -1L, this.msg_type, this.content, null, 964);
    }

    public final void setContent(Object obj) {
        this.content = obj;
    }

    public final void setMsg_id(String str) {
        this.msg_id = str;
    }

    public final void setMsg_type(int i) {
        this.msg_type = i;
    }

    public final void setSec_uid(String str) {
        this.sec_uid = str;
    }

    public final void setUser_id(Long l) {
        this.user_id = l;
    }

    public XrXtmMsgModel(Long l, String str, String str2, int i, Object obj) {
        this.user_id = l;
        this.sec_uid = str;
        this.msg_id = str2;
        this.msg_type = i;
        this.content = obj;
    }
}
