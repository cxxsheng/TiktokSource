package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.util.List;

/* loaded from: classes2.dex */
public final class ProtobufNearbyCircleTipStructV2Adapter extends ProtoAdapter<NearbyCircleTipStruct> {

    public static final class ProtoBuilder {
        public String circle_copywriter;
        public String circle_title;
        public Long douyin_circle_id;
        public List<RelationLabelUser> relative_users = Internal.newMutableList();
    }

    public ProtobufNearbyCircleTipStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, NearbyCircleTipStruct.class);
    }

    public String circle_copywriter(NearbyCircleTipStruct nearbyCircleTipStruct) {
        return nearbyCircleTipStruct.circleCopyWriter;
    }

    public String circle_title(NearbyCircleTipStruct nearbyCircleTipStruct) {
        return nearbyCircleTipStruct.circleTitle;
    }

    public List<RelationLabelUser> relative_users(NearbyCircleTipStruct nearbyCircleTipStruct) {
        return nearbyCircleTipStruct.relativeUsers;
    }

    public Long douyin_circle_id(NearbyCircleTipStruct nearbyCircleTipStruct) {
        return Long.valueOf(nearbyCircleTipStruct.nearbyCircleId);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(NearbyCircleTipStruct nearbyCircleTipStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, douyin_circle_id(nearbyCircleTipStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, circle_title(nearbyCircleTipStruct)) + protoAdapter.encodedSizeWithTag(3, circle_copywriter(nearbyCircleTipStruct)) + RelationLabelUser.ADAPTER.asRepeated().encodedSizeWithTag(4, relative_users(nearbyCircleTipStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public NearbyCircleTipStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            protoReader.skip();
                        } else {
                            protoBuilder.relative_users.add(RelationLabelUser.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoBuilder.circle_copywriter = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.circle_title = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.douyin_circle_id = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        NearbyCircleTipStruct nearbyCircleTipStruct = new NearbyCircleTipStruct();
        Long l = protoBuilder.douyin_circle_id;
        if (l != null) {
            nearbyCircleTipStruct.nearbyCircleId = l.longValue();
        }
        String str = protoBuilder.circle_title;
        if (str != null) {
            nearbyCircleTipStruct.circleTitle = str;
        }
        String str2 = protoBuilder.circle_copywriter;
        if (str2 != null) {
            nearbyCircleTipStruct.circleCopyWriter = str2;
        }
        List<RelationLabelUser> list = protoBuilder.relative_users;
        if (list != null) {
            nearbyCircleTipStruct.relativeUsers = list;
        }
        return nearbyCircleTipStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, NearbyCircleTipStruct nearbyCircleTipStruct) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, douyin_circle_id(nearbyCircleTipStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, circle_title(nearbyCircleTipStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, circle_copywriter(nearbyCircleTipStruct));
        RelationLabelUser.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, relative_users(nearbyCircleTipStruct));
    }
}
