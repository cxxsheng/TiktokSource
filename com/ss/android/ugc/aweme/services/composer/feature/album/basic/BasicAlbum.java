package com.ss.android.ugc.aweme.services.composer.feature.album.basic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class BasicAlbum implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicAlbum> CREATOR = new Creator();

    @SerializedName("enable_activity_result_callback")
    public Boolean enableActivityResultCallback;

    @SerializedName("select_control")
    public BasicAlbumSelectControl selectControl;

    public static final class Creator implements Parcelable.Creator<BasicAlbum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbum createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            BasicAlbumSelectControl basicAlbumSelectControl = (BasicAlbumSelectControl) parcel.readParcelable(BasicAlbum.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new BasicAlbum(basicAlbumSelectControl, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbum[] newArray(int i) {
            return new BasicAlbum[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.selectControl, i);
        Boolean bool = this.enableActivityResultCallback;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getEnableActivityResultCallback() {
        return this.enableActivityResultCallback;
    }

    public final BasicAlbumSelectControl getSelectControl() {
        return this.selectControl;
    }

    public BasicAlbum() {
        this(null, null);
    }

    public final void setEnableActivityResultCallback(Boolean bool) {
        this.enableActivityResultCallback = bool;
    }

    public final void setSelectControl(BasicAlbumSelectControl basicAlbumSelectControl) {
        this.selectControl = basicAlbumSelectControl;
    }

    public BasicAlbum(BasicAlbumSelectControl basicAlbumSelectControl, Boolean bool) {
        this.selectControl = basicAlbumSelectControl;
        this.enableActivityResultCallback = bool;
    }
}
