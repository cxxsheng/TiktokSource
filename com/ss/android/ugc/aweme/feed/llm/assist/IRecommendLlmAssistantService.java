package com.ss.android.ugc.aweme.feed.llm.assist;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public interface IRecommendLlmAssistantService {
    void LIZ(FragmentActivity fragmentActivity, String str, String str2);

    /* loaded from: classes33.dex */
    public static final class EnterParams implements Parcelable {
        public static final Parcelable.Creator<EnterParams> CREATOR = new Parcelable.Creator<EnterParams>() { // from class: X.0zyb
            @Override // android.os.Parcelable.Creator
            public final IRecommendLlmAssistantService.EnterParams[] newArray(int i) {
                return new IRecommendLlmAssistantService.EnterParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final IRecommendLlmAssistantService.EnterParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new IRecommendLlmAssistantService.EnterParams(parcel.readString(), parcel.readString(), parcel.readLong());
            }
        };
        public final String a;
        public final String b;
        public long c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a);
            dest.writeString(this.b);
            dest.writeLong(this.c);
        }

        public EnterParams(String enterFrom, String enterMethod, long j) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            this.a = enterFrom;
            this.b = enterMethod;
            this.c = j;
        }
    }
}
