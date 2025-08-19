package com.ss.android.ugc.aweme.account.business.common;

import X.C799420VHl;
import X.C799440VHn;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Calendar;
import java.util.Date;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class BaseLoginMethod implements Parcelable {
    public static final C799440VHn CREATOR = new Parcelable.Creator<BaseLoginMethod>() { // from class: X.0VHn
        @Override // android.os.Parcelable.Creator
        public final BaseLoginMethod[] newArray(int i) {
            return new BaseLoginMethod[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BaseLoginMethod createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BaseLoginMethod(parcel);
        }
    };
    public CommonUserInfo commonUserInfo;
    public Date expires;
    public int lastIsReliableLogin;
    public final LoginMethodName loginMethodName;
    public final String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final CommonUserInfo getCommonUserInfo() {
        return this.commonUserInfo;
    }

    public Date getExpires() {
        return this.expires;
    }

    public final int getLastIsReliableLogin() {
        return this.lastIsReliableLogin;
    }

    public LoginMethodName getLoginMethodName() {
        return this.loginMethodName;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getSecUid() {
        return this.commonUserInfo.getSecUid();
    }

    public final String getUserAvatarUrl() {
        return this.commonUserInfo.getAvatarUrl();
    }

    public final String getUsername() {
        return this.commonUserInfo.getUserName();
    }

    public final boolean validateUserInfo() {
        return this.commonUserInfo.validate();
    }

    @Deprecated(message = "请使用isExpiredWithExpirationTime()")
    public final boolean isExpired() {
        return new Date().after(getExpires());
    }

    public final long getLoginTime() {
        return (getExpires().getTime() - 2592000000L) / 1000;
    }

    public final boolean isEmpty() {
        if (this.uid.length() == 0 && getLoginMethodName() == LoginMethodName.DEFAULT && !this.commonUserInfo.validate() && this.lastIsReliableLogin == 0) {
            return true;
        }
        return false;
    }

    public BaseLoginMethod() {
        this("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
    }

    public final void setLastIsReliableLogin(int i) {
        this.lastIsReliableLogin = i;
    }

    public final void setCommonUserInfo(CommonUserInfo commonUserInfo) {
        Intrinsics.checkNotNullParameter(commonUserInfo, "<set-?>");
        this.commonUserInfo = commonUserInfo;
    }

    public void setExpires(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.expires = date;
    }

    public final boolean isExpiredWithExpirationTime(long j) {
        if (System.currentTimeMillis() > (getExpires().getTime() - 2592000000L) + j) {
            return true;
        }
        return false;
    }

    public void updateUserInfo(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!Intrinsics.areEqual(user.getUid(), this.uid)) {
            return;
        }
        CommonUserInfo.Companion.getClass();
        this.commonUserInfo = C799420VHl.LIZ(user);
    }

    public final void updateExpires(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!Intrinsics.areEqual(this.uid, uid)) {
            return;
        }
        setExpires(new Date(System.currentTimeMillis() + 2592000000L));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseLoginMethod(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        LoginMethodName loginMethodNameValueOf = LoginMethodName.valueOf(string2 == null ? "DEFAULT" : string2);
        CommonUserInfo commonUserInfo = (CommonUserInfo) parcel.readParcelable(CommonUserInfo.class.getClassLoader());
        this(string, loginMethodNameValueOf, commonUserInfo == null ? new CommonUserInfo("", "", "") : commonUserInfo, new Date(parcel.readLong()));
        this.lastIsReliableLogin = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.uid);
        parcel.writeString(getLoginMethodName().name());
        parcel.writeParcelable(this.commonUserInfo, i);
        parcel.writeLong(getExpires().getTime());
        parcel.writeInt(this.lastIsReliableLogin);
    }

    public final boolean isExpiredWithExpirationDate(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.setTime(new Date(getExpires().getTime() - 2592000000L));
        calendar.add(1, i);
        calendar.add(2, i2);
        calendar.add(5, i3);
        if (System.currentTimeMillis() > calendar.getTimeInMillis()) {
            return true;
        }
        return false;
    }

    public final boolean loginTimeIsSomeTimeAgo(int i, int i2, int i3) {
        long time = getExpires().getTime() - 2592000000L;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.setTime(new Date(System.currentTimeMillis()));
        calendar.add(1, i);
        calendar.add(2, i2);
        calendar.add(5, i3);
        if (time < calendar.getTimeInMillis()) {
            return true;
        }
        return false;
    }

    public BaseLoginMethod(String uid, LoginMethodName loginMethodName, CommonUserInfo commonUserInfo, Date expires) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(loginMethodName, "loginMethodName");
        Intrinsics.checkNotNullParameter(commonUserInfo, "commonUserInfo");
        Intrinsics.checkNotNullParameter(expires, "expires");
        this.uid = uid;
        this.loginMethodName = loginMethodName;
        this.commonUserInfo = commonUserInfo;
        this.expires = expires;
    }

    public static /* synthetic */ boolean isExpiredWithExpirationDate$default(BaseLoginMethod baseLoginMethod, int i, int i2, int i3, int i4, Object obj) {
        if (obj == null) {
            if ((i4 & 1) != 0) {
                i = 0;
            }
            if ((i4 & 2) != 0) {
                i2 = 0;
            }
            if ((i4 & 4) != 0) {
                i3 = 0;
            }
            return baseLoginMethod.isExpiredWithExpirationDate(i, i2, i3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isExpiredWithExpirationDate");
    }
}
