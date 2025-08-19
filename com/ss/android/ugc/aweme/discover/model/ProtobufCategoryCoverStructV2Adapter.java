package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes33.dex */
public final class ProtobufCategoryCoverStructV2Adapter extends ProtoAdapter<CategoryCoverStruct> {

    public static final class ProtoBuilder {
        public String aweme_id;
        public UrlModel cover;
        public UrlModel dynamic_cover;
    }

    public ProtobufCategoryCoverStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CategoryCoverStruct.class);
    }

    public String aweme_id(CategoryCoverStruct categoryCoverStruct) {
        return categoryCoverStruct.awemeId;
    }

    public UrlModel cover(CategoryCoverStruct categoryCoverStruct) {
        return categoryCoverStruct.cover;
    }

    public UrlModel dynamic_cover(CategoryCoverStruct categoryCoverStruct) {
        return categoryCoverStruct.dynamicCover;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CategoryCoverStruct categoryCoverStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, aweme_id(categoryCoverStruct));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, cover(categoryCoverStruct)) + protoAdapter.encodedSizeWithTag(3, dynamic_cover(categoryCoverStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CategoryCoverStruct decode(ProtoReader protoReader) {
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
                        protoBuilder.dynamic_cover = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.cover = UrlModel.ADAPTER.decode(protoReader);
                }
            } else {
                protoBuilder.aweme_id = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CategoryCoverStruct categoryCoverStruct = new CategoryCoverStruct();
        String str = protoBuilder.aweme_id;
        if (str != null) {
            categoryCoverStruct.awemeId = str;
        }
        UrlModel urlModel = protoBuilder.cover;
        if (urlModel != null) {
            categoryCoverStruct.cover = urlModel;
        }
        UrlModel urlModel2 = protoBuilder.dynamic_cover;
        if (urlModel2 != null) {
            categoryCoverStruct.dynamicCover = urlModel2;
        }
        return categoryCoverStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CategoryCoverStruct categoryCoverStruct) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aweme_id(categoryCoverStruct));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 2, cover(categoryCoverStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, dynamic_cover(categoryCoverStruct));
    }
}
