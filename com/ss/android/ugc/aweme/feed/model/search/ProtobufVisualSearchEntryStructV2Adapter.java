package com.ss.android.ugc.aweme.feed.model.search;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes22.dex */
public final class ProtobufVisualSearchEntryStructV2Adapter extends ProtoAdapter<VisionSearch> {

    public static final class ProtoBuilder {
        public UrlModel icon_url;
        public String sub_title;
        public String text_color;
        public String title;
    }

    public ProtobufVisualSearchEntryStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VisionSearch.class);
    }

    public UrlModel icon_url(VisionSearch visionSearch) {
        return visionSearch.iconUrl;
    }

    public String sub_title(VisionSearch visionSearch) {
        return visionSearch.subTitle;
    }

    public String text_color(VisionSearch visionSearch) {
        return visionSearch.textColor;
    }

    public String title(VisionSearch visionSearch) {
        return visionSearch.title;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VisionSearch visionSearch) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, title(visionSearch)) + protoAdapter.encodedSizeWithTag(2, sub_title(visionSearch)) + protoAdapter.encodedSizeWithTag(3, text_color(visionSearch)) + UrlModel.ADAPTER.encodedSizeWithTag(4, icon_url(visionSearch));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VisionSearch decode(ProtoReader protoReader) {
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
                            protoBuilder.icon_url = UrlModel.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.text_color = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.sub_title = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        VisionSearch visionSearch = new VisionSearch();
        String str = protoBuilder.title;
        if (str != null) {
            visionSearch.title = str;
        }
        String str2 = protoBuilder.sub_title;
        if (str2 != null) {
            visionSearch.subTitle = str2;
        }
        String str3 = protoBuilder.text_color;
        if (str3 != null) {
            visionSearch.textColor = str3;
        }
        UrlModel urlModel = protoBuilder.icon_url;
        if (urlModel != null) {
            visionSearch.iconUrl = urlModel;
        }
        return visionSearch;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VisionSearch visionSearch) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, title(visionSearch));
        protoAdapter.encodeWithTag(protoWriter, 2, sub_title(visionSearch));
        protoAdapter.encodeWithTag(protoWriter, 3, text_color(visionSearch));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, icon_url(visionSearch));
    }
}
