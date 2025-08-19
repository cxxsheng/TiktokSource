package com.bytedance.crash.general;

import X.C1265410ivQ;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HardwareInfo implements Serializable {
    public static final long serialVersionUID = 20241001154124L;
    public String mCpuAbi;
    public String mCpuHardware;
    public String mCpuModel;
    public String mDisplayDensity;
    public int mDisplayDensityDpi;
    public String mDisplayResolution;
    public long mJiffies;
    public String mRamSize;
    public String mVendorBrand;
    public String mVendorManufacturer;
    public String mVendorModel;

    public long getJiffy() {
        return this.mJiffies;
    }

    public void putTo(JSONObject jSONObject) throws JSONException {
        C1265410ivQ.LJIIIZ(jSONObject, "device_brand", this.mVendorBrand);
        C1265410ivQ.LJIIIZ(jSONObject, "device_model", this.mVendorModel);
        C1265410ivQ.LJIIIZ(jSONObject, "device_manufacturer", this.mVendorManufacturer);
        C1265410ivQ.LJIIIZ(jSONObject, "density_dpi", Integer.valueOf(this.mDisplayDensityDpi));
        C1265410ivQ.LJIIIZ(jSONObject, "resolution", this.mDisplayResolution);
        C1265410ivQ.LJIIIZ(jSONObject, "display_density", this.mDisplayDensity);
        C1265410ivQ.LJIIIZ(jSONObject, "cpu_abi", this.mCpuAbi);
        C1265410ivQ.LJIIIZ(jSONObject, "hardware", this.mCpuHardware);
        C1265410ivQ.LJIIIZ(jSONObject, "cpu_model", this.mCpuModel);
        C1265410ivQ.LJIIIZ(jSONObject, "ram_size", this.mRamSize);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:5|8|(1:(1:11)(1:22))(1:(1:26))|12|(1:14)|15|(1:17)|18|(1:20)|21|(2:135|27)|(3:140|28|(3:137|29|(3:31|(3:142|33|(1:145)(1:148))(1:147)|146)(2:143|69)))|70|73|(1:75)|76|(1:78)|79|(3:81|(2:83|(2:85|(1:87)(1:90))(1:91))(1:92)|88)|89|127|93|125|94|(1:107)(3:98|99|(0)(3:111|(2:113|(2:114|(2:149|116)(2:119|(2:150|121)(1:151))))(1:122)|117))|108|(4:110|111|(0)(0)|117)|122|117) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x018f, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0191, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0192, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0193, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.cr.gen.HardwareInfoHelper", "getTotalMemorySizeFromFile", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ba, code lost:
    
        r3 = r13[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
    
        r11.close();
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c4, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.cr.gen.HardwareInfoHelper", "getCpuModel", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x019a A[PHI: r5
      0x019a: PHI (r5v3 java.io.BufferedReader) = (r5v2 java.io.BufferedReader), (r5v5 java.io.BufferedReader), (r5v5 java.io.BufferedReader) binds: [B:106:0x0193, B:95:0x0166, B:97:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1 A[Catch: IOException -> 0x00e5, TRY_LEAVE, TryCatch #8 {IOException -> 0x00e5, blocks: (B:56:0x00dc, B:58:0x00e1), top: B:129:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ee A[Catch: IOException -> 0x00fb, TRY_ENTER, TryCatch #12 {IOException -> 0x00fb, blocks: (B:69:0x00f4, B:70:0x00f7, B:66:0x00ee), top: B:135:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0168 A[Catch: all -> 0x018f, TryCatch #6 {all -> 0x018f, blocks: (B:94:0x0162, B:96:0x0168, B:98:0x0170), top: B:125:0x0162 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.crash.general.HardwareInfo get(android.content.Context r31, java.io.File r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.general.HardwareInfo.get(android.content.Context, java.io.File):com.bytedance.crash.general.HardwareInfo");
    }
}
