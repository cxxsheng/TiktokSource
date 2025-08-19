package com.ss.android.ugc.aweme.miniluna.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.FeedResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaPlayed;
import com.ss.android.ugc.aweme.miniluna.idl.media.UgInfo;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface ILunaDailyMixApi {
    @POST("/luna/feed/song-tab")
    Observable<FeedResponse> getFeedResponse(@Body FeedParams feedParams);

    public static final class FeedParams {

        @SerializedName("did_first_use_time")
        public final Long didFirstUseTime;

        @SerializedName("feed_extra")
        public final NetFeedExtra feedExtra;

        @SerializedName("feed_mode")
        public final String feedMode;

        @SerializedName("is_did_first_request")
        public final boolean isDidFirstRequest;

        @SerializedName("is_first_request")
        public final boolean isFirstRequest;

        @SerializedName("played_media")
        public final Collection<NetMediaPlayed> playedMedia;

        @SerializedName("selected_boost")
        public final SelectedBoost selectedBoost;

        @SerializedName("with_client_cache")
        public final boolean withClientCache;

        public final Long getDidFirstUseTime() {
            return this.didFirstUseTime;
        }

        public final NetFeedExtra getFeedExtra() {
            return this.feedExtra;
        }

        public final String getFeedMode() {
            return this.feedMode;
        }

        public final Collection<NetMediaPlayed> getPlayedMedia() {
            return this.playedMedia;
        }

        public final SelectedBoost getSelectedBoost() {
            return this.selectedBoost;
        }

        public final boolean getWithClientCache() {
            return this.withClientCache;
        }

        public final boolean isDidFirstRequest() {
            return this.isDidFirstRequest;
        }

        public final boolean isFirstRequest() {
            return this.isFirstRequest;
        }

        public FeedParams(SelectedBoost selectedBoost, boolean z, boolean z2, String str, boolean z3, Collection<NetMediaPlayed> collection, Long l, NetFeedExtra netFeedExtra) {
            this.selectedBoost = selectedBoost;
            this.isFirstRequest = z;
            this.isDidFirstRequest = z2;
            this.feedMode = str;
            this.withClientCache = z3;
            this.playedMedia = collection;
            this.didFirstUseTime = l;
            this.feedExtra = netFeedExtra;
        }
    }

    /* loaded from: classes2.dex */
    public static final class NetFeedExtra {
        public UgInfo ugInfo;

        public final NetFeedExtra copy(UgInfo ugInfo) {
            return new NetFeedExtra(ugInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NetFeedExtra) && Intrinsics.areEqual(this.ugInfo, ((NetFeedExtra) obj).ugInfo);
        }

        public int hashCode() {
            UgInfo ugInfo = this.ugInfo;
            if (ugInfo == null) {
                return 0;
            }
            return ugInfo.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetFeedExtra(ugInfo=");
            sb.append(this.ugInfo);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final UgInfo getUgInfo() {
            return this.ugInfo;
        }

        public NetFeedExtra() {
            this(null);
        }

        public final void setUgInfo(UgInfo ugInfo) {
            this.ugInfo = ugInfo;
        }

        public NetFeedExtra(UgInfo ugInfo) {
            this.ugInfo = ugInfo;
        }
    }

    /* loaded from: classes.dex */
    public static final class SelectedBoost {

        @SerializedName("is_device_first_request")
        public final Boolean isDeviceFirstRequest;

        @SerializedName("selected_artists")
        public final List<String> selectedArtists;

        @SerializedName("selected_genres_v2")
        public final List<String> selectedGenresV2;

        @SerializedName("selected_langs")
        public final List<String> selectedLangs;

        @SerializedName("selected_time")
        public final Long selectedTime;

        public final SelectedBoost copy(List<String> list, List<String> list2, List<String> list3, Boolean bool, Long l) {
            return new SelectedBoost(list, list2, list3, bool, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelectedBoost)) {
                return false;
            }
            SelectedBoost selectedBoost = (SelectedBoost) obj;
            return Intrinsics.areEqual(this.selectedGenresV2, selectedBoost.selectedGenresV2) && Intrinsics.areEqual(this.selectedLangs, selectedBoost.selectedLangs) && Intrinsics.areEqual(this.selectedArtists, selectedBoost.selectedArtists) && Intrinsics.areEqual(this.isDeviceFirstRequest, selectedBoost.isDeviceFirstRequest) && Intrinsics.areEqual(this.selectedTime, selectedBoost.selectedTime);
        }

        public int hashCode() {
            List<String> list = this.selectedGenresV2;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.selectedLangs;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.selectedArtists;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            Boolean bool = this.isDeviceFirstRequest;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            Long l = this.selectedTime;
            return iHashCode4 + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SelectedBoost(selectedGenresV2=");
            sb.append(this.selectedGenresV2);
            sb.append(", selectedLangs=");
            sb.append(this.selectedLangs);
            sb.append(", selectedArtists=");
            sb.append(this.selectedArtists);
            sb.append(", isDeviceFirstRequest=");
            sb.append(this.isDeviceFirstRequest);
            sb.append(", selectedTime=");
            sb.append(this.selectedTime);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<String> getSelectedArtists() {
            return this.selectedArtists;
        }

        public final List<String> getSelectedGenresV2() {
            return this.selectedGenresV2;
        }

        public final List<String> getSelectedLangs() {
            return this.selectedLangs;
        }

        public final Long getSelectedTime() {
            return this.selectedTime;
        }

        public final Boolean isDeviceFirstRequest() {
            return this.isDeviceFirstRequest;
        }

        public SelectedBoost(List<String> list, List<String> list2, List<String> list3, Boolean bool, Long l) {
            this.selectedGenresV2 = list;
            this.selectedLangs = list2;
            this.selectedArtists = list3;
            this.isDeviceFirstRequest = bool;
            this.selectedTime = l;
        }
    }
}
