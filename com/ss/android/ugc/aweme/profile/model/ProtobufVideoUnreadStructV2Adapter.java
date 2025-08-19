package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufVideoUnreadStructV2Adapter extends ProtoAdapter<UnReadVideoInfo> {

    public static final class ProtoBuilder {
        public Long latest_unread_video_created_time;
        public Integer unread_count;
    }

    public ProtobufVideoUnreadStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, UnReadVideoInfo.class);
    }

    public Long latest_unread_video_created_time(UnReadVideoInfo unReadVideoInfo) {
        return Long.valueOf(unReadVideoInfo.latestUnreadVideoCreatedTime);
    }

    public Integer unread_count(UnReadVideoInfo unReadVideoInfo) {
        return Integer.valueOf(unReadVideoInfo.unReadCount);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(UnReadVideoInfo unReadVideoInfo) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, unread_count(unReadVideoInfo)) + ProtoAdapter.INT64.encodedSizeWithTag(2, latest_unread_video_created_time(unReadVideoInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public UnReadVideoInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    protoReader.skip();
                } else {
                    protoBuilder.latest_unread_video_created_time = ProtoAdapter.INT64.decode(protoReader);
                }
            } else {
                protoBuilder.unread_count = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        UnReadVideoInfo unReadVideoInfo = new UnReadVideoInfo();
        Integer num = protoBuilder.unread_count;
        if (num != null) {
            unReadVideoInfo.unReadCount = num.intValue();
        }
        Long l = protoBuilder.latest_unread_video_created_time;
        if (l != null) {
            unReadVideoInfo.latestUnreadVideoCreatedTime = l.longValue();
        }
        return unReadVideoInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, UnReadVideoInfo unReadVideoInfo) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, unread_count(unReadVideoInfo));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, latest_unread_video_created_time(unReadVideoInfo));
    }
}
