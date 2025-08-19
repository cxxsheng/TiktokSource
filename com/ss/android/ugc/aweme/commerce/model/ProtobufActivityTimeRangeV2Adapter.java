package com.ss.android.ugc.aweme.commerce.model;

import X.C1919140zvp;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufActivityTimeRangeV2Adapter extends ProtoAdapter<ActivityTimeRange> {
    public ProtobufActivityTimeRangeV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ActivityTimeRange.class);
    }

    public Double duration(ActivityTimeRange activityTimeRange) {
        return activityTimeRange.duration;
    }

    public Double end(ActivityTimeRange activityTimeRange) {
        return Double.valueOf(activityTimeRange.end);
    }

    public Double start(ActivityTimeRange activityTimeRange) {
        return Double.valueOf(activityTimeRange.start);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ActivityTimeRange activityTimeRange) {
        ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
        return protoAdapter.encodedSizeWithTag(1, start(activityTimeRange)) + protoAdapter.encodedSizeWithTag(2, end(activityTimeRange)) + protoAdapter.encodedSizeWithTag(3, duration(activityTimeRange));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ActivityTimeRange decode(ProtoReader protoReader) {
        C1919140zvp c1919140zvp = new C1919140zvp();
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
                        c1919140zvp.LIZJ = ProtoAdapter.DOUBLE.decode(protoReader);
                    }
                } else {
                    c1919140zvp.LIZIZ = ProtoAdapter.DOUBLE.decode(protoReader);
                }
            } else {
                c1919140zvp.LIZ = ProtoAdapter.DOUBLE.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        ActivityTimeRange activityTimeRange = new ActivityTimeRange();
        Double d = c1919140zvp.LIZ;
        if (d != null) {
            activityTimeRange.start = d.doubleValue();
        }
        Double d2 = c1919140zvp.LIZIZ;
        if (d2 != null) {
            activityTimeRange.end = d2.doubleValue();
        }
        Double d3 = c1919140zvp.LIZJ;
        if (d3 != null) {
            activityTimeRange.duration = d3;
        }
        return activityTimeRange;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ActivityTimeRange activityTimeRange) {
        ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
        protoAdapter.encodeWithTag(protoWriter, 1, start(activityTimeRange));
        protoAdapter.encodeWithTag(protoWriter, 2, end(activityTimeRange));
        protoAdapter.encodeWithTag(protoWriter, 3, duration(activityTimeRange));
    }
}
