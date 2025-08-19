package com.ss.android.ugc.aweme.commerce;

import X.C1918910zvS;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufSmartPhoneSettingsStructV2Adapter extends ProtoAdapter<SmartPhone> {
    public ProtobufSmartPhoneSettingsStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SmartPhone.class);
    }

    public String encrypt_key(SmartPhone smartPhone) {
        return smartPhone.encryptKey;
    }

    public String phone_id(SmartPhone smartPhone) {
        return smartPhone.phoneId;
    }

    public String phone_number(SmartPhone smartPhone) {
        return smartPhone.phoneNumber;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SmartPhone smartPhone) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, phone_number(smartPhone)) + protoAdapter.encodedSizeWithTag(2, phone_id(smartPhone)) + protoAdapter.encodedSizeWithTag(3, encrypt_key(smartPhone));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SmartPhone decode(ProtoReader protoReader) {
        C1918910zvS c1918910zvS = new C1918910zvS();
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
                        c1918910zvS.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c1918910zvS.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1918910zvS.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        SmartPhone smartPhone = new SmartPhone();
        String str = c1918910zvS.LIZ;
        if (str != null) {
            smartPhone.phoneNumber = str;
        }
        String str2 = c1918910zvS.LIZIZ;
        if (str2 != null) {
            smartPhone.phoneId = str2;
        }
        String str3 = c1918910zvS.LIZJ;
        if (str3 != null) {
            smartPhone.encryptKey = str3;
        }
        return smartPhone;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SmartPhone smartPhone) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, phone_number(smartPhone));
        protoAdapter.encodeWithTag(protoWriter, 2, phone_id(smartPhone));
        protoAdapter.encodeWithTag(protoWriter, 3, encrypt_key(smartPhone));
    }
}
