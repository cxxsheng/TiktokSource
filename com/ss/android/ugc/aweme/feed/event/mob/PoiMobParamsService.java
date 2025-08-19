package com.ss.android.ugc.aweme.feed.event.mob;

import X.C167M;
import X.C20793116Ic;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.experiment.SearchVideoMobBugfixExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.poi.PoiDouLandlordInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.metrics.poi.IPoiMobParamsService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorSuffixStruct;
import com.ss.android.ugc.aweme.poi.model.PoiDetailTagStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiGrouponIndirectPoiInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class PoiMobParamsService implements IPoiMobParamsService {
    public static volatile PoiMobParamsService LIZ;

    public static PoiMobParamsService LIZLLL() {
        if (LIZ == null) {
            synchronized (PoiMobParamsService.class) {
                if (LIZ == null) {
                    LIZ = new PoiMobParamsService();
                }
            }
        }
        return LIZ;
    }

    public static IPoiMobParamsService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiMobParamsService.class, false);
        if (serviceFromMap != null) {
            return (IPoiMobParamsService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.metrics.poi.IPoiMobParamsService
    public final C20793116Ic LIZ(String mobType) {
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        if (Intrinsics.areEqual(mobType, "video_comment")) {
            return new C20793116Ic() { // from class: X.167R
            };
        }
        if (Intrinsics.areEqual(mobType, "video_follow")) {
            return new C20793116Ic() { // from class: X.167S
            };
        }
        return new C20793116Ic();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.metrics.poi.IPoiMobParamsService
    public final C167M LIZIZ(String mobType) {
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        switch (mobType.hashCode()) {
            case -1618089765:
                if (mobType.equals("video_like")) {
                    return new C167M() { // from class: X.167P
                        public String LJJJJZI = "";

                        @Override // X.C167M, X.C167K
                        public final void LIZLLL(FeedParam feedParam) {
                            super.LIZLLL(feedParam);
                            if (feedParam == null) {
                                return;
                            }
                            this.LJJJJZI = feedParam.getPoiFeedParam().getAwemeId();
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZIZ(Map<String, String> map, String str) throws JSONException {
                            super.LIZIZ(map, str);
                            if (map != null) {
                                AbstractC781320Ue7.LIZ(this.LJJJJZI, "outer_group_id", map);
                            }
                        }
                    };
                }
                break;
            case -1617968008:
                if (mobType.equals("video_play")) {
                    return new C167M() { // from class: X.167L
                        public String LJJLL;
                        public String LJJZ;
                        public String LJJZZI;
                        public String LJJJJZI = "";
                        public String LJJJLIIL = "";
                        public String LJJJLL = "";
                        public String LJJJLZIJ = "";
                        public String LJJJZ = "";
                        public String LJJL = "";
                        public String LJJLI = "";
                        public String LJJLIIIIJ = "";
                        public String LJJLIIIJ = "";
                        public String LJJLIIIJILLIZJL = "";
                        public String LJJLIIIJJI = "";
                        public String LJJLIIIJJIZ = "";
                        public String LJJLIIIJL = "";
                        public String LJJLIIIJLJLI = "";
                        public String LJJLIIIJLLLLLLLZ = "";
                        public String LJJLIIJ = "";
                        public String LJJLIL = "";
                        public String LJJLJ = "";
                        public String LJJLJLI = "";
                        public String LJJZZIII = "";
                        public String LJL = "";
                        public String LJLI = "";
                        public String LJLIIIL = "";
                        public String LJLIIL = "";

                        @Override // X.C167M, X.C167K
                        public final void LIZJ(Aweme aweme) {
                            boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-PoiVideoPlayMobParams_aweme_getlantilongi_from_cache", "");
                            try {
                                LJII(aweme);
                            } finally {
                                if (zTransmitTokenInfo) {
                                    BPEATransmit.restore();
                                }
                            }
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZLLL(FeedParam feedParam) {
                            String str;
                            String asString;
                            String asString2;
                            super.LIZLLL(feedParam);
                            if (feedParam == null) {
                                return;
                            }
                            this.LJJLIIIJJIZ = String.valueOf(feedParam.getIsTravelTips());
                            String backendType = feedParam.getBackendType();
                            String str2 = "";
                            if (backendType == null) {
                                backendType = "";
                            }
                            this.LJFF = backendType;
                            String districtCode = feedParam.getDistrictCode();
                            if (districtCode == null) {
                                districtCode = "";
                            }
                            this.LJJII = districtCode;
                            String subClass = feedParam.getSubClass();
                            if (subClass == null) {
                                subClass = "";
                            }
                            this.LJJIII = subClass;
                            String grouponSignInEnterMethod = feedParam.getGrouponSignInEnterMethod();
                            if (grouponSignInEnterMethod == null) {
                                grouponSignInEnterMethod = "";
                            }
                            this.LJI = grouponSignInEnterMethod;
                            if (feedParam.getPoiFeedParam().getHasPoiTalent()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            this.LJJLIIIJL = str;
                            this.LJJLJ = feedParam.getPoiFeedParam().getAwemeId();
                            this.LJJLJLI = feedParam.getPoiFeedParam().getMTradeOuterGroupType();
                            String poiPageType = feedParam.getPoiPageType();
                            if (poiPageType == null) {
                                poiPageType = "";
                            }
                            this.LJJIIZ = poiPageType;
                            String str3 = feedParam.getPoiFeedParam().getTrackerData().get("query_type");
                            if (str3 == null) {
                                str3 = "";
                            }
                            this.LJJLIIIJLJLI = str3;
                            String strIsImportantPoi = feedParam.isImportantPoi();
                            if (strIsImportantPoi == null) {
                                strIsImportantPoi = "";
                            }
                            this.LJJLIIIJLLLLLLLZ = strIsImportantPoi;
                            String strIsIntentionPage = feedParam.getPoiFeedParam().isIntentionPage();
                            if (strIsIntentionPage == null) {
                                strIsIntentionPage = "";
                            }
                            this.LJJJJZI = strIsIntentionPage;
                            String imChatType = feedParam.getImChatType();
                            if (imChatType == null) {
                                imChatType = "";
                            }
                            this.LJJZZIII = imChatType;
                            String imGroupOwnerIdType = feedParam.getImGroupOwnerIdType();
                            if (imGroupOwnerIdType == null) {
                                imGroupOwnerIdType = "";
                            }
                            this.LJL = imGroupOwnerIdType;
                            String imPrivateType = feedParam.getImPrivateType();
                            if (imPrivateType == null) {
                                imPrivateType = "";
                            }
                            this.LJLIIIL = imPrivateType;
                            String imGroupType = feedParam.getImGroupType();
                            if (imGroupType == null) {
                                imGroupType = "";
                            }
                            this.LJLI = imGroupType;
                            String searchParams = feedParam.getSearchParams();
                            if (searchParams != null && StringUtilKt.isNotNullOrEmpty(searchParams)) {
                                try {
                                    JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), searchParams).getAsJsonObject();
                                    JsonElement jsonElement = asJsonObject.get("search_id");
                                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                                        asString = "";
                                    }
                                    this.LJJLIIJ = asString;
                                    JsonElement jsonElement2 = asJsonObject.get("search_result_id");
                                    if (jsonElement2 != null && (asString2 = jsonElement2.getAsString()) != null) {
                                        str2 = asString2;
                                    }
                                    this.LJJLIL = str2;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ev.mob.poi166", "fep", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.logException(e);
                                }
                            }
                            String str4 = feedParam.getPoiFeedParam().getTrackerData().get("life_share_ext");
                            if (str4 != null && StringUtilKt.isNotNullOrEmpty(str4)) {
                                this.LJIILLIIL = str4;
                            }
                            this.LJLIIL = feedParam.getPoiFeedParam().getSortId();
                        }

                        public final void LJII(Aweme aweme) {
                            PoiItemExtStruct poiItemExtStruct;
                            Boolean boolLJIJI;
                            boolean z;
                            String str;
                            String str2;
                            String serviceType;
                            Integer numValueOf;
                            String minorTagsString;
                            String str3;
                            String string;
                            String groupId;
                            String string2;
                            Long creativeId;
                            String str4;
                            PoiDouLandlordInfoStruct douLandlordInfo;
                            List<PoiDetailTagStruct> poiDetailTagStruct;
                            PoiDetailTagStruct poiDetailTagStruct2;
                            Integer tagType;
                            PoiAnchorSuffixStruct anchorSuffixStruct;
                            Integer suffixType;
                            PoiItemAnchorInfo poiItemAnchorInfo;
                            PoiItemAnchorInfo poiItemAnchorInfo2;
                            PoiItemAnchorTag suffix;
                            PoiExtJsonStruct poiExtJsonStruct;
                            Integer bizType;
                            Integer bizType2;
                            PoiExtJsonStruct poiExtJsonStruct2;
                            super.LIZJ(aweme);
                            if (aweme == null) {
                                return;
                            }
                            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                            PoiStruct poiStruct = aweme.getPoiStruct();
                            LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-PoiVideoPlayMobParams_aweme_getlantilongi_from_cache"));
                            PoiGrouponIndirectPoiInfo poiGrouponIndirectPoiInfoLJJJJZI = iPoiServiceLLJJJJLIIL.LJJJJZI(locationFromCache, poiStruct);
                            String logExtra = null;
                            if (poiStruct != null && (poiExtJsonStruct2 = poiStruct.poiJsonStruct) != null) {
                                poiItemExtStruct = poiExtJsonStruct2.getPoiItemExtStruct();
                            } else {
                                poiItemExtStruct = null;
                            }
                            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
                            if (iPoiMobServiceLJJIJIL != null) {
                                boolLJIJI = iPoiMobServiceLJJIJIL.LJIJI();
                            } else {
                                boolLJIJI = null;
                            }
                            if (Intrinsics.areEqual(boolLJIJI, Boolean.TRUE)) {
                                this.LJJJLIIL = C16EO.LJJ(aweme.getDistance());
                                if (poiStruct != null && poiStruct.poiLatitude != null && poiStruct.poiLongitude != null) {
                                    this.LJJIIJ = String.valueOf(poiStruct.getPoiSubTitleType());
                                    String str5 = this.LJJJLIIL;
                                    if (str5 != null && str5.length() == 0) {
                                        this.LJJJLIIL = PoiMobServiceImpl.LJJIJIL().LJIJ(locationFromCache, poiStruct);
                                    }
                                }
                            } else {
                                if (poiStruct != null && poiStruct.poiLatitude != null && poiStruct.poiLongitude != null) {
                                    this.LJJIIJ = String.valueOf(poiStruct.getPoiSubTitleType());
                                    this.LJJJLIIL = PoiMobServiceImpl.LJJIJIL().LJIJ(locationFromCache, poiStruct);
                                }
                                String str6 = this.LJJJLIIL;
                                if (str6 != null && str6.length() == 0) {
                                    this.LJJJLIIL = C16EO.LJJ(aweme.getDistance());
                                }
                            }
                            if (poiGrouponIndirectPoiInfoLJJJJZI != null && (bizType2 = poiGrouponIndirectPoiInfoLJJJJZI.getBizType()) != null && bizType2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str7 = ProfileManager.VERSION;
                            if (!z) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            this.LJJIIJZLJL = str;
                            if (poiGrouponIndirectPoiInfoLJJJJZI == null || (bizType = poiGrouponIndirectPoiInfoLJJJJZI.getBizType()) == null || bizType.intValue() != 2) {
                                str2 = "0";
                            } else {
                                str2 = ProfileManager.VERSION;
                            }
                            this.LJJLI = str2;
                            String str8 = "";
                            if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (serviceType = poiExtJsonStruct.getServiceType()) == null) {
                                serviceType = "";
                            }
                            this.LJJJLL = serviceType;
                            if (poiItemExtStruct != null && (poiItemAnchorInfo2 = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (suffix = poiItemAnchorInfo2.getSuffix()) != null) {
                                numValueOf = Integer.valueOf(suffix.getType());
                            } else {
                                numValueOf = null;
                            }
                            this.LJJLIIIIJ = String.valueOf(numValueOf);
                            if (poiItemExtStruct == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null || (minorTagsString = poiItemAnchorInfo.getMinorTagsString()) == null) {
                                minorTagsString = "";
                            }
                            this.LJJLIIIJ = minorTagsString;
                            if (poiItemExtStruct == null || (anchorSuffixStruct = poiItemExtStruct.getAnchorSuffixStruct()) == null || (suffixType = anchorSuffixStruct.getSuffixType()) == null || suffixType.intValue() != 3) {
                                str3 = "0";
                            } else {
                                str3 = ProfileManager.VERSION;
                            }
                            this.LJJJLZIJ = str3;
                            if (poiStruct != null && (poiDetailTagStruct = poiStruct.getPoiDetailTagStruct()) != null && (poiDetailTagStruct2 = (PoiDetailTagStruct) CollectionsKt___CollectionsKt.first((List) poiDetailTagStruct)) != null && (tagType = poiDetailTagStruct2.getTagType()) != null) {
                                if (tagType.intValue() == 4) {
                                    this.LJJJZ = "follow";
                                } else if (tagType.intValue() == 3) {
                                    this.LJJJZ = "friend";
                                }
                            }
                            if (!aweme.isTalentAweme()) {
                                str7 = "0";
                            }
                            this.LJJL = str7;
                            PoiStruct poiStruct2 = aweme.getPoiStruct();
                            if (poiStruct2 != null && (douLandlordInfo = poiStruct2.getDouLandlordInfo()) != null) {
                                string = Integer.valueOf(douLandlordInfo.getIsLandlord()).toString();
                            } else {
                                string = null;
                            }
                            this.LJJLIIIJILLIZJL = string;
                            if (((Boolean) SearchVideoMobBugfixExperiment.LIZ.getValue()).booleanValue()) {
                                groupId = aweme.getAid();
                            } else {
                                groupId = aweme.getGroupId();
                            }
                            this.LJIJJ = groupId;
                            HashMap<String, String> mobParams = aweme.getMobParams();
                            if (mobParams != null && (str4 = mobParams.get("tt_log_id")) != null) {
                                str8 = str4;
                            }
                            this.LJJLIIIJJI = str8;
                            AwemeRawAd awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(aweme);
                            if (awemeRawAd != null && (creativeId = awemeRawAd.getCreativeId()) != null) {
                                string2 = creativeId.toString();
                            } else {
                                string2 = null;
                            }
                            this.LJJLL = string2;
                            AwemeRawAd awemeRawAd2 = CommonAdDataBaseUtils.getAwemeRawAd(aweme);
                            if (awemeRawAd2 != null) {
                                logExtra = awemeRawAd2.getLogExtra();
                            }
                            this.LJJZ = logExtra;
                            this.LJJZZI = CommonAdDataBaseUtils.LJJIIZ(aweme);
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZIZ(Map<String, String> map, String str) throws JSONException {
                            super.LIZIZ(map, str);
                            if (map != null) {
                                AbstractC781320Ue7.LIZ(this.LJJJLIIL, "distance_km", map);
                                AbstractC781320Ue7.LIZ(this.LJJJLL, "service_type", map);
                                AbstractC781320Ue7.LIZ(this.LJJJLZIJ, "is_special_city", map);
                                AbstractC781320Ue7.LIZ(this.LJJJZ, "label_type", map);
                                AbstractC781320Ue7.LIZ(this.LJJL, "is_kol_comment_video", map);
                                AbstractC781320Ue7.LIZ(this.LJJLI, "has_mini_app", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIIJ, "suffix", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJ, "minor_tags", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJILLIZJL, "is_dizhu_video", map);
                                AbstractC781320Ue7.LIZ(this.LJI, "sign_coin_method", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJJIZ, "is_travel_tips", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJL, "has_kol_comment", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJJI, "tt_log_id", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJLJLI, "query_type", map);
                                AbstractC781320Ue7.LIZ(this.LJJLIIIJLLLLLLLZ, "is_important_poi", map);
                                AbstractC781320Ue7.LIZ(this.LJJLJ, "outer_group_id", map);
                                AbstractC781320Ue7.LIZ(this.LJJLJLI, "outer_group_type", map);
                                C167M.LJI("search_id", this.LJJLIIJ, map);
                                C167M.LJI("search_result_id", this.LJJLIL, map);
                                AbstractC781320Ue7.LIZ(this.LJIJJ, "list_item_id", map);
                                AbstractC781320Ue7.LIZ(this.LJJJJZI, "is_intention_page", map);
                                AbstractC781320Ue7.LIZ(this.LJJLL, "cid", map);
                                AbstractC781320Ue7.LIZ(this.LJJZ, "log_extra", map);
                                AbstractC781320Ue7.LIZ(this.LJJZZI, "is_other_channel", map);
                                AbstractC781320Ue7.LIZ(this.LJJZZIII, "chat_type", map);
                                AbstractC781320Ue7.LIZ(this.LJL, "group_owner_type", map);
                                AbstractC781320Ue7.LIZ(this.LJLI, "group_type", map);
                                AbstractC781320Ue7.LIZ(this.LJLIIIL, "private_type", map);
                                AbstractC781320Ue7.LIZ(this.LJLIIL, "sort_id", map);
                            }
                        }
                    };
                }
                break;
            case -17674694:
                if (mobType.equals("video_play_finish")) {
                    return new C167M() { // from class: X.167O
                        public String LJJJJZI = "";
                        public String LJJJLIIL = "";
                        public String LJJJLL = "";

                        @Override // X.C167M, X.C167K
                        public final void LIZJ(Aweme aweme) {
                            String groupId;
                            super.LIZJ(aweme);
                            if (aweme == null) {
                                return;
                            }
                            if (((Boolean) SearchVideoMobBugfixExperiment.LIZ.getValue()).booleanValue()) {
                                groupId = aweme.getAid();
                            } else {
                                groupId = aweme.getGroupId();
                            }
                            this.LJIJJ = groupId;
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZLLL(FeedParam feedParam) {
                            String asString;
                            String asString2;
                            super.LIZLLL(feedParam);
                            if (feedParam == null) {
                                return;
                            }
                            this.LJJJLL = feedParam.getPoiFeedParam().getAwemeId();
                            String searchParams = feedParam.getSearchParams();
                            if (searchParams != null && StringUtilKt.isNotNullOrEmpty(searchParams)) {
                                try {
                                    JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), searchParams).getAsJsonObject();
                                    JsonElement jsonElement = asJsonObject.get("search_id");
                                    String str = "";
                                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                                        asString = "";
                                    }
                                    this.LJJJJZI = asString;
                                    JsonElement jsonElement2 = asJsonObject.get("search_result_id");
                                    if (jsonElement2 != null && (asString2 = jsonElement2.getAsString()) != null) {
                                        str = asString2;
                                    }
                                    this.LJJJLIIL = str;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ev.mob.poi179", "fep", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.logException(e);
                                }
                            }
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZIZ(Map<String, String> map, String str) throws JSONException {
                            super.LIZIZ(map, str);
                            if (map != null) {
                                C167M.LJI("search_id", this.LJJJJZI, map);
                                C167M.LJI("search_result_id", this.LJJJLIIL, map);
                                AbstractC781320Ue7.LIZ(this.LJIJJ, "list_item_id", map);
                                AbstractC781320Ue7.LIZ(this.LJJJLL, "outer_group_id", map);
                            }
                        }
                    };
                }
                break;
            case 112202875:
                if (mobType.equals(UGCMonitor.TYPE_VIDEO)) {
                    return new C167M();
                }
                break;
            case 165761588:
                if (mobType.equals("video_play_time")) {
                    return new C167M() { // from class: X.167N
                        public String LJJJJZI = "";
                        public String LJJJLIIL = "";

                        @Override // X.C167M, X.C167K
                        public final void LIZJ(Aweme aweme) {
                            String groupId;
                            super.LIZJ(aweme);
                            if (aweme == null) {
                                return;
                            }
                            if (((Boolean) SearchVideoMobBugfixExperiment.LIZ.getValue()).booleanValue()) {
                                groupId = aweme.getAid();
                            } else {
                                groupId = aweme.getGroupId();
                            }
                            this.LJIJJ = groupId;
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZLLL(FeedParam feedParam) {
                            String str;
                            String asString;
                            String asString2;
                            super.LIZLLL(feedParam);
                            if (feedParam == null) {
                                return;
                            }
                            Map<String, String> trackerData = feedParam.getPoiFeedParam().getTrackerData();
                            String str2 = "";
                            if (trackerData == null || (str = trackerData.get("enter_method")) == null) {
                                str = "";
                            }
                            this.LJIJJLI = str;
                            String searchParams = feedParam.getSearchParams();
                            if (searchParams != null && StringUtilKt.isNotNullOrEmpty(searchParams)) {
                                try {
                                    JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), searchParams).getAsJsonObject();
                                    JsonElement jsonElement = asJsonObject.get("search_id");
                                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                                        asString = "";
                                    }
                                    this.LJJJJZI = asString;
                                    JsonElement jsonElement2 = asJsonObject.get("search_result_id");
                                    if (jsonElement2 != null && (asString2 = jsonElement2.getAsString()) != null) {
                                        str2 = asString2;
                                    }
                                    this.LJJJLIIL = str2;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ev.mob.poi159", "fep", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.logException(e);
                                }
                            }
                        }

                        @Override // X.C167M, X.C167K
                        public final void LIZIZ(Map<String, String> map, String str) throws JSONException {
                            super.LIZIZ(map, str);
                            if (map != null) {
                                C167M.LJI("search_id", this.LJJJJZI, map);
                                C167M.LJI("search_result_id", this.LJJJLIIL, map);
                                AbstractC781320Ue7.LIZ(this.LJIJJ, "list_item_id", map);
                            }
                        }
                    };
                }
                break;
        }
        return new C167M();
    }
}
