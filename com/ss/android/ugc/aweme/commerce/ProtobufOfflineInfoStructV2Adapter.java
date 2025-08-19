package com.ss.android.ugc.aweme.commerce;

import X.C1918490zum;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufOfflineInfoStructV2Adapter extends ProtoAdapter<OfflineInfo> {
    public ProtobufOfflineInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, OfflineInfo.class);
    }

    public String action(OfflineInfo offlineInfo) {
        return offlineInfo.action;
    }

    public String text(OfflineInfo offlineInfo) {
        return offlineInfo.text;
    }

    public Integer offline_info_type(OfflineInfo offlineInfo) {
        return Integer.valueOf(offlineInfo.offlineInfoType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(OfflineInfo offlineInfo) {
        int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, offline_info_type(offlineInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, text(offlineInfo)) + protoAdapter.encodedSizeWithTag(3, action(offlineInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public OfflineInfo decode(ProtoReader protoReader) {
        C1918490zum c1918490zum = new C1918490zum();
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
                        c1918490zum.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c1918490zum.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1918490zum.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        OfflineInfo offlineInfo = new OfflineInfo();
        Integer num = c1918490zum.LIZ;
        if (num != null) {
            offlineInfo.offlineInfoType = num.intValue();
        }
        String str = c1918490zum.LIZIZ;
        if (str != null) {
            offlineInfo.text = str;
        }
        String str2 = c1918490zum.LIZJ;
        if (str2 != null) {
            offlineInfo.action = str2;
        }
        return offlineInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, OfflineInfo offlineInfo) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, offline_info_type(offlineInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, text(offlineInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, action(offlineInfo));
    }
}
