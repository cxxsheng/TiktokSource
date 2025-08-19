package com.ss.android.ugc.aweme.discover.mixfeed.model;

import X.C1321150kNK;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes22.dex */
public final class ProtobufGradientBgAdapter extends ProtoAdapter<GradientBgData> {
    public ProtobufGradientBgAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, GradientBgData.class);
    }

    public String center_color(GradientBgData gradientBgData) {
        return gradientBgData.centerColor;
    }

    public String start_color(GradientBgData gradientBgData) {
        return gradientBgData.startColor;
    }

    public Integer screens(GradientBgData gradientBgData) {
        return Integer.valueOf(gradientBgData.screens);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(GradientBgData gradientBgData) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, start_color(gradientBgData)) + protoAdapter.encodedSizeWithTag(2, center_color(gradientBgData)) + ProtoAdapter.INT32.encodedSizeWithTag(3, screens(gradientBgData));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public GradientBgData decode(ProtoReader protoReader) {
        C1321150kNK c1321150kNK = new C1321150kNK();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        protoReader.skip();
                    } else {
                        c1321150kNK.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    c1321150kNK.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1321150kNK.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        GradientBgData gradientBgData = new GradientBgData();
        String str = c1321150kNK.LIZ;
        if (str != null) {
            gradientBgData.startColor = str;
        }
        String str2 = c1321150kNK.LIZIZ;
        if (str2 != null) {
            gradientBgData.centerColor = str2;
        }
        Integer num = c1321150kNK.LIZJ;
        if (num != null) {
            gradientBgData.screens = num.intValue();
        }
        return gradientBgData;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, GradientBgData gradientBgData) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, start_color(gradientBgData));
        protoAdapter.encodeWithTag(protoWriter, 2, center_color(gradientBgData));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, screens(gradientBgData));
    }
}
