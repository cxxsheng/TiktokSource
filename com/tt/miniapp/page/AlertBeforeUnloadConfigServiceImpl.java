package com.tt.miniapp.page;

import X.C1802120wt5;
import X.C497400JVv;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.route.NavigationBarButtonClickedType;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.cpapi.builder.OnNavigationBarButtonClickedApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AlertBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.bdp.serviceapi.defaults.ui.model.DialogBeforeUnloadConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.beforeunload.CustomContentDialog;
import com.tt.miniapp.util.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AlertBeforeUnloadConfigServiceImpl extends AlertBeforeUnloadConfigService {
    public final String TAG;
    public final Lazy beforeUnloadConfigSettings$delegate;

    public static final class BeforeUnloadConfig {

        @SerializedName("default_type")
        public final String defaultType;

        @SerializedName("open")
        public final int open;

        @SerializedName("show_interval")
        public final long showInterval;

        @SerializedName("support_type")
        public final List<String> supportType;

        public final BeforeUnloadConfig copy(int i, String str, List<String> list, long j) {
            return new BeforeUnloadConfig(i, str, list, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BeforeUnloadConfig)) {
                return false;
            }
            BeforeUnloadConfig beforeUnloadConfig = (BeforeUnloadConfig) obj;
            return this.open == beforeUnloadConfig.open && Intrinsics.areEqual(this.defaultType, beforeUnloadConfig.defaultType) && Intrinsics.areEqual(this.supportType, beforeUnloadConfig.supportType) && this.showInterval == beforeUnloadConfig.showInterval;
        }

        public int hashCode() {
            int i = this.open * 31;
            String str = this.defaultType;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            List<String> list = this.supportType;
            int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
            long j = this.showInterval;
            return iHashCode2 + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BeforeUnloadConfig(open=");
            sb.append(this.open);
            sb.append(", defaultType=");
            sb.append(this.defaultType);
            sb.append(", supportType=");
            sb.append(this.supportType);
            sb.append(", showInterval=");
            sb.append(this.showInterval);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDefaultType() {
            return this.defaultType;
        }

        public final int getOpen() {
            return this.open;
        }

        public final long getShowInterval() {
            return this.showInterval;
        }

        public final List<String> getSupportType() {
            return this.supportType;
        }

        public BeforeUnloadConfig() {
            this(1, "all", null, 4320L);
        }

        public BeforeUnloadConfig(int i, String str, List<String> list, long j) {
            this.open = i;
            this.defaultType = str;
            this.supportType = list;
            this.showInterval = j;
        }
    }

    public static final class CustomDialogLocalData {

        @SerializedName("last_show_time")
        public final long lastShowTime;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.lastShowTime)};
        }

        public final CustomDialogLocalData copy(long j) {
            return new CustomDialogLocalData(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CustomDialogLocalData) {
                return CheckNpe.checkEqual(((CustomDialogLocalData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AlertBeforeUnloadConfigServiceImpl$CustomDialogLocalData:%s", getObjects());
        }

        public final long getLastShowTime() {
            return this.lastShowTime;
        }

        public CustomDialogLocalData(long j) {
            this.lastShowTime = j;
        }
    }

    private final BeforeUnloadConfig getBeforeUnloadConfigSettings() {
        return (BeforeUnloadConfig) this.beforeUnloadConfigSettings$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService
    public void clearDialogBeforeUnloadConfig() {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setDialogBeforeUnloadConfig(null);
        }
    }

    public final AppbrandSinglePage getCurrentPage() {
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            return topNormalViewWindow.getCurrentPage();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertBeforeUnloadConfigServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "AlertBeforeUnloadConfigServiceImpl";
        this.beforeUnloadConfigSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(568));
    }

    private final String getCustomDialogStorageKey(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) {
        String defaultType;
        List<String> supportType = getBeforeUnloadConfigSettings().getSupportType();
        if (supportType != null && supportType.contains(customDialogBeforeUnloadConfig.getType())) {
            defaultType = customDialogBeforeUnloadConfig.getType();
        } else {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(customDialogBeforeUnloadConfig.getType());
            sb.append(" not int support type ");
            BdpLogger.i(str, StringBuilderCache.release(sb));
            defaultType = getBeforeUnloadConfigSettings().getDefaultType();
            if (defaultType == null) {
                defaultType = "all";
            }
        }
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String str2 = AccountHelper.INSTANCE.getUserInfo(appId).secUID;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("before_unload_custom_dialog_");
        sb2.append(appId);
        sb2.append('_');
        sb2.append(str2);
        sb2.append('_');
        sb2.append(defaultType);
        sb2.append("_local_config");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService
    public void setAlertBeforeUnloadConfig(AlertBeforeUnloadConfig alertBeforeUnloadConfig) {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null) {
            if (currentPage.getDialogBeforeUnloadConfig() == null) {
                currentPage.setDialogBeforeUnloadConfig(new DialogBeforeUnloadConfig(null, null));
            }
            DialogBeforeUnloadConfig dialogBeforeUnloadConfig = currentPage.getDialogBeforeUnloadConfig();
            if (dialogBeforeUnloadConfig != null) {
                dialogBeforeUnloadConfig.setAlertConfig(alertBeforeUnloadConfig);
            }
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        InnerEventHelper.mpCantGetCurrentRender(getAppContext(), ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow(), "setAlertBeforeUnloadConfig");
    }

    @Override // com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService
    public void tryAlertWhenClickBack(final Function0<Unit> goBack) throws JSONException {
        DialogBeforeUnloadConfig dialogBeforeUnloadConfig;
        CustomDialogBeforeUnloadConfig customDialogConfig;
        DialogBeforeUnloadConfig dialogBeforeUnloadConfig2;
        AlertBeforeUnloadConfig alertConfig;
        Intrinsics.checkNotNullParameter(goBack, "goBack");
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null && (dialogBeforeUnloadConfig2 = currentPage.getDialogBeforeUnloadConfig()) != null && (alertConfig = dialogBeforeUnloadConfig2.getAlertConfig()) != null && alertConfig.getEnable()) {
            BdpModalConfig bdpModalConfigBuildModalConfig = buildModalConfig(alertConfig.getMessage(), alertConfig.getCancelText(), alertConfig.getConfirmText());
            Activity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, bdpModalConfigBuildModalConfig, new BdpShowModalCallback() { // from class: com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl.tryAlertWhenClickBack.1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onConfirmClick() {
                        AlertBeforeUnloadConfigServiceImpl.this.clearDialogBeforeUnloadConfig();
                        goBack.invoke();
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onCancelClick() {
                        JsRuntimeService jsRuntimeService = (JsRuntimeService) AlertBeforeUnloadConfigServiceImpl.this.getAppContext().getService(JsRuntimeService.class);
                        OnNavigationBarButtonClickedApiInvokeParamBuilder onNavigationBarButtonClickedApiInvokeParamBuilderCreate = OnNavigationBarButtonClickedApiInvokeParamBuilder.create();
                        onNavigationBarButtonClickedApiInvokeParamBuilderCreate.action(NavigationBarButtonClickedType.CANCEL.getAction());
                        jsRuntimeService.sendJsonDataToJsCore("onNavigationBarButtonClicked", onNavigationBarButtonClickedApiInvokeParamBuilderCreate.build().toJson().toJson()).start();
                    }
                });
                return;
            } else {
                goBack.invoke();
                return;
            }
        }
        AppbrandSinglePage currentPage2 = getCurrentPage();
        if (currentPage2 != null && (dialogBeforeUnloadConfig = currentPage2.getDialogBeforeUnloadConfig()) != null && (customDialogConfig = dialogBeforeUnloadConfig.getCustomDialogConfig()) != null && customDialogConfig.getEnable()) {
            showCustomDialog(customDialogConfig, currentPage2, goBack);
        } else {
            goBack.invoke();
        }
    }

    private final void realSetCustomDialogConfig(AppbrandSinglePage appbrandSinglePage, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) {
        if (customDialogBeforeUnloadConfig == null) {
            DialogBeforeUnloadConfig dialogBeforeUnloadConfig = appbrandSinglePage.getDialogBeforeUnloadConfig();
            if (dialogBeforeUnloadConfig != null) {
                dialogBeforeUnloadConfig.setCustomDialogConfig(null);
                return;
            }
            return;
        }
        if (appbrandSinglePage.getDialogBeforeUnloadConfig() == null) {
            appbrandSinglePage.setDialogBeforeUnloadConfig(new DialogBeforeUnloadConfig(null, null));
        }
        DialogBeforeUnloadConfig dialogBeforeUnloadConfig2 = appbrandSinglePage.getDialogBeforeUnloadConfig();
        if (dialogBeforeUnloadConfig2 != null) {
            dialogBeforeUnloadConfig2.setCustomDialogConfig(customDialogBeforeUnloadConfig);
        }
    }

    private final void mobPopupShowEvent(AppbrandSinglePage appbrandSinglePage, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) throws JSONException {
        Event.Builder builder = Event.builder("mp_exit_popup_show", getAppContext(), null, null);
        builder.kv("last_page_path", appbrandSinglePage.getPagePath());
        builder.kv(MiPushMessage.KEY_TITLE, customDialogBeforeUnloadConfig.getTitle());
        builder.kv("pop_type", "recom_six");
        JSONArray jSONArray = new JSONArray();
        for (CustomDialogContentData customDialogContentData : customDialogBeforeUnloadConfig.getContentData()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("item_id", customDialogContentData.getId());
                jSONObject.put("icon", customDialogContentData.getIcon());
                jSONObject.put("desc", customDialogContentData.getDesc());
                jSONArray.put(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.ale", "mpopse", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, "putOpt error", e);
            }
        }
        builder.kv("open_log", jSONArray);
        builder.flush();
    }

    @Override // com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService
    public void setCustomDialogConfig(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, Function2<? super Integer, ? super String, Unit> function2) {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage == null) {
            if (function2 != null) {
                function2.invoke(1, "getCurrentPage is null");
                return;
            }
            return;
        }
        if (customDialogBeforeUnloadConfig == null) {
            realSetCustomDialogConfig(currentPage, null);
            if (function2 != null) {
                function2.invoke(0, "");
                return;
            }
            return;
        }
        if (getBeforeUnloadConfigSettings().getOpen() != 1) {
            if (function2 != null) {
                function2.invoke(5, "capability not enable");
            }
            BdpLogger.i(this.TAG, "capability not enable");
            return;
        }
        StorageService storageService = (StorageService) getAppContext().getService(StorageService.class);
        String customDialogStorageKey = getCustomDialogStorageKey(customDialogBeforeUnloadConfig);
        C1802120wt5 storage = storageService.getStorage(StorageService.StorageType.InnerUser, customDialogStorageKey);
        if (!storage.LIZ) {
            realSetCustomDialogConfig(currentPage, customDialogBeforeUnloadConfig);
            if (function2 != null) {
                function2.invoke(0, "");
                return;
            }
            return;
        }
        try {
            if (System.currentTimeMillis() - ((CustomDialogLocalData) GsonUtil.INSTANCE.fromJson(storage.LIZLLL, CustomDialogLocalData.class)).getLastShowTime() >= 60000 * getBeforeUnloadConfigSettings().getShowInterval()) {
                realSetCustomDialogConfig(currentPage, customDialogBeforeUnloadConfig);
                if (function2 != null) {
                    function2.invoke(0, "");
                    return;
                }
                return;
            }
            BdpLogger.i(this.TAG, "block by frequency");
            if (function2 != null) {
                function2.invoke(6, "block by frequency");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.ale", "secusdicon", "java/lang/Exception", ProfileManager.VERSION);
            storageService.removeStorage(StorageService.StorageType.InnerUser, customDialogStorageKey);
            realSetCustomDialogConfig(currentPage, customDialogBeforeUnloadConfig);
            if (function2 != null) {
                function2.invoke(0, "");
            }
        }
    }

    private final BdpModalConfig buildModalConfig(String str, String str2, String str3) {
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        if (TextUtils.isEmpty(str)) {
            str = "确认返回上一级吗";
        }
        builder.setContent(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "取消";
        }
        builder.setCancelText(str2);
        if (TextUtils.isEmpty(str3)) {
            str3 = "确认";
        }
        builder.setConfirmText(str3);
        builder.showCancel(true);
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(bdpModalConfigBuild, "Builder()\n            .s…rue)\n            .build()");
        return bdpModalConfigBuild;
    }

    public final void sendCustomDialogEvent(int i, String str, JSONObject jSONObject) {
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomDialogEvent type:");
        sb.append(i);
        sb.append(", pageId:");
        sb.append(str);
        sb.append(", item:");
        sb.append(jSONObject);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        C497400JVv c497400JVv = new C497400JVv();
        c497400JVv.LIZ.put("type", Integer.valueOf(i));
        c497400JVv.LIZ.put("pageId", str);
        c497400JVv.LIZ.put("item", jSONObject);
        jsRuntimeService.sendJsonDataToJsCore("onCustomDialogEvent", new BdpCpApiInvokeParam(c497400JVv.LIZ).toJson().toJson()).start();
    }

    private final void showCustomDialog(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, AppbrandSinglePage appbrandSinglePage, Function0<Unit> function0) throws JSONException {
        String routeId;
        BaseRenderView renderView = appbrandSinglePage.getRenderView();
        if (renderView == null || (routeId = renderView.getRouteId()) == null) {
            routeId = "";
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        CustomContentDialog customContentDialog = new CustomContentDialog(currentActivity, customDialogBeforeUnloadConfig);
        customContentDialog.setOnCancelClickListener(new ALambdaS109S1300000_11(this, routeId, appbrandSinglePage, customDialogBeforeUnloadConfig, 14));
        customContentDialog.setOnConfirmClickListener(new ALambdaS48S1400000_11(this, (AlertBeforeUnloadConfigServiceImpl) routeId, (String) function0, (Function0<Unit>) appbrandSinglePage, (AppbrandSinglePage) customDialogBeforeUnloadConfig, (CustomDialogBeforeUnloadConfig) 7));
        customContentDialog.setOnChangeClickListener(new ALambdaS81S1300000_11(this, routeId, appbrandSinglePage, customDialogBeforeUnloadConfig, 4));
        customContentDialog.setOnItemClickListener(new ALambdaS109S1300000_11(this, routeId, appbrandSinglePage, customDialogBeforeUnloadConfig, 15));
        customContentDialog.showDialog();
        try {
            String json = GsonUtil.INSTANCE.toJson(new CustomDialogLocalData(System.currentTimeMillis()));
            if (json != null) {
                ((StorageService) getAppContext().getService(StorageService.class)).setStorage(StorageService.StorageType.InnerUser, getCustomDialogStorageKey(customDialogBeforeUnloadConfig), json, "String");
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showCustomDialog success, setStorage ");
                sb.append(json);
                BdpLogger.i(str, StringBuilderCache.release(sb));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.ale", "scusdi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, "setStorage error", e);
        }
        sendCustomDialogEvent(1, routeId, null);
        mobPopupShowEvent(appbrandSinglePage, customDialogBeforeUnloadConfig);
    }

    @Override // com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService
    public void updateCustomDialogData(final String str, final boolean z, final List<CustomDialogContentData> contentData, final Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        BdpPool.postMain(new Function0<Unit>() { // from class: com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl.updateCustomDialogData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r7 = this;
                    java.lang.String r0 = r2
                    r4 = 1
                    r6 = 0
                    if (r0 == 0) goto L6c
                    com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl r0 = r3
                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r0.getAppContext()
                    java.lang.Class<com.tt.miniapp.page.MiniAppViewService> r0 = com.tt.miniapp.page.MiniAppViewService.class
                    com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                    com.tt.miniapp.page.MiniAppViewService r0 = (com.tt.miniapp.page.MiniAppViewService) r0
                    com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r0.getViewWindowRoot()
                    java.util.List r0 = r0.getAllStacksViewList()
                    java.lang.String r5 = r2
                    java.util.Iterator r3 = r0.iterator()
                    r2 = r6
                L23:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L4c
                    java.lang.Object r1 = r3.next()
                    com.tt.miniapp.page.AppbrandViewWindowBase r1 = (com.tt.miniapp.page.AppbrandViewWindowBase) r1
                    com.tt.miniapp.page.AppbrandSinglePage r0 = r1.getCurrentPage()
                    if (r0 == 0) goto L4a
                    com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r0 = r0.getRenderView()
                    if (r0 == 0) goto L4a
                    java.lang.String r0 = r0.getRouteId()
                L3f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                    if (r0 == 0) goto L23
                    com.tt.miniapp.page.AppbrandSinglePage r2 = r1.getCurrentPage()
                    goto L23
                L4a:
                    r0 = r6
                    goto L3f
                L4c:
                    if (r2 != 0) goto L84
                    com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl r0 = r3
                    java.lang.String r3 = r0.TAG
                    java.lang.Object[] r2 = new java.lang.Object[r4]
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "cant find page by pageId="
                    r1.append(r0)
                    java.lang.String r0 = r2
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 0
                    r2[r0] = r1
                    com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r2)
                L6c:
                    com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl r0 = r3
                    com.tt.miniapp.page.AppbrandSinglePage r2 = r0.getCurrentPage()
                    if (r2 != 0) goto L84
                    kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> r2 = r4
                    if (r2 == 0) goto L81
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                    java.lang.String r0 = "getCurrentPage is null"
                    r2.invoke(r1, r0)
                L81:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L84:
                    com.bytedance.bdp.serviceapi.defaults.ui.model.DialogBeforeUnloadConfig r0 = r2.getDialogBeforeUnloadConfig()
                    if (r0 == 0) goto L9b
                    com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig r1 = r0.getCustomDialogConfig()
                    if (r1 == 0) goto L9b
                    boolean r0 = r5
                    r1.setHasMore(r0)
                    java.util.List<com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData> r0 = r6
                    r1.setContentData(r0)
                    goto L81
                L9b:
                    kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> r2 = r4
                    if (r2 == 0) goto L81
                    r0 = 2
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "customDialogConfig is null"
                    r2.invoke(r1, r0)
                    goto L81
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl.C2436341.invoke():java.lang.Object");
            }
        });
    }

    public final void mobPopClickEvent(AppbrandSinglePage appbrandSinglePage, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, String str, Function1<? super Event.Builder, Unit> function1) {
        Event.Builder builder = Event.builder("mp_exit_popup_click", getAppContext(), null, null);
        builder.kv("last_page_path", appbrandSinglePage.getPagePath());
        builder.kv(MiPushMessage.KEY_TITLE, customDialogBeforeUnloadConfig.getTitle());
        builder.kv("pop_type", "recom_six");
        builder.kv("click_type", str);
        JSONArray jSONArray = new JSONArray();
        for (CustomDialogContentData customDialogContentData : customDialogBeforeUnloadConfig.getContentData()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("item_id", customDialogContentData.getId());
                jSONObject.put("icon", customDialogContentData.getIcon());
                jSONObject.put("desc", customDialogContentData.getDesc());
                jSONArray.put(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.ale", "mpop1cle", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, "putOpt error", e);
            }
        }
        builder.kv("open_log", jSONArray);
        if (function1 != null) {
            function1.invoke(builder);
        }
        builder.flush();
    }
}
