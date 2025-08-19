package com.ss.android.ugc.aweme.sticker.data;

import X.C1675800tbL;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufVoteOptionStructV2Adapter extends ProtoAdapter<OptionsBean> {
    public ProtobufVoteOptionStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, OptionsBean.class);
    }

    public String option(OptionsBean optionsBean) {
        return optionsBean.postOption;
    }

    public String option_text(OptionsBean optionsBean) {
        return optionsBean.optionText;
    }

    public Long option_id(OptionsBean optionsBean) {
        return Long.valueOf(optionsBean.optionId);
    }

    public Long vote_count(OptionsBean optionsBean) {
        return Long.valueOf(optionsBean.voteCount);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(OptionsBean optionsBean) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, option_text(optionsBean));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, option_id(optionsBean)) + protoAdapter2.encodedSizeWithTag(3, vote_count(optionsBean)) + protoAdapter.encodedSizeWithTag(4, option(optionsBean));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public OptionsBean decode(ProtoReader protoReader) {
        C1675800tbL c1675800tbL = new C1675800tbL();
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
                            c1675800tbL.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        c1675800tbL.LIZJ = ProtoAdapter.INT64.decode(protoReader);
                    }
                } else {
                    c1675800tbL.LIZIZ = ProtoAdapter.INT64.decode(protoReader);
                }
            } else {
                c1675800tbL.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        OptionsBean optionsBean = new OptionsBean();
        String str = c1675800tbL.LIZ;
        if (str != null) {
            optionsBean.optionText = str;
        }
        Long l = c1675800tbL.LIZIZ;
        if (l != null) {
            optionsBean.optionId = l.longValue();
        }
        Long l2 = c1675800tbL.LIZJ;
        if (l2 != null) {
            optionsBean.voteCount = l2.longValue();
        }
        String str2 = c1675800tbL.LIZLLL;
        if (str2 != null) {
            optionsBean.postOption = str2;
        }
        return optionsBean;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, OptionsBean optionsBean) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, option_text(optionsBean));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 2, option_id(optionsBean));
        protoAdapter2.encodeWithTag(protoWriter, 3, vote_count(optionsBean));
        protoAdapter.encodeWithTag(protoWriter, 4, option(optionsBean));
    }
}
