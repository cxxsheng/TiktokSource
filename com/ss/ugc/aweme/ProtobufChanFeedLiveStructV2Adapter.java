package com.ss.ugc.aweme;

import X.C1700710uFW;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.GsonProvider;

/* loaded from: classes28.dex */
public final class ProtobufChanFeedLiveStructV2Adapter extends ProtoAdapter<ChanFeedLiveStruct> {
    public ProtobufChanFeedLiveStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ChanFeedLiveStruct.class);
    }

    public UrlModel cover(ChanFeedLiveStruct chanFeedLiveStruct) {
        return chanFeedLiveStruct.cover;
    }

    public String ticket_schema(ChanFeedLiveStruct chanFeedLiveStruct) {
        return chanFeedLiveStruct.ticketSchema;
    }

    public String title(ChanFeedLiveStruct chanFeedLiveStruct) {
        return chanFeedLiveStruct.title;
    }

    public Long appointment_id(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.appointmentId);
    }

    public Boolean has_subscribed(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Boolean.valueOf(chanFeedLiveStruct.hasSubscribed);
    }

    public Boolean is_vs(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Boolean.valueOf(chanFeedLiveStruct.isVs);
    }

    public Long live_start_time(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.liveStartTime);
    }

    public Long live_status(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.liveStatus);
    }

    public Long paid_right(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.paidRight);
    }

    public Long paid_type(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.paidType);
    }

    public Long parent_ticket_id(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.parentTicketId);
    }

    public Long ticket_id(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.ticketId);
    }

    public Long user_id(ChanFeedLiveStruct chanFeedLiveStruct) {
        return Long.valueOf(chanFeedLiveStruct.userId);
    }

    public String replay(ChanFeedLiveStruct chanFeedLiveStruct) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), chanFeedLiveStruct.replay);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ChanFeedLiveStruct chanFeedLiveStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, live_status(chanFeedLiveStruct));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, replay(chanFeedLiveStruct)) + protoAdapter2.encodedSizeWithTag(3, title(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(4, live_start_time(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(5, appointment_id(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(6, user_id(chanFeedLiveStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(7, cover(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(8, paid_type(chanFeedLiveStruct));
        ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(9, has_subscribed(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(10, ticket_id(chanFeedLiveStruct)) + protoAdapter2.encodedSizeWithTag(11, ticket_schema(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(12, paid_right(chanFeedLiveStruct)) + protoAdapter3.encodedSizeWithTag(13, is_vs(chanFeedLiveStruct)) + protoAdapter.encodedSizeWithTag(14, parent_ticket_id(chanFeedLiveStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ChanFeedLiveStruct decode(ProtoReader protoReader) {
        C1700710uFW c1700710uFW = new C1700710uFW();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1700710uFW.LIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        c1700710uFW.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c1700710uFW.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c1700710uFW.LIZLLL = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 5:
                        c1700710uFW.LJ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        c1700710uFW.LJFF = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        c1700710uFW.LJI = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        c1700710uFW.LJII = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 9:
                        c1700710uFW.LJIIIIZZ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 10:
                        c1700710uFW.LJIIIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 11:
                        c1700710uFW.LJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        c1700710uFW.LJIIJJI = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 13:
                        c1700710uFW.LJIIL = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 14:
                        c1700710uFW.LJIILIIL = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                ChanFeedLiveStruct chanFeedLiveStruct = new ChanFeedLiveStruct();
                Long l = c1700710uFW.LIZ;
                if (l != null) {
                    chanFeedLiveStruct.liveStatus = l.longValue();
                }
                if (c1700710uFW.LIZIZ != null) {
                    chanFeedLiveStruct.replay = (Episode) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), c1700710uFW.LIZIZ, Episode.class);
                }
                String str = c1700710uFW.LIZJ;
                if (str != null) {
                    chanFeedLiveStruct.title = str;
                }
                Long l2 = c1700710uFW.LIZLLL;
                if (l2 != null) {
                    chanFeedLiveStruct.liveStartTime = l2.longValue();
                }
                Long l3 = c1700710uFW.LJ;
                if (l3 != null) {
                    chanFeedLiveStruct.appointmentId = l3.longValue();
                }
                Long l4 = c1700710uFW.LJFF;
                if (l4 != null) {
                    chanFeedLiveStruct.userId = l4.longValue();
                }
                UrlModel urlModel = c1700710uFW.LJI;
                if (urlModel != null) {
                    chanFeedLiveStruct.cover = urlModel;
                }
                Long l5 = c1700710uFW.LJII;
                if (l5 != null) {
                    chanFeedLiveStruct.paidType = l5.longValue();
                }
                Boolean bool = c1700710uFW.LJIIIIZZ;
                if (bool != null) {
                    chanFeedLiveStruct.hasSubscribed = bool.booleanValue();
                }
                Long l6 = c1700710uFW.LJIIIZ;
                if (l6 != null) {
                    chanFeedLiveStruct.ticketId = l6.longValue();
                }
                String str2 = c1700710uFW.LJIIJ;
                if (str2 != null) {
                    chanFeedLiveStruct.ticketSchema = str2;
                }
                Long l7 = c1700710uFW.LJIIJJI;
                if (l7 != null) {
                    chanFeedLiveStruct.paidRight = l7.longValue();
                }
                Boolean bool2 = c1700710uFW.LJIIL;
                if (bool2 != null) {
                    chanFeedLiveStruct.isVs = bool2.booleanValue();
                }
                Long l8 = c1700710uFW.LJIILIIL;
                if (l8 != null) {
                    chanFeedLiveStruct.parentTicketId = l8.longValue();
                }
                return chanFeedLiveStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ChanFeedLiveStruct chanFeedLiveStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, live_status(chanFeedLiveStruct));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 2, replay(chanFeedLiveStruct));
        protoAdapter2.encodeWithTag(protoWriter, 3, title(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, live_start_time(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, appointment_id(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, user_id(chanFeedLiveStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 7, cover(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, paid_type(chanFeedLiveStruct));
        ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
        protoAdapter3.encodeWithTag(protoWriter, 9, has_subscribed(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 10, ticket_id(chanFeedLiveStruct));
        protoAdapter2.encodeWithTag(protoWriter, 11, ticket_schema(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 12, paid_right(chanFeedLiveStruct));
        protoAdapter3.encodeWithTag(protoWriter, 13, is_vs(chanFeedLiveStruct));
        protoAdapter.encodeWithTag(protoWriter, 14, parent_ticket_id(chanFeedLiveStruct));
    }
}
