package com.ss.android.ugc.aweme.account.business.common;

import X.C799150VGk;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhoneLoginMethod extends BaseLoginMethod {
    public static final C799150VGk CREATOR = new Parcelable.Creator<PhoneLoginMethod>() { // from class: X.0VGk
        @Override // android.os.Parcelable.Creator
        public final PhoneLoginMethod[] newArray(int i) {
            return new PhoneLoginMethod[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PhoneLoginMethod createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhoneLoginMethod(parcel);
        }
    };
    public final PhoneNumberUtil.PhoneNumber phoneNumber;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final PhoneNumberUtil.PhoneNumber getPhoneNumber() {
        return this.phoneNumber;
    }

    private final String parseNumber(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            }
        }
        if (sb.length() == 0) {
            return "0";
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void updatePhoneNumber(PhoneNumberUtil.PhoneNumber phoneNumber) {
        if (phoneNumber == null) {
            return;
        }
        this.phoneNumber.setNationalNumber(phoneNumber.getNationalNumber());
        this.phoneNumber.setRawInput(phoneNumber.getRawInput());
        this.phoneNumber.setCountryCode(phoneNumber.getCountryCode());
        this.phoneNumber.setCountryIso(phoneNumber.getCountryIso());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PhoneLoginMethod(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        this(string, LoginMethodName.valueOf(string2 == null ? "DEFAULT" : string2), new PhoneNumberUtil.PhoneNumber(), new CommonUserInfo("", "", ""));
        PhoneNumberUtil.PhoneNumber phoneNumber = this.phoneNumber;
        String string3 = parcel.readString();
        phoneNumber.setCountryIso(string3 != null ? string3 : "");
        this.phoneNumber.setCountryCode(parcel.readInt());
        this.phoneNumber.setNationalNumber(parcel.readLong());
        CommonUserInfo commonUserInfo = (CommonUserInfo) parcel.readParcelable(CommonUserInfo.class.getClassLoader());
        setCommonUserInfo(commonUserInfo == null ? getCommonUserInfo() : commonUserInfo);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhoneLoginMethod(String uid, PhoneNumberUtil.PhoneNumber phoneNumber) {
        this(uid, LoginMethodName.PHONE_SMS, phoneNumber, new CommonUserInfo("", "", ""));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(getUid());
        parcel.writeString(getLoginMethodName().name());
        String countryIso = this.phoneNumber.getCountryIso();
        if (countryIso != null && countryIso.length() != 0) {
            parcel.writeString(this.phoneNumber.getCountryIso());
        } else {
            parcel.writeString(Locale.CHINA.getCountry());
        }
        parcel.writeInt(this.phoneNumber.getCountryCode());
        parcel.writeLong(this.phoneNumber.getNationalNumber());
        parcel.writeParcelable(getCommonUserInfo(), i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhoneLoginMethod(String uid, LoginMethodName loginMethodName, PhoneNumberUtil.PhoneNumber phoneNumber) {
        this(uid, loginMethodName, phoneNumber, new CommonUserInfo("", "", ""));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(loginMethodName, "loginMethodName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneLoginMethod(String uid, LoginMethodName loginMethodName, PhoneNumberUtil.PhoneNumber phoneNumber, CommonUserInfo commonUserInfo) {
        super(uid, loginMethodName, commonUserInfo, new Date(System.currentTimeMillis() + 2592000000L));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(loginMethodName, "loginMethodName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(commonUserInfo, "commonUserInfo");
        this.phoneNumber = phoneNumber;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhoneLoginMethod(String uid, LoginMethodName loginMethodName, String countryCodeName, String countryCode, String nationalNumber) {
        this(uid, loginMethodName, new PhoneNumberUtil.PhoneNumber(), new CommonUserInfo("", "", ""));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(loginMethodName, "loginMethodName");
        Intrinsics.checkNotNullParameter(countryCodeName, "countryCodeName");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(nationalNumber, "nationalNumber");
        this.phoneNumber.setCountryIso(countryCodeName);
        this.phoneNumber.setCountryCode(Integer.parseInt(parseNumber(countryCode)));
        this.phoneNumber.setNationalNumber(Long.parseLong(parseNumber(nationalNumber)));
    }
}
