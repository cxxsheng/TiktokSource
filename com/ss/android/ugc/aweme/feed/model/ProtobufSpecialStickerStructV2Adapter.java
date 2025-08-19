package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes40.dex */
public final class ProtobufSpecialStickerStructV2Adapter extends ProtoAdapter<SpecialSticker> {

    public static final class ProtoBuilder {
        public String compliance_data;
        public UrlModel icon_url;
        public String link;
        public String open_url;
        public String sticker_id;
        public Integer sticker_type;
        public String title;
    }

    public ProtobufSpecialStickerStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SpecialSticker.class);
    }

    public String compliance_data(SpecialSticker specialSticker) {
        return specialSticker.complianceData;
    }

    public UrlModel icon_url(SpecialSticker specialSticker) {
        return specialSticker.iconUrl;
    }

    public String link(SpecialSticker specialSticker) {
        return specialSticker.linkUrl;
    }

    public String open_url(SpecialSticker specialSticker) {
        return specialSticker.openUrl;
    }

    public String sticker_id(SpecialSticker specialSticker) {
        return specialSticker.stickerId;
    }

    public String title(SpecialSticker specialSticker) {
        return specialSticker.title;
    }

    public Integer sticker_type(SpecialSticker specialSticker) {
        return Integer.valueOf(specialSticker.stickerType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SpecialSticker specialSticker) {
        int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, sticker_type(specialSticker));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, link(specialSticker)) + protoAdapter.encodedSizeWithTag(3, title(specialSticker)) + protoAdapter.encodedSizeWithTag(4, sticker_id(specialSticker)) + UrlModel.ADAPTER.encodedSizeWithTag(5, icon_url(specialSticker)) + protoAdapter.encodedSizeWithTag(6, open_url(specialSticker)) + protoAdapter.encodedSizeWithTag(7, compliance_data(specialSticker));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SpecialSticker decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.sticker_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.link = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.sticker_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.icon_url = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.open_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.compliance_data = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                SpecialSticker specialSticker = new SpecialSticker();
                Integer num = protoBuilder.sticker_type;
                if (num != null) {
                    specialSticker.stickerType = num.intValue();
                }
                String str = protoBuilder.link;
                if (str != null) {
                    specialSticker.linkUrl = str;
                }
                String str2 = protoBuilder.title;
                if (str2 != null) {
                    specialSticker.title = str2;
                }
                String str3 = protoBuilder.sticker_id;
                if (str3 != null) {
                    specialSticker.stickerId = str3;
                }
                UrlModel urlModel = protoBuilder.icon_url;
                if (urlModel != null) {
                    specialSticker.iconUrl = urlModel;
                }
                String str4 = protoBuilder.open_url;
                if (str4 != null) {
                    specialSticker.openUrl = str4;
                }
                String str5 = protoBuilder.compliance_data;
                if (str5 != null) {
                    specialSticker.complianceData = str5;
                }
                return specialSticker;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SpecialSticker specialSticker) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, sticker_type(specialSticker));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, link(specialSticker));
        protoAdapter.encodeWithTag(protoWriter, 3, title(specialSticker));
        protoAdapter.encodeWithTag(protoWriter, 4, sticker_id(specialSticker));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 5, icon_url(specialSticker));
        protoAdapter.encodeWithTag(protoWriter, 6, open_url(specialSticker));
        protoAdapter.encodeWithTag(protoWriter, 7, compliance_data(specialSticker));
    }
}
