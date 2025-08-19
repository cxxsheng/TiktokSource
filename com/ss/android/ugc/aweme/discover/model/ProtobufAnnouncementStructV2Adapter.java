package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufAnnouncementStructV2Adapter extends ProtoAdapter<ChallengeAnnouncement> {

    public static final class ProtoBuilder {
        public String body;
        public String title;
    }

    public ProtobufAnnouncementStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ChallengeAnnouncement.class);
    }

    public String body(ChallengeAnnouncement challengeAnnouncement) {
        return challengeAnnouncement.content;
    }

    public String title(ChallengeAnnouncement challengeAnnouncement) {
        return challengeAnnouncement.title;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ChallengeAnnouncement challengeAnnouncement) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, title(challengeAnnouncement)) + protoAdapter.encodedSizeWithTag(2, body(challengeAnnouncement));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ChallengeAnnouncement decode(ProtoReader protoReader) {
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
                    protoBuilder.body = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ChallengeAnnouncement challengeAnnouncement = new ChallengeAnnouncement();
        String str = protoBuilder.title;
        if (str != null) {
            challengeAnnouncement.title = str;
        }
        String str2 = protoBuilder.body;
        if (str2 != null) {
            challengeAnnouncement.content = str2;
        }
        return challengeAnnouncement;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ChallengeAnnouncement challengeAnnouncement) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, title(challengeAnnouncement));
        protoAdapter.encodeWithTag(protoWriter, 2, body(challengeAnnouncement));
    }
}
