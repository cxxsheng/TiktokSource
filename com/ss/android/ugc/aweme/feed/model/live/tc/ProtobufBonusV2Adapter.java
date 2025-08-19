package com.ss.android.ugc.aweme.feed.model.live.tc;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufBonusV2Adapter extends ProtoAdapter<TcBonus> {

    public static final class ProtoBuilder {
        public BonusAuthor author;
        public Integer bonus_type;
        public BonusCommerce commerce_info;
        public String digg_text;
        public String digg_toast;
        public Boolean maybe_carp;
        public String open_url;
        public Long scene_id;
        public Integer source;
        public String style;
        public String subTitle;
        public String text;
        public String title;
        public String token;
    }

    public ProtobufBonusV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, TcBonus.class);
    }

    public BonusAuthor author(TcBonus tcBonus) {
        return tcBonus.author;
    }

    public BonusCommerce commerce_info(TcBonus tcBonus) {
        return tcBonus.commerce;
    }

    public String digg_text(TcBonus tcBonus) {
        return tcBonus.diggText;
    }

    public String digg_toast(TcBonus tcBonus) {
        return tcBonus.diggToast;
    }

    public String open_url(TcBonus tcBonus) {
        return tcBonus.openUrl;
    }

    public String style(TcBonus tcBonus) {
        return tcBonus.style;
    }

    public String subTitle(TcBonus tcBonus) {
        return tcBonus.subtitle;
    }

    public String text(TcBonus tcBonus) {
        return tcBonus.text;
    }

    public String title(TcBonus tcBonus) {
        return tcBonus.title;
    }

    public String token(TcBonus tcBonus) {
        return tcBonus.token;
    }

    public Integer bonus_type(TcBonus tcBonus) {
        return Integer.valueOf(tcBonus.type);
    }

    public Boolean maybe_carp(TcBonus tcBonus) {
        return Boolean.valueOf(tcBonus.mayBeCarp);
    }

    public Long scene_id(TcBonus tcBonus) {
        return Long.valueOf(tcBonus.sceneId);
    }

    public Integer source(TcBonus tcBonus) {
        return Integer.valueOf(tcBonus.source);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(TcBonus tcBonus) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, bonus_type(tcBonus)) + BonusAuthor.ADAPTER.encodedSizeWithTag(2, author(tcBonus));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, title(tcBonus)) + protoAdapter2.encodedSizeWithTag(4, subTitle(tcBonus)) + protoAdapter2.encodedSizeWithTag(5, text(tcBonus)) + protoAdapter2.encodedSizeWithTag(6, style(tcBonus)) + BonusCommerce.ADAPTER.encodedSizeWithTag(7, commerce_info(tcBonus)) + protoAdapter2.encodedSizeWithTag(8, open_url(tcBonus)) + protoAdapter2.encodedSizeWithTag(9, token(tcBonus)) + protoAdapter.encodedSizeWithTag(10, source(tcBonus)) + ProtoAdapter.INT64.encodedSizeWithTag(11, scene_id(tcBonus)) + protoAdapter2.encodedSizeWithTag(12, digg_text(tcBonus)) + protoAdapter2.encodedSizeWithTag(13, digg_toast(tcBonus)) + ProtoAdapter.BOOL.encodedSizeWithTag(14, maybe_carp(tcBonus));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public TcBonus decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.bonus_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.author = BonusAuthor.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.subTitle = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.text = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.style = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.commerce_info = BonusCommerce.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.open_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.token = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.source = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.scene_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.digg_text = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.digg_toast = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.maybe_carp = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                TcBonus tcBonus = new TcBonus();
                Integer num = protoBuilder.bonus_type;
                if (num != null) {
                    tcBonus.type = num.intValue();
                }
                BonusAuthor bonusAuthor = protoBuilder.author;
                if (bonusAuthor != null) {
                    tcBonus.author = bonusAuthor;
                }
                String str = protoBuilder.title;
                if (str != null) {
                    tcBonus.title = str;
                }
                String str2 = protoBuilder.subTitle;
                if (str2 != null) {
                    tcBonus.subtitle = str2;
                }
                String str3 = protoBuilder.text;
                if (str3 != null) {
                    tcBonus.text = str3;
                }
                String str4 = protoBuilder.style;
                if (str4 != null) {
                    tcBonus.style = str4;
                }
                BonusCommerce bonusCommerce = protoBuilder.commerce_info;
                if (bonusCommerce != null) {
                    tcBonus.commerce = bonusCommerce;
                }
                String str5 = protoBuilder.open_url;
                if (str5 != null) {
                    tcBonus.openUrl = str5;
                }
                String str6 = protoBuilder.token;
                if (str6 != null) {
                    tcBonus.token = str6;
                }
                Integer num2 = protoBuilder.source;
                if (num2 != null) {
                    tcBonus.source = num2.intValue();
                }
                Long l = protoBuilder.scene_id;
                if (l != null) {
                    tcBonus.sceneId = l.longValue();
                }
                String str7 = protoBuilder.digg_text;
                if (str7 != null) {
                    tcBonus.diggText = str7;
                }
                String str8 = protoBuilder.digg_toast;
                if (str8 != null) {
                    tcBonus.diggToast = str8;
                }
                Boolean bool = protoBuilder.maybe_carp;
                if (bool != null) {
                    tcBonus.mayBeCarp = bool.booleanValue();
                }
                return tcBonus;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, TcBonus tcBonus) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, bonus_type(tcBonus));
        BonusAuthor.ADAPTER.encodeWithTag(protoWriter, 2, author(tcBonus));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 3, title(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 4, subTitle(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 5, text(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 6, style(tcBonus));
        BonusCommerce.ADAPTER.encodeWithTag(protoWriter, 7, commerce_info(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 8, open_url(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 9, token(tcBonus));
        protoAdapter.encodeWithTag(protoWriter, 10, source(tcBonus));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 11, scene_id(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 12, digg_text(tcBonus));
        protoAdapter2.encodeWithTag(protoWriter, 13, digg_toast(tcBonus));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, maybe_carp(tcBonus));
    }
}
