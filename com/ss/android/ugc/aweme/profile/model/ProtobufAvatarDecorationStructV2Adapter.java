package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes33.dex */
public final class ProtobufAvatarDecorationStructV2Adapter extends ProtoAdapter<AvatarDecoration> {

    public static final class ProtoBuilder {
        public String atmosphere;
        public String btn_text;
        public Integer btn_type;
        public String config_id;
        public String dynamic_source_url;
        public String dynamic_source_url_feed;
        public String dynamic_source_url_profile;
        public Long id;
        public Boolean is_first_post;
        public String name;
        public String open_url;
        public Integer position_type;
        public String prepage_url;
        public UrlModel source_url;
        public String web_url;
    }

    public ProtobufAvatarDecorationStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AvatarDecoration.class);
    }

    public String atmosphere(AvatarDecoration avatarDecoration) {
        return avatarDecoration.atmosphere;
    }

    public String btn_text(AvatarDecoration avatarDecoration) {
        return avatarDecoration.btnText;
    }

    public Integer btn_type(AvatarDecoration avatarDecoration) {
        return avatarDecoration.btnType;
    }

    public String config_id(AvatarDecoration avatarDecoration) {
        return avatarDecoration.configId;
    }

    public String dynamic_source_url(AvatarDecoration avatarDecoration) {
        return avatarDecoration.dynamicSourceUrl;
    }

    public String dynamic_source_url_feed(AvatarDecoration avatarDecoration) {
        return avatarDecoration.dynamicSourceUrlFeed;
    }

    public String dynamic_source_url_profile(AvatarDecoration avatarDecoration) {
        return avatarDecoration.dynamicSourceUrlProfile;
    }

    public String name(AvatarDecoration avatarDecoration) {
        return avatarDecoration.name;
    }

    public String open_url(AvatarDecoration avatarDecoration) {
        return avatarDecoration.openUrl;
    }

    public String prepage_url(AvatarDecoration avatarDecoration) {
        return avatarDecoration.prepageUrl;
    }

    public UrlModel source_url(AvatarDecoration avatarDecoration) {
        return avatarDecoration.sourceUrl;
    }

    public String web_url(AvatarDecoration avatarDecoration) {
        return avatarDecoration.webUrl;
    }

    public Long id(AvatarDecoration avatarDecoration) {
        return Long.valueOf(avatarDecoration.id);
    }

    public Boolean is_first_post(AvatarDecoration avatarDecoration) {
        return Boolean.valueOf(avatarDecoration.isFirstPost);
    }

    public Integer position_type(AvatarDecoration avatarDecoration) {
        return Integer.valueOf(avatarDecoration.positionType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AvatarDecoration avatarDecoration) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, id(avatarDecoration));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, name(avatarDecoration)) + UrlModel.ADAPTER.encodedSizeWithTag(3, source_url(avatarDecoration));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, position_type(avatarDecoration)) + protoAdapter.encodedSizeWithTag(5, dynamic_source_url(avatarDecoration)) + protoAdapter.encodedSizeWithTag(6, dynamic_source_url_profile(avatarDecoration)) + protoAdapter.encodedSizeWithTag(7, web_url(avatarDecoration)) + ProtoAdapter.BOOL.encodedSizeWithTag(8, is_first_post(avatarDecoration)) + protoAdapter.encodedSizeWithTag(9, config_id(avatarDecoration)) + protoAdapter.encodedSizeWithTag(10, dynamic_source_url_feed(avatarDecoration)) + protoAdapter2.encodedSizeWithTag(11, btn_type(avatarDecoration)) + protoAdapter.encodedSizeWithTag(12, btn_text(avatarDecoration)) + protoAdapter.encodedSizeWithTag(13, atmosphere(avatarDecoration)) + protoAdapter.encodedSizeWithTag(14, open_url(avatarDecoration)) + protoAdapter.encodedSizeWithTag(15, prepage_url(avatarDecoration));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AvatarDecoration decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.source_url = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.position_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.dynamic_source_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.dynamic_source_url_profile = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.web_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.is_first_post = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.config_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.dynamic_source_url_feed = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.btn_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.btn_text = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.atmosphere = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.open_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.prepage_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AvatarDecoration avatarDecoration = new AvatarDecoration();
                Long l = protoBuilder.id;
                if (l != null) {
                    avatarDecoration.id = l.longValue();
                }
                String str = protoBuilder.name;
                if (str != null) {
                    avatarDecoration.name = str;
                }
                UrlModel urlModel = protoBuilder.source_url;
                if (urlModel != null) {
                    avatarDecoration.sourceUrl = urlModel;
                }
                Integer num = protoBuilder.position_type;
                if (num != null) {
                    avatarDecoration.positionType = num.intValue();
                }
                String str2 = protoBuilder.dynamic_source_url;
                if (str2 != null) {
                    avatarDecoration.dynamicSourceUrl = str2;
                }
                String str3 = protoBuilder.dynamic_source_url_profile;
                if (str3 != null) {
                    avatarDecoration.dynamicSourceUrlProfile = str3;
                }
                String str4 = protoBuilder.web_url;
                if (str4 != null) {
                    avatarDecoration.webUrl = str4;
                }
                Boolean bool = protoBuilder.is_first_post;
                if (bool != null) {
                    avatarDecoration.isFirstPost = bool.booleanValue();
                }
                String str5 = protoBuilder.config_id;
                if (str5 != null) {
                    avatarDecoration.configId = str5;
                }
                String str6 = protoBuilder.dynamic_source_url_feed;
                if (str6 != null) {
                    avatarDecoration.dynamicSourceUrlFeed = str6;
                }
                Integer num2 = protoBuilder.btn_type;
                if (num2 != null) {
                    avatarDecoration.btnType = num2;
                }
                String str7 = protoBuilder.btn_text;
                if (str7 != null) {
                    avatarDecoration.btnText = str7;
                }
                String str8 = protoBuilder.atmosphere;
                if (str8 != null) {
                    avatarDecoration.atmosphere = str8;
                }
                String str9 = protoBuilder.open_url;
                if (str9 != null) {
                    avatarDecoration.openUrl = str9;
                }
                String str10 = protoBuilder.prepage_url;
                if (str10 != null) {
                    avatarDecoration.prepageUrl = str10;
                }
                return avatarDecoration;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AvatarDecoration avatarDecoration) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, id(avatarDecoration));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, name(avatarDecoration));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, source_url(avatarDecoration));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 4, position_type(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 5, dynamic_source_url(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 6, dynamic_source_url_profile(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 7, web_url(avatarDecoration));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, is_first_post(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 9, config_id(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 10, dynamic_source_url_feed(avatarDecoration));
        protoAdapter2.encodeWithTag(protoWriter, 11, btn_type(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 12, btn_text(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 13, atmosphere(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 14, open_url(avatarDecoration));
        protoAdapter.encodeWithTag(protoWriter, 15, prepage_url(avatarDecoration));
    }
}
