package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EffectCompat extends Effect {
    public static final Parcelable.Creator<EffectCompat> CREATOR = new Creator();

    @SerializedName("auto_open_slide_slip_panel")
    public Boolean autoOpenSlideSlipPanel;

    public static final class Creator implements Parcelable.Creator<EffectCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EffectCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectCompat[] newArray(int i) {
            return new EffectCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.camera.Effect, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Boolean getAutoOpenSlideSlipPanel() {
        return this.autoOpenSlideSlipPanel;
    }

    public EffectCompat() {
        super(null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null);
    }

    public final void setAutoOpenSlideSlipPanel(Boolean bool) {
        this.autoOpenSlideSlipPanel = bool;
    }
}
