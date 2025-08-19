package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes22.dex */
public final class ProtobufIconButtonStructV2Adapter extends ProtoAdapter<ChallengeTransform> {

    public static final class ProtoBuilder {
        public String action;
        public UrlModel icon;
        public String text;
    }

    public ProtobufIconButtonStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ChallengeTransform.class);
    }

    public String action(ChallengeTransform challengeTransform) {
        return challengeTransform.action;
    }

    public UrlModel icon(ChallengeTransform challengeTransform) {
        return challengeTransform.iconUrlModel;
    }

    public String text(ChallengeTransform challengeTransform) {
        return challengeTransform.text;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ChallengeTransform challengeTransform) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, text(challengeTransform)) + UrlModel.ADAPTER.encodedSizeWithTag(2, icon(challengeTransform)) + protoAdapter.encodedSizeWithTag(3, action(challengeTransform));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ChallengeTransform decode(ProtoReader protoReader) {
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
                        protoBuilder.action = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.icon = UrlModel.ADAPTER.decode(protoReader);
                }
            } else {
                protoBuilder.text = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ChallengeTransform challengeTransform = new ChallengeTransform();
        String str = protoBuilder.text;
        if (str != null) {
            challengeTransform.text = str;
        }
        UrlModel urlModel = protoBuilder.icon;
        if (urlModel != null) {
            challengeTransform.iconUrlModel = urlModel;
        }
        String str2 = protoBuilder.action;
        if (str2 != null) {
            challengeTransform.action = str2;
        }
        return challengeTransform;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ChallengeTransform challengeTransform) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, text(challengeTransform));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, icon(challengeTransform));
        protoAdapter.encodeWithTag(protoWriter, 3, action(challengeTransform));
    }
}
