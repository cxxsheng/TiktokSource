package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufRelationRecommendStructV2Adapter extends ProtoAdapter<AwemeRelationRecommendModel> {

    public static final class ProtoBuilder {
        public Long recommend_type;
        public String relation_text_key;
    }

    public ProtobufRelationRecommendStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeRelationRecommendModel.class);
    }

    public String relation_text_key(AwemeRelationRecommendModel awemeRelationRecommendModel) {
        return awemeRelationRecommendModel.relationTextKey;
    }

    public Long recommend_type(AwemeRelationRecommendModel awemeRelationRecommendModel) {
        return Long.valueOf(awemeRelationRecommendModel.recommendType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeRelationRecommendModel awemeRelationRecommendModel) {
        return ProtoAdapter.INT64.encodedSizeWithTag(1, recommend_type(awemeRelationRecommendModel)) + ProtoAdapter.STRING.encodedSizeWithTag(2, relation_text_key(awemeRelationRecommendModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeRelationRecommendModel decode(ProtoReader protoReader) {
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
                    protoBuilder.relation_text_key = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.recommend_type = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AwemeRelationRecommendModel awemeRelationRecommendModel = new AwemeRelationRecommendModel();
        Long l = protoBuilder.recommend_type;
        if (l != null) {
            awemeRelationRecommendModel.recommendType = l.longValue();
        }
        String str = protoBuilder.relation_text_key;
        if (str != null) {
            awemeRelationRecommendModel.relationTextKey = str;
        }
        return awemeRelationRecommendModel;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeRelationRecommendModel awemeRelationRecommendModel) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, recommend_type(awemeRelationRecommendModel));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, relation_text_key(awemeRelationRecommendModel));
    }
}
