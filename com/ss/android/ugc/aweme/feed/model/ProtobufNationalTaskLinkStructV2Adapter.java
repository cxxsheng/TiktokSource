package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes40.dex */
public final class ProtobufNationalTaskLinkStructV2Adapter extends ProtoAdapter<NationalTaskLink> {

    public static final class ProtoBuilder {
        public UrlModel avatar_icon;
        public String id;
        public String open_url;
        public String sub_title;
        public String title;
        public String web_url;
    }

    public ProtobufNationalTaskLinkStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, NationalTaskLink.class);
    }

    public UrlModel avatar_icon(NationalTaskLink nationalTaskLink) {
        return nationalTaskLink.avatarIcon;
    }

    public String id(NationalTaskLink nationalTaskLink) {
        return nationalTaskLink.id;
    }

    public String open_url(NationalTaskLink nationalTaskLink) {
        return nationalTaskLink.openUrl;
    }

    public String sub_title(NationalTaskLink nationalTaskLink) {
        return nationalTaskLink.subTitle;
    }

    public String title(NationalTaskLink nationalTaskLink) {
        return nationalTaskLink.title;
    }

    public String web_url(NationalTaskLink nationalTaskLink) {
        return nationalTaskLink.webUrl;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(NationalTaskLink nationalTaskLink) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, id(nationalTaskLink)) + protoAdapter.encodedSizeWithTag(2, title(nationalTaskLink)) + protoAdapter.encodedSizeWithTag(3, sub_title(nationalTaskLink)) + UrlModel.ADAPTER.encodedSizeWithTag(4, avatar_icon(nationalTaskLink)) + protoAdapter.encodedSizeWithTag(5, web_url(nationalTaskLink)) + protoAdapter.encodedSizeWithTag(6, open_url(nationalTaskLink));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public NationalTaskLink decode(ProtoReader protoReader) {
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
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                NationalTaskLink nationalTaskLink = new NationalTaskLink();
                String str = protoBuilder.id;
                if (str != null) {
                    nationalTaskLink.id = str;
                }
                String str2 = protoBuilder.title;
                if (str2 != null) {
                    nationalTaskLink.title = str2;
                }
                String str3 = protoBuilder.sub_title;
                if (str3 != null) {
                    nationalTaskLink.subTitle = str3;
                }
                UrlModel urlModel = protoBuilder.avatar_icon;
                if (urlModel != null) {
                    nationalTaskLink.avatarIcon = urlModel;
                }
                String str4 = protoBuilder.web_url;
                if (str4 != null) {
                    nationalTaskLink.webUrl = str4;
                }
                String str5 = protoBuilder.open_url;
                if (str5 != null) {
                    nationalTaskLink.openUrl = str5;
                }
                return nationalTaskLink;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, NationalTaskLink nationalTaskLink) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, id(nationalTaskLink));
        protoAdapter.encodeWithTag(protoWriter, 2, title(nationalTaskLink));
        protoAdapter.encodeWithTag(protoWriter, 3, sub_title(nationalTaskLink));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, avatar_icon(nationalTaskLink));
        protoAdapter.encodeWithTag(protoWriter, 5, web_url(nationalTaskLink));
        protoAdapter.encodeWithTag(protoWriter, 6, open_url(nationalTaskLink));
    }
}
