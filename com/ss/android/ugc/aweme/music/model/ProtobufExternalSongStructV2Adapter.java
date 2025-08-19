package com.ss.android.ugc.aweme.music.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufExternalSongStructV2Adapter extends ProtoAdapter<ExternalMusicInfo> {

    public static final class ProtoBuilder {
        public String external_song_key;
        public String h5_url;
        public String partner_name;
        public String partner_song_id;
    }

    public ProtobufExternalSongStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ExternalMusicInfo.class);
    }

    public String external_song_key(ExternalMusicInfo externalMusicInfo) {
        return externalMusicInfo.externalSongKey;
    }

    public String h5_url(ExternalMusicInfo externalMusicInfo) {
        return externalMusicInfo.jumpUrl;
    }

    public String partner_name(ExternalMusicInfo externalMusicInfo) {
        return externalMusicInfo.partnerName;
    }

    public String partner_song_id(ExternalMusicInfo externalMusicInfo) {
        return externalMusicInfo.partnerSongId;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ExternalMusicInfo externalMusicInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, h5_url(externalMusicInfo)) + protoAdapter.encodedSizeWithTag(2, partner_name(externalMusicInfo)) + protoAdapter.encodedSizeWithTag(3, partner_song_id(externalMusicInfo)) + protoAdapter.encodedSizeWithTag(4, external_song_key(externalMusicInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ExternalMusicInfo decode(ProtoReader protoReader) {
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
                            protoBuilder.external_song_key = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.partner_song_id = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.partner_name = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.h5_url = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ExternalMusicInfo externalMusicInfo = new ExternalMusicInfo();
        String str = protoBuilder.h5_url;
        if (str != null) {
            externalMusicInfo.jumpUrl = str;
        }
        String str2 = protoBuilder.partner_name;
        if (str2 != null) {
            externalMusicInfo.partnerName = str2;
        }
        String str3 = protoBuilder.partner_song_id;
        if (str3 != null) {
            externalMusicInfo.partnerSongId = str3;
        }
        String str4 = protoBuilder.external_song_key;
        if (str4 != null) {
            externalMusicInfo.externalSongKey = str4;
        }
        return externalMusicInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ExternalMusicInfo externalMusicInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, h5_url(externalMusicInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, partner_name(externalMusicInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, partner_song_id(externalMusicInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, external_song_key(externalMusicInfo));
    }
}
