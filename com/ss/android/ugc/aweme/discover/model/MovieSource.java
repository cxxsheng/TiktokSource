package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MovieSource implements Serializable, Parcelable {
    public static final Parcelable.Creator<MovieSource> CREATOR = new C445510HSg(MovieSource.class);

    @SerializedName("album_group_id")
    public String agid;

    @SerializedName("album_id")
    public String albumId;

    @SerializedName("cid")
    public String cid;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("desc")
    public String desc;

    @SerializedName("duration")
    public double duration;

    @SerializedName("episode_list")
    public List<EpisodeData> episodesList;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("latest_seqs_count")
    public int latestSeqsCount;

    @SerializedName("movie_module")
    public MovieModule movieModule;

    @SerializedName("mp_icon")
    public String mpIcon;

    @SerializedName("mp_id")
    public int mpId;

    @SerializedName("mp_name")
    public String mpName;

    @SerializedName("payment_status")
    public int paymentStatus;

    @SerializedName("play_word")
    public String playWord;

    @SerializedName("lvideo_tag")
    public LongVideoTag posterTag;

    @SerializedName("lvideo_tag_light")
    public LongVideoTag posterTagLight;

    @SerializedName("poster_tag_type")
    public int posterTagType;

    @SerializedName("release_date")
    public long releaseDate;

    @SerializedName("schema")
    public String schema;

    @SerializedName("schema_type")
    public int schemaType;

    @SerializedName("current_count")
    public int seqsCount;

    @SerializedName("status")
    public int status;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("seqs_count")
    public int totalSeqsCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.albumId);
        parcel.writeInt(this.latestSeqsCount);
        parcel.writeInt(this.seqsCount);
        parcel.writeInt(this.totalSeqsCount);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.cover, i);
        parcel.writeDouble(this.duration);
        parcel.writeInt(this.mpId);
        parcel.writeString(this.mpIcon);
        parcel.writeInt(this.paymentStatus);
        parcel.writeLong(this.releaseDate);
        parcel.writeStringList(this.tags);
        parcel.writeTypedList(this.episodesList);
        parcel.writeString(this.playWord);
        parcel.writeInt(this.status);
        parcel.writeByte(this.hasMore ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mpName);
        parcel.writeString(this.schema);
        parcel.writeString(this.cid);
        parcel.writeString(this.agid);
        parcel.writeParcelable(this.movieModule, i);
        parcel.writeInt(this.schemaType);
        parcel.writeInt(this.posterTagType);
        parcel.writeParcelable(this.posterTag, i);
        parcel.writeParcelable(this.posterTagLight, i);
    }

    public final String getAgid() {
        return this.agid;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getCid() {
        return this.cid;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final List<EpisodeData> getEpisodesList() {
        return this.episodesList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getLatestSeqsCount() {
        return this.latestSeqsCount;
    }

    public final MovieModule getMovieModule() {
        return this.movieModule;
    }

    public final String getMpIcon() {
        return this.mpIcon;
    }

    public final int getMpId() {
        return this.mpId;
    }

    public final String getMpName() {
        return this.mpName;
    }

    public final int getPaymentStatus() {
        return this.paymentStatus;
    }

    public final String getPlayWord() {
        return this.playWord;
    }

    public final LongVideoTag getPosterTag() {
        return this.posterTag;
    }

    public final LongVideoTag getPosterTagLight() {
        return this.posterTagLight;
    }

    public final int getPosterTagType() {
        return this.posterTagType;
    }

    public final long getReleaseDate() {
        return this.releaseDate;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final int getSeqsCount() {
        return this.seqsCount;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalSeqsCount() {
        return this.totalSeqsCount;
    }

    public MovieSource() {
        this.releaseDate = -1L;
        this.status = -1;
    }

    public final EpisodeData getFirstEpisodeData() {
        List<EpisodeData> list = this.episodesList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                List<EpisodeData> list2 = this.episodesList;
                Intrinsics.checkNotNull(list2);
                return list2.get(0);
            }
            return null;
        }
        return null;
    }

    public String toString() {
        return "MovieSource(albumId=" + this.albumId + ", latestSeqsCount=" + this.latestSeqsCount + ", seqsCount=" + this.seqsCount + ", totalSeqsCount=" + this.totalSeqsCount + ", title=" + this.title + ", desc=" + this.desc + ", cover=" + this.cover + ", duration=" + this.duration + ", mpId=" + this.mpId + ", mpIcon=" + this.mpIcon + ", paymentStatus=" + this.paymentStatus + ", releaseDate=" + this.releaseDate + ", tags=" + this.tags + ", episodesList=" + this.episodesList + ", playWord=" + this.playWord + ", status=" + this.status + ", hasMore=" + this.hasMore + ", mpName=" + this.mpName + ", schema=" + this.schema + ", cid=" + this.cid + ", agid=" + this.agid + ", movieModule=" + this.movieModule + ", schemaType=" + this.schemaType + ", posterTag=$, posterTagType=" + this.posterTagType + ')';
    }

    public final void setAgid(String str) {
        this.agid = str;
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDuration(double d) {
        this.duration = d;
    }

    public final void setEpisodesList(List<EpisodeData> list) {
        this.episodesList = list;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setLatestSeqsCount(int i) {
        this.latestSeqsCount = i;
    }

    public final void setMovieModule(MovieModule movieModule) {
        this.movieModule = movieModule;
    }

    public final void setMpIcon(String str) {
        this.mpIcon = str;
    }

    public final void setMpId(int i) {
        this.mpId = i;
    }

    public final void setMpName(String str) {
        this.mpName = str;
    }

    public final void setPaymentStatus(int i) {
        this.paymentStatus = i;
    }

    public final void setPlayWord(String str) {
        this.playWord = str;
    }

    public final void setPosterTag(LongVideoTag longVideoTag) {
        this.posterTag = longVideoTag;
    }

    public final void setPosterTagLight(LongVideoTag longVideoTag) {
        this.posterTagLight = longVideoTag;
    }

    public final void setPosterTagType(int i) {
        this.posterTagType = i;
    }

    public final void setReleaseDate(long j) {
        this.releaseDate = j;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSchemaType(int i) {
        this.schemaType = i;
    }

    public final void setSeqsCount(int i) {
        this.seqsCount = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTotalSeqsCount(int i) {
        this.totalSeqsCount = i;
    }

    public MovieSource(Parcel parcel) {
        boolean z;
        this.releaseDate = -1L;
        this.status = -1;
        this.albumId = parcel.readString();
        this.latestSeqsCount = parcel.readInt();
        this.seqsCount = parcel.readInt();
        this.totalSeqsCount = parcel.readInt();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.duration = parcel.readDouble();
        this.mpId = parcel.readInt();
        this.mpIcon = parcel.readString();
        this.paymentStatus = parcel.readInt();
        this.releaseDate = parcel.readLong();
        this.tags = parcel.createStringArrayList();
        this.episodesList = parcel.createTypedArrayList(EpisodeData.CREATOR);
        this.playWord = parcel.readString();
        this.status = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasMore = z;
        this.mpName = parcel.readString();
        this.schema = parcel.readString();
        this.cid = parcel.readString();
        this.agid = parcel.readString();
        this.movieModule = (MovieModule) parcel.readParcelable(MovieModule.class.getClassLoader());
        this.schemaType = parcel.readInt();
        this.posterTagType = parcel.readInt();
        this.posterTag = (LongVideoTag) parcel.readParcelable(LongVideoTag.class.getClassLoader());
        this.posterTagLight = (LongVideoTag) parcel.readParcelable(LongVideoTag.class.getClassLoader());
    }
}
