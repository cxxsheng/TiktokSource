package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeaturePublish implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublish> CREATOR = new Creator();

    @SerializedName("action_bar")
    public FeaturePublishActionBar actionBar;

    @SerializedName("at_friend")
    public FeaturePublishAtFriend atFriend;

    @SerializedName("bottom_notice")
    public FeaturePublishBottomNotice bottomNotice;

    @SerializedName("check_point")
    public FeaturePublishCheckPoint checkPoint;

    @SerializedName("cover")
    public FeaturePublishCover cover;

    @SerializedName("data_prefetch")
    public FeaturePublishDataPreFetch dataPrefetch;

    @SerializedName("edit")
    public FeaturePublishEdit edit;

    @SerializedName("flash_mob")
    public FeaturePublishFlashMob flashMob;

    @SerializedName("hash_tag")
    public FeaturePublishHashTag hashTag;

    @SerializedName("music")
    public FeaturePublishMusic music;

    @SerializedName("note_anchor")
    public FeaturePublishNoteAnchor noteAnchor;

    @SerializedName("payment_settings")
    public FeaturePublishPaymentSettings paymentSettings;

    @SerializedName("pre_check")
    public FeaturePublishPreCheck preCheck;

    @SerializedName("setting")
    public FeaturePublishSettings settings;

    @SerializedName("")
    public FeaturePublishShare share;

    @SerializedName("title_error_correction")
    public FeaturePublishTitleErrorCorrection titleErrorCorrection;

    @SerializedName("title_template")
    public FeaturePublishTitleTemplate titleTemplate;

    public static final class Creator implements Parcelable.Creator<FeaturePublish> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublish createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeaturePublish((FeaturePublishActionBar) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishCover) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishEdit) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishHashTag) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishAtFriend) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishMusic) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishFlashMob) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishPreCheck) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishTitleErrorCorrection) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishCheckPoint) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishBottomNotice) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishDataPreFetch) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishTitleTemplate) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishNoteAnchor) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishPaymentSettings) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishSettings) parcel.readParcelable(FeaturePublish.class.getClassLoader()), (FeaturePublishShare) parcel.readParcelable(FeaturePublish.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublish[] newArray(int i) {
            return new FeaturePublish[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.actionBar, i);
        dest.writeParcelable(this.cover, i);
        dest.writeParcelable(this.edit, i);
        dest.writeParcelable(this.hashTag, i);
        dest.writeParcelable(this.atFriend, i);
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.flashMob, i);
        dest.writeParcelable(this.preCheck, i);
        dest.writeParcelable(this.titleErrorCorrection, i);
        dest.writeParcelable(this.checkPoint, i);
        dest.writeParcelable(this.bottomNotice, i);
        dest.writeParcelable(this.dataPrefetch, i);
        dest.writeParcelable(this.titleTemplate, i);
        dest.writeParcelable(this.noteAnchor, i);
        dest.writeParcelable(this.paymentSettings, i);
        dest.writeParcelable(this.settings, i);
        dest.writeParcelable(this.share, i);
    }

    public final FeaturePublishActionBar getActionBar() {
        return this.actionBar;
    }

    public final FeaturePublishAtFriend getAtFriend() {
        return this.atFriend;
    }

    public final FeaturePublishBottomNotice getBottomNotice() {
        return this.bottomNotice;
    }

    public final FeaturePublishCheckPoint getCheckPoint() {
        return this.checkPoint;
    }

    public final FeaturePublishCover getCover() {
        return this.cover;
    }

    public final FeaturePublishDataPreFetch getDataPrefetch() {
        return this.dataPrefetch;
    }

    public final FeaturePublishEdit getEdit() {
        return this.edit;
    }

    public final FeaturePublishFlashMob getFlashMob() {
        return this.flashMob;
    }

    public final FeaturePublishHashTag getHashTag() {
        return this.hashTag;
    }

    public final FeaturePublishMusic getMusic() {
        return this.music;
    }

    public final FeaturePublishNoteAnchor getNoteAnchor() {
        return this.noteAnchor;
    }

    public final FeaturePublishPaymentSettings getPaymentSettings() {
        return this.paymentSettings;
    }

    public final FeaturePublishPreCheck getPreCheck() {
        return this.preCheck;
    }

    public final FeaturePublishSettings getSettings() {
        return this.settings;
    }

    public final FeaturePublishShare getShare() {
        return this.share;
    }

    public final FeaturePublishTitleErrorCorrection getTitleErrorCorrection() {
        return this.titleErrorCorrection;
    }

    public final FeaturePublishTitleTemplate getTitleTemplate() {
        return this.titleTemplate;
    }

    public FeaturePublish() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActionBar(FeaturePublishActionBar featurePublishActionBar) {
        this.actionBar = featurePublishActionBar;
    }

    public final void setAtFriend(FeaturePublishAtFriend featurePublishAtFriend) {
        this.atFriend = featurePublishAtFriend;
    }

    public final void setBottomNotice(FeaturePublishBottomNotice featurePublishBottomNotice) {
        this.bottomNotice = featurePublishBottomNotice;
    }

    public final void setCheckPoint(FeaturePublishCheckPoint featurePublishCheckPoint) {
        this.checkPoint = featurePublishCheckPoint;
    }

    public final void setCover(FeaturePublishCover featurePublishCover) {
        this.cover = featurePublishCover;
    }

    public final void setDataPrefetch(FeaturePublishDataPreFetch featurePublishDataPreFetch) {
        this.dataPrefetch = featurePublishDataPreFetch;
    }

    public final void setEdit(FeaturePublishEdit featurePublishEdit) {
        this.edit = featurePublishEdit;
    }

    public final void setFlashMob(FeaturePublishFlashMob featurePublishFlashMob) {
        this.flashMob = featurePublishFlashMob;
    }

    public final void setHashTag(FeaturePublishHashTag featurePublishHashTag) {
        this.hashTag = featurePublishHashTag;
    }

    public final void setMusic(FeaturePublishMusic featurePublishMusic) {
        this.music = featurePublishMusic;
    }

    public final void setNoteAnchor(FeaturePublishNoteAnchor featurePublishNoteAnchor) {
        this.noteAnchor = featurePublishNoteAnchor;
    }

    public final void setPaymentSettings(FeaturePublishPaymentSettings featurePublishPaymentSettings) {
        this.paymentSettings = featurePublishPaymentSettings;
    }

    public final void setPreCheck(FeaturePublishPreCheck featurePublishPreCheck) {
        this.preCheck = featurePublishPreCheck;
    }

    public final void setSettings(FeaturePublishSettings featurePublishSettings) {
        this.settings = featurePublishSettings;
    }

    public final void setShare(FeaturePublishShare featurePublishShare) {
        this.share = featurePublishShare;
    }

    public final void setTitleErrorCorrection(FeaturePublishTitleErrorCorrection featurePublishTitleErrorCorrection) {
        this.titleErrorCorrection = featurePublishTitleErrorCorrection;
    }

    public final void setTitleTemplate(FeaturePublishTitleTemplate featurePublishTitleTemplate) {
        this.titleTemplate = featurePublishTitleTemplate;
    }

    public FeaturePublish(FeaturePublishActionBar featurePublishActionBar, FeaturePublishCover featurePublishCover, FeaturePublishEdit featurePublishEdit, FeaturePublishHashTag featurePublishHashTag, FeaturePublishAtFriend featurePublishAtFriend, FeaturePublishMusic featurePublishMusic, FeaturePublishFlashMob featurePublishFlashMob, FeaturePublishPreCheck featurePublishPreCheck, FeaturePublishTitleErrorCorrection featurePublishTitleErrorCorrection, FeaturePublishCheckPoint featurePublishCheckPoint, FeaturePublishBottomNotice featurePublishBottomNotice, FeaturePublishDataPreFetch featurePublishDataPreFetch, FeaturePublishTitleTemplate featurePublishTitleTemplate, FeaturePublishNoteAnchor featurePublishNoteAnchor, FeaturePublishPaymentSettings featurePublishPaymentSettings, FeaturePublishSettings featurePublishSettings, FeaturePublishShare featurePublishShare) {
        this.actionBar = featurePublishActionBar;
        this.cover = featurePublishCover;
        this.edit = featurePublishEdit;
        this.hashTag = featurePublishHashTag;
        this.atFriend = featurePublishAtFriend;
        this.music = featurePublishMusic;
        this.flashMob = featurePublishFlashMob;
        this.preCheck = featurePublishPreCheck;
        this.titleErrorCorrection = featurePublishTitleErrorCorrection;
        this.checkPoint = featurePublishCheckPoint;
        this.bottomNotice = featurePublishBottomNotice;
        this.dataPrefetch = featurePublishDataPreFetch;
        this.titleTemplate = featurePublishTitleTemplate;
        this.noteAnchor = featurePublishNoteAnchor;
        this.paymentSettings = featurePublishPaymentSettings;
        this.settings = featurePublishSettings;
        this.share = featurePublishShare;
    }
}
