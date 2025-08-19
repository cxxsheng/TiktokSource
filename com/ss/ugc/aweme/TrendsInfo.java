package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.music.model.Music;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class TrendsInfo extends Message<TrendsInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("button_action")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String buttonAction;

    @SerializedName("button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String buttonText;

    @SerializedName("collect_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public int collectStatus;

    @SerializedName("collect_trends")
    @WireField(adapter = "com.ss.ugc.aweme.CollectTrends#ADAPTER", tag = 32)
    public CollectTrends collectTrends;

    @SerializedName("display_location")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int displayLocation;

    @SerializedName("flash_mob_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public String flashMobId;

    @SerializedName("flash_mob_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GAS)
    public String flashMobTitle;

    @SerializedName("game_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GENERIC_3)
    public String gameId;

    @SerializedName("game_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GENERIC_2)
    public String gameName;

    @SerializedName("hot_label")
    @WireField(adapter = "com.ss.ugc.aweme.HotTrendsLabelStruct#ADAPTER", tag = 26)
    public HotTrendsLabelStruct hotLabel;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long id;

    @SerializedName("insert_music_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 9)
    public List<String> insertMusicIds;

    @SerializedName("major_ug_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 29)
    public long majorUgId;

    @SerializedName("material_ban_click")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 28)
    public boolean materialBanClick;

    @SerializedName("minor_ug_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public long minorUgId;

    @SerializedName("music_ban_click")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = GsonReflectExperiment.GSON_REDEX_CACHE_NEED)
    public boolean musicBanClick;

    @SerializedName("music_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 19)
    public long musicId;

    @SerializedName("original_materials")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public String originalMaterials;

    @SerializedName("share_info")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.share.ShareInfo#ADAPTER", tag = 24)
    public ShareInfo shareInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("top_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = MotionEventCompat.AXIS_LTRIGGER)
    public UrlModel topIcon;

    @SerializedName("track_pass_through")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 31)
    public String trackPassThrough;

    @SerializedName("trends_describe")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_BRAKE)
    public String trendsDescribe;

    @SerializedName("trends_label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_TILT)
    public String trendsLabel;

    @SerializedName("trends_materials")
    @WireField(adapter = "com.ss.ugc.aweme.TrendsMaterial#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public List<TrendsMaterial> trendsMaterials;

    @SerializedName("trends_music_info")
    @WireField(adapter = "com.ss.android.ugc.aweme.music.model.Music#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public List<Music> trendsMusicInfo;

    @SerializedName("trends_unified_music_group")
    @WireField(adapter = "com.ss.ugc.aweme.UnifiedMusicGroupStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public List<UnifiedMusicGroupStruct> trendsUnifiedMusicGroup;

    @SerializedName("ug_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public long ugId;

    @SerializedName("use_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long useCount;
    public static final Parcelable.Creator<TrendsInfo> CREATOR = new C445510HSg(TrendsInfo.class);
    public static final ProtoAdapter<TrendsInfo> ADAPTER = new ProtoAdapter_TrendsInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.id);
        parcel.writeString(this.title);
        parcel.writeLong(this.useCount);
        parcel.writeInt(this.displayLocation);
        parcel.writeTypedList(this.trendsMaterials);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.buttonAction);
        parcel.writeStringList(this.insertMusicIds);
        parcel.writeInt(this.collectStatus);
        parcel.writeTypedList(this.trendsMusicInfo);
        parcel.writeTypedList(this.trendsUnifiedMusicGroup);
        parcel.writeParcelable(this.topIcon, i);
        parcel.writeLong(this.ugId);
        parcel.writeLong(this.musicId);
        parcel.writeString(this.flashMobId);
        parcel.writeString(this.originalMaterials);
        parcel.writeString(this.flashMobTitle);
        parcel.writeString(this.trendsDescribe);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeString(this.trendsLabel);
        parcel.writeParcelable(this.hotLabel, i);
        parcel.writeByte(this.musicBanClick ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.materialBanClick ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.majorUgId);
        parcel.writeLong(this.minorUgId);
        parcel.writeString(this.trackPassThrough);
        parcel.writeParcelable(this.collectTrends, i);
        parcel.writeString(this.gameName);
        parcel.writeString(this.gameId);
    }

    public static final class ProtoAdapter_TrendsInfo extends ProtoAdapter<TrendsInfo> {
        public ProtoAdapter_TrendsInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, TrendsInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TrendsInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.use_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.display_location(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.trends_materials.add(TrendsMaterial.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.button_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.button_action(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                        case 10:
                        case 12:
                        case 13:
                        case 14:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 9:
                            builder.insert_music_ids.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.collect_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 15:
                            builder.trends_music_info.add(Music.ADAPTER.decode(protoReader));
                            break;
                        case 16:
                            builder.trends_unified_music_group.add(UnifiedMusicGroupStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.top_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 18:
                            builder.ug_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 19:
                            builder.music_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 20:
                            builder.flash_mob_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 21:
                            builder.original_materials(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.flash_mob_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.trends_describe(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 24:
                            builder.share_info(ShareInfo.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            builder.trends_label(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 26:
                            builder.hot_label(HotTrendsLabelStruct.ADAPTER.decode(protoReader));
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            builder.music_ban_click(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 28:
                            builder.material_ban_click(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 29:
                            builder.major_ug_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 30:
                            builder.minor_ug_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 31:
                            builder.track_pass_through(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 32:
                            builder.collect_trends(CollectTrends.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            builder.game_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            builder.game_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TrendsInfo trendsInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(trendsInfo.id));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, trendsInfo.title) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(trendsInfo.useCount));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, Integer.valueOf(trendsInfo.displayLocation)) + TrendsMaterial.ADAPTER.asRepeated().encodedSizeWithTag(5, trendsInfo.trendsMaterials) + protoAdapter2.encodedSizeWithTag(6, trendsInfo.buttonText) + protoAdapter2.encodedSizeWithTag(7, trendsInfo.buttonAction) + protoAdapter2.asRepeated().encodedSizeWithTag(9, trendsInfo.insertMusicIds) + protoAdapter3.encodedSizeWithTag(11, Integer.valueOf(trendsInfo.collectStatus)) + Music.ADAPTER.asRepeated().encodedSizeWithTag(15, trendsInfo.trendsMusicInfo) + UnifiedMusicGroupStruct.ADAPTER.asRepeated().encodedSizeWithTag(16, trendsInfo.trendsUnifiedMusicGroup) + UrlModel.ADAPTER.encodedSizeWithTag(17, trendsInfo.topIcon) + protoAdapter.encodedSizeWithTag(18, Long.valueOf(trendsInfo.ugId)) + protoAdapter.encodedSizeWithTag(19, Long.valueOf(trendsInfo.musicId)) + protoAdapter2.encodedSizeWithTag(20, trendsInfo.flashMobId) + protoAdapter2.encodedSizeWithTag(21, trendsInfo.originalMaterials) + protoAdapter2.encodedSizeWithTag(22, trendsInfo.flashMobTitle) + protoAdapter2.encodedSizeWithTag(23, trendsInfo.trendsDescribe) + ShareInfo.ADAPTER.encodedSizeWithTag(24, trendsInfo.shareInfo) + protoAdapter2.encodedSizeWithTag(25, trendsInfo.trendsLabel) + HotTrendsLabelStruct.ADAPTER.encodedSizeWithTag(26, trendsInfo.hotLabel);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(27, Boolean.valueOf(trendsInfo.musicBanClick)) + protoAdapter4.encodedSizeWithTag(28, Boolean.valueOf(trendsInfo.materialBanClick)) + protoAdapter.encodedSizeWithTag(29, Long.valueOf(trendsInfo.majorUgId)) + protoAdapter.encodedSizeWithTag(30, Long.valueOf(trendsInfo.minorUgId)) + protoAdapter2.encodedSizeWithTag(31, trendsInfo.trackPassThrough) + CollectTrends.ADAPTER.encodedSizeWithTag(32, trendsInfo.collectTrends) + protoAdapter2.encodedSizeWithTag(33, trendsInfo.gameName) + protoAdapter2.encodedSizeWithTag(34, trendsInfo.gameId) + trendsInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TrendsInfo trendsInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(trendsInfo.id));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, trendsInfo.title);
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(trendsInfo.useCount));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 4, Integer.valueOf(trendsInfo.displayLocation));
            TrendsMaterial.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, trendsInfo.trendsMaterials);
            protoAdapter2.encodeWithTag(protoWriter, 6, trendsInfo.buttonText);
            protoAdapter2.encodeWithTag(protoWriter, 7, trendsInfo.buttonAction);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 9, trendsInfo.insertMusicIds);
            protoAdapter3.encodeWithTag(protoWriter, 11, Integer.valueOf(trendsInfo.collectStatus));
            Music.ADAPTER.asRepeated().encodeWithTag(protoWriter, 15, trendsInfo.trendsMusicInfo);
            UnifiedMusicGroupStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 16, trendsInfo.trendsUnifiedMusicGroup);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 17, trendsInfo.topIcon);
            protoAdapter.encodeWithTag(protoWriter, 18, Long.valueOf(trendsInfo.ugId));
            protoAdapter.encodeWithTag(protoWriter, 19, Long.valueOf(trendsInfo.musicId));
            protoAdapter2.encodeWithTag(protoWriter, 20, trendsInfo.flashMobId);
            protoAdapter2.encodeWithTag(protoWriter, 21, trendsInfo.originalMaterials);
            protoAdapter2.encodeWithTag(protoWriter, 22, trendsInfo.flashMobTitle);
            protoAdapter2.encodeWithTag(protoWriter, 23, trendsInfo.trendsDescribe);
            ShareInfo.ADAPTER.encodeWithTag(protoWriter, 24, trendsInfo.shareInfo);
            protoAdapter2.encodeWithTag(protoWriter, 25, trendsInfo.trendsLabel);
            HotTrendsLabelStruct.ADAPTER.encodeWithTag(protoWriter, 26, trendsInfo.hotLabel);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            protoAdapter4.encodeWithTag(protoWriter, 27, Boolean.valueOf(trendsInfo.musicBanClick));
            protoAdapter4.encodeWithTag(protoWriter, 28, Boolean.valueOf(trendsInfo.materialBanClick));
            protoAdapter.encodeWithTag(protoWriter, 29, Long.valueOf(trendsInfo.majorUgId));
            protoAdapter.encodeWithTag(protoWriter, 30, Long.valueOf(trendsInfo.minorUgId));
            protoAdapter2.encodeWithTag(protoWriter, 31, trendsInfo.trackPassThrough);
            CollectTrends.ADAPTER.encodeWithTag(protoWriter, 32, trendsInfo.collectTrends);
            protoAdapter2.encodeWithTag(protoWriter, 33, trendsInfo.gameName);
            protoAdapter2.encodeWithTag(protoWriter, 34, trendsInfo.gameId);
            protoWriter.writeBytes(trendsInfo.unknownFields());
        }
    }

    public TrendsInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TrendsInfo, Builder> {
        public String button_action;
        public String button_text;
        public int collect_status;
        public CollectTrends collect_trends;
        public int display_location;
        public String flash_mob_id;
        public String flash_mob_title;
        public String game_id;
        public String game_name;
        public HotTrendsLabelStruct hot_label;
        public long id;
        public long major_ug_id;
        public boolean material_ban_click;
        public long minor_ug_id;
        public boolean music_ban_click;
        public long music_id;
        public String original_materials;
        public ShareInfo share_info;
        public String title;
        public UrlModel top_icon;
        public String track_pass_through;
        public String trends_describe;
        public String trends_label;
        public long ug_id;
        public long use_count;
        public List<TrendsMaterial> trends_materials = Internal.newMutableList();
        public List<String> insert_music_ids = Internal.newMutableList();
        public List<Music> trends_music_info = Internal.newMutableList();
        public List<UnifiedMusicGroupStruct> trends_unified_music_group = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public TrendsInfo build() {
            return new TrendsInfo(this, buildUnknownFields());
        }

        public Builder button_action(String str) {
            this.button_action = str;
            return this;
        }

        public Builder button_text(String str) {
            this.button_text = str;
            return this;
        }

        public Builder collect_trends(CollectTrends collectTrends) {
            this.collect_trends = collectTrends;
            return this;
        }

        public Builder flash_mob_id(String str) {
            this.flash_mob_id = str;
            return this;
        }

        public Builder flash_mob_title(String str) {
            this.flash_mob_title = str;
            return this;
        }

        public Builder game_id(String str) {
            this.game_id = str;
            return this;
        }

        public Builder game_name(String str) {
            this.game_name = str;
            return this;
        }

        public Builder hot_label(HotTrendsLabelStruct hotTrendsLabelStruct) {
            this.hot_label = hotTrendsLabelStruct;
            return this;
        }

        public Builder original_materials(String str) {
            this.original_materials = str;
            return this;
        }

        public Builder share_info(ShareInfo shareInfo) {
            this.share_info = shareInfo;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder top_icon(UrlModel urlModel) {
            this.top_icon = urlModel;
            return this;
        }

        public Builder track_pass_through(String str) {
            this.track_pass_through = str;
            return this;
        }

        public Builder trends_describe(String str) {
            this.trends_describe = str;
            return this;
        }

        public Builder trends_label(String str) {
            this.trends_label = str;
            return this;
        }

        public Builder insert_music_ids(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.insert_music_ids = list;
            return this;
        }

        public Builder trends_materials(List<TrendsMaterial> list) {
            Internal.checkElementsNotNull(list);
            this.trends_materials = list;
            return this;
        }

        public Builder trends_music_info(List<Music> list) {
            Internal.checkElementsNotNull(list);
            this.trends_music_info = list;
            return this;
        }

        public Builder trends_unified_music_group(List<UnifiedMusicGroupStruct> list) {
            Internal.checkElementsNotNull(list);
            this.trends_unified_music_group = list;
            return this;
        }

        public Builder collect_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.collect_status = num.intValue();
            return this;
        }

        public Builder display_location(Integer num) {
            if (num == null) {
                return this;
            }
            this.display_location = num.intValue();
            return this;
        }

        public Builder id(Long l) {
            if (l == null) {
                return this;
            }
            this.id = l.longValue();
            return this;
        }

        public Builder major_ug_id(Long l) {
            if (l == null) {
                return this;
            }
            this.major_ug_id = l.longValue();
            return this;
        }

        public Builder material_ban_click(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.material_ban_click = bool.booleanValue();
            return this;
        }

        public Builder minor_ug_id(Long l) {
            if (l == null) {
                return this;
            }
            this.minor_ug_id = l.longValue();
            return this;
        }

        public Builder music_ban_click(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.music_ban_click = bool.booleanValue();
            return this;
        }

        public Builder music_id(Long l) {
            if (l == null) {
                return this;
            }
            this.music_id = l.longValue();
            return this;
        }

        public Builder ug_id(Long l) {
            if (l == null) {
                return this;
            }
            this.ug_id = l.longValue();
            return this;
        }

        public Builder use_count(Long l) {
            if (l == null) {
                return this;
            }
            this.use_count = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.id), this.title, Long.valueOf(this.useCount), Integer.valueOf(this.displayLocation), this.trendsMaterials, this.buttonText, this.buttonAction, this.insertMusicIds, Integer.valueOf(this.collectStatus), this.trendsMusicInfo, this.trendsUnifiedMusicGroup, this.topIcon, Long.valueOf(this.ugId), Long.valueOf(this.musicId), this.flashMobId, this.originalMaterials, this.flashMobTitle, this.trendsDescribe, this.shareInfo, this.trendsLabel, this.hotLabel, Boolean.valueOf(this.musicBanClick), Boolean.valueOf(this.materialBanClick), Long.valueOf(this.majorUgId), Long.valueOf(this.minorUgId), this.trackPassThrough, this.collectTrends, this.gameName, this.gameId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.title = this.title;
        builder.use_count = this.useCount;
        builder.display_location = this.displayLocation;
        builder.trends_materials = Internal.copyOf("trendsMaterials", this.trendsMaterials);
        builder.button_text = this.buttonText;
        builder.button_action = this.buttonAction;
        builder.insert_music_ids = Internal.copyOf("insertMusicIds", this.insertMusicIds);
        builder.collect_status = this.collectStatus;
        builder.trends_music_info = Internal.copyOf("trendsMusicInfo", this.trendsMusicInfo);
        builder.trends_unified_music_group = Internal.copyOf("trendsUnifiedMusicGroup", this.trendsUnifiedMusicGroup);
        builder.top_icon = this.topIcon;
        builder.ug_id = this.ugId;
        builder.music_id = this.musicId;
        builder.flash_mob_id = this.flashMobId;
        builder.original_materials = this.originalMaterials;
        builder.flash_mob_title = this.flashMobTitle;
        builder.trends_describe = this.trendsDescribe;
        builder.share_info = this.shareInfo;
        builder.trends_label = this.trendsLabel;
        builder.hot_label = this.hotLabel;
        builder.music_ban_click = this.musicBanClick;
        builder.material_ban_click = this.materialBanClick;
        builder.major_ug_id = this.majorUgId;
        builder.minor_ug_id = this.minorUgId;
        builder.track_pass_through = this.trackPassThrough;
        builder.collect_trends = this.collectTrends;
        builder.game_name = this.gameName;
        builder.game_id = this.gameId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=");
        sb.append(this.id);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", use_count=");
        sb.append(this.useCount);
        sb.append(", display_location=");
        sb.append(this.displayLocation);
        List<TrendsMaterial> list = this.trendsMaterials;
        if (list != null && !list.isEmpty()) {
            sb.append(", trends_materials=");
            sb.append(this.trendsMaterials);
        }
        if (this.buttonText != null) {
            sb.append(", button_text=");
            sb.append(this.buttonText);
        }
        if (this.buttonAction != null) {
            sb.append(", button_action=");
            sb.append(this.buttonAction);
        }
        List<String> list2 = this.insertMusicIds;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", insert_music_ids=");
            sb.append(this.insertMusicIds);
        }
        sb.append(", collect_status=");
        sb.append(this.collectStatus);
        List<Music> list3 = this.trendsMusicInfo;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", trends_music_info=");
            sb.append(this.trendsMusicInfo);
        }
        List<UnifiedMusicGroupStruct> list4 = this.trendsUnifiedMusicGroup;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", trends_unified_music_group=");
            sb.append(this.trendsUnifiedMusicGroup);
        }
        if (this.topIcon != null) {
            sb.append(", top_icon=");
            sb.append(this.topIcon);
        }
        sb.append(", ug_id=");
        sb.append(this.ugId);
        sb.append(", music_id=");
        sb.append(this.musicId);
        if (this.flashMobId != null) {
            sb.append(", flash_mob_id=");
            sb.append(this.flashMobId);
        }
        if (this.originalMaterials != null) {
            sb.append(", original_materials=");
            sb.append(this.originalMaterials);
        }
        if (this.flashMobTitle != null) {
            sb.append(", flash_mob_title=");
            sb.append(this.flashMobTitle);
        }
        if (this.trendsDescribe != null) {
            sb.append(", trends_describe=");
            sb.append(this.trendsDescribe);
        }
        if (this.shareInfo != null) {
            sb.append(", share_info=");
            sb.append(this.shareInfo);
        }
        if (this.trendsLabel != null) {
            sb.append(", trends_label=");
            sb.append(this.trendsLabel);
        }
        if (this.hotLabel != null) {
            sb.append(", hot_label=");
            sb.append(this.hotLabel);
        }
        sb.append(", music_ban_click=");
        sb.append(this.musicBanClick);
        sb.append(", material_ban_click=");
        sb.append(this.materialBanClick);
        sb.append(", major_ug_id=");
        sb.append(this.majorUgId);
        sb.append(", minor_ug_id=");
        sb.append(this.minorUgId);
        if (this.trackPassThrough != null) {
            sb.append(", track_pass_through=");
            sb.append(this.trackPassThrough);
        }
        if (this.collectTrends != null) {
            sb.append(", collect_trends=");
            sb.append(this.collectTrends);
        }
        if (this.gameName != null) {
            sb.append(", game_name=");
            sb.append(this.gameName);
        }
        if (this.gameId != null) {
            sb.append(", game_id=");
            sb.append(this.gameId);
        }
        sb.replace(0, 2, "TrendsInfo{");
        sb.append('}');
        return sb.toString();
    }

    public TrendsInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.id = parcel.readLong();
        this.title = parcel.readString();
        this.useCount = parcel.readLong();
        this.displayLocation = parcel.readInt();
        this.trendsMaterials = parcel.createTypedArrayList(TrendsMaterial.CREATOR);
        this.buttonText = parcel.readString();
        this.buttonAction = parcel.readString();
        this.insertMusicIds = parcel.createStringArrayList();
        this.collectStatus = parcel.readInt();
        this.trendsMusicInfo = parcel.createTypedArrayList(Music.CREATOR);
        this.trendsUnifiedMusicGroup = parcel.createTypedArrayList(UnifiedMusicGroupStruct.CREATOR);
        this.topIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.ugId = parcel.readLong();
        this.musicId = parcel.readLong();
        this.flashMobId = parcel.readString();
        this.originalMaterials = parcel.readString();
        this.flashMobTitle = parcel.readString();
        this.trendsDescribe = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.trendsLabel = parcel.readString();
        this.hotLabel = (HotTrendsLabelStruct) parcel.readParcelable(HotTrendsLabelStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.musicBanClick = z;
        this.materialBanClick = parcel.readByte() != 0;
        this.majorUgId = parcel.readLong();
        this.minorUgId = parcel.readLong();
        this.trackPassThrough = parcel.readString();
        this.collectTrends = (CollectTrends) parcel.readParcelable(CollectTrends.class.getClassLoader());
        this.gameName = parcel.readString();
        this.gameId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrendsInfo)) {
            return false;
        }
        TrendsInfo trendsInfo = (TrendsInfo) obj;
        if (unknownFields().equals(trendsInfo.unknownFields()) && Internal.equals(Long.valueOf(this.id), Long.valueOf(trendsInfo.id)) && Internal.equals(this.title, trendsInfo.title) && Internal.equals(Long.valueOf(this.useCount), Long.valueOf(trendsInfo.useCount)) && Internal.equals(Integer.valueOf(this.displayLocation), Integer.valueOf(trendsInfo.displayLocation)) && Internal.equals(this.trendsMaterials, trendsInfo.trendsMaterials) && Internal.equals(this.buttonText, trendsInfo.buttonText) && Internal.equals(this.buttonAction, trendsInfo.buttonAction) && Internal.equals(this.insertMusicIds, trendsInfo.insertMusicIds) && Internal.equals(Integer.valueOf(this.collectStatus), Integer.valueOf(trendsInfo.collectStatus)) && Internal.equals(this.trendsMusicInfo, trendsInfo.trendsMusicInfo) && Internal.equals(this.trendsUnifiedMusicGroup, trendsInfo.trendsUnifiedMusicGroup) && Internal.equals(this.topIcon, trendsInfo.topIcon) && Internal.equals(Long.valueOf(this.ugId), Long.valueOf(trendsInfo.ugId)) && Internal.equals(Long.valueOf(this.musicId), Long.valueOf(trendsInfo.musicId)) && Internal.equals(this.flashMobId, trendsInfo.flashMobId) && Internal.equals(this.originalMaterials, trendsInfo.originalMaterials) && Internal.equals(this.flashMobTitle, trendsInfo.flashMobTitle) && Internal.equals(this.trendsDescribe, trendsInfo.trendsDescribe) && Internal.equals(this.shareInfo, trendsInfo.shareInfo) && Internal.equals(this.trendsLabel, trendsInfo.trendsLabel) && Internal.equals(this.hotLabel, trendsInfo.hotLabel) && Internal.equals(Boolean.valueOf(this.musicBanClick), Boolean.valueOf(trendsInfo.musicBanClick)) && Internal.equals(Boolean.valueOf(this.materialBanClick), Boolean.valueOf(trendsInfo.materialBanClick)) && Internal.equals(Long.valueOf(this.majorUgId), Long.valueOf(trendsInfo.majorUgId)) && Internal.equals(Long.valueOf(this.minorUgId), Long.valueOf(trendsInfo.minorUgId)) && Internal.equals(this.trackPassThrough, trendsInfo.trackPassThrough) && Internal.equals(this.collectTrends, trendsInfo.collectTrends) && Internal.equals(this.gameName, trendsInfo.gameName) && Internal.equals(this.gameId, trendsInfo.gameId)) {
            return true;
        }
        return false;
    }

    public TrendsInfo(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = builder.id;
        this.title = builder.title;
        this.useCount = builder.use_count;
        this.displayLocation = builder.display_location;
        this.trendsMaterials = Internal.immutableCopyOf("trendsMaterials", builder.trends_materials);
        this.buttonText = builder.button_text;
        this.buttonAction = builder.button_action;
        this.insertMusicIds = Internal.immutableCopyOf("insertMusicIds", builder.insert_music_ids);
        this.collectStatus = builder.collect_status;
        this.trendsMusicInfo = Internal.immutableCopyOf("trendsMusicInfo", builder.trends_music_info);
        this.trendsUnifiedMusicGroup = Internal.immutableCopyOf("trendsUnifiedMusicGroup", builder.trends_unified_music_group);
        this.topIcon = builder.top_icon;
        this.ugId = builder.ug_id;
        this.musicId = builder.music_id;
        this.flashMobId = builder.flash_mob_id;
        this.originalMaterials = builder.original_materials;
        this.flashMobTitle = builder.flash_mob_title;
        this.trendsDescribe = builder.trends_describe;
        this.shareInfo = builder.share_info;
        this.trendsLabel = builder.trends_label;
        this.hotLabel = builder.hot_label;
        this.musicBanClick = builder.music_ban_click;
        this.materialBanClick = builder.material_ban_click;
        this.majorUgId = builder.major_ug_id;
        this.minorUgId = builder.minor_ug_id;
        this.trackPassThrough = builder.track_pass_through;
        this.collectTrends = builder.collect_trends;
        this.gameName = builder.game_name;
        this.gameId = builder.game_id;
    }
}
