package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.ugc.aweme.StickerPendantStruct;

/* loaded from: classes2.dex */
public final class ProtobufCommerceConfigDataV2Adapter extends ProtoAdapter<CommerceConfigData> {

    public static final class ProtoBuilder {
        public String data;
        public ItemLikeEggData item_like_egg;
        public Integer priority;
        public StickerPendantStruct sticker_pendant;
        public Integer type;
    }

    public ProtobufCommerceConfigDataV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommerceConfigData.class);
    }

    public String data(CommerceConfigData commerceConfigData) {
        return commerceConfigData.data;
    }

    public ItemLikeEggData item_like_egg(CommerceConfigData commerceConfigData) {
        return commerceConfigData.itemLikeEggData;
    }

    public Integer priority(CommerceConfigData commerceConfigData) {
        return commerceConfigData.priority;
    }

    public StickerPendantStruct sticker_pendant(CommerceConfigData commerceConfigData) {
        return commerceConfigData.stickerPendant;
    }

    public Integer type(CommerceConfigData commerceConfigData) {
        return Integer.valueOf(commerceConfigData.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommerceConfigData commerceConfigData) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, type(commerceConfigData)) + protoAdapter.encodedSizeWithTag(2, priority(commerceConfigData)) + ItemLikeEggData.ADAPTER.encodedSizeWithTag(3, item_like_egg(commerceConfigData)) + StickerPendantStruct.ADAPTER.encodedSizeWithTag(4, sticker_pendant(commerceConfigData)) + ProtoAdapter.STRING.encodedSizeWithTag(5, data(commerceConfigData));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommerceConfigData decode(ProtoReader protoReader) {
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
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.data = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.sticker_pendant = StickerPendantStruct.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.item_like_egg = ItemLikeEggData.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.priority = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CommerceConfigData commerceConfigData = new CommerceConfigData();
        Integer num = protoBuilder.type;
        if (num != null) {
            commerceConfigData.type = num.intValue();
        }
        Integer num2 = protoBuilder.priority;
        if (num2 != null) {
            commerceConfigData.priority = num2;
        }
        ItemLikeEggData itemLikeEggData = protoBuilder.item_like_egg;
        if (itemLikeEggData != null) {
            commerceConfigData.itemLikeEggData = itemLikeEggData;
        }
        StickerPendantStruct stickerPendantStruct = protoBuilder.sticker_pendant;
        if (stickerPendantStruct != null) {
            commerceConfigData.stickerPendant = stickerPendantStruct;
        }
        String str = protoBuilder.data;
        if (str != null) {
            commerceConfigData.data = str;
        }
        return commerceConfigData;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommerceConfigData commerceConfigData) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, type(commerceConfigData));
        protoAdapter.encodeWithTag(protoWriter, 2, priority(commerceConfigData));
        ItemLikeEggData.ADAPTER.encodeWithTag(protoWriter, 3, item_like_egg(commerceConfigData));
        StickerPendantStruct.ADAPTER.encodeWithTag(protoWriter, 4, sticker_pendant(commerceConfigData));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, data(commerceConfigData));
    }
}
