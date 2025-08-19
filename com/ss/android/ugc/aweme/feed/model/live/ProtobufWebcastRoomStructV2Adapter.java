package com.ss.android.ugc.aweme.feed.model.live;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes51.dex */
public final class ProtobufWebcastRoomStructV2Adapter extends ProtoAdapter<LiveRoomStruct> {

    public static final class ProtoBuilder {
        public StreamUrlStruct additional_stream_url;
        public Integer coins;
        public Long create_time;
        public Integer digg_count;
        public UrlModel dynamic_cover;
        public String extra;
        public Long finish_time;
        public Boolean in_sandbox;
        public Boolean live_type_audio;
        public Boolean live_type_linkmic;
        public Boolean live_type_normal;
        public Boolean live_type_official;
        public Boolean live_type_sandbox;
        public Boolean live_type_screenshot;
        public Boolean live_type_third_party;
        public User owner;
        public UrlModel room_cover;
        public Long room_id;
        public String room_type_tag;
        public ShareInfo share_info;
        public Integer status;
        public Long stream_id;
        public StreamUrlStruct stream_url;
        public String title;
        public Integer total_user_count;
        public Integer user_count;
        public UrlModel webp_cover;
        public Boolean with_linkmic;
    }

    public ProtobufWebcastRoomStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LiveRoomStruct.class);
    }

    public StreamUrlStruct additional_stream_url(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.additional_stream_url;
    }

    public UrlModel dynamic_cover(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.dynamicCover;
    }

    public String extra(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.extra;
    }

    public Boolean live_type_linkmic(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.liveTypeLinkmic;
    }

    public Boolean live_type_normal(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.liveTypeNormal;
    }

    public Boolean live_type_sandbox(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.liveTypeSandbox;
    }

    public User owner(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.owner;
    }

    public UrlModel room_cover(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.roomCover;
    }

    public String room_type_tag(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.roomTypeTag;
    }

    public ShareInfo share_info(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.share_info;
    }

    public StreamUrlStruct stream_url(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.stream_url;
    }

    public String title(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.title;
    }

    public UrlModel webp_cover(LiveRoomStruct liveRoomStruct) {
        return liveRoomStruct.webpCover;
    }

    public Integer coins(LiveRoomStruct liveRoomStruct) {
        return Integer.valueOf(liveRoomStruct.coins);
    }

    public Long create_time(LiveRoomStruct liveRoomStruct) {
        return Long.valueOf(liveRoomStruct.create_time);
    }

    public Integer digg_count(LiveRoomStruct liveRoomStruct) {
        return Integer.valueOf(liveRoomStruct.digg_count);
    }

    public Long finish_time(LiveRoomStruct liveRoomStruct) {
        return Long.valueOf(liveRoomStruct.finish_time);
    }

    public Boolean in_sandbox(LiveRoomStruct liveRoomStruct) {
        return Boolean.valueOf(liveRoomStruct.inSandbox);
    }

    public Boolean live_type_audio(LiveRoomStruct liveRoomStruct) {
        return Boolean.valueOf(liveRoomStruct.liveTypeAudio);
    }

    public Boolean live_type_official(LiveRoomStruct liveRoomStruct) {
        return Boolean.valueOf(liveRoomStruct.isOfficialType);
    }

    public Boolean live_type_screenshot(LiveRoomStruct liveRoomStruct) {
        return Boolean.valueOf(liveRoomStruct.isScreenshot);
    }

    public Boolean live_type_third_party(LiveRoomStruct liveRoomStruct) {
        return Boolean.valueOf(liveRoomStruct.isThirdParty);
    }

    public Long room_id(LiveRoomStruct liveRoomStruct) {
        return Long.valueOf(liveRoomStruct.id);
    }

    public Integer status(LiveRoomStruct liveRoomStruct) {
        return Integer.valueOf(liveRoomStruct.status);
    }

    public Long stream_id(LiveRoomStruct liveRoomStruct) {
        return Long.valueOf(liveRoomStruct.stream_id);
    }

    public Integer total_user_count(LiveRoomStruct liveRoomStruct) {
        return Integer.valueOf(liveRoomStruct.total_user_count);
    }

    public Integer user_count(LiveRoomStruct liveRoomStruct) {
        return Integer.valueOf(liveRoomStruct.user_count);
    }

    public Boolean with_linkmic(LiveRoomStruct liveRoomStruct) {
        return Boolean.valueOf(liveRoomStruct.withLinkmic);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LiveRoomStruct liveRoomStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, room_id(liveRoomStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, status(liveRoomStruct)) + User.ADAPTER.encodedSizeWithTag(3, owner(liveRoomStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, title(liveRoomStruct)) + protoAdapter2.encodedSizeWithTag(5, user_count(liveRoomStruct)) + protoAdapter.encodedSizeWithTag(6, create_time(liveRoomStruct)) + protoAdapter.encodedSizeWithTag(7, finish_time(liveRoomStruct)) + protoAdapter.encodedSizeWithTag(8, stream_id(liveRoomStruct));
        ProtoAdapter<StreamUrlStruct> protoAdapter4 = StreamUrlStruct.ADAPTER;
        int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(9, stream_url(liveRoomStruct)) + ShareInfo.ADAPTER.encodedSizeWithTag(10, share_info(liveRoomStruct)) + protoAdapter2.encodedSizeWithTag(11, digg_count(liveRoomStruct)) + protoAdapter2.encodedSizeWithTag(12, total_user_count(liveRoomStruct)) + protoAdapter2.encodedSizeWithTag(13, coins(liveRoomStruct));
        ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag5 = iEncodedSizeWithTag4 + protoAdapter5.encodedSizeWithTag(14, in_sandbox(liveRoomStruct));
        ProtoAdapter<UrlModel> protoAdapter6 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag5 + protoAdapter6.encodedSizeWithTag(15, dynamic_cover(liveRoomStruct)) + protoAdapter6.encodedSizeWithTag(16, room_cover(liveRoomStruct)) + protoAdapter3.encodedSizeWithTag(17, room_type_tag(liveRoomStruct)) + protoAdapter4.encodedSizeWithTag(18, additional_stream_url(liveRoomStruct)) + protoAdapter6.encodedSizeWithTag(19, webp_cover(liveRoomStruct)) + protoAdapter3.encodedSizeWithTag(20, extra(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(21, live_type_audio(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(22, live_type_third_party(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(23, live_type_screenshot(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(24, live_type_official(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(25, live_type_normal(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(26, live_type_linkmic(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(27, live_type_sandbox(liveRoomStruct)) + protoAdapter5.encodedSizeWithTag(28, with_linkmic(liveRoomStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LiveRoomStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.room_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.owner = User.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.user_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.create_time = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.finish_time = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.stream_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.stream_url = StreamUrlStruct.ADAPTER.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.share_info = ShareInfo.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.digg_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.total_user_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.coins = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.in_sandbox = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.dynamic_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.room_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.room_type_tag = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.additional_stream_url = StreamUrlStruct.ADAPTER.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.webp_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 20:
                        protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.live_type_audio = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.live_type_third_party = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        protoBuilder.live_type_screenshot = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 24:
                        protoBuilder.live_type_official = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        protoBuilder.live_type_normal = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 26:
                        protoBuilder.live_type_linkmic = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        protoBuilder.live_type_sandbox = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 28:
                        protoBuilder.with_linkmic = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                LiveRoomStruct liveRoomStruct = new LiveRoomStruct();
                Long l = protoBuilder.room_id;
                if (l != null) {
                    liveRoomStruct.id = l.longValue();
                }
                Integer num = protoBuilder.status;
                if (num != null) {
                    liveRoomStruct.status = num.intValue();
                }
                User user = protoBuilder.owner;
                if (user != null) {
                    liveRoomStruct.owner = user;
                }
                String str = protoBuilder.title;
                if (str != null) {
                    liveRoomStruct.title = str;
                }
                Integer num2 = protoBuilder.user_count;
                if (num2 != null) {
                    liveRoomStruct.user_count = num2.intValue();
                }
                Long l2 = protoBuilder.create_time;
                if (l2 != null) {
                    liveRoomStruct.create_time = l2.longValue();
                }
                Long l3 = protoBuilder.finish_time;
                if (l3 != null) {
                    liveRoomStruct.finish_time = l3.longValue();
                }
                Long l4 = protoBuilder.stream_id;
                if (l4 != null) {
                    liveRoomStruct.stream_id = l4.longValue();
                }
                StreamUrlStruct streamUrlStruct = protoBuilder.stream_url;
                if (streamUrlStruct != null) {
                    liveRoomStruct.stream_url = streamUrlStruct;
                }
                ShareInfo shareInfo = protoBuilder.share_info;
                if (shareInfo != null) {
                    liveRoomStruct.share_info = shareInfo;
                }
                Integer num3 = protoBuilder.digg_count;
                if (num3 != null) {
                    liveRoomStruct.digg_count = num3.intValue();
                }
                Integer num4 = protoBuilder.total_user_count;
                if (num4 != null) {
                    liveRoomStruct.total_user_count = num4.intValue();
                }
                Integer num5 = protoBuilder.coins;
                if (num5 != null) {
                    liveRoomStruct.coins = num5.intValue();
                }
                Boolean bool = protoBuilder.in_sandbox;
                if (bool != null) {
                    liveRoomStruct.inSandbox = bool.booleanValue();
                }
                UrlModel urlModel = protoBuilder.dynamic_cover;
                if (urlModel != null) {
                    liveRoomStruct.dynamicCover = urlModel;
                }
                UrlModel urlModel2 = protoBuilder.room_cover;
                if (urlModel2 != null) {
                    liveRoomStruct.roomCover = urlModel2;
                }
                String str2 = protoBuilder.room_type_tag;
                if (str2 != null) {
                    liveRoomStruct.roomTypeTag = str2;
                }
                StreamUrlStruct streamUrlStruct2 = protoBuilder.additional_stream_url;
                if (streamUrlStruct2 != null) {
                    liveRoomStruct.additional_stream_url = streamUrlStruct2;
                }
                UrlModel urlModel3 = protoBuilder.webp_cover;
                if (urlModel3 != null) {
                    liveRoomStruct.webpCover = urlModel3;
                }
                String str3 = protoBuilder.extra;
                if (str3 != null) {
                    liveRoomStruct.extra = str3;
                }
                Boolean bool2 = protoBuilder.live_type_audio;
                if (bool2 != null) {
                    liveRoomStruct.liveTypeAudio = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.live_type_third_party;
                if (bool3 != null) {
                    liveRoomStruct.isThirdParty = bool3.booleanValue();
                }
                Boolean bool4 = protoBuilder.live_type_screenshot;
                if (bool4 != null) {
                    liveRoomStruct.isScreenshot = bool4.booleanValue();
                }
                Boolean bool5 = protoBuilder.live_type_official;
                if (bool5 != null) {
                    liveRoomStruct.isOfficialType = bool5.booleanValue();
                }
                Boolean bool6 = protoBuilder.live_type_normal;
                if (bool6 != null) {
                    liveRoomStruct.liveTypeNormal = bool6;
                }
                Boolean bool7 = protoBuilder.live_type_linkmic;
                if (bool7 != null) {
                    liveRoomStruct.liveTypeLinkmic = bool7;
                }
                Boolean bool8 = protoBuilder.live_type_sandbox;
                if (bool8 != null) {
                    liveRoomStruct.liveTypeSandbox = bool8;
                }
                Boolean bool9 = protoBuilder.with_linkmic;
                if (bool9 != null) {
                    liveRoomStruct.withLinkmic = bool9.booleanValue();
                }
                return liveRoomStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LiveRoomStruct liveRoomStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, room_id(liveRoomStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 2, status(liveRoomStruct));
        User.ADAPTER.encodeWithTag(protoWriter, 3, owner(liveRoomStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        protoAdapter3.encodeWithTag(protoWriter, 4, title(liveRoomStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, user_count(liveRoomStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, create_time(liveRoomStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, finish_time(liveRoomStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, stream_id(liveRoomStruct));
        ProtoAdapter<StreamUrlStruct> protoAdapter4 = StreamUrlStruct.ADAPTER;
        protoAdapter4.encodeWithTag(protoWriter, 9, stream_url(liveRoomStruct));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 10, share_info(liveRoomStruct));
        protoAdapter2.encodeWithTag(protoWriter, 11, digg_count(liveRoomStruct));
        protoAdapter2.encodeWithTag(protoWriter, 12, total_user_count(liveRoomStruct));
        protoAdapter2.encodeWithTag(protoWriter, 13, coins(liveRoomStruct));
        ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
        protoAdapter5.encodeWithTag(protoWriter, 14, in_sandbox(liveRoomStruct));
        ProtoAdapter<UrlModel> protoAdapter6 = UrlModel.ADAPTER;
        protoAdapter6.encodeWithTag(protoWriter, 15, dynamic_cover(liveRoomStruct));
        protoAdapter6.encodeWithTag(protoWriter, 16, room_cover(liveRoomStruct));
        protoAdapter3.encodeWithTag(protoWriter, 17, room_type_tag(liveRoomStruct));
        protoAdapter4.encodeWithTag(protoWriter, 18, additional_stream_url(liveRoomStruct));
        protoAdapter6.encodeWithTag(protoWriter, 19, webp_cover(liveRoomStruct));
        protoAdapter3.encodeWithTag(protoWriter, 20, extra(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 21, live_type_audio(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 22, live_type_third_party(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 23, live_type_screenshot(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 24, live_type_official(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 25, live_type_normal(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 26, live_type_linkmic(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 27, live_type_sandbox(liveRoomStruct));
        protoAdapter5.encodeWithTag(protoWriter, 28, with_linkmic(liveRoomStruct));
    }
}
