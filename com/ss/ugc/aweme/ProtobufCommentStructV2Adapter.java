package com.ss.ugc.aweme;

import X.C2381981I6f;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes49.dex */
public final class ProtobufCommentStructV2Adapter extends ProtoAdapter<CommentStruct> {
    public ProtobufCommentStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommentStruct.class);
    }

    public String aweme_id(CommentStruct commentStruct) {
        return commentStruct.awemeId;
    }

    public String cid(CommentStruct commentStruct) {
        return commentStruct.cid;
    }

    public String forward_id(CommentStruct commentStruct) {
        return commentStruct.forwardId;
    }

    public String label_text(CommentStruct commentStruct) {
        return commentStruct.labelText;
    }

    public RelationDynamicLabel relation_label(CommentStruct commentStruct) {
        return commentStruct.relationLabel;
    }

    public List<CommentStruct> reply_comment(CommentStruct commentStruct) {
        return commentStruct.replyComment;
    }

    public String reply_id(CommentStruct commentStruct) {
        return commentStruct.replyId;
    }

    public String reply_to_reply_id(CommentStruct commentStruct) {
        return commentStruct.replyToReplyId;
    }

    public String reply_to_userid(CommentStruct commentStruct) {
        return commentStruct.replyToUserid;
    }

    public String reply_to_username(CommentStruct commentStruct) {
        return commentStruct.replyToUsername;
    }

    public String text(CommentStruct commentStruct) {
        return commentStruct.text;
    }

    public List<TextExtraStruct> text_extra(CommentStruct commentStruct) {
        return commentStruct.textExtra;
    }

    public User user(CommentStruct commentStruct) {
        return commentStruct.user;
    }

    public Integer content_type(CommentStruct commentStruct) {
        return Integer.valueOf(commentStruct.contentType);
    }

    public Long create_time(CommentStruct commentStruct) {
        return Long.valueOf(commentStruct.createTime);
    }

    public Integer digg_count(CommentStruct commentStruct) {
        return Integer.valueOf(commentStruct.diggCount);
    }

    public Boolean is_author_digged(CommentStruct commentStruct) {
        return Boolean.valueOf(commentStruct.isAuthorDigged);
    }

    public Integer label_type(CommentStruct commentStruct) {
        return Integer.valueOf(commentStruct.labelType);
    }

    public Long reply_comment_total(CommentStruct commentStruct) {
        return Long.valueOf(commentStruct.replyCommentTotal);
    }

    public Integer status(CommentStruct commentStruct) {
        return Integer.valueOf(commentStruct.status);
    }

    public Integer user_digged(CommentStruct commentStruct) {
        return Integer.valueOf(commentStruct.userDigged);
    }

    public Long user_id(CommentStruct commentStruct) {
        return Long.valueOf(commentStruct.userId);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommentStruct decode(ProtoReader protoReader) {
        C2381981I6f c2381981I6f = new C2381981I6f();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c2381981I6f.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c2381981I6f.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c2381981I6f.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c2381981I6f.LIZLLL = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 5:
                        c2381981I6f.LJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        c2381981I6f.LJFF = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 7:
                        c2381981I6f.LJI = User.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        c2381981I6f.LJII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        c2381981I6f.LJIIIIZZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 10:
                        c2381981I6f.LJIIIZ.add(CommentStruct.ADAPTER.decode(protoReader));
                        break;
                    case 11:
                        c2381981I6f.LJIIJ.add(TextExtraStruct.ADAPTER.decode(protoReader));
                        break;
                    case 12:
                        c2381981I6f.LJIIJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        c2381981I6f.LJIIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        c2381981I6f.LJIILIIL = RelationDynamicLabel.ADAPTER.decode(protoReader);
                        break;
                    case 15:
                        c2381981I6f.LJIILJJIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 16:
                        c2381981I6f.LJIILL = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        c2381981I6f.LJIILLIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 18:
                        c2381981I6f.LJIIZILJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 19:
                        c2381981I6f.LJIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 20:
                        c2381981I6f.LJIJI = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 21:
                        c2381981I6f.LJIJJ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        c2381981I6f.LJIJJLI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                CommentStruct commentStruct = new CommentStruct();
                String str = c2381981I6f.LIZ;
                if (str != null) {
                    commentStruct.cid = str;
                }
                String str2 = c2381981I6f.LIZIZ;
                if (str2 != null) {
                    commentStruct.text = str2;
                }
                String str3 = c2381981I6f.LIZJ;
                if (str3 != null) {
                    commentStruct.awemeId = str3;
                }
                Long l = c2381981I6f.LIZLLL;
                if (l != null) {
                    commentStruct.createTime = l.longValue();
                }
                Integer num = c2381981I6f.LJ;
                if (num != null) {
                    commentStruct.diggCount = num.intValue();
                }
                Integer num2 = c2381981I6f.LJFF;
                if (num2 != null) {
                    commentStruct.status = num2.intValue();
                }
                User user = c2381981I6f.LJI;
                if (user != null) {
                    commentStruct.user = user;
                }
                String str4 = c2381981I6f.LJII;
                if (str4 != null) {
                    commentStruct.replyId = str4;
                }
                Integer num3 = c2381981I6f.LJIIIIZZ;
                if (num3 != null) {
                    commentStruct.userDigged = num3.intValue();
                }
                List<CommentStruct> list = c2381981I6f.LJIIIZ;
                if (list != null) {
                    commentStruct.replyComment = list;
                }
                List<TextExtraStruct> list2 = c2381981I6f.LJIIJ;
                if (list2 != null) {
                    commentStruct.textExtra = list2;
                }
                String str5 = c2381981I6f.LJIIJJI;
                if (str5 != null) {
                    commentStruct.labelText = str5;
                }
                Integer num4 = c2381981I6f.LJIIL;
                if (num4 != null) {
                    commentStruct.labelType = num4.intValue();
                }
                RelationDynamicLabel relationDynamicLabel = c2381981I6f.LJIILIIL;
                if (relationDynamicLabel != null) {
                    commentStruct.relationLabel = relationDynamicLabel;
                }
                String str6 = c2381981I6f.LJIILJJIL;
                if (str6 != null) {
                    commentStruct.forwardId = str6;
                }
                Long l2 = c2381981I6f.LJIILL;
                if (l2 != null) {
                    commentStruct.replyCommentTotal = l2.longValue();
                }
                String str7 = c2381981I6f.LJIILLIIL;
                if (str7 != null) {
                    commentStruct.replyToReplyId = str7;
                }
                String str8 = c2381981I6f.LJIIZILJ;
                if (str8 != null) {
                    commentStruct.replyToUsername = str8;
                }
                String str9 = c2381981I6f.LJIJ;
                if (str9 != null) {
                    commentStruct.replyToUserid = str9;
                }
                Boolean bool = c2381981I6f.LJIJI;
                if (bool != null) {
                    commentStruct.isAuthorDigged = bool.booleanValue();
                }
                Long l3 = c2381981I6f.LJIJJ;
                if (l3 != null) {
                    commentStruct.userId = l3.longValue();
                }
                Integer num5 = c2381981I6f.LJIJJLI;
                if (num5 != null) {
                    commentStruct.contentType = num5.intValue();
                }
                return commentStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommentStruct commentStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, cid(commentStruct)) + protoAdapter.encodedSizeWithTag(2, text(commentStruct)) + protoAdapter.encodedSizeWithTag(3, aweme_id(commentStruct));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, create_time(commentStruct));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, digg_count(commentStruct)) + protoAdapter3.encodedSizeWithTag(6, status(commentStruct)) + User.ADAPTER.encodedSizeWithTag(7, user(commentStruct)) + protoAdapter.encodedSizeWithTag(8, reply_id(commentStruct)) + protoAdapter3.encodedSizeWithTag(9, user_digged(commentStruct)) + CommentStruct.ADAPTER.asRepeated().encodedSizeWithTag(10, reply_comment(commentStruct)) + TextExtraStruct.ADAPTER.asRepeated().encodedSizeWithTag(11, text_extra(commentStruct)) + protoAdapter.encodedSizeWithTag(12, label_text(commentStruct)) + protoAdapter3.encodedSizeWithTag(13, label_type(commentStruct)) + RelationDynamicLabel.ADAPTER.encodedSizeWithTag(14, relation_label(commentStruct)) + protoAdapter.encodedSizeWithTag(15, forward_id(commentStruct)) + protoAdapter2.encodedSizeWithTag(16, reply_comment_total(commentStruct)) + protoAdapter.encodedSizeWithTag(17, reply_to_reply_id(commentStruct)) + protoAdapter.encodedSizeWithTag(18, reply_to_username(commentStruct)) + protoAdapter.encodedSizeWithTag(19, reply_to_userid(commentStruct)) + ProtoAdapter.BOOL.encodedSizeWithTag(20, is_author_digged(commentStruct)) + protoAdapter2.encodedSizeWithTag(21, user_id(commentStruct)) + protoAdapter3.encodedSizeWithTag(22, content_type(commentStruct));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommentStruct commentStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, cid(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, text(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, aweme_id(commentStruct));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 4, create_time(commentStruct));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        protoAdapter3.encodeWithTag(protoWriter, 5, digg_count(commentStruct));
        protoAdapter3.encodeWithTag(protoWriter, 6, status(commentStruct));
        User.ADAPTER.encodeWithTag(protoWriter, 7, user(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 8, reply_id(commentStruct));
        protoAdapter3.encodeWithTag(protoWriter, 9, user_digged(commentStruct));
        CommentStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, reply_comment(commentStruct));
        TextExtraStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, text_extra(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 12, label_text(commentStruct));
        protoAdapter3.encodeWithTag(protoWriter, 13, label_type(commentStruct));
        RelationDynamicLabel.ADAPTER.encodeWithTag(protoWriter, 14, relation_label(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 15, forward_id(commentStruct));
        protoAdapter2.encodeWithTag(protoWriter, 16, reply_comment_total(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 17, reply_to_reply_id(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 18, reply_to_username(commentStruct));
        protoAdapter.encodeWithTag(protoWriter, 19, reply_to_userid(commentStruct));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 20, is_author_digged(commentStruct));
        protoAdapter2.encodeWithTag(protoWriter, 21, user_id(commentStruct));
        protoAdapter3.encodeWithTag(protoWriter, 22, content_type(commentStruct));
    }
}
