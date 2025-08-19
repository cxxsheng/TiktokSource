package com.ss.android.ugc.aweme.commerce.model;

import X.C399630Few;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufAwemePromotionOtherStructV2Adapter extends ProtoAdapter<PromotionOtherInfo> {
    public ProtobufAwemePromotionOtherStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PromotionOtherInfo.class);
    }

    public String recall_reason(PromotionOtherInfo promotionOtherInfo) {
        return promotionOtherInfo.recallReason;
    }

    public Integer card_predict_duration(PromotionOtherInfo promotionOtherInfo) {
        return Integer.valueOf(promotionOtherInfo.cardPredictDuration);
    }

    public Boolean order_share_recommend(PromotionOtherInfo promotionOtherInfo) {
        return Boolean.valueOf(promotionOtherInfo.isOrderShareRecommend);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PromotionOtherInfo promotionOtherInfo) {
        return ProtoAdapter.STRING.encodedSizeWithTag(1, recall_reason(promotionOtherInfo)) + ProtoAdapter.INT32.encodedSizeWithTag(2, card_predict_duration(promotionOtherInfo)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, order_share_recommend(promotionOtherInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PromotionOtherInfo decode(ProtoReader protoReader) {
        C399630Few c399630Few = new C399630Few();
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
                        c399630Few.LIZJ = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    c399630Few.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c399630Few.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PromotionOtherInfo promotionOtherInfo = new PromotionOtherInfo();
        String str = c399630Few.LIZ;
        if (str != null) {
            promotionOtherInfo.recallReason = str;
        }
        Integer num = c399630Few.LIZIZ;
        if (num != null) {
            promotionOtherInfo.cardPredictDuration = num.intValue();
        }
        Boolean bool = c399630Few.LIZJ;
        if (bool != null) {
            promotionOtherInfo.isOrderShareRecommend = bool.booleanValue();
        }
        return promotionOtherInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PromotionOtherInfo promotionOtherInfo) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, recall_reason(promotionOtherInfo));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, card_predict_duration(promotionOtherInfo));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, order_share_recommend(promotionOtherInfo));
    }
}
