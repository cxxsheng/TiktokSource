package com.ss.android.ugc.aweme.base.share;

import X.AnonymousClass1679;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes38.dex */
public final class ProtobufShareStructV2Adapter extends ProtoAdapter<ShareInfo> {
    public ProtobufShareStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, ShareInfo.class);
    }

    public String goods_rec_url(ShareInfo shareInfo) {
        return shareInfo.goodsRecUrl;
    }

    public String manage_goods_url(ShareInfo shareInfo) {
        return shareInfo.goodsManagerUrl;
    }

    public String share_channel_config(ShareInfo shareInfo) {
        return shareInfo.shareChannelConfig;
    }

    public String share_desc(ShareInfo shareInfo) {
        return shareInfo.shareDesc;
    }

    public String share_desc_info(ShareInfo shareInfo) {
        return shareInfo.shareDescInfo;
    }

    public UrlModel share_image_url(ShareInfo shareInfo) {
        return shareInfo.imageUrls;
    }

    public String share_link_desc(ShareInfo shareInfo) {
        return shareInfo.shareLinkDesc;
    }

    public UrlModel share_qrcode_url(ShareInfo shareInfo) {
        return shareInfo.qrCodeUrls;
    }

    public String share_quote(ShareInfo shareInfo) {
        return shareInfo.shareQuote;
    }

    public String share_shorten_belong(ShareInfo shareInfo) {
        return shareInfo.shareShortenBelong;
    }

    public String share_signature_desc(ShareInfo shareInfo) {
        return shareInfo.shareSignatureDesc;
    }

    public String share_signature_url(ShareInfo shareInfo) {
        return shareInfo.shareSignatureUrl;
    }

    public String share_title(ShareInfo shareInfo) {
        return shareInfo.shareTitle;
    }

    public String share_title_myself(ShareInfo shareInfo) {
        return shareInfo.shareTitleMyself;
    }

    public String share_title_other(ShareInfo shareInfo) {
        return shareInfo.shareTitleOther;
    }

    public String share_url(ShareInfo shareInfo) {
        return shareInfo.shareUrl;
    }

    public String share_weibo_desc(ShareInfo shareInfo) {
        return shareInfo.shareWeiboDesc;
    }

    public String whatsapp_desc(ShareInfo shareInfo) {
        return shareInfo.whatsappShareDesc;
    }

    public Integer bool_persist(ShareInfo shareInfo) {
        return Integer.valueOf(shareInfo.boolPersist);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(ShareInfo shareInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, share_url(shareInfo)) + protoAdapter.encodedSizeWithTag(2, share_weibo_desc(shareInfo)) + protoAdapter.encodedSizeWithTag(3, share_desc(shareInfo)) + protoAdapter.encodedSizeWithTag(4, share_title(shareInfo));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, share_qrcode_url(shareInfo)) + protoAdapter.encodedSizeWithTag(6, manage_goods_url(shareInfo)) + protoAdapter2.encodedSizeWithTag(7, share_image_url(shareInfo)) + ProtoAdapter.INT32.encodedSizeWithTag(8, bool_persist(shareInfo)) + protoAdapter.encodedSizeWithTag(9, goods_rec_url(shareInfo)) + protoAdapter.encodedSizeWithTag(10, share_title_myself(shareInfo)) + protoAdapter.encodedSizeWithTag(11, share_title_other(shareInfo)) + protoAdapter.encodedSizeWithTag(12, share_link_desc(shareInfo)) + protoAdapter.encodedSizeWithTag(13, share_signature_url(shareInfo)) + protoAdapter.encodedSizeWithTag(14, share_signature_desc(shareInfo)) + protoAdapter.encodedSizeWithTag(15, share_quote(shareInfo)) + protoAdapter.encodedSizeWithTag(16, whatsapp_desc(shareInfo)) + protoAdapter.encodedSizeWithTag(17, share_desc_info(shareInfo)) + protoAdapter.encodedSizeWithTag(18, share_shorten_belong(shareInfo)) + protoAdapter.encodedSizeWithTag(19, share_channel_config(shareInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public ShareInfo decode(ProtoReader protoReader) {
        AnonymousClass1679 anonymousClass1679 = new AnonymousClass1679();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        anonymousClass1679.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        anonymousClass1679.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        anonymousClass1679.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        anonymousClass1679.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        anonymousClass1679.LJ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        anonymousClass1679.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        anonymousClass1679.LJI = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        anonymousClass1679.LJII = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        anonymousClass1679.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        anonymousClass1679.LJIIIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        anonymousClass1679.LJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        anonymousClass1679.LJIIJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        anonymousClass1679.LJIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 14:
                        anonymousClass1679.LJIILIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        anonymousClass1679.LJIILJJIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 16:
                        anonymousClass1679.LJIILL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        anonymousClass1679.LJIILLIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 18:
                        anonymousClass1679.LJIIZILJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 19:
                        anonymousClass1679.LJIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                ShareInfo shareInfo = new ShareInfo();
                String str = anonymousClass1679.LIZ;
                if (str != null) {
                    shareInfo.shareUrl = str;
                }
                String str2 = anonymousClass1679.LIZIZ;
                if (str2 != null) {
                    shareInfo.shareWeiboDesc = str2;
                }
                String str3 = anonymousClass1679.LIZJ;
                if (str3 != null) {
                    shareInfo.shareDesc = str3;
                }
                String str4 = anonymousClass1679.LIZLLL;
                if (str4 != null) {
                    shareInfo.shareTitle = str4;
                }
                UrlModel urlModel = anonymousClass1679.LJ;
                if (urlModel != null) {
                    shareInfo.qrCodeUrls = urlModel;
                }
                String str5 = anonymousClass1679.LJFF;
                if (str5 != null) {
                    shareInfo.goodsManagerUrl = str5;
                }
                UrlModel urlModel2 = anonymousClass1679.LJI;
                if (urlModel2 != null) {
                    shareInfo.imageUrls = urlModel2;
                }
                Integer num = anonymousClass1679.LJII;
                if (num != null) {
                    shareInfo.boolPersist = num.intValue();
                }
                String str6 = anonymousClass1679.LJIIIIZZ;
                if (str6 != null) {
                    shareInfo.goodsRecUrl = str6;
                }
                String str7 = anonymousClass1679.LJIIIZ;
                if (str7 != null) {
                    shareInfo.shareTitleMyself = str7;
                }
                String str8 = anonymousClass1679.LJIIJ;
                if (str8 != null) {
                    shareInfo.shareTitleOther = str8;
                }
                String str9 = anonymousClass1679.LJIIJJI;
                if (str9 != null) {
                    shareInfo.shareLinkDesc = str9;
                }
                String str10 = anonymousClass1679.LJIIL;
                if (str10 != null) {
                    shareInfo.shareSignatureUrl = str10;
                }
                String str11 = anonymousClass1679.LJIILIIL;
                if (str11 != null) {
                    shareInfo.shareSignatureDesc = str11;
                }
                String str12 = anonymousClass1679.LJIILJJIL;
                if (str12 != null) {
                    shareInfo.shareQuote = str12;
                }
                String str13 = anonymousClass1679.LJIILL;
                if (str13 != null) {
                    shareInfo.whatsappShareDesc = str13;
                }
                String str14 = anonymousClass1679.LJIILLIIL;
                if (str14 != null) {
                    shareInfo.shareDescInfo = str14;
                }
                String str15 = anonymousClass1679.LJIIZILJ;
                if (str15 != null) {
                    shareInfo.shareShortenBelong = str15;
                }
                String str16 = anonymousClass1679.LJIJ;
                if (str16 != null) {
                    shareInfo.shareChannelConfig = str16;
                }
                return shareInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, ShareInfo shareInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, share_url(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, share_weibo_desc(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, share_desc(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, share_title(shareInfo));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 5, share_qrcode_url(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, manage_goods_url(shareInfo));
        protoAdapter2.encodeWithTag(protoWriter, 7, share_image_url(shareInfo));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, bool_persist(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 9, goods_rec_url(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 10, share_title_myself(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 11, share_title_other(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 12, share_link_desc(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 13, share_signature_url(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 14, share_signature_desc(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 15, share_quote(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 16, whatsapp_desc(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 17, share_desc_info(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 18, share_shorten_belong(shareInfo));
        protoAdapter.encodeWithTag(protoWriter, 19, share_channel_config(shareInfo));
    }
}
