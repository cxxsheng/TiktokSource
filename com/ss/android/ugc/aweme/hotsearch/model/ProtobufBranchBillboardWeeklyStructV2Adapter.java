package com.ss.android.ugc.aweme.hotsearch.model;

import X.C1918650zv2;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufBranchBillboardWeeklyStructV2Adapter extends ProtoAdapter<BillboardWeeklyInfo> {
    public ProtobufBranchBillboardWeeklyStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, BillboardWeeklyInfo.class);
    }

    public String uid(BillboardWeeklyInfo billboardWeeklyInfo) {
        return billboardWeeklyInfo.uid;
    }

    public Integer edition_no(BillboardWeeklyInfo billboardWeeklyInfo) {
        return Integer.valueOf(billboardWeeklyInfo.editionNo);
    }

    public Long end_time(BillboardWeeklyInfo billboardWeeklyInfo) {
        return Long.valueOf(billboardWeeklyInfo.endTime);
    }

    public Long start_time(BillboardWeeklyInfo billboardWeeklyInfo) {
        return Long.valueOf(billboardWeeklyInfo.startTime);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(BillboardWeeklyInfo billboardWeeklyInfo) {
        int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, uid(billboardWeeklyInfo)) + ProtoAdapter.INT32.encodedSizeWithTag(2, edition_no(billboardWeeklyInfo));
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, start_time(billboardWeeklyInfo)) + protoAdapter.encodedSizeWithTag(4, end_time(billboardWeeklyInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public BillboardWeeklyInfo decode(ProtoReader protoReader) {
        C1918650zv2 c1918650zv2 = new C1918650zv2();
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
                            c1918650zv2.LIZLLL = ProtoAdapter.INT64.decode(protoReader);
                        }
                    } else {
                        c1918650zv2.LIZJ = ProtoAdapter.INT64.decode(protoReader);
                    }
                } else {
                    c1918650zv2.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c1918650zv2.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        BillboardWeeklyInfo billboardWeeklyInfo = new BillboardWeeklyInfo();
        String str = c1918650zv2.LIZ;
        if (str != null) {
            billboardWeeklyInfo.uid = str;
        }
        Integer num = c1918650zv2.LIZIZ;
        if (num != null) {
            billboardWeeklyInfo.editionNo = num.intValue();
        }
        Long l = c1918650zv2.LIZJ;
        if (l != null) {
            billboardWeeklyInfo.startTime = l.longValue();
        }
        Long l2 = c1918650zv2.LIZLLL;
        if (l2 != null) {
            billboardWeeklyInfo.endTime = l2.longValue();
        }
        return billboardWeeklyInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, BillboardWeeklyInfo billboardWeeklyInfo) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, uid(billboardWeeklyInfo));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, edition_no(billboardWeeklyInfo));
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 3, start_time(billboardWeeklyInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, end_time(billboardWeeklyInfo));
    }
}
