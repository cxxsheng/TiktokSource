package com.bytedance.crash.crash;

import O.O;
import X.C1264990iuk;
import X.C1265280ivD;
import X.C1265410ivQ;
import X.C1265480ivX;
import X.C442920HIh;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class NativeCrashSummary extends CrashSummary {
    public static final String FILE_NAME;
    public final String mSigLine;
    public final int mStartPid;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CrashType.NATIVE);
        sb.append(".summary");
        FILE_NAME = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public String loadStackTrace() {
        String strLJJIJLIJ = NativeBridge.LJJIJLIJ(this.mDirectory.getAbsolutePath());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mSigLine);
        sb.append(strLJJIJLIJ);
        return StringBuilderCache.release(sb);
    }

    public static NativeCrashSummary load(File file) {
        if (file.getName().equals(FILE_NAME)) {
            return NativeBridge.LJJIL(file.getAbsolutePath());
        }
        return null;
    }

    public static String parseSignalType(String str) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\(([A-Z_]+)\\)").matcher(str);
            ArrayList arrayList = new ArrayList(2);
            while (matcher.find() && arrayList.size() < 2) {
                arrayList.add(matcher.group(1));
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) "_");
                }
            }
            return sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.cr.NativeCrashSummary", "parseSignalType", "java/lang/Throwable", ProfileManager.VERSION);
            return "SIG_PARSE_ERR";
        }
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public void appendSpecialFilter(JSONObject jSONObject) throws JSONException {
        boolean z;
        JSONObject jSONObjectLJ = C1265410ivQ.LJ("filters", jSONObject);
        File file = new File(C1264990iuk.LJFF(), "configs");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MonitorManager.getAppMonitorAid());
        sb.append(".config");
        C1265410ivQ.LIZIZ("coredump_send_cfg_valid", Boolean.valueOf(new File(file, StringBuilderCache.release(sb)).exists()), jSONObjectLJ);
        boolean z2 = true;
        if (jSONObject.opt("java_data") != null) {
            z = true;
        } else {
            z = false;
        }
        C1265410ivQ.LIZJ("has_java_stack", String.valueOf(z), jSONObjectLJ);
        String str = this.mSigLine;
        if (str != null) {
            C1265410ivQ.LIZJ("native_reason", parseSignalType(str), jSONObjectLJ);
        }
        if (this.mStartPid == this.mPid) {
            z2 = false;
        }
        C1265410ivQ.LJIIIZ(jSONObjectLJ, "fork_crash", String.valueOf(z2));
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public void assemblySpecialCrashBody(CrashBody crashBody, Header header) throws JSONException, IOException {
        boolean z;
        String strC;
        String strLJFF;
        JSONObject jSONObjectOptJSONObject = crashBody.getJson().optJSONObject("filters");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("is_root")) {
            z = true;
        } else {
            z = false;
        }
        crashBody.put("is_root", Boolean.valueOf(z));
        crashBody.put("start_pid", Integer.valueOf(this.mStartPid));
        C442920HIh.LIZJ(this.mDirectory, crashBody.getJson(), true);
        crashBody.put("is_native_crash", 1);
        if (C1265280ivD.LIZ != null) {
            crashBody.put("coredump_ver", Integer.valueOf(C1265280ivD.LJFF() ? 1 : 0));
            crashBody.put("core_dump_uuid", C1265280ivD.LIZ);
        }
        JSONObject json = crashBody.getJson();
        File file = this.mDirectory;
        File file2 = new File(file, "jstack.txt");
        File file3 = new File(file, "abort.txt");
        if (file2.exists()) {
            strC = C1265480ivX.LJFF(file2);
        } else {
            strC = null;
        }
        if (file3.exists() && (strLJFF = C1265480ivX.LJFF(file3)) != null && strLJFF.startsWith("[FATAL:") && strLJFF.contains("Please include Java exception stack in crash report ttwebview:")) {
            new StringBuilder();
            strC = O.C(strC, "Caused by: Please include Java exception stack in crash report\n", strLJFF.substring(strLJFF.indexOf(" ttwebview:") + 11));
        }
        if (!TextUtils.isEmpty(strC)) {
            C1265410ivQ.LJIIIZ(json, "java_data", strC);
        }
        JSONObject json2 = crashBody.getJson();
        File file4 = new File(this.mDirectory, "game_script_stack.txt");
        if (file4.exists()) {
            String strLJFF2 = C1265480ivX.LJFF(file4);
            if (!TextUtils.isEmpty(strLJFF2)) {
                C1265410ivQ.LJIIIZ(json2, "game_script_stack", strLJFF2);
            }
        }
    }

    public NativeCrashSummary(String str, long j, long j2, long j3, String str2, String str3, int i, int i2, int i3, String str4) {
        super(new File(str).getParentFile(), CrashType.NATIVE, j, j2, j3, str2, str3, i, i2);
        this.mStartPid = i3;
        this.mSigLine = str4;
        this.mStackTrace = loadStackTrace();
    }
}
