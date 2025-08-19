package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes40.dex */
public final class ProtobufVideoTextStructV2Adapter extends ProtoAdapter<AwemeTextLabelModel> {

    public static final class ProtoBuilder {
        public String color;
        public String color_text;
        public String text;
        public Integer type;
    }

    public ProtobufVideoTextStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeTextLabelModel.class);
    }

    public String color(AwemeTextLabelModel awemeTextLabelModel) {
        return awemeTextLabelModel.bgColor;
    }

    public String color_text(AwemeTextLabelModel awemeTextLabelModel) {
        return awemeTextLabelModel.textColor;
    }

    public String text(AwemeTextLabelModel awemeTextLabelModel) {
        return awemeTextLabelModel.labelName;
    }

    public Integer type(AwemeTextLabelModel awemeTextLabelModel) {
        return Integer.valueOf(awemeTextLabelModel.labelType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeTextLabelModel awemeTextLabelModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, text(awemeTextLabelModel)) + protoAdapter.encodedSizeWithTag(2, color(awemeTextLabelModel)) + protoAdapter.encodedSizeWithTag(3, color_text(awemeTextLabelModel)) + ProtoAdapter.INT32.encodedSizeWithTag(4, type(awemeTextLabelModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeTextLabelModel decode(ProtoReader protoReader) {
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
                            protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                        }
                    } else {
                        protoBuilder.color_text = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.color = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.text = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AwemeTextLabelModel awemeTextLabelModel = new AwemeTextLabelModel();
        String str = protoBuilder.text;
        if (str != null) {
            awemeTextLabelModel.labelName = str;
        }
        String str2 = protoBuilder.color;
        if (str2 != null) {
            awemeTextLabelModel.bgColor = str2;
        }
        String str3 = protoBuilder.color_text;
        if (str3 != null) {
            awemeTextLabelModel.textColor = str3;
        }
        Integer num = protoBuilder.type;
        if (num != null) {
            awemeTextLabelModel.labelType = num.intValue();
        }
        return awemeTextLabelModel;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeTextLabelModel awemeTextLabelModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, text(awemeTextLabelModel));
        protoAdapter.encodeWithTag(protoWriter, 2, color(awemeTextLabelModel));
        protoAdapter.encodeWithTag(protoWriter, 3, color_text(awemeTextLabelModel));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, type(awemeTextLabelModel));
    }
}
