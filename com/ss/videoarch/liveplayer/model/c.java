package com.ss.videoarch.liveplayer.model;

import O.O;
import X.C434290Gtk;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJII;
    public String LJIIIIZZ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public JSONObject LJJII;
    public JSONObject LJJIII;
    public JSONObject LJJIIJ;
    public boolean LJJIIJZLJL;
    public final String LJJIIZ;
    public final String LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final String LJJIJIL;
    public final JSONObject LJJIJL;
    public final int LJJIJLIJ;
    public final JSONObject LJJIL;
    public boolean LJJJ;
    public boolean LJJJI;
    public int LJJJIL;
    public int LJJJJ;
    public int LJJJJI;
    public int LJJJJJ;
    public int LJJJJJL;
    public int LJJJJL;
    public int LJJJJLI;
    public int LJJJJLL;
    public String LJJJJZI;
    public String LJJJLIIL;
    public int LJJJLL;
    public int LJJJLZIJ;
    public final String LJJLIIIJLLLLLLLZ;
    public final String LJJLIL;
    public final JSONObject LJJLJ;
    public final long LJJLJLI;
    public long LJFF = -1;
    public int LJI = -1;
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJJIFFI = "";
    public String LJJIIZI = "none";
    public String LJJIJ = "none";
    public int LJJIZ = -1;
    public String LJJJJIZL = "1.0.105.5";
    public String LJJJJZ = "h2q";
    public String LJJJZ = "";
    public long LJJL = -1;
    public final HashSet<String> LJJLI = new HashSet<>();
    public String LJJLIIIIJ = "";
    public int LJJLIIIJ = -1;
    public String LJJLIIIJILLIZJL = "";
    public List<Long> LJJLIIIJJI = null;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, JSONObject>> LJJLIIIJJIZ = new ConcurrentHashMap<>();
    public HashMap<String, String> LJJLIIIJL = null;
    public HashMap<String, String> LJJLIIIJLJLI = null;
    public JSONObject LJJLIIJ = null;

    public final JSONArray LJI() {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            return jSONArray;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            jSONArray.put(itKeys.next());
        }
        return jSONArray;
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject = this.LIZIZ;
        JSONObject jSONObject2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has("auto")) {
                return null;
            }
            jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.LIZIZ, "auto");
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getAbrInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject2;
        }
    }

    public final JSONObject LJII() {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject = this.LJJLIIJ;
        if (jSONObject != null) {
            return jSONObject;
        }
        this.LJJLIIJ = new JSONObject();
        try {
            JSONObject jSONObject2 = this.LIZ;
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject3 = new JSONObject(this.LIZ.optString(next));
                    JSONObject jSONObject4 = new JSONObject();
                    if (jSONObject3.has("main")) {
                        JSONObject jSONObject5 = new JSONObject(jSONObject3.optString("main"));
                        if (jSONObject5.has("templateExtraInfo")) {
                            strOptString2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject5, "templateExtraInfo")).optString("name", null);
                            if (strOptString2 != null) {
                                jSONObject4.put("main", strOptString2);
                            }
                        } else {
                            strOptString2 = null;
                        }
                        if (strOptString2 == null && jSONObject5.has("flv")) {
                            jSONObject4.put("main", C434290Gtk.LIZJ(jSONObject5.optString("flv")));
                        }
                    }
                    if (jSONObject3.has("backup")) {
                        JSONObject jSONObject6 = new JSONObject(jSONObject3.optString("backup"));
                        if (jSONObject6.has("templateExtraInfo") && (strOptString = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject6, "templateExtraInfo")).optString("name", null)) != null) {
                            jSONObject4.put("backup", strOptString);
                        }
                        if (jSONObject6.has("flv")) {
                            jSONObject4.put("backup", C434290Gtk.LIZJ(jSONObject6.optString("flv")));
                        }
                    }
                    this.LJJLIIJ.put(next, jSONObject4);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getTemplateJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.LJJLIIJ;
    }

    public final boolean LJIIJ(String str) {
        if (!TextUtils.isEmpty(str) && str.equals("auto") && !TextUtils.isEmpty(this.LIZLLL)) {
            return true;
        }
        return false;
    }

    public final JSONObject LIZJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArrayLJI = LJI();
            for (int i = 0; i < jSONArrayLJI.length(); i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArrayLJI, i);
                long jLIZIZ = LIZIZ(string, str);
                if (jLIZIZ > 0) {
                    jSONObject.put(string, jLIZIZ);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getBitrateList", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public final boolean LJIILIIL(String str) {
        if (this.LIZ != null && !TextUtils.isEmpty(str)) {
            if (this.LJJJLL == 1 && !this.LJJLI.isEmpty() && this.LJJLI.contains(str)) {
                return true;
            }
            try {
                if (this.LIZ.has(str)) {
                    if (JSONObjectProtectorUtils.getJSONObject(this.LIZ, str) != null) {
                        if (this.LJJJLL == 1) {
                            this.LJJLI.add(str);
                        }
                        return true;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "issup", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public final String LJIILL(String str) {
        int iIndexOf;
        int iIndexOf2 = str.indexOf(".com");
        int iIndexOf3 = str.indexOf(".com:");
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isEmpty(this.LJIIJ)) {
            if (iIndexOf3 != -1) {
                int i = iIndexOf3 + 5;
                int i2 = i + 1;
                while (i2 < sb.length() && sb.charAt(i2) - '0' >= 0 && sb.charAt(i2) - '0' <= 9) {
                    i2++;
                }
                sb.replace(i, i2, this.LJIIJ);
            } else if (iIndexOf2 != -1 && ((iIndexOf = str.indexOf("vhost")) == -1 || iIndexOf > iIndexOf2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(this.LJIIJ);
                sb.insert(iIndexOf2 + 4, StringBuilderCache.release(sb2));
            }
        }
        StringBuilder sb3 = new StringBuilder(sb.toString());
        int iIndexOf4 = sb3.indexOf("://");
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            if (this.LJIIIZ.equals("kcp")) {
                if (iIndexOf4 != -1) {
                    sb3.replace(0, iIndexOf4, "httpk");
                }
            } else if (!this.LJIIIZ.equals("quic") && !this.LJIIIZ.equals("quicu")) {
                if (this.LJIIIZ.equals("tls")) {
                    if (iIndexOf4 != -1) {
                        sb3.replace(0, iIndexOf4, "https");
                    }
                } else if (this.LJIIIZ.equals("tcp")) {
                    if (iIndexOf4 != -1) {
                        sb3.replace(0, iIndexOf4, "http");
                    }
                } else if ((this.LJIIIZ.equals("h2") || this.LJIIIZ.equals("h2q") || this.LJIIIZ.equals("h2qu")) && iIndexOf4 != -1) {
                    sb3.replace(0, iIndexOf4, "httpx");
                }
            } else if (iIndexOf4 != -1) {
                sb3.replace(0, iIndexOf4, "httpq");
            }
        }
        return sb3.toString();
    }

    public c(JSONObject jSONObject) {
        int i;
        JSONObject jSONObject2;
        this.LJJIIZ = "none";
        this.LJJIJIIJI = "none";
        this.LJJIJIIJIL = "none";
        this.LJJIJIL = "none";
        this.LJJIJLIJ = -1;
        this.LJJLIIIJLLLLLLLZ = "";
        this.LJJLIL = "";
        this.LJJLJ = null;
        this.LJJLJLI = -1L;
        if (jSONObject == null) {
            return;
        }
        try {
            this.LIZ = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            if (jSONObject.has("common")) {
                this.LIZIZ = JSONObjectProtectorUtils.getJSONObject(jSONObject, "common");
            }
            JSONObject jSONObject3 = this.LIZIZ;
            if (jSONObject3 != null && jSONObject3.has("auto") && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.LIZIZ, "auto")) != null && jSONObject2.has("default")) {
                this.LIZLLL = JSONObjectProtectorUtils.getString(jSONObject2, "default");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mDefaultResolution: ");
                sb.append(this.LIZLLL);
                MyLog.i("LiveStreamInfo", StringBuilderCache.release(sb));
            }
            JSONObject jSONObject4 = this.LIZIZ;
            if (jSONObject4 != null && jSONObject4.has(Constants.APP_ID)) {
                this.LJJIIZ = this.LIZIZ.optString(Constants.APP_ID);
            }
            JSONObject jSONObject5 = this.LIZIZ;
            if (jSONObject5 != null && jSONObject5.has("common_trace")) {
                this.LJJIJIIJI = this.LIZIZ.optString("common_trace");
            }
            if (!TextUtils.equals(this.LJJIJIIJI, "none")) {
                JSONObject jSONObject6 = new JSONObject(this.LJJIJIIJI);
                if (jSONObject6.has("BusinessType")) {
                    this.LJJIJIIJIL = jSONObject6.optString("BusinessType");
                }
                if (jSONObject6.has("SceneTags")) {
                    this.LJJIL = jSONObject6.optJSONObject("SceneTags");
                }
            }
            JSONObject jSONObject7 = this.LIZIZ;
            if (jSONObject7 != null && jSONObject7.has("stream")) {
                this.LJJLIIIJLLLLLLLZ = this.LIZIZ.optString("stream");
            }
            JSONObject jSONObject8 = this.LIZIZ;
            if (jSONObject8 != null && jSONObject8.has("mode")) {
                this.LJJLIL = this.LIZIZ.optString("mode");
            }
            JSONObject jSONObject9 = this.LIZIZ;
            if (jSONObject9 != null && jSONObject9.has("major_anchor_level")) {
                this.LJJIJIL = this.LIZIZ.optString("major_anchor_level");
            }
            JSONObject jSONObject10 = this.LIZIZ;
            if (jSONObject10 != null && jSONObject10.has("common_sdk_params")) {
                this.LJJLJ = JSONObjectProtectorUtils.getJSONObject(this.LIZIZ, "common_sdk_params");
            }
            JSONObject jSONObject11 = this.LIZIZ;
            if (jSONObject11 != null && jSONObject11.has("pre_node_selection")) {
                this.LJJIJL = this.LIZIZ.optJSONObject("pre_node_selection");
            }
            JSONObject jSONObject12 = this.LIZIZ;
            if (jSONObject12 != null && jSONObject12.has("is_cold_start")) {
                if (this.LIZIZ.optBoolean("is_cold_start")) {
                    i = 1;
                } else {
                    i = 0;
                }
                this.LJJIJLIJ = i;
            }
            JSONObject jSONObject13 = this.LIZIZ;
            if (jSONObject13 != null && jSONObject13.has("version")) {
                this.LJJLJLI = this.LIZIZ.optLong("version", -1L);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZJ = 0;
    }

    public class a {
        public final String LIZ;
        public final int LIZIZ;

        public a(String str, int i) {
            this.LIZ = str;
            this.LIZIZ = i;
        }
    }

    public final String LIZLLL(String str, String str2) {
        JSONObject jSONObjectLJ = LJ(str, str2);
        if (jSONObjectLJ != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
        }
        return "";
    }

    public final String LJIIIIZZ(String str, String str2) {
        if (LJIIJ(str)) {
            str = this.LIZLLL;
        }
        String strOptString = null;
        if (!LJIILIIL(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectLJ = LJ(str, str2);
            if (jSONObjectLJ != null && jSONObjectLJ.has("VCodec")) {
                strOptString = jSONObjectLJ.optString("VCodec");
                return strOptString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getVCodec", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return strOptString;
    }

    public final long LIZIZ(String str, String str2) {
        if (LJIIJ(str)) {
            str = this.LIZLLL;
        }
        long jOptLong = 0;
        if (!LJIILIIL(str)) {
            return 0L;
        }
        if (str.equals("origin")) {
            long j = this.LJFF;
            if (j > 0) {
                return j;
            }
        }
        try {
            JSONObject jSONObjectLJ = LJ(str, str2);
            if (jSONObjectLJ != null && jSONObjectLJ.has("vbitrate")) {
                jOptLong = jSONObjectLJ.optLong("vbitrate");
                return jOptLong;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "getBitrate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jOptLong;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[Catch: Exception -> 0x006d, TRY_LEAVE, TryCatch #0 {Exception -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0015, B:9:0x001c, B:11:0x0022, B:12:0x0024, B:15:0x002d, B:19:0x004d, B:21:0x0053, B:23:0x005c, B:17:0x0040), top: B:30:0x0005, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJ(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "c.s.vid8.liv16.mo.LiveStreamInfo"
            r3 = 0
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, org.json.JSONObject>> r0 = r6.LJJLIIIJJIZ     // Catch: java.lang.Exception -> L6d
            java.lang.Object r1 = r0.get(r7)     // Catch: java.lang.Exception -> L6d
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch: java.lang.Exception -> L6d
            if (r1 == 0) goto L1c
            java.lang.Object r0 = r1.get(r8)     // Catch: java.lang.Exception -> L6d
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.get(r8)     // Catch: java.lang.Exception -> L6d
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> L6d
            return r0
        L1c:
            boolean r0 = r6.LJIIJ(r7)     // Catch: java.lang.Exception -> L6d
            if (r0 == 0) goto L29
            java.lang.String r1 = r6.LIZLLL     // Catch: java.lang.Exception -> L6d
        L24:
            boolean r0 = r6.LJIILIIL(r1)     // Catch: java.lang.Exception -> L6d
            goto L2b
        L29:
            r1 = r7
            goto L24
        L2b:
            if (r0 == 0) goto L4c
            org.json.JSONObject r0 = r6.LIZ     // Catch: org.json.JSONException -> L3f java.lang.Exception -> L6d
            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r0, r1)     // Catch: org.json.JSONException -> L3f java.lang.Exception -> L6d
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r0, r8)     // Catch: org.json.JSONException -> L3f java.lang.Exception -> L6d
            java.lang.String r0 = "sdk_params"
            java.lang.String r1 = r1.optString(r0)     // Catch: org.json.JSONException -> L3f java.lang.Exception -> L6d
            goto L4d
        L3f:
            r2 = move-exception
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "parseSDKParams"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r5)     // Catch: java.lang.Exception -> L6d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)     // Catch: java.lang.Exception -> L6d
        L4c:
            r1 = r3
        L4d:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L78
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6d
            r0.<init>(r1)     // Catch: java.lang.Exception -> L6d
            org.json.JSONObject r3 = r6.LJIILJJIL(r8, r0)     // Catch: java.lang.Exception -> L6a
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Exception -> L6d
            r1.<init>()     // Catch: java.lang.Exception -> L6d
            r1.put(r8, r3)     // Catch: java.lang.Exception -> L6d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, org.json.JSONObject>> r0 = r6.LJJLIIIJJIZ     // Catch: java.lang.Exception -> L6d
            r0.put(r7, r1)     // Catch: java.lang.Exception -> L6d
            return r3
        L6a:
            r2 = move-exception
            r3 = r0
            goto L6e
        L6d:
            r2 = move-exception
        L6e:
            java.lang.String r1 = "getSDKParamsJson"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L78:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.model.c.LJ(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIILJJIL(java.lang.String r10, org.json.JSONObject r11) {
        /*
            r9 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "mergeSdkParams"
            java.lang.String r4 = "c.s.vid8.liv16.mo.LiveStreamInfo"
            org.json.JSONObject r0 = r9.LJJLJ
            if (r0 == 0) goto La1
            int r0 = r0.length()
            if (r0 == 0) goto La1
            java.lang.String r8 = "common"
            r2 = 0
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, org.json.JSONObject>> r0 = r9.LJJLIIIJJIZ     // Catch: java.lang.Exception -> L4e
            java.lang.Object r1 = r0.get(r8)     // Catch: java.lang.Exception -> L4e
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch: java.lang.Exception -> L4e
            if (r1 == 0) goto L2c
            java.lang.Object r0 = r1.get(r10)     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L2c
            java.lang.Object r8 = r1.get(r10)     // Catch: java.lang.Exception -> L4e
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch: java.lang.Exception -> L4e
            goto L56
        L2c:
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Exception -> L4e
            r3.<init>()     // Catch: java.lang.Exception -> L4e
            org.json.JSONObject r0 = r9.LJJLJ     // Catch: java.lang.Exception -> L4e
            boolean r0 = r0.has(r10)     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L45
            org.json.JSONObject r0 = r9.LJJLJ     // Catch: java.lang.Exception -> L4e
            java.lang.String r1 = r0.optString(r10)     // Catch: java.lang.Exception -> L4e
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4e
            r0.<init>(r1)     // Catch: java.lang.Exception -> L4e
            r2 = r0
        L45:
            r3.put(r10, r2)     // Catch: java.lang.Exception -> L4e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, org.json.JSONObject>> r0 = r9.LJJLIIIJJIZ     // Catch: java.lang.Exception -> L4e
            r0.put(r8, r3)     // Catch: java.lang.Exception -> L4e
            goto L55
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L55:
            r8 = r2
        L56:
            if (r8 == 0) goto La1
            int r0 = r8.length()
            if (r0 == 0) goto La1
            if (r11 == 0) goto La0
            int r0 = r11.length()
            if (r0 == 0) goto La0
            java.lang.String r1 = "EnablePercentType"
            boolean r0 = r8.has(r1)
            if (r0 == 0) goto L76
            int r0 = r8.optInt(r1)
            r3 = 1
            if (r0 != r3) goto L76
            goto L77
        L76:
            r3 = 0
        L77:
            java.util.Iterator r2 = r8.keys()     // Catch: java.lang.Exception -> L98
        L7b:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto L9f
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L98
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L98
            if (r3 != 0) goto L90
            boolean r0 = r11.has(r1)     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto L90
            goto L7b
        L90:
            java.lang.Object r0 = r8.get(r1)     // Catch: java.lang.Exception -> L98
            r11.put(r1, r0)     // Catch: java.lang.Exception -> L98
            goto L7b
        L98:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L9f:
            return r11
        La0:
            return r8
        La1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.model.c.LJIILJJIL(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    public final boolean LJIIJJI(int i, int i2, boolean z) {
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        if (this.LJIILL == 1 && z) {
            if (iMax > this.LJIIZILJ || iMin > this.LJIILLIIL) {
                return false;
            }
            return true;
        }
        if (iMax > this.LJIILJJIL || iMin > this.LJIILIIL) {
            return false;
        }
        return true;
    }

    public final boolean LJIIL(int i, int i2, boolean z) {
        boolean z2;
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        if (iMax >= this.LJIJJ && iMax <= this.LJIJI && iMin >= this.LJIL && iMin <= this.LJIJJLI) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && this.LJJJI) {
            if (iMax <= this.LJJ && iMin <= this.LJJI) {
                return true;
            }
            return false;
        }
        return z2;
    }

    public final boolean LJIIIZ(String str, String str2, boolean z) {
        if (LJIIJ(str)) {
            str = this.LIZLLL;
        }
        if (!LJIILIIL(str)) {
            return false;
        }
        if (TextUtils.equals(str2, "lls")) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(this.LJJJLIIL)) {
                JSONObject jSONObjectLIZ = LIZ();
                if (jSONObjectLIZ == null || !jSONObjectLIZ.has("list")) {
                    return false;
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectLIZ.optJSONArray("list");
                if (jSONArrayOptJSONArray != null) {
                    this.LJJJLIIL = jSONArrayOptJSONArray.toString();
                }
            }
            if (!TextUtils.isEmpty(this.LJJJLIIL)) {
                if (this.LJJJLIIL.contains(O.C("\"", str, "\""))) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LiveStreamInfo", "isEnableAdaptive", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!z || !TextUtils.equals(str, this.LJJLIIIJILLIZJL)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1 A[Catch: JSONException -> 0x0229, TryCatch #4 {JSONException -> 0x0229, blocks: (B:32:0x009f, B:34:0x00a9, B:36:0x00b1, B:39:0x00cd, B:41:0x00d3, B:43:0x010e, B:47:0x012b, B:49:0x0136, B:51:0x013d, B:53:0x0156, B:55:0x015e, B:52:0x0151, B:58:0x017a, B:61:0x0184, B:63:0x018e, B:65:0x019e, B:68:0x01a7, B:70:0x01b1, B:71:0x01b3, B:64:0x019b, B:42:0x00f1), top: B:227:0x009f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(java.lang.String r37, java.lang.String r38, java.lang.String r39) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.model.c.LJFF(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
