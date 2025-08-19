package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufBannerTipV2Adapter extends ProtoAdapter<BannerTip> {

    public static final class ProtoBuilder {
        public String banner_txt;
        public Integer banner_type;
        public String link_txt;
        public Integer link_type;
        public String link_url;
    }

    public ProtobufBannerTipV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, BannerTip.class);
    }

    public String banner_txt(BannerTip bannerTip) {
        return bannerTip.bannerTxt;
    }

    public String link_txt(BannerTip bannerTip) {
        return bannerTip.linkTxt;
    }

    public String link_url(BannerTip bannerTip) {
        return bannerTip.linkUrl;
    }

    public Integer banner_type(BannerTip bannerTip) {
        return Integer.valueOf(bannerTip.bannerType);
    }

    public Integer link_type(BannerTip bannerTip) {
        return Integer.valueOf(bannerTip.linkType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(BannerTip bannerTip) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, banner_type(bannerTip));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, banner_txt(bannerTip)) + protoAdapter.encodedSizeWithTag(3, link_type(bannerTip)) + protoAdapter2.encodedSizeWithTag(4, link_url(bannerTip)) + protoAdapter2.encodedSizeWithTag(5, link_txt(bannerTip));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public BannerTip decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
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
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.link_txt = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.link_url = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.link_type = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    protoBuilder.banner_txt = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.banner_type = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        BannerTip bannerTip = new BannerTip();
        Integer num = protoBuilder.banner_type;
        if (num != null) {
            bannerTip.bannerType = num.intValue();
        }
        String str = protoBuilder.banner_txt;
        if (str != null) {
            bannerTip.bannerTxt = str;
        }
        Integer num2 = protoBuilder.link_type;
        if (num2 != null) {
            bannerTip.linkType = num2.intValue();
        }
        String str2 = protoBuilder.link_url;
        if (str2 != null) {
            bannerTip.linkUrl = str2;
        }
        String str3 = protoBuilder.link_txt;
        if (str3 != null) {
            bannerTip.linkTxt = str3;
        }
        return bannerTip;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, BannerTip bannerTip) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, banner_type(bannerTip));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 2, banner_txt(bannerTip));
        protoAdapter.encodeWithTag(protoWriter, 3, link_type(bannerTip));
        protoAdapter2.encodeWithTag(protoWriter, 4, link_url(bannerTip));
        protoAdapter2.encodeWithTag(protoWriter, 5, link_txt(bannerTip));
    }
}
