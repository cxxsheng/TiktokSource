package com.ss.ttvideoengine.download;

import X.C470050IOq;
import X.HandlerC470060IOr;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DownloadTask {
    public String LIZ;
    public long LIZLLL;
    public long LJ;
    public int LJFF;
    public Error LJI;
    public String LJII;
    public ArrayList<String> LJIIIIZZ;
    public HashMap<String, List<String>> LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public String LJIILJJIL;
    public C470050IOq LJIILL;
    public HashMap<String, Long> LJIILLIIL;
    public HashMap<String, Long> LJIIZILJ;
    public HandlerC470060IOr LJIJ;
    public String LJIJJ;
    public long LIZIZ = -1;
    public String LIZJ = "base_task";
    public final int LJIILIIL = -1;
    public EncryptVersion LJIJI = EncryptVersion.NONE;

    public enum MediaType {
        Unknown,
        M3u8,
        Other
    }

    public enum EncryptVersion {
        NONE(0),
        MDL_VERSION_1(1);

        public int version;

        public int getVersion() {
            return this.version;
        }

        EncryptVersion(int i) {
            this.version = i;
        }
    }

    public JSONObject LIZJ() {
        return new JSONObject(LIZLLL());
    }

    public void LJII() {
        if (this.LJIJ == null) {
            HandlerC470060IOr handlerC470060IOr = new HandlerC470060IOr(this, TTHelper.LJIIJJI(), this);
            QmiHandler.setName2(handlerC470060IOr, "DownloadTask_initHandle_mHandler");
            this.LJIJ = handlerC470060IOr;
        }
        this.LJI = null;
        this.LJIIJ = false;
        System.currentTimeMillis();
    }

    public void LJIIIZ() {
        this.LIZIZ = -1L;
        this.LIZJ = "base_task";
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = new ArrayList<>();
        this.LJIIIZ = null;
        this.LJIIJ = false;
        this.LJIIL = null;
        this.LJIILLIIL = new HashMap<>();
        this.LJIIZILJ = new HashMap<>();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("   id = ");
        sb.append(this.LIZIZ);
        sb.append(", state = ");
        sb.append(this.LJFF);
        sb.append(",  videoId ");
        sb.append(this.LJIIL);
        return StringBuilderCache.release(sb);
    }

    public final Map LIZLLL() {
        HashMap map = new HashMap();
        map.put("id", Long.valueOf(this.LIZIZ));
        LJ("des", this.LIZ, map);
        map.put("res_size", Long.valueOf(this.LIZLLL));
        map.put("content_size", Long.valueOf(this.LJ));
        map.put("state", Integer.valueOf(this.LJFF));
        Error error = this.LJI;
        if (error != null) {
            LJFF("error", map, error.toMap());
        }
        LJ("file_path", this.LJII, map);
        ArrayList<String> arrayList = this.LJIIIIZZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            map.put("media_keys", arrayList);
        }
        LJFF("use_urls", map, this.LJIIIZ);
        map.put("finish", Boolean.valueOf(this.LJIIJ));
        map.put("cancel", Boolean.valueOf(this.LJIIJJI));
        LJ("task_type", this.LIZJ, map);
        LJ("vid", this.LJIIL, map);
        LJ("auth_token", this.LJIILJJIL, map);
        LJFF("bytes_rec_map", map, this.LJIILLIIL);
        LJFF("bytes_expect_map", map, this.LJIIZILJ);
        map.put("encrypt_version", Integer.valueOf(this.LJIJI.getVersion()));
        if (!TextUtils.isEmpty(this.LJIJJ)) {
            LJ("custom_dir", this.LJIJJ, map);
        }
        return map;
    }

    public boolean LIZ(Error error) {
        int i;
        if (error == null || (i = error.code) == -9995 || i == -9948 || i == -9949 || i == -9947 || i == -9946) {
            return false;
        }
        return true;
    }

    public void LJI(Error error) {
        if (this.LJIJ == null) {
            HandlerC470060IOr handlerC470060IOr = new HandlerC470060IOr(this, TTHelper.LJIIJJI(), this);
            QmiHandler.setName2(handlerC470060IOr, "DownloadTask_initHandle_mHandler");
            this.LJIJ = handlerC470060IOr;
        }
        HandlerC470060IOr handlerC470060IOr2 = this.LJIJ;
        if (handlerC470060IOr2 != null) {
            handlerC470060IOr2.sendMessage(Message.obtain(handlerC470060IOr2, 112, error));
        }
    }

    public final void LJIIIIZZ(int i) {
        String string;
        if (i != this.LJFF) {
            this.LJFF = i;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloader] state did changed. state = ");
                sb.append(i);
                sb.append(" key = ");
                ArrayList<String> arrayList = this.LJIIIIZZ;
                if (arrayList != null) {
                    string = arrayList.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                TTVideoEngineLog.d("TTVideoEngine.DownloadTask", StringBuilderCache.release(sb));
            }
            C470050IOq c470050IOq = this.LJIILL;
            if (c470050IOq != null) {
                c470050IOq.getClass();
            }
        }
    }

    public void LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.LIZIZ = jSONObject.optLong("id");
        this.LIZ = jSONObject.optString("des");
        this.LIZLLL = jSONObject.optLong("res_size");
        this.LJ = jSONObject.optLong("content_size");
        this.LJFF = jSONObject.optInt("state");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
        Error error = null;
        if (jSONObjectOptJSONObject != null) {
            try {
                error = new Error(jSONObjectOptJSONObject.optString("domain"), jSONObjectOptJSONObject.optInt("code"), jSONObjectOptJSONObject.optInt("innerCode"), jSONObjectOptJSONObject.optString("des"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.ut.tth", "erwj", "java/lang/Throwable", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("generate error fail. ");
                    sb.append(th);
                    sb.append(" ");
                    sb.append(jSONObjectOptJSONObject);
                    TTVideoEngineLog.e("TTVideoEngineTTHelper", StringBuilderCache.release(sb));
                }
            }
        }
        this.LJI = error;
        this.LJII = jSONObject.optString("file_path");
        this.LJIJJ = jSONObject.optString("custom_dir");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("media_keys");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.LJIIIIZZ = new ArrayList<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.LJIIIIZZ.add(strOptString);
                }
            }
        } else {
            this.LJIIIIZZ = new ArrayList<>();
        }
        this.LJIIJ = jSONObject.optBoolean("finish");
        this.LJIIJJI = jSONObject.optBoolean("cancel");
        this.LIZJ = jSONObject.optString("task_type");
        this.LJIIL = jSONObject.optString("vid");
        this.LJIILJJIL = jSONObject.optString("auth_token");
        if (jSONObject.optInt("encrypt_version", 0) == 1) {
            this.LJIJI = EncryptVersion.MDL_VERSION_1;
        } else {
            this.LJIJI = EncryptVersion.NONE;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bytes_rec_map");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.LJIILLIIL.put(next, Long.valueOf(jSONObjectOptJSONObject2.optLong(next)));
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("bytes_expect_map");
        if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.length() > 0) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                this.LJIIZILJ.put(next2, Long.valueOf(jSONObjectOptJSONObject3.optLong(next2)));
            }
        }
    }

    public static void LJ(String str, String str2, Map map) {
        if (!TextUtils.isEmpty(str2)) {
            ((HashMap) map).put(str, str2);
        }
    }

    public static void LJFF(String str, Map map, Map map2) {
        if (map2 != null && !map2.isEmpty()) {
            ((HashMap) map).put(str, map2);
        }
    }
}
