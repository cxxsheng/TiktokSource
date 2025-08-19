package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufAnchorWikipediaStructV2Adapter extends ProtoAdapter<WikipediaInfo> {

    public static final class ProtoBuilder {
        public String keyword;
        public String lang;
        public String url;
    }

    public ProtobufAnchorWikipediaStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, WikipediaInfo.class);
    }

    public String keyword(WikipediaInfo wikipediaInfo) {
        return wikipediaInfo.keyword;
    }

    public String lang(WikipediaInfo wikipediaInfo) {
        return wikipediaInfo.lang;
    }

    public String url(WikipediaInfo wikipediaInfo) {
        return wikipediaInfo.url;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(WikipediaInfo wikipediaInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, keyword(wikipediaInfo)) + protoAdapter.encodedSizeWithTag(2, lang(wikipediaInfo)) + protoAdapter.encodedSizeWithTag(3, url(wikipediaInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public WikipediaInfo decode(ProtoReader protoReader) {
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
                        protoReader.skip();
                    } else {
                        protoBuilder.url = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.lang = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.keyword = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        WikipediaInfo wikipediaInfo = new WikipediaInfo();
        String str = protoBuilder.keyword;
        if (str != null) {
            wikipediaInfo.keyword = str;
        }
        String str2 = protoBuilder.lang;
        if (str2 != null) {
            wikipediaInfo.lang = str2;
        }
        String str3 = protoBuilder.url;
        if (str3 != null) {
            wikipediaInfo.url = str3;
        }
        return wikipediaInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, WikipediaInfo wikipediaInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, keyword(wikipediaInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, lang(wikipediaInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, url(wikipediaInfo));
    }
}
