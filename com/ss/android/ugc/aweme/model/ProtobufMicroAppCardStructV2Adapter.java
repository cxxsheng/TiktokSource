package com.ss.android.ugc.aweme.model;

import X.C1919180zvt;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufMicroAppCardStructV2Adapter extends ProtoAdapter<MiniAppCard> {
    public ProtobufMicroAppCardStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MiniAppCard.class);
    }

    public String image_url(MiniAppCard miniAppCard) {
        return miniAppCard.imageUrl;
    }

    public String text(MiniAppCard miniAppCard) {
        return miniAppCard.text;
    }

    public Integer wait_time(MiniAppCard miniAppCard) {
        return Integer.valueOf(miniAppCard.waitTime);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MiniAppCard miniAppCard) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, image_url(miniAppCard)) + protoAdapter.encodedSizeWithTag(2, text(miniAppCard)) + ProtoAdapter.INT32.encodedSizeWithTag(3, wait_time(miniAppCard));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MiniAppCard decode(ProtoReader protoReader) {
        C1919180zvt c1919180zvt = new C1919180zvt();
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
                        c1919180zvt.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    c1919180zvt.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1919180zvt.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        MiniAppCard miniAppCard = new MiniAppCard();
        String str = c1919180zvt.LIZ;
        if (str != null) {
            miniAppCard.imageUrl = str;
        }
        String str2 = c1919180zvt.LIZIZ;
        if (str2 != null) {
            miniAppCard.text = str2;
        }
        Integer num = c1919180zvt.LIZJ;
        if (num != null) {
            miniAppCard.waitTime = num.intValue();
        }
        return miniAppCard;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MiniAppCard miniAppCard) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, image_url(miniAppCard));
        protoAdapter.encodeWithTag(protoWriter, 2, text(miniAppCard));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, wait_time(miniAppCard));
    }
}
