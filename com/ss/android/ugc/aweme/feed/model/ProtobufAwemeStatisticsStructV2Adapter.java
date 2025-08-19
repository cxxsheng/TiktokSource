package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufAwemeStatisticsStructV2Adapter extends ProtoAdapter<AwemeStatistics> {

    public static final class ProtoBuilder {
        public Long admire_count;
        public String aweme_id;
        public Long collect_count;
        public Long comment_count;
        public Long digg_count;
        public Long download_count;
        public String flame_amount_simple_str;
        public Long flame_send_count;
        public Long forward_count;
        public Integer lose_comment_count;
        public Integer lose_count;
        public Long mutual_friend_comment_count;
        public Long mutual_friend_digg_count;
        public Long play_count;
        public Long recommend_count;
        public Long share_count;
        public Long whatsapp_share_count;
    }

    public ProtobufAwemeStatisticsStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeStatistics.class);
    }

    public Long admire_count(AwemeStatistics awemeStatistics) {
        return awemeStatistics.admireCount;
    }

    public String aweme_id(AwemeStatistics awemeStatistics) {
        return awemeStatistics.awemeId;
    }

    public String flame_amount_simple_str(AwemeStatistics awemeStatistics) {
        return awemeStatistics.flameAmountSimpleStr;
    }

    public Long whatsapp_share_count(AwemeStatistics awemeStatistics) {
        return awemeStatistics.whatsappShareCount;
    }

    public Long collect_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.collectCount);
    }

    public Long comment_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.commentCount);
    }

    public Long digg_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.diggCount);
    }

    public Long download_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.downloadCount);
    }

    public Long flame_send_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.flameSendCount);
    }

    public Long forward_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.forwardCount);
    }

    public Integer lose_comment_count(AwemeStatistics awemeStatistics) {
        return Integer.valueOf(awemeStatistics.loseCommentCount);
    }

    public Integer lose_count(AwemeStatistics awemeStatistics) {
        return Integer.valueOf(awemeStatistics.loseCount);
    }

    public Long mutual_friend_comment_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.mutualFriendCommentCount);
    }

    public Long mutual_friend_digg_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.mutualFriendDiggCount);
    }

    public Long play_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.playCount);
    }

    public Long recommend_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.recommendCount);
    }

    public Long share_count(AwemeStatistics awemeStatistics) {
        return Long.valueOf(awemeStatistics.shareCount);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeStatistics awemeStatistics) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, aweme_id(awemeStatistics));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, comment_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(3, digg_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(4, download_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(5, play_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(6, share_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(7, forward_count(awemeStatistics));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(8, lose_count(awemeStatistics)) + protoAdapter3.encodedSizeWithTag(9, lose_comment_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(10, whatsapp_share_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(11, collect_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(12, admire_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(13, flame_send_count(awemeStatistics)) + protoAdapter.encodedSizeWithTag(14, flame_amount_simple_str(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(15, mutual_friend_digg_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(16, mutual_friend_comment_count(awemeStatistics)) + protoAdapter2.encodedSizeWithTag(17, recommend_count(awemeStatistics));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeStatistics decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.aweme_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.comment_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.digg_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.download_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.play_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.share_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.forward_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.lose_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.lose_comment_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.whatsapp_share_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.collect_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.admire_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.flame_send_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.flame_amount_simple_str = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.mutual_friend_digg_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.mutual_friend_comment_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.recommend_count = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeStatistics awemeStatistics = new AwemeStatistics();
                String str = protoBuilder.aweme_id;
                if (str != null) {
                    awemeStatistics.awemeId = str;
                }
                Long l = protoBuilder.comment_count;
                if (l != null) {
                    awemeStatistics.commentCount = l.longValue();
                }
                Long l2 = protoBuilder.digg_count;
                if (l2 != null) {
                    awemeStatistics.diggCount = l2.longValue();
                }
                Long l3 = protoBuilder.download_count;
                if (l3 != null) {
                    awemeStatistics.downloadCount = l3.longValue();
                }
                Long l4 = protoBuilder.play_count;
                if (l4 != null) {
                    awemeStatistics.playCount = l4.longValue();
                }
                Long l5 = protoBuilder.share_count;
                if (l5 != null) {
                    awemeStatistics.shareCount = l5.longValue();
                }
                Long l6 = protoBuilder.forward_count;
                if (l6 != null) {
                    awemeStatistics.forwardCount = l6.longValue();
                }
                Integer num = protoBuilder.lose_count;
                if (num != null) {
                    awemeStatistics.loseCount = num.intValue();
                }
                Integer num2 = protoBuilder.lose_comment_count;
                if (num2 != null) {
                    awemeStatistics.loseCommentCount = num2.intValue();
                }
                Long l7 = protoBuilder.whatsapp_share_count;
                if (l7 != null) {
                    awemeStatistics.whatsappShareCount = l7;
                }
                Long l8 = protoBuilder.collect_count;
                if (l8 != null) {
                    awemeStatistics.collectCount = l8.longValue();
                }
                Long l9 = protoBuilder.admire_count;
                if (l9 != null) {
                    awemeStatistics.admireCount = l9;
                }
                Long l10 = protoBuilder.flame_send_count;
                if (l10 != null) {
                    awemeStatistics.flameSendCount = l10.longValue();
                }
                String str2 = protoBuilder.flame_amount_simple_str;
                if (str2 != null) {
                    awemeStatistics.flameAmountSimpleStr = str2;
                }
                Long l11 = protoBuilder.mutual_friend_digg_count;
                if (l11 != null) {
                    awemeStatistics.mutualFriendDiggCount = l11.longValue();
                }
                Long l12 = protoBuilder.mutual_friend_comment_count;
                if (l12 != null) {
                    awemeStatistics.mutualFriendCommentCount = l12.longValue();
                }
                Long l13 = protoBuilder.recommend_count;
                if (l13 != null) {
                    awemeStatistics.recommendCount = l13.longValue();
                }
                return awemeStatistics;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeStatistics awemeStatistics) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, aweme_id(awemeStatistics));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 2, comment_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 3, digg_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 4, download_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 5, play_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 6, share_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 7, forward_count(awemeStatistics));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        protoAdapter3.encodeWithTag(protoWriter, 8, lose_count(awemeStatistics));
        protoAdapter3.encodeWithTag(protoWriter, 9, lose_comment_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 10, whatsapp_share_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 11, collect_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 12, admire_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 13, flame_send_count(awemeStatistics));
        protoAdapter.encodeWithTag(protoWriter, 14, flame_amount_simple_str(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 15, mutual_friend_digg_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 16, mutual_friend_comment_count(awemeStatistics));
        protoAdapter2.encodeWithTag(protoWriter, 17, recommend_count(awemeStatistics));
    }
}
