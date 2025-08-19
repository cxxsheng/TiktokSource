package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.PhoneBody;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ReservationDataState implements Serializable {
    public final boolean autoSend;
    public final String cardParams;
    public final PhoneBody phoneBody;
    public final Integer source;
    public final String submitKey;
    public final String userId;

    public final ReservationDataState copy(String str, String str2, Integer num, boolean z, PhoneBody phoneBody, String str3) {
        return new ReservationDataState(str, str2, num, z, phoneBody, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReservationDataState)) {
            return false;
        }
        ReservationDataState reservationDataState = (ReservationDataState) obj;
        return Intrinsics.areEqual(this.userId, reservationDataState.userId) && Intrinsics.areEqual(this.submitKey, reservationDataState.submitKey) && Intrinsics.areEqual(this.source, reservationDataState.source) && this.autoSend == reservationDataState.autoSend && Intrinsics.areEqual(this.phoneBody, reservationDataState.phoneBody) && Intrinsics.areEqual(this.cardParams, reservationDataState.cardParams);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.submitKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.source;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.autoSend ? 1231 : 1237)) * 31;
        PhoneBody phoneBody = this.phoneBody;
        int iHashCode4 = (iHashCode3 + (phoneBody == null ? 0 : phoneBody.hashCode())) * 31;
        String str3 = this.cardParams;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReservationDataState(userId=");
        sb.append(this.userId);
        sb.append(", submitKey=");
        sb.append(this.submitKey);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", autoSend=");
        sb.append(this.autoSend);
        sb.append(", phoneBody=");
        sb.append(this.phoneBody);
        sb.append(", cardParams=");
        sb.append(this.cardParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAutoSend() {
        return this.autoSend;
    }

    public final String getCardParams() {
        return this.cardParams;
    }

    public final PhoneBody getPhoneBody() {
        return this.phoneBody;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final String getSubmitKey() {
        return this.submitKey;
    }

    public final String getUserId() {
        return this.userId;
    }

    public ReservationDataState() {
        this(null, null, null, false, null, null);
    }

    public ReservationDataState(String str, String str2, Integer num, boolean z, PhoneBody phoneBody, String str3) {
        this.userId = str;
        this.submitKey = str2;
        this.source = num;
        this.autoSend = z;
        this.phoneBody = phoneBody;
        this.cardParams = str3;
    }
}
