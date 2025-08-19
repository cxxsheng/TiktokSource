package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufPreloadStructV2Adapter extends ProtoAdapter<Preload> {

    public static final class ProtoBuilder {
        public Integer comment;
        public Double comment_median_time;
        public Double comment_pro;
        public Double comment_thres;
        public Integer model_v2;
        public Integer profile;
        public Double profile_median_time;
        public Double profile_pro;
        public Double profile_thres;
    }

    public ProtobufPreloadStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Preload.class);
    }

    public Integer comment(Preload preload) {
        return Integer.valueOf(preload.commentPreload);
    }

    public Double comment_median_time(Preload preload) {
        return Double.valueOf(preload.commentMedianTime);
    }

    public Double comment_pro(Preload preload) {
        return Double.valueOf(preload.commentPro);
    }

    public Double comment_thres(Preload preload) {
        return Double.valueOf(preload.commentThres);
    }

    public Integer model_v2(Preload preload) {
        return Integer.valueOf(preload.modelV2);
    }

    public Integer profile(Preload preload) {
        return Integer.valueOf(preload.profilePreload);
    }

    public Double profile_median_time(Preload preload) {
        return Double.valueOf(preload.profileMedianTime);
    }

    public Double profile_pro(Preload preload) {
        return Double.valueOf(preload.profilePro);
    }

    public Double profile_thres(Preload preload) {
        return Double.valueOf(preload.profileThres);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Preload preload) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, comment(preload)) + protoAdapter.encodedSizeWithTag(2, profile(preload));
        ProtoAdapter<Double> protoAdapter2 = ProtoAdapter.DOUBLE;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, comment_pro(preload)) + protoAdapter2.encodedSizeWithTag(4, profile_pro(preload)) + protoAdapter2.encodedSizeWithTag(5, comment_thres(preload)) + protoAdapter2.encodedSizeWithTag(6, profile_thres(preload)) + protoAdapter2.encodedSizeWithTag(7, comment_median_time(preload)) + protoAdapter2.encodedSizeWithTag(8, profile_median_time(preload)) + protoAdapter.encodedSizeWithTag(9, model_v2(preload));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Preload decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.comment = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.profile = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.comment_pro = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.profile_pro = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.comment_thres = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.profile_thres = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.comment_median_time = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.profile_median_time = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.model_v2 = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                Preload preload = new Preload();
                Integer num = protoBuilder.comment;
                if (num != null) {
                    preload.commentPreload = num.intValue();
                }
                Integer num2 = protoBuilder.profile;
                if (num2 != null) {
                    preload.profilePreload = num2.intValue();
                }
                Double d = protoBuilder.comment_pro;
                if (d != null) {
                    preload.commentPro = d.doubleValue();
                }
                Double d2 = protoBuilder.profile_pro;
                if (d2 != null) {
                    preload.profilePro = d2.doubleValue();
                }
                Double d3 = protoBuilder.comment_thres;
                if (d3 != null) {
                    preload.commentThres = d3.doubleValue();
                }
                Double d4 = protoBuilder.profile_thres;
                if (d4 != null) {
                    preload.profileThres = d4.doubleValue();
                }
                Double d5 = protoBuilder.comment_median_time;
                if (d5 != null) {
                    preload.commentMedianTime = d5.doubleValue();
                }
                Double d6 = protoBuilder.profile_median_time;
                if (d6 != null) {
                    preload.profileMedianTime = d6.doubleValue();
                }
                Integer num3 = protoBuilder.model_v2;
                if (num3 != null) {
                    preload.modelV2 = num3.intValue();
                }
                return preload;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Preload preload) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, comment(preload));
        protoAdapter.encodeWithTag(protoWriter, 2, profile(preload));
        ProtoAdapter<Double> protoAdapter2 = ProtoAdapter.DOUBLE;
        protoAdapter2.encodeWithTag(protoWriter, 3, comment_pro(preload));
        protoAdapter2.encodeWithTag(protoWriter, 4, profile_pro(preload));
        protoAdapter2.encodeWithTag(protoWriter, 5, comment_thres(preload));
        protoAdapter2.encodeWithTag(protoWriter, 6, profile_thres(preload));
        protoAdapter2.encodeWithTag(protoWriter, 7, comment_median_time(preload));
        protoAdapter2.encodeWithTag(protoWriter, 8, profile_median_time(preload));
        protoAdapter.encodeWithTag(protoWriter, 9, model_v2(preload));
    }
}
