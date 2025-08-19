package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import java.util.List;

/* loaded from: classes28.dex */
public final class ProtobufMixStructV2Adapter extends ProtoAdapter<MixStruct> {

    public static final class ProtoBuilder {
        public User author;
        public MixChargeStruct charge_info;
        public ChargeStrategyStruct charge_strategy;
        public UrlModel cover_url;
        public String desc;
        public Integer disable_display;
        public Integer disable_display_inner;
        public Integer enable_ad;
        public String extra;
        public UrlModel icon_url;
        public Integer inner_type;
        public Integer is_iaa;
        public Integer is_serial_mix;
        public String mix_id;
        public String mix_name;
        public Integer mix_pic_type;
        public Integer mix_type;
        public List<Long> paid_episodes = Internal.newMutableList();
        public ShareInfo share_info;
        public MixStatisStruct statis;
        public MixStatusStruct status;
    }

    public ProtobufMixStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MixStruct.class);
    }

    public User author(MixStruct mixStruct) {
        return mixStruct.author;
    }

    public MixChargeStruct charge_info(MixStruct mixStruct) {
        return mixStruct.chargeInfo;
    }

    public ChargeStrategyStruct charge_strategy(MixStruct mixStruct) {
        return mixStruct.chargeStrategy;
    }

    public UrlModel cover_url(MixStruct mixStruct) {
        return mixStruct.cover;
    }

    public String desc(MixStruct mixStruct) {
        return mixStruct.desc;
    }

    public Integer disable_display_inner(MixStruct mixStruct) {
        return mixStruct.disableDisplayInner;
    }

    public String extra(MixStruct mixStruct) {
        return mixStruct.extra;
    }

    public UrlModel icon_url(MixStruct mixStruct) {
        return mixStruct.icon;
    }

    public String mix_id(MixStruct mixStruct) {
        return mixStruct.mixId;
    }

    public String mix_name(MixStruct mixStruct) {
        return mixStruct.mixName;
    }

    public List<Long> paid_episodes(MixStruct mixStruct) {
        return mixStruct.paidEpisodes;
    }

    public ShareInfo share_info(MixStruct mixStruct) {
        return mixStruct.shareInfo;
    }

    public MixStatisStruct statis(MixStruct mixStruct) {
        return mixStruct.statis;
    }

    public MixStatusStruct status(MixStruct mixStruct) {
        return mixStruct.status;
    }

    public Integer disable_display(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.disableDisplay);
    }

    public Integer enable_ad(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.enableAd);
    }

    public Integer inner_type(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.innerType);
    }

    public Integer is_iaa(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.isIaa);
    }

    public Integer is_serial_mix(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.isSerialMix);
    }

    public Integer mix_pic_type(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.mixPicType);
    }

    public Integer mix_type(MixStruct mixStruct) {
        return Integer.valueOf(mixStruct.mixType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MixStruct mixStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, mix_id(mixStruct)) + protoAdapter.encodedSizeWithTag(2, mix_name(mixStruct));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, cover_url(mixStruct)) + protoAdapter2.encodedSizeWithTag(4, icon_url(mixStruct)) + MixStatusStruct.ADAPTER.encodedSizeWithTag(5, status(mixStruct)) + MixStatisStruct.ADAPTER.encodedSizeWithTag(6, statis(mixStruct)) + protoAdapter.encodedSizeWithTag(7, desc(mixStruct)) + User.ADAPTER.encodedSizeWithTag(8, author(mixStruct)) + protoAdapter.encodedSizeWithTag(9, extra(mixStruct)) + ShareInfo.ADAPTER.encodedSizeWithTag(10, share_info(mixStruct));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(11, is_serial_mix(mixStruct)) + protoAdapter3.encodedSizeWithTag(12, mix_pic_type(mixStruct)) + protoAdapter3.encodedSizeWithTag(13, mix_type(mixStruct)) + protoAdapter3.encodedSizeWithTag(14, enable_ad(mixStruct)) + ChargeStrategyStruct.ADAPTER.encodedSizeWithTag(15, charge_strategy(mixStruct)) + MixChargeStruct.ADAPTER.encodedSizeWithTag(16, charge_info(mixStruct)) + protoAdapter3.encodedSizeWithTag(17, is_iaa(mixStruct)) + protoAdapter3.encodedSizeWithTag(18, disable_display(mixStruct)) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(19, paid_episodes(mixStruct)) + protoAdapter3.encodedSizeWithTag(20, inner_type(mixStruct)) + protoAdapter3.encodedSizeWithTag(21, disable_display_inner(mixStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MixStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.mix_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.mix_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.cover_url = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.icon_url = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.status = MixStatusStruct.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.statis = MixStatisStruct.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.desc = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.author = User.ADAPTER.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.share_info = ShareInfo.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.is_serial_mix = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.mix_pic_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.mix_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.enable_ad = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.charge_strategy = ChargeStrategyStruct.ADAPTER.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.charge_info = MixChargeStruct.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.is_iaa = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.disable_display = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.paid_episodes.add(ProtoAdapter.INT64.decode(protoReader));
                        break;
                    case 20:
                        protoBuilder.inner_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.disable_display_inner = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                MixStruct mixStruct = new MixStruct();
                String str = protoBuilder.mix_id;
                if (str != null) {
                    mixStruct.mixId = str;
                }
                String str2 = protoBuilder.mix_name;
                if (str2 != null) {
                    mixStruct.mixName = str2;
                }
                UrlModel urlModel = protoBuilder.cover_url;
                if (urlModel != null) {
                    mixStruct.cover = urlModel;
                }
                UrlModel urlModel2 = protoBuilder.icon_url;
                if (urlModel2 != null) {
                    mixStruct.icon = urlModel2;
                }
                MixStatusStruct mixStatusStruct = protoBuilder.status;
                if (mixStatusStruct != null) {
                    mixStruct.status = mixStatusStruct;
                }
                MixStatisStruct mixStatisStruct = protoBuilder.statis;
                if (mixStatisStruct != null) {
                    mixStruct.statis = mixStatisStruct;
                }
                String str3 = protoBuilder.desc;
                if (str3 != null) {
                    mixStruct.desc = str3;
                }
                User user = protoBuilder.author;
                if (user != null) {
                    mixStruct.author = user;
                }
                String str4 = protoBuilder.extra;
                if (str4 != null) {
                    mixStruct.extra = str4;
                }
                ShareInfo shareInfo = protoBuilder.share_info;
                if (shareInfo != null) {
                    mixStruct.shareInfo = shareInfo;
                }
                Integer num = protoBuilder.is_serial_mix;
                if (num != null) {
                    mixStruct.isSerialMix = num.intValue();
                }
                Integer num2 = protoBuilder.mix_pic_type;
                if (num2 != null) {
                    mixStruct.mixPicType = num2.intValue();
                }
                Integer num3 = protoBuilder.mix_type;
                if (num3 != null) {
                    mixStruct.mixType = num3.intValue();
                }
                Integer num4 = protoBuilder.enable_ad;
                if (num4 != null) {
                    mixStruct.enableAd = num4.intValue();
                }
                ChargeStrategyStruct chargeStrategyStruct = protoBuilder.charge_strategy;
                if (chargeStrategyStruct != null) {
                    mixStruct.chargeStrategy = chargeStrategyStruct;
                }
                MixChargeStruct mixChargeStruct = protoBuilder.charge_info;
                if (mixChargeStruct != null) {
                    mixStruct.chargeInfo = mixChargeStruct;
                }
                Integer num5 = protoBuilder.is_iaa;
                if (num5 != null) {
                    mixStruct.isIaa = num5.intValue();
                }
                Integer num6 = protoBuilder.disable_display;
                if (num6 != null) {
                    mixStruct.disableDisplay = num6.intValue();
                }
                List<Long> list = protoBuilder.paid_episodes;
                if (list != null) {
                    mixStruct.paidEpisodes = list;
                }
                Integer num7 = protoBuilder.inner_type;
                if (num7 != null) {
                    mixStruct.innerType = num7.intValue();
                }
                Integer num8 = protoBuilder.disable_display_inner;
                if (num8 != null) {
                    mixStruct.disableDisplayInner = num8;
                }
                return mixStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MixStruct mixStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, mix_id(mixStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, mix_name(mixStruct));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 3, cover_url(mixStruct));
        protoAdapter2.encodeWithTag(protoWriter, 4, icon_url(mixStruct));
        MixStatusStruct.ADAPTER.encodeWithTag(protoWriter, 5, status(mixStruct));
        MixStatisStruct.ADAPTER.encodeWithTag(protoWriter, 6, statis(mixStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, desc(mixStruct));
        User.ADAPTER.encodeWithTag(protoWriter, 8, author(mixStruct));
        protoAdapter.encodeWithTag(protoWriter, 9, extra(mixStruct));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 10, share_info(mixStruct));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        protoAdapter3.encodeWithTag(protoWriter, 11, is_serial_mix(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 12, mix_pic_type(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 13, mix_type(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 14, enable_ad(mixStruct));
        ChargeStrategyStruct.ADAPTER.encodeWithTag(protoWriter, 15, charge_strategy(mixStruct));
        MixChargeStruct.ADAPTER.encodeWithTag(protoWriter, 16, charge_info(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 17, is_iaa(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 18, disable_display(mixStruct));
        ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 19, paid_episodes(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 20, inner_type(mixStruct));
        protoAdapter3.encodeWithTag(protoWriter, 21, disable_display_inner(mixStruct));
    }
}
