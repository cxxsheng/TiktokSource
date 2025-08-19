package com.ss.android.ugc.aweme.discover.model;

import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;

/* loaded from: classes22.dex */
public final class ProtobufHotSearchWordStructV2Adapter extends ProtoAdapter<HotSearchItem> {

    public static final class ProtoBuilder {
        public String ad_data;
        public Boolean can_extend_detail;
        public String challenge_id;
        public String customer_label;
        public Long event_time;
        public String group_id;
        public Long hot_value;
        public HotWordGuideInfoStruct hot_word_guide_info;
        public String hotlist_param;
        public Integer label;
        public Integer position;
        public List<HotSearchItem> related_words = Internal.newMutableList();
        public Integer room_count;
        public String schema;
        public String search_word;
        public String sentence_id;
        public String top_aweme_id;
        public Integer video_count;
        public Long view_count;
        public String word;
        public UrlModel word_cover;
        public Integer word_type;
    }

    public ProtobufHotSearchWordStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotSearchItem.class);
    }

    public String challenge_id(HotSearchItem hotSearchItem) {
        return hotSearchItem.challengeId;
    }

    public String customer_label(HotSearchItem hotSearchItem) {
        return hotSearchItem.customerLable;
    }

    public Long event_time(HotSearchItem hotSearchItem) {
        return hotSearchItem.eventTime;
    }

    public String group_id(HotSearchItem hotSearchItem) {
        return hotSearchItem.id;
    }

    public HotWordGuideInfoStruct hot_word_guide_info(HotSearchItem hotSearchItem) {
        return hotSearchItem.hotWordGuideInfo;
    }

    public String hotlist_param(HotSearchItem hotSearchItem) {
        return hotSearchItem.hotListParam;
    }

    public List<HotSearchItem> related_words(HotSearchItem hotSearchItem) {
        return hotSearchItem.relatedWordsFromServer;
    }

    public String schema(HotSearchItem hotSearchItem) {
        return hotSearchItem.schema;
    }

    public String search_word(HotSearchItem hotSearchItem) {
        return hotSearchItem.realSearchWord;
    }

    public String sentence_id(HotSearchItem hotSearchItem) {
        return hotSearchItem.sentenceId;
    }

    public String top_aweme_id(HotSearchItem hotSearchItem) {
        return hotSearchItem.topAwemeId;
    }

    public String word(HotSearchItem hotSearchItem) {
        return hotSearchItem.word;
    }

    public UrlModel word_cover(HotSearchItem hotSearchItem) {
        return hotSearchItem.urlModel;
    }

    public Boolean can_extend_detail(HotSearchItem hotSearchItem) {
        return Boolean.valueOf(hotSearchItem.canExtendDetail);
    }

    public Long hot_value(HotSearchItem hotSearchItem) {
        return Long.valueOf(hotSearchItem.hotValue);
    }

    public Integer label(HotSearchItem hotSearchItem) {
        return Integer.valueOf(hotSearchItem.label);
    }

    public Integer position(HotSearchItem hotSearchItem) {
        return Integer.valueOf(hotSearchItem.position);
    }

    public Integer room_count(HotSearchItem hotSearchItem) {
        return Integer.valueOf(hotSearchItem.roomCount);
    }

    public Integer video_count(HotSearchItem hotSearchItem) {
        return Integer.valueOf(hotSearchItem.videoCount);
    }

    public Long view_count(HotSearchItem hotSearchItem) {
        return Long.valueOf(hotSearchItem.viewCount);
    }

    public Integer word_type(HotSearchItem hotSearchItem) {
        return Integer.valueOf(hotSearchItem.wordType);
    }

    public String ad_data(HotSearchItem hotSearchItem) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), hotSearchItem.adData);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotSearchItem hotSearchItem) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, word(hotSearchItem));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, label(hotSearchItem));
        ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, hot_value(hotSearchItem)) + protoAdapter.encodedSizeWithTag(4, search_word(hotSearchItem)) + protoAdapter.encodedSizeWithTag(5, challenge_id(hotSearchItem)) + UrlModel.ADAPTER.encodedSizeWithTag(6, word_cover(hotSearchItem)) + protoAdapter.encodedSizeWithTag(7, ad_data(hotSearchItem)) + protoAdapter2.encodedSizeWithTag(8, position(hotSearchItem)) + protoAdapter2.encodedSizeWithTag(9, video_count(hotSearchItem)) + protoAdapter.encodedSizeWithTag(10, group_id(hotSearchItem)) + protoAdapter.encodedSizeWithTag(11, top_aweme_id(hotSearchItem)) + ProtoAdapter.BOOL.encodedSizeWithTag(12, can_extend_detail(hotSearchItem)) + protoAdapter.encodedSizeWithTag(13, schema(hotSearchItem)) + protoAdapter2.encodedSizeWithTag(14, word_type(hotSearchItem)) + protoAdapter2.encodedSizeWithTag(15, room_count(hotSearchItem)) + protoAdapter.encodedSizeWithTag(16, sentence_id(hotSearchItem)) + protoAdapter.encodedSizeWithTag(17, customer_label(hotSearchItem)) + protoAdapter3.encodedSizeWithTag(18, event_time(hotSearchItem)) + HotSearchItem.ADAPTER.asRepeated().encodedSizeWithTag(19, related_words(hotSearchItem)) + HotWordGuideInfoStruct.ADAPTER.encodedSizeWithTag(20, hot_word_guide_info(hotSearchItem)) + protoAdapter3.encodedSizeWithTag(21, view_count(hotSearchItem)) + protoAdapter.encodedSizeWithTag(22, hotlist_param(hotSearchItem));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotSearchItem decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.word = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.label = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.hot_value = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.search_word = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.challenge_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.word_cover = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.ad_data = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.position = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.video_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.group_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.top_aweme_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.can_extend_detail = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.word_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.room_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.sentence_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.customer_label = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.event_time = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.related_words.add(HotSearchItem.ADAPTER.decode(protoReader));
                        break;
                    case 20:
                        protoBuilder.hot_word_guide_info = HotWordGuideInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.view_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.hotlist_param = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                HotSearchItem hotSearchItem = new HotSearchItem();
                String str = protoBuilder.word;
                if (str != null) {
                    hotSearchItem.word = str;
                }
                Integer num = protoBuilder.label;
                if (num != null) {
                    hotSearchItem.label = num.intValue();
                }
                Long l = protoBuilder.hot_value;
                if (l != null) {
                    hotSearchItem.hotValue = l.longValue();
                }
                String str2 = protoBuilder.search_word;
                if (str2 != null) {
                    hotSearchItem.realSearchWord = str2;
                }
                String str3 = protoBuilder.challenge_id;
                if (str3 != null) {
                    hotSearchItem.challengeId = str3;
                }
                UrlModel urlModel = protoBuilder.word_cover;
                if (urlModel != null) {
                    hotSearchItem.urlModel = urlModel;
                }
                if (protoBuilder.ad_data != null) {
                    hotSearchItem.adData = (HotSearchAdData) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), protoBuilder.ad_data, HotSearchAdData.class);
                }
                Integer num2 = protoBuilder.position;
                if (num2 != null) {
                    hotSearchItem.position = num2.intValue();
                }
                Integer num3 = protoBuilder.video_count;
                if (num3 != null) {
                    hotSearchItem.videoCount = num3.intValue();
                }
                String str4 = protoBuilder.group_id;
                if (str4 != null) {
                    hotSearchItem.id = str4;
                }
                String str5 = protoBuilder.top_aweme_id;
                if (str5 != null) {
                    hotSearchItem.topAwemeId = str5;
                }
                Boolean bool = protoBuilder.can_extend_detail;
                if (bool != null) {
                    hotSearchItem.canExtendDetail = bool.booleanValue();
                }
                String str6 = protoBuilder.schema;
                if (str6 != null) {
                    hotSearchItem.schema = str6;
                }
                Integer num4 = protoBuilder.word_type;
                if (num4 != null) {
                    hotSearchItem.wordType = num4.intValue();
                }
                Integer num5 = protoBuilder.room_count;
                if (num5 != null) {
                    hotSearchItem.roomCount = num5.intValue();
                }
                String str7 = protoBuilder.sentence_id;
                if (str7 != null) {
                    hotSearchItem.sentenceId = str7;
                }
                String str8 = protoBuilder.customer_label;
                if (str8 != null) {
                    hotSearchItem.customerLable = str8;
                }
                Long l2 = protoBuilder.event_time;
                if (l2 != null) {
                    hotSearchItem.eventTime = l2;
                }
                List<HotSearchItem> list = protoBuilder.related_words;
                if (list != null) {
                    hotSearchItem.relatedWordsFromServer = list;
                }
                HotWordGuideInfoStruct hotWordGuideInfoStruct = protoBuilder.hot_word_guide_info;
                if (hotWordGuideInfoStruct != null) {
                    hotSearchItem.hotWordGuideInfo = hotWordGuideInfoStruct;
                }
                Long l3 = protoBuilder.view_count;
                if (l3 != null) {
                    hotSearchItem.viewCount = l3.longValue();
                }
                String str9 = protoBuilder.hotlist_param;
                if (str9 != null) {
                    hotSearchItem.hotListParam = str9;
                }
                return hotSearchItem;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotSearchItem hotSearchItem) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, word(hotSearchItem));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 2, label(hotSearchItem));
        ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
        protoAdapter3.encodeWithTag(protoWriter, 3, hot_value(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 4, search_word(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 5, challenge_id(hotSearchItem));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 6, word_cover(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 7, ad_data(hotSearchItem));
        protoAdapter2.encodeWithTag(protoWriter, 8, position(hotSearchItem));
        protoAdapter2.encodeWithTag(protoWriter, 9, video_count(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 10, group_id(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 11, top_aweme_id(hotSearchItem));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, can_extend_detail(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 13, schema(hotSearchItem));
        protoAdapter2.encodeWithTag(protoWriter, 14, word_type(hotSearchItem));
        protoAdapter2.encodeWithTag(protoWriter, 15, room_count(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 16, sentence_id(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 17, customer_label(hotSearchItem));
        protoAdapter3.encodeWithTag(protoWriter, 18, event_time(hotSearchItem));
        HotSearchItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 19, related_words(hotSearchItem));
        HotWordGuideInfoStruct.ADAPTER.encodeWithTag(protoWriter, 20, hot_word_guide_info(hotSearchItem));
        protoAdapter3.encodeWithTag(protoWriter, 21, view_count(hotSearchItem));
        protoAdapter.encodeWithTag(protoWriter, 22, hotlist_param(hotSearchItem));
    }
}
