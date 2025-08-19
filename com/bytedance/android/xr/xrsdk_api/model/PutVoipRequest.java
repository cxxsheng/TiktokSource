package com.bytedance.android.xr.xrsdk_api.model;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PutVoipRequest {
    public Long biz_type;
    public int camera_off;
    public final String client_id;
    public Integer[] confirmed_code;
    public ExternalInitInfo einit_info;
    public String ext;
    public Long from_im_user_id;
    public InitState init_state;
    public boolean pre_checked;
    public Long to_im_user_id;
    public final Long to_user_id;
    public String token;
    public int type;

    public final PutVoipRequest copy(String client_id, int i, Long l, Long l2, Long l3, int i2, InitState initState, Long l4, ExternalInitInfo externalInitInfo, String str, boolean z, String str2, Integer[] numArr) {
        Intrinsics.checkNotNullParameter(client_id, "client_id");
        return new PutVoipRequest(client_id, i, l, l2, l3, i2, initState, l4, externalInitInfo, str, z, str2, numArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PutVoipRequest)) {
            return false;
        }
        PutVoipRequest putVoipRequest = (PutVoipRequest) obj;
        return Intrinsics.areEqual(this.client_id, putVoipRequest.client_id) && this.type == putVoipRequest.type && Intrinsics.areEqual(this.from_im_user_id, putVoipRequest.from_im_user_id) && Intrinsics.areEqual(this.to_user_id, putVoipRequest.to_user_id) && Intrinsics.areEqual(this.to_im_user_id, putVoipRequest.to_im_user_id) && this.camera_off == putVoipRequest.camera_off && Intrinsics.areEqual(this.init_state, putVoipRequest.init_state) && Intrinsics.areEqual(this.biz_type, putVoipRequest.biz_type) && Intrinsics.areEqual(this.einit_info, putVoipRequest.einit_info) && Intrinsics.areEqual(this.ext, putVoipRequest.ext) && this.pre_checked == putVoipRequest.pre_checked && Intrinsics.areEqual(this.token, putVoipRequest.token) && Intrinsics.areEqual(this.confirmed_code, putVoipRequest.confirmed_code);
    }

    public int hashCode() {
        int iHashCode = ((this.client_id.hashCode() * 31) + this.type) * 31;
        Long l = this.from_im_user_id;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.to_user_id;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.to_im_user_id;
        int iHashCode4 = (((iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31) + this.camera_off) * 31;
        InitState initState = this.init_state;
        int iHashCode5 = (iHashCode4 + (initState == null ? 0 : initState.hashCode())) * 31;
        Long l4 = this.biz_type;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        ExternalInitInfo externalInitInfo = this.einit_info;
        int iHashCode7 = (iHashCode6 + (externalInitInfo == null ? 0 : externalInitInfo.hashCode())) * 31;
        String str = this.ext;
        int iHashCode8 = (((iHashCode7 + (str == null ? 0 : str.hashCode())) * 31) + (this.pre_checked ? 1231 : 1237)) * 31;
        String str2 = this.token;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer[] numArr = this.confirmed_code;
        return iHashCode9 + (numArr != null ? Arrays.hashCode(numArr) : 0);
    }

    public String toString() {
        return "PutVoipRequest(client_id=" + this.client_id + ", type=" + this.type + ", from_im_user_id=" + this.from_im_user_id + ", to_user_id=" + this.to_user_id + ", to_im_user_id=" + this.to_im_user_id + ", camera_off=" + this.camera_off + ", init_state=" + this.init_state + ", biz_type=" + this.biz_type + ", einit_info=" + this.einit_info + ", ext=" + this.ext + ", pre_checked=" + this.pre_checked + ", token=" + this.token + ", confirmed_code=" + Arrays.toString(this.confirmed_code) + ')';
    }

    public final Long getBiz_type() {
        return this.biz_type;
    }

    public final int getCamera_off() {
        return this.camera_off;
    }

    public final String getClient_id() {
        return this.client_id;
    }

    public final Integer[] getConfirmed_code() {
        return this.confirmed_code;
    }

    public final ExternalInitInfo getEinit_info() {
        return this.einit_info;
    }

    public final String getExt() {
        return this.ext;
    }

    public final Long getFrom_im_user_id() {
        return this.from_im_user_id;
    }

    public final InitState getInit_state() {
        return this.init_state;
    }

    public final boolean getPre_checked() {
        return this.pre_checked;
    }

    public final Long getTo_im_user_id() {
        return this.to_im_user_id;
    }

    public final Long getTo_user_id() {
        return this.to_user_id;
    }

    public final String getToken() {
        return this.token;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBiz_type(Long l) {
        this.biz_type = l;
    }

    public final void setCamera_off(int i) {
        this.camera_off = i;
    }

    public final void setConfirmed_code(Integer[] numArr) {
        this.confirmed_code = numArr;
    }

    public final void setEinit_info(ExternalInitInfo externalInitInfo) {
        this.einit_info = externalInitInfo;
    }

    public final void setExt(String str) {
        this.ext = str;
    }

    public final void setFrom_im_user_id(Long l) {
        this.from_im_user_id = l;
    }

    public final void setInit_state(InitState initState) {
        this.init_state = initState;
    }

    public final void setPre_checked(boolean z) {
        this.pre_checked = z;
    }

    public final void setTo_im_user_id(Long l) {
        this.to_im_user_id = l;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public PutVoipRequest(String client_id, int i, Long l, Long l2, Long l3, int i2, InitState initState, Long l4, ExternalInitInfo externalInitInfo, String str, boolean z, String str2, Integer[] numArr) {
        Intrinsics.checkNotNullParameter(client_id, "client_id");
        this.client_id = client_id;
        this.type = i;
        this.from_im_user_id = l;
        this.to_user_id = l2;
        this.to_im_user_id = l3;
        this.camera_off = i2;
        this.init_state = initState;
        this.biz_type = l4;
        this.einit_info = externalInitInfo;
        this.ext = str;
        this.pre_checked = z;
        this.token = str2;
        this.confirmed_code = numArr;
    }
}
