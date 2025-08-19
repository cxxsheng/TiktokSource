package com.bytedance.sdk.bdlynx.navigator;

import X.C2214591BfC;
import X.C2295261Em1;
import X.C2295281Em3;
import Y.ARunnableS385S0100000_49;
import android.content.Context;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.sdk.bdlynx.navigator.BDLynxNavigationModule;
import com.lynx.jsbridge.Arguments;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.navigator.LynxNavigator;
import com.lynx.tasm.utils.UIThreadUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Stack;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BDLynxNavigationModule extends LynxModule {
    public static final C2295261Em1 Companion = new Object() { // from class: X.1Em1
    };

    @LynxMethod
    public final void goBack() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "goBack", "()V"}, new Object[0])) {
            return;
        }
        LynxNavigator.inst().goBack();
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void popAll() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "popAll", "()V"}, new Object[0])) {
            return;
        }
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        Stack<C2295281Em3> stack = C2214591BfC.LIZIZ;
        if (stack.size() <= 0) {
            lynxBridgeHook.hookReturn(null);
        } else {
            stack.pop().getClass();
            throw null;
        }
    }

    @LynxMethod
    public final WritableArray getRoutes() {
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "getRoutes", "()Lcom/lynx/react/bridge/WritableArray;"}, new Object[0])) {
            return new JavaOnlyArray();
        }
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        WritableArray routes = Arguments.createArray();
        Iterator<T> it = C2214591BfC.LIZIZ.iterator();
        while (it.hasNext()) {
            if (!((C2295281Em3) it.next()).a) {
                TuplesKt.to("url", null);
                TuplesKt.to("name", null);
                new LinkedHashMap();
                throw null;
            }
        }
        Intrinsics.checkNotNullExpressionValue(routes, "routes");
        LynxBridgeHook.INSTANCE.hookReturn(routes);
        return routes;
    }

    /* renamed from: registerRoute$lambda-0, reason: not valid java name */
    public static final void m629registerRoute$lambda0(ReadableMap readableMap) {
        LynxNavigator.inst().registerRoute(readableMap);
    }

    @LynxMethod
    public final void registerRoute(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "registerRoute", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, readableMap)) {
            return;
        }
        UIThreadUtils.runOnUiThread(new ARunnableS385S0100000_49(readableMap, 8));
        lynxBridgeHook.hookReturn(null);
    }

    public BDLynxNavigationModule(Context context, Object obj) {
        super(context, obj);
    }

    /* renamed from: updateData$lambda-1, reason: not valid java name */
    public static final void m630updateData$lambda1(ReadableMap data, String routeName) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(routeName, "$routeName");
        Intrinsics.checkNotNullExpressionValue(TemplateData.fromMap(data.asHashMap()), "fromMap(data.asHashMap())");
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        List<C2295281Em3> list = C2214591BfC.LIZ.get(routeName);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    @LynxMethod
    public final void updateData(final String routeName, final ReadableMap data) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "updateData", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)V"}, routeName, data)) {
            return;
        }
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        Intrinsics.checkNotNullParameter(data, "data");
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Em0
            @Override // java.lang.Runnable
            public final void run() {
                BDLynxNavigationModule.m630updateData$lambda1(data, routeName);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void pop(int i, ReadableMap data) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "pop", "(ILcom/lynx/react/bridge/ReadableMap;)V"}, Integer.valueOf(i), data)) {
            return;
        }
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        Stack<C2295281Em3> stack = C2214591BfC.LIZIZ;
        int size = (stack.size() - i) - 1;
        if (size >= 0) {
            C2295281Em3 c2295281Em3 = stack.get(size);
            Intrinsics.checkNotNullExpressionValue(TemplateData.fromMap(data.asHashMap()), "fromMap(data.asHashMap())");
            c2295281Em3.getClass();
        }
        if (i > 0 && stack.size() > 0) {
            stack.pop().a = true;
            throw null;
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void popTo(String name, ReadableMap data) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "popTo", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)V"}, name, data)) {
            return;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        Stack<C2295281Em3> stack = C2214591BfC.LIZIZ;
        if (stack.size() > 0) {
            stack.peek().getClass();
            if (!Intrinsics.areEqual((Object) null, name)) {
                stack.pop().a = true;
                throw null;
            }
        }
        C2295281Em3 c2295281Em3Peek = stack.peek();
        Intrinsics.checkNotNullExpressionValue(TemplateData.fromMap(data.asHashMap()), "fromMap(data.asHashMap())");
        c2295281Em3Peek.getClass();
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void remove(String routeName, int i) {
        C2295281Em3 c2295281Em3;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "remove", "(Ljava/lang/String;I)V"}, routeName, Integer.valueOf(i))) {
            return;
        }
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        if (i < 0) {
            List<C2295281Em3> list = C2214591BfC.LIZ.get(routeName);
            if (list != null && (c2295281Em3 = (C2295281Em3) CollectionsKt___CollectionsKt.last((List) list)) != null) {
                c2295281Em3.a = true;
                throw null;
            }
        } else {
            C2295281Em3 c2295281Em32 = C2214591BfC.LIZIZ.get(i);
            if (c2295281Em32 != null) {
                new ALambdaS223S1100000_49(c2295281Em32, routeName, 7);
            }
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void push(String pageId, ReadableMap data, ReadableMap routeParams) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "push", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/ReadableMap;)V"}, pageId, data, routeParams)) {
            return;
        }
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(routeParams, "routeParams");
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        LynxNavigator.inst().navigate(pageId, routeParams.asHashMap());
        C2214591BfC.LIZJ.put(pageId, data);
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void replace(String pageName, ReadableMap data, ReadableMap routeParams) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/navigator/BDLynxNavigationModule", "replace", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/ReadableMap;)V"}, pageName, data, routeParams)) {
            return;
        }
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(routeParams, "routeParams");
        HashMap<String, List<C2295281Em3>> map = C2214591BfC.LIZ;
        Stack<C2295281Em3> stack = C2214591BfC.LIZIZ;
        int size = stack.size() - 1;
        LynxNavigator.inst().navigate(pageName, routeParams.asHashMap());
        C2214591BfC.LIZJ.put(pageName, data);
        C2295281Em3 c2295281Em3 = stack.get(size);
        if (c2295281Em3 == null) {
            lynxBridgeHook.hookReturn(null);
        } else {
            c2295281Em3.a = true;
            throw null;
        }
    }
}
