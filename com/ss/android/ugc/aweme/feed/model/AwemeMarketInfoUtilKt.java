package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.ad.AwemeMarketInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class AwemeMarketInfoUtilKt {
    public static final void LIZ(AwemeMarketInfo awemeMarketInfo, Aweme aweme) {
        boolean z;
        boolean z2;
        boolean z3;
        Object objCreateFailure;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        Long adId;
        Intrinsics.checkNotNullParameter(awemeMarketInfo, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String str = aweme.itemPitayaParam;
        boolean z25 = false;
        if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null && adId.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        awemeMarketInfo.setAd(z);
        awemeMarketInfo.setM3(awemeMarketInfo.isAd());
        if (awemeMarketInfo.isAd() && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdSourceType() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        awemeMarketInfo.setHardAd(z2);
        if (awemeMarketInfo.isAd() && !awemeMarketInfo.isHardAd()) {
            z3 = true;
        } else {
            z3 = false;
        }
        awemeMarketInfo.setSoftAd(z3);
        try {
            if (str == null) {
                str = "{}";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe112", "semar3i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.optInt("is_m2") == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        awemeMarketInfo.setM2(z4);
        if (!awemeMarketInfo.isM2() && !awemeMarketInfo.isM3()) {
            z5 = true;
        } else {
            z5 = false;
        }
        awemeMarketInfo.setM1(z5);
        if (jSONObject.optInt("commerce_level") == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        awemeMarketInfo.setHighLevelCommerce(z6);
        if (jSONObject.optInt("commerce_level") == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        awemeMarketInfo.setWeakLevelCommerce(z7);
        if (jSONObject.optInt("mkt_type") == 2) {
            z8 = true;
        } else {
            z8 = false;
        }
        awemeMarketInfo.setRecECom(z8);
        awemeMarketInfo.setRecLocal(aweme.isLifeItem);
        if (awemeMarketInfo.isAd() && jSONObject.optInt("system_origin") == 12) {
            z9 = true;
        } else {
            z9 = false;
        }
        awemeMarketInfo.setQianchuanAd(z9);
        if (awemeMarketInfo.isAd() && jSONObject.optInt("system_origin") == 72) {
            z10 = true;
        } else {
            z10 = false;
        }
        awemeMarketInfo.setLocalAd(z10);
        if (awemeMarketInfo.isAd() && !awemeMarketInfo.isQianchuanAd() && !awemeMarketInfo.isLocalAd()) {
            z11 = true;
        } else {
            z11 = false;
        }
        awemeMarketInfo.setSystemOriginOther(z11);
        if (awemeMarketInfo.isAd() && (jSONObject.optInt("image_mode") == 228 || jSONObject.optInt("image_mode") == 229 || jSONObject.optInt("is_life_ind_card_ad") == 1 || jSONObject.optInt("is_ad_ssc") == 1)) {
            z12 = true;
        } else {
            z12 = false;
        }
        awemeMarketInfo.setAdSSCard(z12);
        if (awemeMarketInfo.isAd() && jSONObject.optInt("landing_type") == 1) {
            z13 = true;
        } else {
            z13 = false;
        }
        awemeMarketInfo.setClueAd(z13);
        if (awemeMarketInfo.isAd() && jSONObject.optInt("landing_type") == 3) {
            z14 = true;
        } else {
            z14 = false;
        }
        awemeMarketInfo.setDownloadAd(z14);
        if (awemeMarketInfo.isAd() && !awemeMarketInfo.isClueAd() && !awemeMarketInfo.isDownloadAd()) {
            z15 = true;
        } else {
            z15 = false;
        }
        awemeMarketInfo.setLandingTypeOther(z15);
        if (awemeMarketInfo.isAd() && Intrinsics.areEqual(jSONObject.opt("image_mode"), (Object) 166)) {
            z16 = true;
        } else {
            z16 = false;
        }
        awemeMarketInfo.setLiveAd(z16);
        if (awemeMarketInfo.isAd() && !awemeMarketInfo.isLiveAd() && !awemeMarketInfo.isAdSSCard()) {
            z17 = true;
        } else {
            z17 = false;
        }
        awemeMarketInfo.setImageModeOther(z17);
        if (awemeMarketInfo.isM1() && awemeMarketInfo.isRecECom()) {
            z18 = true;
        } else {
            z18 = false;
        }
        awemeMarketInfo.setEcomM1(z18);
        if (awemeMarketInfo.isM2() && awemeMarketInfo.isRecECom()) {
            z19 = true;
        } else {
            z19 = false;
        }
        awemeMarketInfo.setEcomM2(z19);
        if (awemeMarketInfo.isM1() && awemeMarketInfo.isRecLocal()) {
            z20 = true;
        } else {
            z20 = false;
        }
        awemeMarketInfo.setLocalM1(z20);
        if (awemeMarketInfo.isM2() && awemeMarketInfo.isRecLocal()) {
            z21 = true;
        } else {
            z21 = false;
        }
        awemeMarketInfo.setLocalM2(z21);
        if (awemeMarketInfo.isM2() && !awemeMarketInfo.isRecECom() && !awemeMarketInfo.isRecLocal()) {
            z22 = true;
        } else {
            z22 = false;
        }
        awemeMarketInfo.setOtherM2(z22);
        if (aweme.awemeType == 101 && !awemeMarketInfo.isM3()) {
            z23 = true;
        } else {
            z23 = false;
        }
        awemeMarketInfo.setRecLive(z23);
        int i = aweme.awemeType;
        if (i != 145 && i != 140) {
            z24 = false;
        } else {
            z24 = true;
        }
        awemeMarketInfo.setRecSSCard(z24);
        if (awemeMarketInfo.isHardAd() || awemeMarketInfo.isSoftAd() || awemeMarketInfo.isM2() || awemeMarketInfo.isHighLevelCommerce() || awemeMarketInfo.isRecECom() || awemeMarketInfo.isRecLocal() || awemeMarketInfo.isRecLive() || awemeMarketInfo.isRecSSCard() || awemeMarketInfo.isWeakLevelCommerce()) {
            z25 = true;
        }
        awemeMarketInfo.setShouldLog(z25);
    }
}
