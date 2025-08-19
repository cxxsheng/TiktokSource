package com.ss.android.ugc.aweme.utils.gecko;

import X.C445510HSg;
import X.InterfaceC399880FfL;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.abmock.ABManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class GeckoAIExperiment {
    public static final GeckoAIExperimentType LIZ;

    public static class GeckoAIExperimentType implements Parcelable {
        public static final Parcelable.Creator<GeckoAIExperimentType> CREATOR = new C445510HSg(GeckoAIExperimentType.class);

        @SerializedName("opt_switch")
        public boolean a;

        @SerializedName("target_to_parents")
        public Map<String, List<String>> b;

        @SerializedName("placeholder_for_ak")
        public Map<String, String> c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
            parcel.writeMap(this.b);
            parcel.writeMap(this.c);
        }

        public GeckoAIExperimentType() {
        }

        public GeckoAIExperimentType(Parcel parcel) {
            boolean z;
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
            this.b = parcel.readHashMap(GeckoAIExperimentType.class.getClassLoader());
            this.c = parcel.readHashMap(GeckoAIExperimentType.class.getClassLoader());
        }
    }

    static {
        IABParcelWrapperService iABParcelWrapperService = IABParcelWrapperService.CC.get();
        GeckoAIExperimentType geckoAIExperimentType = InterfaceC399880FfL.LIZ;
        GeckoAIExperimentType geckoAIExperimentType2 = (GeckoAIExperimentType) iABParcelWrapperService.LIZIZ(false, InterfaceC399880FfL.class, GeckoAIExperimentType.class, geckoAIExperimentType);
        LIZ = geckoAIExperimentType2;
        if (geckoAIExperimentType2 == null) {
            LIZ = (GeckoAIExperimentType) ABManager.getInstance().getValueSafely(true, "gecko_user_access_on_demand", 31744, GeckoAIExperimentType.class, geckoAIExperimentType);
        }
    }
}
