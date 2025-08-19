package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PixelPlasticContextModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticContextModel> CREATOR = new Parcelable.Creator<PixelPlasticContextModel>() { // from class: X.0GeS
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticContextModel[] newArray(int i) {
            return new PixelPlasticContextModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticContextModel createFromParcel(Parcel parcel) {
            PixelPlasticExtra pixelPlasticExtraCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            PixelPlasticEnterFrom pixelPlasticEnterFrom = (PixelPlasticEnterFrom) parcel.readParcelable(PixelPlasticContextModel.class.getClassLoader());
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            PixelPlasticPerformanceMob pixelPlasticPerformanceMobCreateFromParcel = PixelPlasticPerformanceMob.CREATOR.createFromParcel(parcel);
            AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMobCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                pixelPlasticExtraCreateFromParcel = null;
            } else {
                pixelPlasticExtraCreateFromParcel = PixelPlasticExtra.CREATOR.createFromParcel(parcel);
            }
            PixelPlasticExtra pixelPlasticExtra = pixelPlasticExtraCreateFromParcel;
            PixelPlasticEnterFrom pixelPlasticEnterFrom2 = (PixelPlasticEnterFrom) parcel.readParcelable(PixelPlasticContextModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                albumAutoFilmPerformanceMobCreateFromParcel = AlbumAutoFilmPerformanceMob.CREATOR.createFromParcel(parcel);
            }
            return new PixelPlasticContextModel(string, string2, string3, pixelPlasticEnterFrom, string4, string5, pixelPlasticPerformanceMobCreateFromParcel, pixelPlasticExtra, pixelPlasticEnterFrom2, albumAutoFilmPerformanceMobCreateFromParcel, (PixelPlasticEnterFrom) parcel.readParcelable(PixelPlasticContextModel.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("album_auto_film_mob_performance")
    public final AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob;

    @SerializedName("album_prev_page")
    public final String albumPrevPage;

    @SerializedName("creation_id")
    public final String creationId;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final PixelPlasticExtra extra;

    @SerializedName("from_mv_scene")
    public final PixelPlasticEnterFrom fromMvScene;

    @SerializedName("from_mv_source")
    public final PixelPlasticEnterFrom fromMvSource;

    @SerializedName("is_dynamic_template")
    public int isDynamicTemplate;

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("mv_detail_type")
    public final String mvDetailType;

    @SerializedName("mv_source")
    public final PixelPlasticEnterFrom mvSource;

    @SerializedName("mob_performance")
    public final PixelPlasticPerformanceMob performanceMob;

    @SerializedName("plus_icon_type")
    public final String plusIconType;

    @SerializedName("shoot_way")
    public final String shootWay;

    @SerializedName("template_transition_path")
    public final String templateTransitionPath;

    public final PixelPlasticContextModel copy(String shootWay, String str, String albumPrevPage, PixelPlasticEnterFrom mvSource, String enterFrom, String str2, PixelPlasticPerformanceMob performanceMob, PixelPlasticExtra pixelPlasticExtra, PixelPlasticEnterFrom pixelPlasticEnterFrom, AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob, PixelPlasticEnterFrom pixelPlasticEnterFrom2, String str3, String str4, int i, String str5) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(albumPrevPage, "albumPrevPage");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(performanceMob, "performanceMob");
        return new PixelPlasticContextModel(shootWay, str, albumPrevPage, mvSource, enterFrom, str2, performanceMob, pixelPlasticExtra, pixelPlasticEnterFrom, albumAutoFilmPerformanceMob, pixelPlasticEnterFrom2, str3, str4, i, str5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelPlasticContextModel)) {
            return false;
        }
        PixelPlasticContextModel pixelPlasticContextModel = (PixelPlasticContextModel) obj;
        return Intrinsics.areEqual(this.shootWay, pixelPlasticContextModel.shootWay) && Intrinsics.areEqual(this.creationId, pixelPlasticContextModel.creationId) && Intrinsics.areEqual(this.albumPrevPage, pixelPlasticContextModel.albumPrevPage) && Intrinsics.areEqual(this.mvSource, pixelPlasticContextModel.mvSource) && Intrinsics.areEqual(this.enterFrom, pixelPlasticContextModel.enterFrom) && Intrinsics.areEqual(this.mvDetailType, pixelPlasticContextModel.mvDetailType) && Intrinsics.areEqual(this.performanceMob, pixelPlasticContextModel.performanceMob) && Intrinsics.areEqual(this.extra, pixelPlasticContextModel.extra) && Intrinsics.areEqual(this.fromMvSource, pixelPlasticContextModel.fromMvSource) && Intrinsics.areEqual(this.albumAutoFilmPerformanceMob, pixelPlasticContextModel.albumAutoFilmPerformanceMob) && Intrinsics.areEqual(this.fromMvScene, pixelPlasticContextModel.fromMvScene) && Intrinsics.areEqual(this.plusIconType, pixelPlasticContextModel.plusIconType) && Intrinsics.areEqual(this.musicId, pixelPlasticContextModel.musicId) && this.isDynamicTemplate == pixelPlasticContextModel.isDynamicTemplate && Intrinsics.areEqual(this.templateTransitionPath, pixelPlasticContextModel.templateTransitionPath);
    }

    public int hashCode() {
        int iHashCode = this.shootWay.hashCode() * 31;
        String str = this.creationId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.albumPrevPage.hashCode()) * 31) + this.mvSource.hashCode()) * 31) + this.enterFrom.hashCode()) * 31;
        String str2 = this.mvDetailType;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.performanceMob.hashCode()) * 31;
        PixelPlasticExtra pixelPlasticExtra = this.extra;
        int iHashCode4 = (iHashCode3 + (pixelPlasticExtra == null ? 0 : pixelPlasticExtra.hashCode())) * 31;
        PixelPlasticEnterFrom pixelPlasticEnterFrom = this.fromMvSource;
        int iHashCode5 = (iHashCode4 + (pixelPlasticEnterFrom == null ? 0 : pixelPlasticEnterFrom.hashCode())) * 31;
        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob = this.albumAutoFilmPerformanceMob;
        int iHashCode6 = (iHashCode5 + (albumAutoFilmPerformanceMob == null ? 0 : albumAutoFilmPerformanceMob.hashCode())) * 31;
        PixelPlasticEnterFrom pixelPlasticEnterFrom2 = this.fromMvScene;
        int iHashCode7 = (iHashCode6 + (pixelPlasticEnterFrom2 == null ? 0 : pixelPlasticEnterFrom2.hashCode())) * 31;
        String str3 = this.plusIconType;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.musicId;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.isDynamicTemplate) * 31;
        String str5 = this.templateTransitionPath;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PixelPlasticContextModel(shootWay=" + this.shootWay + ", creationId=" + this.creationId + ", albumPrevPage=" + this.albumPrevPage + ", mvSource=" + this.mvSource + ", enterFrom=" + this.enterFrom + ", mvDetailType=" + this.mvDetailType + ", performanceMob=" + this.performanceMob + ", extra=" + this.extra + ", fromMvSource=" + this.fromMvSource + ", albumAutoFilmPerformanceMob=" + this.albumAutoFilmPerformanceMob + ", fromMvScene=" + this.fromMvScene + ", plusIconType=" + this.plusIconType + ", musicId=" + this.musicId + ", isDynamicTemplate=" + this.isDynamicTemplate + ", templateTransitionPath=" + this.templateTransitionPath + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.shootWay);
        dest.writeString(this.creationId);
        dest.writeString(this.albumPrevPage);
        dest.writeParcelable(this.mvSource, i);
        dest.writeString(this.enterFrom);
        dest.writeString(this.mvDetailType);
        this.performanceMob.writeToParcel(dest, i);
        PixelPlasticExtra pixelPlasticExtra = this.extra;
        if (pixelPlasticExtra == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pixelPlasticExtra.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.fromMvSource, i);
        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob = this.albumAutoFilmPerformanceMob;
        if (albumAutoFilmPerformanceMob == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            albumAutoFilmPerformanceMob.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.fromMvScene, i);
        dest.writeString(this.plusIconType);
        dest.writeString(this.musicId);
        dest.writeInt(this.isDynamicTemplate);
        dest.writeString(this.templateTransitionPath);
    }

    public final AlbumAutoFilmPerformanceMob getAlbumAutoFilmPerformanceMob() {
        return this.albumAutoFilmPerformanceMob;
    }

    public final String getAlbumPrevPage() {
        return this.albumPrevPage;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final PixelPlasticExtra getExtra() {
        return this.extra;
    }

    public final PixelPlasticEnterFrom getFromMvScene() {
        return this.fromMvScene;
    }

    public final PixelPlasticEnterFrom getFromMvSource() {
        return this.fromMvSource;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMvDetailType() {
        return this.mvDetailType;
    }

    public final PixelPlasticEnterFrom getMvSource() {
        return this.mvSource;
    }

    public final PixelPlasticPerformanceMob getPerformanceMob() {
        return this.performanceMob;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getTemplateTransitionPath() {
        return this.templateTransitionPath;
    }

    public final int isDynamicTemplate() {
        return this.isDynamicTemplate;
    }

    public final void setDynamicTemplate(int i) {
        this.isDynamicTemplate = i;
    }

    public PixelPlasticContextModel(String shootWay, String str, String albumPrevPage, PixelPlasticEnterFrom mvSource, String enterFrom, String str2, PixelPlasticPerformanceMob performanceMob, PixelPlasticExtra pixelPlasticExtra, PixelPlasticEnterFrom pixelPlasticEnterFrom, AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob, PixelPlasticEnterFrom pixelPlasticEnterFrom2, String str3, String str4, int i, String str5) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(albumPrevPage, "albumPrevPage");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(performanceMob, "performanceMob");
        this.shootWay = shootWay;
        this.creationId = str;
        this.albumPrevPage = albumPrevPage;
        this.mvSource = mvSource;
        this.enterFrom = enterFrom;
        this.mvDetailType = str2;
        this.performanceMob = performanceMob;
        this.extra = pixelPlasticExtra;
        this.fromMvSource = pixelPlasticEnterFrom;
        this.albumAutoFilmPerformanceMob = albumAutoFilmPerformanceMob;
        this.fromMvScene = pixelPlasticEnterFrom2;
        this.plusIconType = str3;
        this.musicId = str4;
        this.isDynamicTemplate = i;
        this.templateTransitionPath = str5;
    }
}
