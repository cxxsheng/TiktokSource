package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes22.dex */
public final class ProtobufHotWordGuideInfoStructV2Adapter extends ProtoAdapter<HotWordGuideInfoStruct> {

    public static final class ProtoBuilder {
        public String content;
        public String title;
        public UrlModel url;
    }

    public ProtobufHotWordGuideInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotWordGuideInfoStruct.class);
    }

    public String content(HotWordGuideInfoStruct hotWordGuideInfoStruct) {
        return hotWordGuideInfoStruct.content;
    }

    public String title(HotWordGuideInfoStruct hotWordGuideInfoStruct) {
        return hotWordGuideInfoStruct.title;
    }

    public UrlModel url(HotWordGuideInfoStruct hotWordGuideInfoStruct) {
        return hotWordGuideInfoStruct.url;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotWordGuideInfoStruct hotWordGuideInfoStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, title(hotWordGuideInfoStruct)) + protoAdapter.encodedSizeWithTag(2, content(hotWordGuideInfoStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(3, url(hotWordGuideInfoStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotWordGuideInfoStruct decode(ProtoReader protoReader) {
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
                        protoBuilder.url = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.content = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        HotWordGuideInfoStruct hotWordGuideInfoStruct = new HotWordGuideInfoStruct();
        String str = protoBuilder.title;
        if (str != null) {
            hotWordGuideInfoStruct.title = str;
        }
        String str2 = protoBuilder.content;
        if (str2 != null) {
            hotWordGuideInfoStruct.content = str2;
        }
        UrlModel urlModel = protoBuilder.url;
        if (urlModel != null) {
            hotWordGuideInfoStruct.url = urlModel;
        }
        return hotWordGuideInfoStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotWordGuideInfoStruct hotWordGuideInfoStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, title(hotWordGuideInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, content(hotWordGuideInfoStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, url(hotWordGuideInfoStruct));
    }
}
