package com.ss.ugc.aweme;

import X.C1338690kpc;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes22.dex */
public final class ProtobufFlashMobInfoStructV2Adapter extends ProtoAdapter<FlashMobInfoStruct> {
    public ProtobufFlashMobInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, FlashMobInfoStruct.class);
    }

    public String commerce_hashtag_id(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.commerceHashtagId;
    }

    public String commerce_sticker_id(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.commerceStickerId;
    }

    public String config_right_button_schema(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.configRightButtonSchema;
    }

    public String count_str(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.countStr;
    }

    public UrlModel cover(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.cover;
    }

    public String creator_aweme_id(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.creatorAwemeId;
    }

    public String creator_nick_name(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.creatorNickName;
    }

    public String id(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.id;
    }

    public PitayaRedPacketStruct pitaya_red_packet_info(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.pitayaRedPacketInfo;
    }

    public String speak_id(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.speakId;
    }

    public String text(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.text;
    }

    public String type_extra(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.typeExtra;
    }

    public List<UrlModel> user_avatar_list(FlashMobInfoStruct flashMobInfoStruct) {
        return flashMobInfoStruct.userAvatarList;
    }

    public Long count(FlashMobInfoStruct flashMobInfoStruct) {
        return Long.valueOf(flashMobInfoStruct.count);
    }

    public Long creator_uid(FlashMobInfoStruct flashMobInfoStruct) {
        return Long.valueOf(flashMobInfoStruct.creatorUid);
    }

    public Boolean is_commerce_flashmob(FlashMobInfoStruct flashMobInfoStruct) {
        return Boolean.valueOf(flashMobInfoStruct.isCommerceFlashmob);
    }

    public Integer type(FlashMobInfoStruct flashMobInfoStruct) {
        return Integer.valueOf(flashMobInfoStruct.type);
    }

    public Boolean user_has_joined(FlashMobInfoStruct flashMobInfoStruct) {
        return Boolean.valueOf(flashMobInfoStruct.userHasJoined);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(FlashMobInfoStruct flashMobInfoStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, id(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(2, creator_nick_name(flashMobInfoStruct));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, creator_uid(flashMobInfoStruct));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.asRepeated().encodedSizeWithTag(4, user_avatar_list(flashMobInfoStruct)) + protoAdapter2.encodedSizeWithTag(5, count(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(6, count_str(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(7, text(flashMobInfoStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(8, type(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(9, creator_aweme_id(flashMobInfoStruct));
        ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(10, is_commerce_flashmob(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(11, commerce_hashtag_id(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(12, commerce_sticker_id(flashMobInfoStruct)) + protoAdapter3.encodedSizeWithTag(13, cover(flashMobInfoStruct)) + protoAdapter4.encodedSizeWithTag(14, user_has_joined(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(15, type_extra(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(16, speak_id(flashMobInfoStruct)) + PitayaRedPacketStruct.ADAPTER.encodedSizeWithTag(17, pitaya_red_packet_info(flashMobInfoStruct)) + protoAdapter.encodedSizeWithTag(18, config_right_button_schema(flashMobInfoStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public FlashMobInfoStruct decode(ProtoReader protoReader) {
        C1338690kpc c1338690kpc = new C1338690kpc();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1338690kpc.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c1338690kpc.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c1338690kpc.LIZJ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 4:
                        c1338690kpc.LIZLLL.add(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 5:
                        c1338690kpc.LJ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        c1338690kpc.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        c1338690kpc.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        c1338690kpc.LJII = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        c1338690kpc.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        c1338690kpc.LJIIIZ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 11:
                        c1338690kpc.LJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        c1338690kpc.LJIIJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        c1338690kpc.LJIIL = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 14:
                        c1338690kpc.LJIILIIL = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 15:
                        c1338690kpc.LJIILJJIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 16:
                        c1338690kpc.LJIILL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        c1338690kpc.LJIILLIIL = PitayaRedPacketStruct.ADAPTER.decode(protoReader);
                        break;
                    case 18:
                        c1338690kpc.LJIIZILJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                FlashMobInfoStruct flashMobInfoStruct = new FlashMobInfoStruct();
                String str = c1338690kpc.LIZ;
                if (str != null) {
                    flashMobInfoStruct.id = str;
                }
                String str2 = c1338690kpc.LIZIZ;
                if (str2 != null) {
                    flashMobInfoStruct.creatorNickName = str2;
                }
                Long l = c1338690kpc.LIZJ;
                if (l != null) {
                    flashMobInfoStruct.creatorUid = l.longValue();
                }
                List<UrlModel> list = c1338690kpc.LIZLLL;
                if (list != null) {
                    flashMobInfoStruct.userAvatarList = list;
                }
                Long l2 = c1338690kpc.LJ;
                if (l2 != null) {
                    flashMobInfoStruct.count = l2.longValue();
                }
                String str3 = c1338690kpc.LJFF;
                if (str3 != null) {
                    flashMobInfoStruct.countStr = str3;
                }
                String str4 = c1338690kpc.LJI;
                if (str4 != null) {
                    flashMobInfoStruct.text = str4;
                }
                Integer num = c1338690kpc.LJII;
                if (num != null) {
                    flashMobInfoStruct.type = num.intValue();
                }
                String str5 = c1338690kpc.LJIIIIZZ;
                if (str5 != null) {
                    flashMobInfoStruct.creatorAwemeId = str5;
                }
                Boolean bool = c1338690kpc.LJIIIZ;
                if (bool != null) {
                    flashMobInfoStruct.isCommerceFlashmob = bool.booleanValue();
                }
                String str6 = c1338690kpc.LJIIJ;
                if (str6 != null) {
                    flashMobInfoStruct.commerceHashtagId = str6;
                }
                String str7 = c1338690kpc.LJIIJJI;
                if (str7 != null) {
                    flashMobInfoStruct.commerceStickerId = str7;
                }
                UrlModel urlModel = c1338690kpc.LJIIL;
                if (urlModel != null) {
                    flashMobInfoStruct.cover = urlModel;
                }
                Boolean bool2 = c1338690kpc.LJIILIIL;
                if (bool2 != null) {
                    flashMobInfoStruct.userHasJoined = bool2.booleanValue();
                }
                String str8 = c1338690kpc.LJIILJJIL;
                if (str8 != null) {
                    flashMobInfoStruct.typeExtra = str8;
                }
                String str9 = c1338690kpc.LJIILL;
                if (str9 != null) {
                    flashMobInfoStruct.speakId = str9;
                }
                PitayaRedPacketStruct pitayaRedPacketStruct = c1338690kpc.LJIILLIIL;
                if (pitayaRedPacketStruct != null) {
                    flashMobInfoStruct.pitayaRedPacketInfo = pitayaRedPacketStruct;
                }
                String str10 = c1338690kpc.LJIIZILJ;
                if (str10 != null) {
                    flashMobInfoStruct.configRightButtonSchema = str10;
                }
                return flashMobInfoStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, FlashMobInfoStruct flashMobInfoStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, id(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, creator_nick_name(flashMobInfoStruct));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 3, creator_uid(flashMobInfoStruct));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        protoAdapter3.asRepeated().encodeWithTag(protoWriter, 4, user_avatar_list(flashMobInfoStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, count(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, count_str(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, text(flashMobInfoStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, type(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 9, creator_aweme_id(flashMobInfoStruct));
        ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
        protoAdapter4.encodeWithTag(protoWriter, 10, is_commerce_flashmob(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 11, commerce_hashtag_id(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 12, commerce_sticker_id(flashMobInfoStruct));
        protoAdapter3.encodeWithTag(protoWriter, 13, cover(flashMobInfoStruct));
        protoAdapter4.encodeWithTag(protoWriter, 14, user_has_joined(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 15, type_extra(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 16, speak_id(flashMobInfoStruct));
        PitayaRedPacketStruct.ADAPTER.encodeWithTag(protoWriter, 17, pitaya_red_packet_info(flashMobInfoStruct));
        protoAdapter.encodeWithTag(protoWriter, 18, config_right_button_schema(flashMobInfoStruct));
    }
}
