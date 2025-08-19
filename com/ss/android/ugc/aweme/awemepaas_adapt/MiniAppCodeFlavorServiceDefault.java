package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C488380Iyn;
import X.InterfaceC488460Iyv;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpShelfSettings;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppCodeFlavorServiceDefault implements IMiniAppCodeFlavorService {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("live_room_id");
    public static volatile MiniAppCodeFlavorServiceDefault LIZIZ;

    public static MiniAppCodeFlavorServiceDefault LIZ() {
        if (LIZIZ == null) {
            synchronized (MiniAppCodeFlavorServiceDefault.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniAppCodeFlavorServiceDefault();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppCodeFlavorService
    public final void liveMount(BdpAppContext appContext, C488380Iyn liveMountInfo, InterfaceC488460Iyv callback) throws JSONException {
        String schema;
        String pageUrl;
        String str;
        String strOptString;
        AppbrandSinglePage currentPage;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(liveMountInfo, "liveMountInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        String str2 = liveMountInfo.LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        jSONObject.put("appName", liveMountInfo.LIZ.LIZIZ);
        jSONObject.put("appIcon", liveMountInfo.LIZ.LIZJ);
        JSONObject jSONObject2 = new JSONObject();
        boolean zOptBoolean = false;
        try {
            jSONObject2.put("name", liveMountInfo.LIZ.LIZIZ);
            jSONObject2.put("icon", liveMountInfo.LIZ.LIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.l.liv439", "tsc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveMountInfo", e);
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(liveMountInfo.LIZ.LIZ);
        builder.meta(jSONObject2);
        builder.versionType(SchemaInfo.VersionType.current);
        String hostString = BdpAppInfoUtil.getInstance().getHostString(1008, "sslocal");
        Intrinsics.checkNotNullExpressionValue(hostString, "getInstance().getHostStr…HEMA_PROTOCOL, \"sslocal\")");
        builder.protocol(hostString);
        if (!TextUtils.isEmpty(liveMountInfo.LIZJ)) {
            String strDecode = Uri.decode(liveMountInfo.LIZJ);
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(path)");
            builder.startPage(strDecode);
        }
        if (!TextUtils.isEmpty(liveMountInfo.LIZ.LJ)) {
            String str4 = liveMountInfo.LIZ.LJ;
            Intrinsics.checkNotNull(str4);
            builder.token(str4);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            schema = "";
        }
        jSONObject.put("schema", schema);
        jSONObject.put("homePath", liveMountInfo.LIZ.LIZLLL);
        String str5 = liveMountInfo.LIZLLL;
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("snapshotPath", str5);
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null || (pageUrl = currentPage.getPageUrl()) == null) {
            pageUrl = "";
        }
        try {
            Uri uri = Uri.parse(pageUrl);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str6 : queryParameterNames) {
                if (!LIZ.contains(str6)) {
                    BdpShelfSettings bdpShelfSettings = BdpShelfSettings.INSTANCE;
                    String appId = appContext.getAppInfo().getAppId();
                    if (appId == null) {
                        appId = "";
                    }
                    if (!bdpShelfSettings.getIgnoreQueryKeys(appId).contains(str6)) {
                        builderClearQuery.appendQueryParameter(str6, uri.getQueryParameter(str6));
                    }
                }
            }
            String string = builderClearQuery.build().toString();
            Result.m1866constructorimpl(string);
            str = string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awemepaas_adapt.MiniAppCodeFlavorServiceDefault", "str13igq", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            str = objCreateFailure;
        }
        JSONObject jSONObjectOptJSONObject = null;
        if (!Result.m1872isFailureimpl(str) && str != null) {
            pageUrl = str;
        }
        jSONObject.put("currentPage", pageUrl);
        JSONObject jSONObject3 = liveMountInfo.LJ;
        if (jSONObject3 != null) {
            zOptBoolean = jSONObject3.optBoolean("isJumpToOrderPage");
        }
        jSONObject.put("isJumpToOtherPage", zOptBoolean);
        JSONObject jSONObject4 = liveMountInfo.LJ;
        if (jSONObject4 != null) {
            strOptString = jSONObject4.optString("jumpToOrderPageAppId");
        } else {
            strOptString = null;
        }
        jSONObject.put("jumpToOtherPageAppId", strOptString);
        JSONObject jSONObject5 = liveMountInfo.LJ;
        if (jSONObject5 != null) {
            jSONObjectOptJSONObject = jSONObject5.optJSONObject("jumpToOrderPageQuery");
        }
        jSONObject.put("jumpToOtherPageQuery", jSONObjectOptJSONObject);
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        String appId2 = appContext.getAppInfo().getAppId();
        if (appId2 != null) {
            str3 = appId2;
        }
        Bundle bundle = new Bundle();
        bundle.putString("mount_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        miniAppEventBridge.dispatchEventAsync(str3, "on_mount_page", bundle);
        callback.onSuccess();
    }
}
