package com.ss.ugc.aweme;

import X.C399640Fex;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufPreAggregationStructV2Adapter extends ProtoAdapter<PreAggregationStruct> {
    public ProtobufPreAggregationStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PreAggregationStruct.class);
    }

    public String pre_aggregation_resource_id(PreAggregationStruct preAggregationStruct) {
        return preAggregationStruct.preAggregationResourceId;
    }

    public Integer pre_aggregation_count(PreAggregationStruct preAggregationStruct) {
        return Integer.valueOf(preAggregationStruct.preAggregationCount);
    }

    public Integer pre_aggregation_type(PreAggregationStruct preAggregationStruct) {
        return Integer.valueOf(preAggregationStruct.preAggregationType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PreAggregationStruct preAggregationStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, pre_aggregation_type(preAggregationStruct)) + protoAdapter.encodedSizeWithTag(2, pre_aggregation_count(preAggregationStruct)) + ProtoAdapter.STRING.encodedSizeWithTag(3, pre_aggregation_resource_id(preAggregationStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PreAggregationStruct decode(ProtoReader protoReader) {
        C399640Fex c399640Fex = new C399640Fex();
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
                        c399640Fex.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c399640Fex.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c399640Fex.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PreAggregationStruct preAggregationStruct = new PreAggregationStruct();
        Integer num = c399640Fex.LIZ;
        if (num != null) {
            preAggregationStruct.preAggregationType = num.intValue();
        }
        Integer num2 = c399640Fex.LIZIZ;
        if (num2 != null) {
            preAggregationStruct.preAggregationCount = num2.intValue();
        }
        String str = c399640Fex.LIZJ;
        if (str != null) {
            preAggregationStruct.preAggregationResourceId = str;
        }
        return preAggregationStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PreAggregationStruct preAggregationStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, pre_aggregation_type(preAggregationStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, pre_aggregation_count(preAggregationStruct));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pre_aggregation_resource_id(preAggregationStruct));
    }
}
