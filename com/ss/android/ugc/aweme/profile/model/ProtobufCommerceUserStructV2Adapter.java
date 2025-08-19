package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufCommerceUserStructV2Adapter extends ProtoAdapter<CommerceUserInfo> {

    public static final class ProtoBuilder {
        public Integer ad_influencer_type;
        public Boolean has_ads_entry;
        public LinkUserInfoStruct link_user_info;
        public Boolean show_star_atlas_cooperation;
        public Integer star_atlas;
    }

    public ProtobufCommerceUserStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommerceUserInfo.class);
    }

    public LinkUserInfoStruct link_user_info(CommerceUserInfo commerceUserInfo) {
        return commerceUserInfo.linkUserInfo;
    }

    public Integer ad_influencer_type(CommerceUserInfo commerceUserInfo) {
        return Integer.valueOf(commerceUserInfo.adInfluencerType);
    }

    public Boolean has_ads_entry(CommerceUserInfo commerceUserInfo) {
        return Boolean.valueOf(commerceUserInfo.hasAdEntry);
    }

    public Boolean show_star_atlas_cooperation(CommerceUserInfo commerceUserInfo) {
        return Boolean.valueOf(commerceUserInfo.showStarAtlasCooperation);
    }

    public Integer star_atlas(CommerceUserInfo commerceUserInfo) {
        return Integer.valueOf(commerceUserInfo.starAtlas);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommerceUserInfo commerceUserInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, star_atlas(commerceUserInfo));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, show_star_atlas_cooperation(commerceUserInfo)) + protoAdapter2.encodedSizeWithTag(3, has_ads_entry(commerceUserInfo)) + LinkUserInfoStruct.ADAPTER.encodedSizeWithTag(4, link_user_info(commerceUserInfo)) + protoAdapter.encodedSizeWithTag(5, ad_influencer_type(commerceUserInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommerceUserInfo decode(ProtoReader protoReader) {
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
                                protoBuilder.ad_influencer_type = ProtoAdapter.INT32.decode(protoReader);
                            }
                        } else {
                            protoBuilder.link_user_info = LinkUserInfoStruct.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.has_ads_entry = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    protoBuilder.show_star_atlas_cooperation = ProtoAdapter.BOOL.decode(protoReader);
                }
            } else {
                protoBuilder.star_atlas = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CommerceUserInfo commerceUserInfo = new CommerceUserInfo();
        Integer num = protoBuilder.star_atlas;
        if (num != null) {
            commerceUserInfo.starAtlas = num.intValue();
        }
        Boolean bool = protoBuilder.show_star_atlas_cooperation;
        if (bool != null) {
            commerceUserInfo.showStarAtlasCooperation = bool.booleanValue();
        }
        Boolean bool2 = protoBuilder.has_ads_entry;
        if (bool2 != null) {
            commerceUserInfo.hasAdEntry = bool2.booleanValue();
        }
        LinkUserInfoStruct linkUserInfoStruct = protoBuilder.link_user_info;
        if (linkUserInfoStruct != null) {
            commerceUserInfo.linkUserInfo = linkUserInfoStruct;
        }
        Integer num2 = protoBuilder.ad_influencer_type;
        if (num2 != null) {
            commerceUserInfo.adInfluencerType = num2.intValue();
        }
        return commerceUserInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommerceUserInfo commerceUserInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, star_atlas(commerceUserInfo));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        protoAdapter2.encodeWithTag(protoWriter, 2, show_star_atlas_cooperation(commerceUserInfo));
        protoAdapter2.encodeWithTag(protoWriter, 3, has_ads_entry(commerceUserInfo));
        LinkUserInfoStruct.ADAPTER.encodeWithTag(protoWriter, 4, link_user_info(commerceUserInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, ad_influencer_type(commerceUserInfo));
    }
}
