package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class AuroraPortalResource implements Serializable, Parcelable {
    public static final Parcelable.Creator<AuroraPortalResource> CREATOR = new C445510HSg(AuroraPortalResource.class);

    @SerializedName("aurora_portal_ignition_url")
    public UrlModel auroraPortalIgnition;

    @SerializedName("aurora_portal_ignition_glowing_url")
    public UrlModel auroraPortalIgnitionGlowing;

    @SerializedName("aurora_portal_shine_url")
    public UrlModel auroraPortalShine;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.auroraPortalIgnition, i);
        parcel.writeParcelable(this.auroraPortalIgnitionGlowing, i);
        parcel.writeParcelable(this.auroraPortalShine, i);
    }

    public AuroraPortalResource() {
    }

    public final UrlModel getAuroraPortalIgnition() {
        return this.auroraPortalIgnition;
    }

    public final UrlModel getAuroraPortalIgnitionGlowing() {
        return this.auroraPortalIgnitionGlowing;
    }

    public final UrlModel getAuroraPortalShine() {
        return this.auroraPortalShine;
    }

    public final void setAuroraPortalIgnition(UrlModel urlModel) {
        this.auroraPortalIgnition = urlModel;
    }

    public final void setAuroraPortalIgnitionGlowing(UrlModel urlModel) {
        this.auroraPortalIgnitionGlowing = urlModel;
    }

    public final void setAuroraPortalShine(UrlModel urlModel) {
        this.auroraPortalShine = urlModel;
    }

    public AuroraPortalResource(Parcel parcel) {
        this.auroraPortalIgnition = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.auroraPortalIgnitionGlowing = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.auroraPortalShine = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
