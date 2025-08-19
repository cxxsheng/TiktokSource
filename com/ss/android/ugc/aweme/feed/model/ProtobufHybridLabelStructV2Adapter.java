package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public final class ProtobufHybridLabelStructV2Adapter extends ProtoAdapter<AwemeHybridLabelModel> {

    public static final class ProtoBuilder {
        public String background_color;
        public UrlModel image;
        public String ref_url;
        public String text;
        public String text_color;
    }

    public ProtobufHybridLabelStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeHybridLabelModel.class);
    }

    public String background_color(AwemeHybridLabelModel awemeHybridLabelModel) {
        return awemeHybridLabelModel.backgroundColor;
    }

    public UrlModel image(AwemeHybridLabelModel awemeHybridLabelModel) {
        return awemeHybridLabelModel.imageUrl;
    }

    public String ref_url(AwemeHybridLabelModel awemeHybridLabelModel) {
        return awemeHybridLabelModel.refUrl;
    }

    public String text(AwemeHybridLabelModel awemeHybridLabelModel) {
        return awemeHybridLabelModel.text;
    }

    public String text_color(AwemeHybridLabelModel awemeHybridLabelModel) {
        return awemeHybridLabelModel.textColor;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeHybridLabelModel awemeHybridLabelModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, background_color(awemeHybridLabelModel)) + protoAdapter.encodedSizeWithTag(2, text(awemeHybridLabelModel)) + protoAdapter.encodedSizeWithTag(3, text_color(awemeHybridLabelModel)) + UrlModel.ADAPTER.encodedSizeWithTag(4, image(awemeHybridLabelModel)) + protoAdapter.encodedSizeWithTag(5, ref_url(awemeHybridLabelModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeHybridLabelModel decode(ProtoReader protoReader) {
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
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.ref_url = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.image = UrlModel.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.text_color = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.text = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.background_color = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AwemeHybridLabelModel awemeHybridLabelModel = new AwemeHybridLabelModel();
        String str = protoBuilder.background_color;
        if (str != null) {
            awemeHybridLabelModel.backgroundColor = str;
        }
        String str2 = protoBuilder.text;
        if (str2 != null) {
            awemeHybridLabelModel.text = str2;
        }
        String str3 = protoBuilder.text_color;
        if (str3 != null) {
            awemeHybridLabelModel.textColor = str3;
        }
        UrlModel urlModel = protoBuilder.image;
        if (urlModel != null) {
            awemeHybridLabelModel.imageUrl = urlModel;
        }
        String str4 = protoBuilder.ref_url;
        if (str4 != null) {
            awemeHybridLabelModel.refUrl = str4;
        }
        return awemeHybridLabelModel;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeHybridLabelModel awemeHybridLabelModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, background_color(awemeHybridLabelModel));
        protoAdapter.encodeWithTag(protoWriter, 2, text(awemeHybridLabelModel));
        protoAdapter.encodeWithTag(protoWriter, 3, text_color(awemeHybridLabelModel));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, image(awemeHybridLabelModel));
        protoAdapter.encodeWithTag(protoWriter, 5, ref_url(awemeHybridLabelModel));
    }
}
