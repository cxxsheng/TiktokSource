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
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class EpisodeInfoStructNew extends Message<EpisodeInfoStructNew, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String awemeId;

    @SerializedName("charge_info")
    @WireField(adapter = "com.ss.ugc.aweme.ContentChargeStruct#ADAPTER", tag = 26)
    public ContentChargeStruct chargeInfo;

    @SerializedName("corner_mark")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int cornerMark;

    @SerializedName("corner_mark_v2")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 28)
    public int cornerMarkV2;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel cover;

    @SerializedName("cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public List<LVideoCoverStruct> coverList;

    @SerializedName("disable_record_screen")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public boolean disableRecordScreen;

    @SerializedName("duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long duration;

    @SerializedName("entrance_data")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoEntranceData#ADAPTER", tag = 21)
    public LVideoEntranceData entranceData;

    @SerializedName("episode_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String episodeId;

    @SerializedName("episode_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public long episodeType;

    @SerializedName("feed_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public String feedTitle;

    @SerializedName("highlights")
    @WireField(adapter = "com.ss.ugc.aweme.EpisodeHighlight#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GENERIC_2)
    public List<EpisodeHighlight> highlights;

    @SerializedName("history_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public int historyMsec;

    @SerializedName("interact_control")
    @WireField(adapter = "com.ss.ugc.aweme.InteractControl#ADAPTER", tag = 16)
    public InteractControl interactControl;

    @SerializedName("large_cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_BRAKE)
    public List<LVideoCoverStruct> largeCoverList;

    @SerializedName("medium_cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 24)
    public List<LVideoCoverStruct> mediumCoverList;

    @SerializedName("parent_episode_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public long parentEpisodeType;

    @SerializedName("parent_item_create_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 29)
    public long parentItemCreateTime;

    @SerializedName("pay_info")
    @WireField(adapter = "com.ss.ugc.aweme.PayInfo#ADAPTER", tag = 14)
    public PayInfo payInfo;

    @SerializedName("product_info")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentProductStruct#ADAPTER", tag = GsonReflectExperiment.GSON_REDEX_CACHE_NEED)
    public EntertainmentProductStruct productInfo;

    @SerializedName("rank")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int rank;

    @SerializedName("seek_ts_end_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 31)
    public long seekTsEndMsec;

    @SerializedName("seek_ts_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public long seekTsMsec;

    @SerializedName("seek_ts_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GAS)
    public int seekTsType;

    @SerializedName("seq")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int seq;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String subTitle;

    @SerializedName("thumb_cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_TILT)
    public List<LVideoCoverStruct> thumbCoverList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("title_info")
    @WireField(adapter = "com.ss.ugc.aweme.EpisodeTitle#ADAPTER", tag = 32)
    public EpisodeTitle titleInfo;

    @SerializedName("try_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 19)
    public int tryStatus;

    @SerializedName("update_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long updateTime;

    @SerializedName("video_info")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoInfo#ADAPTER", tag = MotionEventCompat.AXIS_GENERIC_4)
    public LVideoInfo videoInfo;

    @SerializedName("water_mark")
    @WireField(adapter = "com.ss.ugc.aweme.WaterMarkInfo#ADAPTER", tag = MotionEventCompat.AXIS_GENERIC_3)
    public WaterMarkInfo waterMark;

    @SerializedName("xigua_guide")
    @WireField(adapter = "com.ss.ugc.aweme.XiguaGuide#ADAPTER", tag = MotionEventCompat.AXIS_LTRIGGER)
    public XiguaGuide xiguaGuide;
    public static final Parcelable.Creator<EpisodeInfoStructNew> CREATOR = new C445510HSg(EpisodeInfoStructNew.class);
    public static final ProtoAdapter<EpisodeInfoStructNew> ADAPTER = new ProtoAdapter_EpisodeInfoStructNew();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.episodeId);
        parcel.writeString(this.title);
        parcel.writeInt(this.cornerMark);
        parcel.writeParcelable(this.cover, i);
        parcel.writeLong(this.duration);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.seq);
        parcel.writeString(this.subTitle);
        parcel.writeLong(this.episodeType);
        parcel.writeInt(this.rank);
        parcel.writeString(this.awemeId);
        parcel.writeTypedList(this.coverList);
        parcel.writeInt(this.historyMsec);
        parcel.writeParcelable(this.payInfo, i);
        parcel.writeByte(this.disableRecordScreen ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.interactControl, i);
        parcel.writeParcelable(this.xiguaGuide, i);
        parcel.writeString(this.feedTitle);
        parcel.writeInt(this.tryStatus);
        parcel.writeLong(this.seekTsMsec);
        parcel.writeParcelable(this.entranceData, i);
        parcel.writeInt(this.seekTsType);
        parcel.writeTypedList(this.largeCoverList);
        parcel.writeTypedList(this.mediumCoverList);
        parcel.writeTypedList(this.thumbCoverList);
        parcel.writeParcelable(this.chargeInfo, i);
        parcel.writeParcelable(this.productInfo, i);
        parcel.writeInt(this.cornerMarkV2);
        parcel.writeLong(this.parentItemCreateTime);
        parcel.writeLong(this.parentEpisodeType);
        parcel.writeLong(this.seekTsEndMsec);
        parcel.writeParcelable(this.titleInfo, i);
        parcel.writeTypedList(this.highlights);
        parcel.writeParcelable(this.waterMark, i);
        parcel.writeParcelable(this.videoInfo, i);
    }

    public static final class ProtoAdapter_EpisodeInfoStructNew extends ProtoAdapter<EpisodeInfoStructNew> {
        public ProtoAdapter_EpisodeInfoStructNew() {
            super(FieldEncoding.LENGTH_DELIMITED, EpisodeInfoStructNew.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EpisodeInfoStructNew episodeInfoStructNew) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, episodeInfoStructNew.episodeId) + protoAdapter.encodedSizeWithTag(2, episodeInfoStructNew.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(episodeInfoStructNew.cornerMark)) + UrlModel.ADAPTER.encodedSizeWithTag(4, episodeInfoStructNew.cover);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, Long.valueOf(episodeInfoStructNew.duration)) + protoAdapter3.encodedSizeWithTag(6, Long.valueOf(episodeInfoStructNew.updateTime)) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(episodeInfoStructNew.seq)) + protoAdapter.encodedSizeWithTag(8, episodeInfoStructNew.subTitle) + protoAdapter3.encodedSizeWithTag(9, Long.valueOf(episodeInfoStructNew.episodeType)) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(episodeInfoStructNew.rank)) + protoAdapter.encodedSizeWithTag(11, episodeInfoStructNew.awemeId);
            ProtoAdapter<LVideoCoverStruct> protoAdapter4 = LVideoCoverStruct.ADAPTER;
            return iEncodedSizeWithTag3 + protoAdapter4.asRepeated().encodedSizeWithTag(12, episodeInfoStructNew.coverList) + protoAdapter2.encodedSizeWithTag(13, Integer.valueOf(episodeInfoStructNew.historyMsec)) + PayInfo.ADAPTER.encodedSizeWithTag(14, episodeInfoStructNew.payInfo) + ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(episodeInfoStructNew.disableRecordScreen)) + InteractControl.ADAPTER.encodedSizeWithTag(16, episodeInfoStructNew.interactControl) + XiguaGuide.ADAPTER.encodedSizeWithTag(17, episodeInfoStructNew.xiguaGuide) + protoAdapter.encodedSizeWithTag(18, episodeInfoStructNew.feedTitle) + protoAdapter2.encodedSizeWithTag(19, Integer.valueOf(episodeInfoStructNew.tryStatus)) + protoAdapter3.encodedSizeWithTag(20, Long.valueOf(episodeInfoStructNew.seekTsMsec)) + LVideoEntranceData.ADAPTER.encodedSizeWithTag(21, episodeInfoStructNew.entranceData) + protoAdapter2.encodedSizeWithTag(22, Integer.valueOf(episodeInfoStructNew.seekTsType)) + protoAdapter4.asRepeated().encodedSizeWithTag(23, episodeInfoStructNew.largeCoverList) + protoAdapter4.asRepeated().encodedSizeWithTag(24, episodeInfoStructNew.mediumCoverList) + protoAdapter4.asRepeated().encodedSizeWithTag(25, episodeInfoStructNew.thumbCoverList) + ContentChargeStruct.ADAPTER.encodedSizeWithTag(26, episodeInfoStructNew.chargeInfo) + EntertainmentProductStruct.ADAPTER.encodedSizeWithTag(27, episodeInfoStructNew.productInfo) + protoAdapter2.encodedSizeWithTag(28, Integer.valueOf(episodeInfoStructNew.cornerMarkV2)) + protoAdapter3.encodedSizeWithTag(29, Long.valueOf(episodeInfoStructNew.parentItemCreateTime)) + protoAdapter3.encodedSizeWithTag(30, Long.valueOf(episodeInfoStructNew.parentEpisodeType)) + protoAdapter3.encodedSizeWithTag(31, Long.valueOf(episodeInfoStructNew.seekTsEndMsec)) + EpisodeTitle.ADAPTER.encodedSizeWithTag(32, episodeInfoStructNew.titleInfo) + EpisodeHighlight.ADAPTER.asRepeated().encodedSizeWithTag(33, episodeInfoStructNew.highlights) + WaterMarkInfo.ADAPTER.encodedSizeWithTag(34, episodeInfoStructNew.waterMark) + LVideoInfo.ADAPTER.encodedSizeWithTag(35, episodeInfoStructNew.videoInfo) + episodeInfoStructNew.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EpisodeInfoStructNew decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.episode_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.corner_mark(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.cover(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.duration(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.update_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.seq(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.episode_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.rank(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case 13:
                            builder.history_msec(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 14:
                            builder.pay_info(PayInfo.ADAPTER.decode(protoReader));
                            break;
                        case 15:
                            builder.disable_record_screen(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 16:
                            builder.interact_control(InteractControl.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.xigua_guide(XiguaGuide.ADAPTER.decode(protoReader));
                            break;
                        case 18:
                            builder.feed_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 19:
                            builder.try_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 20:
                            builder.seek_ts_msec(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 21:
                            builder.entrance_data(LVideoEntranceData.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.seek_ts_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.large_cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case 24:
                            builder.medium_cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            builder.thumb_cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case 26:
                            builder.charge_info(ContentChargeStruct.ADAPTER.decode(protoReader));
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            builder.product_info(EntertainmentProductStruct.ADAPTER.decode(protoReader));
                            break;
                        case 28:
                            builder.corner_mark_v2(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 29:
                            builder.parent_item_create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 30:
                            builder.parent_episode_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 31:
                            builder.seek_ts_end_msec(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 32:
                            builder.title_info(EpisodeTitle.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            builder.highlights.add(EpisodeHighlight.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            builder.water_mark(WaterMarkInfo.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            builder.video_info(LVideoInfo.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EpisodeInfoStructNew episodeInfoStructNew) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, episodeInfoStructNew.episodeId);
            protoAdapter.encodeWithTag(protoWriter, 2, episodeInfoStructNew.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(episodeInfoStructNew.cornerMark));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, episodeInfoStructNew.cover);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 5, Long.valueOf(episodeInfoStructNew.duration));
            protoAdapter3.encodeWithTag(protoWriter, 6, Long.valueOf(episodeInfoStructNew.updateTime));
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(episodeInfoStructNew.seq));
            protoAdapter.encodeWithTag(protoWriter, 8, episodeInfoStructNew.subTitle);
            protoAdapter3.encodeWithTag(protoWriter, 9, Long.valueOf(episodeInfoStructNew.episodeType));
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(episodeInfoStructNew.rank));
            protoAdapter.encodeWithTag(protoWriter, 11, episodeInfoStructNew.awemeId);
            ProtoAdapter<LVideoCoverStruct> protoAdapter4 = LVideoCoverStruct.ADAPTER;
            protoAdapter4.asRepeated().encodeWithTag(protoWriter, 12, episodeInfoStructNew.coverList);
            protoAdapter2.encodeWithTag(protoWriter, 13, Integer.valueOf(episodeInfoStructNew.historyMsec));
            PayInfo.ADAPTER.encodeWithTag(protoWriter, 14, episodeInfoStructNew.payInfo);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(episodeInfoStructNew.disableRecordScreen));
            InteractControl.ADAPTER.encodeWithTag(protoWriter, 16, episodeInfoStructNew.interactControl);
            XiguaGuide.ADAPTER.encodeWithTag(protoWriter, 17, episodeInfoStructNew.xiguaGuide);
            protoAdapter.encodeWithTag(protoWriter, 18, episodeInfoStructNew.feedTitle);
            protoAdapter2.encodeWithTag(protoWriter, 19, Integer.valueOf(episodeInfoStructNew.tryStatus));
            protoAdapter3.encodeWithTag(protoWriter, 20, Long.valueOf(episodeInfoStructNew.seekTsMsec));
            LVideoEntranceData.ADAPTER.encodeWithTag(protoWriter, 21, episodeInfoStructNew.entranceData);
            protoAdapter2.encodeWithTag(protoWriter, 22, Integer.valueOf(episodeInfoStructNew.seekTsType));
            protoAdapter4.asRepeated().encodeWithTag(protoWriter, 23, episodeInfoStructNew.largeCoverList);
            protoAdapter4.asRepeated().encodeWithTag(protoWriter, 24, episodeInfoStructNew.mediumCoverList);
            protoAdapter4.asRepeated().encodeWithTag(protoWriter, 25, episodeInfoStructNew.thumbCoverList);
            ContentChargeStruct.ADAPTER.encodeWithTag(protoWriter, 26, episodeInfoStructNew.chargeInfo);
            EntertainmentProductStruct.ADAPTER.encodeWithTag(protoWriter, 27, episodeInfoStructNew.productInfo);
            protoAdapter2.encodeWithTag(protoWriter, 28, Integer.valueOf(episodeInfoStructNew.cornerMarkV2));
            protoAdapter3.encodeWithTag(protoWriter, 29, Long.valueOf(episodeInfoStructNew.parentItemCreateTime));
            protoAdapter3.encodeWithTag(protoWriter, 30, Long.valueOf(episodeInfoStructNew.parentEpisodeType));
            protoAdapter3.encodeWithTag(protoWriter, 31, Long.valueOf(episodeInfoStructNew.seekTsEndMsec));
            EpisodeTitle.ADAPTER.encodeWithTag(protoWriter, 32, episodeInfoStructNew.titleInfo);
            EpisodeHighlight.ADAPTER.asRepeated().encodeWithTag(protoWriter, 33, episodeInfoStructNew.highlights);
            WaterMarkInfo.ADAPTER.encodeWithTag(protoWriter, 34, episodeInfoStructNew.waterMark);
            LVideoInfo.ADAPTER.encodeWithTag(protoWriter, 35, episodeInfoStructNew.videoInfo);
            protoWriter.writeBytes(episodeInfoStructNew.unknownFields());
        }
    }

    public EpisodeInfoStructNew() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EpisodeInfoStructNew, Builder> {
        public String aweme_id;
        public ContentChargeStruct charge_info;
        public int corner_mark;
        public int corner_mark_v2;
        public UrlModel cover;
        public boolean disable_record_screen;
        public long duration;
        public LVideoEntranceData entrance_data;
        public String episode_id;
        public long episode_type;
        public String feed_title;
        public int history_msec;
        public InteractControl interact_control;
        public long parent_episode_type;
        public long parent_item_create_time;
        public PayInfo pay_info;
        public EntertainmentProductStruct product_info;
        public int rank;
        public long seek_ts_end_msec;
        public long seek_ts_msec;
        public int seek_ts_type;
        public int seq;
        public String sub_title;
        public String title;
        public EpisodeTitle title_info;
        public int try_status;
        public long update_time;
        public LVideoInfo video_info;
        public WaterMarkInfo water_mark;
        public XiguaGuide xigua_guide;
        public List<LVideoCoverStruct> cover_list = Internal.newMutableList();
        public List<LVideoCoverStruct> large_cover_list = Internal.newMutableList();
        public List<LVideoCoverStruct> medium_cover_list = Internal.newMutableList();
        public List<LVideoCoverStruct> thumb_cover_list = Internal.newMutableList();
        public List<EpisodeHighlight> highlights = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EpisodeInfoStructNew build() {
            return new EpisodeInfoStructNew(this, buildUnknownFields());
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder charge_info(ContentChargeStruct contentChargeStruct) {
            this.charge_info = contentChargeStruct;
            return this;
        }

        public Builder cover(UrlModel urlModel) {
            this.cover = urlModel;
            return this;
        }

        public Builder entrance_data(LVideoEntranceData lVideoEntranceData) {
            this.entrance_data = lVideoEntranceData;
            return this;
        }

        public Builder episode_id(String str) {
            this.episode_id = str;
            return this;
        }

        public Builder feed_title(String str) {
            this.feed_title = str;
            return this;
        }

        public Builder interact_control(InteractControl interactControl) {
            this.interact_control = interactControl;
            return this;
        }

        public Builder pay_info(PayInfo payInfo) {
            this.pay_info = payInfo;
            return this;
        }

        public Builder product_info(EntertainmentProductStruct entertainmentProductStruct) {
            this.product_info = entertainmentProductStruct;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder title_info(EpisodeTitle episodeTitle) {
            this.title_info = episodeTitle;
            return this;
        }

        public Builder video_info(LVideoInfo lVideoInfo) {
            this.video_info = lVideoInfo;
            return this;
        }

        public Builder water_mark(WaterMarkInfo waterMarkInfo) {
            this.water_mark = waterMarkInfo;
            return this;
        }

        public Builder xigua_guide(XiguaGuide xiguaGuide) {
            this.xigua_guide = xiguaGuide;
            return this;
        }

        public Builder cover_list(List<LVideoCoverStruct> list) {
            Internal.checkElementsNotNull(list);
            this.cover_list = list;
            return this;
        }

        public Builder highlights(List<EpisodeHighlight> list) {
            Internal.checkElementsNotNull(list);
            this.highlights = list;
            return this;
        }

        public Builder large_cover_list(List<LVideoCoverStruct> list) {
            Internal.checkElementsNotNull(list);
            this.large_cover_list = list;
            return this;
        }

        public Builder medium_cover_list(List<LVideoCoverStruct> list) {
            Internal.checkElementsNotNull(list);
            this.medium_cover_list = list;
            return this;
        }

        public Builder thumb_cover_list(List<LVideoCoverStruct> list) {
            Internal.checkElementsNotNull(list);
            this.thumb_cover_list = list;
            return this;
        }

        public Builder corner_mark(Integer num) {
            if (num == null) {
                return this;
            }
            this.corner_mark = num.intValue();
            return this;
        }

        public Builder corner_mark_v2(Integer num) {
            if (num == null) {
                return this;
            }
            this.corner_mark_v2 = num.intValue();
            return this;
        }

        public Builder disable_record_screen(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.disable_record_screen = bool.booleanValue();
            return this;
        }

        public Builder duration(Long l) {
            if (l == null) {
                return this;
            }
            this.duration = l.longValue();
            return this;
        }

        public Builder episode_type(Long l) {
            if (l == null) {
                return this;
            }
            this.episode_type = l.longValue();
            return this;
        }

        public Builder history_msec(Integer num) {
            if (num == null) {
                return this;
            }
            this.history_msec = num.intValue();
            return this;
        }

        public Builder parent_episode_type(Long l) {
            if (l == null) {
                return this;
            }
            this.parent_episode_type = l.longValue();
            return this;
        }

        public Builder parent_item_create_time(Long l) {
            if (l == null) {
                return this;
            }
            this.parent_item_create_time = l.longValue();
            return this;
        }

        public Builder rank(Integer num) {
            if (num == null) {
                return this;
            }
            this.rank = num.intValue();
            return this;
        }

        public Builder seek_ts_end_msec(Long l) {
            if (l == null) {
                return this;
            }
            this.seek_ts_end_msec = l.longValue();
            return this;
        }

        public Builder seek_ts_msec(Long l) {
            if (l == null) {
                return this;
            }
            this.seek_ts_msec = l.longValue();
            return this;
        }

        public Builder seek_ts_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.seek_ts_type = num.intValue();
            return this;
        }

        public Builder seq(Integer num) {
            if (num == null) {
                return this;
            }
            this.seq = num.intValue();
            return this;
        }

        public Builder try_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.try_status = num.intValue();
            return this;
        }

        public Builder update_time(Long l) {
            if (l == null) {
                return this;
            }
            this.update_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.episode_id = this.episodeId;
        builder.title = this.title;
        builder.corner_mark = this.cornerMark;
        builder.cover = this.cover;
        builder.duration = this.duration;
        builder.update_time = this.updateTime;
        builder.seq = this.seq;
        builder.sub_title = this.subTitle;
        builder.episode_type = this.episodeType;
        builder.rank = this.rank;
        builder.aweme_id = this.awemeId;
        builder.cover_list = Internal.copyOf("coverList", this.coverList);
        builder.history_msec = this.historyMsec;
        builder.pay_info = this.payInfo;
        builder.disable_record_screen = this.disableRecordScreen;
        builder.interact_control = this.interactControl;
        builder.xigua_guide = this.xiguaGuide;
        builder.feed_title = this.feedTitle;
        builder.try_status = this.tryStatus;
        builder.seek_ts_msec = this.seekTsMsec;
        builder.entrance_data = this.entranceData;
        builder.seek_ts_type = this.seekTsType;
        builder.large_cover_list = Internal.copyOf("largeCoverList", this.largeCoverList);
        builder.medium_cover_list = Internal.copyOf("mediumCoverList", this.mediumCoverList);
        builder.thumb_cover_list = Internal.copyOf("thumbCoverList", this.thumbCoverList);
        builder.charge_info = this.chargeInfo;
        builder.product_info = this.productInfo;
        builder.corner_mark_v2 = this.cornerMarkV2;
        builder.parent_item_create_time = this.parentItemCreateTime;
        builder.parent_episode_type = this.parentEpisodeType;
        builder.seek_ts_end_msec = this.seekTsEndMsec;
        builder.title_info = this.titleInfo;
        builder.highlights = Internal.copyOf("highlights", this.highlights);
        builder.water_mark = this.waterMark;
        builder.video_info = this.videoInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.episodeId, this.title, Integer.valueOf(this.cornerMark), this.cover, Long.valueOf(this.duration), Long.valueOf(this.updateTime), Integer.valueOf(this.seq), this.subTitle, Long.valueOf(this.episodeType), Integer.valueOf(this.rank), this.awemeId, this.coverList, Integer.valueOf(this.historyMsec), this.payInfo, Boolean.valueOf(this.disableRecordScreen), this.interactControl, this.xiguaGuide, this.feedTitle, Integer.valueOf(this.tryStatus), Long.valueOf(this.seekTsMsec), this.entranceData, Integer.valueOf(this.seekTsType), this.largeCoverList, this.mediumCoverList, this.thumbCoverList, this.chargeInfo, this.productInfo, Integer.valueOf(this.cornerMarkV2), Long.valueOf(this.parentItemCreateTime), Long.valueOf(this.parentEpisodeType), Long.valueOf(this.seekTsEndMsec), this.titleInfo, this.highlights, this.waterMark, this.videoInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.episodeId != null) {
            sb.append(", episode_id=");
            sb.append(this.episodeId);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", corner_mark=");
        sb.append(this.cornerMark);
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", update_time=");
        sb.append(this.updateTime);
        sb.append(", seq=");
        sb.append(this.seq);
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        sb.append(", episode_type=");
        sb.append(this.episodeType);
        sb.append(", rank=");
        sb.append(this.rank);
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        List<LVideoCoverStruct> list = this.coverList;
        if (list != null && !list.isEmpty()) {
            sb.append(", cover_list=");
            sb.append(this.coverList);
        }
        sb.append(", history_msec=");
        sb.append(this.historyMsec);
        if (this.payInfo != null) {
            sb.append(", pay_info=");
            sb.append(this.payInfo);
        }
        sb.append(", disable_record_screen=");
        sb.append(this.disableRecordScreen);
        if (this.interactControl != null) {
            sb.append(", interact_control=");
            sb.append(this.interactControl);
        }
        if (this.xiguaGuide != null) {
            sb.append(", xigua_guide=");
            sb.append(this.xiguaGuide);
        }
        if (this.feedTitle != null) {
            sb.append(", feed_title=");
            sb.append(this.feedTitle);
        }
        sb.append(", try_status=");
        sb.append(this.tryStatus);
        sb.append(", seek_ts_msec=");
        sb.append(this.seekTsMsec);
        if (this.entranceData != null) {
            sb.append(", entrance_data=");
            sb.append(this.entranceData);
        }
        sb.append(", seek_ts_type=");
        sb.append(this.seekTsType);
        List<LVideoCoverStruct> list2 = this.largeCoverList;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", large_cover_list=");
            sb.append(this.largeCoverList);
        }
        List<LVideoCoverStruct> list3 = this.mediumCoverList;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", medium_cover_list=");
            sb.append(this.mediumCoverList);
        }
        List<LVideoCoverStruct> list4 = this.thumbCoverList;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", thumb_cover_list=");
            sb.append(this.thumbCoverList);
        }
        if (this.chargeInfo != null) {
            sb.append(", charge_info=");
            sb.append(this.chargeInfo);
        }
        if (this.productInfo != null) {
            sb.append(", product_info=");
            sb.append(this.productInfo);
        }
        sb.append(", corner_mark_v2=");
        sb.append(this.cornerMarkV2);
        sb.append(", parent_item_create_time=");
        sb.append(this.parentItemCreateTime);
        sb.append(", parent_episode_type=");
        sb.append(this.parentEpisodeType);
        sb.append(", seek_ts_end_msec=");
        sb.append(this.seekTsEndMsec);
        if (this.titleInfo != null) {
            sb.append(", title_info=");
            sb.append(this.titleInfo);
        }
        List<EpisodeHighlight> list5 = this.highlights;
        if (list5 != null && !list5.isEmpty()) {
            sb.append(", highlights=");
            sb.append(this.highlights);
        }
        if (this.waterMark != null) {
            sb.append(", water_mark=");
            sb.append(this.waterMark);
        }
        if (this.videoInfo != null) {
            sb.append(", video_info=");
            sb.append(this.videoInfo);
        }
        sb.replace(0, 2, "EpisodeInfoStructNew{");
        sb.append('}');
        return sb.toString();
    }

    public EpisodeInfoStructNew(Parcel parcel) {
        boolean z;
        super(parcel);
        this.episodeId = parcel.readString();
        this.title = parcel.readString();
        this.cornerMark = parcel.readInt();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.duration = parcel.readLong();
        this.updateTime = parcel.readLong();
        this.seq = parcel.readInt();
        this.subTitle = parcel.readString();
        this.episodeType = parcel.readLong();
        this.rank = parcel.readInt();
        this.awemeId = parcel.readString();
        Parcelable.Creator<LVideoCoverStruct> creator = LVideoCoverStruct.CREATOR;
        this.coverList = parcel.createTypedArrayList(creator);
        this.historyMsec = parcel.readInt();
        this.payInfo = (PayInfo) parcel.readParcelable(PayInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableRecordScreen = z;
        this.interactControl = (InteractControl) parcel.readParcelable(InteractControl.class.getClassLoader());
        this.xiguaGuide = (XiguaGuide) parcel.readParcelable(XiguaGuide.class.getClassLoader());
        this.feedTitle = parcel.readString();
        this.tryStatus = parcel.readInt();
        this.seekTsMsec = parcel.readLong();
        this.entranceData = (LVideoEntranceData) parcel.readParcelable(LVideoEntranceData.class.getClassLoader());
        this.seekTsType = parcel.readInt();
        this.largeCoverList = parcel.createTypedArrayList(creator);
        this.mediumCoverList = parcel.createTypedArrayList(creator);
        this.thumbCoverList = parcel.createTypedArrayList(creator);
        this.chargeInfo = (ContentChargeStruct) parcel.readParcelable(ContentChargeStruct.class.getClassLoader());
        this.productInfo = (EntertainmentProductStruct) parcel.readParcelable(EntertainmentProductStruct.class.getClassLoader());
        this.cornerMarkV2 = parcel.readInt();
        this.parentItemCreateTime = parcel.readLong();
        this.parentEpisodeType = parcel.readLong();
        this.seekTsEndMsec = parcel.readLong();
        this.titleInfo = (EpisodeTitle) parcel.readParcelable(EpisodeTitle.class.getClassLoader());
        this.highlights = parcel.createTypedArrayList(EpisodeHighlight.CREATOR);
        this.waterMark = (WaterMarkInfo) parcel.readParcelable(WaterMarkInfo.class.getClassLoader());
        this.videoInfo = (LVideoInfo) parcel.readParcelable(LVideoInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EpisodeInfoStructNew)) {
            return false;
        }
        EpisodeInfoStructNew episodeInfoStructNew = (EpisodeInfoStructNew) obj;
        if (unknownFields().equals(episodeInfoStructNew.unknownFields()) && Internal.equals(this.episodeId, episodeInfoStructNew.episodeId) && Internal.equals(this.title, episodeInfoStructNew.title) && Internal.equals(Integer.valueOf(this.cornerMark), Integer.valueOf(episodeInfoStructNew.cornerMark)) && Internal.equals(this.cover, episodeInfoStructNew.cover) && Internal.equals(Long.valueOf(this.duration), Long.valueOf(episodeInfoStructNew.duration)) && Internal.equals(Long.valueOf(this.updateTime), Long.valueOf(episodeInfoStructNew.updateTime)) && Internal.equals(Integer.valueOf(this.seq), Integer.valueOf(episodeInfoStructNew.seq)) && Internal.equals(this.subTitle, episodeInfoStructNew.subTitle) && Internal.equals(Long.valueOf(this.episodeType), Long.valueOf(episodeInfoStructNew.episodeType)) && Internal.equals(Integer.valueOf(this.rank), Integer.valueOf(episodeInfoStructNew.rank)) && Internal.equals(this.awemeId, episodeInfoStructNew.awemeId) && Internal.equals(this.coverList, episodeInfoStructNew.coverList) && Internal.equals(Integer.valueOf(this.historyMsec), Integer.valueOf(episodeInfoStructNew.historyMsec)) && Internal.equals(this.payInfo, episodeInfoStructNew.payInfo) && Internal.equals(Boolean.valueOf(this.disableRecordScreen), Boolean.valueOf(episodeInfoStructNew.disableRecordScreen)) && Internal.equals(this.interactControl, episodeInfoStructNew.interactControl) && Internal.equals(this.xiguaGuide, episodeInfoStructNew.xiguaGuide) && Internal.equals(this.feedTitle, episodeInfoStructNew.feedTitle) && Internal.equals(Integer.valueOf(this.tryStatus), Integer.valueOf(episodeInfoStructNew.tryStatus)) && Internal.equals(Long.valueOf(this.seekTsMsec), Long.valueOf(episodeInfoStructNew.seekTsMsec)) && Internal.equals(this.entranceData, episodeInfoStructNew.entranceData) && Internal.equals(Integer.valueOf(this.seekTsType), Integer.valueOf(episodeInfoStructNew.seekTsType)) && Internal.equals(this.largeCoverList, episodeInfoStructNew.largeCoverList) && Internal.equals(this.mediumCoverList, episodeInfoStructNew.mediumCoverList) && Internal.equals(this.thumbCoverList, episodeInfoStructNew.thumbCoverList) && Internal.equals(this.chargeInfo, episodeInfoStructNew.chargeInfo) && Internal.equals(this.productInfo, episodeInfoStructNew.productInfo) && Internal.equals(Integer.valueOf(this.cornerMarkV2), Integer.valueOf(episodeInfoStructNew.cornerMarkV2)) && Internal.equals(Long.valueOf(this.parentItemCreateTime), Long.valueOf(episodeInfoStructNew.parentItemCreateTime)) && Internal.equals(Long.valueOf(this.parentEpisodeType), Long.valueOf(episodeInfoStructNew.parentEpisodeType)) && Internal.equals(Long.valueOf(this.seekTsEndMsec), Long.valueOf(episodeInfoStructNew.seekTsEndMsec)) && Internal.equals(this.titleInfo, episodeInfoStructNew.titleInfo) && Internal.equals(this.highlights, episodeInfoStructNew.highlights) && Internal.equals(this.waterMark, episodeInfoStructNew.waterMark) && Internal.equals(this.videoInfo, episodeInfoStructNew.videoInfo)) {
            return true;
        }
        return false;
    }

    public EpisodeInfoStructNew(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.episodeId = builder.episode_id;
        this.title = builder.title;
        this.cornerMark = builder.corner_mark;
        this.cover = builder.cover;
        this.duration = builder.duration;
        this.updateTime = builder.update_time;
        this.seq = builder.seq;
        this.subTitle = builder.sub_title;
        this.episodeType = builder.episode_type;
        this.rank = builder.rank;
        this.awemeId = builder.aweme_id;
        this.coverList = Internal.immutableCopyOf("coverList", builder.cover_list);
        this.historyMsec = builder.history_msec;
        this.payInfo = builder.pay_info;
        this.disableRecordScreen = builder.disable_record_screen;
        this.interactControl = builder.interact_control;
        this.xiguaGuide = builder.xigua_guide;
        this.feedTitle = builder.feed_title;
        this.tryStatus = builder.try_status;
        this.seekTsMsec = builder.seek_ts_msec;
        this.entranceData = builder.entrance_data;
        this.seekTsType = builder.seek_ts_type;
        this.largeCoverList = Internal.immutableCopyOf("largeCoverList", builder.large_cover_list);
        this.mediumCoverList = Internal.immutableCopyOf("mediumCoverList", builder.medium_cover_list);
        this.thumbCoverList = Internal.immutableCopyOf("thumbCoverList", builder.thumb_cover_list);
        this.chargeInfo = builder.charge_info;
        this.productInfo = builder.product_info;
        this.cornerMarkV2 = builder.corner_mark_v2;
        this.parentItemCreateTime = builder.parent_item_create_time;
        this.parentEpisodeType = builder.parent_episode_type;
        this.seekTsEndMsec = builder.seek_ts_end_msec;
        this.titleInfo = builder.title_info;
        this.highlights = Internal.immutableCopyOf("highlights", builder.highlights);
        this.waterMark = builder.water_mark;
        this.videoInfo = builder.video_info;
    }
}
