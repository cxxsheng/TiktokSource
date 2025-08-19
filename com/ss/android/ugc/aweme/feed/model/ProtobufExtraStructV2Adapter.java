package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.util.List;

/* loaded from: classes33.dex */
public final class ProtobufExtraStructV2Adapter extends ProtoAdapter<Extra> {

    public static final class ProtoBuilder {
        public List<String> fatal_item_ids = Internal.newMutableList();
        public String logid;
        public Long now;
        public String search_request_id;
    }

    public ProtobufExtraStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Extra.class);
    }

    public List<String> fatal_item_ids(Extra extra) {
        return extra.fatalItemIds;
    }

    public String logid(Extra extra) {
        return extra.logId;
    }

    public String search_request_id(Extra extra) {
        return extra.searchRequestId;
    }

    public Long now(Extra extra) {
        return Long.valueOf(extra.now);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Extra extra) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, now(extra));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, logid(extra)) + protoAdapter.asRepeated().encodedSizeWithTag(3, fatal_item_ids(extra)) + protoAdapter.encodedSizeWithTag(4, search_request_id(extra));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Extra decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            protoReader.skip();
                        } else {
                            protoBuilder.search_request_id = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.fatal_item_ids.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoBuilder.logid = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.now = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        Extra extra = new Extra();
        Long l = protoBuilder.now;
        if (l != null) {
            extra.now = l.longValue();
        }
        String str = protoBuilder.logid;
        if (str != null) {
            extra.logId = str;
        }
        List<String> list = protoBuilder.fatal_item_ids;
        if (list != null) {
            extra.fatalItemIds = list;
        }
        String str2 = protoBuilder.search_request_id;
        if (str2 != null) {
            extra.searchRequestId = str2;
        }
        return extra;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Extra extra) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, now(extra));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, logid(extra));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, fatal_item_ids(extra));
        protoAdapter.encodeWithTag(protoWriter, 4, search_request_id(extra));
    }
}
