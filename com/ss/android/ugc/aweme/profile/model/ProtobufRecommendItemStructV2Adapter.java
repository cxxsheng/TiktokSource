package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public final class ProtobufRecommendItemStructV2Adapter extends ProtoAdapter<RecommendAwemeItem> {

    public static final class ProtoBuilder {
        public String aweme_id;
        public UrlModel cover;
        public UrlModel dynamic_cover;
        public Long media_type;
    }

    public ProtobufRecommendItemStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, RecommendAwemeItem.class);
    }

    public String aweme_id(RecommendAwemeItem recommendAwemeItem) {
        return recommendAwemeItem.aid;
    }

    public UrlModel cover(RecommendAwemeItem recommendAwemeItem) {
        return recommendAwemeItem.cover;
    }

    public UrlModel dynamic_cover(RecommendAwemeItem recommendAwemeItem) {
        return recommendAwemeItem.dynamicCover;
    }

    public Long media_type(RecommendAwemeItem recommendAwemeItem) {
        return recommendAwemeItem.mediaType;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(RecommendAwemeItem recommendAwemeItem) {
        int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, aweme_id(recommendAwemeItem));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, cover(recommendAwemeItem)) + protoAdapter.encodedSizeWithTag(3, dynamic_cover(recommendAwemeItem)) + ProtoAdapter.INT64.encodedSizeWithTag(4, media_type(recommendAwemeItem));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public RecommendAwemeItem decode(ProtoReader protoReader) {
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
                            protoBuilder.media_type = ProtoAdapter.INT64.decode(protoReader);
                        }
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
        RecommendAwemeItem recommendAwemeItem = new RecommendAwemeItem();
        String str = protoBuilder.aweme_id;
        if (str != null) {
            recommendAwemeItem.aid = str;
        }
        UrlModel urlModel = protoBuilder.cover;
        if (urlModel != null) {
            recommendAwemeItem.cover = urlModel;
        }
        UrlModel urlModel2 = protoBuilder.dynamic_cover;
        if (urlModel2 != null) {
            recommendAwemeItem.dynamicCover = urlModel2;
        }
        Long l = protoBuilder.media_type;
        if (l != null) {
            recommendAwemeItem.mediaType = l;
        }
        return recommendAwemeItem;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, RecommendAwemeItem recommendAwemeItem) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aweme_id(recommendAwemeItem));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 2, cover(recommendAwemeItem));
        protoAdapter.encodeWithTag(protoWriter, 3, dynamic_cover(recommendAwemeItem));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, media_type(recommendAwemeItem));
    }
}
