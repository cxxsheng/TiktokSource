package com.ss.android.ugc.aweme.account.business.common;

import X.C0VHI;
import X.C0VHM;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.model.ThirdPartyUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TPLoginMethod extends BaseLoginMethod {
    public static final C0VHM CREATOR = new Parcelable.Creator<TPLoginMethod>() { // from class: X.0VHM
        @Override // android.os.Parcelable.Creator
        public final TPLoginMethod[] newArray(int i) {
            return new TPLoginMethod[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TPLoginMethod createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TPLoginMethod(parcel);
        }
    };
    public boolean loginFromFeedPage;
    public final String platform;
    public ThirdPartyUserInfo thirdPartyUserInfo;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean getLoginFromFeedPage() {
        return this.loginFromFeedPage;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final ThirdPartyUserInfo getThirdPartyUserInfo() {
        return this.thirdPartyUserInfo;
    }

    public final void setLoginFromFeedPage(boolean z) {
        this.loginFromFeedPage = z;
    }

    public final void setThirdPartyUserInfo(ThirdPartyUserInfo thirdPartyUserInfo) {
        Intrinsics.checkNotNullParameter(thirdPartyUserInfo, "<set-?>");
        this.thirdPartyUserInfo = thirdPartyUserInfo;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod
    public void updateUserInfo(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.updateUserInfo(user);
        if (!Intrinsics.areEqual(user.getUid(), getUid())) {
            return;
        }
        ThirdPartyUserInfo.Companion.getClass();
        this.thirdPartyUserInfo = C0VHI.LIZ(user);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TPLoginMethod(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        String str = string2 != null ? string2 : "";
        ThirdPartyUserInfo thirdPartyUserInfo = (ThirdPartyUserInfo) parcel.readParcelable(ThirdPartyUserInfo.class.getClassLoader());
        this(string, str, thirdPartyUserInfo == null ? new ThirdPartyUserInfo("", "") : thirdPartyUserInfo, false, new CommonUserInfo("", "", ""));
        setExpires(new Date(parcel.readLong()));
        CommonUserInfo commonUserInfo = (CommonUserInfo) parcel.readParcelable(CommonUserInfo.class.getClassLoader());
        setCommonUserInfo(commonUserInfo == null ? getCommonUserInfo() : commonUserInfo);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(getUid());
        parcel.writeString(this.platform);
        parcel.writeParcelable(this.thirdPartyUserInfo, i);
        parcel.writeLong(getExpires().getTime());
        parcel.writeParcelable(getCommonUserInfo(), i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TPLoginMethod(String uid, String platform, ThirdPartyUserInfo thirdPartyUserInfo) {
        this(uid, platform, thirdPartyUserInfo, false, new CommonUserInfo("", "", ""));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(thirdPartyUserInfo, "thirdPartyUserInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TPLoginMethod(String uid, String platform, ThirdPartyUserInfo thirdPartyUserInfo, boolean z) {
        this(uid, platform, thirdPartyUserInfo, z, new CommonUserInfo("", "", ""));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(thirdPartyUserInfo, "thirdPartyUserInfo");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPLoginMethod(String uid, String platform, ThirdPartyUserInfo thirdPartyUserInfo, boolean z, CommonUserInfo commonUserInfo) {
        super(uid, LoginMethodName.THIRD_PARTY, commonUserInfo, new Date(System.currentTimeMillis() + 2592000000L));
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(thirdPartyUserInfo, "thirdPartyUserInfo");
        Intrinsics.checkNotNullParameter(commonUserInfo, "commonUserInfo");
        this.platform = platform;
        this.thirdPartyUserInfo = thirdPartyUserInfo;
        this.loginFromFeedPage = z;
    }
}
