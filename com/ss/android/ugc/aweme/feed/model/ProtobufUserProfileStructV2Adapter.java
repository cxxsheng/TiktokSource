package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufUserProfileStructV2Adapter extends ProtoAdapter<UserProfileInitInfo> {

    public static final class ProtoBuilder {
        public Double head_model_score;
    }

    public ProtobufUserProfileStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, UserProfileInitInfo.class);
    }

    public Double head_model_score(UserProfileInitInfo userProfileInitInfo) {
        return Double.valueOf(userProfileInitInfo.headModelScore);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(UserProfileInitInfo userProfileInitInfo) {
        return ProtoAdapter.DOUBLE.encodedSizeWithTag(1, head_model_score(userProfileInitInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public UserProfileInitInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                protoReader.skip();
            } else {
                protoBuilder.head_model_score = ProtoAdapter.DOUBLE.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        UserProfileInitInfo userProfileInitInfo = new UserProfileInitInfo();
        Double d = protoBuilder.head_model_score;
        if (d != null) {
            userProfileInitInfo.headModelScore = d.doubleValue();
        }
        return userProfileInitInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, UserProfileInitInfo userProfileInitInfo) {
        ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 1, head_model_score(userProfileInitInfo));
    }
}
