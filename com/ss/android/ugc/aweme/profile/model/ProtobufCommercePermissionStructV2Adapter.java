package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufCommercePermissionStructV2Adapter extends ProtoAdapter<CommercePermissionStruct> {

    public static final class ProtoBuilder {
        public Integer ad_link;
        public Integer star_atlas_order;
        public Integer top_item;
    }

    public ProtobufCommercePermissionStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommercePermissionStruct.class);
    }

    public Integer ad_link(CommercePermissionStruct commercePermissionStruct) {
        return commercePermissionStruct.adLink;
    }

    public Integer star_atlas_order(CommercePermissionStruct commercePermissionStruct) {
        return Integer.valueOf(commercePermissionStruct.starAtlasOrder);
    }

    public Integer top_item(CommercePermissionStruct commercePermissionStruct) {
        return Integer.valueOf(commercePermissionStruct.topItem);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommercePermissionStruct commercePermissionStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, top_item(commercePermissionStruct)) + protoAdapter.encodedSizeWithTag(2, ad_link(commercePermissionStruct)) + protoAdapter.encodedSizeWithTag(3, star_atlas_order(commercePermissionStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommercePermissionStruct decode(ProtoReader protoReader) {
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
                        protoBuilder.star_atlas_order = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    protoBuilder.ad_link = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.top_item = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CommercePermissionStruct commercePermissionStruct = new CommercePermissionStruct();
        Integer num = protoBuilder.top_item;
        if (num != null) {
            commercePermissionStruct.topItem = num.intValue();
        }
        Integer num2 = protoBuilder.ad_link;
        if (num2 != null) {
            commercePermissionStruct.adLink = num2;
        }
        Integer num3 = protoBuilder.star_atlas_order;
        if (num3 != null) {
            commercePermissionStruct.starAtlasOrder = num3.intValue();
        }
        return commercePermissionStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommercePermissionStruct commercePermissionStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, top_item(commercePermissionStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, ad_link(commercePermissionStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, star_atlas_order(commercePermissionStruct));
    }
}
