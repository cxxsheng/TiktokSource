package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C102S;
import X.C1760740voL;
import X.C2188471AeA;
import X.C2194851AoS;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbumLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.DigitalAssetInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class Track implements Parcelable {
    public static final C2194851AoS CREATOR = new Parcelable.Creator<Track>() { // from class: X.1AoS
        @Override // android.os.Parcelable.Creator
        public final Track[] newArray(int i) {
            return new Track[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Track createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Track(parcel);
        }
    };
    public NetAlbumLink album;
    public String albumId;
    public transient String anchorText;
    public ArrayList<NetArtistLink> artists;
    public List<BitRateInfo> bitRates;
    public final ArrayMap<String, String> cardContext;
    public NetChorus chorus;
    public NetTrackColors colors;
    public int countCollected;
    public int countComments;
    public int countPlayed;
    public int countShared;
    public String debugInfo;
    public DigitalAssetInfo digitalTrackInfo;
    public long duration;
    public volatile transient Long expireAt;
    public boolean explicit;
    public Boolean fromFeed;
    public NetTrackHighlight highlight;
    public String id;
    public boolean instrumental;
    public boolean isCollected;
    public transient boolean isInPlayable;
    public boolean isOriginal;
    public Boolean isPostCommentInLessComments;

    @SerializedName("is_preview")
    public boolean isPreview;
    public NetLimitedFreeInfo limitedFreeInfo;
    public NetMediaType mediaType;

    @SerializedName("mini_luna_anchor")
    public NetTrackAnchor miniLunaAnchor;
    public String miniLunaStatus;
    public String name;
    public boolean onlyVipDownload;
    public boolean onlyVipPlayable;

    @SerializedName("test")
    public transient int playedMills;
    public volatile transient PlayerInfo playerInfo;
    public volatile transient String preMcheckLogId;
    public volatile transient int preRiskResult;
    public NetTrackPreview preview;
    public List<String> qualityOnlyVipCanPlay;
    public transient String recCommentHashTagId;
    public transient String recCommentId;
    public transient Integer recCommentShowReason;
    public String relationMedia;
    public String requestId;
    public String sceneName;

    @SerializedName("share_status")
    public int shareStatus;
    public String showCoverLunaAnchorScene;
    public NetSongMakerTeam songMakerTeam;
    public String sourceQueue;
    public int status;
    public String subName;
    public long timePublished;
    public volatile transient TrackLyric trackLyric;
    public String vid;
    public Integer vocal;
    public final Lazy weakReference$delegate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final NetAlbumLink getAlbum() {
        return this.album;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAnchorText() {
        return this.anchorText;
    }

    public final ArrayList<NetArtistLink> getArtists() {
        return this.artists;
    }

    public final List<BitRateInfo> getBitRates() {
        return this.bitRates;
    }

    public final ArrayMap<String, String> getCardContext() {
        return this.cardContext;
    }

    public final NetChorus getChorus() {
        return this.chorus;
    }

    public final NetTrackColors getColors() {
        return this.colors;
    }

    public final int getCountCollected() {
        return this.countCollected;
    }

    public final int getCountComments() {
        return this.countComments;
    }

    public final int getCountPlayed() {
        return this.countPlayed;
    }

    public final int getCountShared() {
        return this.countShared;
    }

    public final String getDebugInfo() {
        return this.debugInfo;
    }

    public final DigitalAssetInfo getDigitalTrackInfo() {
        return this.digitalTrackInfo;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Long getExpireAt() {
        return this.expireAt;
    }

    public final boolean getExplicit() {
        return this.explicit;
    }

    public final Boolean getFromFeed() {
        return this.fromFeed;
    }

    public final NetTrackHighlight getHighlight() {
        return this.highlight;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getInstrumental() {
        return this.instrumental;
    }

    public final NetLimitedFreeInfo getLimitedFreeInfo() {
        return this.limitedFreeInfo;
    }

    public final NetMediaType getMediaType() {
        return this.mediaType;
    }

    public final NetTrackAnchor getMiniLunaAnchor() {
        return this.miniLunaAnchor;
    }

    public final String getMiniLunaStatus() {
        return this.miniLunaStatus;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getOnlyVipDownload() {
        return this.onlyVipDownload;
    }

    public final boolean getOnlyVipPlayable() {
        return this.onlyVipPlayable;
    }

    public final int getPlayedMills() {
        return this.playedMills;
    }

    public final PlayerInfo getPlayerInfo() {
        return this.playerInfo;
    }

    public final String getPreMcheckLogId() {
        return this.preMcheckLogId;
    }

    public final int getPreRiskResult() {
        return this.preRiskResult;
    }

    public final NetTrackPreview getPreview() {
        return this.preview;
    }

    public final List<String> getQualityOnlyVipCanPlay() {
        return this.qualityOnlyVipCanPlay;
    }

    public final String getRecCommentHashTagId() {
        return this.recCommentHashTagId;
    }

    public final String getRecCommentId() {
        return this.recCommentId;
    }

    public final Integer getRecCommentShowReason() {
        return this.recCommentShowReason;
    }

    public final String getRelationMedia() {
        return this.relationMedia;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    public final String getShowCoverLunaAnchorScene() {
        return this.showCoverLunaAnchorScene;
    }

    public final NetSongMakerTeam getSongMakerTeam() {
        return this.songMakerTeam;
    }

    public final String getSourceQueue() {
        return this.sourceQueue;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubName() {
        return this.subName;
    }

    public final long getTimePublished() {
        return this.timePublished;
    }

    public final TrackLyric getTrackLyric() {
        return this.trackLyric;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getVocal() {
        return this.vocal;
    }

    public final String groupId() {
        return this.id;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isInPlayable() {
        return this.isInPlayable;
    }

    public final boolean isOriginal() {
        return this.isOriginal;
    }

    public final Boolean isPostCommentInLessComments() {
        return this.isPostCommentInLessComments;
    }

    public final boolean isPreview() {
        return this.isPreview;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public final WeakReference<Track> getWeakReference() {
        return (WeakReference) this.weakReference$delegate.getValue();
    }

    public final boolean isInstrumental() {
        Integer num = this.vocal;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final Track clone() {
        Track track = new Track();
        track.update(this);
        track.debugInfo = this.debugInfo;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll((ArrayMap) track.cardContext, (ArrayMap) this.cardContext);
        track.anchorText = this.anchorText;
        track.recCommentId = this.recCommentId;
        track.recCommentHashTagId = this.recCommentHashTagId;
        return track;
    }

    public final boolean isExpired() {
        long jLIZIZ = C102S.LIZIZ();
        Long l = this.expireAt;
        if (l == null || jLIZIZ >= l.longValue()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trackId: ");
        sb.append(this.id);
        sb.append(", trackName: ");
        sb.append(this.name);
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAuthorIdList() {
        ArrayList<NetArtistLink> arrayList = this.artists;
        ArrayList arrayList2 = new ArrayList();
        Iterator<NetArtistLink> it = arrayList.iterator();
        while (it.hasNext()) {
            NetArtistLink next = it.next();
            String id = next.getId();
            if (StringsKt__StringsKt.isBlank(id)) {
                UserBrief userInfo = next.getUserInfo();
                if (userInfo != null) {
                    id = userInfo.getId();
                }
            }
            if (id != null) {
                arrayList2.add(id);
            }
        }
        return arrayList2;
    }

    public final List<String> getAuthorUserIdList() {
        String id;
        ArrayList<NetArtistLink> arrayList = this.artists;
        ArrayList arrayList2 = new ArrayList();
        Iterator<NetArtistLink> it = arrayList.iterator();
        while (it.hasNext()) {
            UserBrief userInfo = it.next().getUserInfo();
            if (userInfo != null && (id = userInfo.getId()) != null) {
                arrayList2.add(id);
            }
        }
        return arrayList2;
    }

    public Track() {
        this.id = "";
        this.name = "";
        this.albumId = "";
        this.vid = "";
        this.album = new NetAlbumLink("", "", new UrlInfo(), new UrlInfo(), 0L);
        this.artists = new ArrayList<>();
        this.preview = new NetTrackPreview();
        this.bitRates = CollectionsKt__CollectionsKt.emptyList();
        this.preRiskResult = -1;
        this.cardContext = new ArrayMap<>();
        this.playedMills = -1;
        this.weakReference$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 846));
    }

    public final void attachAnchorText(String str) {
        this.anchorText = str;
    }

    public final void attachDebugInfo(String str) {
        this.debugInfo = str;
    }

    public final void setChorus(NetChorus netChorus) {
        this.chorus = netChorus;
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setColors(NetTrackColors netTrackColors) {
        this.colors = netTrackColors;
    }

    public final void setCountCollected(int i) {
        this.countCollected = i;
    }

    public final void setCountComments(int i) {
        this.countComments = i;
    }

    public final void setCountPlayed(int i) {
        this.countPlayed = i;
    }

    public final void setCountShared(int i) {
        this.countShared = i;
    }

    public final void setDigitalTrackInfo(DigitalAssetInfo digitalAssetInfo) {
        this.digitalTrackInfo = digitalAssetInfo;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setExpireAt(Long l) {
        this.expireAt = l;
    }

    public final void setExplicit(boolean z) {
        this.explicit = z;
    }

    public final void setFromFeed(Boolean bool) {
        this.fromFeed = bool;
    }

    public final void setHighlight(NetTrackHighlight netTrackHighlight) {
        this.highlight = netTrackHighlight;
    }

    public final void setInPlayable(boolean z) {
        this.isInPlayable = z;
    }

    public final void setInstrumental(boolean z) {
        this.instrumental = z;
    }

    public final void setLimitedFreeInfo(NetLimitedFreeInfo netLimitedFreeInfo) {
        this.limitedFreeInfo = netLimitedFreeInfo;
    }

    public final void setMediaType(NetMediaType netMediaType) {
        this.mediaType = netMediaType;
    }

    public final void setMiniLunaAnchor(NetTrackAnchor netTrackAnchor) {
        this.miniLunaAnchor = netTrackAnchor;
    }

    public final void setMiniLunaStatus(String str) {
        this.miniLunaStatus = str;
    }

    public final void setOnlyVipDownload(boolean z) {
        this.onlyVipDownload = z;
    }

    public final void setOnlyVipPlayable(boolean z) {
        this.onlyVipPlayable = z;
    }

    public final void setOriginal(boolean z) {
        this.isOriginal = z;
    }

    public final void setPlayedMills(int i) {
        this.playedMills = i;
    }

    public final void setPlayerInfo(PlayerInfo playerInfo) {
        this.playerInfo = playerInfo;
    }

    public final void setPostCommentInLessComments(Boolean bool) {
        this.isPostCommentInLessComments = bool;
    }

    public final void setPreMcheckLogId(String str) {
        this.preMcheckLogId = str;
    }

    public final void setPreRiskResult(int i) {
        this.preRiskResult = i;
    }

    public final void setPreview(boolean z) {
        this.isPreview = z;
    }

    public final void setQualityOnlyVipCanPlay(List<String> list) {
        this.qualityOnlyVipCanPlay = list;
    }

    public final void setRelationMedia(String str) {
        this.relationMedia = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setSceneName(String str) {
        this.sceneName = str;
    }

    public final void setShareStatus(int i) {
        this.shareStatus = i;
    }

    public final void setShowCoverLunaAnchorScene(String str) {
        this.showCoverLunaAnchorScene = str;
    }

    public final void setSongMakerTeam(NetSongMakerTeam netSongMakerTeam) {
        this.songMakerTeam = netSongMakerTeam;
    }

    public final void setSourceQueue(String str) {
        this.sourceQueue = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setSubName(String str) {
        this.subName = str;
    }

    public final void setTimePublished(long j) {
        this.timePublished = j;
    }

    public final void setTrackLyric(TrackLyric trackLyric) {
        this.trackLyric = trackLyric;
    }

    public final void setVocal(Integer num) {
        this.vocal = num;
    }

    public final void setAlbum(NetAlbumLink netAlbumLink) {
        Intrinsics.checkNotNullParameter(netAlbumLink, "<set-?>");
        this.album = netAlbumLink;
    }

    public final void setAlbumId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumId = str;
    }

    public final void setArtists(ArrayList<NetArtistLink> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.artists = arrayList;
    }

    public final void setBitRates(List<BitRateInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bitRates = list;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPreview(NetTrackPreview netTrackPreview) {
        Intrinsics.checkNotNullParameter(netTrackPreview, "<set-?>");
        this.preview = netTrackPreview;
    }

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    public final void attachCardContext(Map<String, String> map) {
        if (map == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll(this.cardContext, map);
    }

    public final String getAllArtistId(String separator) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        return CollectionsKt___CollectionsKt.joinToString$default(this.artists, separator, null, null, 0, null, AFLambdaS405S0000000_46.get$arr$(191), 30, null);
    }

    public boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof Track)) {
            return false;
        }
        if (this.id.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(obj, Boolean.valueOf(z))) {
            if (this != obj) {
                return false;
            }
        } else if (this != obj && !Intrinsics.areEqual(this.id, ((Track) obj).id)) {
            return false;
        }
        return true;
    }

    public final String getAllArtistName(String separate) {
        UserBrief userInfo;
        Intrinsics.checkNotNullParameter(separate, "separate");
        if (this.artists.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<NetArtistLink> it = this.artists.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            NetArtistLink next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            NetArtistLink netArtistLink = next;
            if (stringBuffer.length() > 0) {
                stringBuffer.append(separate);
            }
            Intrinsics.checkNotNullParameter(netArtistLink, "<this>");
            String name = netArtistLink.getName();
            if (name.length() == 0 && ((userInfo = netArtistLink.getUserInfo()) == null || (name = userInfo.getNickname()) == null)) {
                name = "";
            }
            stringBuffer.append(name);
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Track(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.id = string == null ? "" : string;
        String string2 = parcel.readString();
        this.name = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.subName = string3 == null ? "" : string3;
        this.duration = parcel.readLong();
        this.timePublished = parcel.readLong();
        this.countComments = parcel.readInt();
        this.countCollected = parcel.readInt();
        this.countPlayed = parcel.readInt();
        this.countShared = parcel.readInt();
        this.isCollected = C1760740voL.LIZ(parcel);
        String string4 = parcel.readString();
        this.vid = string4 != null ? string4 : "";
        this.fromFeed = Boolean.valueOf(C1760740voL.LIZ(parcel));
        this.debugInfo = parcel.readString();
        this.qualityOnlyVipCanPlay = parcel.createStringArrayList();
        this.songMakerTeam = (NetSongMakerTeam) parcel.readParcelable(NetSongMakerTeam.class.getClassLoader());
        this.preRiskResult = parcel.readInt();
        this.preMcheckLogId = parcel.readString();
        C2188471AeA c2188471AeA = NetMediaType.Companion;
        String string5 = parcel.readString();
        c2188471AeA.getClass();
        this.mediaType = C2188471AeA.LIZ(string5);
        this.relationMedia = parcel.readString();
        this.explicit = C1760740voL.LIZ(parcel);
        this.digitalTrackInfo = (DigitalAssetInfo) parcel.readParcelable(DigitalAssetInfo.class.getClassLoader());
        this.colors = (NetTrackColors) parcel.readParcelable(NetTrackColors.class.getClassLoader());
        this.expireAt = Long.valueOf(parcel.readLong());
        this.limitedFreeInfo = (NetLimitedFreeInfo) parcel.readParcelable(NetLimitedFreeInfo.class.getClassLoader());
        this.miniLunaAnchor = (NetTrackAnchor) parcel.readParcelable(NetTrackAnchor.class.getClassLoader());
    }

    public final Track update(Track track) {
        if (track == null) {
            return this;
        }
        this.id = track.id;
        this.name = track.name;
        this.subName = track.subName;
        this.duration = track.duration;
        this.timePublished = track.timePublished;
        this.countComments = track.countComments;
        this.countShared = track.countShared;
        this.countCollected = track.countCollected;
        this.countPlayed = track.countPlayed;
        this.isCollected = track.isCollected;
        this.vid = track.vid;
        this.instrumental = track.instrumental;
        this.status = track.status;
        this.onlyVipDownload = track.onlyVipDownload;
        this.onlyVipPlayable = track.onlyVipPlayable;
        this.qualityOnlyVipCanPlay = track.qualityOnlyVipCanPlay;
        this.artists = track.artists;
        this.trackLyric = track.trackLyric;
        this.preview = track.preview;
        this.chorus = track.chorus;
        this.highlight = track.highlight;
        this.fromFeed = track.fromFeed;
        this.playerInfo = track.playerInfo;
        this.bitRates = track.bitRates;
        this.songMakerTeam = track.songMakerTeam;
        this.preRiskResult = track.preRiskResult;
        this.preMcheckLogId = track.preMcheckLogId;
        this.mediaType = track.mediaType;
        this.relationMedia = track.relationMedia;
        this.explicit = track.explicit;
        this.digitalTrackInfo = track.digitalTrackInfo;
        this.colors = track.colors;
        this.expireAt = track.expireAt;
        this.limitedFreeInfo = track.limitedFreeInfo;
        NetTrackAnchor netTrackAnchor = track.miniLunaAnchor;
        if (netTrackAnchor != null && this.miniLunaAnchor == null) {
            this.miniLunaAnchor = netTrackAnchor;
        }
        return this;
    }

    public final void updateMediaStats(NetMediaStats stats, Boolean bool) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.countComments = stats.getCountComment();
        this.countCollected = stats.getCountCollected();
        this.countShared = stats.getCountShared();
        this.countPlayed = stats.getCountPlayed();
        this.isPostCommentInLessComments = bool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        String serverValue;
        long jLongValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.subName);
        dest.writeLong(this.duration);
        dest.writeLong(this.timePublished);
        dest.writeInt(this.countComments);
        dest.writeInt(this.countCollected);
        dest.writeInt(this.countPlayed);
        dest.writeInt(this.countShared);
        C1760740voL.LIZIZ(dest, Boolean.valueOf(this.isCollected));
        dest.writeString(this.vid);
        C1760740voL.LIZIZ(dest, this.fromFeed);
        dest.writeString(this.debugInfo);
        dest.writeStringList(this.qualityOnlyVipCanPlay);
        dest.writeParcelable(this.songMakerTeam, i);
        dest.writeInt(this.preRiskResult);
        dest.writeString(this.preMcheckLogId);
        NetMediaType netMediaType = this.mediaType;
        if (netMediaType != null) {
            serverValue = netMediaType.getServerValue();
        } else {
            serverValue = null;
        }
        dest.writeString(serverValue);
        dest.writeString(this.relationMedia);
        C1760740voL.LIZIZ(dest, Boolean.valueOf(this.explicit));
        dest.writeParcelable(this.digitalTrackInfo, i);
        dest.writeParcelable(this.colors, i);
        Long l = this.expireAt;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        dest.writeLong(jLongValue);
        dest.writeParcelable(this.limitedFreeInfo, i);
        dest.writeParcelable(this.miniLunaAnchor, i);
    }

    public final void attachRecCommentInfo(String str, String str2, Integer num) {
        this.recCommentId = str;
        this.recCommentHashTagId = str2;
        this.recCommentShowReason = num;
    }
}
