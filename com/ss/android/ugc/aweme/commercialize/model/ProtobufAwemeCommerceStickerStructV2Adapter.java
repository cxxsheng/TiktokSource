package com.ss.android.ugc.aweme.commercialize.model;

import X.C407960FsN;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public final class ProtobufAwemeCommerceStickerStructV2Adapter extends ProtoAdapter<CommerceStickerInfo> {
    public ProtobufAwemeCommerceStickerStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommerceStickerInfo.class);
    }

    public UrlModel icon_url(CommerceStickerInfo commerceStickerInfo) {
        return commerceStickerInfo.iconUrl;
    }

    public String letters(CommerceStickerInfo commerceStickerInfo) {
        return commerceStickerInfo.letters;
    }

    public String open_url(CommerceStickerInfo commerceStickerInfo) {
        return commerceStickerInfo.openUrl;
    }

    public String web_url(CommerceStickerInfo commerceStickerInfo) {
        return commerceStickerInfo.webUrl;
    }

    public String web_url_title(CommerceStickerInfo commerceStickerInfo) {
        return commerceStickerInfo.webUrlTitle;
    }

    public Long commerce_sticker_id(CommerceStickerInfo commerceStickerInfo) {
        return Long.valueOf(commerceStickerInfo.commerceStickerId);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommerceStickerInfo commerceStickerInfo) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, commerce_sticker_id(commerceStickerInfo)) + UrlModel.ADAPTER.encodedSizeWithTag(2, icon_url(commerceStickerInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, letters(commerceStickerInfo)) + protoAdapter.encodedSizeWithTag(4, open_url(commerceStickerInfo)) + protoAdapter.encodedSizeWithTag(5, web_url(commerceStickerInfo)) + protoAdapter.encodedSizeWithTag(6, web_url_title(commerceStickerInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommerceStickerInfo decode(ProtoReader protoReader) {
        C407960FsN c407960FsN = new C407960FsN();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c407960FsN.LIZ = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        c407960FsN.LIZIZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        c407960FsN.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c407960FsN.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c407960FsN.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c407960FsN.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                CommerceStickerInfo commerceStickerInfo = new CommerceStickerInfo();
                Long l = c407960FsN.LIZ;
                if (l != null) {
                    commerceStickerInfo.commerceStickerId = l.longValue();
                }
                UrlModel urlModel = c407960FsN.LIZIZ;
                if (urlModel != null) {
                    commerceStickerInfo.iconUrl = urlModel;
                }
                String str = c407960FsN.LIZJ;
                if (str != null) {
                    commerceStickerInfo.letters = str;
                }
                String str2 = c407960FsN.LIZLLL;
                if (str2 != null) {
                    commerceStickerInfo.openUrl = str2;
                }
                String str3 = c407960FsN.LJ;
                if (str3 != null) {
                    commerceStickerInfo.webUrl = str3;
                }
                String str4 = c407960FsN.LJFF;
                if (str4 != null) {
                    commerceStickerInfo.webUrlTitle = str4;
                }
                return commerceStickerInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommerceStickerInfo commerceStickerInfo) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, commerce_sticker_id(commerceStickerInfo));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, icon_url(commerceStickerInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 3, letters(commerceStickerInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, open_url(commerceStickerInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, web_url(commerceStickerInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, web_url_title(commerceStickerInfo));
    }
}
