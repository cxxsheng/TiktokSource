package com.ss.android.ugc.aweme.feed.model.video;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.util.List;

/* loaded from: classes36.dex */
public final class ProtobufPlayTokenAuthStructV2Adapter extends ProtoAdapter<PlayTokenAuth> {

    public static final class ProtoBuilder {
        public String auth;
        public List<String> hosts = Internal.newMutableList();
        public String play_auth_token;
        public String token;
        public String tv_token;
        public String vid;
    }

    public ProtobufPlayTokenAuthStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PlayTokenAuth.class);
    }

    public String auth(PlayTokenAuth playTokenAuth) {
        return playTokenAuth.auth;
    }

    public List<String> hosts(PlayTokenAuth playTokenAuth) {
        return playTokenAuth.hosts;
    }

    public String play_auth_token(PlayTokenAuth playTokenAuth) {
        return playTokenAuth.playAuthToken;
    }

    public String token(PlayTokenAuth playTokenAuth) {
        return playTokenAuth.token;
    }

    public String tv_token(PlayTokenAuth playTokenAuth) {
        return playTokenAuth.tvToken;
    }

    public String vid(PlayTokenAuth playTokenAuth) {
        return playTokenAuth.vid;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PlayTokenAuth playTokenAuth) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, vid(playTokenAuth)) + protoAdapter.encodedSizeWithTag(2, token(playTokenAuth)) + protoAdapter.encodedSizeWithTag(3, auth(playTokenAuth)) + protoAdapter.encodedSizeWithTag(4, tv_token(playTokenAuth)) + protoAdapter.asRepeated().encodedSizeWithTag(5, hosts(playTokenAuth)) + protoAdapter.encodedSizeWithTag(6, play_auth_token(playTokenAuth));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PlayTokenAuth decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.vid = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.token = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.auth = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.tv_token = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.hosts.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 6:
                        protoBuilder.play_auth_token = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                PlayTokenAuth playTokenAuth = new PlayTokenAuth();
                String str = protoBuilder.vid;
                if (str != null) {
                    playTokenAuth.vid = str;
                }
                String str2 = protoBuilder.token;
                if (str2 != null) {
                    playTokenAuth.token = str2;
                }
                String str3 = protoBuilder.auth;
                if (str3 != null) {
                    playTokenAuth.auth = str3;
                }
                String str4 = protoBuilder.tv_token;
                if (str4 != null) {
                    playTokenAuth.tvToken = str4;
                }
                List<String> list = protoBuilder.hosts;
                if (list != null) {
                    playTokenAuth.hosts = list;
                }
                String str5 = protoBuilder.play_auth_token;
                if (str5 != null) {
                    playTokenAuth.playAuthToken = str5;
                }
                return playTokenAuth;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PlayTokenAuth playTokenAuth) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, vid(playTokenAuth));
        protoAdapter.encodeWithTag(protoWriter, 2, token(playTokenAuth));
        protoAdapter.encodeWithTag(protoWriter, 3, auth(playTokenAuth));
        protoAdapter.encodeWithTag(protoWriter, 4, tv_token(playTokenAuth));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, hosts(playTokenAuth));
        protoAdapter.encodeWithTag(protoWriter, 6, play_auth_token(playTokenAuth));
    }
}
