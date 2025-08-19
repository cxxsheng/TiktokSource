package com.ss.android.ugc.aweme.music.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes22.dex */
public final class ProtobufMatchedSongStructV2Adapter extends ProtoAdapter<MatchedSongStruct> {

    public static final class ProtoBuilder {
        public String author;
        public UrlModel cover_medium;
        public String dsp_name;
        public String h5_url;
        public String id;
        public String source_id;
        public String title;
    }

    public ProtobufMatchedSongStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MatchedSongStruct.class);
    }

    public String author(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.author;
    }

    public UrlModel cover_medium(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.coverUrl;
    }

    public String dsp_name(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.dspName;
    }

    public String h5_url(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.h5Url;
    }

    public String id(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.songId;
    }

    public String source_id(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.sourceId;
    }

    public String title(MatchedSongStruct matchedSongStruct) {
        return matchedSongStruct.title;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MatchedSongStruct matchedSongStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, id(matchedSongStruct)) + protoAdapter.encodedSizeWithTag(2, author(matchedSongStruct)) + protoAdapter.encodedSizeWithTag(3, title(matchedSongStruct)) + protoAdapter.encodedSizeWithTag(4, h5_url(matchedSongStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(5, cover_medium(matchedSongStruct)) + protoAdapter.encodedSizeWithTag(6, dsp_name(matchedSongStruct)) + protoAdapter.encodedSizeWithTag(7, source_id(matchedSongStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MatchedSongStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.author = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.h5_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.cover_medium = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.dsp_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.source_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                MatchedSongStruct matchedSongStruct = new MatchedSongStruct();
                String str = protoBuilder.id;
                if (str != null) {
                    matchedSongStruct.songId = str;
                }
                String str2 = protoBuilder.author;
                if (str2 != null) {
                    matchedSongStruct.author = str2;
                }
                String str3 = protoBuilder.title;
                if (str3 != null) {
                    matchedSongStruct.title = str3;
                }
                String str4 = protoBuilder.h5_url;
                if (str4 != null) {
                    matchedSongStruct.h5Url = str4;
                }
                UrlModel urlModel = protoBuilder.cover_medium;
                if (urlModel != null) {
                    matchedSongStruct.coverUrl = urlModel;
                }
                String str5 = protoBuilder.dsp_name;
                if (str5 != null) {
                    matchedSongStruct.dspName = str5;
                }
                String str6 = protoBuilder.source_id;
                if (str6 != null) {
                    matchedSongStruct.sourceId = str6;
                }
                return matchedSongStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MatchedSongStruct matchedSongStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, id(matchedSongStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, author(matchedSongStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, title(matchedSongStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, h5_url(matchedSongStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 5, cover_medium(matchedSongStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, dsp_name(matchedSongStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, source_id(matchedSongStruct));
    }
}
