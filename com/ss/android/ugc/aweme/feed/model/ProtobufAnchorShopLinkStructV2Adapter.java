package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufAnchorShopLinkStructV2Adapter extends ProtoAdapter<AnchorShopLinkStruct> {

    public static final class ProtoBuilder {
        public String keyword;
        public String url;
    }

    public ProtobufAnchorShopLinkStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AnchorShopLinkStruct.class);
    }

    public String keyword(AnchorShopLinkStruct anchorShopLinkStruct) {
        return anchorShopLinkStruct.keyword;
    }

    public String url(AnchorShopLinkStruct anchorShopLinkStruct) {
        return anchorShopLinkStruct.url;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AnchorShopLinkStruct anchorShopLinkStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, keyword(anchorShopLinkStruct)) + protoAdapter.encodedSizeWithTag(2, url(anchorShopLinkStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AnchorShopLinkStruct decode(ProtoReader protoReader) {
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
                    protoBuilder.url = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.keyword = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AnchorShopLinkStruct anchorShopLinkStruct = new AnchorShopLinkStruct();
        String str = protoBuilder.keyword;
        if (str != null) {
            anchorShopLinkStruct.keyword = str;
        }
        String str2 = protoBuilder.url;
        if (str2 != null) {
            anchorShopLinkStruct.url = str2;
        }
        return anchorShopLinkStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AnchorShopLinkStruct anchorShopLinkStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, keyword(anchorShopLinkStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, url(anchorShopLinkStruct));
    }
}
