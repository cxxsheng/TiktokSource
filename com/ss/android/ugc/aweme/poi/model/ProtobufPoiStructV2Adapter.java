package com.ss.android.ugc.aweme.poi.model;

import X.AnonymousClass1678;
import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.PoiFrontendTypeStruct;
import java.util.List;

/* loaded from: classes38.dex */
public final class ProtobufPoiStructV2Adapter extends ProtoAdapter<PoiStruct> {
    public ProtobufPoiStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PoiStruct.class);
    }

    public Address address_info(PoiStruct poiStruct) {
        return poiStruct.address;
    }

    public String business_area_name(PoiStruct poiStruct) {
        return poiStruct.poiBusinessAreaName;
    }

    public String collected_count(PoiStruct poiStruct) {
        return poiStruct.collectCount;
    }

    public UrlModel cover_hd(PoiStruct poiStruct) {
        return poiStruct.coverHd;
    }

    public UrlModel cover_item(PoiStruct poiStruct) {
        return poiStruct.coverItem;
    }

    public UrlModel cover_large(PoiStruct poiStruct) {
        return poiStruct.coverLarge;
    }

    public UrlModel cover_medium(PoiStruct poiStruct) {
        return poiStruct.coverMedium;
    }

    public UrlModel cover_thumb(PoiStruct poiStruct) {
        return poiStruct.coverThumb;
    }

    public String distance(PoiStruct poiStruct) {
        return poiStruct.distance;
    }

    public UrlModel icon_on_entry(PoiStruct poiStruct) {
        return poiStruct.iconOnEntry;
    }

    public UrlModel icon_on_info(PoiStruct poiStruct) {
        return poiStruct.iconOnInfo;
    }

    public UrlModel icon_on_map(PoiStruct poiStruct) {
        return poiStruct.iconOnMap;
    }

    public Boolean is_at_call_back_collect(PoiStruct poiStruct) {
        return poiStruct.isAtCallBackCollect;
    }

    public Boolean is_food_group_buy(PoiStruct poiStruct) {
        return poiStruct.isFoodGroupBuy;
    }

    public String option_name(PoiStruct poiStruct) {
        return poiStruct.poiOptionName;
    }

    public PoiBackendType poi_backend_type(PoiStruct poiStruct) {
        return poiStruct.poiBackendType;
    }

    public PoiCardStruct poi_card(PoiStruct poiStruct) {
        return poiStruct.poiCard;
    }

    public List<PoiFrontendTypeStruct> poi_frontend_type(PoiStruct poiStruct) {
        return poiStruct.poiFrontendType;
    }

    public String poi_id(PoiStruct poiStruct) {
        return poiStruct.poiId;
    }

    public Double poi_latitude(PoiStruct poiStruct) {
        return poiStruct.poiLatitude;
    }

    public Double poi_longitude(PoiStruct poiStruct) {
        return poiStruct.poiLongitude;
    }

    public String poi_name(PoiStruct poiStruct) {
        return poiStruct.poiName;
    }

    public String poi_rank_desc(PoiStruct poiStruct) {
        return poiStruct.poiRankDesc;
    }

    public String poi_subtitle(PoiStruct poiStruct) {
        return poiStruct.poiSubTitle;
    }

    public String poi_voucher(PoiStruct poiStruct) {
        return poiStruct.poiVoucher;
    }

    public ShareInfo share_info(PoiStruct poiStruct) {
        return poiStruct.shareInfo;
    }

    public Integer show_type(PoiStruct poiStruct) {
        return poiStruct.showType;
    }

    public String sp_source(PoiStruct poiStruct) {
        return poiStruct.spSource;
    }

    public String type_code(PoiStruct poiStruct) {
        return poiStruct.typeCode;
    }

    public String view_count(PoiStruct poiStruct) {
        return poiStruct.viewCount;
    }

    public List<String> voucher_release_areas(PoiStruct poiStruct) {
        return poiStruct.voucherReleaseAreas;
    }

    public Integer collect_stat(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.collectStatus);
    }

    public Double cost(PoiStruct poiStruct) {
        return Double.valueOf(poiStruct.poiCost);
    }

    public Integer expand_type(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.expandType);
    }

    public Integer icon_type(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.iconType);
    }

    public Boolean is_admin_area(PoiStruct poiStruct) {
        return Boolean.valueOf(poiStruct.isAdminArea);
    }

    public Boolean is_candidate(PoiStruct poiStruct) {
        return Boolean.valueOf(poiStruct.isCandidate);
    }

    public Boolean is_local_city(PoiStruct poiStruct) {
        return Boolean.valueOf(poiStruct.poiIsLocalCity);
    }

    public Integer is_show_halfcard(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.showHalfCard);
    }

    public Boolean is_top_recommend(PoiStruct poiStruct) {
        return Boolean.valueOf(poiStruct.isTopRecommend);
    }

    public Integer item_count(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.itemCount);
    }

    public Integer poi_subtitle_type(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.poiSubTitleType);
    }

    public Integer poi_type(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.poiType);
    }

    public Double rating(PoiStruct poiStruct) {
        return Double.valueOf(poiStruct.poiRating);
    }

    public Integer user_count(PoiStruct poiStruct) {
        return Integer.valueOf(poiStruct.userCount);
    }

    public Boolean within_geo_fence(PoiStruct poiStruct) {
        return Boolean.valueOf(poiStruct.isWithinGeoFence);
    }

    public String ext_json(PoiStruct poiStruct) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), poiStruct.poiJsonStruct);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PoiStruct poiStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, poi_id(poiStruct)) + protoAdapter.encodedSizeWithTag(2, poi_name(poiStruct)) + protoAdapter.encodedSizeWithTag(3, type_code(poiStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, user_count(poiStruct)) + protoAdapter2.encodedSizeWithTag(5, item_count(poiStruct)) + ShareInfo.ADAPTER.encodedSizeWithTag(6, share_info(poiStruct));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(7, cover_hd(poiStruct)) + protoAdapter3.encodedSizeWithTag(8, cover_large(poiStruct)) + protoAdapter3.encodedSizeWithTag(9, cover_medium(poiStruct)) + protoAdapter3.encodedSizeWithTag(10, cover_thumb(poiStruct)) + protoAdapter.encodedSizeWithTag(11, distance(poiStruct)) + Address.ADAPTER.encodedSizeWithTag(12, address_info(poiStruct)) + protoAdapter2.encodedSizeWithTag(13, icon_type(poiStruct)) + protoAdapter2.encodedSizeWithTag(14, collect_stat(poiStruct));
        ProtoAdapter<Double> protoAdapter4 = ProtoAdapter.DOUBLE;
        int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(15, poi_longitude(poiStruct)) + protoAdapter4.encodedSizeWithTag(16, poi_latitude(poiStruct)) + protoAdapter2.encodedSizeWithTag(17, expand_type(poiStruct)) + protoAdapter3.encodedSizeWithTag(18, icon_on_map(poiStruct)) + protoAdapter3.encodedSizeWithTag(19, icon_on_entry(poiStruct)) + protoAdapter3.encodedSizeWithTag(20, icon_on_info(poiStruct)) + protoAdapter2.encodedSizeWithTag(21, poi_type(poiStruct)) + protoAdapter.encodedSizeWithTag(22, poi_voucher(poiStruct)) + protoAdapter4.encodedSizeWithTag(23, rating(poiStruct)) + protoAdapter4.encodedSizeWithTag(24, cost(poiStruct)) + protoAdapter.encodedSizeWithTag(25, poi_rank_desc(poiStruct)) + protoAdapter.encodedSizeWithTag(26, business_area_name(poiStruct));
        ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag4 + protoAdapter5.encodedSizeWithTag(27, is_local_city(poiStruct)) + protoAdapter.encodedSizeWithTag(28, option_name(poiStruct)) + protoAdapter.encodedSizeWithTag(29, poi_subtitle(poiStruct)) + protoAdapter.encodedSizeWithTag(30, sp_source(poiStruct)) + protoAdapter2.encodedSizeWithTag(31, show_type(poiStruct)) + protoAdapter5.encodedSizeWithTag(32, is_candidate(poiStruct)) + PoiCardStruct.ADAPTER.encodedSizeWithTag(33, poi_card(poiStruct)) + protoAdapter2.encodedSizeWithTag(34, poi_subtitle_type(poiStruct)) + protoAdapter.asRepeated().encodedSizeWithTag(35, voucher_release_areas(poiStruct)) + protoAdapter2.encodedSizeWithTag(36, is_show_halfcard(poiStruct)) + PoiFrontendTypeStruct.ADAPTER.asRepeated().encodedSizeWithTag(37, poi_frontend_type(poiStruct)) + PoiBackendType.ADAPTER.encodedSizeWithTag(38, poi_backend_type(poiStruct)) + protoAdapter3.encodedSizeWithTag(39, cover_item(poiStruct)) + protoAdapter5.encodedSizeWithTag(40, is_top_recommend(poiStruct)) + protoAdapter5.encodedSizeWithTag(41, is_admin_area(poiStruct)) + protoAdapter.encodedSizeWithTag(42, collected_count(poiStruct)) + protoAdapter.encodedSizeWithTag(43, view_count(poiStruct)) + protoAdapter5.encodedSizeWithTag(47, within_geo_fence(poiStruct)) + protoAdapter.encodedSizeWithTag(48, ext_json(poiStruct)) + protoAdapter5.encodedSizeWithTag(49, is_food_group_buy(poiStruct)) + protoAdapter5.encodedSizeWithTag(50, is_at_call_back_collect(poiStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PoiStruct decode(ProtoReader protoReader) {
        AnonymousClass1678 anonymousClass1678 = new AnonymousClass1678();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        anonymousClass1678.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        anonymousClass1678.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        anonymousClass1678.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        anonymousClass1678.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        anonymousClass1678.LJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        anonymousClass1678.LJFF = ShareInfo.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        anonymousClass1678.LJI = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        anonymousClass1678.LJII = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 9:
                        anonymousClass1678.LJIIIIZZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 10:
                        anonymousClass1678.LJIIIZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        anonymousClass1678.LJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        anonymousClass1678.LJIIJJI = Address.ADAPTER.decode(protoReader);
                        break;
                    case 13:
                        anonymousClass1678.LJIIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        anonymousClass1678.LJIILIIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 15:
                        anonymousClass1678.LJIILJJIL = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 16:
                        anonymousClass1678.LJIILL = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        anonymousClass1678.LJIILLIIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 18:
                        anonymousClass1678.LJIIZILJ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 19:
                        anonymousClass1678.LJIJ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 20:
                        anonymousClass1678.LJIJI = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 21:
                        anonymousClass1678.LJIJJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        anonymousClass1678.LJIJJLI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        anonymousClass1678.LJIL = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case 24:
                        anonymousClass1678.LJJ = ProtoAdapter.DOUBLE.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        anonymousClass1678.LJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 26:
                        anonymousClass1678.LJJIFFI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        anonymousClass1678.LJJII = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 28:
                        anonymousClass1678.LJJIII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 29:
                        anonymousClass1678.LJJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 30:
                        anonymousClass1678.LJJIIJZLJL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 31:
                        anonymousClass1678.LJJIIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 32:
                        anonymousClass1678.LJJIIZI = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        anonymousClass1678.LJJIJ = PoiCardStruct.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        anonymousClass1678.LJJIJIIJI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        anonymousClass1678.LJJIJIIJIL.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        anonymousClass1678.LJJIJIL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        anonymousClass1678.LJJIJL.add(PoiFrontendTypeStruct.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        anonymousClass1678.LJJIJLIJ = PoiBackendType.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        anonymousClass1678.LJJIL = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 40:
                        anonymousClass1678.LJJIZ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        anonymousClass1678.LJJJ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        anonymousClass1678.LJJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        anonymousClass1678.LJJJIL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    default:
                        protoReader.skip();
                        break;
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                        anonymousClass1678.LJJJJ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 48:
                        anonymousClass1678.LJJJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 49:
                        anonymousClass1678.LJJJJIZL = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 50:
                        anonymousClass1678.LJJJJJ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                PoiStruct poiStruct = new PoiStruct();
                String str = anonymousClass1678.LIZ;
                if (str != null) {
                    poiStruct.poiId = str;
                }
                String str2 = anonymousClass1678.LIZIZ;
                if (str2 != null) {
                    poiStruct.poiName = str2;
                }
                String str3 = anonymousClass1678.LIZJ;
                if (str3 != null) {
                    poiStruct.typeCode = str3;
                }
                Integer num = anonymousClass1678.LIZLLL;
                if (num != null) {
                    poiStruct.userCount = num.intValue();
                }
                Integer num2 = anonymousClass1678.LJ;
                if (num2 != null) {
                    poiStruct.itemCount = num2.intValue();
                }
                ShareInfo shareInfo = anonymousClass1678.LJFF;
                if (shareInfo != null) {
                    poiStruct.shareInfo = shareInfo;
                }
                UrlModel urlModel = anonymousClass1678.LJI;
                if (urlModel != null) {
                    poiStruct.coverHd = urlModel;
                }
                UrlModel urlModel2 = anonymousClass1678.LJII;
                if (urlModel2 != null) {
                    poiStruct.coverLarge = urlModel2;
                }
                UrlModel urlModel3 = anonymousClass1678.LJIIIIZZ;
                if (urlModel3 != null) {
                    poiStruct.coverMedium = urlModel3;
                }
                UrlModel urlModel4 = anonymousClass1678.LJIIIZ;
                if (urlModel4 != null) {
                    poiStruct.coverThumb = urlModel4;
                }
                String str4 = anonymousClass1678.LJIIJ;
                if (str4 != null) {
                    poiStruct.distance = str4;
                }
                Address address = anonymousClass1678.LJIIJJI;
                if (address != null) {
                    poiStruct.address = address;
                }
                Integer num3 = anonymousClass1678.LJIIL;
                if (num3 != null) {
                    poiStruct.iconType = num3.intValue();
                }
                Integer num4 = anonymousClass1678.LJIILIIL;
                if (num4 != null) {
                    poiStruct.collectStatus = num4.intValue();
                }
                Double d = anonymousClass1678.LJIILJJIL;
                if (d != null) {
                    poiStruct.poiLongitude = d;
                }
                Double d2 = anonymousClass1678.LJIILL;
                if (d2 != null) {
                    poiStruct.poiLatitude = d2;
                }
                Integer num5 = anonymousClass1678.LJIILLIIL;
                if (num5 != null) {
                    poiStruct.expandType = num5.intValue();
                }
                UrlModel urlModel5 = anonymousClass1678.LJIIZILJ;
                if (urlModel5 != null) {
                    poiStruct.iconOnMap = urlModel5;
                }
                UrlModel urlModel6 = anonymousClass1678.LJIJ;
                if (urlModel6 != null) {
                    poiStruct.iconOnEntry = urlModel6;
                }
                UrlModel urlModel7 = anonymousClass1678.LJIJI;
                if (urlModel7 != null) {
                    poiStruct.iconOnInfo = urlModel7;
                }
                Integer num6 = anonymousClass1678.LJIJJ;
                if (num6 != null) {
                    poiStruct.poiType = num6.intValue();
                }
                String str5 = anonymousClass1678.LJIJJLI;
                if (str5 != null) {
                    poiStruct.poiVoucher = str5;
                }
                Double d3 = anonymousClass1678.LJIL;
                if (d3 != null) {
                    poiStruct.poiRating = d3.doubleValue();
                }
                Double d4 = anonymousClass1678.LJJ;
                if (d4 != null) {
                    poiStruct.poiCost = d4.doubleValue();
                }
                String str6 = anonymousClass1678.LJJI;
                if (str6 != null) {
                    poiStruct.poiRankDesc = str6;
                }
                String str7 = anonymousClass1678.LJJIFFI;
                if (str7 != null) {
                    poiStruct.poiBusinessAreaName = str7;
                }
                Boolean bool = anonymousClass1678.LJJII;
                if (bool != null) {
                    poiStruct.poiIsLocalCity = bool.booleanValue();
                }
                String str8 = anonymousClass1678.LJJIII;
                if (str8 != null) {
                    poiStruct.poiOptionName = str8;
                }
                String str9 = anonymousClass1678.LJJIIJ;
                if (str9 != null) {
                    poiStruct.poiSubTitle = str9;
                }
                String str10 = anonymousClass1678.LJJIIJZLJL;
                if (str10 != null) {
                    poiStruct.spSource = str10;
                }
                Integer num7 = anonymousClass1678.LJJIIZ;
                if (num7 != null) {
                    poiStruct.showType = num7;
                }
                Boolean bool2 = anonymousClass1678.LJJIIZI;
                if (bool2 != null) {
                    poiStruct.isCandidate = bool2.booleanValue();
                }
                PoiCardStruct poiCardStruct = anonymousClass1678.LJJIJ;
                if (poiCardStruct != null) {
                    poiStruct.poiCard = poiCardStruct;
                }
                Integer num8 = anonymousClass1678.LJJIJIIJI;
                if (num8 != null) {
                    poiStruct.poiSubTitleType = num8.intValue();
                }
                List<String> list = anonymousClass1678.LJJIJIIJIL;
                if (list != null) {
                    poiStruct.voucherReleaseAreas = list;
                }
                Integer num9 = anonymousClass1678.LJJIJIL;
                if (num9 != null) {
                    poiStruct.showHalfCard = num9.intValue();
                }
                List<PoiFrontendTypeStruct> list2 = anonymousClass1678.LJJIJL;
                if (list2 != null) {
                    poiStruct.poiFrontendType = list2;
                }
                PoiBackendType poiBackendType = anonymousClass1678.LJJIJLIJ;
                if (poiBackendType != null) {
                    poiStruct.poiBackendType = poiBackendType;
                }
                UrlModel urlModel8 = anonymousClass1678.LJJIL;
                if (urlModel8 != null) {
                    poiStruct.coverItem = urlModel8;
                }
                Boolean bool3 = anonymousClass1678.LJJIZ;
                if (bool3 != null) {
                    poiStruct.isTopRecommend = bool3.booleanValue();
                }
                Boolean bool4 = anonymousClass1678.LJJJ;
                if (bool4 != null) {
                    poiStruct.isAdminArea = bool4.booleanValue();
                }
                String str11 = anonymousClass1678.LJJJI;
                if (str11 != null) {
                    poiStruct.collectCount = str11;
                }
                String str12 = anonymousClass1678.LJJJIL;
                if (str12 != null) {
                    poiStruct.viewCount = str12;
                }
                Boolean bool5 = anonymousClass1678.LJJJJ;
                if (bool5 != null) {
                    poiStruct.isWithinGeoFence = bool5.booleanValue();
                }
                if (anonymousClass1678.LJJJJI != null) {
                    poiStruct.poiJsonStruct = (PoiExtJsonStruct) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), anonymousClass1678.LJJJJI, PoiExtJsonStruct.class);
                }
                Boolean bool6 = anonymousClass1678.LJJJJIZL;
                if (bool6 != null) {
                    poiStruct.isFoodGroupBuy = bool6;
                }
                Boolean bool7 = anonymousClass1678.LJJJJJ;
                if (bool7 != null) {
                    poiStruct.isAtCallBackCollect = bool7;
                }
                return poiStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PoiStruct poiStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, poi_id(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, poi_name(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, type_code(poiStruct));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 4, user_count(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, item_count(poiStruct));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 6, share_info(poiStruct));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 7, cover_hd(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 8, cover_large(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 9, cover_medium(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 10, cover_thumb(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 11, distance(poiStruct));
        Address.ADAPTER.encodeWithTag(protoWriter, 12, address_info(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 13, icon_type(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 14, collect_stat(poiStruct));
        ProtoAdapter<Double> protoAdapter4 = ProtoAdapter.DOUBLE;
        protoAdapter4.encodeWithTag(protoWriter, 15, poi_longitude(poiStruct));
        protoAdapter4.encodeWithTag(protoWriter, 16, poi_latitude(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 17, expand_type(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 18, icon_on_map(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 19, icon_on_entry(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 20, icon_on_info(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 21, poi_type(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 22, poi_voucher(poiStruct));
        protoAdapter4.encodeWithTag(protoWriter, 23, rating(poiStruct));
        protoAdapter4.encodeWithTag(protoWriter, 24, cost(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 25, poi_rank_desc(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 26, business_area_name(poiStruct));
        ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
        protoAdapter5.encodeWithTag(protoWriter, 27, is_local_city(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 28, option_name(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 29, poi_subtitle(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 30, sp_source(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 31, show_type(poiStruct));
        protoAdapter5.encodeWithTag(protoWriter, 32, is_candidate(poiStruct));
        PoiCardStruct.ADAPTER.encodeWithTag(protoWriter, 33, poi_card(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 34, poi_subtitle_type(poiStruct));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 35, voucher_release_areas(poiStruct));
        protoAdapter2.encodeWithTag(protoWriter, 36, is_show_halfcard(poiStruct));
        PoiFrontendTypeStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 37, poi_frontend_type(poiStruct));
        PoiBackendType.ADAPTER.encodeWithTag(protoWriter, 38, poi_backend_type(poiStruct));
        protoAdapter3.encodeWithTag(protoWriter, 39, cover_item(poiStruct));
        protoAdapter5.encodeWithTag(protoWriter, 40, is_top_recommend(poiStruct));
        protoAdapter5.encodeWithTag(protoWriter, 41, is_admin_area(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 42, collected_count(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 43, view_count(poiStruct));
        protoAdapter5.encodeWithTag(protoWriter, 47, within_geo_fence(poiStruct));
        protoAdapter.encodeWithTag(protoWriter, 48, ext_json(poiStruct));
        protoAdapter5.encodeWithTag(protoWriter, 49, is_food_group_buy(poiStruct));
        protoAdapter5.encodeWithTag(protoWriter, 50, is_at_call_back_collect(poiStruct));
    }
}
