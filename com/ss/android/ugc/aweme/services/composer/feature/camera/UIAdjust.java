package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class UIAdjust implements Parcelable, Serializable {
    public static final Parcelable.Creator<UIAdjust> CREATOR = new Creator();
    public Boolean forbidSchemeIcon;
    public Boolean landingQuickShootMode;
    public Boolean needShowQuickShootTopTab;
    public Boolean showBottomTabImStyle;

    public static final class Creator implements Parcelable.Creator<UIAdjust> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UIAdjust createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new UIAdjust(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UIAdjust[] newArray(int i) {
            return new UIAdjust[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.showBottomTabImStyle;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.needShowQuickShootTopTab;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.landingQuickShootMode;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.forbidSchemeIcon;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getForbidSchemeIcon() {
        return this.forbidSchemeIcon;
    }

    public final Boolean getLandingQuickShootMode() {
        return this.landingQuickShootMode;
    }

    public final Boolean getNeedShowQuickShootTopTab() {
        return this.needShowQuickShootTopTab;
    }

    public final Boolean getShowBottomTabImStyle() {
        return this.showBottomTabImStyle;
    }

    public UIAdjust() {
        this(null, null, null, null);
    }

    public final void setForbidSchemeIcon(Boolean bool) {
        this.forbidSchemeIcon = bool;
    }

    public final void setLandingQuickShootMode(Boolean bool) {
        this.landingQuickShootMode = bool;
    }

    public final void setNeedShowQuickShootTopTab(Boolean bool) {
        this.needShowQuickShootTopTab = bool;
    }

    public final void setShowBottomTabImStyle(Boolean bool) {
        this.showBottomTabImStyle = bool;
    }

    public UIAdjust(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.showBottomTabImStyle = bool;
        this.needShowQuickShootTopTab = bool2;
        this.landingQuickShootMode = bool3;
        this.forbidSchemeIcon = bool4;
    }
}
