package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes40.dex */
public final class ProtobufAwemeRiskStructV2Adapter extends ProtoAdapter<AwemeRiskModel> {

    public static final class ProtoBuilder {
        public String content;
        public String icon_url;
        public Boolean notice;
        public Boolean risk_sink;
        public Integer type;
        public String url;
        public Boolean vote;
        public Boolean warn;
    }

    public ProtobufAwemeRiskStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeRiskModel.class);
    }

    public String content(AwemeRiskModel awemeRiskModel) {
        return awemeRiskModel.content;
    }

    public String icon_url(AwemeRiskModel awemeRiskModel) {
        return awemeRiskModel.iconUrl;
    }

    public String url(AwemeRiskModel awemeRiskModel) {
        return awemeRiskModel.url;
    }

    public Boolean notice(AwemeRiskModel awemeRiskModel) {
        return Boolean.valueOf(awemeRiskModel.notice);
    }

    public Boolean risk_sink(AwemeRiskModel awemeRiskModel) {
        return Boolean.valueOf(awemeRiskModel.riskSink);
    }

    public Integer type(AwemeRiskModel awemeRiskModel) {
        return Integer.valueOf(awemeRiskModel.type);
    }

    public Boolean vote(AwemeRiskModel awemeRiskModel) {
        return Boolean.valueOf(awemeRiskModel.vote);
    }

    public Boolean warn(AwemeRiskModel awemeRiskModel) {
        return Boolean.valueOf(awemeRiskModel.warn);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeRiskModel awemeRiskModel) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, vote(awemeRiskModel)) + protoAdapter.encodedSizeWithTag(2, warn(awemeRiskModel)) + protoAdapter.encodedSizeWithTag(3, risk_sink(awemeRiskModel)) + ProtoAdapter.INT32.encodedSizeWithTag(4, type(awemeRiskModel));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, content(awemeRiskModel)) + protoAdapter.encodedSizeWithTag(6, notice(awemeRiskModel)) + protoAdapter2.encodedSizeWithTag(7, url(awemeRiskModel)) + protoAdapter2.encodedSizeWithTag(8, icon_url(awemeRiskModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeRiskModel decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.vote = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.warn = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.risk_sink = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.content = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.notice = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.icon_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeRiskModel awemeRiskModel = new AwemeRiskModel();
                Boolean bool = protoBuilder.vote;
                if (bool != null) {
                    awemeRiskModel.vote = bool.booleanValue();
                }
                Boolean bool2 = protoBuilder.warn;
                if (bool2 != null) {
                    awemeRiskModel.warn = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.risk_sink;
                if (bool3 != null) {
                    awemeRiskModel.riskSink = bool3.booleanValue();
                }
                Integer num = protoBuilder.type;
                if (num != null) {
                    awemeRiskModel.type = num.intValue();
                }
                String str = protoBuilder.content;
                if (str != null) {
                    awemeRiskModel.content = str;
                }
                Boolean bool4 = protoBuilder.notice;
                if (bool4 != null) {
                    awemeRiskModel.notice = bool4.booleanValue();
                }
                String str2 = protoBuilder.url;
                if (str2 != null) {
                    awemeRiskModel.url = str2;
                }
                String str3 = protoBuilder.icon_url;
                if (str3 != null) {
                    awemeRiskModel.iconUrl = str3;
                }
                return awemeRiskModel;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeRiskModel awemeRiskModel) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 1, vote(awemeRiskModel));
        protoAdapter.encodeWithTag(protoWriter, 2, warn(awemeRiskModel));
        protoAdapter.encodeWithTag(protoWriter, 3, risk_sink(awemeRiskModel));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, type(awemeRiskModel));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 5, content(awemeRiskModel));
        protoAdapter.encodeWithTag(protoWriter, 6, notice(awemeRiskModel));
        protoAdapter2.encodeWithTag(protoWriter, 7, url(awemeRiskModel));
        protoAdapter2.encodeWithTag(protoWriter, 8, icon_url(awemeRiskModel));
    }
}
