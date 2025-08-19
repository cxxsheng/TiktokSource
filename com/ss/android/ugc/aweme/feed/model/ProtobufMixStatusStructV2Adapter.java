package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufMixStatusStructV2Adapter extends ProtoAdapter<MixStatusStruct> {

    public static final class ProtoBuilder {
        public Integer is_collected;
        public Integer status;
    }

    public ProtobufMixStatusStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MixStatusStruct.class);
    }

    public Integer is_collected(MixStatusStruct mixStatusStruct) {
        return Integer.valueOf(mixStatusStruct.isCollected);
    }

    public Integer status(MixStatusStruct mixStatusStruct) {
        return Integer.valueOf(mixStatusStruct.status);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MixStatusStruct mixStatusStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, status(mixStatusStruct)) + protoAdapter.encodedSizeWithTag(2, is_collected(mixStatusStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MixStatusStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    protoReader.skip();
                } else {
                    protoBuilder.is_collected = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.status = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        MixStatusStruct mixStatusStruct = new MixStatusStruct();
        Integer num = protoBuilder.status;
        if (num != null) {
            mixStatusStruct.status = num.intValue();
        }
        Integer num2 = protoBuilder.is_collected;
        if (num2 != null) {
            mixStatusStruct.isCollected = num2.intValue();
        }
        return mixStatusStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MixStatusStruct mixStatusStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, status(mixStatusStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, is_collected(mixStatusStruct));
    }
}
