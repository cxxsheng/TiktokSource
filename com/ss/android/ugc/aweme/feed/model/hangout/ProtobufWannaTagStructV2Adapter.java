package com.ss.android.ugc.aweme.feed.model.hangout;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes49.dex */
public final class ProtobufWannaTagStructV2Adapter extends ProtoAdapter<HangoutTagInfo> {

    public static final class ProtoBuilder {
        public UrlModel avatar;
        public String dark_bg_color;
        public String dark_icon_url;
        public String dark_text_color;
        public String id;
        public Long is_click;
        public String label_type;
        public String light_bg_color;
        public String light_icon_url;
        public String light_text_color;
        public Long location;
        public String schema;
        public String sub_text;
        public Long tag_id;
        public String text;
    }

    public ProtobufWannaTagStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HangoutTagInfo.class);
    }

    public UrlModel avatar(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.avatar;
    }

    public String dark_bg_color(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.darkBgColor;
    }

    public String dark_icon_url(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.darkIconUrl;
    }

    public String dark_text_color(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.darkTextColor;
    }

    public String id(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.id;
    }

    public String label_type(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.labelType;
    }

    public String light_bg_color(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.lightBgColor;
    }

    public String light_icon_url(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.lightIconUrl;
    }

    public String light_text_color(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.lightTextColor;
    }

    public String schema(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.schema;
    }

    public String sub_text(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.subText;
    }

    public String text(HangoutTagInfo hangoutTagInfo) {
        return hangoutTagInfo.text;
    }

    public Long is_click(HangoutTagInfo hangoutTagInfo) {
        return Long.valueOf(hangoutTagInfo.isClick);
    }

    public Long location(HangoutTagInfo hangoutTagInfo) {
        return Long.valueOf(hangoutTagInfo.location);
    }

    public Long tag_id(HangoutTagInfo hangoutTagInfo) {
        return Long.valueOf(hangoutTagInfo.tagId);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HangoutTagInfo hangoutTagInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, label_type(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(2, light_icon_url(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(3, dark_icon_url(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(4, text(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(5, light_bg_color(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(6, dark_bg_color(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(7, light_text_color(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(8, dark_text_color(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(9, schema(hangoutTagInfo));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(10, location(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(11, sub_text(hangoutTagInfo)) + protoAdapter2.encodedSizeWithTag(12, is_click(hangoutTagInfo)) + protoAdapter2.encodedSizeWithTag(13, tag_id(hangoutTagInfo)) + UrlModel.ADAPTER.encodedSizeWithTag(14, avatar(hangoutTagInfo)) + protoAdapter.encodedSizeWithTag(15, id(hangoutTagInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HangoutTagInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.label_type = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.light_icon_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.dark_icon_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.text = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.light_bg_color = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.dark_bg_color = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.light_text_color = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.dark_text_color = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.location = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.sub_text = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.is_click = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.tag_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.avatar = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                HangoutTagInfo hangoutTagInfo = new HangoutTagInfo();
                String str = protoBuilder.label_type;
                if (str != null) {
                    hangoutTagInfo.labelType = str;
                }
                String str2 = protoBuilder.light_icon_url;
                if (str2 != null) {
                    hangoutTagInfo.lightIconUrl = str2;
                }
                String str3 = protoBuilder.dark_icon_url;
                if (str3 != null) {
                    hangoutTagInfo.darkIconUrl = str3;
                }
                String str4 = protoBuilder.text;
                if (str4 != null) {
                    hangoutTagInfo.text = str4;
                }
                String str5 = protoBuilder.light_bg_color;
                if (str5 != null) {
                    hangoutTagInfo.lightBgColor = str5;
                }
                String str6 = protoBuilder.dark_bg_color;
                if (str6 != null) {
                    hangoutTagInfo.darkBgColor = str6;
                }
                String str7 = protoBuilder.light_text_color;
                if (str7 != null) {
                    hangoutTagInfo.lightTextColor = str7;
                }
                String str8 = protoBuilder.dark_text_color;
                if (str8 != null) {
                    hangoutTagInfo.darkTextColor = str8;
                }
                String str9 = protoBuilder.schema;
                if (str9 != null) {
                    hangoutTagInfo.schema = str9;
                }
                Long l = protoBuilder.location;
                if (l != null) {
                    hangoutTagInfo.location = l.longValue();
                }
                String str10 = protoBuilder.sub_text;
                if (str10 != null) {
                    hangoutTagInfo.subText = str10;
                }
                Long l2 = protoBuilder.is_click;
                if (l2 != null) {
                    hangoutTagInfo.isClick = l2.longValue();
                }
                Long l3 = protoBuilder.tag_id;
                if (l3 != null) {
                    hangoutTagInfo.tagId = l3.longValue();
                }
                UrlModel urlModel = protoBuilder.avatar;
                if (urlModel != null) {
                    hangoutTagInfo.avatar = urlModel;
                }
                String str11 = protoBuilder.id;
                if (str11 != null) {
                    hangoutTagInfo.id = str11;
                }
                return hangoutTagInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HangoutTagInfo hangoutTagInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, label_type(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, light_icon_url(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, dark_icon_url(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, text(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, light_bg_color(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, dark_bg_color(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 7, light_text_color(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 8, dark_text_color(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 9, schema(hangoutTagInfo));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 10, location(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 11, sub_text(hangoutTagInfo));
        protoAdapter2.encodeWithTag(protoWriter, 12, is_click(hangoutTagInfo));
        protoAdapter2.encodeWithTag(protoWriter, 13, tag_id(hangoutTagInfo));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 14, avatar(hangoutTagInfo));
        protoAdapter.encodeWithTag(protoWriter, 15, id(hangoutTagInfo));
    }
}
