package com.ss.android.ugc.aweme.sticker.data;

import X.C2384101IEj;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes49.dex */
public final class ProtobufMentionStickerStructV2Adapter extends ProtoAdapter<MentionStruct> {
    public ProtobufMentionStickerStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MentionStruct.class);
    }

    public UrlModel avatar_thumb(MentionStruct mentionStruct) {
        return mentionStruct.avatarThumb;
    }

    public String sec_uid(MentionStruct mentionStruct) {
        return mentionStruct.secUid;
    }

    public String signature(MentionStruct mentionStruct) {
        return mentionStruct.signature;
    }

    public String user_id(MentionStruct mentionStruct) {
        return mentionStruct.userId;
    }

    public String user_name(MentionStruct mentionStruct) {
        return mentionStruct.username;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MentionStruct mentionStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, sec_uid(mentionStruct)) + protoAdapter.encodedSizeWithTag(2, user_name(mentionStruct)) + protoAdapter.encodedSizeWithTag(3, user_id(mentionStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(4, avatar_thumb(mentionStruct)) + protoAdapter.encodedSizeWithTag(5, signature(mentionStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MentionStruct decode(ProtoReader protoReader) {
        C2384101IEj c2384101IEj = new C2384101IEj();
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
                                c2384101IEj.LJ = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            c2384101IEj.LIZLLL = UrlModel.ADAPTER.decode(protoReader);
                        }
                    } else {
                        c2384101IEj.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c2384101IEj.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c2384101IEj.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        MentionStruct mentionStruct = new MentionStruct();
        String str = c2384101IEj.LIZ;
        if (str != null) {
            mentionStruct.secUid = str;
        }
        String str2 = c2384101IEj.LIZIZ;
        if (str2 != null) {
            mentionStruct.username = str2;
        }
        String str3 = c2384101IEj.LIZJ;
        if (str3 != null) {
            mentionStruct.userId = str3;
        }
        UrlModel urlModel = c2384101IEj.LIZLLL;
        if (urlModel != null) {
            mentionStruct.avatarThumb = urlModel;
        }
        String str4 = c2384101IEj.LJ;
        if (str4 != null) {
            mentionStruct.signature = str4;
        }
        return mentionStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MentionStruct mentionStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, sec_uid(mentionStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, user_name(mentionStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, user_id(mentionStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, avatar_thumb(mentionStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, signature(mentionStruct));
    }
}
