package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupValidateInfoResponse extends BaseResponse {
    public static final Parcelable.Creator<GroupValidateInfoResponse> CREATOR = new Parcelable.Creator<GroupValidateInfoResponse>() { // from class: X.0xdS
        @Override // android.os.Parcelable.Creator
        public final GroupValidateInfoResponse[] newArray(int i) {
            return new GroupValidateInfoResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupValidateInfoResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GroupValidateInfoResponse();
        }
    };

    @SerializedName("validate_results")
    public List<ValidateResult> a;

    @SerializedName("msg_post_info")
    public MsgPublishPanelInfo b;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final MsgPublishPanelInfo LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<ValidateResult> LJJLIIJ() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        int size;
        StringBuilder sb = new StringBuilder();
        List<ValidateResult> list = this.a;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ValidateResult validateResult = (ValidateResult) obj;
                List<ValidateResult> list2 = this.a;
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                int i3 = size - 1;
                String str = ProfileManager.VERSION;
                if (i == i3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(validateResult.LIZJ());
                    sb2.append(':');
                    if (!Intrinsics.areEqual(validateResult.LIZIZ(), Boolean.TRUE)) {
                        str = "0";
                    }
                    sb2.append(str);
                    sb.append(StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(validateResult.LIZJ());
                    sb3.append(':');
                    if (!Intrinsics.areEqual(validateResult.LIZIZ(), Boolean.TRUE)) {
                        str = "0";
                    }
                    sb3.append(str);
                    sb.append(StringBuilderCache.release(sb3));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i2;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
