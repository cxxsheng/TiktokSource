package com.ss.android.ugc.aweme.poi.model;

import X.C1918610zuy;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufPoiTagRateGradeStructV2Adapter extends ProtoAdapter<PoiTagRateGradeStruct> {
    public ProtobufPoiTagRateGradeStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PoiTagRateGradeStruct.class);
    }

    public Integer type(PoiTagRateGradeStruct poiTagRateGradeStruct) {
        return Integer.valueOf(poiTagRateGradeStruct.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PoiTagRateGradeStruct poiTagRateGradeStruct) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, type(poiTagRateGradeStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PoiTagRateGradeStruct decode(ProtoReader protoReader) {
        C1918610zuy c1918610zuy = new C1918610zuy();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                protoReader.skip();
            } else {
                c1918610zuy.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PoiTagRateGradeStruct poiTagRateGradeStruct = new PoiTagRateGradeStruct();
        Integer num = c1918610zuy.LIZ;
        if (num != null) {
            poiTagRateGradeStruct.type = num.intValue();
        }
        return poiTagRateGradeStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PoiTagRateGradeStruct poiTagRateGradeStruct) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, type(poiTagRateGradeStruct));
    }
}
