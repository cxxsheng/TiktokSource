package com.ss.android.ugc.aweme.poi.model;

import X.C1918620zuz;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufPoiAwemeTagRateInfoStructV2Adapter extends ProtoAdapter<PoiAwemeTagRateStruct> {
    public ProtobufPoiAwemeTagRateInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PoiAwemeTagRateStruct.class);
    }

    public PoiTagRateGradeStruct rate_grade(PoiAwemeTagRateStruct poiAwemeTagRateStruct) {
        return poiAwemeTagRateStruct.rateGrade;
    }

    public String rate_id(PoiAwemeTagRateStruct poiAwemeTagRateStruct) {
        return poiAwemeTagRateStruct.rateId;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PoiAwemeTagRateStruct poiAwemeTagRateStruct) {
        return ProtoAdapter.STRING.encodedSizeWithTag(1, rate_id(poiAwemeTagRateStruct)) + PoiTagRateGradeStruct.ADAPTER.encodedSizeWithTag(3, rate_grade(poiAwemeTagRateStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PoiAwemeTagRateStruct decode(ProtoReader protoReader) {
        C1918620zuz c1918620zuz = new C1918620zuz();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 3) {
                    protoReader.skip();
                } else {
                    c1918620zuz.LIZIZ = PoiTagRateGradeStruct.ADAPTER.decode(protoReader);
                }
            } else {
                c1918620zuz.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PoiAwemeTagRateStruct poiAwemeTagRateStruct = new PoiAwemeTagRateStruct();
        String str = c1918620zuz.LIZ;
        if (str != null) {
            poiAwemeTagRateStruct.rateId = str;
        }
        PoiTagRateGradeStruct poiTagRateGradeStruct = c1918620zuz.LIZIZ;
        if (poiTagRateGradeStruct != null) {
            poiAwemeTagRateStruct.rateGrade = poiTagRateGradeStruct;
        }
        return poiAwemeTagRateStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PoiAwemeTagRateStruct poiAwemeTagRateStruct) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rate_id(poiAwemeTagRateStruct));
        PoiTagRateGradeStruct.ADAPTER.encodeWithTag(protoWriter, 3, rate_grade(poiAwemeTagRateStruct));
    }
}
