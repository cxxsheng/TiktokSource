package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiCreateRoomRequest {

    @SerializedName("biz_type")
    public final Long biz_type;

    @SerializedName("camera_off")
    public final Integer camera_off;

    @SerializedName("client_id")
    public final String client_id;

    @SerializedName("con_short_id")
    public final long con_short_id;

    @SerializedName("confirmed_code")
    public Integer[] confirmed_code;

    @SerializedName("ext")
    public final String ext;

    @SerializedName("im_user_id_list")
    public final List<Long> im_user_id_list;

    @SerializedName("invite_text")
    public final String invite_text;

    @SerializedName("source")
    public final String source;

    public final MultiCreateRoomRequest copy(String client_id, long j, List<Long> im_user_id_list, Integer num, String source, String invite_text, Long l, String str, Integer[] numArr) {
        Intrinsics.checkNotNullParameter(client_id, "client_id");
        Intrinsics.checkNotNullParameter(im_user_id_list, "im_user_id_list");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(invite_text, "invite_text");
        return new MultiCreateRoomRequest(client_id, j, im_user_id_list, num, source, invite_text, l, str, numArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiCreateRoomRequest)) {
            return false;
        }
        MultiCreateRoomRequest multiCreateRoomRequest = (MultiCreateRoomRequest) obj;
        return Intrinsics.areEqual(this.client_id, multiCreateRoomRequest.client_id) && this.con_short_id == multiCreateRoomRequest.con_short_id && Intrinsics.areEqual(this.im_user_id_list, multiCreateRoomRequest.im_user_id_list) && Intrinsics.areEqual(this.camera_off, multiCreateRoomRequest.camera_off) && Intrinsics.areEqual(this.source, multiCreateRoomRequest.source) && Intrinsics.areEqual(this.invite_text, multiCreateRoomRequest.invite_text) && Intrinsics.areEqual(this.biz_type, multiCreateRoomRequest.biz_type) && Intrinsics.areEqual(this.ext, multiCreateRoomRequest.ext) && Intrinsics.areEqual(this.confirmed_code, multiCreateRoomRequest.confirmed_code);
    }

    public int hashCode() {
        int iHashCode = this.client_id.hashCode() * 31;
        long j = this.con_short_id;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.im_user_id_list.hashCode()) * 31;
        Integer num = this.camera_off;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.source.hashCode()) * 31) + this.invite_text.hashCode()) * 31;
        Long l = this.biz_type;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.ext;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer[] numArr = this.confirmed_code;
        return iHashCode5 + (numArr != null ? Arrays.hashCode(numArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiCreateRoomRequest(client_id=");
        sb.append(this.client_id);
        sb.append(", con_short_id=");
        sb.append(this.con_short_id);
        sb.append(", im_user_id_list=");
        sb.append(this.im_user_id_list);
        sb.append(", camera_off=");
        sb.append(this.camera_off);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", invite_text=");
        sb.append(this.invite_text);
        sb.append(", biz_type=");
        sb.append(this.biz_type);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(", confirmed_code=");
        sb.append(Arrays.toString(this.confirmed_code));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getBiz_type() {
        return this.biz_type;
    }

    public final Integer getCamera_off() {
        return this.camera_off;
    }

    public final String getClient_id() {
        return this.client_id;
    }

    public final long getCon_short_id() {
        return this.con_short_id;
    }

    public final Integer[] getConfirmed_code() {
        return this.confirmed_code;
    }

    public final String getExt() {
        return this.ext;
    }

    public final List<Long> getIm_user_id_list() {
        return this.im_user_id_list;
    }

    public final String getInvite_text() {
        return this.invite_text;
    }

    public final String getSource() {
        return this.source;
    }

    public final void setConfirmed_code(Integer[] numArr) {
        this.confirmed_code = numArr;
    }

    public MultiCreateRoomRequest(String client_id, long j, List<Long> im_user_id_list, Integer num, String source, String invite_text, Long l, String str, Integer[] numArr) {
        Intrinsics.checkNotNullParameter(client_id, "client_id");
        Intrinsics.checkNotNullParameter(im_user_id_list, "im_user_id_list");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(invite_text, "invite_text");
        this.client_id = client_id;
        this.con_short_id = j;
        this.im_user_id_list = im_user_id_list;
        this.camera_off = num;
        this.source = source;
        this.invite_text = invite_text;
        this.biz_type = l;
        this.ext = str;
        this.confirmed_code = numArr;
    }
}
