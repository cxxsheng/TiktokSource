package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.AnchorStyleInfo;

/* loaded from: classes38.dex */
public final class ProtobufAwemeAnchorStructV2Adapter extends ProtoAdapter<AnchorInfo> {

    public static final class ProtoBuilder {
        public String content;
        public AnchorDisplayInfo display_info;
        public String extra;
        public UrlModel icon;
        public String id;
        public String log_extra;
        public String mp_url;
        public String open_url;
        public String scene;
        public AnchorStyleInfo style_info;
        public Integer sub_type;
        public String title;
        public String title_tag;
        public Integer type;
        public String web_url;
    }

    public ProtobufAwemeAnchorStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AnchorInfo.class);
    }

    public String content(AnchorInfo anchorInfo) {
        return anchorInfo.content;
    }

    public AnchorDisplayInfo display_info(AnchorInfo anchorInfo) {
        return anchorInfo.displayInfo;
    }

    public String extra(AnchorInfo anchorInfo) {
        return anchorInfo.extra;
    }

    public UrlModel icon(AnchorInfo anchorInfo) {
        return anchorInfo.icon;
    }

    public String id(AnchorInfo anchorInfo) {
        return anchorInfo.id;
    }

    public String log_extra(AnchorInfo anchorInfo) {
        return anchorInfo.logExtra;
    }

    public String mp_url(AnchorInfo anchorInfo) {
        return anchorInfo.mpUrl;
    }

    public String open_url(AnchorInfo anchorInfo) {
        return anchorInfo.openUrl;
    }

    public String scene(AnchorInfo anchorInfo) {
        return anchorInfo.scene;
    }

    public AnchorStyleInfo style_info(AnchorInfo anchorInfo) {
        return anchorInfo.styleInfo;
    }

    public String title(AnchorInfo anchorInfo) {
        return anchorInfo.title;
    }

    public String title_tag(AnchorInfo anchorInfo) {
        return anchorInfo.titleTag;
    }

    public Integer type(AnchorInfo anchorInfo) {
        return anchorInfo.type;
    }

    public String web_url(AnchorInfo anchorInfo) {
        return anchorInfo.webUrl;
    }

    public Integer sub_type(AnchorInfo anchorInfo) {
        return Integer.valueOf(anchorInfo.subType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AnchorInfo anchorInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, type(anchorInfo));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, id(anchorInfo)) + UrlModel.ADAPTER.encodedSizeWithTag(3, icon(anchorInfo)) + protoAdapter2.encodedSizeWithTag(4, title(anchorInfo)) + protoAdapter2.encodedSizeWithTag(5, open_url(anchorInfo)) + protoAdapter2.encodedSizeWithTag(6, web_url(anchorInfo)) + protoAdapter2.encodedSizeWithTag(7, mp_url(anchorInfo)) + protoAdapter2.encodedSizeWithTag(8, title_tag(anchorInfo)) + AnchorDisplayInfo.ADAPTER.encodedSizeWithTag(9, display_info(anchorInfo)) + protoAdapter2.encodedSizeWithTag(10, content(anchorInfo)) + AnchorStyleInfo.ADAPTER.encodedSizeWithTag(11, style_info(anchorInfo)) + protoAdapter.encodedSizeWithTag(13, sub_type(anchorInfo)) + protoAdapter2.encodedSizeWithTag(14, scene(anchorInfo)) + protoAdapter2.encodedSizeWithTag(99, extra(anchorInfo)) + protoAdapter2.encodedSizeWithTag(100, log_extra(anchorInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AnchorInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 13) {
                    if (iNextTag != 14) {
                        if (iNextTag != 99) {
                            if (iNextTag != 100) {
                                switch (iNextTag) {
                                    case 1:
                                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 2:
                                        protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 3:
                                        protoBuilder.icon = UrlModel.ADAPTER.decode(protoReader);
                                        break;
                                    case 4:
                                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 5:
                                        protoBuilder.open_url = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 6:
                                        protoBuilder.web_url = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 7:
                                        protoBuilder.mp_url = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 8:
                                        protoBuilder.title_tag = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 9:
                                        protoBuilder.display_info = AnchorDisplayInfo.ADAPTER.decode(protoReader);
                                        break;
                                    case 10:
                                        protoBuilder.content = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 11:
                                        protoBuilder.style_info = AnchorStyleInfo.ADAPTER.decode(protoReader);
                                        break;
                                    default:
                                        protoReader.skip();
                                        break;
                                }
                            } else {
                                protoBuilder.log_extra = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.scene = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.sub_type = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AnchorInfo anchorInfo = new AnchorInfo();
                Integer num = protoBuilder.type;
                if (num != null) {
                    anchorInfo.type = num;
                }
                String str = protoBuilder.id;
                if (str != null) {
                    anchorInfo.id = str;
                }
                UrlModel urlModel = protoBuilder.icon;
                if (urlModel != null) {
                    anchorInfo.icon = urlModel;
                }
                String str2 = protoBuilder.title;
                if (str2 != null) {
                    anchorInfo.title = str2;
                }
                String str3 = protoBuilder.open_url;
                if (str3 != null) {
                    anchorInfo.openUrl = str3;
                }
                String str4 = protoBuilder.web_url;
                if (str4 != null) {
                    anchorInfo.webUrl = str4;
                }
                String str5 = protoBuilder.mp_url;
                if (str5 != null) {
                    anchorInfo.mpUrl = str5;
                }
                String str6 = protoBuilder.title_tag;
                if (str6 != null) {
                    anchorInfo.titleTag = str6;
                }
                AnchorDisplayInfo anchorDisplayInfo = protoBuilder.display_info;
                if (anchorDisplayInfo != null) {
                    anchorInfo.displayInfo = anchorDisplayInfo;
                }
                String str7 = protoBuilder.content;
                if (str7 != null) {
                    anchorInfo.content = str7;
                }
                AnchorStyleInfo anchorStyleInfo = protoBuilder.style_info;
                if (anchorStyleInfo != null) {
                    anchorInfo.styleInfo = anchorStyleInfo;
                }
                Integer num2 = protoBuilder.sub_type;
                if (num2 != null) {
                    anchorInfo.subType = num2.intValue();
                }
                String str8 = protoBuilder.scene;
                if (str8 != null) {
                    anchorInfo.scene = str8;
                }
                String str9 = protoBuilder.extra;
                if (str9 != null) {
                    anchorInfo.extra = str9;
                }
                String str10 = protoBuilder.log_extra;
                if (str10 != null) {
                    anchorInfo.logExtra = str10;
                }
                return anchorInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AnchorInfo anchorInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, type(anchorInfo));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 2, id(anchorInfo));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, icon(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 4, title(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 5, open_url(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 6, web_url(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 7, mp_url(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 8, title_tag(anchorInfo));
        AnchorDisplayInfo.ADAPTER.encodeWithTag(protoWriter, 9, display_info(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 10, content(anchorInfo));
        AnchorStyleInfo.ADAPTER.encodeWithTag(protoWriter, 11, style_info(anchorInfo));
        protoAdapter.encodeWithTag(protoWriter, 13, sub_type(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 14, scene(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 99, extra(anchorInfo));
        protoAdapter2.encodeWithTag(protoWriter, 100, log_extra(anchorInfo));
    }
}
