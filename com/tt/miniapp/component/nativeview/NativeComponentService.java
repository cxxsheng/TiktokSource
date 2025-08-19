package com.tt.miniapp.component.nativeview;

import X.C0JQ4;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.NativeComponentFactory;
import com.tt.miniapp.debug.console.ConsoleLayout;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import com.tt.miniapphost.EventHelper;
import com.tt.option.ext.WebEventCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NativeComponentService extends ContextService<MiniAppContext> {
    public static final Companion Companion = new Companion();
    public static final Regex EMBED_ID_REGEX = new Regex(".+-.+-.+$");
    public static final Regex INT_ID_REGEX = new Regex("^\\d+$");
    public final ArrayList<ComponentCreateListener> componentCreateListeners;
    public final HashMap<String, Boolean> componentExperimentTypes;
    public final HashMap<String, NativeComponentFactory> componentFactories;
    public final SparseArray<BaseAppComponent> components;
    public final SparseArray<LinkedHashSet<Integer>> componentsOfWebView;
    public final SparseArray<LinkedHashSet<String>> componentsOfWebViewV1;
    public final HashSet<Integer> componentsRemovedByPage;
    public final HashSet<String> componentsRemovedByPageV1;
    public final HashMap<String, BaseAppComponent> componentsV1;
    public final HashMap<String, Integer> embedId2ViewIdMap;
    public boolean isDestroyed;

    public interface ComponentCreateListener {
        void onComponentCreate(BaseAppComponent baseAppComponent);
    }

    public enum ComponentServiceError {
        COMPONENT_NOT_FOUND,
        COMPONENT_HAS_DESTROY
    }

    public enum RenderType {
        SURFACE,
        DIGGING,
        COVER
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.component.nativeview.NativeComponentService.createComponentV1()");
    }

    public enum NativeComponent {
        INPUT("input"),
        TEXTAREA("textarea"),
        VIDEO(UGCMonitor.TYPE_VIDEO),
        LIVE_PLAYER("livePlayer"),
        LIVE_PREVIEW("livePreview"),
        MAP("map"),
        CANVAS("canvas"),
        CAMERA("camera"),
        AD("ad"),
        DRAW_AD("draw-ad"),
        FLOW_AD("flow-ad"),
        WEB("webHtml"),
        FOLLOW_AWEME_USER("followAwemeUser"),
        AWEME_LIVE_BOOK("aweme-live-book"),
        RTC_ROOM("rtcRoom"),
        LYNX_VIEW("lynxView"),
        READER("reader"),
        KERNEL_SWITCHER("kernelSwitcher");

        public final String componentName;

        public final String getComponentName() {
            return this.componentName;
        }

        NativeComponent(String str) {
            this.componentName = str;
        }
    }

    private final Context getContext() {
        FragmentActivity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            Application applicationContext = getAppContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
            return applicationContext;
        }
        return currentActivity;
    }

    public final boolean isDrawAdPlaying() {
        int size = this.components.size();
        for (int i = 0; i < size; i++) {
            BaseAppComponent baseAppComponentValueAt = this.components.valueAt(i);
            if (baseAppComponentValueAt != null && baseAppComponentValueAt.isDrawAdPlaying()) {
                return true;
            }
        }
        return false;
    }

    public final BaseAppComponent getFocusedInputOrTextAreaComponent() {
        View view;
        int size = this.components.size();
        int i = 0;
        while (true) {
            View view2 = null;
            if (i >= size) {
                return null;
            }
            BaseAppComponent baseAppComponentValueAt = this.components.valueAt(i);
            if (baseAppComponentValueAt != null) {
                view2 = baseAppComponentValueAt.getView();
            }
            if ((view2 instanceof InputComponent) && (view = baseAppComponentValueAt.getView()) != null && view.isFocused()) {
                return baseAppComponentValueAt;
            }
            i++;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.isDestroyed = true;
        int size = this.components.size();
        int[] iArr = new int[size];
        int size2 = this.components.size();
        for (int i = 0; i < size2; i++) {
            iArr[i] = this.components.keyAt(i);
        }
        for (int i2 = 0; i2 < size; i2++) {
            destroyComponent(iArr[i2], null);
        }
        this.componentsRemovedByPage.clear();
    }

    public final ArrayList<ConsoleService.ConsoleInfo> getConsoleInfoList() {
        ArrayList<ConsoleService.ConsoleInfo> arrayList = new ArrayList<>();
        int size = this.components.size();
        int[] iArr = new int[size];
        int size2 = this.components.size();
        for (int i = 0; i < size2; i++) {
            iArr[i] = this.components.keyAt(i);
        }
        for (int i2 = 0; i2 < size; i2++) {
            BaseAppComponent component = getComponent(iArr[i2]);
            if (component != null) {
                String consoleMsg = component.getConsoleMsg();
                View view = component.getView();
                if (consoleMsg != null && consoleMsg.length() != 0 && view != null) {
                    arrayList.add(new ConsoleService.ConsoleInfo(consoleMsg, view.getHeight(), view.getWidth(), view.getX(), view.getY()));
                }
            }
        }
        return arrayList;
    }

    public final View getComponentView(int i) {
        BaseAppComponent component = getComponent(i);
        if (component != null) {
            return component.getView();
        }
        return null;
    }

    public final ConsoleLayout getConsoleLayout(int i) {
        NativeNestWebView webViewBase = getWebViewBase(i);
        if (webViewBase != null) {
            return webViewBase.getConsoleLayout();
        }
        return null;
    }

    @Deprecated(message = "请使用[hasComponentV1]")
    public final boolean hasComponent(int i) {
        if (getComponent(i) != null) {
            return true;
        }
        return false;
    }

    public final boolean hasComponentV1(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (getComponentV1(componentId) != null) {
            return true;
        }
        return false;
    }

    public final boolean isComponentExist(int i) {
        if (getComponent(i) != null) {
            return true;
        }
        return false;
    }

    public final Integer mapToViewId(String embedId) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        return this.embedId2ViewIdMap.get(embedId);
    }

    public final void registerComponentCreateListener(ComponentCreateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.componentCreateListeners.add(listener);
    }

    public final Integer removeEmbedIdToViewIdMap(String embedId) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        return this.embedId2ViewIdMap.remove(embedId);
    }

    public final void unregisterComponentCreateListener(ComponentCreateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.componentCreateListeners.remove(listener);
    }

    public static final class Companion {
        public final boolean isTopComponent(String componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            if (Intrinsics.areEqual(componentName, "livePreview") || Intrinsics.areEqual(componentName, "kernelSwitcher")) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[ORIG_RETURN, RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isNotCoLayerComponent(java.lang.String r3) {
            /*
                r2 = this;
                java.lang.String r0 = "componentName"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                int r0 = r3.hashCode()
                r1 = 1
                switch(r0) {
                    case -1505875652: goto L34;
                    case -714937794: goto L2b;
                    case 1169533057: goto L22;
                    case 1223064863: goto L18;
                    case 1393540516: goto Lf;
                    default: goto Ld;
                }
            Ld:
                r1 = 0
            Le:
                return r1
            Lf:
                java.lang.String r0 = "aweme-live-book"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Le
                goto Ld
            L18:
                java.lang.String r0 = "webHtml"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Le
                goto Ld
            L22:
                java.lang.String r0 = "followAwemeUser"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Le
                goto Ld
            L2b:
                java.lang.String r0 = "kernelSwitcher"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Le
                goto Ld
            L34:
                java.lang.String r0 = "livePreview"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Le
                goto Ld
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.NativeComponentService.Companion.isNotCoLayerComponent(java.lang.String):boolean");
        }
    }

    private final void addComponentFactory(NativeComponentFactory nativeComponentFactory) {
        for (String str : nativeComponentFactory.getComponentName()) {
            this.componentFactories.put(str, nativeComponentFactory);
        }
    }

    private final String buildInvalidIdError(String str) {
        String str2 = String.format("invalid id %s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final WebViewManager.IRender getIRender(int i) {
        return ((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(i);
    }

    private final NativeNestWebView getWebViewBase(int i) {
        WebViewManager.IRender render = ((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(i);
        if (render instanceof NativeNestWebView) {
            return (NativeNestWebView) render;
        }
        return null;
    }

    private final Integer parseId(String str) {
        Integer numMapToViewId = mapToViewId(str);
        if (numMapToViewId == null) {
            if (INT_ID_REGEX.matches(str)) {
                return Integer.valueOf(Integer.parseInt(str));
            }
            return null;
        }
        return numMapToViewId;
    }

    private final NativeComponentFactory getComponentFactory(String str) {
        NativeComponentFactory nativeComponentFactory = this.componentFactories.get(str);
        if (nativeComponentFactory == null && DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find component factory with component name ");
            sb.append(str);
            BdpLogger.d("NativeComponentService", StringBuilderCache.release(sb));
        }
        return nativeComponentFactory;
    }

    public final BaseAppComponent getComponent(int i) {
        BaseAppComponent baseAppComponent = this.components.get(i);
        if (baseAppComponent == null && DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find component with id ");
            sb.append(i);
            BdpLogger.d("NativeComponentService", StringBuilderCache.release(sb));
        }
        return baseAppComponent;
    }

    public final BaseAppComponent getComponentV1(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        BaseAppComponent baseAppComponent = this.componentsV1.get(componentId);
        if (baseAppComponent == null) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't find component with id ");
                sb.append(componentId);
                BdpLogger.d("NativeComponentService", StringBuilderCache.release(sb));
            }
            return null;
        }
        return baseAppComponent;
    }

    public final boolean isComponentExperiment(NativeComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Boolean bool = this.componentExperimentTypes.get(component.toString());
        if (bool == null) {
            BdpLogger.e("NativeComponentService", "experiment state is not init");
            EventHelper.reportComponentError(getAppContext(), "experiment state is not init", component.toString());
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean onBackPressed(int i) {
        int size = this.components.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseAppComponent baseAppComponentValueAt = this.components.valueAt(i2);
            if (baseAppComponentValueAt != null && baseAppComponentValueAt.getWebViewId() == i && baseAppComponentValueAt.onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeComponentService(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.components = new SparseArray<>();
        this.componentsV1 = new HashMap<>();
        this.componentsOfWebView = new SparseArray<>();
        this.componentsOfWebViewV1 = new SparseArray<>();
        this.componentsRemovedByPage = new HashSet<>();
        this.componentsRemovedByPageV1 = new HashSet<>();
        this.componentFactories = new HashMap<>();
        this.embedId2ViewIdMap = new HashMap<>();
        this.componentCreateListeners = new ArrayList<>();
        addComponentFactory(NativeComponentFactory.DefaultComponentFactory.INSTANCE);
        addComponentFactory(DefaultComponentFactoryFlavor.INSTANCE);
        this.componentExperimentTypes = new HashMap<>();
    }

    private final void notifyComponentCreate(BaseAppComponent baseAppComponent) {
        String str;
        PageRouteParams mParams;
        for (Object obj : this.componentCreateListeners.toArray(new ComponentCreateListener[0])) {
            ((ComponentCreateListener) obj).onComponentCreate(baseAppComponent);
        }
        AppbrandSinglePage page = baseAppComponent.getPage();
        if (page != null && (mParams = page.getMParams()) != null) {
            str = mParams.routeId;
        } else {
            str = null;
        }
        String componentName = baseAppComponent.getComponentName();
        if (componentName != null && str != null && !Companion.isNotCoLayerComponent(componentName)) {
            ((PageTimeline) getAppContext().getService(PageTimeline.class)).createNativeComponentEvent(str, componentName);
        }
    }

    public final ExtendOperateResult<ComponentServiceError> destroyComponentV1(String embedId) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        if (this.isDestroyed) {
            return ExtendOperateResult.Companion.createInternalError("context has been destroyed");
        }
        BaseAppComponent componentV1 = getComponentV1(embedId);
        if (componentV1 != null) {
            ViewParent parent = null;
            componentV1.destroy(null);
            BaseAppComponent baseAppComponentRemove = this.componentsV1.remove(embedId);
            if (baseAppComponentRemove != null) {
                this.components.remove(baseAppComponentRemove.getComponentId());
            }
            View view = componentV1.getView();
            if (view != null) {
                parent = view.getParent();
            }
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, componentV1.getView());
            }
        } else if (!this.componentsRemovedByPageV1.contains(embedId)) {
            ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
            ComponentServiceError componentServiceError = ComponentServiceError.COMPONENT_NOT_FOUND;
            String str = String.format("invalid id %s", Arrays.copyOf(new Object[]{embedId}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return companion.createCustomizeFail(componentServiceError, str);
        }
        return ExtendOperateResult.Companion.createOK();
    }

    @Deprecated(message = "请使用[getComponentViewV1]")
    public final ExtendDataFetchResult<View, ComponentServiceError> getComponentViewNew(String componentId) {
        View view;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (this.isDestroyed) {
            return ExtendDataFetchResult.Companion.createInternalError("context has been destroyed", null);
        }
        Integer id = parseId(componentId);
        if (id != null) {
            BaseAppComponent component = getComponent(id.intValue());
            if (component != null && (view = component.getView()) != null) {
                return ExtendDataFetchResult.Companion.createOK(view);
            }
            return ExtendDataFetchResult.Companion.createInternalError(buildInvalidIdError(componentId), null);
        }
        return ExtendDataFetchResult.Companion.createInternalError(buildInvalidIdError(componentId), null);
    }

    public final ExtendDataFetchResult<View, ComponentServiceError> getComponentViewV1(String componentId) {
        View view;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        BaseAppComponent componentV1 = getComponentV1(componentId);
        if (componentV1 != null && (view = componentV1.getView()) != null) {
            return ExtendDataFetchResult.Companion.createOK(view);
        }
        if (this.isDestroyed) {
            return ExtendDataFetchResult.Companion.createInternalError("context has been destroyed", null);
        }
        if (this.componentsRemovedByPageV1.contains(componentId)) {
            return ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ComponentServiceError.COMPONENT_HAS_DESTROY, "ignore error component destroy", (String) null);
        }
        return ExtendDataFetchResult.Companion.createInternalError(buildInvalidIdError(componentId), null);
    }

    public final void destroyComponentsOfWebView(int i) {
        this.componentsRemovedByPage.clear();
        LinkedHashSet<Integer> linkedHashSet = this.componentsOfWebView.get(i);
        if (linkedHashSet != null) {
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                destroyComponent(iIntValue, null);
                this.componentsRemovedByPage.add(Integer.valueOf(iIntValue));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("component remove by page, id: ");
                sb.append(iIntValue);
                BdpLogger.i("NativeComponentService", StringBuilderCache.release(sb));
            }
        }
        this.componentsRemovedByPageV1.clear();
        LinkedHashSet<String> linkedHashSet2 = this.componentsOfWebViewV1.get(i);
        if (linkedHashSet2 != null) {
            Iterator<String> it2 = linkedHashSet2.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                destroyComponentV1(next);
                this.componentsRemovedByPageV1.add(next);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("component remove by page, id: ");
                sb2.append(next);
                BdpLogger.i("NativeComponentService", StringBuilderCache.release(sb2));
            }
        }
    }

    public final List<BaseAppComponent> getComponentsByName(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        ArrayList arrayList = new ArrayList();
        int size = this.components.size();
        for (int i = 0; i < size; i++) {
            BaseAppComponent baseAppComponentValueAt = this.components.valueAt(i);
            if ((baseAppComponentValueAt instanceof BaseAppComponent) && TextUtils.equals(componentName, baseAppComponentValueAt.getComponentName())) {
                arrayList.add(baseAppComponentValueAt);
            }
        }
        if (arrayList.isEmpty() && DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not component found for name ");
            sb.append(componentName);
            BdpLogger.d("NativeComponentService", StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public final void addEmbedIdToViewIdMap(String embedId, int i) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        this.embedId2ViewIdMap.put(embedId, Integer.valueOf(i));
    }

    public final void setComponentExperiment(NativeComponent component, JSONObject params) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        this.componentExperimentTypes.put(component.toString(), Boolean.valueOf(params.has("isExperiment")));
    }

    public final void onAdStateChange(String adType, AudioStatus.AudioStatusState adState) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adState, "adState");
        int size = this.components.size();
        for (int i = 0; i < size; i++) {
            BaseAppComponent baseAppComponentValueAt = this.components.valueAt(i);
            if (baseAppComponentValueAt != null) {
                baseAppComponentValueAt.onAdStateChange(adType, adState);
            }
        }
    }

    private final RenderType parseRenderTypeFromParams(ParamsProvider paramsProvider, int i) {
        NestWebView webView;
        String strOptString = paramsProvider.optString("renderType", null);
        boolean zIsRenderInBrowserEnabled = false;
        if (strOptString == null) {
            BdpLogger.e("NativeComponentService", "lost requested param `renderType`");
            return null;
        }
        NativeNestWebView webViewBase = getWebViewBase(i);
        if (webViewBase != null && (webView = webViewBase.getWebView()) != null) {
            zIsRenderInBrowserEnabled = webView.isRenderInBrowserEnabled();
        }
        if (Intrinsics.areEqual(strOptString, "new")) {
            return RenderType.SURFACE;
        }
        if (Intrinsics.areEqual(strOptString, "old") && zIsRenderInBrowserEnabled) {
            return RenderType.DIGGING;
        }
        return RenderType.COVER;
    }

    @Deprecated(message = "请使用[destroyComponentV1]")
    public final ExtendOperateResult<ComponentServiceError> destroyComponent(int i, WebEventCallback webEventCallback) {
        ViewParent parent;
        BaseAppComponent component = getComponent(i);
        if (component != null) {
            component.destroy(webEventCallback);
            this.components.remove(i);
            View view = component.getView();
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, component.getView());
            }
        } else if (!this.componentsRemovedByPage.contains(Integer.valueOf(i))) {
            ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
            ComponentServiceError componentServiceError = ComponentServiceError.COMPONENT_NOT_FOUND;
            String str = String.format("invalid id %s", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return companion.createCustomizeFail(componentServiceError, str);
        }
        return ExtendOperateResult.Companion.createOK();
    }

    public final void destroyComponentASync(String embedId, C0JQ4 webEventCallback) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(webEventCallback, "webEventCallback");
        if (this.isDestroyed) {
            webEventCallback.invokeHandler(C0JQ4.buildInternalError(webEventCallback.getApiName(), "context has been destroyed"));
            return;
        }
        BaseAppComponent componentV1 = getComponentV1(embedId);
        if (componentV1 == null) {
            if (this.componentsRemovedByPageV1.contains(embedId)) {
                webEventCallback.callbackOk();
                return;
            } else {
                webEventCallback.invokeHandler(C0JQ4.buildInternalError(webEventCallback.getApiName(), buildInvalidIdError(embedId)));
                return;
            }
        }
        componentV1.destroy(webEventCallback);
        this.componentsV1.remove(embedId);
        View view = componentV1.getView();
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, componentV1.getView());
        }
    }

    public final List<BaseAppComponent> getComponentsByName(int i, String componentName) {
        String componentName2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (componentName.length() == 0) {
            List<BaseAppComponent> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
            return listEmptyList;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet<Integer> linkedHashSet = this.componentsOfWebView.get(i);
        if (linkedHashSet != null) {
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                BaseAppComponent baseAppComponent = this.components.get(it.next().intValue());
                if (baseAppComponent != null) {
                    componentName2 = baseAppComponent.getComponentName();
                } else {
                    componentName2 = null;
                }
                if (Intrinsics.areEqual(componentName2, componentName)) {
                    arrayList.add(baseAppComponent);
                }
            }
        }
        return arrayList;
    }

    public final BaseAppComponent getFirstComponentOfWebView(String componentName, int i) {
        String componentName2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        LinkedHashSet<Integer> linkedHashSet = this.componentsOfWebView.get(i);
        if (linkedHashSet != null) {
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                BaseAppComponent baseAppComponent = this.components.get(iIntValue);
                if (baseAppComponent != null) {
                    componentName2 = baseAppComponent.getComponentName();
                } else {
                    componentName2 = null;
                }
                if (Intrinsics.areEqual(componentName2, componentName)) {
                    return this.components.get(iIntValue);
                }
            }
        }
        return null;
    }

    public final AbsoluteLayout getUsableLayout(int i, String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        NativeNestWebView webViewBase = getWebViewBase(i);
        if (webViewBase == null) {
            return null;
        }
        AbsoluteLayout availableLayout = webViewBase.getAvailableLayout();
        Intrinsics.checkNotNullExpressionValue(availableLayout, "webView.availableLayout");
        if (Intrinsics.areEqual("webHtml", componentName) || Intrinsics.areEqual("followAwemeUser", componentName) || Intrinsics.areEqual("aweme-live-book", componentName)) {
            availableLayout = webViewBase.getAbsoluteLayout();
            Intrinsics.checkNotNullExpressionValue(availableLayout, "webView.absoluteLayout");
        }
        if (Companion.isTopComponent(componentName)) {
            AbsoluteLayout topLayout = webViewBase.getTopLayout();
            Intrinsics.checkNotNullExpressionValue(topLayout, "webView.topLayout");
            return topLayout;
        }
        return availableLayout;
    }

    public final boolean isContainsComponent(int i, NativeComponent[] componentEnumArray) {
        Intrinsics.checkNotNullParameter(componentEnumArray, "componentEnumArray");
        LinkedHashSet<Integer> linkedHashSet = this.componentsOfWebView.get(i);
        if (linkedHashSet == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            BaseAppComponent baseAppComponent = this.components.get(it.next().intValue());
            if (baseAppComponent != null) {
                arrayList.add(baseAppComponent);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BaseNativeComponent baseNativeComponent = (BaseNativeComponent) it2.next();
            for (NativeComponent nativeComponent : componentEnumArray) {
                if (Intrinsics.areEqual(baseNativeComponent.getComponentName(), nativeComponent.getComponentName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final ExtendOperateResult<ComponentServiceError> updateComponentV1(String embedId, ParamsProvider paramsProvider) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        if (this.isDestroyed) {
            return ExtendOperateResult.Companion.createInternalError("context has been destroyed");
        }
        BaseAppComponent componentV1 = getComponentV1(embedId);
        if (componentV1 != null) {
            componentV1.updateView(paramsProvider, null);
        } else if (!this.componentsRemovedByPageV1.contains(embedId)) {
            ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
            ComponentServiceError componentServiceError = ComponentServiceError.COMPONENT_NOT_FOUND;
            String str = String.format("invalid id %s", Arrays.copyOf(new Object[]{embedId}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return companion.createCustomizeFail(componentServiceError, str);
        }
        return ExtendOperateResult.Companion.createOK();
    }

    @Deprecated(message = "请使用[destroyComponentV1]")
    public final ExtendOperateResult<ComponentServiceError> destroyComponentNew(String componentId, WebEventCallback webEventCallback) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (this.isDestroyed) {
            return ExtendOperateResult.Companion.createInternalError("context has been destroyed");
        }
        Integer id = parseId(componentId);
        if (id != null) {
            int iIntValue = id.intValue();
            BaseAppComponent component = getComponent(iIntValue);
            if (component != null) {
                component.destroy(webEventCallback);
                this.components.remove(iIntValue);
                this.embedId2ViewIdMap.remove(componentId);
                View view = component.getView();
                if (view != null) {
                    parent = view.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, component.getView());
                }
            } else if (!this.componentsRemovedByPage.contains(Integer.valueOf(iIntValue))) {
                ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
                ComponentServiceError componentServiceError = ComponentServiceError.COMPONENT_NOT_FOUND;
                String str = String.format("invalid id %s", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return companion.createCustomizeFail(componentServiceError, str);
            }
            return ExtendOperateResult.Companion.createOK();
        }
        return ExtendOperateResult.Companion.createInternalError(buildInvalidIdError(componentId));
    }

    private final void reattachComponent(int i, BaseAppComponent baseAppComponent, WebViewManager.IRender iRender) {
        baseAppComponent.setWebViewId(i);
        baseAppComponent.reattach(iRender);
    }

    public final void dispatchKeyDown(int i, int i2, KeyEvent keyEvent) {
        int size = this.components.size();
        for (int i3 = 0; i3 < size; i3++) {
            BaseAppComponent baseAppComponentValueAt = this.components.valueAt(i3);
            if (baseAppComponentValueAt != null && baseAppComponentValueAt.getWebViewId() == i) {
                baseAppComponentValueAt.dispatchKeyDown(i2, keyEvent);
            }
        }
    }

    private final void updateComponentCollections(int i, String str, BaseAppComponent baseAppComponent) {
        this.componentsV1.put(str, baseAppComponent);
        LinkedHashSet<String> linkedHashSet = this.componentsOfWebViewV1.get(i);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.componentsOfWebViewV1.put(i, linkedHashSet);
        }
        linkedHashSet.add(str);
        this.components.put(baseAppComponent.getComponentId(), baseAppComponent);
        LinkedHashSet<Integer> linkedHashSet2 = this.componentsOfWebView.get(i);
        if (linkedHashSet2 == null) {
            linkedHashSet2 = new LinkedHashSet<>();
            this.componentsOfWebView.put(i, linkedHashSet2);
        }
        linkedHashSet2.add(Integer.valueOf(baseAppComponent.getComponentId()));
    }

    @Deprecated(message = "请使用[updateComponentV1]")
    public final ExtendOperateResult<ComponentServiceError> updateComponent(int i, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        BaseAppComponent component = getComponent(i);
        if (component != null) {
            component.updateView(paramsProvider, webEventCallback);
        } else if (!this.componentsRemovedByPage.contains(Integer.valueOf(i))) {
            ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
            ComponentServiceError componentServiceError = ComponentServiceError.COMPONENT_NOT_FOUND;
            String str = String.format("invalid id %s", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return companion.createCustomizeFail(componentServiceError, str);
        }
        return ExtendOperateResult.Companion.createOK();
    }

    public final void updateComponentAsync(String embedId, ParamsProvider paramsProvider, C0JQ4 webEventCallback) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        Intrinsics.checkNotNullParameter(webEventCallback, "webEventCallback");
        if (this.isDestroyed) {
            webEventCallback.invokeHandler(C0JQ4.buildInternalError(webEventCallback.getApiName(), "context has been destroyed"));
            return;
        }
        BaseAppComponent componentV1 = getComponentV1(embedId);
        if (componentV1 == null) {
            if (this.componentsRemovedByPageV1.contains(embedId)) {
                webEventCallback.callbackOk();
                return;
            } else {
                webEventCallback.invokeHandler(C0JQ4.buildInternalError(webEventCallback.getApiName(), buildInvalidIdError(embedId)));
                return;
            }
        }
        componentV1.updateView(paramsProvider, webEventCallback);
    }

    @Deprecated(message = "请使用[updateComponentV1]")
    public final ExtendOperateResult<ComponentServiceError> updateComponentNew(String componentId, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        if (this.isDestroyed) {
            return ExtendOperateResult.Companion.createInternalError("context has been destroyed");
        }
        Integer id = parseId(componentId);
        if (id != null) {
            int iIntValue = id.intValue();
            BaseAppComponent component = getComponent(iIntValue);
            if (component != null) {
                component.updateView(paramsProvider, webEventCallback);
            } else if (!this.componentsRemovedByPage.contains(Integer.valueOf(iIntValue))) {
                ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
                ComponentServiceError componentServiceError = ComponentServiceError.COMPONENT_NOT_FOUND;
                String str = String.format("invalid id %s", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return companion.createCustomizeFail(componentServiceError, str);
            }
            return ExtendOperateResult.Companion.createOK();
        }
        return ExtendOperateResult.Companion.createInternalError(buildInvalidIdError(componentId));
    }

    @Deprecated(message = "请使用[createComponentV1]")
    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> createComponent(int i, String componentName, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        return createComponent(i, componentName, ComponentIDCreator.create(), paramsProvider, webEventCallback);
    }

    private final void removeAndUpdateComponentCollections(int i, int i2, String str, BaseAppComponent baseAppComponent) {
        LinkedHashSet<String> linkedHashSet = this.componentsOfWebViewV1.get(i);
        if (linkedHashSet != null) {
            linkedHashSet.remove(str);
        }
        LinkedHashSet<Integer> linkedHashSet2 = this.componentsOfWebView.get(i);
        if (linkedHashSet2 != null) {
            linkedHashSet2.remove(Integer.valueOf(baseAppComponent.getComponentId()));
        }
        updateComponentCollections(i2, str, baseAppComponent);
    }

    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> createComponentV1(String embedId, int i, NativeComponent componentType, ParamsProvider paramsProvider) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        RenderType renderTypeFromParams = parseRenderTypeFromParams(paramsProvider, i);
        if (renderTypeFromParams == null) {
            return ExtendDataFetchResult.Companion.createInternalError("parse render type error", null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseRenderTypeFromParams: ");
        sb.append(renderTypeFromParams);
        BdpLogger.i("NativeComponentService", StringBuilderCache.release(sb));
        return createComponentV1(embedId, i, componentType, renderTypeFromParams, paramsProvider);
    }

    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> changeWebView(String componentId, NativeComponent componentType, Integer num, int i) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        if (num != null) {
            num.intValue();
            if (this.isDestroyed) {
                return ExtendDataFetchResult.Companion.createInternalError("context has been destroyed", null);
            }
            WebViewManager.IRender iRender = getIRender(i);
            if (iRender == null) {
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't find web view render with web view id ");
                sb.append(i);
                return companion.createInternalError(StringBuilderCache.release(sb), null);
            }
            BaseAppComponent componentV1 = getComponentV1(componentId);
            if (componentV1 == null) {
                ExtendDataFetchResult.Companion companion2 = ExtendDataFetchResult.Companion;
                ResultType resultType = ResultType.ERROR_FEATURE_NOT_SUPPORTED;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't create component ");
                sb2.append(componentType.getComponentName());
                return companion2.createSpecifyCommonError(resultType, StringBuilderCache.release(sb2));
            }
            AbsoluteLayout usableLayout = getUsableLayout(i, componentType.getComponentName());
            if (usableLayout == null) {
                ExtendDataFetchResult.Companion companion3 = ExtendDataFetchResult.Companion;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Can't find available absolute layout for ");
                sb3.append(componentType);
                return companion3.createInternalError(StringBuilderCache.release(sb3), null);
            }
            componentV1.changeWebView(usableLayout, null);
            reattachComponent(i, componentV1, iRender);
            removeAndUpdateComponentCollections(num.intValue(), i, componentId, componentV1);
            return ExtendDataFetchResult.Companion.createOK(componentV1);
        }
        return ExtendDataFetchResult.Companion.createInternalError("Old web view id error", null);
    }

    public final void createComponentAsync(String embedId, int i, NativeComponent componentType, ParamsProvider paramsProvider, C0JQ4 webEventCallback) {
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        Intrinsics.checkNotNullParameter(webEventCallback, "webEventCallback");
        RenderType renderTypeFromParams = parseRenderTypeFromParams(paramsProvider, i);
        if (renderTypeFromParams == null) {
            webEventCallback.invokeHandler(C0JQ4.buildInternalError(webEventCallback.getApiName(), "parse render type error"));
        } else {
            createComponentAsync(embedId, i, componentType, renderTypeFromParams, paramsProvider, webEventCallback);
        }
    }

    @Deprecated(message = "请使用[createComponentV1]")
    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> createComponent(int i, String componentName, int i2, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        BaseAppComponent baseAppComponentCreateComponent;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        WebViewManager.IRender iRender = getIRender(i);
        if (iRender == null) {
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find web view render with web view id ");
            sb.append(i);
            return companion.createInternalError(StringBuilderCache.release(sb), null);
        }
        NativeComponentFactory componentFactory = getComponentFactory(componentName);
        if (componentFactory != null && (baseAppComponentCreateComponent = componentFactory.createComponent(getAppContext(), componentName)) != null) {
            AbsoluteLayout usableLayout = getUsableLayout(i, componentName);
            if (usableLayout == null) {
                ExtendDataFetchResult.Companion companion2 = ExtendDataFetchResult.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't find available absolute layout for ");
                sb2.append(componentName);
                return companion2.createInternalError(StringBuilderCache.release(sb2), null);
            }
            baseAppComponentCreateComponent.setComponentId(i2);
            baseAppComponentCreateComponent.setComponentName(componentName);
            baseAppComponentCreateComponent.setWebViewId(i);
            baseAppComponentCreateComponent.attach(iRender);
            notifyComponentCreate(baseAppComponentCreateComponent);
            usableLayout.addAndRegisterPlatformView(baseAppComponentCreateComponent.createView(getContext(), usableLayout, paramsProvider, webEventCallback));
            this.components.put(i2, baseAppComponentCreateComponent);
            LinkedHashSet<Integer> linkedHashSet = this.componentsOfWebView.get(i);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                this.componentsOfWebView.put(i, linkedHashSet);
            }
            linkedHashSet.add(Integer.valueOf(i2));
            return ExtendDataFetchResult.Companion.createOK(baseAppComponentCreateComponent);
        }
        ExtendDataFetchResult.Companion companion3 = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_FEATURE_NOT_SUPPORTED;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Can't create component ");
        sb3.append(componentName);
        return companion3.createSpecifyCommonError(resultType, StringBuilderCache.release(sb3));
    }

    @Deprecated(message = "请使用[createComponentV1]")
    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> createComponentNew(String str, int i, String componentName, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        BaseAppComponent baseAppComponentCreateComponent;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        if (this.isDestroyed) {
            return ExtendDataFetchResult.Companion.createInternalError("context has been destroyed", null);
        }
        WebViewManager.IRender iRender = getIRender(i);
        if (iRender == null) {
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find web view render with web view id ");
            sb.append(i);
            return companion.createInternalError(StringBuilderCache.release(sb), null);
        }
        NativeComponentFactory componentFactory = getComponentFactory(componentName);
        if (componentFactory != null && (baseAppComponentCreateComponent = componentFactory.createComponent(getAppContext(), componentName)) != null) {
            AbsoluteLayout usableLayout = getUsableLayout(i, componentName);
            if (usableLayout == null) {
                ExtendDataFetchResult.Companion companion2 = ExtendDataFetchResult.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't find available absolute layout for ");
                sb2.append(componentName);
                return companion2.createInternalError(StringBuilderCache.release(sb2), null);
            }
            int iCreate = ComponentIDCreator.create();
            baseAppComponentCreateComponent.setComponentId(iCreate);
            baseAppComponentCreateComponent.setComponentName(componentName);
            baseAppComponentCreateComponent.setWebViewId(i);
            baseAppComponentCreateComponent.attach(iRender);
            notifyComponentCreate(baseAppComponentCreateComponent);
            View viewCreateView = baseAppComponentCreateComponent.createView(getContext(), usableLayout, paramsProvider, webEventCallback);
            if (str != null && EMBED_ID_REGEX.matches(str)) {
                addEmbedIdToViewIdMap(str, iCreate);
            } else {
                usableLayout.addAndRegisterPlatformView(viewCreateView);
                addEmbedIdToViewIdMap(String.valueOf(iCreate), iCreate);
            }
            this.components.put(iCreate, baseAppComponentCreateComponent);
            LinkedHashSet<Integer> linkedHashSet = this.componentsOfWebView.get(i);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                this.componentsOfWebView.put(i, linkedHashSet);
            }
            linkedHashSet.add(Integer.valueOf(iCreate));
            return ExtendDataFetchResult.Companion.createOK(baseAppComponentCreateComponent);
        }
        ExtendDataFetchResult.Companion companion3 = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_FEATURE_NOT_SUPPORTED;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Can't create component ");
        sb3.append(componentName);
        return companion3.createSpecifyCommonError(resultType, StringBuilderCache.release(sb3));
    }

    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> createComponentV1(String embedId, int i, NativeComponent componentType, RenderType renderType, ParamsProvider paramsProvider) {
        BaseAppComponent baseAppComponentCreateComponent;
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        if (this.isDestroyed) {
            return ExtendDataFetchResult.Companion.createInternalError("context has been destroyed", null);
        }
        WebViewManager.IRender iRender = getIRender(i);
        if (iRender == null) {
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find web view render with web view id ");
            sb.append(i);
            return companion.createInternalError(StringBuilderCache.release(sb), null);
        }
        NativeComponentFactory componentFactory = getComponentFactory(componentType.getComponentName());
        if (componentFactory != null && (baseAppComponentCreateComponent = componentFactory.createComponent(getAppContext(), componentType.getComponentName())) != null) {
            AbsoluteLayout usableLayout = getUsableLayout(i, componentType.getComponentName());
            if (usableLayout == null) {
                ExtendDataFetchResult.Companion companion2 = ExtendDataFetchResult.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't find available absolute layout for ");
                sb2.append(componentType);
                return companion2.createInternalError(StringBuilderCache.release(sb2), null);
            }
            initComponent(embedId, i, baseAppComponentCreateComponent, renderType, componentType, iRender);
            notifyComponentCreate(baseAppComponentCreateComponent);
            View viewCreateViewV1 = baseAppComponentCreateComponent.createViewV1(getContext(), usableLayout, paramsProvider);
            if (RenderType.DIGGING == renderType) {
                android_view_View_fork_by_sceneContext_setId(viewCreateViewV1, baseAppComponentCreateComponent.getComponentId());
                usableLayout.addAndRegisterPlatformView(viewCreateViewV1);
            }
            updateComponentCollections(i, embedId, baseAppComponentCreateComponent);
            return ExtendDataFetchResult.Companion.createOK(baseAppComponentCreateComponent);
        }
        ExtendDataFetchResult.Companion companion3 = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_FEATURE_NOT_SUPPORTED;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Can't create component ");
        sb3.append(componentType.getComponentName());
        return companion3.createSpecifyCommonError(resultType, StringBuilderCache.release(sb3));
    }

    private final void initComponent(String str, int i, BaseAppComponent baseAppComponent, RenderType renderType, NativeComponent nativeComponent, WebViewManager.IRender iRender) throws NumberFormatException {
        int iCreate;
        try {
            if (RenderType.DIGGING == renderType) {
                iCreate = Integer.parseInt(str);
            } else if (RenderType.COVER == renderType && INT_ID_REGEX.matches(str)) {
                iCreate = Integer.parseInt(str);
            } else {
                iCreate = ComponentIDCreator.create();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.NativeComponentService", "initComponent", "java/lang/Exception", ProfileManager.VERSION);
            iCreate = ComponentIDCreator.create();
        }
        baseAppComponent.setComponentId(iCreate);
        baseAppComponent.setComponentName(nativeComponent.getComponentName());
        baseAppComponent.setWebViewId(i);
        baseAppComponent.setRenderType(renderType);
        baseAppComponent.setEmbedId(str);
        baseAppComponent.attach(iRender);
    }

    public final void createComponentAsync(String embedId, int i, NativeComponent componentType, RenderType renderType, ParamsProvider paramsProvider, C0JQ4 webEventCallback) throws NumberFormatException {
        BaseAppComponent baseAppComponentCreateComponent;
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        Intrinsics.checkNotNullParameter(webEventCallback, "webEventCallback");
        if (this.isDestroyed) {
            webEventCallback.invokeHandler(C0JQ4.buildInternalError(webEventCallback.getApiName(), "context has been destroyed"));
            return;
        }
        WebViewManager.IRender iRender = getIRender(i);
        if (iRender == null) {
            String apiName = webEventCallback.getApiName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find web view render with web view id ");
            sb.append(i);
            webEventCallback.invokeHandler(C0JQ4.buildInternalError(apiName, StringBuilderCache.release(sb)));
            return;
        }
        NativeComponentFactory componentFactory = getComponentFactory(componentType.getComponentName());
        if (componentFactory != null && (baseAppComponentCreateComponent = componentFactory.createComponent(getAppContext(), componentType.getComponentName())) != null) {
            AbsoluteLayout usableLayout = getUsableLayout(i, componentType.getComponentName());
            if (usableLayout == null) {
                String apiName2 = webEventCallback.getApiName();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't find available absolute layout for ");
                sb2.append(componentType);
                webEventCallback.invokeHandler(C0JQ4.buildInternalError(apiName2, StringBuilderCache.release(sb2)));
                return;
            }
            initComponent(embedId, i, baseAppComponentCreateComponent, renderType, componentType, iRender);
            notifyComponentCreate(baseAppComponentCreateComponent);
            View viewCreateViewAsync = baseAppComponentCreateComponent.createViewAsync(getContext(), usableLayout, paramsProvider, webEventCallback);
            if (viewCreateViewAsync == null) {
                BdpLogger.e("NativeComponentService", "create view error, callback failed by component");
                return;
            }
            if (RenderType.DIGGING == renderType) {
                android_view_View_fork_by_sceneContext_setId(viewCreateViewAsync, baseAppComponentCreateComponent.getComponentId());
                usableLayout.addAndRegisterPlatformView(viewCreateViewAsync);
            }
            updateComponentCollections(i, embedId, baseAppComponentCreateComponent);
            return;
        }
        String apiName3 = webEventCallback.getApiName();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Can't find web view render with web view id ");
        sb3.append(i);
        webEventCallback.invokeHandler(C0JQ4.buildInternalError(apiName3, StringBuilderCache.release(sb3)));
    }

    public final ExtendDataFetchResult<BaseAppComponent, ComponentServiceError> createComponentV1WithContainer(String embedId, int i, NativeComponent componentType, RenderType renderType, ParamsProvider paramsProvider, AbsoluteLayout container) throws NumberFormatException {
        BaseAppComponent baseAppComponentCreateComponent;
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.isDestroyed) {
            return ExtendDataFetchResult.Companion.createInternalError("context has been destroyed", null);
        }
        WebViewManager.IRender iRender = getIRender(i);
        if (iRender == null) {
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find web view render with web view id ");
            sb.append(i);
            return companion.createInternalError(StringBuilderCache.release(sb), null);
        }
        NativeComponentFactory componentFactory = getComponentFactory(componentType.getComponentName());
        if (componentFactory != null && (baseAppComponentCreateComponent = componentFactory.createComponent(getAppContext(), componentType.getComponentName())) != null) {
            initComponent(embedId, i, baseAppComponentCreateComponent, renderType, componentType, iRender);
            notifyComponentCreate(baseAppComponentCreateComponent);
            View viewCreateViewV1 = baseAppComponentCreateComponent.createViewV1(getContext(), container, paramsProvider);
            if (RenderType.DIGGING == renderType) {
                android_view_View_fork_by_sceneContext_setId(viewCreateViewV1, baseAppComponentCreateComponent.getComponentId());
                container.addAndRegisterPlatformView(viewCreateViewV1);
            }
            updateComponentCollections(i, embedId, baseAppComponentCreateComponent);
            return ExtendDataFetchResult.Companion.createOK(baseAppComponentCreateComponent);
        }
        ExtendDataFetchResult.Companion companion2 = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_FEATURE_NOT_SUPPORTED;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Can't create component ");
        sb2.append(componentType.getComponentName());
        return companion2.createSpecifyCommonError(resultType, StringBuilderCache.release(sb2));
    }
}
