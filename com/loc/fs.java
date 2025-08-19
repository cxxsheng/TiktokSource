package com.loc;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class fs {
    public StringBuilder a = new StringBuilder();
    public AMapLocationClientOption b = new AMapLocationClientOption();

    private void a(ey eyVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str2)) {
            a(str, str2, sb);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(str4);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append(str5);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str6)) {
            a(str7, str6, sb, eyVar);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", eyVar.getCityCode());
        bundle.putString("desc", sb.toString());
        bundle.putString("adcode", eyVar.getAdCode());
        eyVar.setExtras(bundle);
        eyVar.g(sb.toString());
        String adCode = eyVar.getAdCode();
        eyVar.setAddress((adCode == null || adCode.trim().length() <= 0 || this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) ? sb.toString() : sb.toString().replace(" ", ""));
    }

    public static void a(ey eyVar, short s) {
        if (GeckoXAdapter.INVALID_BUCKET_ID.equals(eyVar.d())) {
            if (s == 101) {
                s = 100;
            }
            eyVar.setConScenario(s);
        } else {
            if (s == -1) {
                s = 0;
            } else if (s == 0) {
                s = -1;
            }
            eyVar.setConScenario(s);
        }
    }

    private void a(String str, String str2, StringBuilder sb) {
        if (this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            if (str2.equals(str)) {
                return;
            }
            sb.append(str2);
            sb.append(" ");
            return;
        }
        if (str.contains("市") && str.equals(str2)) {
            return;
        }
        sb.append(str2);
        sb.append(" ");
    }

    private void a(String str, String str2, StringBuilder sb, ey eyVar) {
        String strConcat;
        if (TextUtils.isEmpty(str) || this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            sb.append("Near ".concat(String.valueOf(str2)));
            strConcat = "Near ".concat(String.valueOf(str2));
        } else {
            sb.append("靠近");
            sb.append(str2);
            sb.append(" ");
            strConcat = "在" + str2 + "附近";
        }
        eyVar.setDescription(strConcat);
    }

    public static String b(String str) {
        return "[]".equals(str) ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.loc.ey a(com.loc.ey r20, byte[] r21, com.loc.es r22) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.fs.a(com.loc.ey, byte[], com.loc.es):com.loc.ey");
    }

    public final ey a(String str) {
        String strB;
        try {
            ey eyVar = new ey("");
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
            eyVar.setCountry(b(jSONObjectOptJSONObject2.optString("country")));
            String strB2 = b(jSONObjectOptJSONObject2.optString("province"));
            eyVar.setProvince(strB2);
            String strB3 = b(jSONObjectOptJSONObject2.optString("citycode"));
            eyVar.setCityCode(strB3);
            String strOptString = jSONObjectOptJSONObject2.optString("city");
            if (!strB3.endsWith("010") && !strB3.endsWith("021") && !strB3.endsWith("022") && !strB3.endsWith("023")) {
                strOptString = b(strOptString);
                eyVar.setCity(strOptString);
            } else if (strB2 != null && strB2.length() > 0) {
                eyVar.setCity(strB2);
                strOptString = strB2;
            }
            if (TextUtils.isEmpty(strOptString)) {
                eyVar.setCity(strB2);
                strOptString = strB2;
            }
            String strB4 = b(jSONObjectOptJSONObject2.optString("district"));
            eyVar.setDistrict(strB4);
            String strB5 = b(jSONObjectOptJSONObject2.optString("adcode"));
            eyVar.setAdCode(strB5);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("streetNumber");
            String strB6 = b(jSONObjectOptJSONObject3.optString("street"));
            eyVar.setStreet(strB6);
            eyVar.setRoad(strB6);
            String strB7 = b(jSONObjectOptJSONObject3.optString("number"));
            eyVar.setNumber(strB7);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray.length() > 0) {
                strB = b(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0).optString("name"));
                eyVar.setPoiName(strB);
            } else {
                strB = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("aois");
            if (jSONArrayOptJSONArray2.length() > 0) {
                eyVar.setAoiName(b(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, 0).optString("name")));
            }
            a(eyVar, strB2, strOptString, strB4, strB6, strB7, strB, strB5);
            return eyVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final ey a(String str, Context context, bv bvVar, es esVar) {
        ey eyVar = new ey("");
        eyVar.setErrorCode(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(m.e(context));
            String str2 = bvVar.b.get("gsid").get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = bvVar.c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                esVar.f("#0702");
                StringBuilder sb = this.a;
                sb.append("json is error:");
                sb.append(str);
                sb.append(stringBuffer);
                sb.append("#0702");
            }
            String string = JSONObjectProtectorUtils.getString(jSONObject, "status");
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "info");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "infocode");
            if ("0".equals(string)) {
                esVar.f("#0701");
                StringBuilder sb2 = this.a;
                sb2.append("auth fail:");
                sb2.append(string2);
                sb2.append(stringBuffer);
                sb2.append("#0701");
                gb.a(bvVar.d, string3, string2);
            }
        } catch (Throwable th) {
            esVar.f("#0703");
            StringBuilder sb3 = this.a;
            sb3.append("json exception error:");
            sb3.append(th.getMessage());
            sb3.append(stringBuffer);
            sb3.append("#0703");
            fv.a(th, "parser", "paseAuthFailurJson");
        }
        eyVar.setLocationDetail(this.a.toString());
        if (this.a.length() > 0) {
            StringBuilder sb4 = this.a;
            sb4.delete(0, sb4.length());
        }
        return eyVar;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.b = new AMapLocationClientOption();
        } else {
            this.b = aMapLocationClientOption;
        }
    }
}
