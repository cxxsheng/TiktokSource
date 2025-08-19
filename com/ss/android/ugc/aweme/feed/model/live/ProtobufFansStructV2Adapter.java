package com.ss.android.ugc.aweme.feed.model.live;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufFansStructV2Adapter extends ProtoAdapter<FansStruct> {

    public static final class ProtoBuilder {
        public Integer fans_level;
        public String fans_name;
        public Boolean is_fan;
        public Boolean light_up;
    }

    public ProtobufFansStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, FansStruct.class);
    }

    public String fans_name(FansStruct fansStruct) {
        return fansStruct.fansName;
    }

    public Integer fans_level(FansStruct fansStruct) {
        return Integer.valueOf(fansStruct.fansLevel);
    }

    public Boolean is_fan(FansStruct fansStruct) {
        return Boolean.valueOf(fansStruct.isFan);
    }

    public Boolean light_up(FansStruct fansStruct) {
        return Boolean.valueOf(fansStruct.lightUp);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(FansStruct fansStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, fans_name(fansStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(2, fans_level(fansStruct));
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, is_fan(fansStruct)) + protoAdapter.encodedSizeWithTag(4, light_up(fansStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public FansStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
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
                            protoBuilder.light_up = ProtoAdapter.BOOL.decode(protoReader);
                        }
                    } else {
                        protoBuilder.is_fan = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    protoBuilder.fans_level = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.fans_name = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        FansStruct fansStruct = new FansStruct();
        String str = protoBuilder.fans_name;
        if (str != null) {
            fansStruct.fansName = str;
        }
        Integer num = protoBuilder.fans_level;
        if (num != null) {
            fansStruct.fansLevel = num.intValue();
        }
        Boolean bool = protoBuilder.is_fan;
        if (bool != null) {
            fansStruct.isFan = bool.booleanValue();
        }
        Boolean bool2 = protoBuilder.light_up;
        if (bool2 != null) {
            fansStruct.lightUp = bool2.booleanValue();
        }
        return fansStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, FansStruct fansStruct) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, fans_name(fansStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, fans_level(fansStruct));
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 3, is_fan(fansStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, light_up(fansStruct));
    }
}
