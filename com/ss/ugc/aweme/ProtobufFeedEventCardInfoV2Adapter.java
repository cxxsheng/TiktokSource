package com.ss.ugc.aweme;

import X.C1677280tdj;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.utils.GsonProvider;

/* loaded from: classes28.dex */
public final class ProtobufFeedEventCardInfoV2Adapter extends ProtoAdapter<FeedEventCardInfo> {
    public ProtobufFeedEventCardInfoV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, FeedEventCardInfo.class);
    }

    public String business_id(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.businessId;
    }

    public String extra(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.extra;
    }

    public String fe_data(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.feData;
    }

    public FeedCardTemplateInfo feed_card_template(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.feedCardTemplate;
    }

    public String main_fall_feed_card_scene(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.mainFallFeedCardScene;
    }

    public String schema(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.schema;
    }

    public String setting_key(FeedEventCardInfo feedEventCardInfo) {
        return feedEventCardInfo.settingKey;
    }

    public Boolean is_feed_card_template(FeedEventCardInfo feedEventCardInfo) {
        return Boolean.valueOf(feedEventCardInfo.isFeedCardTemplate);
    }

    public Boolean is_video_playable(FeedEventCardInfo feedEventCardInfo) {
        return Boolean.valueOf(feedEventCardInfo.isVideoPlayable);
    }

    public String client_data(FeedEventCardInfo feedEventCardInfo) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), feedEventCardInfo.clientData);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(FeedEventCardInfo feedEventCardInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, setting_key(feedEventCardInfo)) + protoAdapter.encodedSizeWithTag(2, schema(feedEventCardInfo)) + protoAdapter.encodedSizeWithTag(3, fe_data(feedEventCardInfo)) + protoAdapter.encodedSizeWithTag(4, client_data(feedEventCardInfo)) + protoAdapter.encodedSizeWithTag(5, extra(feedEventCardInfo)) + FeedCardTemplateInfo.ADAPTER.encodedSizeWithTag(6, feed_card_template(feedEventCardInfo));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(7, is_feed_card_template(feedEventCardInfo)) + protoAdapter.encodedSizeWithTag(8, business_id(feedEventCardInfo)) + protoAdapter2.encodedSizeWithTag(9, is_video_playable(feedEventCardInfo)) + protoAdapter.encodedSizeWithTag(10, main_fall_feed_card_scene(feedEventCardInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public FeedEventCardInfo decode(ProtoReader protoReader) {
        C1677280tdj c1677280tdj = new C1677280tdj();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1677280tdj.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c1677280tdj.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c1677280tdj.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c1677280tdj.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c1677280tdj.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c1677280tdj.LJFF = FeedCardTemplateInfo.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        c1677280tdj.LJI = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 8:
                        c1677280tdj.LJII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        c1677280tdj.LJIIIIZZ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 10:
                        c1677280tdj.LJIIIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                FeedEventCardInfo feedEventCardInfo = new FeedEventCardInfo();
                String str = c1677280tdj.LIZ;
                if (str != null) {
                    feedEventCardInfo.settingKey = str;
                }
                String str2 = c1677280tdj.LIZIZ;
                if (str2 != null) {
                    feedEventCardInfo.schema = str2;
                }
                String str3 = c1677280tdj.LIZJ;
                if (str3 != null) {
                    feedEventCardInfo.feData = str3;
                }
                if (c1677280tdj.LIZLLL != null) {
                    feedEventCardInfo.clientData = (FeedEventCardClientData) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), c1677280tdj.LIZLLL, FeedEventCardClientData.class);
                }
                String str4 = c1677280tdj.LJ;
                if (str4 != null) {
                    feedEventCardInfo.extra = str4;
                }
                FeedCardTemplateInfo feedCardTemplateInfo = c1677280tdj.LJFF;
                if (feedCardTemplateInfo != null) {
                    feedEventCardInfo.feedCardTemplate = feedCardTemplateInfo;
                }
                Boolean bool = c1677280tdj.LJI;
                if (bool != null) {
                    feedEventCardInfo.isFeedCardTemplate = bool.booleanValue();
                }
                String str5 = c1677280tdj.LJII;
                if (str5 != null) {
                    feedEventCardInfo.businessId = str5;
                }
                Boolean bool2 = c1677280tdj.LJIIIIZZ;
                if (bool2 != null) {
                    feedEventCardInfo.isVideoPlayable = bool2.booleanValue();
                }
                String str6 = c1677280tdj.LJIIIZ;
                if (str6 != null) {
                    feedEventCardInfo.mainFallFeedCardScene = str6;
                }
                return feedEventCardInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, FeedEventCardInfo feedEventCardInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, setting_key(feedEventCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, schema(feedEventCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, fe_data(feedEventCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, client_data(feedEventCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, extra(feedEventCardInfo));
        FeedCardTemplateInfo.ADAPTER.encodeWithTag(protoWriter, 6, feed_card_template(feedEventCardInfo));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        protoAdapter2.encodeWithTag(protoWriter, 7, is_feed_card_template(feedEventCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 8, business_id(feedEventCardInfo));
        protoAdapter2.encodeWithTag(protoWriter, 9, is_video_playable(feedEventCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 10, main_fall_feed_card_scene(feedEventCardInfo));
    }
}
