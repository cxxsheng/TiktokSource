package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes49.dex */
public final class ProtobufStarAtlasLinkStructV2Adapter extends ProtoAdapter<StarAtlasLink> {

    public static final class ProtoBuilder {
        public UrlModel avatar_icon;
        public String compliance_data;
        public String download_url;
        public String id;
        public String open_url;
        public String sub_title;
        public String title;
        public String web_url;
    }

    public ProtobufStarAtlasLinkStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, StarAtlasLink.class);
    }

    public UrlModel avatar_icon(StarAtlasLink starAtlasLink) {
        return starAtlasLink.avatarIcon;
    }

    public String compliance_data(StarAtlasLink starAtlasLink) {
        return starAtlasLink.complianceData;
    }

    public String download_url(StarAtlasLink starAtlasLink) {
        return starAtlasLink.downloadUrl;
    }

    public String id(StarAtlasLink starAtlasLink) {
        return starAtlasLink.id;
    }

    public String open_url(StarAtlasLink starAtlasLink) {
        return starAtlasLink.openUrl;
    }

    public String sub_title(StarAtlasLink starAtlasLink) {
        return starAtlasLink.subTitle;
    }

    public String title(StarAtlasLink starAtlasLink) {
        return starAtlasLink.title;
    }

    public String web_url(StarAtlasLink starAtlasLink) {
        return starAtlasLink.webUrl;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(StarAtlasLink starAtlasLink) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, id(starAtlasLink)) + protoAdapter.encodedSizeWithTag(2, title(starAtlasLink)) + protoAdapter.encodedSizeWithTag(3, sub_title(starAtlasLink)) + UrlModel.ADAPTER.encodedSizeWithTag(4, avatar_icon(starAtlasLink)) + protoAdapter.encodedSizeWithTag(5, web_url(starAtlasLink)) + protoAdapter.encodedSizeWithTag(6, open_url(starAtlasLink)) + protoAdapter.encodedSizeWithTag(7, compliance_data(starAtlasLink)) + protoAdapter.encodedSizeWithTag(8, download_url(starAtlasLink));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public StarAtlasLink decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.sub_title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.avatar_icon = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.web_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.open_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.compliance_data = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.download_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                StarAtlasLink starAtlasLink = new StarAtlasLink();
                String str = protoBuilder.id;
                if (str != null) {
                    starAtlasLink.id = str;
                }
                String str2 = protoBuilder.title;
                if (str2 != null) {
                    starAtlasLink.title = str2;
                }
                String str3 = protoBuilder.sub_title;
                if (str3 != null) {
                    starAtlasLink.subTitle = str3;
                }
                UrlModel urlModel = protoBuilder.avatar_icon;
                if (urlModel != null) {
                    starAtlasLink.avatarIcon = urlModel;
                }
                String str4 = protoBuilder.web_url;
                if (str4 != null) {
                    starAtlasLink.webUrl = str4;
                }
                String str5 = protoBuilder.open_url;
                if (str5 != null) {
                    starAtlasLink.openUrl = str5;
                }
                String str6 = protoBuilder.compliance_data;
                if (str6 != null) {
                    starAtlasLink.complianceData = str6;
                }
                String str7 = protoBuilder.download_url;
                if (str7 != null) {
                    starAtlasLink.downloadUrl = str7;
                }
                return starAtlasLink;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, StarAtlasLink starAtlasLink) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, id(starAtlasLink));
        protoAdapter.encodeWithTag(protoWriter, 2, title(starAtlasLink));
        protoAdapter.encodeWithTag(protoWriter, 3, sub_title(starAtlasLink));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, avatar_icon(starAtlasLink));
        protoAdapter.encodeWithTag(protoWriter, 5, web_url(starAtlasLink));
        protoAdapter.encodeWithTag(protoWriter, 6, open_url(starAtlasLink));
        protoAdapter.encodeWithTag(protoWriter, 7, compliance_data(starAtlasLink));
        protoAdapter.encodeWithTag(protoWriter, 8, download_url(starAtlasLink));
    }
}
