package com.ss.android.ugc.aweme.feed.anchor;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteAnchorExtension {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final String LIZIZ() {
        String str = this.LIZLLL;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && aweme.getAwemeType() == 68 && Intrinsics.areEqual(this.LIZLLL, "click_comment") && Intrinsics.areEqual(this.LJ, "click_comment_content")) {
            return "click_graphic";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:27:0x0087, B:28:0x0096, B:30:0x009c, B:32:0x00aa, B:34:0x00b2, B:35:0x00ba), top: B:66:0x0087, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6 A[Catch: all -> 0x0116, TryCatch #5 {all -> 0x0116, blocks: (B:10:0x0040, B:12:0x0046, B:38:0x00cb, B:41:0x00db, B:42:0x00f6), top: B:76:0x0040 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(org.json.JSONArray r21) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.GamePromoteAnchorExtension.LIZJ(org.json.JSONArray):java.lang.String");
    }

    public static JSONObject LIZ(String str, JSONArray jSONArray) {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.gam7", "fingai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (!Intrinsics.areEqual(str, jSONObject.optString("game_id", ""))) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } else {
                    return jSONObject;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[PHI: r9
      0x00ac: PHI (r9v1 java.lang.Boolean) = (r9v0 java.lang.Boolean), (r9v11 java.lang.Boolean) binds: [B:33:0x00a9, B:18:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0196  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, org.json.JSONArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final java.lang.String r18, final java.lang.String r19, final java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.GamePromoteAnchorExtension.LIZLLL(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public GamePromoteAnchorExtension(Context ctx, Aweme aweme, String enterFrom, String enterMethod, String enterSubMethod) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterSubMethod, "enterSubMethod");
        this.LIZ = ctx;
        this.LIZIZ = aweme;
        this.LIZJ = enterFrom;
        this.LIZLLL = enterMethod;
        this.LJ = enterSubMethod;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014b A[Catch: JSONException -> 0x0295, TryCatch #1 {JSONException -> 0x0295, blocks: (B:47:0x00a2, B:49:0x00a6, B:52:0x00ae, B:54:0x00b8, B:57:0x00c0, B:59:0x00ca, B:61:0x00ce, B:63:0x00d2, B:64:0x00d4, B:66:0x00da, B:68:0x00de, B:70:0x00e4, B:71:0x00e8, B:78:0x00f9, B:80:0x0115, B:82:0x011b, B:83:0x011f, B:89:0x012d, B:91:0x0137, B:93:0x013b, B:95:0x013f, B:97:0x0143, B:98:0x0145, B:100:0x014b, B:102:0x014f, B:104:0x0155, B:105:0x0159, B:112:0x016a), top: B:229:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0166 A[PHI: r0
      0x0166: PHI (r0v63 java.lang.String) = (r0v62 java.lang.String), (r0v119 java.lang.String) binds: [B:99:0x0149, B:107:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017b A[Catch: JSONException -> 0x028f, TryCatch #8 {JSONException -> 0x028f, blocks: (B:114:0x0177, B:116:0x017b, B:117:0x017f, B:119:0x0190, B:121:0x0196, B:126:0x01a2, B:128:0x01ac, B:130:0x01b2, B:132:0x01b8, B:134:0x01be, B:137:0x01c6, B:139:0x01d4, B:142:0x01dc, B:144:0x01e4, B:147:0x01ec, B:149:0x01fa, B:150:0x01fe, B:152:0x0222, B:154:0x0228, B:155:0x022c, B:157:0x0238), top: B:243:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0190 A[Catch: JSONException -> 0x028f, TryCatch #8 {JSONException -> 0x028f, blocks: (B:114:0x0177, B:116:0x017b, B:117:0x017f, B:119:0x0190, B:121:0x0196, B:126:0x01a2, B:128:0x01ac, B:130:0x01b2, B:132:0x01b8, B:134:0x01be, B:137:0x01c6, B:139:0x01d4, B:142:0x01dc, B:144:0x01e4, B:147:0x01ec, B:149:0x01fa, B:150:0x01fe, B:152:0x0222, B:154:0x0228, B:155:0x022c, B:157:0x0238), top: B:243:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01fa A[Catch: JSONException -> 0x028f, TryCatch #8 {JSONException -> 0x028f, blocks: (B:114:0x0177, B:116:0x017b, B:117:0x017f, B:119:0x0190, B:121:0x0196, B:126:0x01a2, B:128:0x01ac, B:130:0x01b2, B:132:0x01b8, B:134:0x01be, B:137:0x01c6, B:139:0x01d4, B:142:0x01dc, B:144:0x01e4, B:147:0x01ec, B:149:0x01fa, B:150:0x01fe, B:152:0x0222, B:154:0x0228, B:155:0x022c, B:157:0x0238), top: B:243:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0238 A[Catch: JSONException -> 0x028f, TryCatch #8 {JSONException -> 0x028f, blocks: (B:114:0x0177, B:116:0x017b, B:117:0x017f, B:119:0x0190, B:121:0x0196, B:126:0x01a2, B:128:0x01ac, B:130:0x01b2, B:132:0x01b8, B:134:0x01be, B:137:0x01c6, B:139:0x01d4, B:142:0x01dc, B:144:0x01e4, B:147:0x01ec, B:149:0x01fa, B:150:0x01fe, B:152:0x0222, B:154:0x0228, B:155:0x022c, B:157:0x0238), top: B:243:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x031c A[Catch: all -> 0x0348, TryCatch #4 {all -> 0x0348, blocks: (B:207:0x0304, B:210:0x030a, B:212:0x031c, B:213:0x031f, B:215:0x032c, B:216:0x032f, B:219:0x033d, B:220:0x0342), top: B:235:0x0304 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x032c A[Catch: all -> 0x0348, TryCatch #4 {all -> 0x0348, blocks: (B:207:0x0304, B:210:0x030a, B:212:0x031c, B:213:0x031f, B:215:0x032c, B:216:0x032f, B:219:0x033d, B:220:0x0342), top: B:235:0x0304 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[Catch: JSONException -> 0x0295, TryCatch #1 {JSONException -> 0x0295, blocks: (B:47:0x00a2, B:49:0x00a6, B:52:0x00ae, B:54:0x00b8, B:57:0x00c0, B:59:0x00ca, B:61:0x00ce, B:63:0x00d2, B:64:0x00d4, B:66:0x00da, B:68:0x00de, B:70:0x00e4, B:71:0x00e8, B:78:0x00f9, B:80:0x0115, B:82:0x011b, B:83:0x011f, B:89:0x012d, B:91:0x0137, B:93:0x013b, B:95:0x013f, B:97:0x0143, B:98:0x0145, B:100:0x014b, B:102:0x014f, B:104:0x0155, B:105:0x0159, B:112:0x016a), top: B:229:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da A[Catch: JSONException -> 0x0295, TryCatch #1 {JSONException -> 0x0295, blocks: (B:47:0x00a2, B:49:0x00a6, B:52:0x00ae, B:54:0x00b8, B:57:0x00c0, B:59:0x00ca, B:61:0x00ce, B:63:0x00d2, B:64:0x00d4, B:66:0x00da, B:68:0x00de, B:70:0x00e4, B:71:0x00e8, B:78:0x00f9, B:80:0x0115, B:82:0x011b, B:83:0x011f, B:89:0x012d, B:91:0x0137, B:93:0x013b, B:95:0x013f, B:97:0x0143, B:98:0x0145, B:100:0x014b, B:102:0x014f, B:104:0x0155, B:105:0x0159, B:112:0x016a), top: B:229:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5 A[PHI: r0
      0x00f5: PHI (r0v51 java.lang.String) = (r0v50 java.lang.String), (r0v131 java.lang.String) binds: [B:65:0x00d8, B:73:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0115 A[Catch: JSONException -> 0x0295, TryCatch #1 {JSONException -> 0x0295, blocks: (B:47:0x00a2, B:49:0x00a6, B:52:0x00ae, B:54:0x00b8, B:57:0x00c0, B:59:0x00ca, B:61:0x00ce, B:63:0x00d2, B:64:0x00d4, B:66:0x00da, B:68:0x00de, B:70:0x00e4, B:71:0x00e8, B:78:0x00f9, B:80:0x0115, B:82:0x011b, B:83:0x011f, B:89:0x012d, B:91:0x0137, B:93:0x013b, B:95:0x013f, B:97:0x0143, B:98:0x0145, B:100:0x014b, B:102:0x014f, B:104:0x0155, B:105:0x0159, B:112:0x016a), top: B:229:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r29, org.json.JSONArray r30, java.lang.String r31, java.lang.String r32, boolean r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.GamePromoteAnchorExtension.LJ(java.lang.String, org.json.JSONArray, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0281 A[Catch: all -> 0x02d5, TryCatch #4 {all -> 0x02d5, blocks: (B:90:0x0234, B:89:0x0224, B:91:0x0237, B:94:0x0268, B:96:0x026e, B:98:0x0281, B:99:0x028a, B:100:0x0290, B:103:0x02c9, B:101:0x0295), top: B:120:0x0224 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(org.json.JSONObject r30, java.lang.String r31, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r32, org.json.JSONArray r33, java.lang.String r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.GamePromoteAnchorExtension.LJFF(org.json.JSONObject, java.lang.String, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, org.json.JSONArray, java.lang.String, java.lang.String):void");
    }
}
