package com.ss.android.ugc.aweme.model;

import X.C2384131IEm;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufTextExtraStructV2Adapter extends ProtoAdapter<TextExtraStruct> {
    public ProtobufTextExtraStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, TextExtraStruct.class);
    }

    public String aweme_id(TextExtraStruct textExtraStruct) {
        return textExtraStruct.awemeId;
    }

    public String hashTagName(TextExtraStruct textExtraStruct) {
        return textExtraStruct.hashtagname;
    }

    public String hashtag_id(TextExtraStruct textExtraStruct) {
        return textExtraStruct.cid;
    }

    public String hashtag_name(TextExtraStruct textExtraStruct) {
        return textExtraStruct.hashTagName;
    }

    public String hotspot_text(TextExtraStruct textExtraStruct) {
        return textExtraStruct.hotspotText;
    }

    public String live_data(TextExtraStruct textExtraStruct) {
        return textExtraStruct.liveData;
    }

    public String open_url(TextExtraStruct textExtraStruct) {
        return textExtraStruct.openUrl;
    }

    public String related_sentence(TextExtraStruct textExtraStruct) {
        return textExtraStruct.relatedSentence;
    }

    public String search_extra(TextExtraStruct textExtraStruct) {
        return textExtraStruct.searchExtra;
    }

    public String search_query_id(TextExtraStruct textExtraStruct) {
        return textExtraStruct.searchQueryId;
    }

    public String search_text(TextExtraStruct textExtraStruct) {
        return textExtraStruct.searchText;
    }

    public String sec_uid(TextExtraStruct textExtraStruct) {
        return textExtraStruct.mSecUid;
    }

    public String sentence_id(TextExtraStruct textExtraStruct) {
        return textExtraStruct.sentenceId;
    }

    public String user_id(TextExtraStruct textExtraStruct) {
        return textExtraStruct.userId;
    }

    public Integer brand_status(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.brandStatus);
    }

    public Integer caption_end(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.captionEnd);
    }

    public Integer caption_start(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.captionStart);
    }

    public Integer end(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.end);
    }

    public Boolean is_commerce(TextExtraStruct textExtraStruct) {
        return Boolean.valueOf(textExtraStruct.isCommerce);
    }

    public Integer search_hide_words(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.searchHideWords);
    }

    public Integer start(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.start);
    }

    public Integer sub_type(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.subType);
    }

    public Integer tag_mention_need_fold(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.tagMentionNeedFold);
    }

    public Integer type(TextExtraStruct textExtraStruct) {
        return Integer.valueOf(textExtraStruct.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(TextExtraStruct textExtraStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, start(textExtraStruct)) + protoAdapter.encodedSizeWithTag(2, end(textExtraStruct));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, user_id(textExtraStruct)) + protoAdapter.encodedSizeWithTag(4, type(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(5, hashtag_name(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(6, hashtag_id(textExtraStruct)) + ProtoAdapter.BOOL.encodedSizeWithTag(7, is_commerce(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(8, hashTagName(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(9, sec_uid(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(10, aweme_id(textExtraStruct)) + protoAdapter.encodedSizeWithTag(11, sub_type(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(12, live_data(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(13, search_text(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(14, search_query_id(textExtraStruct)) + protoAdapter.encodedSizeWithTag(15, search_hide_words(textExtraStruct)) + protoAdapter.encodedSizeWithTag(16, tag_mention_need_fold(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(17, search_extra(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(18, sentence_id(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(19, hotspot_text(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(20, related_sentence(textExtraStruct)) + protoAdapter2.encodedSizeWithTag(21, open_url(textExtraStruct)) + protoAdapter.encodedSizeWithTag(22, caption_start(textExtraStruct)) + protoAdapter.encodedSizeWithTag(23, caption_end(textExtraStruct)) + protoAdapter.encodedSizeWithTag(24, brand_status(textExtraStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public TextExtraStruct decode(ProtoReader protoReader) {
        C2384131IEm c2384131IEm = new C2384131IEm();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c2384131IEm.LIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        c2384131IEm.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        c2384131IEm.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c2384131IEm.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        c2384131IEm.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c2384131IEm.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        c2384131IEm.LJI = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 8:
                        c2384131IEm.LJII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        c2384131IEm.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        c2384131IEm.LJIIIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        c2384131IEm.LJIIJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        c2384131IEm.LJIIJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        c2384131IEm.LJIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        c2384131IEm.LJIILIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        c2384131IEm.LJIILJJIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 16:
                        c2384131IEm.LJIILL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        c2384131IEm.LJIILLIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 18:
                        c2384131IEm.LJIIZILJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 19:
                        c2384131IEm.LJIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 20:
                        c2384131IEm.LJIJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 21:
                        c2384131IEm.LJIJJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        c2384131IEm.LJIJJLI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        c2384131IEm.LJIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 24:
                        c2384131IEm.LJJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                Integer num = c2384131IEm.LIZ;
                if (num != null) {
                    textExtraStruct.start = num.intValue();
                }
                Integer num2 = c2384131IEm.LIZIZ;
                if (num2 != null) {
                    textExtraStruct.end = num2.intValue();
                }
                String str = c2384131IEm.LIZJ;
                if (str != null) {
                    textExtraStruct.userId = str;
                }
                Integer num3 = c2384131IEm.LIZLLL;
                if (num3 != null) {
                    textExtraStruct.type = num3.intValue();
                }
                String str2 = c2384131IEm.LJ;
                if (str2 != null) {
                    textExtraStruct.hashTagName = str2;
                }
                String str3 = c2384131IEm.LJFF;
                if (str3 != null) {
                    textExtraStruct.cid = str3;
                }
                Boolean bool = c2384131IEm.LJI;
                if (bool != null) {
                    textExtraStruct.isCommerce = bool.booleanValue();
                }
                String str4 = c2384131IEm.LJII;
                if (str4 != null) {
                    textExtraStruct.hashtagname = str4;
                }
                String str5 = c2384131IEm.LJIIIIZZ;
                if (str5 != null) {
                    textExtraStruct.mSecUid = str5;
                }
                String str6 = c2384131IEm.LJIIIZ;
                if (str6 != null) {
                    textExtraStruct.awemeId = str6;
                }
                Integer num4 = c2384131IEm.LJIIJ;
                if (num4 != null) {
                    textExtraStruct.subType = num4.intValue();
                }
                String str7 = c2384131IEm.LJIIJJI;
                if (str7 != null) {
                    textExtraStruct.liveData = str7;
                }
                String str8 = c2384131IEm.LJIIL;
                if (str8 != null) {
                    textExtraStruct.searchText = str8;
                }
                String str9 = c2384131IEm.LJIILIIL;
                if (str9 != null) {
                    textExtraStruct.searchQueryId = str9;
                }
                Integer num5 = c2384131IEm.LJIILJJIL;
                if (num5 != null) {
                    textExtraStruct.searchHideWords = num5.intValue();
                }
                Integer num6 = c2384131IEm.LJIILL;
                if (num6 != null) {
                    textExtraStruct.tagMentionNeedFold = num6.intValue();
                }
                String str10 = c2384131IEm.LJIILLIIL;
                if (str10 != null) {
                    textExtraStruct.searchExtra = str10;
                }
                String str11 = c2384131IEm.LJIIZILJ;
                if (str11 != null) {
                    textExtraStruct.sentenceId = str11;
                }
                String str12 = c2384131IEm.LJIJ;
                if (str12 != null) {
                    textExtraStruct.hotspotText = str12;
                }
                String str13 = c2384131IEm.LJIJI;
                if (str13 != null) {
                    textExtraStruct.relatedSentence = str13;
                }
                String str14 = c2384131IEm.LJIJJ;
                if (str14 != null) {
                    textExtraStruct.openUrl = str14;
                }
                Integer num7 = c2384131IEm.LJIJJLI;
                if (num7 != null) {
                    textExtraStruct.captionStart = num7.intValue();
                }
                Integer num8 = c2384131IEm.LJIL;
                if (num8 != null) {
                    textExtraStruct.captionEnd = num8.intValue();
                }
                Integer num9 = c2384131IEm.LJJ;
                if (num9 != null) {
                    textExtraStruct.brandStatus = num9.intValue();
                }
                return textExtraStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, TextExtraStruct textExtraStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, start(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, end(textExtraStruct));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 3, user_id(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, type(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, hashtag_name(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 6, hashtag_id(textExtraStruct));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, is_commerce(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 8, hashTagName(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 9, sec_uid(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 10, aweme_id(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 11, sub_type(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 12, live_data(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 13, search_text(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 14, search_query_id(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 15, search_hide_words(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 16, tag_mention_need_fold(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 17, search_extra(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 18, sentence_id(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 19, hotspot_text(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 20, related_sentence(textExtraStruct));
        protoAdapter2.encodeWithTag(protoWriter, 21, open_url(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 22, caption_start(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 23, caption_end(textExtraStruct));
        protoAdapter.encodeWithTag(protoWriter, 24, brand_status(textExtraStruct));
    }
}
