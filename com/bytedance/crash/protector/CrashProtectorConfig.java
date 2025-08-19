package com.bytedance.crash.protector;

import X.C20343814cD;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class CrashProtectorConfig {
    public static final byte[] LJFF = {80, 82, 79, 84};
    public static final byte[] LJI = {48, 48, 51};
    public static final byte[] LJII = {120, 86, 52, 18};
    public static final Pattern LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^com\\.bytedance(\\.\\w+)*$");
    public ArrayList<String> LIZ;
    public ArrayList<String> LIZIZ;
    public byte[] LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public enum ElfTag {
        ELF_BUILD_ID,
        ELF_PATH,
        ELF_NAME
    }

    public enum SymbolTag {
        SYMBOL_ALL,
        SYMBOL_OFFSET,
        SYMBOL_NAME
    }

    public static Long LIZ(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty()) {
            return null;
        }
        if (str.startsWith("0x") || str.startsWith("0X")) {
            try {
                return Long.valueOf(Long.parseLong(str.substring(2), 16));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.pro66.CrashProtectorConfig", "hexStringToLong", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public CrashProtectorConfig(JSONObject jSONObject) {
        JSONObject jSONObject2;
        boolean z;
        JSONObject jSONObject3;
        int i;
        this.LJ = true;
        if (jSONObject != null) {
            if (jSONObject.optInt("enable_open") != 0) {
                z = true;
            } else {
                z = false;
            }
            jSONObject2 = jSONObject.optJSONObject("scope_list");
            jSONObject3 = jSONObject.optJSONObject("config_list");
        } else {
            jSONObject2 = null;
            z = false;
            jSONObject3 = null;
        }
        if (jSONObject2 == null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.pro66.CrashProtectorConfig", "parseWithDefaultConfigs", "java/lang/Throwable", ProfileManager.VERSION);
                if (!z || jSONObject2 == null) {
                    return;
                }
            }
        }
        jSONObject3 = jSONObject3 == null ? new JSONObject() : jSONObject3;
        jSONObject2.put("com.bytedance.__default__", 1);
        jSONObject3.put("__default__.unwindstack.maps", "{ \"scope\": \"com.bytedance.__default__.unwindstack.maps\",\"signals\": [\"SIGSEGV\"], \"backtraces\":[ { \"elf_name\": \"libunwindstack.so\", \"symbol_name\": \"_ZN11unwindstack6Global19FindAndReadVariableEPNS_4MapsEPKc\", \"return_from_current_stack\": 1 }, { \"elf_name\": \"libunwindstack.so\", \"symbol_name\": \"_ZN11unwindstack15GlobalDebugImplINS_7DexFileEmNS_8Uint64_AEE14ForEachSymfileIZNS3_15GetFunctionNameEPNS_4MapsEmPNS_12SharedStringEPmEUlPS1_E_EEbS6_mT_\" }, { \"elf_name\": \"libunwindstack.so\", \"symbol_name\": \"_ZN11unwindstack15GlobalDebugImplINS_7DexFileEmNS_8Uint64_AEE15GetFunctionNameEPNS_4MapsEmPNS_12SharedStringEPm\" }, { \"elf_name\": \"libunwindstack.so\", \"symbol_name\": \"_ZN11unwindstack8Unwinder14FillInDexFrameEv\" } ] } ");
        Iterator<String> itKeys = jSONObject2.keys();
        this.LIZ = new ArrayList<>();
        this.LIZIZ = new ArrayList<>();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.length() < 256 && LJIIIIZZ.matcher(next).matches()) {
                if (jSONObject2.optInt(next) != 0) {
                    this.LIZ.add(next);
                } else {
                    this.LIZIZ.add(next);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("white list size: ");
        sb.append(this.LIZ.size());
        StringBuilderCache.release(sb);
        if (!(!this.LIZ.isEmpty())) {
            return;
        }
        this.LJ = NativeBridge.LJJIJIIJI();
        C20343814cD c20343814cD = new C20343814cD();
        c20343814cD.LIZLLL(LJFF, 4);
        c20343814cD.LIZLLL(LJI, 3);
        c20343814cD.LJ(this.LJ ? 2 : 1);
        c20343814cD.LIZLLL(LJII, 4);
        int iLIZJ = c20343814cD.LIZJ();
        int iLIZJ2 = c20343814cD.LIZJ();
        c20343814cD.LIZ(8);
        int i2 = c20343814cD.LIZIZ;
        if (jSONObject3 == null) {
            i = 0;
        } else {
            Iterator<String> itKeys2 = jSONObject3.keys();
            i = 0;
            while (itKeys2.hasNext()) {
                String strOptString = jSONObject3.optString(itKeys2.next());
                if (!strOptString.isEmpty()) {
                    try {
                        if (LIZIZ(c20343814cD, new JSONObject(strOptString))) {
                            i++;
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.cr.pro66.CrashProtectorConfig", "writeConfigListInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("config count: ");
        sb2.append(i);
        StringBuilderCache.release(sb2);
        if (i <= 0) {
            return;
        }
        c20343814cD.LJI(iLIZJ2, c20343814cD.LIZIZ - i2);
        c20343814cD.LJI(iLIZJ, i);
        byte[] bArr = new byte[8];
        c20343814cD.LIZ(8);
        byte[] bArr2 = c20343814cD.LIZ;
        int i3 = c20343814cD.LIZIZ;
        for (int i4 = 0; i4 < i3; i4 += 8) {
            int i5 = 0;
            do {
                bArr[i5] = (byte) (bArr[i5] ^ bArr2[i4 + i5]);
                i5++;
            } while (i5 < 8);
        }
        c20343814cD.LIZLLL(bArr, 8);
        this.LIZJ = c20343814cD.LIZ;
        this.LIZLLL = c20343814cD.LIZIZ;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03b5 A[PHI: r0
      0x03b5: PHI (r0v129 long) = (r0v126 long), (r0v133 long), (r0v133 long), (r0v133 long) binds: [B:202:0x03de, B:191:0x03af, B:192:0x03b1, B:193:0x03b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x054f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0359 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.C20343814cD r21, org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 1400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.protector.CrashProtectorConfig.LIZIZ(X.14cD, org.json.JSONObject):boolean");
    }
}
