package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufAdCoverTitleV2Adapter extends ProtoAdapter<AdCoverTitle> {

    public static final class ProtoBuilder {
        public String title;
        public String web_url;
    }

    public ProtobufAdCoverTitleV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AdCoverTitle.class);
    }

    public String title(AdCoverTitle adCoverTitle) {
        return adCoverTitle.title;
    }

    public String web_url(AdCoverTitle adCoverTitle) {
        return adCoverTitle.webUrl;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AdCoverTitle adCoverTitle) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, title(adCoverTitle)) + protoAdapter.encodedSizeWithTag(2, web_url(adCoverTitle));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AdCoverTitle decode(ProtoReader protoReader) {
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
                    protoBuilder.web_url = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AdCoverTitle adCoverTitle = new AdCoverTitle();
        String str = protoBuilder.title;
        if (str != null) {
            adCoverTitle.title = str;
        }
        String str2 = protoBuilder.web_url;
        if (str2 != null) {
            adCoverTitle.webUrl = str2;
        }
        return adCoverTitle;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AdCoverTitle adCoverTitle) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, title(adCoverTitle));
        protoAdapter.encodeWithTag(protoWriter, 2, web_url(adCoverTitle));
    }
}
