package com.ss.android.ugc.aweme.commercialize.log;

import X.C19818112Zc;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IAdLogService {
    C19818112Zc LIZ(String str, String str2, String str3, String str4, String str5, String str6);

    C19818112Zc LIZIZ(String str, String str2, AwemeRawAd awemeRawAd, String str3, Boolean bool, JSONObject jSONObject);

    C19818112Zc LIZJ(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, JSONObject jSONObject);

    void LIZLLL(String str, String str2, String str3, String str4, long j, JSONObject jSONObject);

    C19818112Zc LJ(String str, AwemeRawAd awemeRawAd, String str2, String str3);

    void LJFF(String str, String str2, String str3, JSONObject jSONObject);

    C19818112Zc onAdEventWithRefer(String str, String str2, AwemeRawAd awemeRawAd, String str3);

    void onV1AdEvent(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd);
}
