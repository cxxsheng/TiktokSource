package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraComposerCompat extends CameraComposer {
    public static final Parcelable.Creator<CameraComposerCompat> CREATOR = new Creator();

    @SerializedName("backed_from_ai_creation")
    public Boolean backedFromAiCreation;

    @SerializedName("default_ai_creation_tab_key")
    public String defaultAiCreationTabKey;

    @SerializedName("default_tab_tag")
    public Integer defaultTabTag;

    @SerializedName("extra_inspire_category_id")
    public String extraInspireCategoryId;

    @SerializedName("initial_tab")
    public String initialTab;

    @SerializedName("record_from")
    public Integer recordFrom;

    public static final class Creator implements Parcelable.Creator<CameraComposerCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraComposerCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraComposerCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraComposerCompat[] newArray(int i) {
            return new CameraComposerCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.camera.CameraComposer, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Boolean getBackedFromAiCreation() {
        return this.backedFromAiCreation;
    }

    public final String getDefaultAiCreationTabKey() {
        return this.defaultAiCreationTabKey;
    }

    public final Integer getDefaultTabTag() {
        return this.defaultTabTag;
    }

    public final String getExtraInspireCategoryId() {
        return this.extraInspireCategoryId;
    }

    public final String getInitialTab() {
        return this.initialTab;
    }

    public final Integer getRecordFrom() {
        return this.recordFrom;
    }

    public CameraComposerCompat() {
        super(null, null, null, null, null, null, null, null);
    }

    public final void setBackedFromAiCreation(Boolean bool) {
        this.backedFromAiCreation = bool;
    }

    public final void setDefaultAiCreationTabKey(String str) {
        this.defaultAiCreationTabKey = str;
    }

    public final void setDefaultTabTag(Integer num) {
        this.defaultTabTag = num;
    }

    public final void setExtraInspireCategoryId(String str) {
        this.extraInspireCategoryId = str;
    }

    public final void setInitialTab(String str) {
        this.initialTab = str;
    }

    public final void setRecordFrom(Integer num) {
        this.recordFrom = num;
    }
}
