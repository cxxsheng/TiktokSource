package com.ss.ugc.aweme;

import X.C1I6U;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes49.dex */
public final class ProtobufNearbyTabBubbleStructV2Adapter extends ProtoAdapter<NearbyBubbleStruct> {
    public ProtobufNearbyTabBubbleStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, NearbyBubbleStruct.class);
    }

    public String bubble_after_search_mob(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.bubbleAfterSearchMob;
    }

    public UrlModel bubble_icon_url(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.bubbleIconUrl;
    }

    public UrlModel bubble_img_url(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.bubbleImgUrl;
    }

    public String dot_text(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.dotText;
    }

    public String extra(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.extra;
    }

    public String festival_name(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.festivalName;
    }

    public String guide_dsl(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.guideDsl;
    }

    public List<Integer> life_bubble_show_condition(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.lifeBubbleShowCondition;
    }

    public String nearby_diamond_message(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.nearbyDiamondMessage;
    }

    public String nearby_tab_bubble_message(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.nearbyTabBubbleMessage;
    }

    public String nearby_tab_bubble_mob_extra(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.nearbyTabBubbleMobExtra;
    }

    public String nearby_tab_bubble_moment(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.nearbyTabBubbleMoment;
    }

    public String nearby_tab_bubble_text(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.nearbyTabBubbleText;
    }

    public Integer nearby_tab_bubble_type(NearbyBubbleStruct nearbyBubbleStruct) {
        return nearbyBubbleStruct.nearbyTabBubbleType;
    }

    public Integer bubble_attribute(NearbyBubbleStruct nearbyBubbleStruct) {
        return Integer.valueOf(nearbyBubbleStruct.bubbleAttribute);
    }

    public Integer bubble_img_type(NearbyBubbleStruct nearbyBubbleStruct) {
        return Integer.valueOf(nearbyBubbleStruct.bubbleImgType);
    }

    public Integer day_frequency(NearbyBubbleStruct nearbyBubbleStruct) {
        return Integer.valueOf(nearbyBubbleStruct.dayFrequency);
    }

    public Integer dot_style(NearbyBubbleStruct nearbyBubbleStruct) {
        return Integer.valueOf(nearbyBubbleStruct.dotStyle);
    }

    public Long end_time(NearbyBubbleStruct nearbyBubbleStruct) {
        return Long.valueOf(nearbyBubbleStruct.endTime);
    }

    public Integer frequency(NearbyBubbleStruct nearbyBubbleStruct) {
        return Integer.valueOf(nearbyBubbleStruct.frequency);
    }

    public Long start_time(NearbyBubbleStruct nearbyBubbleStruct) {
        return Long.valueOf(nearbyBubbleStruct.startTime);
    }

    public Integer style(NearbyBubbleStruct nearbyBubbleStruct) {
        return Integer.valueOf(nearbyBubbleStruct.style);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(NearbyBubbleStruct nearbyBubbleStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, nearby_tab_bubble_text(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(2, nearby_tab_bubble_message(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(3, nearby_diamond_message(nearbyBubbleStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, nearby_tab_bubble_type(nearbyBubbleStruct)) + protoAdapter2.asRepeated().encodedSizeWithTag(5, life_bubble_show_condition(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(7, nearby_tab_bubble_mob_extra(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(8, bubble_after_search_mob(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(9, nearby_tab_bubble_moment(nearbyBubbleStruct));
        ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(10, start_time(nearbyBubbleStruct)) + protoAdapter3.encodedSizeWithTag(11, end_time(nearbyBubbleStruct)) + protoAdapter2.encodedSizeWithTag(12, frequency(nearbyBubbleStruct)) + protoAdapter2.encodedSizeWithTag(13, day_frequency(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(14, festival_name(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(15, extra(nearbyBubbleStruct)) + protoAdapter2.encodedSizeWithTag(16, bubble_attribute(nearbyBubbleStruct)) + protoAdapter2.encodedSizeWithTag(17, style(nearbyBubbleStruct));
        ProtoAdapter<UrlModel> protoAdapter4 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(18, bubble_img_url(nearbyBubbleStruct)) + protoAdapter2.encodedSizeWithTag(19, bubble_img_type(nearbyBubbleStruct)) + protoAdapter4.encodedSizeWithTag(20, bubble_icon_url(nearbyBubbleStruct)) + protoAdapter2.encodedSizeWithTag(21, dot_style(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(22, dot_text(nearbyBubbleStruct)) + protoAdapter.encodedSizeWithTag(23, guide_dsl(nearbyBubbleStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public NearbyBubbleStruct decode(ProtoReader protoReader) {
        C1I6U c1i6u = new C1I6U();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1i6u.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c1i6u.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c1i6u.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c1i6u.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        c1i6u.LJ.add(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 6:
                    default:
                        protoReader.skip();
                        break;
                    case 7:
                        c1i6u.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        c1i6u.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        c1i6u.LJII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        c1i6u.LJIIIIZZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 11:
                        c1i6u.LJIIIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 12:
                        c1i6u.LJIIJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 13:
                        c1i6u.LJIIJJI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        c1i6u.LJIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        c1i6u.LJIILIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 16:
                        c1i6u.LJIILJJIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        c1i6u.LJIILL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 18:
                        c1i6u.LJIILLIIL = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 19:
                        c1i6u.LJIIZILJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 20:
                        c1i6u.LJIJ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 21:
                        c1i6u.LJIJI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        c1i6u.LJIJJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        c1i6u.LJIJJLI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                NearbyBubbleStruct nearbyBubbleStruct = new NearbyBubbleStruct();
                String str = c1i6u.LIZ;
                if (str != null) {
                    nearbyBubbleStruct.nearbyTabBubbleText = str;
                }
                String str2 = c1i6u.LIZIZ;
                if (str2 != null) {
                    nearbyBubbleStruct.nearbyTabBubbleMessage = str2;
                }
                String str3 = c1i6u.LIZJ;
                if (str3 != null) {
                    nearbyBubbleStruct.nearbyDiamondMessage = str3;
                }
                Integer num = c1i6u.LIZLLL;
                if (num != null) {
                    nearbyBubbleStruct.nearbyTabBubbleType = num;
                }
                List<Integer> list = c1i6u.LJ;
                if (list != null) {
                    nearbyBubbleStruct.lifeBubbleShowCondition = list;
                }
                String str4 = c1i6u.LJFF;
                if (str4 != null) {
                    nearbyBubbleStruct.nearbyTabBubbleMobExtra = str4;
                }
                String str5 = c1i6u.LJI;
                if (str5 != null) {
                    nearbyBubbleStruct.bubbleAfterSearchMob = str5;
                }
                String str6 = c1i6u.LJII;
                if (str6 != null) {
                    nearbyBubbleStruct.nearbyTabBubbleMoment = str6;
                }
                Long l = c1i6u.LJIIIIZZ;
                if (l != null) {
                    nearbyBubbleStruct.startTime = l.longValue();
                }
                Long l2 = c1i6u.LJIIIZ;
                if (l2 != null) {
                    nearbyBubbleStruct.endTime = l2.longValue();
                }
                Integer num2 = c1i6u.LJIIJ;
                if (num2 != null) {
                    nearbyBubbleStruct.frequency = num2.intValue();
                }
                Integer num3 = c1i6u.LJIIJJI;
                if (num3 != null) {
                    nearbyBubbleStruct.dayFrequency = num3.intValue();
                }
                String str7 = c1i6u.LJIIL;
                if (str7 != null) {
                    nearbyBubbleStruct.festivalName = str7;
                }
                String str8 = c1i6u.LJIILIIL;
                if (str8 != null) {
                    nearbyBubbleStruct.extra = str8;
                }
                Integer num4 = c1i6u.LJIILJJIL;
                if (num4 != null) {
                    nearbyBubbleStruct.bubbleAttribute = num4.intValue();
                }
                Integer num5 = c1i6u.LJIILL;
                if (num5 != null) {
                    nearbyBubbleStruct.style = num5.intValue();
                }
                UrlModel urlModel = c1i6u.LJIILLIIL;
                if (urlModel != null) {
                    nearbyBubbleStruct.bubbleImgUrl = urlModel;
                }
                Integer num6 = c1i6u.LJIIZILJ;
                if (num6 != null) {
                    nearbyBubbleStruct.bubbleImgType = num6.intValue();
                }
                UrlModel urlModel2 = c1i6u.LJIJ;
                if (urlModel2 != null) {
                    nearbyBubbleStruct.bubbleIconUrl = urlModel2;
                }
                Integer num7 = c1i6u.LJIJI;
                if (num7 != null) {
                    nearbyBubbleStruct.dotStyle = num7.intValue();
                }
                String str9 = c1i6u.LJIJJ;
                if (str9 != null) {
                    nearbyBubbleStruct.dotText = str9;
                }
                String str10 = c1i6u.LJIJJLI;
                if (str10 != null) {
                    nearbyBubbleStruct.guideDsl = str10;
                }
                return nearbyBubbleStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, NearbyBubbleStruct nearbyBubbleStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, nearby_tab_bubble_text(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, nearby_tab_bubble_message(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, nearby_diamond_message(nearbyBubbleStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 4, nearby_tab_bubble_type(nearbyBubbleStruct));
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 5, life_bubble_show_condition(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, nearby_tab_bubble_mob_extra(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, bubble_after_search_mob(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 9, nearby_tab_bubble_moment(nearbyBubbleStruct));
        ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
        protoAdapter3.encodeWithTag(protoWriter, 10, start_time(nearbyBubbleStruct));
        protoAdapter3.encodeWithTag(protoWriter, 11, end_time(nearbyBubbleStruct));
        protoAdapter2.encodeWithTag(protoWriter, 12, frequency(nearbyBubbleStruct));
        protoAdapter2.encodeWithTag(protoWriter, 13, day_frequency(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 14, festival_name(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 15, extra(nearbyBubbleStruct));
        protoAdapter2.encodeWithTag(protoWriter, 16, bubble_attribute(nearbyBubbleStruct));
        protoAdapter2.encodeWithTag(protoWriter, 17, style(nearbyBubbleStruct));
        ProtoAdapter<UrlModel> protoAdapter4 = UrlModel.ADAPTER;
        protoAdapter4.encodeWithTag(protoWriter, 18, bubble_img_url(nearbyBubbleStruct));
        protoAdapter2.encodeWithTag(protoWriter, 19, bubble_img_type(nearbyBubbleStruct));
        protoAdapter4.encodeWithTag(protoWriter, 20, bubble_icon_url(nearbyBubbleStruct));
        protoAdapter2.encodeWithTag(protoWriter, 21, dot_style(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 22, dot_text(nearbyBubbleStruct));
        protoAdapter.encodeWithTag(protoWriter, 23, guide_dsl(nearbyBubbleStruct));
    }
}
