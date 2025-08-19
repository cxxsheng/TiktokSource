package com.tt.miniapp.debug;

import O.O;
import X.C479330IkC;
import X.C479340IkD;
import X.C479350IkE;
import X.C479980IlF;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsAboutRequester;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.Event;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS11S1310000_11;
import kotlin.jvm.internal.ALambdaS19S2300000_11;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DebugSettingHelper {
    public static final DebugSettingHelper INSTANCE = new DebugSettingHelper();

    public enum ErrorReason {
        NONE,
        ERROR,
        APPID_ERROR
    }

    public interface RequestMultiLatestVersionCallback {
        void onFailed();

        void onSuccess(List<C479980IlF> list);
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorReason.values().length];
            try {
                iArr[ErrorReason.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.DebugSettingHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ErrorReason.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.deb.DebugSettingHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ErrorReason.APPID_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.deb.DebugSettingHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* loaded from: classes40.dex */
    public static final class MultiLatestVersionData {
        public final String appTag;
        public final String appVersion;

        public final MultiLatestVersionData copy(String str, String str2) {
            return new MultiLatestVersionData(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiLatestVersionData)) {
                return false;
            }
            MultiLatestVersionData multiLatestVersionData = (MultiLatestVersionData) obj;
            return Intrinsics.areEqual(this.appVersion, multiLatestVersionData.appVersion) && Intrinsics.areEqual(this.appTag, multiLatestVersionData.appTag);
        }

        public int hashCode() {
            String str = this.appVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.appTag;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLatestVersionData(appVersion=");
            sb.append(this.appVersion);
            sb.append(", appTag=");
            sb.append(this.appTag);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAppTag() {
            return this.appTag;
        }

        public final String getAppVersion() {
            return this.appVersion;
        }

        public MultiLatestVersionData(String str, String str2) {
            this.appVersion = str;
            this.appTag = str2;
        }
    }

    public final boolean isValidSpecificVersionSchema(SchemaInfo schemaInfo) {
        if (schemaInfo.getInspect() == null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final SharedPreferences geDebugConsoleSp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences processSafeSp = BdpAppKVUtil.getInstance().getProcessSafeSp(context, "debugConsoleStatus");
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInstance().getProcess…fig.DEBUG_CONSOLE_STATUS)");
        return processSafeSp;
    }

    @JvmStatic
    public static final SharedPreferences getSpecificVersionSp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").userId;
        BdpAppKVUtil bdpAppKVUtil = BdpAppKVUtil.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_SpecificVersionInfo");
        SharedPreferences processSafeSp = bdpAppKVUtil.getProcessSafeSp(context, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInstance().getProcess…C_VERSION_INFO_SP_SUFFIX)");
        return processSafeSp;
    }

    public final long getSchemaExpireTime(SchemaInfo schemaInfo) {
        try {
            if (schemaInfo.getToken() != null) {
                JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(schemaInfo.getToken());
                new StringBuilder();
                return Long.parseLong(O.C(jSONObjectSafeToJsonObj.optString("expire_time"), "000"));
            }
            return Long.MAX_VALUE;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.DebugSettingHelper", "getSchemaExpireTime", "java/lang/NumberFormatException", ProfileManager.VERSION);
            BdpLogger.e("DebugSettingHelper", e);
            return Long.MAX_VALUE;
        }
    }

    @JvmStatic
    public static final void scanChangeVersion(Activity activity, String str) {
        scanChangeVersion(activity, str, null, null);
    }

    public final boolean isAppIdSame(String str, SchemaInfo schemaInfo) {
        return StringsKt__StringsJVMKt.equals(str, schemaInfo.getAppId(), true);
    }

    public final String parseSchemaFromQRCode(Context context, String str) {
        Object objCreateFailure;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            BdpNetRequest.Builder builder = new BdpNetRequest.Builder(str, BdpFromSource.cp);
            builder.requestLibType(BdpRequestType.OK);
            String str2 = BdpNetworkManager.Companion.with(context).newCall(builder.build()).execute().getMetric().redirectUrl;
            if (str2 != null) {
                Uri uri = Uri.parse(str2);
                try {
                    if (Integer.parseInt(uri.getQueryParameter("tech_type")) == 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sslocal://microgame?");
                        sb.append(uri.getEncodedQuery());
                        objCreateFailure = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sslocal://microapp?");
                        sb2.append(uri.getEncodedQuery());
                        objCreateFailure = StringBuilderCache.release(sb2);
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.deb.DebugSettingHelper", "parseSchemaFromQRCode", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                String str3 = "sslocal://microapp?" + uri.getEncodedQuery();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = str3;
                }
                return (String) objCreateFailure;
            }
            return "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://microapp", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://microgame", false, 2, null)) {
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final void scanChangeVersion(Activity activity, String str, Runnable runnable) {
        scanChangeVersion(activity, str, runnable, null);
    }

    @JvmStatic
    public static final void reportEasterEggUseInfo(BdpAppContext bdpAppContext, String str, String str2) {
        if (bdpAppContext != null) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS65S2100000_11(bdpAppContext, str, str2, 6));
        }
    }

    @JvmStatic
    public static final void showResult(Context context, int i, ErrorReason result) {
        Drawable drawable;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result != ErrorReason.NONE) {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f08188e);
        } else {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f08188f);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[result.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    string = ResUtils.getString(R.string.__res_0x7f115ae9);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (i == 0) {
                string = ResUtils.getString(R.string.__res_0x7f115ae3);
            } else {
                string = ResUtils.getString(R.string.__res_0x7f115ae8);
            }
        } else if (i == 1) {
            string = ResUtils.getString(R.string.__res_0x7f115aea);
        } else {
            string = ResUtils.getString(R.string.__res_0x7f115ae4);
        }
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showToast(context, string, drawable);
    }

    @JvmStatic
    public static final void requestMultiLatestVersions(Context context, String str, int i, RequestMultiLatestVersionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestMultiLatestVersions(context, str, i, callback, false);
    }

    @JvmStatic
    public static final void reportEasterEggUseInfo(String str, String str2, String str3, String str4) {
        Event.Builder builder = Event.builder("mp_easter_egg_use_info", null, null, null);
        builder.kv("mp_id", str);
        builder.kv("mp_name", str2);
        builder.kv("type", str4);
        builder.kv("easter_scene", str3);
        builder.flush();
    }

    @JvmStatic
    public static final void requestVerifyLatestVersion(Context context, String str, Runnable onSuccess, Runnable onFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        requestVerifyLatestVersion(context, str, onSuccess, onFail, false);
    }

    @JvmStatic
    public static final void scanChangeVersion(final Activity activity, final String str, final Runnable runnable, final Runnable runnable2) {
        if (activity == null) {
            BdpLogger.e("DebugSettingHelper", "activity is null");
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openScanCode(activity, new BdpScanCodeCallback() { // from class: com.tt.miniapp.debug.DebugSettingHelper.scanChangeVersion.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public void isSupport(boolean z) {
                if (!z) {
                    BdpLogger.d("DebugSettingHelper", "scan not support");
                    Runnable runnable3 = runnable2;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public void onFail(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scan fail: ");
                sb.append(str2);
                BdpLogger.d("DebugSettingHelper", StringBuilderCache.release(sb));
                DebugSettingHelper.showResult(activity, 1, ErrorReason.ERROR);
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public void onSuccess(String str2, String str3) {
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS19S2300000_11(activity, str2, str, runnable, runnable2, 1));
                } else {
                    onFail("result is empty");
                    BdpLogger.i("DebugSettingHelper", "scan fail, result is null or blank");
                }
            }
        });
    }

    @JvmStatic
    public static final void requestMultiLatestVersions(Context context, String str, int i, RequestMultiLatestVersionCallback callback, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(str);
        if (i == 2) {
            AbsAboutRequester absAboutRequester = new AbsAboutRequester();
            BdpMultipart.Builder builder = new BdpMultipart.Builder();
            builder.addPart(Constants.APP_ID, str);
            builder.addPart("device_id", deviceId);
            BdpMultipart bdpMultipartBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(bdpMultipartBuild, "Builder()\n              …ce_id\", deviceId).build()");
            absAboutRequester.LIZIZ(new C479340IkD(bdpMultipartBuild)).map(new ALambdaS101S0210000_11(callback, z, context, 7)).start();
            return;
        }
        AbsAboutRequester absAboutRequester2 = new AbsAboutRequester();
        BdpMultipart.Builder builder2 = new BdpMultipart.Builder();
        builder2.addPart(Constants.APP_ID, str);
        builder2.addPart("device_id", deviceId);
        BdpMultipart bdpMultipartBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(bdpMultipartBuild2, "Builder()\n              …ce_id\", deviceId).build()");
        absAboutRequester2.LJ(new C479330IkC(bdpMultipartBuild2)).map(new ALambdaS101S0210000_11(callback, z, context, 8)).start();
    }

    @JvmStatic
    public static final void requestVerifyLatestVersion(Context context, String str, Runnable onSuccess, Runnable onFail, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(str);
        AbsAboutRequester absAboutRequester = new AbsAboutRequester();
        BdpMultipart.Builder builder = new BdpMultipart.Builder();
        builder.addPart(Constants.APP_ID, str);
        builder.addPart("device_id", deviceId);
        BdpMultipart bdpMultipartBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(bdpMultipartBuild, "Builder()\n              …ce_id\", deviceId).build()");
        absAboutRequester.LIZLLL(new C479350IkE(bdpMultipartBuild)).map(new ALambdaS11S1310000_11(context, str, z, onSuccess, onFail, 0)).start();
    }

    @JvmStatic
    public static final boolean saveSpecificVersion(Context context, String str, String str2, int i, Long l, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("schema", str2);
            jSONObject.put("mode", i);
            jSONObject.put("expired", l);
            jSONObject.put("version", str3);
            jSONObject.put("tag", str4);
            getSpecificVersionSp(context).edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.DebugSettingHelper", "saveSpecificVersion", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DebugSettingHelper", e);
            return false;
        }
    }
}
