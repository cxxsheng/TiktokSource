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
public final class AlbumInfoStruct extends Message<AlbumInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("actor_list")
    @WireField(adapter = "com.ss.ugc.aweme.ActorInfoStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public List<ActorInfoStruct> actorList;

    @SerializedName("actors")
    @WireField(adapter = "com.ss.ugc.aweme.ActorInfoStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 52)
    public List<ActorInfoStruct> actors;

    @SerializedName("ad_info")
    @WireField(adapter = "com.ss.ugc.aweme.AlbumAdInfo#ADAPTER", tag = MotionEventCompat.AXIS_GENERIC_3)
    public AlbumAdInfo adInfo;

    @SerializedName("album_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String albumId;

    @SerializedName("album_play_vv")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_GENERIC_4)
    public long albumPlayVv;

    @SerializedName("album_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 48)
    public String albumType;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = GsonReflectExperiment.GSON_REDEX_CACHE_NEED)
    public String awemeId;

    @SerializedName("category_str_topic")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public List<String> categoryStrTopic;

    @SerializedName("category_str_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public List<String> categoryStrType;

    @SerializedName("charge_info")
    @WireField(adapter = "com.ss.ugc.aweme.ContentChargeStruct#ADAPTER", tag = 40)
    public ContentChargeStruct chargeInfo;

    @SerializedName("charge_remain_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GENERIC_13)
    public int chargeRemainCount;

    @SerializedName("charge_total_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GENERIC_12)
    public int chargeTotalCount;

    @SerializedName("collect_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_BRAKE)
    public long collectCount;

    @SerializedName("compass_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GENERIC_15)
    public String compassId;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 11)
    public UrlModel cover;

    @SerializedName("cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 29)
    public List<LVideoCoverStruct> coverList;

    @SerializedName("duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public long duration;

    @SerializedName("episode_update_at")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int episodeUpdateAt;

    @SerializedName("group_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_TILT)
    public int groupSource;

    @SerializedName("interact_control")
    @WireField(adapter = "com.ss.ugc.aweme.InteractControl#ADAPTER", tag = 32)
    public InteractControl interactControl;

    @SerializedName("intro")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String intro;

    @SerializedName("is_album_pay")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_GENERIC_14)
    public boolean isAlbumPay;

    @SerializedName("is_collect")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GAS)
    public int isCollect;

    @SerializedName("is_drm")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 31)
    public boolean isDrm;

    @SerializedName("label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int label;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 26)
    public String labelText;

    @SerializedName("label_v2")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GENERIC_11)
    public int labelV2;

    @SerializedName("language_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GENERIC_16)
    public String languageInfo;

    @SerializedName("language_list")
    @WireField(adapter = "com.ss.ugc.aweme.LanguageInfoStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public List<LanguageInfoStruct> languageList;

    @SerializedName("large_cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GENERIC_6)
    public List<LVideoCoverStruct> largeCoverList;

    @SerializedName("medium_cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GENERIC_7)
    public List<LVideoCoverStruct> mediumCoverList;

    @SerializedName("pattern")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public int pattern;

    @SerializedName("pay_info")
    @WireField(adapter = "com.ss.ugc.aweme.PayInfo#ADAPTER", tag = 30)
    public PayInfo payInfo;

    @SerializedName("product_info")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentProductStruct#ADAPTER", tag = MotionEventCompat.AXIS_GENERIC_10)
    public EntertainmentProductStruct productInfo;

    @SerializedName("region")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String region;

    @SerializedName("release_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public long releaseTime;

    @SerializedName("resource_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 49)
    public int resourceType;

    @SerializedName("reward_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public List<String> rewardList;

    @SerializedName("scheme")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public String scheme;

    @SerializedName("score")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 28)
    public String score;

    @SerializedName("seqs_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_LTRIGGER)
    public int seqsCount;

    @SerializedName("series_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GENERIC_5)
    public String seriesId;

    @SerializedName("series_rank")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public int seriesRank;

    @SerializedName("series_tab")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 19)
    public String seriesTab;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int status;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public String subTitle;

    @SerializedName("tags")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 51)
    public List<String> tags;

    @SerializedName("thumb_cover_list")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoCoverStruct#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GENERIC_8)
    public List<LVideoCoverStruct> thumbCoverList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("type_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 21)
    public List<Integer> typeList;

    @SerializedName("update_cycle")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String updateCycle;

    @SerializedName("xigua_guide")
    @WireField(adapter = "com.ss.ugc.aweme.XiguaGuide#ADAPTER", tag = MotionEventCompat.AXIS_GENERIC_2)
    public XiguaGuide xiguaGuide;
    public static final Parcelable.Creator<AlbumInfoStruct> CREATOR = new C445510HSg(AlbumInfoStruct.class);
    public static final ProtoAdapter<AlbumInfoStruct> ADAPTER = new ProtoAdapter_AlbumInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.albumId);
        parcel.writeString(this.title);
        parcel.writeInt(this.status);
        parcel.writeInt(this.episodeUpdateAt);
        parcel.writeInt(this.label);
        parcel.writeStringList(this.rewardList);
        parcel.writeStringList(this.categoryStrType);
        parcel.writeStringList(this.categoryStrTopic);
        parcel.writeString(this.region);
        parcel.writeLong(this.releaseTime);
        parcel.writeParcelable(this.cover, i);
        parcel.writeTypedList(this.actorList);
        parcel.writeString(this.intro);
        parcel.writeString(this.updateCycle);
        parcel.writeInt(this.pattern);
        parcel.writeTypedList(this.languageList);
        parcel.writeInt(this.seqsCount);
        parcel.writeInt(this.seriesRank);
        parcel.writeString(this.seriesTab);
        parcel.writeLong(this.duration);
        parcel.writeList(this.typeList);
        parcel.writeInt(this.isCollect);
        parcel.writeLong(this.collectCount);
        parcel.writeString(this.subTitle);
        parcel.writeInt(this.groupSource);
        parcel.writeString(this.labelText);
        parcel.writeString(this.awemeId);
        parcel.writeString(this.score);
        parcel.writeTypedList(this.coverList);
        parcel.writeParcelable(this.payInfo, i);
        parcel.writeByte(this.isDrm ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.interactControl, i);
        parcel.writeParcelable(this.xiguaGuide, i);
        parcel.writeParcelable(this.adInfo, i);
        parcel.writeLong(this.albumPlayVv);
        parcel.writeString(this.seriesId);
        parcel.writeTypedList(this.largeCoverList);
        parcel.writeTypedList(this.mediumCoverList);
        parcel.writeTypedList(this.thumbCoverList);
        parcel.writeParcelable(this.chargeInfo, i);
        parcel.writeParcelable(this.productInfo, i);
        parcel.writeInt(this.labelV2);
        parcel.writeInt(this.chargeTotalCount);
        parcel.writeInt(this.chargeRemainCount);
        parcel.writeByte(this.isAlbumPay ? (byte) 1 : (byte) 0);
        parcel.writeString(this.compassId);
        parcel.writeString(this.languageInfo);
        parcel.writeString(this.albumType);
        parcel.writeInt(this.resourceType);
        parcel.writeString(this.scheme);
        parcel.writeStringList(this.tags);
        parcel.writeTypedList(this.actors);
    }

    public static final class ProtoAdapter_AlbumInfoStruct extends ProtoAdapter<AlbumInfoStruct> {
        public ProtoAdapter_AlbumInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AlbumInfoStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AlbumInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.album_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.episode_update_at(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.label(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.reward_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.category_str_type.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.category_str_topic.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.region(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.release_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.cover(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.actor_list.add(ActorInfoStruct.ADAPTER.decode(protoReader));
                            break;
                        case 13:
                            builder.intro(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.update_cycle(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.pattern(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 16:
                            builder.language_list.add(LanguageInfoStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.seqs_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 18:
                            builder.series_rank(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 19:
                            builder.series_tab(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 20:
                            builder.duration(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 21:
                            builder.type_list.add(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.is_collect(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.collect_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 24:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            builder.group_source(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 26:
                            builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 28:
                            builder.score(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 29:
                            builder.cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case 30:
                            builder.pay_info(PayInfo.ADAPTER.decode(protoReader));
                            break;
                        case 31:
                            builder.is_drm(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 32:
                            builder.interact_control(InteractControl.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            builder.xigua_guide(XiguaGuide.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            builder.ad_info(AlbumAdInfo.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            builder.album_play_vv(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            builder.series_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                            builder.large_cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            builder.medium_cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            builder.thumb_cover_list.add(LVideoCoverStruct.ADAPTER.decode(protoReader));
                            break;
                        case 40:
                            builder.charge_info(ContentChargeStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                            builder.product_info(EntertainmentProductStruct.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            builder.label_v2(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            builder.charge_total_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                            builder.charge_remain_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                            builder.is_album_pay(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            builder.compass_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                            builder.language_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 48:
                            builder.album_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 49:
                            builder.resource_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 50:
                            builder.scheme(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 51:
                            builder.tags.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 52:
                            builder.actors.add(ActorInfoStruct.ADAPTER.decode(protoReader));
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
        public int encodedSize(AlbumInfoStruct albumInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, albumInfoStruct.albumId) + protoAdapter.encodedSizeWithTag(2, albumInfoStruct.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(albumInfoStruct.status)) + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(albumInfoStruct.episodeUpdateAt)) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(albumInfoStruct.label)) + protoAdapter.asRepeated().encodedSizeWithTag(6, albumInfoStruct.rewardList) + protoAdapter.asRepeated().encodedSizeWithTag(7, albumInfoStruct.categoryStrType) + protoAdapter.asRepeated().encodedSizeWithTag(8, albumInfoStruct.categoryStrTopic) + protoAdapter.encodedSizeWithTag(9, albumInfoStruct.region);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(10, Long.valueOf(albumInfoStruct.releaseTime)) + UrlModel.ADAPTER.encodedSizeWithTag(11, albumInfoStruct.cover);
            ProtoAdapter<ActorInfoStruct> protoAdapter4 = ActorInfoStruct.ADAPTER;
            int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.asRepeated().encodedSizeWithTag(12, albumInfoStruct.actorList) + protoAdapter.encodedSizeWithTag(13, albumInfoStruct.intro) + protoAdapter.encodedSizeWithTag(14, albumInfoStruct.updateCycle) + protoAdapter2.encodedSizeWithTag(15, Integer.valueOf(albumInfoStruct.pattern)) + LanguageInfoStruct.ADAPTER.asRepeated().encodedSizeWithTag(16, albumInfoStruct.languageList) + protoAdapter2.encodedSizeWithTag(17, Integer.valueOf(albumInfoStruct.seqsCount)) + protoAdapter2.encodedSizeWithTag(18, Integer.valueOf(albumInfoStruct.seriesRank)) + protoAdapter.encodedSizeWithTag(19, albumInfoStruct.seriesTab) + protoAdapter3.encodedSizeWithTag(20, Long.valueOf(albumInfoStruct.duration)) + protoAdapter2.asRepeated().encodedSizeWithTag(21, albumInfoStruct.typeList) + protoAdapter2.encodedSizeWithTag(22, Integer.valueOf(albumInfoStruct.isCollect)) + protoAdapter3.encodedSizeWithTag(23, Long.valueOf(albumInfoStruct.collectCount)) + protoAdapter.encodedSizeWithTag(24, albumInfoStruct.subTitle) + protoAdapter2.encodedSizeWithTag(25, Integer.valueOf(albumInfoStruct.groupSource)) + protoAdapter.encodedSizeWithTag(26, albumInfoStruct.labelText) + protoAdapter.encodedSizeWithTag(27, albumInfoStruct.awemeId) + protoAdapter.encodedSizeWithTag(28, albumInfoStruct.score);
            ProtoAdapter<LVideoCoverStruct> protoAdapter5 = LVideoCoverStruct.ADAPTER;
            int iEncodedSizeWithTag5 = iEncodedSizeWithTag4 + protoAdapter5.asRepeated().encodedSizeWithTag(29, albumInfoStruct.coverList) + PayInfo.ADAPTER.encodedSizeWithTag(30, albumInfoStruct.payInfo);
            ProtoAdapter<Boolean> protoAdapter6 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag5 + protoAdapter6.encodedSizeWithTag(31, Boolean.valueOf(albumInfoStruct.isDrm)) + InteractControl.ADAPTER.encodedSizeWithTag(32, albumInfoStruct.interactControl) + XiguaGuide.ADAPTER.encodedSizeWithTag(33, albumInfoStruct.xiguaGuide) + AlbumAdInfo.ADAPTER.encodedSizeWithTag(34, albumInfoStruct.adInfo) + protoAdapter3.encodedSizeWithTag(35, Long.valueOf(albumInfoStruct.albumPlayVv)) + protoAdapter.encodedSizeWithTag(36, albumInfoStruct.seriesId) + protoAdapter5.asRepeated().encodedSizeWithTag(37, albumInfoStruct.largeCoverList) + protoAdapter5.asRepeated().encodedSizeWithTag(38, albumInfoStruct.mediumCoverList) + protoAdapter5.asRepeated().encodedSizeWithTag(39, albumInfoStruct.thumbCoverList) + ContentChargeStruct.ADAPTER.encodedSizeWithTag(40, albumInfoStruct.chargeInfo) + EntertainmentProductStruct.ADAPTER.encodedSizeWithTag(41, albumInfoStruct.productInfo) + protoAdapter2.encodedSizeWithTag(42, Integer.valueOf(albumInfoStruct.labelV2)) + protoAdapter2.encodedSizeWithTag(43, Integer.valueOf(albumInfoStruct.chargeTotalCount)) + protoAdapter2.encodedSizeWithTag(44, Integer.valueOf(albumInfoStruct.chargeRemainCount)) + protoAdapter6.encodedSizeWithTag(45, Boolean.valueOf(albumInfoStruct.isAlbumPay)) + protoAdapter.encodedSizeWithTag(46, albumInfoStruct.compassId) + protoAdapter.encodedSizeWithTag(47, albumInfoStruct.languageInfo) + protoAdapter.encodedSizeWithTag(48, albumInfoStruct.albumType) + protoAdapter2.encodedSizeWithTag(49, Integer.valueOf(albumInfoStruct.resourceType)) + protoAdapter.encodedSizeWithTag(50, albumInfoStruct.scheme) + protoAdapter.asRepeated().encodedSizeWithTag(51, albumInfoStruct.tags) + protoAdapter4.asRepeated().encodedSizeWithTag(52, albumInfoStruct.actors) + albumInfoStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AlbumInfoStruct albumInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, albumInfoStruct.albumId);
            protoAdapter.encodeWithTag(protoWriter, 2, albumInfoStruct.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(albumInfoStruct.status));
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(albumInfoStruct.episodeUpdateAt));
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(albumInfoStruct.label));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, albumInfoStruct.rewardList);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, albumInfoStruct.categoryStrType);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 8, albumInfoStruct.categoryStrTopic);
            protoAdapter.encodeWithTag(protoWriter, 9, albumInfoStruct.region);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 10, Long.valueOf(albumInfoStruct.releaseTime));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 11, albumInfoStruct.cover);
            ProtoAdapter<ActorInfoStruct> protoAdapter4 = ActorInfoStruct.ADAPTER;
            protoAdapter4.asRepeated().encodeWithTag(protoWriter, 12, albumInfoStruct.actorList);
            protoAdapter.encodeWithTag(protoWriter, 13, albumInfoStruct.intro);
            protoAdapter.encodeWithTag(protoWriter, 14, albumInfoStruct.updateCycle);
            protoAdapter2.encodeWithTag(protoWriter, 15, Integer.valueOf(albumInfoStruct.pattern));
            LanguageInfoStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 16, albumInfoStruct.languageList);
            protoAdapter2.encodeWithTag(protoWriter, 17, Integer.valueOf(albumInfoStruct.seqsCount));
            protoAdapter2.encodeWithTag(protoWriter, 18, Integer.valueOf(albumInfoStruct.seriesRank));
            protoAdapter.encodeWithTag(protoWriter, 19, albumInfoStruct.seriesTab);
            protoAdapter3.encodeWithTag(protoWriter, 20, Long.valueOf(albumInfoStruct.duration));
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 21, albumInfoStruct.typeList);
            protoAdapter2.encodeWithTag(protoWriter, 22, Integer.valueOf(albumInfoStruct.isCollect));
            protoAdapter3.encodeWithTag(protoWriter, 23, Long.valueOf(albumInfoStruct.collectCount));
            protoAdapter.encodeWithTag(protoWriter, 24, albumInfoStruct.subTitle);
            protoAdapter2.encodeWithTag(protoWriter, 25, Integer.valueOf(albumInfoStruct.groupSource));
            protoAdapter.encodeWithTag(protoWriter, 26, albumInfoStruct.labelText);
            protoAdapter.encodeWithTag(protoWriter, 27, albumInfoStruct.awemeId);
            protoAdapter.encodeWithTag(protoWriter, 28, albumInfoStruct.score);
            ProtoAdapter<LVideoCoverStruct> protoAdapter5 = LVideoCoverStruct.ADAPTER;
            protoAdapter5.asRepeated().encodeWithTag(protoWriter, 29, albumInfoStruct.coverList);
            PayInfo.ADAPTER.encodeWithTag(protoWriter, 30, albumInfoStruct.payInfo);
            ProtoAdapter<Boolean> protoAdapter6 = ProtoAdapter.BOOL;
            protoAdapter6.encodeWithTag(protoWriter, 31, Boolean.valueOf(albumInfoStruct.isDrm));
            InteractControl.ADAPTER.encodeWithTag(protoWriter, 32, albumInfoStruct.interactControl);
            XiguaGuide.ADAPTER.encodeWithTag(protoWriter, 33, albumInfoStruct.xiguaGuide);
            AlbumAdInfo.ADAPTER.encodeWithTag(protoWriter, 34, albumInfoStruct.adInfo);
            protoAdapter3.encodeWithTag(protoWriter, 35, Long.valueOf(albumInfoStruct.albumPlayVv));
            protoAdapter.encodeWithTag(protoWriter, 36, albumInfoStruct.seriesId);
            protoAdapter5.asRepeated().encodeWithTag(protoWriter, 37, albumInfoStruct.largeCoverList);
            protoAdapter5.asRepeated().encodeWithTag(protoWriter, 38, albumInfoStruct.mediumCoverList);
            protoAdapter5.asRepeated().encodeWithTag(protoWriter, 39, albumInfoStruct.thumbCoverList);
            ContentChargeStruct.ADAPTER.encodeWithTag(protoWriter, 40, albumInfoStruct.chargeInfo);
            EntertainmentProductStruct.ADAPTER.encodeWithTag(protoWriter, 41, albumInfoStruct.productInfo);
            protoAdapter2.encodeWithTag(protoWriter, 42, Integer.valueOf(albumInfoStruct.labelV2));
            protoAdapter2.encodeWithTag(protoWriter, 43, Integer.valueOf(albumInfoStruct.chargeTotalCount));
            protoAdapter2.encodeWithTag(protoWriter, 44, Integer.valueOf(albumInfoStruct.chargeRemainCount));
            protoAdapter6.encodeWithTag(protoWriter, 45, Boolean.valueOf(albumInfoStruct.isAlbumPay));
            protoAdapter.encodeWithTag(protoWriter, 46, albumInfoStruct.compassId);
            protoAdapter.encodeWithTag(protoWriter, 47, albumInfoStruct.languageInfo);
            protoAdapter.encodeWithTag(protoWriter, 48, albumInfoStruct.albumType);
            protoAdapter2.encodeWithTag(protoWriter, 49, Integer.valueOf(albumInfoStruct.resourceType));
            protoAdapter.encodeWithTag(protoWriter, 50, albumInfoStruct.scheme);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 51, albumInfoStruct.tags);
            protoAdapter4.asRepeated().encodeWithTag(protoWriter, 52, albumInfoStruct.actors);
            protoWriter.writeBytes(albumInfoStruct.unknownFields());
        }
    }

    public AlbumInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AlbumInfoStruct, Builder> {
        public AlbumAdInfo ad_info;
        public String album_id;
        public long album_play_vv;
        public String album_type;
        public String aweme_id;
        public ContentChargeStruct charge_info;
        public int charge_remain_count;
        public int charge_total_count;
        public long collect_count;
        public String compass_id;
        public UrlModel cover;
        public long duration;
        public int episode_update_at;
        public int group_source;
        public InteractControl interact_control;
        public String intro;
        public boolean is_album_pay;
        public int is_collect;
        public boolean is_drm;
        public int label;
        public String label_text;
        public int label_v2;
        public String language_info;
        public int pattern;
        public PayInfo pay_info;
        public EntertainmentProductStruct product_info;
        public String region;
        public long release_time;
        public int resource_type;
        public String scheme;
        public String score;
        public int seqs_count;
        public String series_id;
        public int series_rank;
        public String series_tab;
        public int status;
        public String sub_title;
        public String title;
        public String update_cycle;
        public XiguaGuide xigua_guide;
        public List<String> reward_list = Internal.newMutableList();
        public List<String> category_str_type = Internal.newMutableList();
        public List<String> category_str_topic = Internal.newMutableList();
        public List<ActorInfoStruct> actor_list = Internal.newMutableList();
        public List<LanguageInfoStruct> language_list = Internal.newMutableList();
        public List<Integer> type_list = Internal.newMutableList();
        public List<LVideoCoverStruct> cover_list = Internal.newMutableList();
        public List<LVideoCoverStruct> large_cover_list = Internal.newMutableList();
        public List<LVideoCoverStruct> medium_cover_list = Internal.newMutableList();
        public List<LVideoCoverStruct> thumb_cover_list = Internal.newMutableList();
        public List<String> tags = Internal.newMutableList();
        public List<ActorInfoStruct> actors = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AlbumInfoStruct build() {
            return new AlbumInfoStruct(this, buildUnknownFields());
        }

        public Builder ad_info(AlbumAdInfo albumAdInfo) {
            this.ad_info = albumAdInfo;
            return this;
        }

        public Builder album_id(String str) {
            this.album_id = str;
            return this;
        }

        public Builder album_type(String str) {
            this.album_type = str;
            return this;
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder charge_info(ContentChargeStruct contentChargeStruct) {
            this.charge_info = contentChargeStruct;
            return this;
        }

        public Builder compass_id(String str) {
            this.compass_id = str;
            return this;
        }

        public Builder cover(UrlModel urlModel) {
            this.cover = urlModel;
            return this;
        }

        public Builder interact_control(InteractControl interactControl) {
            this.interact_control = interactControl;
            return this;
        }

        public Builder intro(String str) {
            this.intro = str;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder language_info(String str) {
            this.language_info = str;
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

        public Builder region(String str) {
            this.region = str;
            return this;
        }

        public Builder scheme(String str) {
            this.scheme = str;
            return this;
        }

        public Builder score(String str) {
            this.score = str;
            return this;
        }

        public Builder series_id(String str) {
            this.series_id = str;
            return this;
        }

        public Builder series_tab(String str) {
            this.series_tab = str;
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

        public Builder update_cycle(String str) {
            this.update_cycle = str;
            return this;
        }

        public Builder xigua_guide(XiguaGuide xiguaGuide) {
            this.xigua_guide = xiguaGuide;
            return this;
        }

        public Builder actor_list(List<ActorInfoStruct> list) {
            Internal.checkElementsNotNull(list);
            this.actor_list = list;
            return this;
        }

        public Builder actors(List<ActorInfoStruct> list) {
            Internal.checkElementsNotNull(list);
            this.actors = list;
            return this;
        }

        public Builder category_str_topic(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.category_str_topic = list;
            return this;
        }

        public Builder category_str_type(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.category_str_type = list;
            return this;
        }

        public Builder cover_list(List<LVideoCoverStruct> list) {
            Internal.checkElementsNotNull(list);
            this.cover_list = list;
            return this;
        }

        public Builder language_list(List<LanguageInfoStruct> list) {
            Internal.checkElementsNotNull(list);
            this.language_list = list;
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

        public Builder reward_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.reward_list = list;
            return this;
        }

        public Builder tags(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.tags = list;
            return this;
        }

        public Builder thumb_cover_list(List<LVideoCoverStruct> list) {
            Internal.checkElementsNotNull(list);
            this.thumb_cover_list = list;
            return this;
        }

        public Builder type_list(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.type_list = list;
            return this;
        }

        public Builder album_play_vv(Long l) {
            if (l == null) {
                return this;
            }
            this.album_play_vv = l.longValue();
            return this;
        }

        public Builder charge_remain_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.charge_remain_count = num.intValue();
            return this;
        }

        public Builder charge_total_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.charge_total_count = num.intValue();
            return this;
        }

        public Builder collect_count(Long l) {
            if (l == null) {
                return this;
            }
            this.collect_count = l.longValue();
            return this;
        }

        public Builder duration(Long l) {
            if (l == null) {
                return this;
            }
            this.duration = l.longValue();
            return this;
        }

        public Builder episode_update_at(Integer num) {
            if (num == null) {
                return this;
            }
            this.episode_update_at = num.intValue();
            return this;
        }

        public Builder group_source(Integer num) {
            if (num == null) {
                return this;
            }
            this.group_source = num.intValue();
            return this;
        }

        public Builder is_album_pay(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_album_pay = bool.booleanValue();
            return this;
        }

        public Builder is_collect(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_collect = num.intValue();
            return this;
        }

        public Builder is_drm(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_drm = bool.booleanValue();
            return this;
        }

        public Builder label(Integer num) {
            if (num == null) {
                return this;
            }
            this.label = num.intValue();
            return this;
        }

        public Builder label_v2(Integer num) {
            if (num == null) {
                return this;
            }
            this.label_v2 = num.intValue();
            return this;
        }

        public Builder pattern(Integer num) {
            if (num == null) {
                return this;
            }
            this.pattern = num.intValue();
            return this;
        }

        public Builder release_time(Long l) {
            if (l == null) {
                return this;
            }
            this.release_time = l.longValue();
            return this;
        }

        public Builder resource_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.resource_type = num.intValue();
            return this;
        }

        public Builder seqs_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.seqs_count = num.intValue();
            return this;
        }

        public Builder series_rank(Integer num) {
            if (num == null) {
                return this;
            }
            this.series_rank = num.intValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.albumId, this.title, Integer.valueOf(this.status), Integer.valueOf(this.episodeUpdateAt), Integer.valueOf(this.label), this.rewardList, this.categoryStrType, this.categoryStrTopic, this.region, Long.valueOf(this.releaseTime), this.cover, this.actorList, this.intro, this.updateCycle, Integer.valueOf(this.pattern), this.languageList, Integer.valueOf(this.seqsCount), Integer.valueOf(this.seriesRank), this.seriesTab, Long.valueOf(this.duration), this.typeList, Integer.valueOf(this.isCollect), Long.valueOf(this.collectCount), this.subTitle, Integer.valueOf(this.groupSource), this.labelText, this.awemeId, this.score, this.coverList, this.payInfo, Boolean.valueOf(this.isDrm), this.interactControl, this.xiguaGuide, this.adInfo, Long.valueOf(this.albumPlayVv), this.seriesId, this.largeCoverList, this.mediumCoverList, this.thumbCoverList, this.chargeInfo, this.productInfo, Integer.valueOf(this.labelV2), Integer.valueOf(this.chargeTotalCount), Integer.valueOf(this.chargeRemainCount), Boolean.valueOf(this.isAlbumPay), this.compassId, this.languageInfo, this.albumType, Integer.valueOf(this.resourceType), this.scheme, this.tags, this.actors);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.album_id = this.albumId;
        builder.title = this.title;
        builder.status = this.status;
        builder.episode_update_at = this.episodeUpdateAt;
        builder.label = this.label;
        builder.reward_list = Internal.copyOf("rewardList", this.rewardList);
        builder.category_str_type = Internal.copyOf("categoryStrType", this.categoryStrType);
        builder.category_str_topic = Internal.copyOf("categoryStrTopic", this.categoryStrTopic);
        builder.region = this.region;
        builder.release_time = this.releaseTime;
        builder.cover = this.cover;
        builder.actor_list = Internal.copyOf("actorList", this.actorList);
        builder.intro = this.intro;
        builder.update_cycle = this.updateCycle;
        builder.pattern = this.pattern;
        builder.language_list = Internal.copyOf("languageList", this.languageList);
        builder.seqs_count = this.seqsCount;
        builder.series_rank = this.seriesRank;
        builder.series_tab = this.seriesTab;
        builder.duration = this.duration;
        builder.type_list = Internal.copyOf("typeList", this.typeList);
        builder.is_collect = this.isCollect;
        builder.collect_count = this.collectCount;
        builder.sub_title = this.subTitle;
        builder.group_source = this.groupSource;
        builder.label_text = this.labelText;
        builder.aweme_id = this.awemeId;
        builder.score = this.score;
        builder.cover_list = Internal.copyOf("coverList", this.coverList);
        builder.pay_info = this.payInfo;
        builder.is_drm = this.isDrm;
        builder.interact_control = this.interactControl;
        builder.xigua_guide = this.xiguaGuide;
        builder.ad_info = this.adInfo;
        builder.album_play_vv = this.albumPlayVv;
        builder.series_id = this.seriesId;
        builder.large_cover_list = Internal.copyOf("largeCoverList", this.largeCoverList);
        builder.medium_cover_list = Internal.copyOf("mediumCoverList", this.mediumCoverList);
        builder.thumb_cover_list = Internal.copyOf("thumbCoverList", this.thumbCoverList);
        builder.charge_info = this.chargeInfo;
        builder.product_info = this.productInfo;
        builder.label_v2 = this.labelV2;
        builder.charge_total_count = this.chargeTotalCount;
        builder.charge_remain_count = this.chargeRemainCount;
        builder.is_album_pay = this.isAlbumPay;
        builder.compass_id = this.compassId;
        builder.language_info = this.languageInfo;
        builder.album_type = this.albumType;
        builder.resource_type = this.resourceType;
        builder.scheme = this.scheme;
        builder.tags = Internal.copyOf("tags", this.tags);
        builder.actors = Internal.copyOf("actors", this.actors);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.albumId != null) {
            sb.append(", album_id=");
            sb.append(this.albumId);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", episode_update_at=");
        sb.append(this.episodeUpdateAt);
        sb.append(", label=");
        sb.append(this.label);
        List<String> list = this.rewardList;
        if (list != null && !list.isEmpty()) {
            sb.append(", reward_list=");
            sb.append(this.rewardList);
        }
        List<String> list2 = this.categoryStrType;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", category_str_type=");
            sb.append(this.categoryStrType);
        }
        List<String> list3 = this.categoryStrTopic;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", category_str_topic=");
            sb.append(this.categoryStrTopic);
        }
        if (this.region != null) {
            sb.append(", region=");
            sb.append(this.region);
        }
        sb.append(", release_time=");
        sb.append(this.releaseTime);
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        List<ActorInfoStruct> list4 = this.actorList;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", actor_list=");
            sb.append(this.actorList);
        }
        if (this.intro != null) {
            sb.append(", intro=");
            sb.append(this.intro);
        }
        if (this.updateCycle != null) {
            sb.append(", update_cycle=");
            sb.append(this.updateCycle);
        }
        sb.append(", pattern=");
        sb.append(this.pattern);
        List<LanguageInfoStruct> list5 = this.languageList;
        if (list5 != null && !list5.isEmpty()) {
            sb.append(", language_list=");
            sb.append(this.languageList);
        }
        sb.append(", seqs_count=");
        sb.append(this.seqsCount);
        sb.append(", series_rank=");
        sb.append(this.seriesRank);
        if (this.seriesTab != null) {
            sb.append(", series_tab=");
            sb.append(this.seriesTab);
        }
        sb.append(", duration=");
        sb.append(this.duration);
        List<Integer> list6 = this.typeList;
        if (list6 != null && !list6.isEmpty()) {
            sb.append(", type_list=");
            sb.append(this.typeList);
        }
        sb.append(", is_collect=");
        sb.append(this.isCollect);
        sb.append(", collect_count=");
        sb.append(this.collectCount);
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        sb.append(", group_source=");
        sb.append(this.groupSource);
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        if (this.score != null) {
            sb.append(", score=");
            sb.append(this.score);
        }
        List<LVideoCoverStruct> list7 = this.coverList;
        if (list7 != null && !list7.isEmpty()) {
            sb.append(", cover_list=");
            sb.append(this.coverList);
        }
        if (this.payInfo != null) {
            sb.append(", pay_info=");
            sb.append(this.payInfo);
        }
        sb.append(", is_drm=");
        sb.append(this.isDrm);
        if (this.interactControl != null) {
            sb.append(", interact_control=");
            sb.append(this.interactControl);
        }
        if (this.xiguaGuide != null) {
            sb.append(", xigua_guide=");
            sb.append(this.xiguaGuide);
        }
        if (this.adInfo != null) {
            sb.append(", ad_info=");
            sb.append(this.adInfo);
        }
        sb.append(", album_play_vv=");
        sb.append(this.albumPlayVv);
        if (this.seriesId != null) {
            sb.append(", series_id=");
            sb.append(this.seriesId);
        }
        List<LVideoCoverStruct> list8 = this.largeCoverList;
        if (list8 != null && !list8.isEmpty()) {
            sb.append(", large_cover_list=");
            sb.append(this.largeCoverList);
        }
        List<LVideoCoverStruct> list9 = this.mediumCoverList;
        if (list9 != null && !list9.isEmpty()) {
            sb.append(", medium_cover_list=");
            sb.append(this.mediumCoverList);
        }
        List<LVideoCoverStruct> list10 = this.thumbCoverList;
        if (list10 != null && !list10.isEmpty()) {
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
        sb.append(", label_v2=");
        sb.append(this.labelV2);
        sb.append(", charge_total_count=");
        sb.append(this.chargeTotalCount);
        sb.append(", charge_remain_count=");
        sb.append(this.chargeRemainCount);
        sb.append(", is_album_pay=");
        sb.append(this.isAlbumPay);
        if (this.compassId != null) {
            sb.append(", compass_id=");
            sb.append(this.compassId);
        }
        if (this.languageInfo != null) {
            sb.append(", language_info=");
            sb.append(this.languageInfo);
        }
        if (this.albumType != null) {
            sb.append(", album_type=");
            sb.append(this.albumType);
        }
        sb.append(", resource_type=");
        sb.append(this.resourceType);
        if (this.scheme != null) {
            sb.append(", scheme=");
            sb.append(this.scheme);
        }
        List<String> list11 = this.tags;
        if (list11 != null && !list11.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        List<ActorInfoStruct> list12 = this.actors;
        if (list12 != null && !list12.isEmpty()) {
            sb.append(", actors=");
            sb.append(this.actors);
        }
        sb.replace(0, 2, "AlbumInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AlbumInfoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.albumId = parcel.readString();
        this.title = parcel.readString();
        this.status = parcel.readInt();
        this.episodeUpdateAt = parcel.readInt();
        this.label = parcel.readInt();
        this.rewardList = parcel.createStringArrayList();
        this.categoryStrType = parcel.createStringArrayList();
        this.categoryStrTopic = parcel.createStringArrayList();
        this.region = parcel.readString();
        this.releaseTime = parcel.readLong();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        Parcelable.Creator<ActorInfoStruct> creator = ActorInfoStruct.CREATOR;
        this.actorList = parcel.createTypedArrayList(creator);
        this.intro = parcel.readString();
        this.updateCycle = parcel.readString();
        this.pattern = parcel.readInt();
        this.languageList = parcel.createTypedArrayList(LanguageInfoStruct.CREATOR);
        this.seqsCount = parcel.readInt();
        this.seriesRank = parcel.readInt();
        this.seriesTab = parcel.readString();
        this.duration = parcel.readLong();
        this.typeList = parcel.readArrayList(AlbumInfoStruct.class.getClassLoader());
        this.isCollect = parcel.readInt();
        this.collectCount = parcel.readLong();
        this.subTitle = parcel.readString();
        this.groupSource = parcel.readInt();
        this.labelText = parcel.readString();
        this.awemeId = parcel.readString();
        this.score = parcel.readString();
        Parcelable.Creator<LVideoCoverStruct> creator2 = LVideoCoverStruct.CREATOR;
        this.coverList = parcel.createTypedArrayList(creator2);
        this.payInfo = (PayInfo) parcel.readParcelable(PayInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isDrm = z;
        this.interactControl = (InteractControl) parcel.readParcelable(InteractControl.class.getClassLoader());
        this.xiguaGuide = (XiguaGuide) parcel.readParcelable(XiguaGuide.class.getClassLoader());
        this.adInfo = (AlbumAdInfo) parcel.readParcelable(AlbumAdInfo.class.getClassLoader());
        this.albumPlayVv = parcel.readLong();
        this.seriesId = parcel.readString();
        this.largeCoverList = parcel.createTypedArrayList(creator2);
        this.mediumCoverList = parcel.createTypedArrayList(creator2);
        this.thumbCoverList = parcel.createTypedArrayList(creator2);
        this.chargeInfo = (ContentChargeStruct) parcel.readParcelable(ContentChargeStruct.class.getClassLoader());
        this.productInfo = (EntertainmentProductStruct) parcel.readParcelable(EntertainmentProductStruct.class.getClassLoader());
        this.labelV2 = parcel.readInt();
        this.chargeTotalCount = parcel.readInt();
        this.chargeRemainCount = parcel.readInt();
        this.isAlbumPay = parcel.readByte() != 0;
        this.compassId = parcel.readString();
        this.languageInfo = parcel.readString();
        this.albumType = parcel.readString();
        this.resourceType = parcel.readInt();
        this.scheme = parcel.readString();
        this.tags = parcel.createStringArrayList();
        this.actors = parcel.createTypedArrayList(creator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AlbumInfoStruct)) {
            return false;
        }
        AlbumInfoStruct albumInfoStruct = (AlbumInfoStruct) obj;
        if (unknownFields().equals(albumInfoStruct.unknownFields()) && Internal.equals(this.albumId, albumInfoStruct.albumId) && Internal.equals(this.title, albumInfoStruct.title) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(albumInfoStruct.status)) && Internal.equals(Integer.valueOf(this.episodeUpdateAt), Integer.valueOf(albumInfoStruct.episodeUpdateAt)) && Internal.equals(Integer.valueOf(this.label), Integer.valueOf(albumInfoStruct.label)) && Internal.equals(this.rewardList, albumInfoStruct.rewardList) && Internal.equals(this.categoryStrType, albumInfoStruct.categoryStrType) && Internal.equals(this.categoryStrTopic, albumInfoStruct.categoryStrTopic) && Internal.equals(this.region, albumInfoStruct.region) && Internal.equals(Long.valueOf(this.releaseTime), Long.valueOf(albumInfoStruct.releaseTime)) && Internal.equals(this.cover, albumInfoStruct.cover) && Internal.equals(this.actorList, albumInfoStruct.actorList) && Internal.equals(this.intro, albumInfoStruct.intro) && Internal.equals(this.updateCycle, albumInfoStruct.updateCycle) && Internal.equals(Integer.valueOf(this.pattern), Integer.valueOf(albumInfoStruct.pattern)) && Internal.equals(this.languageList, albumInfoStruct.languageList) && Internal.equals(Integer.valueOf(this.seqsCount), Integer.valueOf(albumInfoStruct.seqsCount)) && Internal.equals(Integer.valueOf(this.seriesRank), Integer.valueOf(albumInfoStruct.seriesRank)) && Internal.equals(this.seriesTab, albumInfoStruct.seriesTab) && Internal.equals(Long.valueOf(this.duration), Long.valueOf(albumInfoStruct.duration)) && Internal.equals(this.typeList, albumInfoStruct.typeList) && Internal.equals(Integer.valueOf(this.isCollect), Integer.valueOf(albumInfoStruct.isCollect)) && Internal.equals(Long.valueOf(this.collectCount), Long.valueOf(albumInfoStruct.collectCount)) && Internal.equals(this.subTitle, albumInfoStruct.subTitle) && Internal.equals(Integer.valueOf(this.groupSource), Integer.valueOf(albumInfoStruct.groupSource)) && Internal.equals(this.labelText, albumInfoStruct.labelText) && Internal.equals(this.awemeId, albumInfoStruct.awemeId) && Internal.equals(this.score, albumInfoStruct.score) && Internal.equals(this.coverList, albumInfoStruct.coverList) && Internal.equals(this.payInfo, albumInfoStruct.payInfo) && Internal.equals(Boolean.valueOf(this.isDrm), Boolean.valueOf(albumInfoStruct.isDrm)) && Internal.equals(this.interactControl, albumInfoStruct.interactControl) && Internal.equals(this.xiguaGuide, albumInfoStruct.xiguaGuide) && Internal.equals(this.adInfo, albumInfoStruct.adInfo) && Internal.equals(Long.valueOf(this.albumPlayVv), Long.valueOf(albumInfoStruct.albumPlayVv)) && Internal.equals(this.seriesId, albumInfoStruct.seriesId) && Internal.equals(this.largeCoverList, albumInfoStruct.largeCoverList) && Internal.equals(this.mediumCoverList, albumInfoStruct.mediumCoverList) && Internal.equals(this.thumbCoverList, albumInfoStruct.thumbCoverList) && Internal.equals(this.chargeInfo, albumInfoStruct.chargeInfo) && Internal.equals(this.productInfo, albumInfoStruct.productInfo) && Internal.equals(Integer.valueOf(this.labelV2), Integer.valueOf(albumInfoStruct.labelV2)) && Internal.equals(Integer.valueOf(this.chargeTotalCount), Integer.valueOf(albumInfoStruct.chargeTotalCount)) && Internal.equals(Integer.valueOf(this.chargeRemainCount), Integer.valueOf(albumInfoStruct.chargeRemainCount)) && Internal.equals(Boolean.valueOf(this.isAlbumPay), Boolean.valueOf(albumInfoStruct.isAlbumPay)) && Internal.equals(this.compassId, albumInfoStruct.compassId) && Internal.equals(this.languageInfo, albumInfoStruct.languageInfo) && Internal.equals(this.albumType, albumInfoStruct.albumType) && Internal.equals(Integer.valueOf(this.resourceType), Integer.valueOf(albumInfoStruct.resourceType)) && Internal.equals(this.scheme, albumInfoStruct.scheme) && Internal.equals(this.tags, albumInfoStruct.tags) && Internal.equals(this.actors, albumInfoStruct.actors)) {
            return true;
        }
        return false;
    }

    public AlbumInfoStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.albumId = builder.album_id;
        this.title = builder.title;
        this.status = builder.status;
        this.episodeUpdateAt = builder.episode_update_at;
        this.label = builder.label;
        this.rewardList = Internal.immutableCopyOf("rewardList", builder.reward_list);
        this.categoryStrType = Internal.immutableCopyOf("categoryStrType", builder.category_str_type);
        this.categoryStrTopic = Internal.immutableCopyOf("categoryStrTopic", builder.category_str_topic);
        this.region = builder.region;
        this.releaseTime = builder.release_time;
        this.cover = builder.cover;
        this.actorList = Internal.immutableCopyOf("actorList", builder.actor_list);
        this.intro = builder.intro;
        this.updateCycle = builder.update_cycle;
        this.pattern = builder.pattern;
        this.languageList = Internal.immutableCopyOf("languageList", builder.language_list);
        this.seqsCount = builder.seqs_count;
        this.seriesRank = builder.series_rank;
        this.seriesTab = builder.series_tab;
        this.duration = builder.duration;
        this.typeList = Internal.immutableCopyOf("typeList", builder.type_list);
        this.isCollect = builder.is_collect;
        this.collectCount = builder.collect_count;
        this.subTitle = builder.sub_title;
        this.groupSource = builder.group_source;
        this.labelText = builder.label_text;
        this.awemeId = builder.aweme_id;
        this.score = builder.score;
        this.coverList = Internal.immutableCopyOf("coverList", builder.cover_list);
        this.payInfo = builder.pay_info;
        this.isDrm = builder.is_drm;
        this.interactControl = builder.interact_control;
        this.xiguaGuide = builder.xigua_guide;
        this.adInfo = builder.ad_info;
        this.albumPlayVv = builder.album_play_vv;
        this.seriesId = builder.series_id;
        this.largeCoverList = Internal.immutableCopyOf("largeCoverList", builder.large_cover_list);
        this.mediumCoverList = Internal.immutableCopyOf("mediumCoverList", builder.medium_cover_list);
        this.thumbCoverList = Internal.immutableCopyOf("thumbCoverList", builder.thumb_cover_list);
        this.chargeInfo = builder.charge_info;
        this.productInfo = builder.product_info;
        this.labelV2 = builder.label_v2;
        this.chargeTotalCount = builder.charge_total_count;
        this.chargeRemainCount = builder.charge_remain_count;
        this.isAlbumPay = builder.is_album_pay;
        this.compassId = builder.compass_id;
        this.languageInfo = builder.language_info;
        this.albumType = builder.album_type;
        this.resourceType = builder.resource_type;
        this.scheme = builder.scheme;
        this.tags = Internal.immutableCopyOf("tags", builder.tags);
        this.actors = Internal.immutableCopyOf("actors", builder.actors);
    }
}
