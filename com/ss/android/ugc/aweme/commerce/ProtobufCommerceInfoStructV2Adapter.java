package com.ss.android.ugc.aweme.commerce;

import X.C1918480zul;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.util.List;

/* loaded from: classes33.dex */
public final class ProtobufCommerceInfoStructV2Adapter extends ProtoAdapter<CommerceInfo> {
    public ProtobufCommerceInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommerceInfo.class);
    }

    public List<Challenge> challenge_list(CommerceInfo commerceInfo) {
        return commerceInfo.challengeList;
    }

    public UrlModel head_image_url(CommerceInfo commerceInfo) {
        return commerceInfo.headImageUrl;
    }

    public List<OfflineInfo> offline_info_list(CommerceInfo commerceInfo) {
        return commerceInfo.offlineInfoList;
    }

    public String quick_shop_name(CommerceInfo commerceInfo) {
        return commerceInfo.quickShopName;
    }

    public String quick_shop_url(CommerceInfo commerceInfo) {
        return commerceInfo.quickShopUrl;
    }

    public String site_id(CommerceInfo commerceInfo) {
        return commerceInfo.siteId;
    }

    public SmartPhone smart_phone(CommerceInfo commerceInfo) {
        return commerceInfo.smartPhone;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommerceInfo commerceInfo) {
        int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, head_image_url(commerceInfo)) + OfflineInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, offline_info_list(commerceInfo)) + Challenge.ADAPTER.asRepeated().encodedSizeWithTag(3, challenge_list(commerceInfo)) + SmartPhone.ADAPTER.encodedSizeWithTag(4, smart_phone(commerceInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(5, quick_shop_url(commerceInfo)) + protoAdapter.encodedSizeWithTag(6, quick_shop_name(commerceInfo)) + protoAdapter.encodedSizeWithTag(7, site_id(commerceInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommerceInfo decode(ProtoReader protoReader) {
        C1918480zul c1918480zul = new C1918480zul();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1918480zul.LIZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        c1918480zul.LIZIZ.add(OfflineInfo.ADAPTER.decode(protoReader));
                        break;
                    case 3:
                        c1918480zul.LIZJ.add(Challenge.ADAPTER.decode(protoReader));
                        break;
                    case 4:
                        c1918480zul.LIZLLL = SmartPhone.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        c1918480zul.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c1918480zul.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        c1918480zul.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                CommerceInfo commerceInfo = new CommerceInfo();
                UrlModel urlModel = c1918480zul.LIZ;
                if (urlModel != null) {
                    commerceInfo.headImageUrl = urlModel;
                }
                List<OfflineInfo> list = c1918480zul.LIZIZ;
                if (list != null) {
                    commerceInfo.offlineInfoList = list;
                }
                List<Challenge> list2 = c1918480zul.LIZJ;
                if (list2 != null) {
                    commerceInfo.challengeList = list2;
                }
                SmartPhone smartPhone = c1918480zul.LIZLLL;
                if (smartPhone != null) {
                    commerceInfo.smartPhone = smartPhone;
                }
                String str = c1918480zul.LJ;
                if (str != null) {
                    commerceInfo.quickShopUrl = str;
                }
                String str2 = c1918480zul.LJFF;
                if (str2 != null) {
                    commerceInfo.quickShopName = str2;
                }
                String str3 = c1918480zul.LJI;
                if (str3 != null) {
                    commerceInfo.siteId = str3;
                }
                return commerceInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommerceInfo commerceInfo) {
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, head_image_url(commerceInfo));
        OfflineInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, offline_info_list(commerceInfo));
        Challenge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, challenge_list(commerceInfo));
        SmartPhone.ADAPTER.encodeWithTag(protoWriter, 4, smart_phone(commerceInfo));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 5, quick_shop_url(commerceInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, quick_shop_name(commerceInfo));
        protoAdapter.encodeWithTag(protoWriter, 7, site_id(commerceInfo));
    }
}
