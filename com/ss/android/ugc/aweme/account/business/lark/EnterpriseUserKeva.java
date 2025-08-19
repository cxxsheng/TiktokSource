package com.ss.android.ugc.aweme.account.business.lark;

import X.C1020003s3;
import X.C800460VLl;
import X.C810080VjP;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class EnterpriseUserKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(213));

    public static Keva LIZLLL() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ() {
        String strLIZLLL = C800460VLl.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_source_");
        sb.append(strLIZLLL);
        String string = kevaLIZLLL.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static int LIZJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_type_");
        sb.append(uid);
        return kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0);
    }

    public static String LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_identity_");
        sb.append(uid);
        String string = kevaLIZLLL.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operator_mobile_");
        sb.append(uid);
        String string = kevaLIZLLL.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LJI(C810080VjP c810080VjP) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (c810080VjP != null && (jSONObject = c810080VjP.LJIILJJIL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("userId: ");
            sb.append(c810080VjP.LIZ);
            sb.append(",enterpriseUserType: ");
            sb.append(jSONObject.optInt("passport_enterprise_user_type"));
            sb.append("enterpriseSource: ");
            sb.append(jSONObject.optString("source"));
            AccountLog.LIZJ("EnterpriseUserKeva", StringBuilderCache.release(sb));
            String uid = String.valueOf(c810080VjP.LIZ);
            int iOptInt = jSONObject.optInt("passport_enterprise_user_type", 0);
            Intrinsics.checkNotNullParameter(uid, "uid");
            Keva kevaLIZLLL = LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("account_type_");
            sb2.append(uid);
            kevaLIZLLL.storeInt(StringBuilderCache.release(sb2), iOptInt);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setEnterpriseUserType, userId: ");
            sb3.append(uid);
            sb3.append(" type: ");
            sb3.append(iOptInt);
            AccountLog.LIZJ("EnterpriseUserKeva", StringBuilderCache.release(sb3));
            String str = LiveAudienceAvatarConfig.DEFAULT;
            String strOptString = jSONObject.optString("source", LiveAudienceAvatarConfig.DEFAULT);
            if (strOptString.length() != 0) {
                str = strOptString;
            }
            Intrinsics.checkNotNull(str);
            Keva kevaLIZLLL2 = LIZLLL();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("account_source_");
            sb4.append(uid);
            kevaLIZLLL2.storeString(StringBuilderCache.release(sb4), str);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("setEnterpriseSource, userId: ");
            sb5.append(uid);
            sb5.append(" source: ");
            sb5.append(str);
            AccountLog.LIZJ("EnterpriseUserKeva", StringBuilderCache.release(sb5));
            String str2 = "";
            if (iOptInt > 1) {
                String strOptString2 = jSONObject.optString("email");
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                LJFF(uid, strOptString2);
            }
            if (!C1020003s3.LIZIZ(jSONObject.optString("business_identity_name"))) {
                String strOptString3 = jSONObject.optString("business_identity_name");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                Keva kevaLIZLLL3 = LIZLLL();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("account_identity_");
                sb6.append(uid);
                kevaLIZLLL3.storeString(StringBuilderCache.release(sb6), strOptString3);
            }
            if (jSONObject.has("oper_staff_relation_info") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("oper_staff_relation_info")) != null) {
                String strOptString4 = jSONObjectOptJSONObject.optString("mobile");
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                LJIIIIZZ(uid, strOptString4);
                LJII(jSONObjectOptJSONObject.optInt("has_password", -1), uid);
                String strOptString5 = jSONObjectOptJSONObject.optString("sec_oper_staff_user_id");
                if (strOptString5 != null) {
                    str2 = strOptString5;
                }
                LJIIJ(uid, str2);
                LJIIIZ(jSONObjectOptJSONObject.optInt("relation_mobile_country_code"), uid);
            }
        }
    }

    public static void LJII(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operator_has_password_");
        sb.append(uid);
        kevaLIZLLL.storeInt(StringBuilderCache.release(sb), i);
    }

    public static void LJIIIZ(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operator_mobile_country_code_");
        sb.append(uid);
        kevaLIZLLL.storeInt(StringBuilderCache.release(sb), i);
    }

    public static void LJFF(String uid, String emailInfo) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(emailInfo, "emailInfo");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("email_");
        sb.append(uid);
        kevaLIZLLL.storeString(StringBuilderCache.release(sb), emailInfo);
    }

    public static void LJIIIIZZ(String uid, String mobile) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operator_mobile_");
        sb.append(uid);
        kevaLIZLLL.storeString(StringBuilderCache.release(sb), mobile);
    }

    public static void LJIIJ(String uid, String operatorUserId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(operatorUserId, "operatorUserId");
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operator_user_id_");
        sb.append(uid);
        kevaLIZLLL.storeString(StringBuilderCache.release(sb), operatorUserId);
    }
}
