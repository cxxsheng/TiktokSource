package com.ss.android.ugc.aweme.search.caption;

import X.C1918440zuh;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufMatchInfoStructV2Adapter extends ProtoAdapter<MatchInfo> {
    public ProtobufMatchInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MatchInfo.class);
    }

    public String link(MatchInfo matchInfo) {
        return matchInfo.link;
    }

    public String query(MatchInfo matchInfo) {
        return matchInfo.query;
    }

    public Integer begin(MatchInfo matchInfo) {
        return Integer.valueOf(matchInfo.begin);
    }

    public Integer end(MatchInfo matchInfo) {
        return Integer.valueOf(matchInfo.end);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MatchInfo matchInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, query(matchInfo)) + protoAdapter.encodedSizeWithTag(2, link(matchInfo));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, begin(matchInfo)) + protoAdapter2.encodedSizeWithTag(4, end(matchInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MatchInfo decode(ProtoReader protoReader) {
        C1918440zuh c1918440zuh = new C1918440zuh();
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
                            c1918440zuh.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        }
                    } else {
                        c1918440zuh.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    c1918440zuh.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1918440zuh.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        MatchInfo matchInfo = new MatchInfo();
        String str = c1918440zuh.LIZ;
        if (str != null) {
            matchInfo.query = str;
        }
        String str2 = c1918440zuh.LIZIZ;
        if (str2 != null) {
            matchInfo.link = str2;
        }
        Integer num = c1918440zuh.LIZJ;
        if (num != null) {
            matchInfo.begin = num.intValue();
        }
        Integer num2 = c1918440zuh.LIZLLL;
        if (num2 != null) {
            matchInfo.end = num2.intValue();
        }
        return matchInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MatchInfo matchInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, query(matchInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, link(matchInfo));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, begin(matchInfo));
        protoAdapter2.encodeWithTag(protoWriter, 4, end(matchInfo));
    }
}
