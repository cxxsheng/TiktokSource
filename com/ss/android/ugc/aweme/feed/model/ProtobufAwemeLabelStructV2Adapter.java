package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public final class ProtobufAwemeLabelStructV2Adapter extends ProtoAdapter<AwemeLabelModel> {

    public static final class ProtoBuilder {
        public Integer label_type;
        public UrlModel label_url;
    }

    public ProtobufAwemeLabelStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeLabelModel.class);
    }

    public UrlModel label_url(AwemeLabelModel awemeLabelModel) {
        return awemeLabelModel.urlModels;
    }

    public Integer label_type(AwemeLabelModel awemeLabelModel) {
        return Integer.valueOf(awemeLabelModel.labelType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeLabelModel awemeLabelModel) {
        return UrlModel.ADAPTER.encodedSizeWithTag(1, label_url(awemeLabelModel)) + ProtoAdapter.INT32.encodedSizeWithTag(2, label_type(awemeLabelModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeLabelModel decode(ProtoReader protoReader) {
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
                    protoBuilder.label_type = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.label_url = UrlModel.ADAPTER.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AwemeLabelModel awemeLabelModel = new AwemeLabelModel();
        UrlModel urlModel = protoBuilder.label_url;
        if (urlModel != null) {
            awemeLabelModel.urlModels = urlModel;
        }
        Integer num = protoBuilder.label_type;
        if (num != null) {
            awemeLabelModel.labelType = num.intValue();
        }
        return awemeLabelModel;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeLabelModel awemeLabelModel) {
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, label_url(awemeLabelModel));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, label_type(awemeLabelModel));
    }
}
