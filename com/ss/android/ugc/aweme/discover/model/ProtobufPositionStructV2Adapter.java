package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufPositionStructV2Adapter extends ProtoAdapter<Position> {

    public static final class ProtoBuilder {
        public Integer begin;
        public Integer end;
    }

    public ProtobufPositionStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Position.class);
    }

    public Integer begin(Position position) {
        return Integer.valueOf(position.begin);
    }

    public Integer end(Position position) {
        return Integer.valueOf(position.end);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Position position) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, begin(position)) + protoAdapter.encodedSizeWithTag(2, end(position));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Position decode(ProtoReader protoReader) {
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
                    protoBuilder.end = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.begin = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        Position position = new Position();
        Integer num = protoBuilder.begin;
        if (num != null) {
            position.begin = num.intValue();
        }
        Integer num2 = protoBuilder.end;
        if (num2 != null) {
            position.end = num2.intValue();
        }
        return position;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Position position) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, begin(position));
        protoAdapter.encodeWithTag(protoWriter, 2, end(position));
    }
}
