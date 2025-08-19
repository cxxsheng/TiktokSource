package com.ss.android.ugc.aweme.profile.model;

import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.HashMap;

/* loaded from: classes22.dex */
public final class ProtobufHotListStructV2Adapter extends ProtoAdapter<HotListStruct> {

    public static final class ProtoBuilder {
        public Integer disable_display;
        public Integer disable_display_inner;
        public String extra;
        public String footer;
        public String group_id;
        public String header;
        public Integer hot_score;
        public String i18n_title;
        public UrlModel icon;
        public String image_url;
        public Integer label;
        public Integer pattern_type;
        public Integer rank;
        public String schema;
        public String sentence;
        public Long sentence_id;
        public String title;
        public Integer type;
        public Integer view_count;
    }

    public ProtobufHotListStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotListStruct.class);
    }

    public String footer(HotListStruct hotListStruct) {
        return hotListStruct.footer;
    }

    public String group_id(HotListStruct hotListStruct) {
        return hotListStruct.groupId;
    }

    public String header(HotListStruct hotListStruct) {
        return hotListStruct.header;
    }

    public String i18n_title(HotListStruct hotListStruct) {
        return hotListStruct.i18nTitle;
    }

    public UrlModel icon(HotListStruct hotListStruct) {
        return hotListStruct.icon;
    }

    public String image_url(HotListStruct hotListStruct) {
        return hotListStruct.imageUrl;
    }

    public String schema(HotListStruct hotListStruct) {
        return hotListStruct.schema;
    }

    public String sentence(HotListStruct hotListStruct) {
        return hotListStruct.sentence;
    }

    public String title(HotListStruct hotListStruct) {
        return hotListStruct.title;
    }

    public Integer disable_display(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.disableDisplay);
    }

    public Integer disable_display_inner(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.disableDisplayInner);
    }

    public Integer hot_score(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.hotScore);
    }

    public Integer label(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.label);
    }

    public Integer pattern_type(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.patternType);
    }

    public Integer rank(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.rank);
    }

    public Long sentence_id(HotListStruct hotListStruct) {
        return Long.valueOf(hotListStruct.sentenceId);
    }

    public Integer type(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.type);
    }

    public Integer view_count(HotListStruct hotListStruct) {
        return Integer.valueOf(hotListStruct.viewCount);
    }

    public String extra(HotListStruct hotListStruct) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), hotListStruct.extra);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotListStruct hotListStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, title(hotListStruct)) + protoAdapter.encodedSizeWithTag(2, image_url(hotListStruct)) + protoAdapter.encodedSizeWithTag(3, schema(hotListStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, type(hotListStruct)) + protoAdapter.encodedSizeWithTag(5, i18n_title(hotListStruct)) + protoAdapter.encodedSizeWithTag(6, header(hotListStruct)) + protoAdapter.encodedSizeWithTag(7, footer(hotListStruct)) + protoAdapter2.encodedSizeWithTag(8, pattern_type(hotListStruct)) + protoAdapter2.encodedSizeWithTag(9, rank(hotListStruct)) + protoAdapter2.encodedSizeWithTag(10, hot_score(hotListStruct)) + protoAdapter2.encodedSizeWithTag(11, view_count(hotListStruct)) + protoAdapter.encodedSizeWithTag(12, group_id(hotListStruct)) + protoAdapter.encodedSizeWithTag(13, sentence(hotListStruct)) + ProtoAdapter.INT64.encodedSizeWithTag(14, sentence_id(hotListStruct)) + protoAdapter2.encodedSizeWithTag(15, label(hotListStruct)) + protoAdapter.encodedSizeWithTag(16, extra(hotListStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(17, icon(hotListStruct)) + protoAdapter2.encodedSizeWithTag(18, disable_display(hotListStruct)) + protoAdapter2.encodedSizeWithTag(19, disable_display_inner(hotListStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotListStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.image_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.i18n_title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.header = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.footer = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.pattern_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.rank = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.hot_score = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.view_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.group_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.sentence = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.sentence_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.label = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.icon = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.disable_display = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.disable_display_inner = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                HotListStruct hotListStruct = new HotListStruct();
                String str = protoBuilder.title;
                if (str != null) {
                    hotListStruct.title = str;
                }
                String str2 = protoBuilder.image_url;
                if (str2 != null) {
                    hotListStruct.imageUrl = str2;
                }
                String str3 = protoBuilder.schema;
                if (str3 != null) {
                    hotListStruct.schema = str3;
                }
                Integer num = protoBuilder.type;
                if (num != null) {
                    hotListStruct.type = num.intValue();
                }
                String str4 = protoBuilder.i18n_title;
                if (str4 != null) {
                    hotListStruct.i18nTitle = str4;
                }
                String str5 = protoBuilder.header;
                if (str5 != null) {
                    hotListStruct.header = str5;
                }
                String str6 = protoBuilder.footer;
                if (str6 != null) {
                    hotListStruct.footer = str6;
                }
                Integer num2 = protoBuilder.pattern_type;
                if (num2 != null) {
                    hotListStruct.patternType = num2.intValue();
                }
                Integer num3 = protoBuilder.rank;
                if (num3 != null) {
                    hotListStruct.rank = num3.intValue();
                }
                Integer num4 = protoBuilder.hot_score;
                if (num4 != null) {
                    hotListStruct.hotScore = num4.intValue();
                }
                Integer num5 = protoBuilder.view_count;
                if (num5 != null) {
                    hotListStruct.viewCount = num5.intValue();
                }
                String str7 = protoBuilder.group_id;
                if (str7 != null) {
                    hotListStruct.groupId = str7;
                }
                String str8 = protoBuilder.sentence;
                if (str8 != null) {
                    hotListStruct.sentence = str8;
                }
                Long l = protoBuilder.sentence_id;
                if (l != null) {
                    hotListStruct.sentenceId = l.longValue();
                }
                Integer num6 = protoBuilder.label;
                if (num6 != null) {
                    hotListStruct.label = num6.intValue();
                }
                if (protoBuilder.extra != null) {
                    hotListStruct.extra = (HashMap) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), protoBuilder.extra, HashMap.class);
                }
                UrlModel urlModel = protoBuilder.icon;
                if (urlModel != null) {
                    hotListStruct.icon = urlModel;
                }
                Integer num7 = protoBuilder.disable_display;
                if (num7 != null) {
                    hotListStruct.disableDisplay = num7.intValue();
                }
                Integer num8 = protoBuilder.disable_display_inner;
                if (num8 != null) {
                    hotListStruct.disableDisplayInner = num8.intValue();
                }
                return hotListStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotListStruct hotListStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, title(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, image_url(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, schema(hotListStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 4, type(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, i18n_title(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, header(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, footer(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 8, pattern_type(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 9, rank(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 10, hot_score(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 11, view_count(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 12, group_id(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 13, sentence(hotListStruct));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 14, sentence_id(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 15, label(hotListStruct));
        protoAdapter.encodeWithTag(protoWriter, 16, extra(hotListStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 17, icon(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 18, disable_display(hotListStruct));
        protoAdapter2.encodeWithTag(protoWriter, 19, disable_display_inner(hotListStruct));
    }
}
