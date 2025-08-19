package com.ss.android.ugc.aweme.sticker.data;

import X.C1675820tbN;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes28.dex */
public final class ProtobufLivePreviewStructV2Adapter extends ProtoAdapter<LiveNoticeStruct> {
    public ProtobufLivePreviewStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LiveNoticeStruct.class);
    }

    public String promotion_detail(LiveNoticeStruct liveNoticeStruct) {
        return liveNoticeStruct.promotionDetail;
    }

    public List<Long> promotion_ids(LiveNoticeStruct liveNoticeStruct) {
        return liveNoticeStruct.promotionIds;
    }

    public String sticker_extra_info(LiveNoticeStruct liveNoticeStruct) {
        return liveNoticeStruct.stickerExtraInfo;
    }

    public Long appointment_id(LiveNoticeStruct liveNoticeStruct) {
        return Long.valueOf(liveNoticeStruct.appointmentId);
    }

    public Boolean has_clicked_btn(LiveNoticeStruct liveNoticeStruct) {
        return Boolean.valueOf(liveNoticeStruct.hasSubscribe);
    }

    public Boolean is_show_btn(LiveNoticeStruct liveNoticeStruct) {
        return Boolean.valueOf(liveNoticeStruct.canSubscribe);
    }

    public Long live_start_time(LiveNoticeStruct liveNoticeStruct) {
        return Long.valueOf(liveNoticeStruct.liveStartTime);
    }

    public Long room_id(LiveNoticeStruct liveNoticeStruct) {
        return Long.valueOf(liveNoticeStruct.roomId);
    }

    public Integer status(LiveNoticeStruct liveNoticeStruct) {
        return Integer.valueOf(liveNoticeStruct.status);
    }

    public Integer type(LiveNoticeStruct liveNoticeStruct) {
        return Integer.valueOf(liveNoticeStruct.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LiveNoticeStruct liveNoticeStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, live_start_time(liveNoticeStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, status(liveNoticeStruct));
        ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, is_show_btn(liveNoticeStruct)) + protoAdapter3.encodedSizeWithTag(5, has_clicked_btn(liveNoticeStruct)) + protoAdapter.encodedSizeWithTag(6, room_id(liveNoticeStruct)) + protoAdapter2.encodedSizeWithTag(7, type(liveNoticeStruct)) + protoAdapter.encodedSizeWithTag(8, appointment_id(liveNoticeStruct)) + protoAdapter.asRepeated().encodedSizeWithTag(9, promotion_ids(liveNoticeStruct));
        ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(10, promotion_detail(liveNoticeStruct)) + protoAdapter4.encodedSizeWithTag(11, sticker_extra_info(liveNoticeStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LiveNoticeStruct decode(ProtoReader protoReader) {
        C1675820tbN c1675820tbN = new C1675820tbN();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1675820tbN.LIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                    default:
                        protoReader.skip();
                        break;
                    case 3:
                        c1675820tbN.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        c1675820tbN.LIZJ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 5:
                        c1675820tbN.LIZLLL = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 6:
                        c1675820tbN.LJ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        c1675820tbN.LJFF = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        c1675820tbN.LJI = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 9:
                        c1675820tbN.LJII.add(ProtoAdapter.INT64.decode(protoReader));
                        break;
                    case 10:
                        c1675820tbN.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        c1675820tbN.LJIIIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                LiveNoticeStruct liveNoticeStruct = new LiveNoticeStruct();
                Long l = c1675820tbN.LIZ;
                if (l != null) {
                    liveNoticeStruct.liveStartTime = l.longValue();
                }
                Integer num = c1675820tbN.LIZIZ;
                if (num != null) {
                    liveNoticeStruct.status = num.intValue();
                }
                Boolean bool = c1675820tbN.LIZJ;
                if (bool != null) {
                    liveNoticeStruct.canSubscribe = bool.booleanValue();
                }
                Boolean bool2 = c1675820tbN.LIZLLL;
                if (bool2 != null) {
                    liveNoticeStruct.hasSubscribe = bool2.booleanValue();
                }
                Long l2 = c1675820tbN.LJ;
                if (l2 != null) {
                    liveNoticeStruct.roomId = l2.longValue();
                }
                Integer num2 = c1675820tbN.LJFF;
                if (num2 != null) {
                    liveNoticeStruct.type = num2.intValue();
                }
                Long l3 = c1675820tbN.LJI;
                if (l3 != null) {
                    liveNoticeStruct.appointmentId = l3.longValue();
                }
                List<Long> list = c1675820tbN.LJII;
                if (list != null) {
                    liveNoticeStruct.promotionIds = list;
                }
                String str = c1675820tbN.LJIIIIZZ;
                if (str != null) {
                    liveNoticeStruct.promotionDetail = str;
                }
                String str2 = c1675820tbN.LJIIIZ;
                if (str2 != null) {
                    liveNoticeStruct.stickerExtraInfo = str2;
                }
                return liveNoticeStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LiveNoticeStruct liveNoticeStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, live_start_time(liveNoticeStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, status(liveNoticeStruct));
        ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
        protoAdapter3.encodeWithTag(protoWriter, 4, is_show_btn(liveNoticeStruct));
        protoAdapter3.encodeWithTag(protoWriter, 5, has_clicked_btn(liveNoticeStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, room_id(liveNoticeStruct));
        protoAdapter2.encodeWithTag(protoWriter, 7, type(liveNoticeStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, appointment_id(liveNoticeStruct));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 9, promotion_ids(liveNoticeStruct));
        ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
        protoAdapter4.encodeWithTag(protoWriter, 10, promotion_detail(liveNoticeStruct));
        protoAdapter4.encodeWithTag(protoWriter, 11, sticker_extra_info(liveNoticeStruct));
    }
}
