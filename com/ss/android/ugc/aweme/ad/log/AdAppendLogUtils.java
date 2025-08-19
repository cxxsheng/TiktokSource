package com.ss.android.ugc.aweme.ad.log;

import X.AbstractC20793016Ib;
import X.C1007470cDO;
import X.C1289540jYL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class AdAppendLogUtils implements IAdAppendLogService {
    public static volatile AdAppendLogUtils LIZ;

    public static AdAppendLogUtils LJIIIZ() {
        if (LIZ == null) {
            synchronized (AdAppendLogUtils.class) {
                if (LIZ == null) {
                    LIZ = new AdAppendLogUtils();
                }
            }
        }
        return LIZ;
    }

    public static IAdAppendLogService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdAppendLogService.class, false);
        if (serviceFromMap != null) {
            return (IAdAppendLogService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final String LIZLLL(String str) {
        if (str != null) {
            return LJFF(AwemeService.LJIJI().getAwemeById(str));
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final String LJFF(Aweme aweme) {
        String str;
        int iIntValue;
        Integer numIsBizAccount;
        if (aweme == null) {
            return "0";
        }
        User author = aweme.getAuthor();
        if (author != null) {
            str = author.accountCertInfo;
        } else {
            str = null;
        }
        UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str);
        if (userCertInfoFromJsonString != null && (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) != null) {
            iIntValue = numIsBizAccount.intValue();
        } else {
            iIntValue = 0;
        }
        return String.valueOf(iIntValue);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final Map<String, String> LJII(Aweme aweme) {
        int iIntValue;
        Integer numIsBizAccount;
        String str = null;
        if (aweme == null) {
            return null;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            str = author.accountCertInfo;
        }
        UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str);
        if (userCertInfoFromJsonString != null && (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) != null) {
            iIntValue = numIsBizAccount.intValue();
        } else {
            iIntValue = 0;
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("clue_is_biz_account", String.valueOf(iIntValue)));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final Map<String, String> LIZ(Aweme aweme) {
        String starAtlasLogExtra;
        if (aweme == null) {
            return null;
        }
        String strValueOf = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme));
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null && (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) != null) {
            str = starAtlasLogExtra;
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_from_ad", strValueOf), TuplesKt.to("aweme_id", aid), TuplesKt.to("star_atlas_log_extra", str));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final void LJ(EventMapBuilder builder, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("is_ad");
            if (ProfileManager.VERSION.equals(strOptString)) {
                builder.appendParam("is_ad", strOptString);
                builder.appendParam("is_double_stock", jSONObject.optString("is_double_stock"));
                builder.appendParam("is_soft_ad", jSONObject.optString("is_soft_ad"));
                builder.appendParam("from_hot_group_id", jSONObject.optString("from_hot_group_id"));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final void LIZJ(Aweme aweme, Object builder) {
        String str;
        int iIntValue;
        Integer numIsBizAccount;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (aweme == null) {
            return;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            str = author.accountCertInfo;
        } else {
            str = null;
        }
        UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str);
        if (userCertInfoFromJsonString != null && (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) != null) {
            iIntValue = numIsBizAccount.intValue();
        } else {
            iIntValue = 0;
        }
        if (builder instanceof EventMapBuilder) {
            ((EventMapBuilder) builder).appendParam("clue_is_biz_account", iIntValue);
            return;
        }
        if (builder instanceof C1007470cDO) {
            ((C1007470cDO) builder).LIZ(iIntValue, "clue_is_biz_account");
            return;
        }
        if (builder instanceof EventJsonBuilder) {
            ((EventJsonBuilder) builder).addValuePair("clue_is_biz_account", Integer.valueOf(iIntValue));
        } else if (builder instanceof AbstractC20793016Ib) {
            ((AbstractC20793016Ib) builder).LIZLLL("clue_is_biz_account", String.valueOf(iIntValue));
        } else {
            if (!(builder instanceof C1289540jYL)) {
                return;
            }
            ((C1289540jYL) builder).LIZ(Integer.valueOf(iIntValue), "clue_is_biz_account");
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final void LIZIZ(Aweme aweme, Object builder) {
        String starAtlasLogExtra;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (aweme == null) {
            return;
        }
        String strValueOf = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme));
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null) {
            starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra();
        } else {
            starAtlasLogExtra = null;
        }
        if (builder instanceof EventMapBuilder) {
            EventMapBuilder eventMapBuilder = (EventMapBuilder) builder;
            eventMapBuilder.appendParam("is_from_ad", strValueOf);
            eventMapBuilder.appendParam("aweme_id", aweme.getAid());
            if (starAtlasLogExtra != null) {
                eventMapBuilder.appendParam("star_atlas_log_extra", starAtlasLogExtra);
                return;
            }
            return;
        }
        if (builder instanceof C1007470cDO) {
            C1007470cDO c1007470cDO = (C1007470cDO) builder;
            c1007470cDO.LIZLLL("is_from_ad", strValueOf);
            c1007470cDO.LIZLLL("aweme_id", aweme.getAid());
            if (starAtlasLogExtra == null) {
                return;
            }
            c1007470cDO.LIZLLL("star_atlas_log_extra", starAtlasLogExtra);
            return;
        }
        if (builder instanceof EventJsonBuilder) {
            EventJsonBuilder eventJsonBuilder = (EventJsonBuilder) builder;
            eventJsonBuilder.addValuePair("is_from_ad", strValueOf);
            eventJsonBuilder.addValuePair("aweme_id", aweme.getAid());
            if (starAtlasLogExtra == null) {
                return;
            }
            eventJsonBuilder.addValuePair("star_atlas_log_extra", starAtlasLogExtra);
            return;
        }
        if (builder instanceof AbstractC20793016Ib) {
            AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) builder;
            abstractC20793016Ib.LIZLLL("is_from_ad", strValueOf);
            abstractC20793016Ib.LIZLLL("aweme_id", aweme.getAid());
            if (starAtlasLogExtra == null) {
                return;
            }
            abstractC20793016Ib.LIZLLL("star_atlas_log_extra", starAtlasLogExtra);
            return;
        }
        if (!(builder instanceof C1289540jYL)) {
            return;
        }
        C1289540jYL c1289540jYL = (C1289540jYL) builder;
        c1289540jYL.LIZIZ("is_from_ad", strValueOf);
        c1289540jYL.LIZIZ("aweme_id", aweme.getAid());
        if (starAtlasLogExtra == null) {
            return;
        }
        c1289540jYL.LIZIZ("star_atlas_log_extra", starAtlasLogExtra);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService
    public final void LJI(Aweme aweme, Object builder) {
        boolean zIsAd;
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (aweme != null) {
            zIsAd = aweme.isAd();
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            zIsAd = false;
            awemeRawAdLIZIZ = null;
        }
        boolean z = builder instanceof EventMapBuilder;
        String str7 = ProfileManager.VERSION;
        if (z) {
            EventMapBuilder eventMapBuilder = (EventMapBuilder) builder;
            if (!zIsAd) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_ad", str5);
            if (awemeRawAdLIZIZ != null) {
                if (awemeRawAdLIZIZ.isHardAd()) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                eventMapBuilder.appendParam("is_soft_ad", str6);
                if (!awemeRawAdLIZIZ.isDoubleStock()) {
                    str7 = "0";
                }
                eventMapBuilder.appendParam("is_double_stock", str7);
                return;
            }
            return;
        }
        if (builder instanceof EventJsonBuilder) {
            EventJsonBuilder eventJsonBuilder = (EventJsonBuilder) builder;
            if (!zIsAd) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            eventJsonBuilder.addValuePair("is_ad", str3);
            if (awemeRawAdLIZIZ == null) {
                return;
            }
            if (awemeRawAdLIZIZ.isHardAd()) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            eventJsonBuilder.addValuePair("is_soft_ad", str4);
            if (!awemeRawAdLIZIZ.isDoubleStock()) {
                str7 = "0";
            }
            eventJsonBuilder.addValuePair("is_double_stock", str7);
            return;
        }
        if (!(builder instanceof AbstractC20793016Ib)) {
            return;
        }
        AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) builder;
        if (!zIsAd) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        abstractC20793016Ib.LIZLLL("is_ad", str);
        if (awemeRawAdLIZIZ == null) {
            return;
        }
        if (awemeRawAdLIZIZ.isHardAd()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        abstractC20793016Ib.LIZLLL("is_soft_ad", str2);
        if (!awemeRawAdLIZIZ.isDoubleStock()) {
            str7 = "0";
        }
        abstractC20793016Ib.LIZLLL("is_double_stock", str7);
    }
}
