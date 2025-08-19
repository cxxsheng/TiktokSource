package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufAwemeSearchStructV2Adapter extends ProtoAdapter<HotSearchInfo> {

    public static final class ProtoBuilder {
        public String challenge_id;
        public String group_id;
        public Integer label;
        public Integer pattern_type;
        public Integer rank;
        public String search_word;
        public String sentence;
        public Long value;
        public Integer vb_rank;
        public Long vb_rank_value;
    }

    public ProtobufAwemeSearchStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotSearchInfo.class);
    }

    public String challenge_id(HotSearchInfo hotSearchInfo) {
        return hotSearchInfo.challengeId;
    }

    public String group_id(HotSearchInfo hotSearchInfo) {
        return hotSearchInfo.id;
    }

    public String search_word(HotSearchInfo hotSearchInfo) {
        return hotSearchInfo.searchWord;
    }

    public String sentence(HotSearchInfo hotSearchInfo) {
        return hotSearchInfo.sentence;
    }

    public Integer label(HotSearchInfo hotSearchInfo) {
        return Integer.valueOf(hotSearchInfo.label);
    }

    public Integer pattern_type(HotSearchInfo hotSearchInfo) {
        return Integer.valueOf(hotSearchInfo.patternType);
    }

    public Integer rank(HotSearchInfo hotSearchInfo) {
        return Integer.valueOf(hotSearchInfo.rank);
    }

    public Long value(HotSearchInfo hotSearchInfo) {
        return Long.valueOf(hotSearchInfo.value);
    }

    public Integer vb_rank(HotSearchInfo hotSearchInfo) {
        return Integer.valueOf(hotSearchInfo.videoRank);
    }

    public Long vb_rank_value(HotSearchInfo hotSearchInfo) {
        return Long.valueOf(hotSearchInfo.videoRankVV);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotSearchInfo hotSearchInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, sentence(hotSearchInfo)) + protoAdapter.encodedSizeWithTag(2, challenge_id(hotSearchInfo)) + protoAdapter.encodedSizeWithTag(3, search_word(hotSearchInfo));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, value(hotSearchInfo));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, vb_rank(hotSearchInfo)) + protoAdapter2.encodedSizeWithTag(6, vb_rank_value(hotSearchInfo)) + protoAdapter3.encodedSizeWithTag(7, rank(hotSearchInfo)) + protoAdapter.encodedSizeWithTag(8, group_id(hotSearchInfo)) + protoAdapter3.encodedSizeWithTag(9, label(hotSearchInfo)) + protoAdapter3.encodedSizeWithTag(10, pattern_type(hotSearchInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotSearchInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.sentence = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.challenge_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.search_word = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.value = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.vb_rank = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.vb_rank_value = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.rank = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.group_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.label = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.pattern_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                HotSearchInfo hotSearchInfo = new HotSearchInfo();
                String str = protoBuilder.sentence;
                if (str != null) {
                    hotSearchInfo.sentence = str;
                }
                String str2 = protoBuilder.challenge_id;
                if (str2 != null) {
                    hotSearchInfo.challengeId = str2;
                }
                String str3 = protoBuilder.search_word;
                if (str3 != null) {
                    hotSearchInfo.searchWord = str3;
                }
                Long l = protoBuilder.value;
                if (l != null) {
                    hotSearchInfo.value = l.longValue();
                }
                Integer num = protoBuilder.vb_rank;
                if (num != null) {
                    hotSearchInfo.videoRank = num.intValue();
                }
                Long l2 = protoBuilder.vb_rank_value;
                if (l2 != null) {
                    hotSearchInfo.videoRankVV = l2.longValue();
                }
                Integer num2 = protoBuilder.rank;
                if (num2 != null) {
                    hotSearchInfo.rank = num2.intValue();
                }
                String str4 = protoBuilder.group_id;
                if (str4 != null) {
                    hotSearchInfo.id = str4;
                }
                Integer num3 = protoBuilder.label;
                if (num3 != null) {
                    hotSearchInfo.label = num3.intValue();
                }
                Integer num4 = protoBuilder.pattern_type;
                if (num4 != null) {
                    hotSearchInfo.patternType = num4.intValue();
                }
                return hotSearchInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotSearchInfo hotSearchInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, sentence(hotSearchInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, challenge_id(hotSearchInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, search_word(hotSearchInfo));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 4, value(hotSearchInfo));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        protoAdapter3.encodeWithTag(protoWriter, 5, vb_rank(hotSearchInfo));
        protoAdapter2.encodeWithTag(protoWriter, 6, vb_rank_value(hotSearchInfo));
        protoAdapter3.encodeWithTag(protoWriter, 7, rank(hotSearchInfo));
        protoAdapter.encodeWithTag(protoWriter, 8, group_id(hotSearchInfo));
        protoAdapter3.encodeWithTag(protoWriter, 9, label(hotSearchInfo));
        protoAdapter3.encodeWithTag(protoWriter, 10, pattern_type(hotSearchInfo));
    }
}
