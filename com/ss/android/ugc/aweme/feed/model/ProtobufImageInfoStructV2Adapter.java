package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public final class ProtobufImageInfoStructV2Adapter extends ProtoAdapter<ImageInfo> {

    public static final class ProtoBuilder {
        public Integer height;
        public UrlModel label_large;
        public UrlModel label_thumb;
        public Integer width;
    }

    public ProtobufImageInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ImageInfo.class);
    }

    public UrlModel label_large(ImageInfo imageInfo) {
        return imageInfo.labelLarge;
    }

    public UrlModel label_thumb(ImageInfo imageInfo) {
        return imageInfo.labelThumb;
    }

    public Integer height(ImageInfo imageInfo) {
        return Integer.valueOf(imageInfo.height);
    }

    public Integer width(ImageInfo imageInfo) {
        return Integer.valueOf(imageInfo.width);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ImageInfo imageInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, height(imageInfo)) + protoAdapter.encodedSizeWithTag(2, width(imageInfo));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, label_large(imageInfo)) + protoAdapter2.encodedSizeWithTag(4, label_thumb(imageInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ImageInfo decode(ProtoReader protoReader) {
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
                            protoBuilder.label_thumb = UrlModel.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.label_large = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.width = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.height = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ImageInfo imageInfo = new ImageInfo();
        Integer num = protoBuilder.height;
        if (num != null) {
            imageInfo.height = num.intValue();
        }
        Integer num2 = protoBuilder.width;
        if (num2 != null) {
            imageInfo.width = num2.intValue();
        }
        UrlModel urlModel = protoBuilder.label_large;
        if (urlModel != null) {
            imageInfo.labelLarge = urlModel;
        }
        UrlModel urlModel2 = protoBuilder.label_thumb;
        if (urlModel2 != null) {
            imageInfo.labelThumb = urlModel2;
        }
        return imageInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ImageInfo imageInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, height(imageInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, width(imageInfo));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 3, label_large(imageInfo));
        protoAdapter2.encodeWithTag(protoWriter, 4, label_thumb(imageInfo));
    }
}
