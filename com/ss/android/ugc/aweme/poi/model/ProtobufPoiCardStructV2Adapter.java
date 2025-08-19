package com.ss.android.ugc.aweme.poi.model;

import X.C1918580zuv;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufPoiCardStructV2Adapter extends ProtoAdapter<PoiCardStruct> {
    public ProtobufPoiCardStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PoiCardStruct.class);
    }

    public String url(PoiCardStruct poiCardStruct) {
        return poiCardStruct.url;
    }

    public Integer is_show(PoiCardStruct poiCardStruct) {
        return Integer.valueOf(poiCardStruct.isShow);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PoiCardStruct poiCardStruct) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, is_show(poiCardStruct)) + ProtoAdapter.STRING.encodedSizeWithTag(2, url(poiCardStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PoiCardStruct decode(ProtoReader protoReader) {
        C1918580zuv c1918580zuv = new C1918580zuv();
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
                    c1918580zuv.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1918580zuv.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PoiCardStruct poiCardStruct = new PoiCardStruct();
        Integer num = c1918580zuv.LIZ;
        if (num != null) {
            poiCardStruct.isShow = num.intValue();
        }
        String str = c1918580zuv.LIZIZ;
        if (str != null) {
            poiCardStruct.url = str;
        }
        return poiCardStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PoiCardStruct poiCardStruct) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, is_show(poiCardStruct));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, url(poiCardStruct));
    }
}
