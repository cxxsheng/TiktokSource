package com.ss.android.ugc.aweme.poi.model;

import X.C167A;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes38.dex */
public final class ProtobufPoiBackendTypeStructV2Adapter extends ProtoAdapter<PoiBackendType> {
    public ProtobufPoiBackendTypeStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PoiBackendType.class);
    }

    public String code(PoiBackendType poiBackendType) {
        return poiBackendType.code;
    }

    public String desc(PoiBackendType poiBackendType) {
        return poiBackendType.desc;
    }

    public String name(PoiBackendType poiBackendType) {
        return poiBackendType.name;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PoiBackendType poiBackendType) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, code(poiBackendType)) + protoAdapter.encodedSizeWithTag(2, name(poiBackendType)) + protoAdapter.encodedSizeWithTag(3, desc(poiBackendType));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PoiBackendType decode(ProtoReader protoReader) {
        C167A c167a = new C167A();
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
                        c167a.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c167a.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c167a.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PoiBackendType poiBackendType = new PoiBackendType();
        String str = c167a.LIZ;
        if (str != null) {
            poiBackendType.code = str;
        }
        String str2 = c167a.LIZIZ;
        if (str2 != null) {
            poiBackendType.name = str2;
        }
        String str3 = c167a.LIZJ;
        if (str3 != null) {
            poiBackendType.desc = str3;
        }
        return poiBackendType;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PoiBackendType poiBackendType) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, code(poiBackendType));
        protoAdapter.encodeWithTag(protoWriter, 2, name(poiBackendType));
        protoAdapter.encodeWithTag(protoWriter, 3, desc(poiBackendType));
    }
}
