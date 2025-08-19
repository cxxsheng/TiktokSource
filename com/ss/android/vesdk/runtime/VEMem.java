package com.ss.android.vesdk.runtime;

import X.C1763970vtY;
import X.C1765120vvP;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes30.dex */
public class VEMem {
    public static VEMem sInstance;
    public boolean mEnableMemoryMode;
    public boolean mEnableUploadMemSize;
    public boolean mIsArm64v8a;
    public boolean mIsLocalTest;
    public int mLowMemThreshold;
    public int mTotalVirtualSize;
    public final int MEM_THRESHOLD = LivePhotoEditExperiments.DEFAULT;
    public boolean mFirstTimeEnterRecord = true;

    private native String nativeGetRuntimeMemoryInfo();

    public boolean isArm64() {
        return this.mIsArm64v8a;
    }

    static {
        TENativeLibsLoader.loadBase();
        sInstance = null;
    }

    public String getRuntimeMemoryInfo() {
        return nativeGetRuntimeMemoryInfo();
    }

    public double getVirtualMemSize() {
        return VERuntime.getVirtualMemInfo();
    }

    public static VEMem getInstance() {
        if (sInstance == null) {
            synchronized (VEMem.class) {
                if (sInstance == null) {
                    sInstance = new VEMem();
                }
            }
        }
        return sInstance;
    }

    public boolean inLowMemMode() {
        if (!this.mEnableMemoryMode) {
            C1765120vvP.LJI("VEMem", "memory mode disabled");
            return false;
        }
        if (this.mIsArm64v8a) {
            C1765120vvP.LJI("VEMem", "cpu_abi is arm64-v8a, virtual mem info is unnecessary");
            return false;
        }
        double virtualMemSize = this.mTotalVirtualSize - getVirtualMemSize();
        if (virtualMemSize >= this.mLowMemThreshold) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("In low memory mode: free memory size = ");
        sb.append(virtualMemSize);
        sb.append(" threshold = ");
        sb.append(this.mLowMemThreshold);
        C1765120vvP.LJIIIIZZ("VEMem", StringBuilderCache.release(sb));
        return true;
    }

    public VEMem() {
        this.mTotalVirtualSize = 4096;
        this.mLowMemThreshold = 300;
        TENativeLibsLoader.loadBase();
        this.mEnableUploadMemSize = VEConfigCenter.getInstance().getValue("ve_enable_upload_virtual_mem_size", false).booleanValue();
        this.mEnableMemoryMode = VEConfigCenter.getInstance().getValue("ve_enable_memory_mode", false).booleanValue();
        this.mLowMemThreshold = VEConfigCenter.getInstance().getValue("ve_low_memory_threshold", 300);
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("veabtest_fix_crash_opt", false).booleanValue();
        String str = Build.SUPPORTED_ABIS[0];
        if (!zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpu_abi = ");
            sb.append(str);
            C1765120vvP.LJI("VEMem", StringBuilderCache.release(sb));
        }
        if (str.equals("armeabi-v7a")) {
            this.mTotalVirtualSize = 3072;
            if (!zBooleanValue) {
                C1765120vvP.LJI("VEMem", "set mTotalVirtualSize to 3072MB");
            }
        }
        this.mIsArm64v8a = VERuntime.isArm64();
    }

    public void setIsLocalTest(boolean z) {
        this.mIsLocalTest = z;
    }

    public void uploadVirtualMemSize(int i) {
        String str;
        if (!this.mEnableUploadMemSize) {
            C1765120vvP.LJI("VEMem", "upload mem size is disabled");
            return;
        }
        if (this.mIsArm64v8a) {
            C1765120vvP.LJI("VEMem", "cpu_abi is arm64-v8a, virtual mem info is unnecessary");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        double virtualMemSize = getVirtualMemSize();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get virtual mem size cost ");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb.append("ms");
        C1765120vvP.LJI("VEMem", StringBuilderCache.release(sb));
        if (virtualMemSize <= 0.0d) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str = "";
                            } else {
                                str = "te_composition_leave_virtual_memory_size";
                                C1763970vtY.LJ("te_composition_leave_virtual_memory_size", virtualMemSize);
                            }
                        } else {
                            str = "te_composition_enter_virtual_memory_size";
                            C1763970vtY.LJ("te_composition_enter_virtual_memory_size", virtualMemSize);
                        }
                    } else {
                        str = "te_edit_leave_virtual_memory_size";
                        C1763970vtY.LJ("te_edit_leave_virtual_memory_size", virtualMemSize);
                    }
                } else {
                    str = "te_edit_enter_virtual_memory_size";
                    C1763970vtY.LJ("te_edit_enter_virtual_memory_size", virtualMemSize);
                }
            } else {
                str = "te_record_leave_virtual_memory_size";
                C1763970vtY.LJ("te_record_leave_virtual_memory_size", virtualMemSize);
            }
        } else {
            str = "te_record_enter_virtual_memory_size";
            C1763970vtY.LJ("te_record_enter_virtual_memory_size", virtualMemSize);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" virtual mem size ");
        sb2.append(virtualMemSize);
        sb2.append("MB");
        C1765120vvP.LJI("VEMem", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("upload virtual mem size cost ");
        sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
        C1765120vvP.LJI("VEMem", StringBuilderCache.release(sb3));
    }
}
