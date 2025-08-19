package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes33.dex */
public final class ProtobufLiveHonorStructV2Adapter extends ProtoAdapter<HonorStruct> {

    public static final class ProtoBuilder {
        public UrlModel badge_thumb;
        public Integer honor_level;
        public Long honor_score;
    }

    public ProtobufLiveHonorStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HonorStruct.class);
    }

    public UrlModel badge_thumb(HonorStruct honorStruct) {
        return honorStruct.badgeThumb;
    }

    public Integer honor_level(HonorStruct honorStruct) {
        return Integer.valueOf(honorStruct.level);
    }

    public Long honor_score(HonorStruct honorStruct) {
        return Long.valueOf(honorStruct.score);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HonorStruct honorStruct) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, honor_level(honorStruct)) + ProtoAdapter.INT64.encodedSizeWithTag(2, honor_score(honorStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(3, badge_thumb(honorStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HonorStruct decode(ProtoReader protoReader) {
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
                        protoBuilder.badge_thumb = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.honor_score = ProtoAdapter.INT64.decode(protoReader);
                }
            } else {
                protoBuilder.honor_level = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        HonorStruct honorStruct = new HonorStruct();
        Integer num = protoBuilder.honor_level;
        if (num != null) {
            honorStruct.level = num.intValue();
        }
        Long l = protoBuilder.honor_score;
        if (l != null) {
            honorStruct.score = l.longValue();
        }
        UrlModel urlModel = protoBuilder.badge_thumb;
        if (urlModel != null) {
            honorStruct.badgeThumb = urlModel;
        }
        return honorStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HonorStruct honorStruct) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, honor_level(honorStruct));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, honor_score(honorStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, badge_thumb(honorStruct));
    }
}
