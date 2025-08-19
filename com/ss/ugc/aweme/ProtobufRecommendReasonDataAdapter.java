package com.ss.ugc.aweme;

import X.C101X;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufRecommendReasonDataAdapter extends ProtoAdapter<RecommendReasonData> {
    public ProtobufRecommendReasonDataAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, RecommendReasonData.class);
    }

    public String follow_card_client_track_info(RecommendReasonData recommendReasonData) {
        return recommendReasonData.followCardClientTrackInfo;
    }

    public RecommendReasonInteractData interact_data(RecommendReasonData recommendReasonData) {
        return recommendReasonData.interactData;
    }

    public Boolean address_book_permission(RecommendReasonData recommendReasonData) {
        return Boolean.valueOf(recommendReasonData.addressBookPermission);
    }

    public Boolean gps_permission(RecommendReasonData recommendReasonData) {
        return Boolean.valueOf(recommendReasonData.gpsPermission);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(RecommendReasonData recommendReasonData) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        return protoAdapter.encodedSizeWithTag(1, address_book_permission(recommendReasonData)) + protoAdapter.encodedSizeWithTag(2, gps_permission(recommendReasonData)) + RecommendReasonInteractData.ADAPTER.encodedSizeWithTag(3, interact_data(recommendReasonData)) + ProtoAdapter.STRING.encodedSizeWithTag(4, follow_card_client_track_info(recommendReasonData));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public RecommendReasonData decode(ProtoReader protoReader) {
        C101X c101x = new C101X();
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
                            c101x.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        c101x.LIZJ = RecommendReasonInteractData.ADAPTER.decode(protoReader);
                    }
                } else {
                    c101x.LIZIZ = ProtoAdapter.BOOL.decode(protoReader);
                }
            } else {
                c101x.LIZ = ProtoAdapter.BOOL.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        RecommendReasonData recommendReasonData = new RecommendReasonData();
        Boolean bool = c101x.LIZ;
        if (bool != null) {
            recommendReasonData.addressBookPermission = bool.booleanValue();
        }
        Boolean bool2 = c101x.LIZIZ;
        if (bool2 != null) {
            recommendReasonData.gpsPermission = bool2.booleanValue();
        }
        RecommendReasonInteractData recommendReasonInteractData = c101x.LIZJ;
        if (recommendReasonInteractData != null) {
            recommendReasonData.interactData = recommendReasonInteractData;
        }
        String str = c101x.LIZLLL;
        if (str != null) {
            recommendReasonData.followCardClientTrackInfo = str;
        }
        return recommendReasonData;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, RecommendReasonData recommendReasonData) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 1, address_book_permission(recommendReasonData));
        protoAdapter.encodeWithTag(protoWriter, 2, gps_permission(recommendReasonData));
        RecommendReasonInteractData.ADAPTER.encodeWithTag(protoWriter, 3, interact_data(recommendReasonData));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, follow_card_client_track_info(recommendReasonData));
    }
}
