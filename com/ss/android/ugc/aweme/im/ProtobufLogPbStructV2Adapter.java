package com.ss.android.ugc.aweme.im;

import X.C1918560zut;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufLogPbStructV2Adapter extends ProtoAdapter<LogPbBean> {
    public ProtobufLogPbStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LogPbBean.class);
    }

    public String impr_id(LogPbBean logPbBean) {
        return logPbBean.imprId;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LogPbBean logPbBean) {
        return ProtoAdapter.STRING.encodedSizeWithTag(2, impr_id(logPbBean));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LogPbBean decode(ProtoReader protoReader) {
        C1918560zut c1918560zut = new C1918560zut();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 2) {
                protoReader.skip();
            } else {
                c1918560zut.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        LogPbBean logPbBean = new LogPbBean();
        String str = c1918560zut.LIZ;
        if (str != null) {
            logPbBean.imprId = str;
        }
        return logPbBean;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LogPbBean logPbBean) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, impr_id(logPbBean));
    }
}
