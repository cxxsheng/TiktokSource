package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes22.dex */
public final class ProtobufDisclaimerStructV2Adapter extends ProtoAdapter<ChallengeDisclaimer> {

    public static final class ProtoBuilder {
        public String content;
        public String title;
    }

    public ProtobufDisclaimerStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ChallengeDisclaimer.class);
    }

    public String content(ChallengeDisclaimer challengeDisclaimer) {
        return challengeDisclaimer.content;
    }

    public String title(ChallengeDisclaimer challengeDisclaimer) {
        return challengeDisclaimer.title;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ChallengeDisclaimer challengeDisclaimer) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, title(challengeDisclaimer)) + protoAdapter.encodedSizeWithTag(2, content(challengeDisclaimer));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ChallengeDisclaimer decode(ProtoReader protoReader) {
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
                    protoBuilder.content = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ChallengeDisclaimer challengeDisclaimer = new ChallengeDisclaimer();
        String str = protoBuilder.title;
        if (str != null) {
            challengeDisclaimer.title = str;
        }
        String str2 = protoBuilder.content;
        if (str2 != null) {
            challengeDisclaimer.content = str2;
        }
        return challengeDisclaimer;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ChallengeDisclaimer challengeDisclaimer) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, title(challengeDisclaimer));
        protoAdapter.encodeWithTag(protoWriter, 2, content(challengeDisclaimer));
    }
}
