package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufQuickShopStructV2Adapter extends ProtoAdapter<QuickShopInfo> {

    public static final class ProtoBuilder {
        public String quick_shop_name;
        public String quick_shop_url;
        public QuickShopSecondFloorInfo second_floor_info;
        public Boolean with_text_entry;
    }

    public ProtobufQuickShopStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, QuickShopInfo.class);
    }

    public String quick_shop_name(QuickShopInfo quickShopInfo) {
        return quickShopInfo.quickShopName;
    }

    public String quick_shop_url(QuickShopInfo quickShopInfo) {
        return quickShopInfo.quickShopUrl;
    }

    public QuickShopSecondFloorInfo second_floor_info(QuickShopInfo quickShopInfo) {
        return quickShopInfo.secondFloorInfo;
    }

    public Boolean with_text_entry(QuickShopInfo quickShopInfo) {
        return Boolean.valueOf(quickShopInfo.withTextEntry);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(QuickShopInfo quickShopInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, quick_shop_url(quickShopInfo)) + protoAdapter.encodedSizeWithTag(2, quick_shop_name(quickShopInfo)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, with_text_entry(quickShopInfo)) + QuickShopSecondFloorInfo.ADAPTER.encodedSizeWithTag(4, second_floor_info(quickShopInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public QuickShopInfo decode(ProtoReader protoReader) {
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
                            protoBuilder.second_floor_info = QuickShopSecondFloorInfo.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.with_text_entry = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    protoBuilder.quick_shop_name = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.quick_shop_url = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        QuickShopInfo quickShopInfo = new QuickShopInfo();
        String str = protoBuilder.quick_shop_url;
        if (str != null) {
            quickShopInfo.quickShopUrl = str;
        }
        String str2 = protoBuilder.quick_shop_name;
        if (str2 != null) {
            quickShopInfo.quickShopName = str2;
        }
        Boolean bool = protoBuilder.with_text_entry;
        if (bool != null) {
            quickShopInfo.withTextEntry = bool.booleanValue();
        }
        QuickShopSecondFloorInfo quickShopSecondFloorInfo = protoBuilder.second_floor_info;
        if (quickShopSecondFloorInfo != null) {
            quickShopInfo.secondFloorInfo = quickShopSecondFloorInfo;
        }
        return quickShopInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, QuickShopInfo quickShopInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, quick_shop_url(quickShopInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, quick_shop_name(quickShopInfo));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, with_text_entry(quickShopInfo));
        QuickShopSecondFloorInfo.ADAPTER.encodeWithTag(protoWriter, 4, second_floor_info(quickShopInfo));
    }
}
