package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ReservationUIState implements Serializable {
    public final String confirmText;
    public final String showPhoneNumber;
    public final String smsConfirmText;
    public final String subTitleText;
    public final String titleText;

    public final ReservationUIState copy(String str, String str2, String str3, String str4, String str5) {
        return new ReservationUIState(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReservationUIState)) {
            return false;
        }
        ReservationUIState reservationUIState = (ReservationUIState) obj;
        return Intrinsics.areEqual(this.titleText, reservationUIState.titleText) && Intrinsics.areEqual(this.subTitleText, reservationUIState.subTitleText) && Intrinsics.areEqual(this.showPhoneNumber, reservationUIState.showPhoneNumber) && Intrinsics.areEqual(this.confirmText, reservationUIState.confirmText) && Intrinsics.areEqual(this.smsConfirmText, reservationUIState.smsConfirmText);
    }

    public int hashCode() {
        String str = this.titleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitleText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showPhoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.confirmText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.smsConfirmText;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReservationUIState(titleText=");
        sb.append(this.titleText);
        sb.append(", subTitleText=");
        sb.append(this.subTitleText);
        sb.append(", showPhoneNumber=");
        sb.append(this.showPhoneNumber);
        sb.append(", confirmText=");
        sb.append(this.confirmText);
        sb.append(", smsConfirmText=");
        sb.append(this.smsConfirmText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final String getShowPhoneNumber() {
        return this.showPhoneNumber;
    }

    public final String getSmsConfirmText() {
        return this.smsConfirmText;
    }

    public final String getSubTitleText() {
        return this.subTitleText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public ReservationUIState() {
        this(null, null, null, null, null);
    }

    public ReservationUIState(String str, String str2, String str3, String str4, String str5) {
        this.titleText = str;
        this.subTitleText = str2;
        this.showPhoneNumber = str3;
        this.confirmText = str4;
        this.smsConfirmText = str5;
    }
}
