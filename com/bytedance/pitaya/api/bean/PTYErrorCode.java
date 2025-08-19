package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.vivo.push.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class PTYErrorCode implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYErrorCode[] $VALUES;
    public final int code;
    public static final PTYErrorCode SUCCESS = new PTYErrorCode("SUCCESS", 0, 0);
    public static final PTYErrorCode INIT = new PTYErrorCode("INIT", 1, 1);
    public static final PTYErrorCode PACKAGE_NOT_FOUND = new PTYErrorCode("PACKAGE_NOT_FOUND", 2, 2);
    public static final PTYErrorCode PACKAGE_NOT_READY = new PTYErrorCode("PACKAGE_NOT_READY", 3, 3);
    public static final PTYErrorCode PACKAGE_BREAK = new PTYErrorCode("PACKAGE_BREAK", 4, 4);
    public static final PTYErrorCode UNKNOWN = new PTYErrorCode("UNKNOWN", 5, 50);
    public static final PTYErrorCode UNSUPPORT_TASK_TYPE = new PTYErrorCode("UNSUPPORT_TASK_TYPE", 6, 100);
    public static final PTYErrorCode INVALID_INPUT = new PTYErrorCode("INVALID_INPUT", 7, 101);
    public static final PTYErrorCode INVALID_OUTPUT = new PTYErrorCode("INVALID_OUTPUT", 8, 102);
    public static final PTYErrorCode APP_VERSON = new PTYErrorCode("APP_VERSON", 9, CameraPositionSearchWaitTime.DEFAULT);
    public static final PTYErrorCode OS_VERSON = new PTYErrorCode("OS_VERSON", 10, 201);
    public static final PTYErrorCode ENGINE_UNSUPPORT = new PTYErrorCode("ENGINE_UNSUPPORT", 11, 210);
    public static final PTYErrorCode ENGINE_VERSION = new PTYErrorCode("ENGINE_VERSION", 12, 211);
    public static final PTYErrorCode PY_VERSON = new PTYErrorCode("PY_VERSON", 13, 220);
    public static final PTYErrorCode PY_FOUNDATION_VERSION = new PTYErrorCode("PY_FOUNDATION_VERSION", 14, 221);
    public static final PTYErrorCode PY_BRIDGE_VERSION = new PTYErrorCode("PY_BRIDGE_VERSION", 15, 222);
    public static final PTYErrorCode PY_BYTEAI_VERSION = new PTYErrorCode("PY_BYTEAI_VERSION", 16, 223);
    public static final PTYErrorCode PY_LIBRARY_VERSION = new PTYErrorCode("PY_LIBRARY_VERSION", 17, 224);
    public static final PTYErrorCode RESOURCE_VERSION = new PTYErrorCode("RESOURCE_VERSION", 18, 230);
    public static final PTYErrorCode MINPY_VERSION = new PTYErrorCode("MINPY_VERSION", 19, ReportExperiment.MASK_REPORT);
    public static final PTYErrorCode CEP_VERSION = new PTYErrorCode("CEP_VERSION", 20, 260);
    public static final PTYErrorCode NO_MODEL = new PTYErrorCode("NO_MODEL", 21, 300);
    public static final PTYErrorCode NO_HANDLER = new PTYErrorCode("NO_HANDLER", 22, 301);
    public static final PTYErrorCode NO_FOUNDATION = new PTYErrorCode("NO_FOUNDATION", 23, 302);
    public static final PTYErrorCode NO_BRIDGE = new PTYErrorCode("NO_BRIDGE", 24, 303);
    public static final PTYErrorCode NO_BYTEAI = new PTYErrorCode("NO_BYTEAI", 25, 304);
    public static final PTYErrorCode NO_LIBRARY = new PTYErrorCode("NO_LIBRARY", 26, 305);
    public static final PTYErrorCode NO_ENGINE = new PTYErrorCode("NO_ENGINE", 27, 306);
    public static final PTYErrorCode INVALID_DATA = new PTYErrorCode("INVALID_DATA", 28, 310);
    public static final PTYErrorCode NETWORK_ERROR = new PTYErrorCode("NETWORK_ERROR", 29, 400);
    public static final PTYErrorCode SERVER_ERROR = new PTYErrorCode("SERVER_ERROR", 30, 401);
    public static final PTYErrorCode FILE_ERROR = new PTYErrorCode("FILE_ERROR", 31, 402);
    public static final PTYErrorCode MD5_ERROR = new PTYErrorCode("MD5_ERROR", 32, 403);
    public static final PTYErrorCode UNZIP_ERROR = new PTYErrorCode("UNZIP_ERROR", 33, 404);
    public static final PTYErrorCode PRIORITY_ERROR = new PTYErrorCode("PRIORITY_ERROR", 34, 405);
    public static final PTYErrorCode OFFLINE = new PTYErrorCode("OFFLINE", 35, 406);
    public static final PTYErrorCode WIFI_ONLY = new PTYErrorCode("WIFI_ONLY", 36, 407);
    public static final PTYErrorCode TASK_INIT_ERROR = new PTYErrorCode("TASK_INIT_ERROR", 37, LivePhotoEditExperiments.DEFAULT);
    public static final PTYErrorCode TASK_LOAD_ERROR = new PTYErrorCode("TASK_LOAD_ERROR", 38, 501);
    public static final PTYErrorCode TASK_RUN_ERROR = new PTYErrorCode("TASK_RUN_ERROR", 39, 502);
    public static final PTYErrorCode TASK_EXIT_ERROR = new PTYErrorCode("TASK_EXIT_ERROR", 40, 503);
    public static final PTYErrorCode TASK_WATCHDOG = new PTYErrorCode("TASK_WATCHDOG", 41, BuildConfig.VERSION_CODE);
    public static final PTYErrorCode FEATURE_OPEN_ERROR = new PTYErrorCode("FEATURE_OPEN_ERROR", 42, 600);
    public static final PTYErrorCode FEATURE_UPGRADE_ERROR = new PTYErrorCode("FEATURE_UPGRADE_ERROR", 43, 601);
    public static final PTYErrorCode PITAYA_IMPL_NOT_READY = new PTYErrorCode("PITAYA_IMPL_NOT_READY", 44, 700);
    public static final PTYErrorCode SUB_MODULE_SO_ERROR = new PTYErrorCode("SUB_MODULE_SO_ERROR", 45, 701);
    public static final PTYErrorCode SUB_MODULE_OTHER_ERROR = new PTYErrorCode("SUB_MODULE_OTHER_ERROR", 46, 702);
    public static final PTYErrorCode ARTSOTER_IMPL_NOT_READY = new PTYErrorCode("ARTSOTER_IMPL_NOT_READY", 47, 703);
    public static final PTYErrorCode STORAGE_CLEAN = new PTYErrorCode("STORAGE_CLEAN", 48, 704);
    public static final PTYErrorCode ANDROID_CTX_NULL = new PTYErrorCode("ANDROID_CTX_NULL", 49, 705);
    public static final PTYErrorCode CEP_EXECUTE_ERROR = new PTYErrorCode("CEP_EXECUTE_ERROR", 50, 900);

    public static final /* synthetic */ PTYErrorCode[] $values() {
        return new PTYErrorCode[]{SUCCESS, INIT, PACKAGE_NOT_FOUND, PACKAGE_NOT_READY, PACKAGE_BREAK, UNKNOWN, UNSUPPORT_TASK_TYPE, INVALID_INPUT, INVALID_OUTPUT, APP_VERSON, OS_VERSON, ENGINE_UNSUPPORT, ENGINE_VERSION, PY_VERSON, PY_FOUNDATION_VERSION, PY_BRIDGE_VERSION, PY_BYTEAI_VERSION, PY_LIBRARY_VERSION, RESOURCE_VERSION, MINPY_VERSION, CEP_VERSION, NO_MODEL, NO_HANDLER, NO_FOUNDATION, NO_BRIDGE, NO_BYTEAI, NO_LIBRARY, NO_ENGINE, INVALID_DATA, NETWORK_ERROR, SERVER_ERROR, FILE_ERROR, MD5_ERROR, UNZIP_ERROR, PRIORITY_ERROR, OFFLINE, WIFI_ONLY, TASK_INIT_ERROR, TASK_LOAD_ERROR, TASK_RUN_ERROR, TASK_EXIT_ERROR, TASK_WATCHDOG, FEATURE_OPEN_ERROR, FEATURE_UPGRADE_ERROR, PITAYA_IMPL_NOT_READY, SUB_MODULE_SO_ERROR, SUB_MODULE_OTHER_ERROR, ARTSOTER_IMPL_NOT_READY, STORAGE_CLEAN, ANDROID_CTX_NULL, CEP_EXECUTE_ERROR};
    }

    public static EnumEntries<PTYErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PTYErrorCode[] values() {
        return (PTYErrorCode[]) $VALUES.clone();
    }

    static {
        PTYErrorCode[] pTYErrorCodeArr$values = $values();
        $VALUES = pTYErrorCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYErrorCodeArr$values);
    }

    public static PTYErrorCode valueOf(String str) {
        return (PTYErrorCode) Enum.valueOf(PTYErrorCode.class, str);
    }

    public PTYErrorCode(String str, int i, int i2) {
        this.code = i2;
    }
}
