package com.ss.android.ugc.aweme.feed.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;

/* loaded from: classes2.dex */
public final class ProtobufWebcastRoomFeedCellStructV2Adapter extends ProtoAdapter<RoomFeedCellStruct> {

    public static final class ProtoBuilder {
        public String distance;
        public FansStruct fans_struct;
        public UrlModel icon;
        public String rawdata;
        public LiveRoomStruct room;
        public String tag;
        public Long tag_id;
        public Integer type;
    }

    public ProtobufWebcastRoomFeedCellStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, RoomFeedCellStruct.class);
    }

    public String distance(RoomFeedCellStruct roomFeedCellStruct) {
        return roomFeedCellStruct.distance;
    }

    public FansStruct fans_struct(RoomFeedCellStruct roomFeedCellStruct) {
        return roomFeedCellStruct.mFansStruct;
    }

    public UrlModel icon(RoomFeedCellStruct roomFeedCellStruct) {
        return roomFeedCellStruct.icon;
    }

    public LiveRoomStruct room(RoomFeedCellStruct roomFeedCellStruct) {
        return roomFeedCellStruct.room;
    }

    public String tag(RoomFeedCellStruct roomFeedCellStruct) {
        return roomFeedCellStruct.tag;
    }

    public Long tag_id(RoomFeedCellStruct roomFeedCellStruct) {
        return Long.valueOf(roomFeedCellStruct.tagId);
    }

    public Integer type(RoomFeedCellStruct roomFeedCellStruct) {
        return Integer.valueOf(roomFeedCellStruct.type);
    }

    public String rawdata(RoomFeedCellStruct roomFeedCellStruct) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), roomFeedCellStruct.rawRoom);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(RoomFeedCellStruct roomFeedCellStruct) {
        int iEncodedSizeWithTag = LiveRoomStruct.ADAPTER.encodedSizeWithTag(1, room(roomFeedCellStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(2, type(roomFeedCellStruct)) + FansStruct.ADAPTER.encodedSizeWithTag(3, fans_struct(roomFeedCellStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, tag(roomFeedCellStruct)) + ProtoAdapter.INT64.encodedSizeWithTag(5, tag_id(roomFeedCellStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(6, icon(roomFeedCellStruct)) + protoAdapter.encodedSizeWithTag(7, distance(roomFeedCellStruct)) + protoAdapter.encodedSizeWithTag(8, rawdata(roomFeedCellStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public RoomFeedCellStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.room = LiveRoomStruct.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.fans_struct = FansStruct.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.tag = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.tag_id = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.icon = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.distance = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.rawdata = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                RoomFeedCellStruct roomFeedCellStruct = new RoomFeedCellStruct();
                LiveRoomStruct liveRoomStruct = protoBuilder.room;
                if (liveRoomStruct != null) {
                    roomFeedCellStruct.room = liveRoomStruct;
                }
                Integer num = protoBuilder.type;
                if (num != null) {
                    roomFeedCellStruct.type = num.intValue();
                }
                FansStruct fansStruct = protoBuilder.fans_struct;
                if (fansStruct != null) {
                    roomFeedCellStruct.mFansStruct = fansStruct;
                }
                String str = protoBuilder.tag;
                if (str != null) {
                    roomFeedCellStruct.tag = str;
                }
                Long l = protoBuilder.tag_id;
                if (l != null) {
                    roomFeedCellStruct.tagId = l.longValue();
                }
                UrlModel urlModel = protoBuilder.icon;
                if (urlModel != null) {
                    roomFeedCellStruct.icon = urlModel;
                }
                String str2 = protoBuilder.distance;
                if (str2 != null) {
                    roomFeedCellStruct.distance = str2;
                }
                if (protoBuilder.rawdata != null) {
                    roomFeedCellStruct.rawRoom = (IRoom) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), protoBuilder.rawdata, Room.class);
                }
                return roomFeedCellStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, RoomFeedCellStruct roomFeedCellStruct) {
        LiveRoomStruct.ADAPTER.encodeWithTag(protoWriter, 1, room(roomFeedCellStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, type(roomFeedCellStruct));
        FansStruct.ADAPTER.encodeWithTag(protoWriter, 3, fans_struct(roomFeedCellStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 4, tag(roomFeedCellStruct));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, tag_id(roomFeedCellStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 6, icon(roomFeedCellStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, distance(roomFeedCellStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, rawdata(roomFeedCellStruct));
    }
}
