package com.ss.android.newmedia.data;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import java.util.HashMap;

/* loaded from: classes26.dex */
public class AppBaseUtils {
    public static String LJ(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            String scheme = Uri.parse(str).getScheme();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            sb.append(AppContextManager.INSTANCE.getAppId());
            String strRelease = StringBuilderCache.release(sb);
            if ("sslocal".equals(scheme) || "localsdk".equals(scheme)) {
                str = str.replace(scheme, strRelease);
                return str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.dat.app9", "trcon1sch", "java/lang/Exception", ProfileManager.VERSION);
        }
        return str;
    }

    public static Boolean LIZJ(Context context, Intent intent) {
        if (intent == null) {
            ALog.d("DefaultWebContainer", "intent is null");
            return Boolean.FALSE;
        }
        Uri data = intent.getData();
        if (data != null && !data.isOpaque()) {
            String string = data.toString();
            if (TextUtils.equals("bullet", data.getQueryParameter("hybrid_sdk_version"))) {
                BulletService.createIBulletServicebyMonsterPlugin(false).open(context, string, intent.getExtras());
                return Boolean.TRUE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add crossplatform tag: ");
            sb.append(string);
            ALog.d("DefaultWebContainer", StringBuilderCache.release(sb));
            intent.putExtra("crossplatform_to_bullet", true);
            BulletService.createIBulletServicebyMonsterPlugin(false).open(context, string, intent.getExtras());
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static TokenCert LIZ(String str, String str2, String str3) {
        TokenCert tokenCertWith = TokenCert.with(str);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            map.put("__CONTAINER_LOAD_URL__", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("sqr_id", str3);
        }
        tokenCertWith.attachCustomInfo(map);
        return tokenCertWith;
    }

    public static void LIZLLL(Context context, String str, String str2, String str3) {
        startAdsAppActivity(context, str, str2, null, LIZ("bpea-bullet_open_appjump", str2, str3), true, false);
    }

    public static void LIZIZ(String str, String str2, boolean z, boolean z2) {
        String str3;
        if (z) {
            HashMap map = new HashMap();
            map.put("url", str);
            map.put("web_url", str2);
            if (z2) {
                str3 = "ad webView auto jump";
            } else {
                str3 = "webView auto jump";
            }
            EnsureManager.ensureNotReachHere(str3, map);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r7.equals(r6) != false) goto L20;
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0147: INVOKE (r1v1 ?? I:java.lang.StringBuilder), (r5 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:117899591), block:B:51:0x0133 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean startAdsAppActivity(android.content.Context r17, final java.lang.String r18, final java.lang.String r19, java.lang.String r20, final com.bytedance.bpea.cert.token.TokenCert r21, final boolean r22, final boolean r23) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.newmedia.data.AppBaseUtils.startAdsAppActivity(android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.bytedance.bpea.cert.token.TokenCert, boolean, boolean):boolean");
    }
}
