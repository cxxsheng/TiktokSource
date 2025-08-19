package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes40.dex */
public final class ProtobufItemLikeEggDataV2Adapter extends ProtoAdapter<ItemLikeEggData> {

    public static final class ProtoBuilder {
        public Long appear_count_down;
        public String detail_label_font_url;
        public Long disappear_count_down;
        public String file_type;
        public String like_button_animation_url;
        public String like_egg_alpha_video;
        public String like_icon_title;
        public String logo_icon_url;
        public String material_url;
        public Integer sub_type;
        public String web_url;
    }

    public ProtobufItemLikeEggDataV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ItemLikeEggData.class);
    }

    public String detail_label_font_url(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.detailLabelFontUrl;
    }

    public String file_type(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.fileType;
    }

    public String like_button_animation_url(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.likeButtonAnimationUrl;
    }

    public String like_egg_alpha_video(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.likeEggAlphaVideo;
    }

    public String like_icon_title(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.likeIconTitle;
    }

    public String logo_icon_url(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.logoIconUrl;
    }

    public String material_url(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.materialUrl;
    }

    public String web_url(ItemLikeEggData itemLikeEggData) {
        return itemLikeEggData.webUrl;
    }

    public Long appear_count_down(ItemLikeEggData itemLikeEggData) {
        return Long.valueOf(itemLikeEggData.appearCountDown);
    }

    public Long disappear_count_down(ItemLikeEggData itemLikeEggData) {
        return Long.valueOf(itemLikeEggData.disappearCountDown);
    }

    public Integer sub_type(ItemLikeEggData itemLikeEggData) {
        return Integer.valueOf(itemLikeEggData.subType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ItemLikeEggData itemLikeEggData) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, material_url(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(2, file_type(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(3, web_url(itemLikeEggData)) + ProtoAdapter.INT32.encodedSizeWithTag(4, sub_type(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(5, like_button_animation_url(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(6, like_egg_alpha_video(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(7, logo_icon_url(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(8, detail_label_font_url(itemLikeEggData));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(9, appear_count_down(itemLikeEggData)) + protoAdapter2.encodedSizeWithTag(10, disappear_count_down(itemLikeEggData)) + protoAdapter.encodedSizeWithTag(11, like_icon_title(itemLikeEggData));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ItemLikeEggData decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.material_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.file_type = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.web_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.sub_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.like_button_animation_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.like_egg_alpha_video = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.logo_icon_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.detail_label_font_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.appear_count_down = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.disappear_count_down = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.like_icon_title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                ItemLikeEggData itemLikeEggData = new ItemLikeEggData();
                String str = protoBuilder.material_url;
                if (str != null) {
                    itemLikeEggData.materialUrl = str;
                }
                String str2 = protoBuilder.file_type;
                if (str2 != null) {
                    itemLikeEggData.fileType = str2;
                }
                String str3 = protoBuilder.web_url;
                if (str3 != null) {
                    itemLikeEggData.webUrl = str3;
                }
                Integer num = protoBuilder.sub_type;
                if (num != null) {
                    itemLikeEggData.subType = num.intValue();
                }
                String str4 = protoBuilder.like_button_animation_url;
                if (str4 != null) {
                    itemLikeEggData.likeButtonAnimationUrl = str4;
                }
                String str5 = protoBuilder.like_egg_alpha_video;
                if (str5 != null) {
                    itemLikeEggData.likeEggAlphaVideo = str5;
                }
                String str6 = protoBuilder.logo_icon_url;
                if (str6 != null) {
                    itemLikeEggData.logoIconUrl = str6;
                }
                String str7 = protoBuilder.detail_label_font_url;
                if (str7 != null) {
                    itemLikeEggData.detailLabelFontUrl = str7;
                }
                Long l = protoBuilder.appear_count_down;
                if (l != null) {
                    itemLikeEggData.appearCountDown = l.longValue();
                }
                Long l2 = protoBuilder.disappear_count_down;
                if (l2 != null) {
                    itemLikeEggData.disappearCountDown = l2.longValue();
                }
                String str8 = protoBuilder.like_icon_title;
                if (str8 != null) {
                    itemLikeEggData.likeIconTitle = str8;
                }
                return itemLikeEggData;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ItemLikeEggData itemLikeEggData) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, material_url(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 2, file_type(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 3, web_url(itemLikeEggData));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, sub_type(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 5, like_button_animation_url(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 6, like_egg_alpha_video(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 7, logo_icon_url(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 8, detail_label_font_url(itemLikeEggData));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 9, appear_count_down(itemLikeEggData));
        protoAdapter2.encodeWithTag(protoWriter, 10, disappear_count_down(itemLikeEggData));
        protoAdapter.encodeWithTag(protoWriter, 11, like_icon_title(itemLikeEggData));
    }
}
