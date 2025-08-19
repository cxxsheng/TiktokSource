package com.ss.android.ugc.aweme.feed.model.live;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes51.dex */
public final class ProtobufStreamUrlStructV2Adapter extends ProtoAdapter<StreamUrlStruct> {

    public static final class ProtoBuilder {
        public String extra;
        public String id;
        public Integer provider;
        public String rtmp_pull_url;
        public String rtmp_push_url;
        public Long sid;
    }

    public ProtobufStreamUrlStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, StreamUrlStruct.class);
    }

    public String extra(StreamUrlStruct streamUrlStruct) {
        return streamUrlStruct.extra;
    }

    public String id(StreamUrlStruct streamUrlStruct) {
        return streamUrlStruct.id;
    }

    public String rtmp_pull_url(StreamUrlStruct streamUrlStruct) {
        return streamUrlStruct.rtmp_pull_url;
    }

    public String rtmp_push_url(StreamUrlStruct streamUrlStruct) {
        return streamUrlStruct.rtmp_push_url;
    }

    public Integer provider(StreamUrlStruct streamUrlStruct) {
        return Integer.valueOf(streamUrlStruct.provider);
    }

    public Long sid(StreamUrlStruct streamUrlStruct) {
        return Long.valueOf(streamUrlStruct.sid);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(StreamUrlStruct streamUrlStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, sid(streamUrlStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, rtmp_pull_url(streamUrlStruct)) + protoAdapter.encodedSizeWithTag(3, rtmp_push_url(streamUrlStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(4, provider(streamUrlStruct)) + protoAdapter.encodedSizeWithTag(5, extra(streamUrlStruct)) + protoAdapter.encodedSizeWithTag(6, id(streamUrlStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public StreamUrlStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.sid = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.rtmp_pull_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.rtmp_push_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.provider = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                StreamUrlStruct streamUrlStruct = new StreamUrlStruct();
                Long l = protoBuilder.sid;
                if (l != null) {
                    streamUrlStruct.sid = l.longValue();
                }
                String str = protoBuilder.rtmp_pull_url;
                if (str != null) {
                    streamUrlStruct.rtmp_pull_url = str;
                }
                String str2 = protoBuilder.rtmp_push_url;
                if (str2 != null) {
                    streamUrlStruct.rtmp_push_url = str2;
                }
                Integer num = protoBuilder.provider;
                if (num != null) {
                    streamUrlStruct.provider = num.intValue();
                }
                String str3 = protoBuilder.extra;
                if (str3 != null) {
                    streamUrlStruct.extra = str3;
                }
                String str4 = protoBuilder.id;
                if (str4 != null) {
                    streamUrlStruct.id = str4;
                }
                return streamUrlStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, StreamUrlStruct streamUrlStruct) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, sid(streamUrlStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, rtmp_pull_url(streamUrlStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, rtmp_push_url(streamUrlStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, provider(streamUrlStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, extra(streamUrlStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, id(streamUrlStruct));
    }
}
