package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.AnchorPanelActionStruct;
import java.util.List;

/* loaded from: classes49.dex */
public final class ProtobufAnchorCommonStructV2Adapter extends ProtoAdapter<AnchorCommonStruct> {

    public static final class ProtoBuilder {
        public List<AnchorPanelActionStruct> actions = Internal.newMutableList();
        public String deep_link;
        public String description;
        public String extra;
        public Integer general_type;
        public UrlModel icon;
        public String id;
        public String keyword;
        public String language;
        public String log_extra;
        public String schema;
        public UrlModel thumbnail;
        public Integer type;
        public String universal_link;
        public String url;
    }

    public ProtobufAnchorCommonStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AnchorCommonStruct.class);
    }

    public List<AnchorPanelActionStruct> actions(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.actions;
    }

    public String deep_link(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.deepLink;
    }

    public String description(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.description;
    }

    public String extra(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.extra;
    }

    public UrlModel icon(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.icon;
    }

    public String id(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.id;
    }

    public String keyword(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.keyword;
    }

    public String language(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.language;
    }

    public String log_extra(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.logExtra;
    }

    public String schema(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.schema;
    }

    public UrlModel thumbnail(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.thumbnail;
    }

    public String universal_link(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.universalLink;
    }

    public String url(AnchorCommonStruct anchorCommonStruct) {
        return anchorCommonStruct.url;
    }

    public Integer general_type(AnchorCommonStruct anchorCommonStruct) {
        return Integer.valueOf(anchorCommonStruct.generalType);
    }

    public Integer type(AnchorCommonStruct anchorCommonStruct) {
        return Integer.valueOf(anchorCommonStruct.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AnchorCommonStruct anchorCommonStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, keyword(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(2, url(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(3, language(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(4, schema(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(5, id(anchorCommonStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, type(anchorCommonStruct));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(7, icon(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(8, extra(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(9, deep_link(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(10, universal_link(anchorCommonStruct)) + protoAdapter2.encodedSizeWithTag(11, general_type(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(12, log_extra(anchorCommonStruct)) + protoAdapter.encodedSizeWithTag(13, description(anchorCommonStruct)) + protoAdapter3.encodedSizeWithTag(14, thumbnail(anchorCommonStruct)) + AnchorPanelActionStruct.ADAPTER.asRepeated().encodedSizeWithTag(15, actions(anchorCommonStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AnchorCommonStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.keyword = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.language = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.icon = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.deep_link = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.universal_link = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.general_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.log_extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.description = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.thumbnail = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.actions.add(AnchorPanelActionStruct.ADAPTER.decode(protoReader));
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AnchorCommonStruct anchorCommonStruct = new AnchorCommonStruct();
                String str = protoBuilder.keyword;
                if (str != null) {
                    anchorCommonStruct.keyword = str;
                }
                String str2 = protoBuilder.url;
                if (str2 != null) {
                    anchorCommonStruct.url = str2;
                }
                String str3 = protoBuilder.language;
                if (str3 != null) {
                    anchorCommonStruct.language = str3;
                }
                String str4 = protoBuilder.schema;
                if (str4 != null) {
                    anchorCommonStruct.schema = str4;
                }
                String str5 = protoBuilder.id;
                if (str5 != null) {
                    anchorCommonStruct.id = str5;
                }
                Integer num = protoBuilder.type;
                if (num != null) {
                    anchorCommonStruct.type = num.intValue();
                }
                UrlModel urlModel = protoBuilder.icon;
                if (urlModel != null) {
                    anchorCommonStruct.icon = urlModel;
                }
                String str6 = protoBuilder.extra;
                if (str6 != null) {
                    anchorCommonStruct.extra = str6;
                }
                String str7 = protoBuilder.deep_link;
                if (str7 != null) {
                    anchorCommonStruct.deepLink = str7;
                }
                String str8 = protoBuilder.universal_link;
                if (str8 != null) {
                    anchorCommonStruct.universalLink = str8;
                }
                Integer num2 = protoBuilder.general_type;
                if (num2 != null) {
                    anchorCommonStruct.generalType = num2.intValue();
                }
                String str9 = protoBuilder.log_extra;
                if (str9 != null) {
                    anchorCommonStruct.logExtra = str9;
                }
                String str10 = protoBuilder.description;
                if (str10 != null) {
                    anchorCommonStruct.description = str10;
                }
                UrlModel urlModel2 = protoBuilder.thumbnail;
                if (urlModel2 != null) {
                    anchorCommonStruct.thumbnail = urlModel2;
                }
                List<AnchorPanelActionStruct> list = protoBuilder.actions;
                if (list != null) {
                    anchorCommonStruct.actions = list;
                }
                return anchorCommonStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AnchorCommonStruct anchorCommonStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, keyword(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, url(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, language(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, schema(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, id(anchorCommonStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 6, type(anchorCommonStruct));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 7, icon(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, extra(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 9, deep_link(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 10, universal_link(anchorCommonStruct));
        protoAdapter2.encodeWithTag(protoWriter, 11, general_type(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 12, log_extra(anchorCommonStruct));
        protoAdapter.encodeWithTag(protoWriter, 13, description(anchorCommonStruct));
        protoAdapter3.encodeWithTag(protoWriter, 14, thumbnail(anchorCommonStruct));
        AnchorPanelActionStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 15, actions(anchorCommonStruct));
    }
}
