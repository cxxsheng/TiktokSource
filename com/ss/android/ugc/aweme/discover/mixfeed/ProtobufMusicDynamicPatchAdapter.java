package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C1333200kgl;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes22.dex */
public final class ProtobufMusicDynamicPatchAdapter extends ProtoAdapter<DynamicPatch> {
    public ProtobufMusicDynamicPatchAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, DynamicPatch.class);
    }

    public String raw_data(DynamicPatch dynamicPatch) {
        return dynamicPatch.rawData;
    }

    public String schema(DynamicPatch dynamicPatch) {
        return dynamicPatch.schema;
    }

    public Integer height(DynamicPatch dynamicPatch) {
        return Integer.valueOf(dynamicPatch.height);
    }

    public Integer origin_type(DynamicPatch dynamicPatch) {
        return Integer.valueOf(dynamicPatch.originType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(DynamicPatch dynamicPatch) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, height(dynamicPatch)) + protoAdapter.encodedSizeWithTag(2, origin_type(dynamicPatch));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, raw_data(dynamicPatch)) + protoAdapter2.encodedSizeWithTag(4, schema(dynamicPatch));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public DynamicPatch decode(ProtoReader protoReader) {
        C1333200kgl c1333200kgl = new C1333200kgl();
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
                            c1333200kgl.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        c1333200kgl.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c1333200kgl.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c1333200kgl.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        DynamicPatch dynamicPatch = new DynamicPatch();
        Integer num = c1333200kgl.LIZ;
        if (num != null) {
            dynamicPatch.height = num.intValue();
        }
        Integer num2 = c1333200kgl.LIZIZ;
        if (num2 != null) {
            dynamicPatch.originType = num2.intValue();
        }
        String str = c1333200kgl.LIZJ;
        if (str != null) {
            dynamicPatch.rawData = str;
        }
        String str2 = c1333200kgl.LIZLLL;
        if (str2 != null) {
            dynamicPatch.schema = str2;
        }
        return dynamicPatch;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, DynamicPatch dynamicPatch) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, height(dynamicPatch));
        protoAdapter.encodeWithTag(protoWriter, 2, origin_type(dynamicPatch));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 3, raw_data(dynamicPatch));
        protoAdapter2.encodeWithTag(protoWriter, 4, schema(dynamicPatch));
    }
}
