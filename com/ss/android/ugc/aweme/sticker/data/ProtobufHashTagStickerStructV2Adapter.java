package com.ss.android.ugc.aweme.sticker.data;

import X.C1675810tbM;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufHashTagStickerStructV2Adapter extends ProtoAdapter<HashtagStruct> {
    public ProtobufHashTagStickerStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HashtagStruct.class);
    }

    public String hashtag_id(HashtagStruct hashtagStruct) {
        return hashtagStruct.hashtagId;
    }

    public String hashtag_name(HashtagStruct hashtagStruct) {
        return hashtagStruct.hashtagName;
    }

    public String ugc_schema(HashtagStruct hashtagStruct) {
        return hashtagStruct.ugcSchema;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HashtagStruct hashtagStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, hashtag_name(hashtagStruct)) + protoAdapter.encodedSizeWithTag(2, hashtag_id(hashtagStruct)) + protoAdapter.encodedSizeWithTag(6, ugc_schema(hashtagStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HashtagStruct decode(ProtoReader protoReader) {
        C1675810tbM c1675810tbM = new C1675810tbM();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 6) {
                        protoReader.skip();
                    } else {
                        c1675810tbM.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c1675810tbM.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1675810tbM.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        HashtagStruct hashtagStruct = new HashtagStruct();
        String str = c1675810tbM.LIZ;
        if (str != null) {
            hashtagStruct.hashtagName = str;
        }
        String str2 = c1675810tbM.LIZIZ;
        if (str2 != null) {
            hashtagStruct.hashtagId = str2;
        }
        String str3 = c1675810tbM.LIZJ;
        if (str3 != null) {
            hashtagStruct.ugcSchema = str3;
        }
        return hashtagStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HashtagStruct hashtagStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, hashtag_name(hashtagStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, hashtag_id(hashtagStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, ugc_schema(hashtagStruct));
    }
}
