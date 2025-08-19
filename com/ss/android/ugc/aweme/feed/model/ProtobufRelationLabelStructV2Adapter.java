package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;

/* loaded from: classes2.dex */
public final class ProtobufRelationLabelStructV2Adapter extends ProtoAdapter<RelationLabelNew> {

    public static final class ProtoBuilder {
        public String extra;
        public Integer type;
        public List<RelationLabelUser> user_list = Internal.newMutableList();
    }

    public ProtobufRelationLabelStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, RelationLabelNew.class);
    }

    public Integer type(RelationLabelNew relationLabelNew) {
        return relationLabelNew.type;
    }

    public List<RelationLabelUser> user_list(RelationLabelNew relationLabelNew) {
        return relationLabelNew.userList;
    }

    public String extra(RelationLabelNew relationLabelNew) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), relationLabelNew.extra);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(RelationLabelNew relationLabelNew) {
        return RelationLabelUser.ADAPTER.asRepeated().encodedSizeWithTag(1, user_list(relationLabelNew)) + ProtoAdapter.INT32.encodedSizeWithTag(2, type(relationLabelNew)) + ProtoAdapter.STRING.encodedSizeWithTag(3, extra(relationLabelNew));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public RelationLabelNew decode(ProtoReader protoReader) {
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
                        protoReader.skip();
                    } else {
                        protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.user_list.add(RelationLabelUser.ADAPTER.decode(protoReader));
            }
        }
        protoReader.endMessage(jBeginMessage);
        RelationLabelNew relationLabelNew = new RelationLabelNew();
        List<RelationLabelUser> list = protoBuilder.user_list;
        if (list != null) {
            relationLabelNew.userList = list;
        }
        Integer num = protoBuilder.type;
        if (num != null) {
            relationLabelNew.type = num;
        }
        if (protoBuilder.extra != null) {
            relationLabelNew.extra = (RelationLabelExtra) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), protoBuilder.extra, RelationLabelExtra.class);
        }
        return relationLabelNew;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, RelationLabelNew relationLabelNew) {
        RelationLabelUser.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, user_list(relationLabelNew));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, type(relationLabelNew));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, extra(relationLabelNew));
    }
}
