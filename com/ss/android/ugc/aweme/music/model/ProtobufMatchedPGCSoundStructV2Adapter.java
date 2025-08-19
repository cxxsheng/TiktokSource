package com.ss.android.ugc.aweme.music.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes22.dex */
public final class ProtobufMatchedPGCSoundStructV2Adapter extends ProtoAdapter<MatchedPGCSoundInfo> {

    public static final class ProtoBuilder {
        public String author;
        public Long id;
        public String mixed_author;
        public String mixed_title;
        public String title;
    }

    public ProtobufMatchedPGCSoundStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MatchedPGCSoundInfo.class);
    }

    public String author(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        return matchedPGCSoundInfo.author;
    }

    public String mixed_author(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        return matchedPGCSoundInfo.mixedAuthor;
    }

    public String mixed_title(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        return matchedPGCSoundInfo.mixedTitle;
    }

    public String title(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        return matchedPGCSoundInfo.title;
    }

    public Long id(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        return Long.valueOf(matchedPGCSoundInfo.id);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, id(matchedPGCSoundInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, author(matchedPGCSoundInfo)) + protoAdapter.encodedSizeWithTag(3, title(matchedPGCSoundInfo)) + protoAdapter.encodedSizeWithTag(4, mixed_title(matchedPGCSoundInfo)) + protoAdapter.encodedSizeWithTag(5, mixed_author(matchedPGCSoundInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MatchedPGCSoundInfo decode(ProtoReader protoReader) {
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
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.mixed_author = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.mixed_title = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.author = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.id = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        MatchedPGCSoundInfo matchedPGCSoundInfo = new MatchedPGCSoundInfo();
        Long l = protoBuilder.id;
        if (l != null) {
            matchedPGCSoundInfo.id = l.longValue();
        }
        String str = protoBuilder.author;
        if (str != null) {
            matchedPGCSoundInfo.author = str;
        }
        String str2 = protoBuilder.title;
        if (str2 != null) {
            matchedPGCSoundInfo.title = str2;
        }
        String str3 = protoBuilder.mixed_title;
        if (str3 != null) {
            matchedPGCSoundInfo.mixedTitle = str3;
        }
        String str4 = protoBuilder.mixed_author;
        if (str4 != null) {
            matchedPGCSoundInfo.mixedAuthor = str4;
        }
        return matchedPGCSoundInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MatchedPGCSoundInfo matchedPGCSoundInfo) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, id(matchedPGCSoundInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, author(matchedPGCSoundInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, title(matchedPGCSoundInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, mixed_title(matchedPGCSoundInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, mixed_author(matchedPGCSoundInfo));
    }
}
