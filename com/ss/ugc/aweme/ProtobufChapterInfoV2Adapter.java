package com.ss.ugc.aweme;

import X.C19UP;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes40.dex */
public final class ProtobufChapterInfoV2Adapter extends ProtoAdapter<ChapterInfo> {
    public ProtobufChapterInfoV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ChapterInfo.class);
    }

    public String desc(ChapterInfo chapterInfo) {
        return chapterInfo.desc;
    }

    public String detail(ChapterInfo chapterInfo) {
        return chapterInfo.detail;
    }

    public String key_word(ChapterInfo chapterInfo) {
        return chapterInfo.keyWord;
    }

    public List<ChapterPoint> points(ChapterInfo chapterInfo) {
        return chapterInfo.points;
    }

    public String url(ChapterInfo chapterInfo) {
        return chapterInfo.url;
    }

    public Integer ecom_word(ChapterInfo chapterInfo) {
        return Integer.valueOf(chapterInfo.ecomWord);
    }

    public Integer timestamp(ChapterInfo chapterInfo) {
        return Integer.valueOf(chapterInfo.timestamp);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ChapterInfo chapterInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, key_word(chapterInfo)) + protoAdapter.encodedSizeWithTag(2, desc(chapterInfo));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, timestamp(chapterInfo)) + protoAdapter2.encodedSizeWithTag(4, ecom_word(chapterInfo)) + protoAdapter.encodedSizeWithTag(5, url(chapterInfo)) + protoAdapter.encodedSizeWithTag(6, detail(chapterInfo)) + ChapterPoint.ADAPTER.asRepeated().encodedSizeWithTag(9, points(chapterInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ChapterInfo decode(ProtoReader protoReader) {
        C19UP c19up = new C19UP();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 9) {
                    switch (iNextTag) {
                        case 1:
                            c19up.LIZ = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 2:
                            c19up.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 3:
                            c19up.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 4:
                            c19up.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 5:
                            c19up.LJ = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 6:
                            c19up.LJFF = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        default:
                            protoReader.skip();
                            break;
                    }
                } else {
                    c19up.LJI.add(ChapterPoint.ADAPTER.decode(protoReader));
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                ChapterInfo chapterInfo = new ChapterInfo();
                String str = c19up.LIZ;
                if (str != null) {
                    chapterInfo.keyWord = str;
                }
                String str2 = c19up.LIZIZ;
                if (str2 != null) {
                    chapterInfo.desc = str2;
                }
                Integer num = c19up.LIZJ;
                if (num != null) {
                    chapterInfo.timestamp = num.intValue();
                }
                Integer num2 = c19up.LIZLLL;
                if (num2 != null) {
                    chapterInfo.ecomWord = num2.intValue();
                }
                String str3 = c19up.LJ;
                if (str3 != null) {
                    chapterInfo.url = str3;
                }
                String str4 = c19up.LJFF;
                if (str4 != null) {
                    chapterInfo.detail = str4;
                }
                List<ChapterPoint> list = c19up.LJI;
                if (list != null) {
                    chapterInfo.points = list;
                }
                return chapterInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ChapterInfo chapterInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, key_word(chapterInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, desc(chapterInfo));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, timestamp(chapterInfo));
        protoAdapter2.encodeWithTag(protoWriter, 4, ecom_word(chapterInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, url(chapterInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, detail(chapterInfo));
        ChapterPoint.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, points(chapterInfo));
    }
}
