package com.ss.videoarch.liveplayer.model;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.model.c;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a {
    public LiveURL[] LIZ;
    public c LIZIZ;
    public String[] LIZJ;
    public int LIZLLL;
    public int LJ;

    public final int LJJ() {
        return this.LIZLLL;
    }

    public final String LJII() {
        c cVar;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return null;
        }
        return cVar.LIZLLL;
    }

    public final String LJIIIIZZ() {
        c cVar = this.LIZIZ;
        if (cVar == null) {
            return null;
        }
        return cVar.LJJIFFI;
    }

    public final c LJJIFFI() {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar;
        }
        return null;
    }

    public final LiveURL LJIILJJIL() {
        LiveURL[] liveURLArr = this.LIZ;
        if (liveURLArr != null && liveURLArr.length != 0) {
            for (LiveURL liveURL : liveURLArr) {
                if (liveURL.mainURL != null) {
                    return liveURL;
                }
            }
        }
        return null;
    }

    public final String LJJII() {
        c cVar;
        JSONObject jSONObject;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null || (jSONObject = cVar.LIZIZ) == null) {
            return null;
        }
        return jSONObject.optString("stream_name");
    }

    public final boolean LJJIJIIJI() {
        JSONObject jSONObject;
        c cVar = this.LIZIZ;
        if (cVar == null || (jSONObject = cVar.LIZIZ) == null || !jSONObject.has("secret_key")) {
            return false;
        }
        cVar.LJJIFFI = cVar.LIZIZ.optString("secret_key");
        return true;
    }

    public final long LJIJJLI() throws NumberFormatException {
        c cVar;
        JSONObject jSONObject;
        long j = 0;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null && (jSONObject = cVar.LIZIZ) != null && jSONObject.has("ts")) {
            String strOptString = cVar.LIZIZ.optString("ts");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    j = Long.parseLong(strOptString);
                    return j;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.LiveUtils", "palon", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return j;
    }

    public final int LJIIIZ() throws NumberFormatException {
        c cVar;
        JSONObject jSONObjectLJ;
        int i;
        int i2;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            int i3 = cVar.LJJLIIIJ;
            if (i3 >= 0) {
                return i3;
            }
            if (!TextUtils.isEmpty(cVar.LIZLLL)) {
                try {
                    jSONObjectLJ = cVar.LJ(cVar.LIZLLL, "main");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "isHorizontalScreen", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (jSONObjectLJ == null) {
                    MyLog.e("LiveStreamInfo", "sdkParamsJson is null");
                    return -1;
                }
                String[] strArrSplit = jSONObjectLJ.optString("resolution").split("x");
                if (strArrSplit.length == 2) {
                    try {
                        i = Integer.parseInt(strArrSplit[0]);
                        try {
                            i2 = Integer.parseInt(strArrSplit[1]);
                        } catch (NumberFormatException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "isHorizontalScreen", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            i2 = 0;
                            if (i > 0) {
                                cVar.LJJLIIIJ = 0;
                            }
                            return cVar.LJJLIIIJ;
                        }
                    } catch (NumberFormatException e3) {
                        e = e3;
                        i = 0;
                    }
                    if (i2 > 0 && i >= i2) {
                        cVar.LJJLIIIJ = 1;
                    } else if (i > 0 && i2 > i) {
                        cVar.LJJLIIIJ = 0;
                    }
                }
                return cVar.LJJLIIIJ;
            }
        }
        return -1;
    }

    public final HashMap<String, String> LJIIJJI() {
        JSONObject jSONObjectOptJSONObject;
        c cVar = this.LIZIZ;
        if (cVar == null) {
            return null;
        }
        HashMap<String, String> map = cVar.LJJLIIIJL;
        if (map == null) {
            cVar.LJJLIIIJL = new HashMap<>();
            JSONObject jSONObject = cVar.LIZIZ;
            if (jSONObject != null && jSONObject.has("lines") && (jSONObjectOptJSONObject = cVar.LIZIZ.optJSONObject("lines")) != null) {
                if (jSONObjectOptJSONObject.has("main") && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("main"))) {
                    cVar.LJJLIIIJL.put("main", jSONObjectOptJSONObject.optString("main"));
                }
                if (jSONObjectOptJSONObject.has("backup") && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("backup"))) {
                    cVar.LJJLIIIJL.put("backup", jSONObjectOptJSONObject.optString("backup"));
                }
            }
            return cVar.LJJLIIIJL;
        }
        return map;
    }

    public final JSONObject LJFF(String str) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar.LIZJ(str);
        }
        return null;
    }

    public final boolean LJJIJL(String str) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar.LJIILIIL(str);
        }
        return false;
    }

    public final void LJJJ(c cVar) {
        this.LIZIZ = cVar;
        this.LJ = 0;
        this.LIZLLL = 2;
    }

    public final boolean LJJIJIL(float f) {
        c cVar;
        int i;
        int i2;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null || (((i = cVar.LJJJIL) > 0 && f > i) || ((i2 = cVar.LJJJJ) > 0 && f <= i2))) {
            return false;
        }
        return true;
    }

    public final void LJJIL(String str) {
        c cVar;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return;
        }
        if (cVar.LJIIJ(str)) {
            str = cVar.LIZLLL;
        }
        if (cVar.LJIILIIL(str)) {
            cVar.LIZLLL = str;
        }
    }

    public final void LJJIZ(int i) {
        c cVar = this.LIZIZ;
        if (cVar == null) {
            return;
        }
        cVar.LJJIZ = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFastOpenDuration: ");
        sb.append(i);
        MyLog.i("LiveStreamInfo", StringBuilderCache.release(sb));
    }

    public final int LJIJ(String str) {
        c cVar;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return 0;
        }
        if (str != null) {
            JSONObject jSONObject = cVar.LIZIZ;
            if (jSONObject == null) {
                return 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_push_id");
            return jSONObject.optInt(StringBuilderCache.release(sb), 0);
        }
        cVar.getClass();
        return 0;
    }

    public final void LJJIJLIJ(HashSet<String> hashSet) {
        c cVar = this.LIZIZ;
        if (cVar != null && !hashSet.isEmpty() && cVar.LIZ != null) {
            Iterator<String> it = hashSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (cVar.LIZ.has(next)) {
                    cVar.LIZ.remove(next);
                }
                JSONObject jSONObject = cVar.LJJLIIJ;
                if (jSONObject != null) {
                    jSONObject.remove(next);
                }
                HashSet<String> hashSet2 = cVar.LJJLI;
                if (hashSet2 != null) {
                    hashSet2.remove(next);
                }
            }
        }
    }

    public final long LJIIL(String str) {
        JSONObject jSONObject;
        List<Long> list;
        c cVar = this.LIZIZ;
        long j = -1;
        if (cVar == null) {
            return -1L;
        }
        cVar.getClass();
        if (!TextUtils.isEmpty(str) && (jSONObject = cVar.LJJIII) != null) {
            long jOptLong = jSONObject.optLong(str);
            if (jOptLong != -1 && (list = cVar.LJJLIIIJJI) != null && !list.isEmpty()) {
                Collections.sort(cVar.LJJLIIIJJI);
                int i = 0;
                while (i < cVar.LJJLIIIJJI.size()) {
                    long jLongValue = cVar.LJJLIIIJJI.get(i).longValue();
                    if (jOptLong <= jLongValue) {
                        break;
                    }
                    i++;
                    j = jLongValue;
                }
            }
        }
        return j;
    }

    public final JSONObject LJIJI(String str) {
        c cVar;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return null;
        }
        cVar.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArrayLJI = cVar.LJI();
            for (int i = 0; i < jSONArrayLJI.length(); i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArrayLJI, i);
                String strOptString = new JSONObject(cVar.LIZLLL(string, str)).optString("resolution", null);
                if (strOptString != null && !strOptString.isEmpty()) {
                    jSONObject.put(string, strOptString);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getResolutionList", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public final JSONObject LJJI(String str) {
        c cVar;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        int iOptInt;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return null;
        }
        cVar.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArrayLJI = cVar.LJI();
            for (int i = 0; i < jSONArrayLJI.length(); i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArrayLJI, i);
                JSONObject jSONObject2 = cVar.LIZ;
                int i2 = -1;
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(string);
                    if (jSONObjectOptJSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(str);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("templateRealTimeInfo");
                    } else {
                        jSONObjectOptJSONObject2 = null;
                    }
                    if (jSONObjectOptJSONObject2 != null) {
                        iOptInt = jSONObjectOptJSONObject2.optInt("bitrateKbps", -1);
                    } else {
                        iOptInt = -1;
                    }
                    if (iOptInt > 0) {
                        i2 = iOptInt * 1000;
                    }
                }
                if (i2 > 0) {
                    jSONObject.put(string, i2);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getStartupBitrateList", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public final JSONObject LJJIIJZLJL(String str) {
        c cVar = this.LIZIZ;
        if (cVar == null) {
            return null;
        }
        cVar.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectLJII = cVar.LJII();
        if (jSONObjectLJII != null) {
            try {
                Iterator<String> itKeys = jSONObjectLJII.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJII, next), str));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getTemplateList", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public final boolean LJJIJ(String str) {
        JSONObject jSONObject;
        c cVar = this.LIZIZ;
        if (cVar == null || (jSONObject = cVar.LIZ) == null || jSONObject.length() <= 0) {
            return false;
        }
        int i = cVar.LJI;
        if (i >= 0) {
            if (i != 1) {
                return false;
            }
        } else {
            cVar.LJI = 1;
            Iterator<String> itKeys = cVar.LIZ.keys();
            String str2 = null;
            String strLJIIIIZZ = null;
            while (true) {
                if (!itKeys.hasNext()) {
                    break;
                }
                String next = itKeys.next();
                if (cVar.LJIIIZ(next, null, false)) {
                    strLJIIIIZZ = cVar.LJIIIIZZ(next, str);
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strLJIIIIZZ) && !strLJIIIIZZ.equals(str2)) {
                        cVar.LJI = 0;
                        break;
                    }
                    if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                        str2 = strLJIIIIZZ;
                    }
                }
            }
            if (TextUtils.isEmpty(strLJIIIIZZ) && TextUtils.isEmpty(str2)) {
                cVar.LJI = 0;
            }
            if (cVar.LJI != 1) {
                return false;
            }
        }
        return true;
    }

    public final c.a LIZIZ(String str) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        if (this.LIZLLL == 2 && this.LIZIZ != null && str != null && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject2.has("adaptationSet") && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "adaptationSet")) != null && jSONObject.has("representation") && (jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "representation")) != null) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        if (jSONObject3.has("defaultSelect") && jSONObject3.has("url") && jSONObject3.optInt("defaultSelect") == 1) {
                            String string = JSONObjectProtectorUtils.getString(jSONObject3, "url");
                            JSONObjectProtectorUtils.getString(jSONObject3, "qualityType");
                            return new c.a(string, JSONObjectProtectorUtils.getInt(jSONObject3, "bitrate"));
                        }
                    }
                    return null;
                }
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getABRDefaultPlayURL", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public final String LJIILIIL(String str) {
        final c cVar;
        String strOptString;
        String strSubstring;
        String file;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return null;
        }
        if (cVar.LJJLIIIJLJLI == null) {
            HashMap<String, String> map = new HashMap<String, String>() { // from class: com.ss.videoarch.liveplayer.model.LiveStreamInfo$1
                {
                    put("main", "");
                    put("backup", "");
                }
            };
            JSONObject jSONObject = cVar.LIZ;
            if (jSONObject == null) {
                return null;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (true) {
                if (!itKeys.hasNext()) {
                    break;
                }
                String next = itKeys.next();
                if (next != "md" && next != "auto") {
                    JSONObject jSONObjectOptJSONObject = cVar.LIZ.optJSONObject(next);
                    for (String str2 : map.keySet()) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2);
                        if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("flv")) != null) {
                            try {
                                file = new URL(strOptString).getFile();
                            } catch (MalformedURLException e) {
                                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getNeptuneName", "java/net/MalformedURLException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (file.indexOf("/") < file.lastIndexOf("/")) {
                                strSubstring = file.substring(file.indexOf("/") + 1, file.lastIndexOf("/"));
                            } else {
                                strSubstring = null;
                            }
                            if (strSubstring != null) {
                                map.put(str2, strSubstring);
                            }
                        }
                    }
                }
            }
            cVar.LJJLIIIJLJLI = map;
        }
        return cVar.LJJLIIIJLJLI.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: JSONException -> 0x008c, TryCatch #0 {JSONException -> 0x008c, blocks: (B:7:0x0014, B:9:0x0021, B:11:0x002e, B:15:0x0048, B:16:0x0054, B:19:0x005d, B:21:0x006a, B:23:0x0070, B:25:0x0076, B:27:0x0079, B:12:0x0039, B:14:0x003f), top: B:32:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIL(java.lang.String r11) {
        /*
            r10 = this;
            int r0 = r10.LIZLLL
            r9 = -1
            r3 = 2
            if (r0 != r3) goto L9c
            com.ss.videoarch.liveplayer.model.c r6 = r10.LIZIZ
            if (r6 == 0) goto L9c
            r6.getClass()
            java.lang.String r2 = "x"
            java.lang.String r7 = "backup"
            java.lang.String r8 = "main"
            org.json.JSONObject r0 = r6.LIZ     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = r0.optString(r11)     // Catch: org.json.JSONException -> L8c
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L8c
            r5 = 0
            if (r0 != 0) goto L9c
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8c
            r4.<init>(r1)     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = ""
            boolean r0 = r4.has(r8)     // Catch: org.json.JSONException -> L8c
            if (r0 == 0) goto L39
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8c
            java.lang.String r0 = r4.optString(r8)     // Catch: org.json.JSONException -> L8c
            r1.<init>(r0)     // Catch: org.json.JSONException -> L8c
            r7 = r8
            goto L48
        L39:
            boolean r0 = r4.has(r7)     // Catch: org.json.JSONException -> L8c
            if (r0 == 0) goto L59
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8c
            java.lang.String r0 = r4.optString(r7)     // Catch: org.json.JSONException -> L8c
            r1.<init>(r0)     // Catch: org.json.JSONException -> L8c
        L48:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8c
            java.lang.String r0 = "sdk_params"
            java.lang.String r0 = r1.optString(r0)     // Catch: org.json.JSONException -> L8c
            r5.<init>(r0)     // Catch: org.json.JSONException -> L8c
        L54:
            org.json.JSONObject r1 = r6.LJIILJJIL(r7, r5)     // Catch: org.json.JSONException -> L8c
            goto L5b
        L59:
            r7 = r1
            goto L54
        L5b:
            if (r1 == 0) goto L9c
            java.lang.String r0 = "resolution"
            java.lang.String r1 = r1.optString(r0)     // Catch: org.json.JSONException -> L8c
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L9c
            boolean r0 = r1.contains(r2)     // Catch: org.json.JSONException -> L8c
            if (r0 == 0) goto L9c
            java.lang.String[] r2 = r1.split(r2)     // Catch: org.json.JSONException -> L8c
            if (r2 == 0) goto L9c
            int r0 = r2.length     // Catch: org.json.JSONException -> L8c
            if (r0 < r3) goto L9c
            r0 = 0
            r0 = r2[r0]     // Catch: org.json.JSONException -> L8c
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: org.json.JSONException -> L8c
            r0 = 1
            r0 = r2[r0]     // Catch: org.json.JSONException -> L8c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: org.json.JSONException -> L8c
            int r9 = java.lang.Math.min(r1, r0)     // Catch: org.json.JSONException -> L8c
            return r9
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.s.vid8.liv16.mo.LiveStreamInfo"
            java.lang.String r2 = "getShortEdgeForResolution"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L9c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.model.a.LJIL(java.lang.String):int");
    }

    public final JSONObject LJIJJ(String str, String str2) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar.LJ(str, str2);
        }
        return null;
    }

    public final String LJJIIZI(String str, String str2) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar.LJIIIIZZ(str, str2);
        }
        return null;
    }

    public final boolean LJJIJIIJIL(String str, String str2) {
        c cVar;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return false;
        }
        return cVar.LJIIIZ(str, str2, false);
    }

    public final long LJ(String str, String str2) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar.LIZIZ(str, str2);
        }
        return 0L;
    }

    public final String LJI(String str, String str2) {
        c cVar;
        String strOptString = null;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            if (cVar.LJIIJ(str)) {
                str = cVar.LIZLLL;
            }
            if (cVar.LJIILIIL(str)) {
                try {
                    JSONObject jSONObjectLJ = cVar.LJ(str, str2);
                    if (jSONObjectLJ != null && jSONObjectLJ.has("drType")) {
                        strOptString = jSONObjectLJ.optString("drType");
                        return strOptString;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getDRType", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return strOptString;
    }

    public final String LJJIIZ(int i, String str) {
        c cVar;
        String next;
        JSONObject jSONObjectOptJSONObject;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null) {
            return null;
        }
        JSONObject jSONObjectLIZJ = cVar.LIZJ(str);
        Iterator<String> itKeys = jSONObjectLIZJ.keys();
        while (true) {
            if (itKeys.hasNext()) {
                next = itKeys.next();
                if (jSONObjectLIZJ.optInt(next, -1) == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        JSONObject jSONObjectLJII = cVar.LJII();
        if (jSONObjectLJII == null || (jSONObjectOptJSONObject = jSONObjectLJII.optJSONObject(next)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str, null);
    }

    public final boolean LIZ(String str, String str2) {
        c cVar = this.LIZIZ;
        if (cVar == null || cVar.LIZ == null || !cVar.LJIILIIL(str) || !cVar.LJIILIIL(str2)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("ld");
        arrayList.add("sd");
        arrayList.add("hd");
        arrayList.add("uhd");
        arrayList.add("origin");
        int iIndexOf = arrayList.indexOf(str);
        int iIndexOf2 = arrayList.indexOf(str2);
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf <= iIndexOf2) {
            return false;
        }
        return true;
    }

    public final String LJIILL(String str, String str2) {
        c cVar;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this.LIZLLL != 2 || (cVar = this.LIZIZ) == null || !cVar.LJIILIIL(str)) {
            return null;
        }
        try {
            jSONObject2 = new JSONObject(cVar.LIZ.optString(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getStreamUrlForInputFormat", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (jSONObject2.has(str2)) {
            jSONObject = new JSONObject(jSONObject2.optString(str2));
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("lls");
    }

    public final String LJJIII(String str, String str2) {
        String strOptString;
        JSONObject jSONObjectLJ;
        c cVar = this.LIZIZ;
        if (cVar == null) {
            return null;
        }
        if (cVar.LJIIJ(str)) {
            str = cVar.LIZLLL;
        }
        if (cVar.LJIILIIL(str)) {
            try {
                jSONObjectLJ = cVar.LJ(str, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "gsug1for", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (jSONObjectLJ != null && jSONObjectLJ.has("SuggestFormat")) {
                strOptString = jSONObjectLJ.optString("SuggestFormat");
            } else {
                strOptString = null;
            }
            if (strOptString != null && !strOptString.isEmpty()) {
                return strOptString;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZLLL(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            int r1 = r9.LIZLLL
            r0 = 2
            r7 = 0
            if (r1 != r0) goto L84
            com.ss.videoarch.liveplayer.model.c r5 = r9.LIZIZ
            if (r5 == 0) goto L84
            java.lang.String r4 = "1"
            java.lang.String r3 = "c.s.vid8.liv16.mo.LiveStreamInfo"
            org.json.JSONObject r0 = r5.LJJIIJ
            if (r0 == 0) goto L13
            return r0
        L13:
            org.json.JSONObject r0 = r5.LIZ
            if (r0 == 0) goto L84
            int r0 = r0.length()
            if (r0 <= 0) goto L84
            org.json.JSONObject r0 = r5.LIZ
            java.util.Iterator r8 = r0.keys()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r5.LJJIIJ = r0
        L2a:
            boolean r0 = r8.hasNext()     // Catch: org.json.JSONException -> L75
            if (r0 == 0) goto L81
            java.lang.Object r6 = r8.next()     // Catch: org.json.JSONException -> L75
            java.lang.String r6 = (java.lang.String) r6     // Catch: org.json.JSONException -> L75
            r0 = 0
            boolean r0 = r5.LJIIIZ(r6, r11, r0)     // Catch: org.json.JSONException -> L75
            if (r0 == 0) goto L2a
            java.lang.String r2 = "resolution"
            boolean r0 = r5.LJIIJ(r6)     // Catch: org.json.JSONException -> L75
            if (r0 == 0) goto L73
            java.lang.String r1 = r5.LIZLLL     // Catch: org.json.JSONException -> L75
        L48:
            boolean r0 = r5.LJIILIIL(r1)     // Catch: org.json.JSONException -> L75
            if (r0 == 0) goto L6a
            org.json.JSONObject r1 = r5.LJ(r1, r10)     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L6a
            boolean r0 = r1.has(r2)     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L6a
            java.lang.String r1 = r1.optString(r2)     // Catch: java.lang.Exception -> L5f
            goto L6b
        L5f:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "gvisi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r0, r1, r4)     // Catch: org.json.JSONException -> L75
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)     // Catch: org.json.JSONException -> L75
        L6a:
            r1 = r7
        L6b:
            if (r1 == 0) goto L2a
            org.json.JSONObject r0 = r5.LJJIIJ     // Catch: org.json.JSONException -> L75
            r0.put(r6, r1)     // Catch: org.json.JSONException -> L75
            goto L2a
        L73:
            r1 = r6
            goto L48
        L75:
            r2 = move-exception
            java.lang.String r1 = "getAbrResolutionMap"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r1, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L81:
            org.json.JSONObject r7 = r5.LJJIIJ
            return r7
        L84:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.model.a.LIZLLL(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    public final String LJJIIJ(String str, String str2) {
        String strOptString;
        JSONObject jSONObjectLJ;
        c cVar = this.LIZIZ;
        if (cVar == null) {
            return null;
        }
        if (cVar.LJIIJ(str)) {
            str = cVar.LIZLLL;
        }
        if (cVar.LJIILIIL(str)) {
            try {
                jSONObjectLJ = cVar.LJ(str, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getSuggestProtocol", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                strOptString = null;
            }
            if (jSONObjectLJ == null) {
                MyLog.e("LiveStreamInfo", "sdkParamsJson is null");
                return null;
            }
            strOptString = jSONObjectLJ.optString("SuggestProtocol");
            cVar.LJJJJI = jSONObjectLJ.optInt("QuicDisableOnFreeFlow", 0);
            cVar.LJJJJIZL = jSONObjectLJ.optString("QuicPluginMinVersion", "1.0.105.5");
            cVar.LJJJJJ = jSONObjectLJ.optInt("EnableQuicPluginVersionCheck", 0);
            cVar.LJJJJJL = jSONObjectLJ.optInt("EnableQuicDegradeInNonPreivew", 0);
            cVar.LJJJJL = jSONObjectLJ.optInt("EnableQuicByUserSetQosConstraint", 0);
            cVar.LJJJJZ = jSONObjectLJ.optString("FastFirstFrameProtocol", "h2q");
            cVar.LJJJJLI = jSONObjectLJ.optInt("EnableQuicDegradeInFaultFormat", 0);
            cVar.LJJJJLL = jSONObjectLJ.optInt("EnableLSSSuggestProtocol", 0);
            MyLog.i("LiveStreamInfo", "protocol:" + strOptString + ", mDisableQuicOnFreeFlow: " + cVar.LJJJJI + ", mQuicPluginMinVersion:" + cVar.LJJJJIZL + ", mEnableQuicDegradeInNonPreivew: " + cVar.LJJJJJL + ", mEnableQuicByUserSetQosConstraint: " + cVar.LJJJJL + ", mEnableQuicDegradeInFaultFormat: " + cVar.LJJJJLI + ", mFastFirstFrameProtocol: " + cVar.LJJJJZ + ", mEnableLSSSuggestProtocol: " + cVar.LJJJJLL);
            if (strOptString != null && !strOptString.isEmpty()) {
                return strOptString;
            }
        }
        return null;
    }

    public final String LJIILLIIL(String str, String str2, String str3) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            return cVar.LJFF(str, str2, str3);
        }
        return null;
    }

    public final String LJIIJ(long j, String str, String str2) {
        c cVar;
        JSONObject jSONObject;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null && (jSONObject = cVar.LIZ) != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = cVar.LIZ.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (cVar.LJIIIZ(next, str2, false) && j == cVar.LIZIZ(next, str)) {
                    return next;
                }
            }
        }
        return null;
    }

    public final JSONObject LIZJ(int i, String str, String str2) {
        c cVar;
        if (this.LIZLLL == 2 && (cVar = this.LIZIZ) != null) {
            JSONObject jSONObject = cVar.LJJIII;
            if (jSONObject != null) {
                return jSONObject;
            }
            JSONObject jSONObject2 = cVar.LIZ;
            if (jSONObject2 != null && jSONObject2.length() > 0) {
                Iterator<String> itKeys = cVar.LIZ.keys();
                cVar.LJJIII = new JSONObject();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        if (i == 21 && !TextUtils.isEmpty(cVar.LJJLIIIIJ)) {
                            new StringBuilder();
                            if (!cVar.LJJLIIIIJ.contains(O.C("\"", next, "\""))) {
                            }
                        }
                        if (cVar.LJIIIZ(next, str2, false)) {
                            cVar.LJJIII.put(next, cVar.LIZIZ(next, str));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getAbrBitrateMap", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return cVar.LJJIII;
            }
        }
        return null;
    }

    public final String LJIIZILJ(String str, String str2, String str3) {
        String str4;
        String strOptString;
        if (this.LIZIZ == null) {
            return null;
        }
        if (("udpsdp".equals(str3) || "quicsdp".equals(str3)) && !"lls".equals(str)) {
            return null;
        }
        c cVar = this.LIZIZ;
        if (cVar.LIZIZ != null) {
            if (str.equals("rtmp")) {
                str4 = "rtmp_ports";
            } else {
                str4 = "http_ports";
            }
            try {
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getPortNum", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (cVar.LIZIZ.has(str4)) {
                strOptString = new JSONObject(JSONObjectProtectorUtils.getJSONObject(cVar.LIZIZ, str4).optString(str2)).optString(str3);
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
        }
        return null;
    }
}
