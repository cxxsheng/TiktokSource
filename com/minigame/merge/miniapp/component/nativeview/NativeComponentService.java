package com.minigame.merge.miniapp.component.nativeview;

import X.AbstractC495700JPh;
import X.C484670Iso;
import X.C495730JPk;
import X.C495750JPm;
import X.C495760JPn;
import X.InterfaceC495720JPj;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.option.ext.WebEventCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NativeComponentService extends ContextService<C484670Iso> {
    public static final C495750JPm Companion = new C495750JPm();
    public final SparseArray<AbstractC495700JPh> a;
    public final SparseArray<LinkedHashSet<Integer>> b;
    public final HashMap<String, InterfaceC495720JPj> c;

    @JvmStatic
    public static final boolean isInputComponent(String str) {
        Companion.getClass();
        return C495750JPm.LIZ(str);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ComponentServiceError {
        public static final /* synthetic */ ComponentServiceError[] $VALUES;
        public static final ComponentServiceError COMPONENT_NOT_FOUND;

        public static ComponentServiceError valueOf(String str) {
            return (ComponentServiceError) Enum.valueOf(ComponentServiceError.class, str);
        }

        public static ComponentServiceError[] values() {
            return (ComponentServiceError[]) $VALUES.clone();
        }

        static {
            ComponentServiceError componentServiceError = new ComponentServiceError();
            COMPONENT_NOT_FOUND = componentServiceError;
            $VALUES = new ComponentServiceError[]{componentServiceError};
        }
    }

    public final boolean onBackPressed() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbstractC495700JPh abstractC495700JPhValueAt = this.a.valueAt(i);
            if (abstractC495700JPhValueAt != null && abstractC495700JPhValueAt.onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        int size = this.a.size();
        int[] iArr = new int[size];
        int size2 = this.a.size();
        for (int i = 0; i < size2; i++) {
            iArr[i] = this.a.keyAt(i);
        }
        for (int i2 = 0; i2 < size; i2++) {
            destroyComponent(iArr[i2], null);
        }
    }

    public final AbstractC495700JPh getFocusedInputOrTextAreaComponent() {
        String componentName;
        View view;
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbstractC495700JPh abstractC495700JPhValueAt = this.a.valueAt(i);
            C495750JPm c495750JPm = Companion;
            if (abstractC495700JPhValueAt == null || (componentName = abstractC495700JPhValueAt.getComponentName()) == null) {
                componentName = "";
            }
            c495750JPm.getClass();
            if ((C495750JPm.LIZ(componentName) || Intrinsics.areEqual("textarea", componentName)) && abstractC495700JPhValueAt != null && (view = abstractC495700JPhValueAt.getView()) != null && view.isFocused()) {
                return abstractC495700JPhValueAt;
            }
        }
        return null;
    }

    public final View getComponentView(int i) {
        AbstractC495700JPh component = getComponent(i);
        if (component != null) {
            return component.getView();
        }
        return null;
    }

    public final boolean hasComponent(int i) {
        if (getComponent(i) != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isInputOrTextAreaComponent(String componentName) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (!C495750JPm.LIZ(componentName) && !Intrinsics.areEqual("textarea", componentName)) {
            return false;
        }
        return true;
    }

    public final void destroyComponentsOfWebView(int i) {
        LinkedHashSet<Integer> linkedHashSet = this.b.get(i);
        if (linkedHashSet != null) {
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                destroyComponent(it.next().intValue(), null);
            }
        }
    }

    public final AbstractC495700JPh getComponent(int i) {
        AbstractC495700JPh abstractC495700JPh = this.a.get(i);
        if (abstractC495700JPh == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find component with id ");
            sb.append(i);
            AppBrandLogger.d("NativeComponentService", StringBuilderCache.release(sb));
        }
        return abstractC495700JPh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeComponentService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SparseArray<>();
        this.b = new SparseArray<>();
        this.c = new HashMap<>();
        C495760JPn c495760JPn = C495760JPn.LIZ;
        for (String str : c495760JPn.LIZIZ()) {
            this.c.put(str, c495760JPn);
        }
        C495730JPk c495730JPk = C495730JPk.LIZ;
        for (String str2 : c495730JPk.LIZIZ()) {
            this.c.put(str2, c495730JPk);
        }
    }

    public final ExtendOperateResult<ComponentServiceError> destroyComponent(int i, WebEventCallback webEventCallback) {
        ViewParent parent;
        AbstractC495700JPh component = getComponent(i);
        if (component != null) {
            component.destroy(webEventCallback);
            this.a.remove(i);
            View view = component.getView();
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, component.getView());
            }
            return ExtendOperateResult.Companion.createOK();
        }
        return ExtendOperateResult.Companion.createCustomizeFail(ComponentServiceError.COMPONENT_NOT_FOUND);
    }

    public final List<AbstractC495700JPh> getComponentsByName(int i, String componentName) {
        String componentName2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (componentName.length() == 0) {
            List<AbstractC495700JPh> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
            return listEmptyList;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet<Integer> linkedHashSet = this.b.get(i);
        if (linkedHashSet != null) {
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                AbstractC495700JPh abstractC495700JPh = this.a.get(it.next().intValue());
                if (abstractC495700JPh != null) {
                    componentName2 = abstractC495700JPh.getComponentName();
                } else {
                    componentName2 = null;
                }
                if (Intrinsics.areEqual(componentName2, componentName)) {
                    arrayList.add(abstractC495700JPh);
                }
            }
        }
        return arrayList;
    }

    public final AbstractC495700JPh getFirstComponentOfWebView(String componentName, int i) {
        String componentName2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        LinkedHashSet<Integer> linkedHashSet = this.b.get(i);
        if (linkedHashSet != null) {
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                AbstractC495700JPh abstractC495700JPh = this.a.get(iIntValue);
                if (abstractC495700JPh != null) {
                    componentName2 = abstractC495700JPh.getComponentName();
                } else {
                    componentName2 = null;
                }
                if (Intrinsics.areEqual(componentName2, componentName)) {
                    return this.a.get(iIntValue);
                }
            }
        }
        return null;
    }

    public final ExtendOperateResult<ComponentServiceError> updateComponent(int i, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        AbstractC495700JPh component = getComponent(i);
        if (component != null) {
            component.updateView(paramsProvider, webEventCallback);
            if (Unit.INSTANCE != null) {
                return ExtendOperateResult.Companion.createOK();
            }
        }
        return ExtendOperateResult.Companion.createCustomizeFail(ComponentServiceError.COMPONENT_NOT_FOUND);
    }

    public final ExtendDataFetchResult<AbstractC495700JPh, ComponentServiceError> createComponent(int i, String componentName, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        return createComponent(i, componentName, View.generateViewId(), paramsProvider, webEventCallback);
    }

    public final ExtendOperateResult<ComponentServiceError> operateComponent(int i, String action, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        AbstractC495700JPh component = getComponent(i);
        if (component != null) {
            component.execute(action, paramsProvider, webEventCallback);
            return ExtendOperateResult.Companion.createOK();
        }
        return ExtendOperateResult.Companion.createCustomizeFail(ComponentServiceError.COMPONENT_NOT_FOUND);
    }

    public final ExtendDataFetchResult<AbstractC495700JPh, ComponentServiceError> createComponent(int i, String componentName, int i2, ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        if (((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(i) == null) {
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't find web view render with web view id ");
            sb.append(i);
            return companion.createInternalError(StringBuilderCache.release(sb), null);
        }
        InterfaceC495720JPj interfaceC495720JPj = this.c.get(componentName);
        if (interfaceC495720JPj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Can't find component factory with component name ");
            sb2.append(componentName);
            AppBrandLogger.d("NativeComponentService", StringBuilderCache.release(sb2));
        } else if (interfaceC495720JPj.LIZ(getAppContext(), componentName) != null) {
            ExtendDataFetchResult.Companion companion2 = ExtendDataFetchResult.Companion;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Can't find available absolute layout for ");
            sb3.append(componentName);
            return companion2.createInternalError(StringBuilderCache.release(sb3), null);
        }
        ExtendDataFetchResult.Companion companion3 = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_FEATURE_NOT_SUPPORTED;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Can't create component ");
        sb4.append(componentName);
        return companion3.createSpecifyCommonError(resultType, StringBuilderCache.release(sb4));
    }
}
