package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufLinkUserInfoStructV2Adapter extends ProtoAdapter<LinkUserInfoStruct> {

    public static final class ProtoBuilder {
        public Integer auth_status;
        public Integer auth_type;
    }

    public ProtobufLinkUserInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LinkUserInfoStruct.class);
    }

    public Integer auth_status(LinkUserInfoStruct linkUserInfoStruct) {
        return Integer.valueOf(linkUserInfoStruct.authStatus);
    }

    public Integer auth_type(LinkUserInfoStruct linkUserInfoStruct) {
        return Integer.valueOf(linkUserInfoStruct.authType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LinkUserInfoStruct linkUserInfoStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, auth_status(linkUserInfoStruct)) + protoAdapter.encodedSizeWithTag(2, auth_type(linkUserInfoStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LinkUserInfoStruct decode(ProtoReader protoReader) {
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
                    protoBuilder.auth_type = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.auth_status = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        LinkUserInfoStruct linkUserInfoStruct = new LinkUserInfoStruct();
        Integer num = protoBuilder.auth_status;
        if (num != null) {
            linkUserInfoStruct.authStatus = num.intValue();
        }
        Integer num2 = protoBuilder.auth_type;
        if (num2 != null) {
            linkUserInfoStruct.authType = num2.intValue();
        }
        return linkUserInfoStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LinkUserInfoStruct linkUserInfoStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, auth_status(linkUserInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, auth_type(linkUserInfoStruct));
    }
}
