package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes36.dex */
public final class ProtobufBitRateStructV2Adapter extends ProtoAdapter<BitRate> {

    public static final class ProtoBuilder {
        public Long FPS;
        public String HDR_bit;
        public String HDR_type;
        public Integer bit_rate;
        public String format;
        public String gear_name;
        public Integer is_bytevc1;
        public Integer is_h265;
        public UrlModel play_addr;
        public UrlModel play_addr_265;
        public UrlModel play_addr_bytevc1;
        public Integer quality_type;
        public String video_extra;
    }

    public ProtobufBitRateStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, BitRate.class);
    }

    public Long FPS(BitRate bitRate) {
        return bitRate.fps;
    }

    public String HDR_bit(BitRate bitRate) {
        return bitRate.hdrBit;
    }

    public String HDR_type(BitRate bitRate) {
        return bitRate.hdrType;
    }

    public String format(BitRate bitRate) {
        return bitRate.format;
    }

    public String gear_name(BitRate bitRate) {
        return bitRate.gearName;
    }

    public Integer is_bytevc1(BitRate bitRate) {
        return bitRate.isBytevc1;
    }

    public UrlModel play_addr(BitRate bitRate) {
        return bitRate.playAddr;
    }

    public UrlModel play_addr_265(BitRate bitRate) {
        return bitRate.playAddr265;
    }

    public UrlModel play_addr_bytevc1(BitRate bitRate) {
        return bitRate.playAddrBytevc1;
    }

    public String video_extra(BitRate bitRate) {
        return bitRate.videoExtra;
    }

    public Integer bit_rate(BitRate bitRate) {
        return Integer.valueOf(bitRate.bitRate);
    }

    public Integer is_h265(BitRate bitRate) {
        return Integer.valueOf(bitRate.isH265);
    }

    public Integer quality_type(BitRate bitRate) {
        return Integer.valueOf(bitRate.qualityType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(BitRate bitRate) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, gear_name(bitRate));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, quality_type(bitRate)) + protoAdapter2.encodedSizeWithTag(3, bit_rate(bitRate));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, play_addr(bitRate)) + protoAdapter2.encodedSizeWithTag(5, is_h265(bitRate)) + protoAdapter3.encodedSizeWithTag(6, play_addr_265(bitRate)) + protoAdapter2.encodedSizeWithTag(7, is_bytevc1(bitRate)) + protoAdapter3.encodedSizeWithTag(8, play_addr_bytevc1(bitRate)) + protoAdapter.encodedSizeWithTag(9, HDR_type(bitRate)) + protoAdapter.encodedSizeWithTag(10, HDR_bit(bitRate)) + ProtoAdapter.INT64.encodedSizeWithTag(11, FPS(bitRate)) + protoAdapter.encodedSizeWithTag(12, video_extra(bitRate)) + protoAdapter.encodedSizeWithTag(13, format(bitRate));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public BitRate decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.gear_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.quality_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.bit_rate = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.play_addr = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.is_h265 = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.play_addr_265 = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.is_bytevc1 = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.play_addr_bytevc1 = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.HDR_type = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.HDR_bit = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.FPS = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.video_extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.format = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                BitRate bitRate = new BitRate();
                String str = protoBuilder.gear_name;
                if (str != null) {
                    bitRate.gearName = str;
                }
                Integer num = protoBuilder.quality_type;
                if (num != null) {
                    bitRate.qualityType = num.intValue();
                }
                Integer num2 = protoBuilder.bit_rate;
                if (num2 != null) {
                    bitRate.bitRate = num2.intValue();
                }
                UrlModel urlModel = protoBuilder.play_addr;
                if (urlModel != null) {
                    bitRate.playAddr = urlModel;
                }
                Integer num3 = protoBuilder.is_h265;
                if (num3 != null) {
                    bitRate.isH265 = num3.intValue();
                }
                UrlModel urlModel2 = protoBuilder.play_addr_265;
                if (urlModel2 != null) {
                    bitRate.playAddr265 = urlModel2;
                }
                Integer num4 = protoBuilder.is_bytevc1;
                if (num4 != null) {
                    bitRate.isBytevc1 = num4;
                }
                UrlModel urlModel3 = protoBuilder.play_addr_bytevc1;
                if (urlModel3 != null) {
                    bitRate.playAddrBytevc1 = urlModel3;
                }
                String str2 = protoBuilder.HDR_type;
                if (str2 != null) {
                    bitRate.hdrType = str2;
                }
                String str3 = protoBuilder.HDR_bit;
                if (str3 != null) {
                    bitRate.hdrBit = str3;
                }
                Long l = protoBuilder.FPS;
                if (l != null) {
                    bitRate.fps = l;
                }
                String str4 = protoBuilder.video_extra;
                if (str4 != null) {
                    bitRate.videoExtra = str4;
                }
                String str5 = protoBuilder.format;
                if (str5 != null) {
                    bitRate.format = str5;
                }
                return bitRate;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, BitRate bitRate) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, gear_name(bitRate));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 2, quality_type(bitRate));
        protoAdapter2.encodeWithTag(protoWriter, 3, bit_rate(bitRate));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 4, play_addr(bitRate));
        protoAdapter2.encodeWithTag(protoWriter, 5, is_h265(bitRate));
        protoAdapter3.encodeWithTag(protoWriter, 6, play_addr_265(bitRate));
        protoAdapter2.encodeWithTag(protoWriter, 7, is_bytevc1(bitRate));
        protoAdapter3.encodeWithTag(protoWriter, 8, play_addr_bytevc1(bitRate));
        protoAdapter.encodeWithTag(protoWriter, 9, HDR_type(bitRate));
        protoAdapter.encodeWithTag(protoWriter, 10, HDR_bit(bitRate));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 11, FPS(bitRate));
        protoAdapter.encodeWithTag(protoWriter, 12, video_extra(bitRate));
        protoAdapter.encodeWithTag(protoWriter, 13, format(bitRate));
    }
}
