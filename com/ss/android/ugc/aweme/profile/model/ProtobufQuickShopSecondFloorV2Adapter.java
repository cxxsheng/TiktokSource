package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufQuickShopSecondFloorV2Adapter extends ProtoAdapter<QuickShopSecondFloorInfo> {

    public static final class ProtoBuilder {
        public String enter_text;
        public String process_text;
        public String trans_bg_text;
    }

    public ProtobufQuickShopSecondFloorV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, QuickShopSecondFloorInfo.class);
    }

    public String enter_text(QuickShopSecondFloorInfo quickShopSecondFloorInfo) {
        return quickShopSecondFloorInfo.enterText;
    }

    public String process_text(QuickShopSecondFloorInfo quickShopSecondFloorInfo) {
        return quickShopSecondFloorInfo.processText;
    }

    public String trans_bg_text(QuickShopSecondFloorInfo quickShopSecondFloorInfo) {
        return quickShopSecondFloorInfo.transBgText;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(QuickShopSecondFloorInfo quickShopSecondFloorInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, process_text(quickShopSecondFloorInfo)) + protoAdapter.encodedSizeWithTag(2, enter_text(quickShopSecondFloorInfo)) + protoAdapter.encodedSizeWithTag(3, trans_bg_text(quickShopSecondFloorInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public QuickShopSecondFloorInfo decode(ProtoReader protoReader) {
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
                        protoReader.skip();
                    } else {
                        protoBuilder.trans_bg_text = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.enter_text = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.process_text = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        QuickShopSecondFloorInfo quickShopSecondFloorInfo = new QuickShopSecondFloorInfo();
        String str = protoBuilder.process_text;
        if (str != null) {
            quickShopSecondFloorInfo.processText = str;
        }
        String str2 = protoBuilder.enter_text;
        if (str2 != null) {
            quickShopSecondFloorInfo.enterText = str2;
        }
        String str3 = protoBuilder.trans_bg_text;
        if (str3 != null) {
            quickShopSecondFloorInfo.transBgText = str3;
        }
        return quickShopSecondFloorInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, QuickShopSecondFloorInfo quickShopSecondFloorInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, process_text(quickShopSecondFloorInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, enter_text(quickShopSecondFloorInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, trans_bg_text(quickShopSecondFloorInfo));
    }
}
