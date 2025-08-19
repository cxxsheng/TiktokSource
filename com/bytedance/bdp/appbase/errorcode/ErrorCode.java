package com.bytedance.bdp.appbase.errorcode;

import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.camera.sdk.BuildConfig;

/* loaded from: classes4.dex */
public interface ErrorCode {
    String getCode();

    String getDesc();

    int getLoadErrorCode();

    String getLoadFailedTypeName();

    int getMonitorStatus();

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PKG_FILE_OFFSET_WRONG' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class DOWNLOAD implements ErrorCode {
        public static final /* synthetic */ DOWNLOAD[] $VALUES;
        public static final DOWNLOAD MAGIC_STRING_ERROR;
        public static final DOWNLOAD PKG_FILE_OFFSET_WRONG;
        public static final DOWNLOAD UNKNOWN;
        public int code;
        public int codeNew;
        public String desc;
        public String loadFailedTypeName;
        public int monitorStatus = 1017;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return this.codeNew;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return this.loadFailedTypeName;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return this.monitorStatus;
        }

        public static DOWNLOAD[] values() {
            return (DOWNLOAD[]) $VALUES.clone();
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Flow.Download.getCode());
            sb.append(this.code);
            return StringBuilderCache.release(sb);
        }

        static {
            LoadFailedType.OtherFailed otherFailed = LoadFailedType.OtherFailed.INSTANCE;
            DOWNLOAD download = new DOWNLOAD("PKG_FILE_OFFSET_WRONG", 0, 10004022, 104, "file offset error", otherFailed);
            PKG_FILE_OFFSET_WRONG = download;
            DOWNLOAD download2 = new DOWNLOAD("UNKNOWN", 1, 10004003, 108, "unknown error", otherFailed);
            UNKNOWN = download2;
            DOWNLOAD download3 = new DOWNLOAD("MAGIC_STRING_ERROR", 2, 10004026, 102, "the head of the ttpkg contains TTPKG", otherFailed);
            MAGIC_STRING_ERROR = download3;
            $VALUES = new DOWNLOAD[]{download, download2, download3};
        }

        public static DOWNLOAD valueOf(String str) {
            return (DOWNLOAD) Enum.valueOf(DOWNLOAD.class, str);
        }

        public DOWNLOAD(String str, int i, int i2, int i3, String str2, LoadFailedType.OtherFailed otherFailed) {
            this.loadFailedTypeName = "";
            this.codeNew = i2;
            this.code = i3;
            this.desc = str2;
            this.loadFailedTypeName = otherFailed.name;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOT_READY_IN_TIME' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class JSCORE implements ErrorCode {
        public static final /* synthetic */ JSCORE[] $VALUES;
        public static final JSCORE APP_SERVICE_READ_FAILED;
        public static final JSCORE JS_LOAD_SCRIPT_ERROR;
        public static final JSCORE LIB_VERSION_TOO_LOW;
        public static final JSCORE NOT_READY_IN_TIME;
        public static final JSCORE REGISTER_NATIVE_SC_CONFIG;
        public static final JSCORE REQUIRE_UNITY_PLUGIN_ERROR;
        public static final JSCORE TMA_CONFIG_EXECUTE_ERROR;
        public static final JSCORE TMA_CORE_EXECUTE_ERROR;
        public static final JSCORE TMA_JS_ENGINE_ERROR;
        public static final JSCORE TMG_GAME_JS_READY_TIMEOUT;
        public static final JSCORE TMG_SETUP_ENGINE_ERROR;
        public static final JSCORE UNITY_WEBGL_CORE_EXECUTE_ERROR;
        public int code;
        public int codeNew;
        public String desc;
        public String loadFailedTypeName;
        public int monitorStatus = 6050;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return this.codeNew;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return this.loadFailedTypeName;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return this.monitorStatus;
        }

        public static JSCORE[] values() {
            return (JSCORE[]) $VALUES.clone();
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Flow.JsCore.getCode());
            sb.append(this.code);
            return StringBuilderCache.release(sb);
        }

        static {
            LoadFailedType.ReadyTimeout readyTimeout = LoadFailedType.ReadyTimeout.INSTANCE;
            JSCORE jscore = new JSCORE("NOT_READY_IN_TIME", 0, 10004033, -1, "not ready in time, page error", readyTimeout);
            NOT_READY_IN_TIME = jscore;
            LoadFailedType.JscFailed jscFailed = LoadFailedType.JscFailed.INSTANCE;
            JSCORE jscore2 = new JSCORE("APP_SERVICE_READ_FAILED", 1, 10004040, -1, "app-service.js read failed", jscFailed);
            APP_SERVICE_READ_FAILED = jscore2;
            JSCORE jscore3 = new JSCORE("TMA_CORE_EXECUTE_ERROR", 2, 10004049, 101, "tma-core.js execute failed", jscFailed);
            TMA_CORE_EXECUTE_ERROR = jscore3;
            JSCORE jscore4 = new JSCORE("TMA_CONFIG_EXECUTE_ERROR", 3, 10004050, 102, "exception occured when execute TMAConfig", jscFailed);
            TMA_CONFIG_EXECUTE_ERROR = jscore4;
            JSCORE jscore5 = new JSCORE("JS_LOAD_SCRIPT_ERROR", 4, 10004053, 111, "js load failed", jscFailed);
            JS_LOAD_SCRIPT_ERROR = jscore5;
            JSCORE jscore6 = new JSCORE("TMA_JS_ENGINE_ERROR", 5, 10004051, 109, "JS Engine failed", jscFailed);
            TMA_JS_ENGINE_ERROR = jscore6;
            JSCORE jscore7 = new JSCORE("TMG_SETUP_ENGINE_ERROR", 6, 10004052, 110, "littlegame setupEngine failed", jscFailed);
            TMG_SETUP_ENGINE_ERROR = jscore7;
            JSCORE jscore8 = new JSCORE("UNITY_WEBGL_CORE_EXECUTE_ERROR", 7, 10004054, 112, "unity js core load failed", jscFailed);
            UNITY_WEBGL_CORE_EXECUTE_ERROR = jscore8;
            JSCORE jscore9 = new JSCORE("TMG_GAME_JS_READY_TIMEOUT", 8, 10004055, 113, "game.js ready timeout", readyTimeout);
            TMG_GAME_JS_READY_TIMEOUT = jscore9;
            JSCORE jscore10 = new JSCORE("REGISTER_NATIVE_SC_CONFIG", 9, 10004058, 114, "unity js core load failed", jscFailed);
            REGISTER_NATIVE_SC_CONFIG = jscore10;
            JSCORE jscore11 = new JSCORE("REQUIRE_UNITY_PLUGIN_ERROR", 10, 10004059, 115, "register native sc config", jscFailed);
            REQUIRE_UNITY_PLUGIN_ERROR = jscore11;
            JSCORE jscore12 = new JSCORE("LIB_VERSION_TOO_LOW", 11, 10004060, 116, "base lib version is too low", jscFailed);
            LIB_VERSION_TOO_LOW = jscore12;
            $VALUES = new JSCORE[]{jscore, jscore2, jscore3, jscore4, jscore5, jscore6, jscore7, jscore8, jscore9, jscore10, jscore11, jscore12};
        }

        public static JSCORE valueOf(String str) {
            return (JSCORE) Enum.valueOf(JSCORE.class, str);
        }

        public JSCORE(String str, int i, int i2, int i3, String str2, LoadFailedType loadFailedType) {
            this.loadFailedTypeName = "";
            this.codeNew = i2;
            this.code = i3;
            this.desc = str2;
            this.loadFailedTypeName = loadFailedType.name;
        }
    }

    public static class LYNX implements ErrorCode {
        public static final LYNX d;
        public static final LYNX e;
        public static final LYNX f;
        public static final LYNX g;
        public static final LYNX h;
        public static final LYNX i;
        public static final LYNX j;
        public final String a;
        public final int b;
        public final String c;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public final int getMonitorStatus() {
            return 0;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public final String getDesc() {
            return this.a;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public final int getLoadErrorCode() {
            return this.b;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public final String getLoadFailedTypeName() {
            return this.c;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public final String getCode() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Flow.Lynx.getCode());
            sb.append(0);
            return StringBuilderCache.release(sb);
        }

        static {
            LoadFailedType.PageFailed pageFailed = LoadFailedType.PageFailed.INSTANCE;
            d = new LYNX(10007102, "Failed To load template", pageFailed);
            e = new LYNX(10007107, "Signature check failed", pageFailed);
            f = new LYNX(10007201, "The script has syntax errors or other runtime errors.", pageFailed);
            g = new LYNX(10007501, "Fatal error in element API", pageFailed);
            h = new LYNX(10007502, "Element update error", pageFailed);
            i = new LYNX(10007991, "Fatal error in renderer function", pageFailed);
            j = new LYNX(10007001, "common error, check subErrorCode", pageFailed);
        }

        public LYNX(int i2, String str, LoadFailedType.PageFailed pageFailed) {
            this.c = "";
            this.b = i2;
            this.a = str;
            this.c = pageFailed.name;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SCHEME_NOT_MATCH' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class MAIN implements ErrorCode {
        public static final /* synthetic */ MAIN[] $VALUES;
        public static final MAIN ACTIVITY_CONTAINER_MINIGAMEINIT_FAILED;
        public static final MAIN BIND_BDPAPPCONTEXT_FAILED;
        public static final MAIN CAN_NOT_FOUND_MINI_APP_CONFIG;
        public static final MAIN CAN_NOT_FOUND_PKG_FILE;
        public static final MAIN CAN_NOT_FOUND_PLUGIN_APP_CONFIG;
        public static final MAIN DEVICE_BLACK_LIST;
        public static final MAIN GAME_MODULE_NOT_READY;
        public static final MAIN GET_LAUNCH_INFO_ERROR;
        public static final MAIN LAUNCH_INFO_ERROR;
        public static final MAIN PARSE_APPCONFIG_ERROR;
        public static final MAIN REMOTE_DEBUG_LOCAL_FAST_CONNECT_FAIL;
        public static final MAIN SCHEME_APPID_NULL;
        public static final MAIN SCHEME_NOT_MATCH;
        public static final MAIN SCHEME_NULL_ERROR;
        public static final MAIN SDK_INIT_ERROR;
        public static final MAIN START_MINI_APP_ERROR;
        public static final MAIN START_MODE_ERROR;
        public static final MAIN UNITY_WEBGL_PRELOAD_BUNDLE_ERROR;
        public static final MAIN UNITY_WEBGL_REBIND_ENGINE_ERROR;
        public int code;
        public int codeNew;
        public String desc;
        public String loadFailedTypeName;
        public int monitorStatus;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return this.codeNew;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return this.loadFailedTypeName;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return this.monitorStatus;
        }

        public static MAIN[] values() {
            return (MAIN[]) $VALUES.clone();
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Flow.Main.getCode());
            sb.append(this.code);
            return StringBuilderCache.release(sb);
        }

        static {
            BdpLoadFailedType.InvalidSchema invalidSchema = BdpLoadFailedType.InvalidSchema.INSTANCE;
            MAIN main = new MAIN("SCHEME_NOT_MATCH", 0, 10001001, 102, "host of schema not microgame/microapp", 5000, invalidSchema);
            SCHEME_NOT_MATCH = main;
            MAIN main2 = new MAIN("SCHEME_APPID_NULL", 1, 10001002, 103, "AppId in schema is null", 5000, invalidSchema);
            SCHEME_APPID_NULL = main2;
            MAIN main3 = new MAIN("DEVICE_BLACK_LIST", 2, 10001004, 105, "blocklist of device", 5000, BdpLoadFailedType.DisableSchema.INSTANCE);
            DEVICE_BLACK_LIST = main3;
            BdpLoadFailedType.OtherFailed otherFailed = BdpLoadFailedType.OtherFailed.INSTANCE;
            MAIN main4 = new MAIN("SCHEME_NULL_ERROR", 3, 10001005, 101, "scheme is null", 5000, otherFailed);
            SCHEME_NULL_ERROR = main4;
            MAIN main5 = new MAIN("SDK_INIT_ERROR", 4, 10002002, 100, "SDK init failed", 5000, LoadFailedType.MiniAppInitError.INSTANCE);
            SDK_INIT_ERROR = main5;
            BdpLoadFailedType.OpenActivityError openActivityError = BdpLoadFailedType.OpenActivityError.INSTANCE;
            MAIN main6 = new MAIN("START_MINI_APP_ERROR", 5, 10002003, 106, "launch miniapp/minigame Activity failed", 5000, openActivityError);
            START_MINI_APP_ERROR = main6;
            MAIN main7 = new MAIN("PARSE_APPCONFIG_ERROR", 6, 10004061, 107, "parse AppConfig failed", 1006, otherFailed);
            PARSE_APPCONFIG_ERROR = main7;
            MAIN main8 = new MAIN("GAME_MODULE_NOT_READY", 7, 10002004, 112, "game module not load", 5000, BdpLoadFailedType.ModuleFailed.INSTANCE);
            GAME_MODULE_NOT_READY = main8;
            MAIN main9 = new MAIN("START_MODE_ERROR", 8, 10002005, 116, "start mode error", 5000, BdpLoadFailedType.StartModelError.INSTANCE);
            START_MODE_ERROR = main9;
            BdpLoadFailedType.BindAppContextError bindAppContextError = BdpLoadFailedType.BindAppContextError.INSTANCE;
            MAIN main10 = new MAIN("LAUNCH_INFO_ERROR", 9, 10002006, 117, "launch info error", 5000, bindAppContextError);
            LAUNCH_INFO_ERROR = main10;
            MAIN main11 = new MAIN("REMOTE_DEBUG_LOCAL_FAST_CONNECT_FAIL", 10, 10002007, 123, "remote debug local fast debug connect fail", 5000, otherFailed);
            REMOTE_DEBUG_LOCAL_FAST_CONNECT_FAIL = main11;
            MAIN main12 = new MAIN("UNITY_WEBGL_REBIND_ENGINE_ERROR", 11, 10002008, 124, "unity webgl rebind engine error", 5000, otherFailed);
            UNITY_WEBGL_REBIND_ENGINE_ERROR = main12;
            MAIN main13 = new MAIN("UNITY_WEBGL_PRELOAD_BUNDLE_ERROR", 12, 10002009, 125, "unity webgl preload bundle error", 5000, otherFailed);
            UNITY_WEBGL_PRELOAD_BUNDLE_ERROR = main13;
            MAIN main14 = new MAIN("GET_LAUNCH_INFO_ERROR", 13, 10002010, 126, "get bind launchInfo error", 5000, bindAppContextError);
            GET_LAUNCH_INFO_ERROR = main14;
            MAIN main15 = new MAIN("ACTIVITY_CONTAINER_MINIGAMEINIT_FAILED", 14, 10002011, NitaOptAB.OPEN_ALL, "minigameInit failed on activity create", 5000, openActivityError);
            ACTIVITY_CONTAINER_MINIGAMEINIT_FAILED = main15;
            MAIN main16 = new MAIN("BIND_BDPAPPCONTEXT_FAILED", 15, 10002014, 128, "bind appContext failed", 5000, bindAppContextError);
            BIND_BDPAPPCONTEXT_FAILED = main16;
            MAIN main17 = new MAIN("CAN_NOT_FOUND_PLUGIN_APP_CONFIG", 16, 10004018, 119, "can not found plugin app config data", 5000, otherFailed);
            CAN_NOT_FOUND_PLUGIN_APP_CONFIG = main17;
            MAIN main18 = new MAIN("CAN_NOT_FOUND_MINI_APP_CONFIG", 17, 10004001, 120, "can not found mini app config data", 5000, otherFailed);
            CAN_NOT_FOUND_MINI_APP_CONFIG = main18;
            MAIN main19 = new MAIN("CAN_NOT_FOUND_PKG_FILE", 18, 10004017, BuildConfig.VERSION_CODE, "can not found package file", 5000, otherFailed);
            CAN_NOT_FOUND_PKG_FILE = main19;
            $VALUES = new MAIN[]{main, main2, main3, main4, main5, main6, main7, main8, main9, main10, main11, main12, main13, main14, main15, main16, main17, main18, main19};
        }

        public static MAIN valueOf(String str) {
            return (MAIN) Enum.valueOf(MAIN.class, str);
        }

        public MAIN(String str, int i, int i2, int i3, String str2, int i4, BdpLoadFailedType bdpLoadFailedType) {
            this.loadFailedTypeName = "";
            this.codeNew = i2;
            this.code = i3;
            this.desc = str2;
            this.monitorStatus = i4;
            this.loadFailedTypeName = bdpLoadFailedType.name;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'META_BUILD_TAG_MIN_JSSDK_LOW' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class META implements ErrorCode {
        public static final /* synthetic */ META[] $VALUES;
        public static final META CODE_ERROR;
        public static final META FORCE_FALLBACK_TO_NOT_ONLINE;
        public static final META HOST_MISMATCH;
        public static final META INTERACTION_GAME_SCHEMA_NULL;
        public static final META INVALID_APP_ID;
        public static final META INVALID_JS_SDK;
        public static final META INVALID_VERSION;
        public static final META JSON_ERROR;
        public static final META LYNX_META_MISS_ENTRY_PAGE_PATH;
        public static final META LYNX_META_RENDER_TYPE_ERROR;
        public static final META META_BUILD_TAG_BLOCKED;
        public static final META META_BUILD_TAG_MIN_JSSDK_LOW;
        public static final META META_DATA_IS_EMPTY;
        public static final META META_REQUEST_CLIENT_NET_ERROR;
        public static final META META_REQUEST_INVALID_APP_ID;
        public static final META META_REQUEST_INVALID_PARAMS;
        public static final META META_VERSION_STATE_UNKNOWN;
        public static final META META_XPLUGIN_PREVIEW_DATA_ERROR;
        public static final META META_XPLUGIN_URL_NULL;
        public static final META NOT_ONLINE;
        public static final META NULL;
        public static final META OFFLINE;
        public static final META PARSE_DOWNLOAD_INFO_FAIL;
        public static final META PARSE_ERROR;
        public static final META PARSE_ERROR_NO_DOWNLOAD_INFO;
        public static final META PARSE_ERROR_NO_PACKAGE_CONFIG;
        public static final META PERMISSION_DENY;
        public static final META PLUGIN_ID_NULL;
        public static final META QRCODE_EXPIRED;
        public static final META SAVE_META_FAILED;
        public static final META TECH_TYPE_NOT_SUPPORT;
        public static final META UNKNOWN;
        public static final META WEB_META_RENDER_TYPE_ERROR;
        public int code;
        public int codeNew;
        public String desc;
        public String loadFailedTypeName;
        public int monitorStatus;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return this.codeNew;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return this.loadFailedTypeName;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return this.monitorStatus;
        }

        public static META[] values() {
            return (META[]) $VALUES.clone();
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Flow.Meta.getCode());
            sb.append(this.code);
            return StringBuilderCache.release(sb);
        }

        static {
            META meta = new META("OFFLINE", 0, 10003001, 106, "miniapp/minigame offlined", 1026, LoadFailedType.OfflineMeta.INSTANCE);
            OFFLINE = meta;
            META meta2 = new META("INVALID_JS_SDK", 1, 10003002, 109, "jssdk lower then the limit of miniapp/minigame", 1026, LoadFailedType.InvalidJsSdkMeta.INSTANCE);
            INVALID_JS_SDK = meta2;
            LoadFailedType.MetaFailed metaFailed = LoadFailedType.MetaFailed.INSTANCE;
            META meta3 = new META("META_BUILD_TAG_MIN_JSSDK_LOW", 2, 10003003, NitaOptAB.OPEN_ALL, "meta build_tag min jssdk check fail", 1026, metaFailed);
            META_BUILD_TAG_MIN_JSSDK_LOW = meta3;
            META meta4 = new META("META_VERSION_STATE_UNKNOWN", 3, 10003004, 110, "Request the latest meta: The meta service returns an abnormal state of the mini-program VersionState", 1014, metaFailed);
            META_VERSION_STATE_UNKNOWN = meta4;
            META meta5 = new META("META_BUILD_TAG_BLOCKED", 4, 10003005, 126, "meta build_tag is blocked", 1026, metaFailed);
            META_BUILD_TAG_BLOCKED = meta5;
            META meta6 = new META("PARSE_DOWNLOAD_INFO_FAIL", 5, 10003006, 115, "meta parse error,meta packages is empty", 1014, LoadFailedType.ParseDownloadInfoErrorMeta.INSTANCE);
            PARSE_DOWNLOAD_INFO_FAIL = meta6;
            META meta7 = new META("PARSE_ERROR_NO_PACKAGE_CONFIG", 6, 10003007, "meta parse error,meta packageConfig is null", 1014, metaFailed);
            PARSE_ERROR_NO_PACKAGE_CONFIG = meta7;
            META meta8 = new META("PARSE_ERROR_NO_DOWNLOAD_INFO", 7, 10003008, "meta parse error,meta download info not found", 1014, metaFailed);
            PARSE_ERROR_NO_DOWNLOAD_INFO = meta8;
            META meta9 = new META("PARSE_ERROR", 8, 10003006, 101, "meta parse error,meta packages is empty", 1014, metaFailed);
            PARSE_ERROR = meta9;
            META meta10 = new META("NULL", 9, 10003011, 100, "the result of META is null", 1012, metaFailed);
            NULL = meta10;
            META meta11 = new META("LYNX_META_MISS_ENTRY_PAGE_PATH", 10, 10003013, 123, "annie app meta miss entryPagePath", 1026, metaFailed);
            LYNX_META_MISS_ENTRY_PAGE_PATH = meta11;
            META meta12 = new META("META_REQUEST_CLIENT_NET_ERROR", 11, 10003015, "The meta request is cancelled or fails.", 1014, metaFailed);
            META_REQUEST_CLIENT_NET_ERROR = meta12;
            META meta13 = new META("META_REQUEST_INVALID_APP_ID", 12, 10003017, "meta request appId is nil", 1014, metaFailed);
            META_REQUEST_INVALID_APP_ID = meta13;
            META meta14 = new META("META_REQUEST_INVALID_PARAMS", 13, 10003018, "meta request params invalid", 1014, metaFailed);
            META_REQUEST_INVALID_PARAMS = meta14;
            META meta15 = new META("CODE_ERROR", 14, 10003019, 102, "server error", 1014, metaFailed);
            CODE_ERROR = meta15;
            META meta16 = new META("JSON_ERROR", 15, 10003021, 105, "JSONString error when parsing meta", 1014, metaFailed);
            JSON_ERROR = meta16;
            META meta17 = new META("TECH_TYPE_NOT_SUPPORT", 16, 10003022, 119, "tech type not support", 1026, LoadFailedType.TechTypeNotSupportMeta.INSTANCE);
            TECH_TYPE_NOT_SUPPORT = meta17;
            META meta18 = new META("META_DATA_IS_EMPTY", 17, 10003023, "meta is invalid: data is empty", 1026, metaFailed);
            META_DATA_IS_EMPTY = meta18;
            META meta19 = new META("INVALID_APP_ID", 18, 10003025, 103, "appid is null in response of meta", 1014, metaFailed);
            INVALID_APP_ID = meta19;
            META meta20 = new META("INVALID_VERSION", 19, 10003026, 104, "appVersion is null in response of meta", 1014, metaFailed);
            INVALID_VERSION = meta20;
            META meta21 = new META("PERMISSION_DENY", 20, 10003031, 108, "no permission access miniapp/minigame", 1026, LoadFailedType.PermissionDenyMeta.INSTANCE);
            PERMISSION_DENY = meta21;
            META meta22 = new META("QRCODE_EXPIRED", 21, 10003032, 111, "QR CODE expired", 1026, LoadFailedType.QRCodeExpiredMeta.INSTANCE);
            QRCODE_EXPIRED = meta22;
            META meta23 = new META("PLUGIN_ID_NULL", 22, 10003033, 117, "request meta but plugin id is null", 1014, metaFailed);
            PLUGIN_ID_NULL = meta23;
            META meta24 = new META("SAVE_META_FAILED", 23, 10003034, 118, "save meta failed", 1014, metaFailed);
            SAVE_META_FAILED = meta24;
            META meta25 = new META("INTERACTION_GAME_SCHEMA_NULL", 24, 10003035, BuildConfig.VERSION_CODE, "interaction game schema null", 1014, metaFailed);
            INTERACTION_GAME_SCHEMA_NULL = meta25;
            META meta26 = new META("LYNX_META_RENDER_TYPE_ERROR", 25, 10003036, 122, "meta renderType is not annie", 1026, metaFailed);
            LYNX_META_RENDER_TYPE_ERROR = meta26;
            META meta27 = new META("WEB_META_RENDER_TYPE_ERROR", 26, 10003037, 124, "meta renderType is not web", 1026, metaFailed);
            WEB_META_RENDER_TYPE_ERROR = meta27;
            META meta28 = new META("META_XPLUGIN_PREVIEW_DATA_ERROR", 27, 10003038, 125, "meta xplugin data error", 1026, metaFailed);
            META_XPLUGIN_PREVIEW_DATA_ERROR = meta28;
            META meta29 = new META("UNKNOWN", 28, 10003041, -1, "meta unknown error", 1026, metaFailed);
            UNKNOWN = meta29;
            META meta30 = new META("META_XPLUGIN_URL_NULL", 29, 10003042, "meta xplugin urls check fail", 1026, metaFailed);
            META_XPLUGIN_URL_NULL = meta30;
            META meta31 = new META("HOST_MISMATCH", 30, 10006002, 107, "miniapp/minigame not support current host", 1026, LoadFailedType.HostMismatchMeta.INSTANCE);
            HOST_MISMATCH = meta31;
            META meta32 = new META("NOT_ONLINE", 31, 10006005, 114, "miniapp is not online on this host", 1026, LoadFailedType.NotOnLineMeta.INSTANCE);
            NOT_ONLINE = meta32;
            META meta33 = new META("FORCE_FALLBACK_TO_NOT_ONLINE", 32, 10006006, 120, "force fallback to not online", 1012, LoadFailedType.ForceFallbackToNotOnline.INSTANCE);
            FORCE_FALLBACK_TO_NOT_ONLINE = meta33;
            $VALUES = new META[]{meta, meta2, meta3, meta4, meta5, meta6, meta7, meta8, meta9, meta10, meta11, meta12, meta13, meta14, meta15, meta16, meta17, meta18, meta19, meta20, meta21, meta22, meta23, meta24, meta25, meta26, meta27, meta28, meta29, meta30, meta31, meta32, meta33};
        }

        public void setCode(int i) {
            this.code = i;
        }

        public static META valueOf(String str) {
            return (META) Enum.valueOf(META.class, str);
        }

        public META(String str, int i, int i2, String str2, int i3, LoadFailedType.MetaFailed metaFailed) {
            this.code = -1;
            this.loadFailedTypeName = "";
            this.codeNew = i2;
            this.desc = str2;
            this.monitorStatus = i3;
            this.loadFailedTypeName = metaFailed.name;
        }

        public META(String str, int i, int i2, int i3, String str2, int i4, LoadFailedType loadFailedType) {
            this.loadFailedTypeName = "";
            this.codeNew = i2;
            this.code = i3;
            this.desc = str2;
            this.monitorStatus = i4;
            this.loadFailedTypeName = loadFailedType.name;
        }
    }

    /* loaded from: classes43.dex */
    public static class NETWORK implements ErrorCode {
        public final int a;
        public final String b;
        public final int c;
        public static NETWORK SUCCESS = new NETWORK(0, "execute success", 0);
        public static NETWORK NETWORK_NOT_AVAILABLE = new NETWORK(100, "network not available", 6070);
        public static NETWORK NETWORK_CHANGED_ERROR = new NETWORK(101, "network state chagne", 6070);
        public static NETWORK NETWORK_DNS_ERROR = new NETWORK(102, "DNS parse error", 6070);
        public static NETWORK NETWORK_CONNECT_ERROR = new NETWORK(103, "network connect error(timeout+aborted+refused+reset)", 6070);
        public static NETWORK NETWORK_UNKNOWN_ERROR = new NETWORK(104, "SDK unknown error", 6070);

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return 0;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return "";
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.b;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return this.c;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            return String.valueOf(this.a);
        }

        public NETWORK(int i, String str, int i2) {
            this.a = i;
            this.b = str;
            this.c = i2;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'APPEND_PAGE_FRAME' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class WEBVIEW implements ErrorCode {
        public static final /* synthetic */ WEBVIEW[] $VALUES;
        public static final WEBVIEW APPEND_PAGE_FRAME;
        public static final WEBVIEW ON_RENDER_PROCESS_GONE;
        public static final WEBVIEW RECEIVE_WEBVIEW_ERROR;
        public static final WEBVIEW TEMPLATE_NOT_FOUND;
        public int code;
        public int codeNew;
        public String desc;
        public String loadFailedTypeName;
        public int monitorStatus;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return this.codeNew;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return this.loadFailedTypeName;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return this.monitorStatus;
        }

        public static WEBVIEW[] values() {
            return (WEBVIEW[]) $VALUES.clone();
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Flow.WebView.getCode());
            sb.append(this.code);
            return StringBuilderCache.release(sb);
        }

        static {
            LoadFailedType.OtherFailed otherFailed = LoadFailedType.OtherFailed.INSTANCE;
            WEBVIEW webview = new WEBVIEW("APPEND_PAGE_FRAME", 0, 10004041, 115, "append pageframe error", 3002, otherFailed);
            APPEND_PAGE_FRAME = webview;
            WEBVIEW webview2 = new WEBVIEW("TEMPLATE_NOT_FOUND", 1, 10004046, 100, "template.html not exist", 6002, otherFailed);
            TEMPLATE_NOT_FOUND = webview2;
            WEBVIEW webview3 = new WEBVIEW("RECEIVE_WEBVIEW_ERROR", 2, 10004047, 111, "receive webview exception when executing js", 3002, otherFailed);
            RECEIVE_WEBVIEW_ERROR = webview3;
            WEBVIEW webview4 = new WEBVIEW("ON_RENDER_PROCESS_GONE", 3, 10004048, 112, "receive onRenderProcessGone event", 3003, otherFailed);
            ON_RENDER_PROCESS_GONE = webview4;
            $VALUES = new WEBVIEW[]{webview, webview2, webview3, webview4};
        }

        public static WEBVIEW valueOf(String str) {
            return (WEBVIEW) Enum.valueOf(WEBVIEW.class, str);
        }

        public WEBVIEW(String str, int i, int i2, int i3, String str2, int i4, LoadFailedType.OtherFailed otherFailed) {
            this.loadFailedTypeName = "";
            this.codeNew = i2;
            this.code = i3;
            this.desc = str2;
            this.monitorStatus = i4;
            this.loadFailedTypeName = otherFailed.name;
        }
    }

    public enum XPlugin implements ErrorCode {
        UNKNOWN_ERROR(10009000, "unknown error"),
        EMPTY_URL_LIST(10009001, "empty plugin url list"),
        NETWORK_EXCEPTION(10009002, "received network exception"),
        BAD_RESPONSE_STATUS(10009003, "bad response status"),
        BAD_VERSION_CODE(10009009, "bad version code"),
        BAD_MAGIC(10009011, "bad magic"),
        BAD_FILE_LEN(10009012, "bad file len"),
        OUT_OF_MEMORY(10009021, "out of memory"),
        PACKAGE_DECODE_FAIL(10009022, "package decode fail"),
        FILE_WRITE_FAIL(10009023, "file write fail"),
        PLUGIN_NOT_FOUND(10009031, "plugin not found"),
        FILE_NOT_FOUND(10009032, "file not found"),
        BAD_CHECKSUM(10009033, "bad checksum"),
        EVAL_ERROR(10009034, "eval error");

        public final int code;
        public final String desc;

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getMonitorStatus() {
            return -1;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public int getLoadErrorCode() {
            return this.code;
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getCode() {
            return String.valueOf(this.code);
        }

        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
        public String getLoadFailedTypeName() {
            return BdpLoadFailedType.PluginFailed.INSTANCE.name;
        }

        public static XPlugin fromCode(int i) {
            XPlugin[] xPluginArrValues = values();
            int length = xPluginArrValues.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = (i2 + length) >> 1;
                XPlugin xPlugin = xPluginArrValues[i3];
                int i4 = xPlugin.code;
                if (i4 == i) {
                    return xPlugin;
                }
                if (i4 < i) {
                    i2 = i3 + 1;
                } else {
                    length = i3;
                }
            }
            return UNKNOWN_ERROR;
        }

        XPlugin(int i, String str) {
            this.code = i;
            this.desc = str;
        }
    }
}
