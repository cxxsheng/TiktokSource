package com.ss.ugc.aweme;

import X.C20352714de;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes37.dex */
public final class ProtobufLabelCommentStructV2Adapter extends ProtoAdapter<LabelCommentStruct> {
    public ProtobufLabelCommentStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LabelCommentStruct.class);
    }

    public String cid(LabelCommentStruct labelCommentStruct) {
        return labelCommentStruct.cid;
    }

    public String reply_id(LabelCommentStruct labelCommentStruct) {
        return labelCommentStruct.replyId;
    }

    public String reply_to_reply_id(LabelCommentStruct labelCommentStruct) {
        return labelCommentStruct.replyToReplyId;
    }

    public String text(LabelCommentStruct labelCommentStruct) {
        return labelCommentStruct.text;
    }

    public Integer digg_count(LabelCommentStruct labelCommentStruct) {
        return Integer.valueOf(labelCommentStruct.diggCount);
    }

    public Boolean user_buried(LabelCommentStruct labelCommentStruct) {
        return Boolean.valueOf(labelCommentStruct.userBuried);
    }

    public Boolean user_digged(LabelCommentStruct labelCommentStruct) {
        return Boolean.valueOf(labelCommentStruct.userDigged);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LabelCommentStruct labelCommentStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, cid(labelCommentStruct)) + protoAdapter.encodedSizeWithTag(2, text(labelCommentStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(3, digg_count(labelCommentStruct));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, user_digged(labelCommentStruct)) + protoAdapter2.encodedSizeWithTag(5, user_buried(labelCommentStruct)) + protoAdapter.encodedSizeWithTag(6, reply_id(labelCommentStruct)) + protoAdapter.encodedSizeWithTag(7, reply_to_reply_id(labelCommentStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LabelCommentStruct decode(ProtoReader protoReader) {
        C20352714de c20352714de = new C20352714de();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c20352714de.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c20352714de.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c20352714de.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        c20352714de.LIZLLL = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 5:
                        c20352714de.LJ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 6:
                        c20352714de.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        c20352714de.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                LabelCommentStruct labelCommentStruct = new LabelCommentStruct();
                String str = c20352714de.LIZ;
                if (str != null) {
                    labelCommentStruct.cid = str;
                }
                String str2 = c20352714de.LIZIZ;
                if (str2 != null) {
                    labelCommentStruct.text = str2;
                }
                Integer num = c20352714de.LIZJ;
                if (num != null) {
                    labelCommentStruct.diggCount = num.intValue();
                }
                Boolean bool = c20352714de.LIZLLL;
                if (bool != null) {
                    labelCommentStruct.userDigged = bool.booleanValue();
                }
                Boolean bool2 = c20352714de.LJ;
                if (bool2 != null) {
                    labelCommentStruct.userBuried = bool2.booleanValue();
                }
                String str3 = c20352714de.LJFF;
                if (str3 != null) {
                    labelCommentStruct.replyId = str3;
                }
                String str4 = c20352714de.LJI;
                if (str4 != null) {
                    labelCommentStruct.replyToReplyId = str4;
                }
                return labelCommentStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LabelCommentStruct labelCommentStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, cid(labelCommentStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, text(labelCommentStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, digg_count(labelCommentStruct));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        protoAdapter2.encodeWithTag(protoWriter, 4, user_digged(labelCommentStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, user_buried(labelCommentStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, reply_id(labelCommentStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, reply_to_reply_id(labelCommentStruct));
    }
}
