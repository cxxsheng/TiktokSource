package com.bytedance.lynx.webview.internal;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes41.dex */
public enum LoadEventType {
    StartImpl_begin(1),
    DoCrossProcessInitialization_begin(2),
    LoadPreCheck_abi_enbale(3),
    CheckSwitch_enable_ttwebview(4),
    LoadPreCheck_switch_enable(5),
    CheckSwitch_enable_ttwebview_by_multiprocess_setting(6),
    CheckSoVersion_has_cachesoVersionCode(100),
    CheckSoVersion_not_old_soVersion(101),
    LoadPreCheck_soVersion_suited(102),
    LoadPreCheck_decompress_md5_empty(103),
    LoadPreCheck_md5_not_empty(104),
    LoadPreCheck_not_first_download(105),
    LoadPreCheck_first_download(106),
    LoadPreCheck_so_exits(107),
    LoadPreCheck_not_support_core(108),
    LoadPreCheck_hostabi_enable(109),
    LoadPreCheck_dex_compiled(110),
    LoadPreCheck_rs_kernel(111),
    LoadPreCheck_so_runtime_environment(112),
    LoadPreCheck_integrity_check(113),
    ErrorCheck_success(120),
    DoCrossProcessInitialization_load_ttwebview(CameraPositionSearchWaitTime.DEFAULT),
    DoCreateHookProvider_begin(201),
    InitProvider_addClasses_success(202),
    InitProvider_checkGlueVersion_success(203),
    DoCreateHookProvider_initProvider_success(204),
    OnLoad_Success(999),
    Default_Type(-1);

    public static String[] SuccessStatus = {"DoCreateHookProvider_initProvider_success"};
    public int StatusCode;

    public int getStatusCode() {
        return this.StatusCode;
    }

    public static LoadEventType getLoadEventType(int i) {
        for (LoadEventType loadEventType : values()) {
            if (loadEventType.getStatusCode() == i) {
                return loadEventType;
            }
        }
        return null;
    }

    public static LoadEventType getLoadEventTypeByIndex(int i) {
        for (LoadEventType loadEventType : values()) {
            if (loadEventType.ordinal() == i) {
                return loadEventType;
            }
        }
        return null;
    }

    public static boolean isSucessStatus(String str) {
        for (String str2 : SuccessStatus) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    LoadEventType(int i) {
        this.StatusCode = i;
    }
}
