package com.ss.android.ugc.aweme.sticker.data;

import X.C1675780tbJ;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes28.dex */
public final class ProtobufVoteStructV2Adapter extends ProtoAdapter<VoteStruct> {
    public ProtobufVoteStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VoteStruct.class);
    }

    public List<OptionsBean> options(VoteStruct voteStruct) {
        return voteStruct.options;
    }

    public String question(VoteStruct voteStruct) {
        return voteStruct.question;
    }

    public Long ref_id(VoteStruct voteStruct) {
        return Long.valueOf(voteStruct.refId);
    }

    public Integer ref_type(VoteStruct voteStruct) {
        return Integer.valueOf(voteStruct.refType);
    }

    public Long select_option_id(VoteStruct voteStruct) {
        return Long.valueOf(voteStruct.selectOptionId);
    }

    public Long vote_id(VoteStruct voteStruct) {
        return Long.valueOf(voteStruct.voteId);
    }

    public Long vote_type(VoteStruct voteStruct) {
        return Long.valueOf(voteStruct.voteType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VoteStruct voteStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        return protoAdapter.encodedSizeWithTag(1, vote_id(voteStruct)) + protoAdapter.encodedSizeWithTag(2, ref_id(voteStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(3, ref_type(voteStruct)) + ProtoAdapter.STRING.encodedSizeWithTag(4, question(voteStruct)) + OptionsBean.ADAPTER.asRepeated().encodedSizeWithTag(5, options(voteStruct)) + protoAdapter.encodedSizeWithTag(6, select_option_id(voteStruct)) + protoAdapter.encodedSizeWithTag(7, vote_type(voteStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VoteStruct decode(ProtoReader protoReader) {
        C1675780tbJ c1675780tbJ = new C1675780tbJ();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1675780tbJ.LIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        c1675780tbJ.LIZIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 3:
                        c1675780tbJ.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        c1675780tbJ.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c1675780tbJ.LJ.add(OptionsBean.ADAPTER.decode(protoReader));
                        break;
                    case 6:
                        c1675780tbJ.LJFF = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        c1675780tbJ.LJI = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                VoteStruct voteStruct = new VoteStruct();
                Long l = c1675780tbJ.LIZ;
                if (l != null) {
                    voteStruct.voteId = l.longValue();
                }
                Long l2 = c1675780tbJ.LIZIZ;
                if (l2 != null) {
                    voteStruct.refId = l2.longValue();
                }
                Integer num = c1675780tbJ.LIZJ;
                if (num != null) {
                    voteStruct.refType = num.intValue();
                }
                String str = c1675780tbJ.LIZLLL;
                if (str != null) {
                    voteStruct.question = str;
                }
                List<OptionsBean> list = c1675780tbJ.LJ;
                if (list != null) {
                    voteStruct.options = list;
                }
                Long l3 = c1675780tbJ.LJFF;
                if (l3 != null) {
                    voteStruct.selectOptionId = l3.longValue();
                }
                Long l4 = c1675780tbJ.LJI;
                if (l4 != null) {
                    voteStruct.voteType = l4.longValue();
                }
                return voteStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VoteStruct voteStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, vote_id(voteStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, ref_id(voteStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, ref_type(voteStruct));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, question(voteStruct));
        OptionsBean.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, options(voteStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, select_option_id(voteStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, vote_type(voteStruct));
    }
}
