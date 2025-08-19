package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufVideoReplyStructV2Adapter extends ProtoAdapter<VideoReplyStruct> {

    public static final class ProtoBuilder {
        public Long alias_comment_id;
        public Long aweme_id;
        public Long comment_id;
        public Integer reply_aweme_version;
        public Integer reply_type;
        public Long reply_user_id;
    }

    public ProtobufVideoReplyStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VideoReplyStruct.class);
    }

    public Integer reply_type(VideoReplyStruct videoReplyStruct) {
        return videoReplyStruct.replyType;
    }

    public Long alias_comment_id(VideoReplyStruct videoReplyStruct) {
        return Long.valueOf(videoReplyStruct.aliasCommentId);
    }

    public Long aweme_id(VideoReplyStruct videoReplyStruct) {
        return Long.valueOf(videoReplyStruct.awemeId);
    }

    public Long comment_id(VideoReplyStruct videoReplyStruct) {
        return Long.valueOf(videoReplyStruct.commentId);
    }

    public Integer reply_aweme_version(VideoReplyStruct videoReplyStruct) {
        return Integer.valueOf(videoReplyStruct.replyAwemeVersion);
    }

    public Long reply_user_id(VideoReplyStruct videoReplyStruct) {
        return Long.valueOf(videoReplyStruct.replyUserId);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VideoReplyStruct videoReplyStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, aweme_id(videoReplyStruct)) + protoAdapter.encodedSizeWithTag(2, comment_id(videoReplyStruct)) + protoAdapter.encodedSizeWithTag(3, alias_comment_id(videoReplyStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, reply_type(videoReplyStruct)) + protoAdapter.encodedSizeWithTag(5, reply_user_id(videoReplyStruct)) + protoAdapter2.encodedSizeWithTag(6, reply_aweme_version(videoReplyStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VideoReplyStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.aweme_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.comment_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.alias_comment_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.reply_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.reply_user_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.reply_aweme_version = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                VideoReplyStruct videoReplyStruct = new VideoReplyStruct();
                Long l = protoBuilder.aweme_id;
                if (l != null) {
                    videoReplyStruct.awemeId = l.longValue();
                }
                Long l2 = protoBuilder.comment_id;
                if (l2 != null) {
                    videoReplyStruct.commentId = l2.longValue();
                }
                Long l3 = protoBuilder.alias_comment_id;
                if (l3 != null) {
                    videoReplyStruct.aliasCommentId = l3.longValue();
                }
                Integer num = protoBuilder.reply_type;
                if (num != null) {
                    videoReplyStruct.replyType = num;
                }
                Long l4 = protoBuilder.reply_user_id;
                if (l4 != null) {
                    videoReplyStruct.replyUserId = l4.longValue();
                }
                Integer num2 = protoBuilder.reply_aweme_version;
                if (num2 != null) {
                    videoReplyStruct.replyAwemeVersion = num2.intValue();
                }
                return videoReplyStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VideoReplyStruct videoReplyStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, aweme_id(videoReplyStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, comment_id(videoReplyStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, alias_comment_id(videoReplyStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 4, reply_type(videoReplyStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, reply_user_id(videoReplyStruct));
        protoAdapter2.encodeWithTag(protoWriter, 6, reply_aweme_version(videoReplyStruct));
    }
}
