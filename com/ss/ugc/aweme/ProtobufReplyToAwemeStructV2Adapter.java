package com.ss.ugc.aweme;

import X.C1675790tbK;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes28.dex */
public final class ProtobufReplyToAwemeStructV2Adapter extends ProtoAdapter<ReplyToAwemeStruct> {
    public ProtobufReplyToAwemeStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ReplyToAwemeStruct.class);
    }

    public String alias_comment_id(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.aliasCommentId;
    }

    public UrlModel author_avatar(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.authorAvatar;
    }

    public String author_nickname(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.authorNickname;
    }

    public String aweme_id(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.awemeId;
    }

    public Integer aweme_type(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.awemeType;
    }

    public UrlModel cover(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.cover;
    }

    public String desc(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.desc;
    }

    public Boolean is_available(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.isAvailable;
    }

    public String sec_user_id(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.secUserId;
    }

    public Integer type(ReplyToAwemeStruct replyToAwemeStruct) {
        return replyToAwemeStruct.type;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ReplyToAwemeStruct replyToAwemeStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, aweme_id(replyToAwemeStruct)) + protoAdapter.encodedSizeWithTag(2, desc(replyToAwemeStruct)) + protoAdapter.encodedSizeWithTag(3, author_nickname(replyToAwemeStruct));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, cover(replyToAwemeStruct)) + protoAdapter.encodedSizeWithTag(5, sec_user_id(replyToAwemeStruct)) + protoAdapter.encodedSizeWithTag(6, alias_comment_id(replyToAwemeStruct));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(7, aweme_type(replyToAwemeStruct)) + ProtoAdapter.BOOL.encodedSizeWithTag(8, is_available(replyToAwemeStruct)) + protoAdapter2.encodedSizeWithTag(13, author_avatar(replyToAwemeStruct)) + protoAdapter3.encodedSizeWithTag(14, type(replyToAwemeStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ReplyToAwemeStruct decode(ProtoReader protoReader) {
        C1675790tbK c1675790tbK = new C1675790tbK();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 13) {
                    if (iNextTag != 14) {
                        switch (iNextTag) {
                            case 1:
                                c1675790tbK.LIZ = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 2:
                                c1675790tbK.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 3:
                                c1675790tbK.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 4:
                                c1675790tbK.LIZLLL = UrlModel.ADAPTER.decode(protoReader);
                                break;
                            case 5:
                                c1675790tbK.LJ = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 6:
                                c1675790tbK.LJFF = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 7:
                                c1675790tbK.LJI = ProtoAdapter.INT32.decode(protoReader);
                                break;
                            case 8:
                                c1675790tbK.LJII = ProtoAdapter.BOOL.decode(protoReader);
                                break;
                            default:
                                protoReader.skip();
                                break;
                        }
                    } else {
                        c1675790tbK.LJIIIZ = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    c1675790tbK.LJIIIIZZ = UrlModel.ADAPTER.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                ReplyToAwemeStruct replyToAwemeStruct = new ReplyToAwemeStruct();
                String str = c1675790tbK.LIZ;
                if (str != null) {
                    replyToAwemeStruct.awemeId = str;
                }
                String str2 = c1675790tbK.LIZIZ;
                if (str2 != null) {
                    replyToAwemeStruct.desc = str2;
                }
                String str3 = c1675790tbK.LIZJ;
                if (str3 != null) {
                    replyToAwemeStruct.authorNickname = str3;
                }
                UrlModel urlModel = c1675790tbK.LIZLLL;
                if (urlModel != null) {
                    replyToAwemeStruct.cover = urlModel;
                }
                String str4 = c1675790tbK.LJ;
                if (str4 != null) {
                    replyToAwemeStruct.secUserId = str4;
                }
                String str5 = c1675790tbK.LJFF;
                if (str5 != null) {
                    replyToAwemeStruct.aliasCommentId = str5;
                }
                Integer num = c1675790tbK.LJI;
                if (num != null) {
                    replyToAwemeStruct.awemeType = num;
                }
                Boolean bool = c1675790tbK.LJII;
                if (bool != null) {
                    replyToAwemeStruct.isAvailable = bool;
                }
                UrlModel urlModel2 = c1675790tbK.LJIIIIZZ;
                if (urlModel2 != null) {
                    replyToAwemeStruct.authorAvatar = urlModel2;
                }
                Integer num2 = c1675790tbK.LJIIIZ;
                if (num2 != null) {
                    replyToAwemeStruct.type = num2;
                }
                return replyToAwemeStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ReplyToAwemeStruct replyToAwemeStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, aweme_id(replyToAwemeStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, desc(replyToAwemeStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, author_nickname(replyToAwemeStruct));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 4, cover(replyToAwemeStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, sec_user_id(replyToAwemeStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, alias_comment_id(replyToAwemeStruct));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        protoAdapter3.encodeWithTag(protoWriter, 7, aweme_type(replyToAwemeStruct));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, is_available(replyToAwemeStruct));
        protoAdapter2.encodeWithTag(protoWriter, 13, author_avatar(replyToAwemeStruct));
        protoAdapter3.encodeWithTag(protoWriter, 14, type(replyToAwemeStruct));
    }
}
