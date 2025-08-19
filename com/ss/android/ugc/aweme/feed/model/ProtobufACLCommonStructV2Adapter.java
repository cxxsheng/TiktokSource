package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufACLCommonStructV2Adapter extends ProtoAdapter<ACLCommonShare> {

    public static final class ProtoBuilder {
        public Integer code;
        public String extra;
        public Integer show_type;
        public String toast_msg;
    }

    public ProtobufACLCommonStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ACLCommonShare.class);
    }

    public String extra(ACLCommonShare aCLCommonShare) {
        return aCLCommonShare.extra;
    }

    public String toast_msg(ACLCommonShare aCLCommonShare) {
        return aCLCommonShare.toastMsg;
    }

    public Integer code(ACLCommonShare aCLCommonShare) {
        return Integer.valueOf(aCLCommonShare.code);
    }

    public Integer show_type(ACLCommonShare aCLCommonShare) {
        return Integer.valueOf(aCLCommonShare.showType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ACLCommonShare aCLCommonShare) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, code(aCLCommonShare)) + protoAdapter.encodedSizeWithTag(2, show_type(aCLCommonShare));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, toast_msg(aCLCommonShare)) + protoAdapter2.encodedSizeWithTag(4, extra(aCLCommonShare));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ACLCommonShare decode(ProtoReader protoReader) {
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
                            protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.toast_msg = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.show_type = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.code = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ACLCommonShare aCLCommonShare = new ACLCommonShare();
        Integer num = protoBuilder.code;
        if (num != null) {
            aCLCommonShare.code = num.intValue();
        }
        Integer num2 = protoBuilder.show_type;
        if (num2 != null) {
            aCLCommonShare.showType = num2.intValue();
        }
        String str = protoBuilder.toast_msg;
        if (str != null) {
            aCLCommonShare.toastMsg = str;
        }
        String str2 = protoBuilder.extra;
        if (str2 != null) {
            aCLCommonShare.extra = str2;
        }
        return aCLCommonShare;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ACLCommonShare aCLCommonShare) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, code(aCLCommonShare));
        protoAdapter.encodeWithTag(protoWriter, 2, show_type(aCLCommonShare));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 3, toast_msg(aCLCommonShare));
        protoAdapter2.encodeWithTag(protoWriter, 4, extra(aCLCommonShare));
    }
}
