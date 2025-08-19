package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.LandingStrategy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class LandingStrategyCompat extends LandingStrategy {
    public static final Parcelable.Creator<LandingStrategyCompat> CREATOR = new Creator();
    public Boolean noLandingForDraft;
    public boolean nonRegisterFromComposer;

    public static final class Creator implements Parcelable.Creator<LandingStrategyCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LandingStrategyCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new LandingStrategyCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LandingStrategyCompat[] newArray(int i) {
            return new LandingStrategyCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.LandingStrategy, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Boolean getNoLandingForDraft() {
        return this.noLandingForDraft;
    }

    public final boolean getNonRegisterFromComposer() {
        return this.nonRegisterFromComposer;
    }

    public LandingStrategyCompat() {
        super(false, null, null);
    }

    public final void setNoLandingForDraft(Boolean bool) {
        this.noLandingForDraft = bool;
    }

    public final void setNonRegisterFromComposer(boolean z) {
        this.nonRegisterFromComposer = z;
    }
}
