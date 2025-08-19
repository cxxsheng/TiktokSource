package com.ss.ugc.aweme;

import X.C1918520zup;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProtoAdapter_MixVipStruct extends ProtoAdapter<MixVipInfoStruct> {
    public ProtoAdapter_MixVipStruct() {
        super(FieldEncoding.LENGTH_DELIMITED, MixVipInfoStruct.class);
    }

    public final Integer vip_count(MixVipInfoStruct protoValue) {
        Intrinsics.checkNotNullParameter(protoValue, "protoValue");
        return protoValue.getVipCount();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MixVipInfoStruct protoValue) {
        Intrinsics.checkNotNullParameter(protoValue, "protoValue");
        return ProtoAdapter.INT32.encodedSizeWithTag(1, vip_count(protoValue));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MixVipInfoStruct decode(ProtoReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        C1918520zup c1918520zup = new C1918520zup();
        long jBeginMessage = reader.beginMessage();
        while (true) {
            int iNextTag = reader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag == 1) {
                c1918520zup.LIZ = ProtoAdapter.INT32.decode(reader);
            } else {
                reader.skip();
            }
        }
        reader.endMessage(jBeginMessage);
        MixVipInfoStruct mixVipInfoStruct = new MixVipInfoStruct();
        Integer num = c1918520zup.LIZ;
        if (num != null) {
            mixVipInfoStruct.setVipCount(num);
        }
        return mixVipInfoStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter writer, MixVipInfoStruct protoValue) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(protoValue, "protoValue");
        ProtoAdapter.INT32.encodeWithTag(writer, 1, vip_count(protoValue));
    }
}
