package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.SimpleUserStruct;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ProtobufHotsearchSprintStructV2Adapter extends ProtoAdapter<HotSearchSprintStruct> {

    public static final class ProtoBuilder {
        public List<SimpleUserStruct> followers = Internal.newMutableList();
        public Integer sprint;
    }

    public ProtobufHotsearchSprintStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotSearchSprintStruct.class);
    }

    public Integer sprint(HotSearchSprintStruct hotSearchSprintStruct) {
        return Integer.valueOf(hotSearchSprintStruct.sprint);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotSearchSprintStruct hotSearchSprintStruct) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, sprint(hotSearchSprintStruct)) + SimpleUserStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, followers(hotSearchSprintStruct));
    }

    public List<SimpleUserStruct> followers(HotSearchSprintStruct hotSearchSprintStruct) {
        ArrayList arrayList = new ArrayList();
        if (hotSearchSprintStruct.hitRankPeoples == null) {
            return arrayList;
        }
        for (int i = 0; i < hotSearchSprintStruct.hitRankPeoples.size(); i++) {
            arrayList.add(GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), hotSearchSprintStruct.hitRankPeoples.get(i)), SimpleUserStruct.class));
        }
        return arrayList;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotSearchSprintStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    protoReader.skip();
                } else {
                    protoBuilder.followers.add(SimpleUserStruct.ADAPTER.decode(protoReader));
                }
            } else {
                protoBuilder.sprint = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        HotSearchSprintStruct hotSearchSprintStruct = new HotSearchSprintStruct();
        Integer num = protoBuilder.sprint;
        if (num != null) {
            hotSearchSprintStruct.sprint = num.intValue();
        }
        if (protoBuilder.followers != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < protoBuilder.followers.size(); i++) {
                arrayList.add(GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.followers.get(i)), User.class));
            }
            hotSearchSprintStruct.hitRankPeoples = arrayList;
        }
        return hotSearchSprintStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotSearchSprintStruct hotSearchSprintStruct) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, sprint(hotSearchSprintStruct));
        SimpleUserStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, followers(hotSearchSprintStruct));
    }
}
