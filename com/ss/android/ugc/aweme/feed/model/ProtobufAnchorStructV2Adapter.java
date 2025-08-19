package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes40.dex */
public final class ProtobufAnchorStructV2Adapter extends ProtoAdapter<Anchor> {

    public static final class ProtoBuilder {
        public String anchor_id;
        public AnchorCommonStruct anchor_info;
        public Integer business_type;
        public AnchorShopLinkStruct shop_link;
        public Integer show_type;
        public WikipediaInfo wikipedia_info;
    }

    public ProtobufAnchorStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Anchor.class);
    }

    public String anchor_id(Anchor anchor) {
        return anchor.anchorId;
    }

    public AnchorCommonStruct anchor_info(Anchor anchor) {
        return anchor.anchorInfo;
    }

    public Integer business_type(Anchor anchor) {
        return anchor.businessType;
    }

    public AnchorShopLinkStruct shop_link(Anchor anchor) {
        return anchor.shopLinkStruct;
    }

    public Integer show_type(Anchor anchor) {
        return anchor.showType;
    }

    public WikipediaInfo wikipedia_info(Anchor anchor) {
        return anchor.wikipediaInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Anchor anchor) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, show_type(anchor)) + protoAdapter.encodedSizeWithTag(2, business_type(anchor)) + WikipediaInfo.ADAPTER.encodedSizeWithTag(3, wikipedia_info(anchor)) + AnchorShopLinkStruct.ADAPTER.encodedSizeWithTag(4, shop_link(anchor)) + AnchorCommonStruct.ADAPTER.encodedSizeWithTag(5, anchor_info(anchor)) + ProtoAdapter.STRING.encodedSizeWithTag(6, anchor_id(anchor));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Anchor decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.show_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.business_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.wikipedia_info = WikipediaInfo.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.shop_link = AnchorShopLinkStruct.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.anchor_info = AnchorCommonStruct.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.anchor_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                Anchor anchor = new Anchor();
                Integer num = protoBuilder.show_type;
                if (num != null) {
                    anchor.showType = num;
                }
                Integer num2 = protoBuilder.business_type;
                if (num2 != null) {
                    anchor.businessType = num2;
                }
                WikipediaInfo wikipediaInfo = protoBuilder.wikipedia_info;
                if (wikipediaInfo != null) {
                    anchor.wikipediaInfo = wikipediaInfo;
                }
                AnchorShopLinkStruct anchorShopLinkStruct = protoBuilder.shop_link;
                if (anchorShopLinkStruct != null) {
                    anchor.shopLinkStruct = anchorShopLinkStruct;
                }
                AnchorCommonStruct anchorCommonStruct = protoBuilder.anchor_info;
                if (anchorCommonStruct != null) {
                    anchor.anchorInfo = anchorCommonStruct;
                }
                String str = protoBuilder.anchor_id;
                if (str != null) {
                    anchor.anchorId = str;
                }
                return anchor;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Anchor anchor) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, show_type(anchor));
        protoAdapter.encodeWithTag(protoWriter, 2, business_type(anchor));
        WikipediaInfo.ADAPTER.encodeWithTag(protoWriter, 3, wikipedia_info(anchor));
        AnchorShopLinkStruct.ADAPTER.encodeWithTag(protoWriter, 4, shop_link(anchor));
        AnchorCommonStruct.ADAPTER.encodeWithTag(protoWriter, 5, anchor_info(anchor));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, anchor_id(anchor));
    }
}
