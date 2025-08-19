package com.ss.android.ugc.aweme.feed.model.live.tc;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufBonusCommerceV2Adapter extends ProtoAdapter<BonusCommerce> {

    public static final class ProtoBuilder {
        public Long id;
    }

    public ProtobufBonusCommerceV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, BonusCommerce.class);
    }

    public Long id(BonusCommerce bonusCommerce) {
        return Long.valueOf(bonusCommerce.id);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(BonusCommerce bonusCommerce) {
        return ProtoAdapter.INT64.encodedSizeWithTag(1, id(bonusCommerce));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public BonusCommerce decode(ProtoReader protoReader) {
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
                protoBuilder.id = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        BonusCommerce bonusCommerce = new BonusCommerce();
        Long l = protoBuilder.id;
        if (l != null) {
            bonusCommerce.id = l.longValue();
        }
        return bonusCommerce;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, BonusCommerce bonusCommerce) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, id(bonusCommerce));
    }
}
