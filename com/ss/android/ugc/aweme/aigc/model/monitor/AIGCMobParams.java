package com.ss.android.ugc.aweme.aigc.model.monitor;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCMobParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<AIGCMobParams> CREATOR = new Parcelable.Creator<AIGCMobParams>() { // from class: X.0GIz
        @Override // android.os.Parcelable.Creator
        public final AIGCMobParams[] newArray(int i) {
            return new AIGCMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCMobParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIGCMobParams(AIGCCoreMobParams.CREATOR.createFromParcel(parcel), AIGCBusinessMobParams.CREATOR.createFromParcel(parcel));
        }
    };

    @SerializedName("business_mob_params")
    public AIGCBusinessMobParams businessMobParams;

    @SerializedName("core_mob_params")
    public AIGCCoreMobParams coreMobParams;

    private Object[] getObjects() {
        return new Object[]{this.coreMobParams, this.businessMobParams};
    }

    public final AIGCMobParams copy(AIGCCoreMobParams coreMobParams, AIGCBusinessMobParams businessMobParams) {
        Intrinsics.checkNotNullParameter(coreMobParams, "coreMobParams");
        Intrinsics.checkNotNullParameter(businessMobParams, "businessMobParams");
        return new AIGCMobParams(coreMobParams, businessMobParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AIGCMobParams) {
            return CheckNpe.checkEqual(((AIGCMobParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AIGCMobParams:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.coreMobParams.writeToParcel(dest, i);
        this.businessMobParams.writeToParcel(dest, i);
    }

    public final AIGCBusinessMobParams getBusinessMobParams() {
        return this.businessMobParams;
    }

    public final AIGCCoreMobParams getCoreMobParams() {
        return this.coreMobParams;
    }

    public AIGCMobParams() {
        this(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L));
    }

    public final void setBusinessMobParams(AIGCBusinessMobParams aIGCBusinessMobParams) {
        Intrinsics.checkNotNullParameter(aIGCBusinessMobParams, "<set-?>");
        this.businessMobParams = aIGCBusinessMobParams;
    }

    public final void setCoreMobParams(AIGCCoreMobParams aIGCCoreMobParams) {
        Intrinsics.checkNotNullParameter(aIGCCoreMobParams, "<set-?>");
        this.coreMobParams = aIGCCoreMobParams;
    }

    public AIGCMobParams(AIGCCoreMobParams coreMobParams, AIGCBusinessMobParams businessMobParams) {
        Intrinsics.checkNotNullParameter(coreMobParams, "coreMobParams");
        Intrinsics.checkNotNullParameter(businessMobParams, "businessMobParams");
        this.coreMobParams = coreMobParams;
        this.businessMobParams = businessMobParams;
    }
}
