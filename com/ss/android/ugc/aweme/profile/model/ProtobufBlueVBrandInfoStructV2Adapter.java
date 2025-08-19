package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes49.dex */
public final class ProtobufBlueVBrandInfoStructV2Adapter extends ProtoAdapter<BlueVBrandInfo> {

    public static final class ProtoBuilder {
        public Integer brand_id;
        public String brand_name;
        public Integer category_id;
        public String category_name;
        public Integer heat;
        public UrlModel logo_url;
        public Integer rank;
        public Integer rank_diff;
        public String tag_name;
    }

    public ProtobufBlueVBrandInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, BlueVBrandInfo.class);
    }

    public String brand_name(BlueVBrandInfo blueVBrandInfo) {
        return blueVBrandInfo.brandName;
    }

    public String category_name(BlueVBrandInfo blueVBrandInfo) {
        return blueVBrandInfo.categoryName;
    }

    public UrlModel logo_url(BlueVBrandInfo blueVBrandInfo) {
        return blueVBrandInfo.logoUrl;
    }

    public String tag_name(BlueVBrandInfo blueVBrandInfo) {
        return blueVBrandInfo.tagName;
    }

    public Integer brand_id(BlueVBrandInfo blueVBrandInfo) {
        return Integer.valueOf(blueVBrandInfo.brandId);
    }

    public Integer category_id(BlueVBrandInfo blueVBrandInfo) {
        return Integer.valueOf(blueVBrandInfo.categoryId);
    }

    public Integer heat(BlueVBrandInfo blueVBrandInfo) {
        return Integer.valueOf(blueVBrandInfo.heat);
    }

    public Integer rank(BlueVBrandInfo blueVBrandInfo) {
        return Integer.valueOf(blueVBrandInfo.rank);
    }

    public Integer rank_diff(BlueVBrandInfo blueVBrandInfo) {
        return Integer.valueOf(blueVBrandInfo.rankDiff);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(BlueVBrandInfo blueVBrandInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, category_id(blueVBrandInfo));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, category_name(blueVBrandInfo)) + protoAdapter.encodedSizeWithTag(3, brand_id(blueVBrandInfo)) + protoAdapter2.encodedSizeWithTag(4, brand_name(blueVBrandInfo)) + UrlModel.ADAPTER.encodedSizeWithTag(5, logo_url(blueVBrandInfo)) + protoAdapter.encodedSizeWithTag(6, heat(blueVBrandInfo)) + protoAdapter.encodedSizeWithTag(7, rank(blueVBrandInfo)) + protoAdapter.encodedSizeWithTag(8, rank_diff(blueVBrandInfo)) + protoAdapter2.encodedSizeWithTag(9, tag_name(blueVBrandInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public BlueVBrandInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.category_id = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.category_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.brand_id = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.brand_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.logo_url = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.heat = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.rank = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.rank_diff = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.tag_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                BlueVBrandInfo blueVBrandInfo = new BlueVBrandInfo();
                Integer num = protoBuilder.category_id;
                if (num != null) {
                    blueVBrandInfo.categoryId = num.intValue();
                }
                String str = protoBuilder.category_name;
                if (str != null) {
                    blueVBrandInfo.categoryName = str;
                }
                Integer num2 = protoBuilder.brand_id;
                if (num2 != null) {
                    blueVBrandInfo.brandId = num2.intValue();
                }
                String str2 = protoBuilder.brand_name;
                if (str2 != null) {
                    blueVBrandInfo.brandName = str2;
                }
                UrlModel urlModel = protoBuilder.logo_url;
                if (urlModel != null) {
                    blueVBrandInfo.logoUrl = urlModel;
                }
                Integer num3 = protoBuilder.heat;
                if (num3 != null) {
                    blueVBrandInfo.heat = num3.intValue();
                }
                Integer num4 = protoBuilder.rank;
                if (num4 != null) {
                    blueVBrandInfo.rank = num4.intValue();
                }
                Integer num5 = protoBuilder.rank_diff;
                if (num5 != null) {
                    blueVBrandInfo.rankDiff = num5.intValue();
                }
                String str3 = protoBuilder.tag_name;
                if (str3 != null) {
                    blueVBrandInfo.tagName = str3;
                }
                return blueVBrandInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, BlueVBrandInfo blueVBrandInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, category_id(blueVBrandInfo));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 2, category_name(blueVBrandInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, brand_id(blueVBrandInfo));
        protoAdapter2.encodeWithTag(protoWriter, 4, brand_name(blueVBrandInfo));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 5, logo_url(blueVBrandInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, heat(blueVBrandInfo));
        protoAdapter.encodeWithTag(protoWriter, 7, rank(blueVBrandInfo));
        protoAdapter.encodeWithTag(protoWriter, 8, rank_diff(blueVBrandInfo));
        protoAdapter2.encodeWithTag(protoWriter, 9, tag_name(blueVBrandInfo));
    }
}
