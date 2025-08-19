package com.tt.miniapp.debug.autotest;

import X.C483960Irf;
import X.InterfaceC473120IaB;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.AuthorBox;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorage;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoteDebugAutoTest {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Looper looper;
    public volatile JSONObject mCommands;
    public volatile JSONArray mCommendResultList;
    public final Handler mHandler;
    public boolean mNeedBatchResult;
    public volatile int mNeedReplayCommandCount;
    public volatile int mReplayCommandCount;
    public final long mStartTime;
    public volatile Status mStatus;

    public static final class Companion {
    }

    public enum Status {
        NOT_INIT,
        REPLAYING,
        SUCCESS,
        FAIL,
        CANCEL,
        RESTART
    }

    /* loaded from: classes49.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CleanCacheCommandType.values().length];
            try {
                iArr[CleanCacheCommandType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.aut1.RemoteDebugAutoTest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CleanCacheCommandType.STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.deb.aut1.RemoteDebugAutoTest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CleanCacheCommandType.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.deb.aut1.RemoteDebugAutoTest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CleanCacheCommandType.AUTH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.deb.aut1.RemoteDebugAutoTest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CleanCacheCommandType.COOKIE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.deb.aut1.RemoteDebugAutoTest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* loaded from: classes49.dex */
    public enum CleanCacheCommandType {
        NONE("none"),
        ALL("all"),
        STORAGE("storage"),
        FILE("file"),
        AUTH(AuthorBox.TYPE),
        LOGIN("login"),
        WEBVIEW("webview"),
        COOKIE("cookie");

        public static final Companion Companion = new Companion();
        public final String value;

        @JvmStatic
        public static final CleanCacheCommandType from(String str) {
            return Companion.from(str);
        }

        public final String getValue() {
            return this.value;
        }

        public static final class Companion {
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @JvmStatic
            public final CleanCacheCommandType from(String command) {
                Intrinsics.checkNotNullParameter(command, "command");
                switch (command.hashCode()) {
                    case -1884274053:
                        if (command.equals("storage")) {
                            return CleanCacheCommandType.STORAGE;
                        }
                        break;
                    case -1354757532:
                        if (command.equals("cookie")) {
                            return CleanCacheCommandType.COOKIE;
                        }
                        break;
                    case 96673:
                        if (command.equals("all")) {
                            return CleanCacheCommandType.ALL;
                        }
                        break;
                    case 3005864:
                        if (command.equals(AuthorBox.TYPE)) {
                            return CleanCacheCommandType.AUTH;
                        }
                        break;
                    case 3143036:
                        if (command.equals("file")) {
                            return CleanCacheCommandType.FILE;
                        }
                        break;
                    case 3387192:
                        if (command.equals("none")) {
                            return CleanCacheCommandType.NONE;
                        }
                        break;
                    case 103149417:
                        if (command.equals("login")) {
                            return CleanCacheCommandType.LOGIN;
                        }
                        break;
                    case 1224424441:
                        if (command.equals("webview")) {
                            return CleanCacheCommandType.WEBVIEW;
                        }
                        break;
                }
                return CleanCacheCommandType.NONE;
            }
        }

        CleanCacheCommandType(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes49.dex */
    public enum NativeCommandType {
        GO_HOME("goHome"),
        SWITCH_TAB("switchTab"),
        NAVIGATE_LEFT("navigateLeft"),
        CONFIRM_MODAL("confirmModal"),
        CANCEL_MODAL("cancelModal"),
        AUTHORIZE_ALLOW("authorizeAllow"),
        AUTHORIZE_CANCEL("authorizeCancel"),
        OTHER("other");

        public static final Companion Companion = new Companion();
        public final String value;

        @JvmStatic
        public static final NativeCommandType from(String str) {
            return Companion.from(str);
        }

        public final String getValue() {
            return this.value;
        }

        public static final class Companion {
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @JvmStatic
            public final NativeCommandType from(String command) {
                Intrinsics.checkNotNullParameter(command, "command");
                switch (command.hashCode()) {
                    case -1588406189:
                        if (command.equals("cancelModal")) {
                            return NativeCommandType.CANCEL_MODAL;
                        }
                        break;
                    case -1240445497:
                        if (command.equals("gohome")) {
                            return NativeCommandType.GO_HOME;
                        }
                        break;
                    case -983336680:
                        if (command.equals("navigateLeft")) {
                            return NativeCommandType.NAVIGATE_LEFT;
                        }
                        break;
                    case 64500960:
                        if (command.equals("authorizeAllow")) {
                            return NativeCommandType.AUTHORIZE_ALLOW;
                        }
                        break;
                    case 1651364801:
                        if (command.equals("switchTab")) {
                            return NativeCommandType.SWITCH_TAB;
                        }
                        break;
                    case 2046676931:
                        if (command.equals("authorizeCancel")) {
                            return NativeCommandType.AUTHORIZE_CANCEL;
                        }
                        break;
                    case 2080529357:
                        if (command.equals("confirmModal")) {
                            return NativeCommandType.CONFIRM_MODAL;
                        }
                        break;
                }
                return NativeCommandType.OTHER;
            }
        }

        NativeCommandType(String str) {
            this.value = str;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public final void cancelReplay() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String strOptString = null;
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        JSONObject jSONObject = this.mCommands;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(MetaBox.TYPE)) != null) {
            strOptString = jSONObjectOptJSONObject.optString("caseId");
        }
        if (this.mStatus == Status.REPLAYING && this.mReplayCommandCount == this.mNeedReplayCommandCount) {
            this.mStatus = Status.SUCCESS;
            if (strOptString != null) {
                sendReplayResultToIde(strOptString, true);
                return;
            }
            return;
        }
        this.mStatus = Status.CANCEL;
        if (strOptString == null) {
            return;
        }
        sendReplayResultToIde(strOptString, false);
    }

    public final void sendCommandReplayResultToIde(final JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.sendCommandReplayResultToIde.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (RemoteDebugAutoTest.this.mStatus == Status.REPLAYING) {
                    BdpLogger.i("RemoteDebugAutoTest", "sendCommandReplayResultToIde", result);
                    RemoteDebugAutoTest remoteDebugAutoTest = RemoteDebugAutoTest.this;
                    if (remoteDebugAutoTest.mNeedBatchResult) {
                        remoteDebugAutoTest.mCommendResultList.put(result);
                    } else {
                        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) remoteDebugAutoTest.getAppContext().getService(RemoteDebugManager.class);
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = result;
                        jSONObject.put("method", "app_auto_test_result");
                        jSONObject.put("params", jSONObject2);
                        remoteDebugManager.sendToIde(jSONObject);
                    }
                    RemoteDebugAutoTest.this.mReplayCommandCount++;
                    if (!result.optBoolean("success")) {
                        RemoteDebugAutoTest.this.mStatus = Status.FAIL;
                        RemoteDebugAutoTest remoteDebugAutoTest2 = RemoteDebugAutoTest.this;
                        String strOptString = result.optString("caseId");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "result.optString(\"caseId\")");
                        remoteDebugAutoTest2.sendReplayResultToIde(strOptString, false);
                        return;
                    }
                    if (RemoteDebugAutoTest.this.mReplayCommandCount != RemoteDebugAutoTest.this.mNeedReplayCommandCount) {
                        return;
                    }
                    RemoteDebugAutoTest.this.mStatus = Status.SUCCESS;
                    RemoteDebugAutoTest remoteDebugAutoTest3 = RemoteDebugAutoTest.this;
                    String strOptString2 = result.optString("caseId");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "result.optString(\"caseId\")");
                    remoteDebugAutoTest3.sendReplayResultToIde(strOptString2, true);
                }
            }
        });
    }

    public final void receiveIdeAutoTestData(final JSONObject jSONObject) {
        BdpLogger.i("RemoteDebugAutoTest", "receiveIdeAutoTestData", jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.receiveIdeAutoTestData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final String strOptString;
                long jOptLong;
                String strOptString2;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("env");
                List<String> listOptListString = null;
                if (jSONObjectOptJSONObject != null) {
                    listOptListString = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "cleanCache");
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("env");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.put("cleanCache", CollectionsKt__CollectionsJVMKt.listOf("none"));
                }
                this.cleanLocalCache(listOptListString, jSONObject);
                if (this.mStatus == Status.RESTART) {
                    BdpLogger.i("RemoteDebugAutoTest", "receiveIdeAutoTestData", "restart");
                    return;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(MetaBox.TYPE);
                if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString("caseId")) != null) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("env");
                    long jCoerceAtMost = 0;
                    if (jSONObjectOptJSONObject4 != null) {
                        jOptLong = jSONObjectOptJSONObject4.optLong("maxWaitFor");
                    } else {
                        jOptLong = 0;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("commands");
                    if (jSONArrayOptJSONArray == null) {
                        return;
                    }
                    this.mStatus = Status.REPLAYING;
                    this.mCommands = jSONObject;
                    this.mNeedReplayCommandCount = jSONArrayOptJSONArray.length();
                    this.mReplayCommandCount = 0;
                    this.mCommendResultList = new JSONArray();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        final JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject5 != null && (strOptString2 = jSONObjectOptJSONObject5.optString("layer")) != null) {
                            jCoerceAtMost += RangesKt___RangesKt.coerceAtMost(jSONObjectOptJSONObject5.optLong("waitFor"), jOptLong);
                            BdpLogger.i("RemoteDebugAutoTest", "receiveIdeAutoTestData", jSONObjectOptJSONObject5);
                            if (Intrinsics.areEqual(strOptString2, "native")) {
                                this.processIdeAutoTestData(strOptString, jCoerceAtMost, jSONObjectOptJSONObject5);
                            } else if (Intrinsics.areEqual(strOptString2, "pageframe")) {
                                final RemoteDebugAutoTest remoteDebugAutoTest = this;
                                remoteDebugAutoTest.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.receiveIdeAutoTestData.1.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        if (remoteDebugAutoTest.mStatus != Status.FAIL && remoteDebugAutoTest.mStatus != Status.CANCEL) {
                                            jSONObjectOptJSONObject5.put("caseId", strOptString);
                                            ((JsRuntimeService) remoteDebugAutoTest.getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onExecuteRecordCommand", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject5));
                                        }
                                    }
                                }, jCoerceAtMost);
                            } else {
                                this.mReplayCommandCount++;
                            }
                        }
                    }
                }
            }
        });
    }

    private final boolean schemaChange(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("env");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("entry")) != null) {
            SchemaInfo schemeInfo = this.appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null) {
                String schema = schemeInfo.toSchema();
                IAppInfo appInfo = this.appContext.getAppInfo();
                SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
                String strOptString = jSONObjectOptJSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                Intrinsics.checkNotNullExpressionValue(strOptString, "entry.optString(\"path\")");
                Map<String, String> queryMap = AutoTestHelper.getQueryMap(jSONObjectOptJSONObject.optString("query"));
                Intrinsics.checkNotNullExpressionValue(queryMap, "getQueryMap(entry.optString(\"query\"))");
                builder.startPageAndQuery(strOptString, queryMap);
                String strOptString2 = jSONObjectOptJSONObject.optString(Scene.SCENE_SERVICE);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "entry.optString(\"scene\")");
                builder.scene(strOptString2);
                appInfo.setSchemeInfo(builder.build());
                return true;
            }
            return true;
        }
        return false;
    }

    public final void sendReplayResultToIde(String str, boolean z) throws JSONException {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        long jOptLong;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        BdpLogger.i("RemoteDebugAutoTest", "sendReplayResultToIde", str, Boolean.valueOf(z));
        if (this.mNeedBatchResult) {
            RemoteDebugManager remoteDebugManager = (RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class);
            if (remoteDebugManager instanceof MiniAppRemoteDebugManager) {
                MiniAppRemoteDebugManager miniAppRemoteDebugManager = (MiniAppRemoteDebugManager) remoteDebugManager;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("caseId", str);
                JSONObject jSONObject3 = this.mCommands;
                String strOptString2 = null;
                if (jSONObject3 != null && (jSONObjectOptJSONObject = jSONObject3.optJSONObject(MetaBox.TYPE)) != null) {
                    strOptString = jSONObjectOptJSONObject.optString("caseName");
                } else {
                    strOptString = null;
                }
                jSONObject2.put("caseName", strOptString);
                JSONObject jSONObject4 = this.mCommands;
                if (jSONObject4 != null) {
                    jSONArrayOptJSONArray = jSONObject4.optJSONArray("commands");
                } else {
                    jSONArrayOptJSONArray = null;
                }
                jSONObject2.put("commands", jSONArrayOptJSONArray);
                jSONObject2.put("success", z);
                jSONObject2.put("detail", this.mCommendResultList);
                JSONObject jSONObject5 = this.mCommands;
                if (jSONObject5 != null) {
                    jOptLong = jSONObject5.optLong("startTime");
                } else {
                    jOptLong = this.mStartTime;
                }
                JSONObject jSONObject6 = this.mCommands;
                if (jSONObject6 != null && jSONObject6.optBoolean("hasMore") && (jSONObject = this.mCommands) != null) {
                    strOptString2 = jSONObject.optString("nextMpCaseId");
                }
                miniAppRemoteDebugManager.uploadResultToTestServer(jSONObject2, jOptLong, strOptString2);
                return;
            }
            return;
        }
        RemoteDebugManager remoteDebugManager2 = (RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class);
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("method", "app_auto_test_case_result");
        JSONObject jSONObject8 = new JSONObject();
        jSONObject8.put("caseId", str);
        jSONObject8.put("success", z);
        jSONObject7.put("params", jSONObject8);
        remoteDebugManager2.sendToIde(jSONObject7);
    }

    public final void cleanLocalCache(List<String> list, JSONObject jSONObject) throws JSONException {
        String appId;
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$0[CleanCacheCommandType.Companion.from(it.next()).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5 && (appId = this.appContext.getAppInfo().getAppId()) != null) {
                                    IOUtils.clearDir(PathUtil.getAppCookieDir(this.appContext.getApplicationContext(), appId));
                                }
                            } else {
                                String appId2 = this.appContext.getAppInfo().getAppId();
                                if (appId2 != null) {
                                    KVUtil.getSharedPreferences(this.appContext.getApplicationContext(), MiniAppAuthStorage.Companion.getSpName(appId2)).edit().clear().commit();
                                }
                            }
                        } else {
                            String appId3 = this.appContext.getAppInfo().getAppId();
                            if (appId3 != null) {
                                IOUtils.clearDir(PathUtil.getAppUserDir(this.appContext.getApplicationContext(), appId3));
                            }
                        }
                    } else {
                        ((StorageService) this.appContext.getService(StorageService.class)).clearStorage(StorageService.StorageType.Developer);
                    }
                } else {
                    ((StorageService) this.appContext.getService(StorageService.class)).clearStorage(StorageService.StorageType.Developer);
                    String appId4 = this.appContext.getAppInfo().getAppId();
                    if (appId4 != null) {
                        IOUtils.clearDir(PathUtil.getAppUserDir(this.appContext.getApplicationContext(), appId4));
                        KVUtil.getSharedPreferences(this.appContext.getApplicationContext(), MiniAppAuthStorage.Companion.getSpName(appId4)).edit().clear().apply();
                        IOUtils.clearDir(PathUtil.getAppCookieDir(this.appContext.getApplicationContext(), appId4));
                    }
                }
            }
        }
        if (schemaChange(jSONObject)) {
            this.mStatus = Status.RESTART;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("env");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put("entry", (Object) null);
            }
            String appId5 = this.appContext.getAppInfo().getAppId();
            if (appId5 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("commands", jSONObject);
                jSONObject2.put("expire_time", System.currentTimeMillis() + 120000);
                KVUtil.getSharedPreferences(this.appContext.getApplicationContext(), "AutoTestCommands").edit().putString(appId5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).apply();
            }
            ((LaunchAppService) this.appContext.getService(LaunchAppService.class)).restartApp(false, "restart after clean cache when in auto-test mode");
        }
    }

    public final void processIdeAutoTestData(final String str, long j, final JSONObject jSONObject) {
        final String strOptString;
        final String strOptString2 = jSONObject.optString(MiPushCommandMessage.KEY_COMMAND);
        if (strOptString2 == null || (strOptString = jSONObject.optString("commandId")) == null) {
            return;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.processIdeAutoTestData.1
            public CallbackRunnable _d_p;

            /* renamed from: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings */
            /* loaded from: classes49.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[NativeCommandType.values().length];
                    try {
                        iArr[NativeCommandType.GO_HOME.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NativeCommandType.SWITCH_TAB.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NativeCommandType.NAVIGATE_LEFT.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NativeCommandType.CONFIRM_MODAL.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NativeCommandType.CANCEL_MODAL.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NativeCommandType.AUTHORIZE_ALLOW.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NativeCommandType.AUTHORIZE_CANCEL.ordinal()] = 7;
                    } catch (NoSuchFieldError e7) {
                        CatcherTrace.reportThrowable(e7, "c.tt.m.deb.aut1.RemoteDebugAutoTest$processIdeAutoTestData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString3;
                String entryPath;
                if (RemoteDebugAutoTest.this.mStatus != Status.FAIL && RemoteDebugAutoTest.this.mStatus != Status.CANCEL) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    boolean z = true;
                    switch (WhenMappings.$EnumSwitchMapping$0[NativeCommandType.Companion.from(strOptString2).ordinal()]) {
                        case 1:
                            AppConfig appConfigCache = ((AbsPkgSource) RemoteDebugAutoTest.this.getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
                            if (appConfigCache != null && (entryPath = appConfigCache.getEntryPath()) != null) {
                                ((RouteService) RemoteDebugAutoTest.this.getAppContext().getService(RouteService.class)).reLaunch(entryPath, new InterfaceC473120IaB() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.processIdeAutoTestData.1.1
                                    @Override // X.InterfaceC473120IaB
                                    public void onSucceed() {
                                        BdpLogger.i("RemoteDebugAutoTest", "goHome success");
                                    }

                                    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                                    @Override // X.InterfaceC473120IaB
                                    public void onFailed(C483960Irf error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        Ref.ObjectRef<String> objectRef2 = objectRef;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("goHome fail， errType = ");
                                        sb.append(error.LIZ);
                                        sb.append("  errMessage = ");
                                        sb.append(error.LIZIZ);
                                        objectRef2.element = StringBuilderCache.release(sb);
                                        BdpLogger.e("RemoteDebugAutoTest", objectRef.element);
                                    }
                                });
                                break;
                            } else {
                                return;
                            }
                            break;
                        case 2:
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject != null && (strOptString3 = jSONObjectOptJSONObject.optString("url")) != null) {
                                ((RouteService) RemoteDebugAutoTest.this.getAppContext().getService(RouteService.class)).switchTab(strOptString3, new InterfaceC473120IaB() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.processIdeAutoTestData.1.2
                                    @Override // X.InterfaceC473120IaB
                                    public void onSucceed() {
                                        BdpLogger.i("RemoteDebugAutoTest", "switchTab success");
                                    }

                                    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                                    @Override // X.InterfaceC473120IaB
                                    public void onFailed(C483960Irf error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        Ref.ObjectRef<String> objectRef2 = objectRef;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("switchTab fail， errType = ");
                                        sb.append(error.LIZ);
                                        sb.append("  errMessage = ");
                                        sb.append(error.LIZIZ);
                                        objectRef2.element = StringBuilderCache.release(sb);
                                        BdpLogger.e("RemoteDebugAutoTest", objectRef.element);
                                    }
                                });
                                break;
                            } else {
                                return;
                            }
                        case 3:
                            ((RouteService) RemoteDebugAutoTest.this.getAppContext().getService(RouteService.class)).navigateBack(1, new InterfaceC473120IaB() { // from class: com.tt.miniapp.debug.autotest.RemoteDebugAutoTest.processIdeAutoTestData.1.3
                                @Override // X.InterfaceC473120IaB
                                public void onSucceed() {
                                    BdpLogger.i("RemoteDebugAutoTest", "navigateLeft success");
                                }

                                /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                                @Override // X.InterfaceC473120IaB
                                public void onFailed(C483960Irf error) {
                                    Intrinsics.checkNotNullParameter(error, "error");
                                    Ref.ObjectRef<String> objectRef2 = objectRef;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("navigateLeft fail， errType = ");
                                    sb.append(error.LIZ);
                                    sb.append("  errMessage = ");
                                    sb.append(error.LIZIZ);
                                    objectRef2.element = StringBuilderCache.release(sb);
                                    BdpLogger.e("RemoteDebugAutoTest", objectRef.element);
                                }
                            });
                            break;
                        case 4:
                            BdpPool.runOnMain(new ALambdaS572S0200000_47(RemoteDebugAutoTest.this, (RemoteDebugAutoTest) objectRef, (Ref.ObjectRef<String>) 45));
                            break;
                        case 5:
                            BdpPool.runOnMain(new ALambdaS572S0200000_47(RemoteDebugAutoTest.this, (RemoteDebugAutoTest) objectRef, (Ref.ObjectRef<String>) 46));
                            break;
                        case 6:
                            BdpPool.runOnMain(new ALambdaS536S0200000_11(RemoteDebugAutoTest.this, (RemoteDebugAutoTest) objectRef, (Ref.ObjectRef<String>) 114));
                            break;
                        case 7:
                            BdpPool.runOnMain(new ALambdaS536S0200000_11(RemoteDebugAutoTest.this, (RemoteDebugAutoTest) objectRef, (Ref.ObjectRef<String>) 115));
                            break;
                        default:
                            return;
                    }
                    RemoteDebugAutoTest remoteDebugAutoTest = RemoteDebugAutoTest.this;
                    JSONObject jSONObject2 = new JSONObject();
                    String str2 = str;
                    String str3 = strOptString;
                    jSONObject2.put("caseId", str2);
                    jSONObject2.put("commandId", str3);
                    if (((CharSequence) objectRef.element).length() != 0) {
                        z = false;
                    }
                    jSONObject2.put("success", z);
                    jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, objectRef.element);
                    remoteDebugAutoTest.sendCommandReplayResultToIde(jSONObject2);
                }
            }
        }, j);
    }

    public RemoteDebugAutoTest(BdpAppContext appContext, Looper looper, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = appContext;
        this.looper = looper;
        this.mNeedBatchResult = z;
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "RemoteDebugAutoTest_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mStartTime = System.currentTimeMillis();
        this.mStatus = Status.NOT_INIT;
        this.mCommendResultList = new JSONArray();
    }
}
