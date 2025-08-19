package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.AudioStruct;
import com.ss.ugc.aweme.BigThumb;
import com.ss.ugc.aweme.BitrateAudioStruct;
import com.ss.ugc.aweme.VideoSharpInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public final class ProtobufVideoStructV2Adapter extends ProtoAdapter<Video> {

    public static final class ProtoBuilder {
        public UrlModel AiCover;
        public AudioStruct audio;
        public UrlModel blur_cover;
        public UrlModel caption_download_addr;
        public Long cdn_url_expired;
        public UrlModel cover;
        public UrlModel download_addr;
        public UrlModel download_suffix_logo_addr;
        public UrlModel dual_column_cover;
        public Integer duration;
        public UrlModel dynamic_cover;
        public UrlModel extracted_frame;
        public String format;
        public UrlModel gaussian_cover;
        public Boolean has_download_suffix_logo_addr;
        public Boolean has_watermark;
        public Integer height;
        public Integer is_bytevc1;
        public Integer is_h265;
        public Integer is_long_video;
        public Integer is_source_HDR;
        public Integer long_video_real_duration;
        public UrlModel mask_cover;
        public String meta;
        public String misc_download_addrs;
        public Boolean need_set_token;
        public UrlModel new_download_addr;
        public UrlModel origin_cover;
        public UrlModel play_addr;
        public UrlModel play_addr_265;
        public UrlModel play_addr_bytevc1;
        public UrlModel play_addr_h264;
        public UrlModel play_addr_lowbr;
        public String play_auth_token;
        public String ratio;
        public UrlModel replace_series_cover;
        public PlayTokenAuth token_auth;
        public UrlModel ui_alike_download_addr;
        public UrlModel universal_cover_horizontal;
        public UrlModel universal_cover_ultimate;
        public UrlModel universal_cover_vertical;
        public String video_model;
        public VideoSharpInfo video_sharp_info;
        public UrlModel vsize_cover;
        public UrlModel wanna_cover;
        public Integer width;
        public UrlModel y_cover;
        public UrlModel y_cover_hor;
        public List<BitRate> bit_rate = Internal.newMutableList();
        public List<BigThumb> big_thumbs = Internal.newMutableList();
        public List<BitrateAudioStruct> bit_rate_audio = Internal.newMutableList();
    }

    public ProtobufVideoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Video.class);
    }

    public UrlModel AiCover(Video video) {
        return video.aicover;
    }

    public AudioStruct audio(Video video) {
        return video.audio;
    }

    public List<BitRate> bit_rate(Video video) {
        return video.bitRate;
    }

    public List<BitrateAudioStruct> bit_rate_audio(Video video) {
        return video.bitRateAudio;
    }

    public UrlModel blur_cover(Video video) {
        return video.blurCover;
    }

    public UrlModel caption_download_addr(Video video) {
        return video.captionDownloadAddr;
    }

    public UrlModel cover(Video video) {
        return video.cover;
    }

    public UrlModel download_addr(Video video) {
        return video.downloadAddr;
    }

    public UrlModel download_suffix_logo_addr(Video video) {
        return video.suffixLogoAddr;
    }

    public UrlModel dual_column_cover(Video video) {
        return video.dualColumnCover;
    }

    public UrlModel dynamic_cover(Video video) {
        return video.dynamicCover;
    }

    public UrlModel extracted_frame(Video video) {
        return video.extractedFrame;
    }

    public String format(Video video) {
        return video.format;
    }

    public UrlModel gaussian_cover(Video video) {
        return video.horizonalBlurCover;
    }

    public Integer is_bytevc1(Video video) {
        return video.isBytevc1;
    }

    public Integer is_h265(Video video) {
        return video.isH265;
    }

    public Integer is_long_video(Video video) {
        return video.isLongVideo;
    }

    public Integer is_source_HDR(Video video) {
        return video.isSourceHdr;
    }

    public UrlModel mask_cover(Video video) {
        return video.maskCover;
    }

    public String meta(Video video) {
        return video.meta;
    }

    public String misc_download_addrs(Video video) {
        return video.miscDownloadAddrs;
    }

    public UrlModel new_download_addr(Video video) {
        return video.newDownloadAddr;
    }

    public UrlModel origin_cover(Video video) {
        return video.originCover;
    }

    public UrlModel play_addr_bytevc1(Video video) {
        return video.playAddrBytevc1;
    }

    public UrlModel play_addr_lowbr(Video video) {
        return video.playAddrLowbr;
    }

    public String play_auth_token(Video video) {
        return video.playAuthToken;
    }

    public String ratio(Video video) {
        return video.ratio;
    }

    public UrlModel replace_series_cover(Video video) {
        return video.replaceSeriesCover;
    }

    public PlayTokenAuth token_auth(Video video) {
        return video.drmTokenAuth;
    }

    public UrlModel ui_alike_download_addr(Video video) {
        return video.uiAlikeAddr;
    }

    public UrlModel universal_cover_horizontal(Video video) {
        return video.universalCoverHorizontal;
    }

    public UrlModel universal_cover_ultimate(Video video) {
        return video.universalCoverUltimate;
    }

    public UrlModel universal_cover_vertical(Video video) {
        return video.universalCoverVertical;
    }

    public String video_model(Video video) {
        return video.dVideoModel;
    }

    public VideoSharpInfo video_sharp_info(Video video) {
        return video.videoSharpInfo;
    }

    public UrlModel vsize_cover(Video video) {
        return video.vsizeCover;
    }

    public UrlModel wanna_cover(Video video) {
        return video.wannaCover;
    }

    public UrlModel y_cover(Video video) {
        return video.yCover;
    }

    public UrlModel y_cover_hor(Video video) {
        return video.yCoverHor;
    }

    public Long cdn_url_expired(Video video) {
        return Long.valueOf(video.cdnUrlExpired);
    }

    public Integer duration(Video video) {
        return Integer.valueOf(video.videoLength);
    }

    public Boolean has_download_suffix_logo_addr(Video video) {
        return Boolean.valueOf(video.hasSuffixWaterMark);
    }

    public Boolean has_watermark(Video video) {
        return Boolean.valueOf(video.hasWaterMark);
    }

    public Integer height(Video video) {
        return Integer.valueOf(video.height);
    }

    public Integer long_video_real_duration(Video video) {
        return Integer.valueOf(video.longVideoRealDuration);
    }

    public Boolean need_set_token(Video video) {
        return Boolean.valueOf(video.needSetCookie);
    }

    public Integer width(Video video) {
        return Integer.valueOf(video.width);
    }

    public UrlModel play_addr(Video video) {
        return (UrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), video.playAddr), UrlModel.class);
    }

    public UrlModel play_addr_265(Video video) {
        return (UrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), video.playAddrH265), UrlModel.class);
    }

    public UrlModel play_addr_h264(Video video) {
        return (UrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), video.h264PlayAddr), UrlModel.class);
    }

    public List<BigThumb> big_thumbs(Video video) {
        ArrayList arrayList = new ArrayList();
        if (video.videoThumbs == null) {
            return arrayList;
        }
        for (int i = 0; i < video.videoThumbs.size(); i++) {
            arrayList.add(GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), video.videoThumbs.get(i)), BigThumb.class));
        }
        return arrayList;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Video video) {
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, play_addr(video)) + protoAdapter.encodedSizeWithTag(2, cover(video));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, height(video)) + protoAdapter2.encodedSizeWithTag(4, width(video)) + protoAdapter.encodedSizeWithTag(5, dynamic_cover(video)) + protoAdapter.encodedSizeWithTag(6, origin_cover(video));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(7, ratio(video)) + protoAdapter.encodedSizeWithTag(8, download_addr(video));
        ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(9, has_watermark(video)) + protoAdapter.encodedSizeWithTag(10, play_addr_lowbr(video)) + BitRate.ADAPTER.asRepeated().encodedSizeWithTag(11, bit_rate(video)) + protoAdapter.encodedSizeWithTag(12, new_download_addr(video)) + protoAdapter2.encodedSizeWithTag(13, duration(video)) + protoAdapter.encodedSizeWithTag(14, download_suffix_logo_addr(video)) + protoAdapter4.encodedSizeWithTag(15, has_download_suffix_logo_addr(video)) + protoAdapter.encodedSizeWithTag(16, play_addr_265(video)) + protoAdapter2.encodedSizeWithTag(17, is_h265(video)) + protoAdapter.encodedSizeWithTag(18, play_addr_h264(video)) + protoAdapter.encodedSizeWithTag(19, ui_alike_download_addr(video)) + protoAdapter.encodedSizeWithTag(20, caption_download_addr(video)) + ProtoAdapter.INT64.encodedSizeWithTag(21, cdn_url_expired(video)) + protoAdapter2.encodedSizeWithTag(22, is_long_video(video)) + protoAdapter3.encodedSizeWithTag(23, video_model(video)) + protoAdapter4.encodedSizeWithTag(24, need_set_token(video)) + protoAdapter3.encodedSizeWithTag(25, misc_download_addrs(video)) + PlayTokenAuth.ADAPTER.encodedSizeWithTag(26, token_auth(video)) + protoAdapter.encodedSizeWithTag(27, play_addr_bytevc1(video)) + protoAdapter2.encodedSizeWithTag(28, is_bytevc1(video)) + BigThumb.ADAPTER.asRepeated().encodedSizeWithTag(29, big_thumbs(video)) + protoAdapter3.encodedSizeWithTag(30, meta(video)) + protoAdapter.encodedSizeWithTag(31, blur_cover(video)) + protoAdapter.encodedSizeWithTag(32, AiCover(video)) + protoAdapter2.encodedSizeWithTag(33, is_source_HDR(video)) + AudioStruct.ADAPTER.encodedSizeWithTag(34, audio(video)) + protoAdapter.encodedSizeWithTag(35, mask_cover(video)) + protoAdapter2.encodedSizeWithTag(36, long_video_real_duration(video)) + protoAdapter3.encodedSizeWithTag(37, play_auth_token(video)) + protoAdapter.encodedSizeWithTag(38, replace_series_cover(video)) + protoAdapter.encodedSizeWithTag(39, vsize_cover(video)) + protoAdapter.encodedSizeWithTag(40, extracted_frame(video)) + BitrateAudioStruct.ADAPTER.asRepeated().encodedSizeWithTag(41, bit_rate_audio(video)) + protoAdapter.encodedSizeWithTag(42, y_cover(video)) + protoAdapter.encodedSizeWithTag(43, y_cover_hor(video)) + protoAdapter3.encodedSizeWithTag(44, format(video)) + protoAdapter.encodedSizeWithTag(45, gaussian_cover(video)) + VideoSharpInfo.ADAPTER.encodedSizeWithTag(46, video_sharp_info(video)) + protoAdapter.encodedSizeWithTag(47, wanna_cover(video)) + protoAdapter.encodedSizeWithTag(48, dual_column_cover(video)) + protoAdapter.encodedSizeWithTag(49, universal_cover_ultimate(video)) + protoAdapter.encodedSizeWithTag(50, universal_cover_horizontal(video)) + protoAdapter.encodedSizeWithTag(51, universal_cover_vertical(video));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Video decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.play_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.height = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.width = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.dynamic_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.origin_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.ratio = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.download_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.has_watermark = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.play_addr_lowbr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.bit_rate.add(BitRate.ADAPTER.decode(protoReader));
                        break;
                    case 12:
                        protoBuilder.new_download_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.duration = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.download_suffix_logo_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.has_download_suffix_logo_addr = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.play_addr_265 = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.is_h265 = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.play_addr_h264 = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.ui_alike_download_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 20:
                        protoBuilder.caption_download_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.cdn_url_expired = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.is_long_video = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        protoBuilder.video_model = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 24:
                        protoBuilder.need_set_token = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        protoBuilder.misc_download_addrs = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 26:
                        protoBuilder.token_auth = PlayTokenAuth.ADAPTER.decode(protoReader);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        protoBuilder.play_addr_bytevc1 = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 28:
                        protoBuilder.is_bytevc1 = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 29:
                        protoBuilder.big_thumbs.add(BigThumb.ADAPTER.decode(protoReader));
                        break;
                    case 30:
                        protoBuilder.meta = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 31:
                        protoBuilder.blur_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 32:
                        protoBuilder.AiCover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        protoBuilder.is_source_HDR = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        protoBuilder.audio = AudioStruct.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        protoBuilder.mask_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        protoBuilder.long_video_real_duration = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        protoBuilder.play_auth_token = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        protoBuilder.replace_series_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        protoBuilder.vsize_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 40:
                        protoBuilder.extracted_frame = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        protoBuilder.bit_rate_audio.add(BitrateAudioStruct.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        protoBuilder.y_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        protoBuilder.y_cover_hor = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                        protoBuilder.format = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                        protoBuilder.gaussian_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                        protoBuilder.video_sharp_info = VideoSharpInfo.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                        protoBuilder.wanna_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 48:
                        protoBuilder.dual_column_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 49:
                        protoBuilder.universal_cover_ultimate = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 50:
                        protoBuilder.universal_cover_horizontal = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 51:
                        protoBuilder.universal_cover_vertical = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                Video video = new Video();
                if (protoBuilder.play_addr != null) {
                    video.playAddr = (VideoUrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.play_addr), VideoUrlModel.class);
                }
                UrlModel urlModel = protoBuilder.cover;
                if (urlModel != null) {
                    video.cover = urlModel;
                }
                Integer num = protoBuilder.height;
                if (num != null) {
                    video.height = num.intValue();
                }
                Integer num2 = protoBuilder.width;
                if (num2 != null) {
                    video.width = num2.intValue();
                }
                UrlModel urlModel2 = protoBuilder.dynamic_cover;
                if (urlModel2 != null) {
                    video.dynamicCover = urlModel2;
                }
                UrlModel urlModel3 = protoBuilder.origin_cover;
                if (urlModel3 != null) {
                    video.originCover = urlModel3;
                }
                String str = protoBuilder.ratio;
                if (str != null) {
                    video.ratio = str;
                }
                UrlModel urlModel4 = protoBuilder.download_addr;
                if (urlModel4 != null) {
                    video.downloadAddr = urlModel4;
                }
                Boolean bool = protoBuilder.has_watermark;
                if (bool != null) {
                    video.hasWaterMark = bool.booleanValue();
                }
                UrlModel urlModel5 = protoBuilder.play_addr_lowbr;
                if (urlModel5 != null) {
                    video.playAddrLowbr = urlModel5;
                }
                List<BitRate> list = protoBuilder.bit_rate;
                if (list != null) {
                    video.bitRate = list;
                }
                UrlModel urlModel6 = protoBuilder.new_download_addr;
                if (urlModel6 != null) {
                    video.newDownloadAddr = urlModel6;
                }
                Integer num3 = protoBuilder.duration;
                if (num3 != null) {
                    video.videoLength = num3.intValue();
                }
                UrlModel urlModel7 = protoBuilder.download_suffix_logo_addr;
                if (urlModel7 != null) {
                    video.suffixLogoAddr = urlModel7;
                }
                Boolean bool2 = protoBuilder.has_download_suffix_logo_addr;
                if (bool2 != null) {
                    video.hasSuffixWaterMark = bool2.booleanValue();
                }
                if (protoBuilder.play_addr_265 != null) {
                    video.playAddrH265 = (VideoUrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.play_addr_265), VideoUrlModel.class);
                }
                Integer num4 = protoBuilder.is_h265;
                if (num4 != null) {
                    video.isH265 = num4;
                }
                if (protoBuilder.play_addr_h264 != null) {
                    video.h264PlayAddr = (VideoUrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.play_addr_h264), VideoUrlModel.class);
                }
                UrlModel urlModel8 = protoBuilder.ui_alike_download_addr;
                if (urlModel8 != null) {
                    video.uiAlikeAddr = urlModel8;
                }
                UrlModel urlModel9 = protoBuilder.caption_download_addr;
                if (urlModel9 != null) {
                    video.captionDownloadAddr = urlModel9;
                }
                Long l = protoBuilder.cdn_url_expired;
                if (l != null) {
                    video.cdnUrlExpired = l.longValue();
                }
                Integer num5 = protoBuilder.is_long_video;
                if (num5 != null) {
                    video.isLongVideo = num5;
                }
                String str2 = protoBuilder.video_model;
                if (str2 != null) {
                    video.dVideoModel = str2;
                }
                Boolean bool3 = protoBuilder.need_set_token;
                if (bool3 != null) {
                    video.needSetCookie = bool3.booleanValue();
                }
                String str3 = protoBuilder.misc_download_addrs;
                if (str3 != null) {
                    video.miscDownloadAddrs = str3;
                }
                PlayTokenAuth playTokenAuth = protoBuilder.token_auth;
                if (playTokenAuth != null) {
                    video.drmTokenAuth = playTokenAuth;
                }
                UrlModel urlModel10 = protoBuilder.play_addr_bytevc1;
                if (urlModel10 != null) {
                    video.playAddrBytevc1 = urlModel10;
                }
                Integer num6 = protoBuilder.is_bytevc1;
                if (num6 != null) {
                    video.isBytevc1 = num6;
                }
                if (protoBuilder.big_thumbs != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < protoBuilder.big_thumbs.size(); i++) {
                        arrayList.add(GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.big_thumbs.get(i)), JsonElement.class));
                    }
                    video.videoThumbs = arrayList;
                }
                String str4 = protoBuilder.meta;
                if (str4 != null) {
                    video.meta = str4;
                }
                UrlModel urlModel11 = protoBuilder.blur_cover;
                if (urlModel11 != null) {
                    video.blurCover = urlModel11;
                }
                UrlModel urlModel12 = protoBuilder.AiCover;
                if (urlModel12 != null) {
                    video.aicover = urlModel12;
                }
                Integer num7 = protoBuilder.is_source_HDR;
                if (num7 != null) {
                    video.isSourceHdr = num7;
                }
                AudioStruct audioStruct = protoBuilder.audio;
                if (audioStruct != null) {
                    video.audio = audioStruct;
                }
                UrlModel urlModel13 = protoBuilder.mask_cover;
                if (urlModel13 != null) {
                    video.maskCover = urlModel13;
                }
                Integer num8 = protoBuilder.long_video_real_duration;
                if (num8 != null) {
                    video.longVideoRealDuration = num8.intValue();
                }
                String str5 = protoBuilder.play_auth_token;
                if (str5 != null) {
                    video.playAuthToken = str5;
                }
                UrlModel urlModel14 = protoBuilder.replace_series_cover;
                if (urlModel14 != null) {
                    video.replaceSeriesCover = urlModel14;
                }
                UrlModel urlModel15 = protoBuilder.vsize_cover;
                if (urlModel15 != null) {
                    video.vsizeCover = urlModel15;
                }
                UrlModel urlModel16 = protoBuilder.extracted_frame;
                if (urlModel16 != null) {
                    video.extractedFrame = urlModel16;
                }
                List<BitrateAudioStruct> list2 = protoBuilder.bit_rate_audio;
                if (list2 != null) {
                    video.bitRateAudio = list2;
                }
                UrlModel urlModel17 = protoBuilder.y_cover;
                if (urlModel17 != null) {
                    video.yCover = urlModel17;
                }
                UrlModel urlModel18 = protoBuilder.y_cover_hor;
                if (urlModel18 != null) {
                    video.yCoverHor = urlModel18;
                }
                String str6 = protoBuilder.format;
                if (str6 != null) {
                    video.format = str6;
                }
                UrlModel urlModel19 = protoBuilder.gaussian_cover;
                if (urlModel19 != null) {
                    video.horizonalBlurCover = urlModel19;
                }
                VideoSharpInfo videoSharpInfo = protoBuilder.video_sharp_info;
                if (videoSharpInfo != null) {
                    video.videoSharpInfo = videoSharpInfo;
                }
                UrlModel urlModel20 = protoBuilder.wanna_cover;
                if (urlModel20 != null) {
                    video.wannaCover = urlModel20;
                }
                UrlModel urlModel21 = protoBuilder.dual_column_cover;
                if (urlModel21 != null) {
                    video.dualColumnCover = urlModel21;
                }
                UrlModel urlModel22 = protoBuilder.universal_cover_ultimate;
                if (urlModel22 != null) {
                    video.universalCoverUltimate = urlModel22;
                }
                UrlModel urlModel23 = protoBuilder.universal_cover_horizontal;
                if (urlModel23 != null) {
                    video.universalCoverHorizontal = urlModel23;
                }
                UrlModel urlModel24 = protoBuilder.universal_cover_vertical;
                if (urlModel24 != null) {
                    video.universalCoverVertical = urlModel24;
                }
                return video;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Video video) {
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 1, play_addr(video));
        protoAdapter.encodeWithTag(protoWriter, 2, cover(video));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, height(video));
        protoAdapter2.encodeWithTag(protoWriter, 4, width(video));
        protoAdapter.encodeWithTag(protoWriter, 5, dynamic_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 6, origin_cover(video));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        protoAdapter3.encodeWithTag(protoWriter, 7, ratio(video));
        protoAdapter.encodeWithTag(protoWriter, 8, download_addr(video));
        ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
        protoAdapter4.encodeWithTag(protoWriter, 9, has_watermark(video));
        protoAdapter.encodeWithTag(protoWriter, 10, play_addr_lowbr(video));
        BitRate.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, bit_rate(video));
        protoAdapter.encodeWithTag(protoWriter, 12, new_download_addr(video));
        protoAdapter2.encodeWithTag(protoWriter, 13, duration(video));
        protoAdapter.encodeWithTag(protoWriter, 14, download_suffix_logo_addr(video));
        protoAdapter4.encodeWithTag(protoWriter, 15, has_download_suffix_logo_addr(video));
        protoAdapter.encodeWithTag(protoWriter, 16, play_addr_265(video));
        protoAdapter2.encodeWithTag(protoWriter, 17, is_h265(video));
        protoAdapter.encodeWithTag(protoWriter, 18, play_addr_h264(video));
        protoAdapter.encodeWithTag(protoWriter, 19, ui_alike_download_addr(video));
        protoAdapter.encodeWithTag(protoWriter, 20, caption_download_addr(video));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 21, cdn_url_expired(video));
        protoAdapter2.encodeWithTag(protoWriter, 22, is_long_video(video));
        protoAdapter3.encodeWithTag(protoWriter, 23, video_model(video));
        protoAdapter4.encodeWithTag(protoWriter, 24, need_set_token(video));
        protoAdapter3.encodeWithTag(protoWriter, 25, misc_download_addrs(video));
        PlayTokenAuth.ADAPTER.encodeWithTag(protoWriter, 26, token_auth(video));
        protoAdapter.encodeWithTag(protoWriter, 27, play_addr_bytevc1(video));
        protoAdapter2.encodeWithTag(protoWriter, 28, is_bytevc1(video));
        BigThumb.ADAPTER.asRepeated().encodeWithTag(protoWriter, 29, big_thumbs(video));
        protoAdapter3.encodeWithTag(protoWriter, 30, meta(video));
        protoAdapter.encodeWithTag(protoWriter, 31, blur_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 32, AiCover(video));
        protoAdapter2.encodeWithTag(protoWriter, 33, is_source_HDR(video));
        AudioStruct.ADAPTER.encodeWithTag(protoWriter, 34, audio(video));
        protoAdapter.encodeWithTag(protoWriter, 35, mask_cover(video));
        protoAdapter2.encodeWithTag(protoWriter, 36, long_video_real_duration(video));
        protoAdapter3.encodeWithTag(protoWriter, 37, play_auth_token(video));
        protoAdapter.encodeWithTag(protoWriter, 38, replace_series_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 39, vsize_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 40, extracted_frame(video));
        BitrateAudioStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 41, bit_rate_audio(video));
        protoAdapter.encodeWithTag(protoWriter, 42, y_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 43, y_cover_hor(video));
        protoAdapter3.encodeWithTag(protoWriter, 44, format(video));
        protoAdapter.encodeWithTag(protoWriter, 45, gaussian_cover(video));
        VideoSharpInfo.ADAPTER.encodeWithTag(protoWriter, 46, video_sharp_info(video));
        protoAdapter.encodeWithTag(protoWriter, 47, wanna_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 48, dual_column_cover(video));
        protoAdapter.encodeWithTag(protoWriter, 49, universal_cover_ultimate(video));
        protoAdapter.encodeWithTag(protoWriter, 50, universal_cover_horizontal(video));
        protoAdapter.encodeWithTag(protoWriter, 51, universal_cover_vertical(video));
    }
}
