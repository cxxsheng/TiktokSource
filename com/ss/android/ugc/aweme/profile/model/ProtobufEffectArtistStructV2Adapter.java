package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufEffectArtistStructV2Adapter extends ProtoAdapter<EffectArtistDetail> {

    public static final class ProtoBuilder {
        public Integer total;
    }

    public ProtobufEffectArtistStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, EffectArtistDetail.class);
    }

    public Integer total(EffectArtistDetail effectArtistDetail) {
        return Integer.valueOf(effectArtistDetail.total);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(EffectArtistDetail effectArtistDetail) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, total(effectArtistDetail));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public EffectArtistDetail decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                protoReader.skip();
            } else {
                protoBuilder.total = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        EffectArtistDetail effectArtistDetail = new EffectArtistDetail();
        Integer num = protoBuilder.total;
        if (num != null) {
            effectArtistDetail.total = num.intValue();
        }
        return effectArtistDetail;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, EffectArtistDetail effectArtistDetail) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, total(effectArtistDetail));
    }
}
