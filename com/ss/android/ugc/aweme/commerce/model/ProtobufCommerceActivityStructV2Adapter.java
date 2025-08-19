package com.ss.android.ugc.aweme.commerce.model;

import X.C21418318l8;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes40.dex */
public final class ProtobufCommerceActivityStructV2Adapter extends ProtoAdapter<CommerceActivityStruct> {
    public ProtobufCommerceActivityStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CommerceActivityStruct.class);
    }

    public UrlModel click_track_url_list(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.clickTrackUrlList;
    }

    public String compliance_data(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.complianceData;
    }

    public String config_id(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.configId;
    }

    public UrlModel image(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.image;
    }

    public String jump_open_url(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.jumpOpenUrl;
    }

    public String jump_web_url(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.jumpWebUrl;
    }

    public String lottie(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.sourceUrlLottie;
    }

    public List<ActivityTimeRange> time_range(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.timeRange;
    }

    public String title(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.title;
    }

    public UrlModel track_url_list(CommerceActivityStruct commerceActivityStruct) {
        return commerceActivityStruct.trackUrlList;
    }

    public Integer act_type(CommerceActivityStruct commerceActivityStruct) {
        return Integer.valueOf(commerceActivityStruct.actType);
    }

    public Long appear_time(CommerceActivityStruct commerceActivityStruct) {
        return Long.valueOf(commerceActivityStruct.appearTime);
    }

    public Long end_time(CommerceActivityStruct commerceActivityStruct) {
        return Long.valueOf(commerceActivityStruct.endTime);
    }

    public Integer material_type(CommerceActivityStruct commerceActivityStruct) {
        return Integer.valueOf(commerceActivityStruct.sourceUrlType);
    }

    public Long start_time(CommerceActivityStruct commerceActivityStruct) {
        return Long.valueOf(commerceActivityStruct.startTime);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CommerceActivityStruct commerceActivityStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, act_type(commerceActivityStruct));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, image(commerceActivityStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, jump_web_url(commerceActivityStruct)) + protoAdapter3.encodedSizeWithTag(4, jump_open_url(commerceActivityStruct)) + protoAdapter3.encodedSizeWithTag(5, title(commerceActivityStruct));
        ProtoAdapter<Long> protoAdapter4 = ProtoAdapter.INT64;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(6, start_time(commerceActivityStruct)) + protoAdapter4.encodedSizeWithTag(7, end_time(commerceActivityStruct)) + ActivityTimeRange.ADAPTER.asRepeated().encodedSizeWithTag(8, time_range(commerceActivityStruct)) + protoAdapter2.encodedSizeWithTag(9, track_url_list(commerceActivityStruct)) + protoAdapter2.encodedSizeWithTag(10, click_track_url_list(commerceActivityStruct)) + protoAdapter3.encodedSizeWithTag(11, lottie(commerceActivityStruct)) + protoAdapter.encodedSizeWithTag(12, material_type(commerceActivityStruct)) + protoAdapter4.encodedSizeWithTag(13, appear_time(commerceActivityStruct)) + protoAdapter3.encodedSizeWithTag(14, compliance_data(commerceActivityStruct)) + protoAdapter3.encodedSizeWithTag(15, config_id(commerceActivityStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CommerceActivityStruct decode(ProtoReader protoReader) {
        C21418318l8 c21418318l8 = new C21418318l8();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c21418318l8.LIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        c21418318l8.LIZIZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        c21418318l8.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c21418318l8.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c21418318l8.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c21418318l8.LJFF = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        c21418318l8.LJI = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 8:
                        c21418318l8.LJII.add(ActivityTimeRange.ADAPTER.decode(protoReader));
                        break;
                    case 9:
                        c21418318l8.LJIIIIZZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 10:
                        c21418318l8.LJIIIZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        c21418318l8.LJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        c21418318l8.LJIIJJI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 13:
                        c21418318l8.LJIIL = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 14:
                        c21418318l8.LJIILIIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        c21418318l8.LJIILJJIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                CommerceActivityStruct commerceActivityStruct = new CommerceActivityStruct();
                Integer num = c21418318l8.LIZ;
                if (num != null) {
                    commerceActivityStruct.actType = num.intValue();
                }
                UrlModel urlModel = c21418318l8.LIZIZ;
                if (urlModel != null) {
                    commerceActivityStruct.image = urlModel;
                }
                String str = c21418318l8.LIZJ;
                if (str != null) {
                    commerceActivityStruct.jumpWebUrl = str;
                }
                String str2 = c21418318l8.LIZLLL;
                if (str2 != null) {
                    commerceActivityStruct.jumpOpenUrl = str2;
                }
                String str3 = c21418318l8.LJ;
                if (str3 != null) {
                    commerceActivityStruct.title = str3;
                }
                Long l = c21418318l8.LJFF;
                if (l != null) {
                    commerceActivityStruct.startTime = l.longValue();
                }
                Long l2 = c21418318l8.LJI;
                if (l2 != null) {
                    commerceActivityStruct.endTime = l2.longValue();
                }
                List<ActivityTimeRange> list = c21418318l8.LJII;
                if (list != null) {
                    commerceActivityStruct.timeRange = list;
                }
                UrlModel urlModel2 = c21418318l8.LJIIIIZZ;
                if (urlModel2 != null) {
                    commerceActivityStruct.trackUrlList = urlModel2;
                }
                UrlModel urlModel3 = c21418318l8.LJIIIZ;
                if (urlModel3 != null) {
                    commerceActivityStruct.clickTrackUrlList = urlModel3;
                }
                String str4 = c21418318l8.LJIIJ;
                if (str4 != null) {
                    commerceActivityStruct.sourceUrlLottie = str4;
                }
                Integer num2 = c21418318l8.LJIIJJI;
                if (num2 != null) {
                    commerceActivityStruct.sourceUrlType = num2.intValue();
                }
                Long l3 = c21418318l8.LJIIL;
                if (l3 != null) {
                    commerceActivityStruct.appearTime = l3.longValue();
                }
                String str5 = c21418318l8.LJIILIIL;
                if (str5 != null) {
                    commerceActivityStruct.complianceData = str5;
                }
                String str6 = c21418318l8.LJIILJJIL;
                if (str6 != null) {
                    commerceActivityStruct.configId = str6;
                }
                return commerceActivityStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CommerceActivityStruct commerceActivityStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, act_type(commerceActivityStruct));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 2, image(commerceActivityStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        protoAdapter3.encodeWithTag(protoWriter, 3, jump_web_url(commerceActivityStruct));
        protoAdapter3.encodeWithTag(protoWriter, 4, jump_open_url(commerceActivityStruct));
        protoAdapter3.encodeWithTag(protoWriter, 5, title(commerceActivityStruct));
        ProtoAdapter<Long> protoAdapter4 = ProtoAdapter.INT64;
        protoAdapter4.encodeWithTag(protoWriter, 6, start_time(commerceActivityStruct));
        protoAdapter4.encodeWithTag(protoWriter, 7, end_time(commerceActivityStruct));
        ActivityTimeRange.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, time_range(commerceActivityStruct));
        protoAdapter2.encodeWithTag(protoWriter, 9, track_url_list(commerceActivityStruct));
        protoAdapter2.encodeWithTag(protoWriter, 10, click_track_url_list(commerceActivityStruct));
        protoAdapter3.encodeWithTag(protoWriter, 11, lottie(commerceActivityStruct));
        protoAdapter.encodeWithTag(protoWriter, 12, material_type(commerceActivityStruct));
        protoAdapter4.encodeWithTag(protoWriter, 13, appear_time(commerceActivityStruct));
        protoAdapter3.encodeWithTag(protoWriter, 14, compliance_data(commerceActivityStruct));
        protoAdapter3.encodeWithTag(protoWriter, 15, config_id(commerceActivityStruct));
    }
}
