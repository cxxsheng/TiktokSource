package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin;

import android.os.Bundle;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveAnchorSharePlugin {
    public static String LIZIZ;
    public final BdpAppContext LIZ;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final void LIZJ() {
        String pagePath;
        AppbrandSinglePage currentPage;
        AppbrandSinglePage currentPage2;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        String pageQuery = null;
        if (topNormalViewWindow != null && (currentPage2 = topNormalViewWindow.getCurrentPage()) != null) {
            pagePath = currentPage2.getPagePath();
        } else {
            pagePath = null;
        }
        AppbrandViewWindowBase topNormalViewWindow2 = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow2 != null && (currentPage = topNormalViewWindow2.getCurrentPage()) != null) {
            pageQuery = currentPage.getPageQuery();
        }
        if (Intrinsics.areEqual(LIZIZ, pagePath)) {
            return;
        }
        LIZIZ = pagePath;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (pagePath == null) {
            pagePath = "";
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pagePath);
        if (pageQuery == null) {
            pageQuery = "";
        }
        linkedHashMap.put("query", pageQuery);
        BdpPool.executeQuickly(new ALambdaS536S0200000_11(this, (LiveAnchorSharePlugin) linkedHashMap, (Map<String, String>) 104));
    }

    public LiveAnchorSharePlugin(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    public final void LIZIZ(ShareInfoModel shareInfoModel) {
        String pagePath;
        String pageQuery;
        String startPagePath;
        String startPageQueryEncodedString;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        AppbrandSinglePage currentPage;
        AppbrandSinglePage currentPage2;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        String str = null;
        if (topNormalViewWindow != null && (currentPage2 = topNormalViewWindow.getCurrentPage()) != null) {
            pagePath = currentPage2.getPagePath();
        } else {
            pagePath = null;
        }
        AppbrandViewWindowBase topNormalViewWindow2 = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow2 != null && (currentPage = topNormalViewWindow2.getCurrentPage()) != null) {
            pageQuery = currentPage.getPageQuery();
        } else {
            pageQuery = null;
        }
        SchemaInfo.Companion companion = SchemaInfo.Companion;
        if (shareInfoModel != null && (shareAppInfo = shareInfoModel.shareAppInfo) != null) {
            str = shareAppInfo.schema;
        }
        SchemaInfo schemaInfo = companion.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (pagePath == null) {
            pagePath = "";
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pagePath);
        if (pageQuery == null) {
            pageQuery = "";
        }
        linkedHashMap.put("query", pageQuery);
        if (schemaInfo == null || (startPagePath = schemaInfo.getStartPagePath()) == null) {
            startPagePath = "";
        }
        linkedHashMap.put("out_path", startPagePath);
        if (schemaInfo != null && (startPageQueryEncodedString = schemaInfo.getStartPageQueryEncodedString()) != null) {
            str2 = startPageQueryEncodedString;
        }
        linkedHashMap.put("out_query", str2);
        BdpPool.executeQuickly(new ALambdaS536S0200000_11(this, (LiveAnchorSharePlugin) linkedHashMap, (Map<String, String>) 103));
    }

    public final void LIZ(ShareInfoModel shareInfoModel, String currentPage) throws JSONException {
        String str;
        String startPage;
        String str2;
        String str3;
        String str4;
        String str5;
        String schema;
        String entryPath;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo2;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo3;
        String string;
        JSONObject bdpLog;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo4;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo5;
        String str6 = "";
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        SchemaInfo.Companion companion = SchemaInfo.Companion;
        String str7 = null;
        if (shareInfoModel != null && (shareAppInfo5 = shareInfoModel.shareAppInfo) != null) {
            str = shareAppInfo5.schema;
        } else {
            str = null;
        }
        SchemaInfo schemaInfo = companion.parse(str);
        if (schemaInfo != null) {
            startPage = schemaInfo.getStartPage();
        } else {
            startPage = null;
        }
        if (shareInfoModel != null && (shareAppInfo4 = shareInfoModel.shareAppInfo) != null) {
            str7 = shareAppInfo4.schema;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str7);
        try {
            SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (string = JSONObjectProtectorUtils.getString(bdpLog, "enter_position")) == null) {
                string = "";
            }
            builder.bdpLogField("enter_position", string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.an.plu.liv677", "moupag", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mountPage, add enter_position error. ");
            sb.append(Log.getStackTraceString(th));
            BdpLogger.w("LiveSharePlugin", StringBuilderCache.release(sb));
        }
        if (startPage == null || StringsKt__StringsKt.isBlank(startPage)) {
            builder.startPage(currentPage);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        JSONObject jSONObject = new JSONObject();
        if (shareInfoModel == null || (str2 = shareInfoModel.title) == null) {
            str2 = "";
        }
        jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        jSONObject.put("item_type", "micro_app");
        if (shareInfoModel == null || (shareAppInfo3 = shareInfoModel.shareAppInfo) == null || (str3 = shareAppInfo3.appId) == null) {
            str3 = "";
        }
        jSONObject.put("item_id", str3);
        if (shareInfoModel == null || (shareAppInfo2 = shareInfoModel.shareAppInfo) == null || (str4 = shareAppInfo2.appName) == null) {
            str4 = "";
        }
        jSONObject.put("appName", str4);
        if (shareInfoModel == null || (shareAppInfo = shareInfoModel.shareAppInfo) == null || (str5 = shareAppInfo.appIcon) == null) {
            str5 = "";
        }
        jSONObject.put("appIcon", str5);
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            schema = "";
        }
        jSONObject.put("schema", schema);
        AppConfig appConfigCache = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null && (entryPath = appConfigCache.getEntryPath()) != null) {
            str6 = entryPath;
        }
        jSONObject.put("homePath", str6);
        jSONObject.put("currentPage", currentPage);
        Bundle bundle = new Bundle();
        bundle.putString("mount_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpPool.executeQuickly(new ALambdaS285S0300000_11(jSONObject, bundle, this, 41));
    }
}
