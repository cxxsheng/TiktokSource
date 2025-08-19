package com.bytedance.ies.ugc.aweme.dito.lynx;

import O.O;
import X.C16WM;
import X.C1906910zc6;
import X.C1906930zc8;
import X.C1910320zhb;
import X.C488301oU;
import X.C566190M2k;
import android.view.View;
import androidx.core.view.NestedScrollingChild;
import com.GlobalProxyLancet;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerViewV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.LynxContextModule;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS48S0310000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoLynxNativeModule extends LynxContextModule {
    public static final C1906910zc6 Companion = new Object() { // from class: X.0zc6
    };

    public final DitoViewModel getDitoViewModel() {
        DitoViewModel ditoViewModel;
        Object obj = this.mParam;
        if ((obj instanceof DitoViewModel) && (ditoViewModel = (DitoViewModel) obj) != null) {
            return ditoViewModel;
        }
        View lynxView = this.mLynxContext.getLynxView();
        Intrinsics.checkNotNull(lynxView, "null cannot be cast to non-null type android.view.View");
        while (lynxView != null) {
            if (lynxView instanceof BaseDitoView) {
                BaseDitoView baseDitoView = (BaseDitoView) lynxView;
                if (baseDitoView.ditoViewModel == null) {
                    return null;
                }
                return baseDitoView.getDitoViewModel();
            }
            Object parent = lynxView.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            lynxView = (View) parent;
        }
        return null;
    }

    public final C1910320zhb getTreeNode() {
        View lynxView = this.mLynxContext.getLynxView();
        Intrinsics.checkNotNull(lynxView, "null cannot be cast to non-null type android.view.View");
        while (lynxView != null) {
            if (lynxView instanceof BaseDitoView) {
                BaseDitoModel model = ((BaseDitoView) lynxView).getModel();
                if (model == null) {
                    return null;
                }
                return model.LIZIZ;
            }
            Object parent = lynxView.getParent();
            if (parent instanceof View) {
                lynxView = (View) parent;
            } else {
                lynxView = null;
            }
        }
        return null;
    }

    @LynxMethod
    public final WritableMap getDitoHalfContainerParams() {
        DitoViewModel ditoViewModel;
        DitoFragment ditoFragment;
        DitoViewModel ditoViewModel2;
        LayoutTypology value;
        int i;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "getDitoHalfContainerParams", "()Lcom/lynx/react/bridge/WritableMap;"}, new Object[0])) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        DitoViewModel ditoViewModel3 = getDitoViewModel();
        int i2 = 1;
        if (ditoViewModel3 == null || !ditoViewModel3.LJIIIIZZ() || 1 == 0 ? !((ditoViewModel = getDitoViewModel()) == null || (ditoFragment = ditoViewModel.a) == null || !ditoFragment.GV()) : !((ditoViewModel2 = getDitoViewModel()) == null || (value = ditoViewModel2.a.OV().LJJJJL().getValue()) == null || (i = C1906930zc8.LIZ[value.ordinal()]) == 1 || i != 2)) {
            i2 = 2;
        }
        javaOnlyMap.putInt("halfContainerType", i2);
        lynxBridgeHook.hookReturn(javaOnlyMap);
        return javaOnlyMap;
    }

    @LynxMethod
    public final WritableMap getPageInfo() {
        Map<String, Object> mapEmptyMap;
        DitoPageInfo ditoPageInfo;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "getPageInfo", "()Lcom/lynx/react/bridge/WritableMap;"}, new Object[0])) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("code", 1);
        DitoViewModel ditoViewModel = getDitoViewModel();
        if (ditoViewModel == null || (ditoPageInfo = ditoViewModel.f) == null || (mapEmptyMap = C488301oU.LIZLLL(ditoPageInfo)) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        javaOnlyMap.put("data", mapEmptyMap);
        lynxBridgeHook.hookReturn(javaOnlyMap);
        return javaOnlyMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoLynxNativeModule(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxMethod
    public final void asyncGetContainerBoundingRect(Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "asyncGetContainerBoundingRect", "(Lcom/lynx/react/bridge/Callback;)V"}, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS562S0200000_37(this, callback, 41));
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void asyncGetContainerBoundingRectToWindow(Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "asyncGetContainerBoundingRectToWindow", "(Lcom/lynx/react/bridge/Callback;)V"}, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS562S0200000_37(this, callback, 42));
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void getParentNodeData(Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "getParentNodeData", "(Lcom/lynx/react/bridge/Callback;)V"}, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getParentNodeDataWithKey(null, callback);
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final WritableMap enableDitoBodyListScroll(boolean z) {
        String nodeTag;
        NestedScrollingChild nestedScrollingChild;
        DitoFragment ditoFragment;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "enableDitoBodyListScroll", "(Z)Lcom/lynx/react/bridge/WritableMap;"}, Boolean.valueOf(z))) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        C1910320zhb treeNode = getTreeNode();
        C16WM c16wm = null;
        if (treeNode != null) {
            nodeTag = treeNode.LIZIZ;
        } else {
            nodeTag = null;
        }
        DitoViewModel ditoViewModel = getDitoViewModel();
        if (ditoViewModel != null && (ditoFragment = ditoViewModel.a) != null) {
            nestedScrollingChild = ditoFragment.l;
        } else {
            nestedScrollingChild = null;
        }
        if (nestedScrollingChild instanceof DitoNestedParentRecyclerViewV2) {
            c16wm = (C16WM) nestedScrollingChild;
        }
        if (c16wm != null && nodeTag != null && nodeTag.length() != 0) {
            Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
            c16wm.d.put(nodeTag, Boolean.valueOf(!z));
            javaOnlyMap.putInt("code", 1);
        } else {
            javaOnlyMap.putInt("code", 0);
        }
        lynxBridgeHook.hookReturn(javaOnlyMap);
        return javaOnlyMap;
    }

    @LynxMethod
    public final WritableMap enableDitoScroll(boolean z) {
        NestedScrollingChild nestedScrollingChild;
        DitoFragment ditoFragment;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "enableDitoScroll", "(Z)Lcom/lynx/react/bridge/WritableMap;"}, Boolean.valueOf(z))) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        DitoViewModel ditoViewModel = getDitoViewModel();
        C16WM c16wm = null;
        if (ditoViewModel != null && (ditoFragment = ditoViewModel.a) != null) {
            nestedScrollingChild = ditoFragment.l;
        } else {
            nestedScrollingChild = null;
        }
        if (nestedScrollingChild instanceof DitoNestedParentRecyclerViewV2) {
            c16wm = (C16WM) nestedScrollingChild;
        }
        if (c16wm != null) {
            c16wm.setEnableScroll(z);
            javaOnlyMap.putInt("code", 1);
        } else {
            javaOnlyMap.putInt("code", 0);
        }
        lynxBridgeHook.hookReturn(javaOnlyMap);
        return javaOnlyMap;
    }

    @LynxMethod
    public final WritableMap getNodeData(String str) {
        C1910320zhb treeNode;
        Map<String, Object> mapEmptyMap;
        DitoViewModel ditoViewModel;
        Map<String, C1910320zhb> map;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "getNodeData", "(Ljava/lang/String;)Lcom/lynx/react/bridge/WritableMap;"}, str)) {
            return new JavaOnlyMap();
        }
        if (str == null || (ditoViewModel = getDitoViewModel()) == null || (map = ditoViewModel.q) == null || (treeNode = (C1910320zhb) ((LinkedHashMap) map).get(str)) == null) {
            treeNode = getTreeNode();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (treeNode == null) {
            javaOnlyMap.putInt("code", 0);
            javaOnlyMap.putString("msg", O.C("nodeTag ", str, " not found"));
            lynxBridgeHook.hookReturn(javaOnlyMap);
            return javaOnlyMap;
        }
        javaOnlyMap.putInt("code", 1);
        DitoNode ditoNode = treeNode.LIZ;
        if (ditoNode == null || (mapEmptyMap = C488301oU.LIZLLL(ditoNode)) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        javaOnlyMap.put("data", mapEmptyMap);
        lynxBridgeHook.hookReturn(javaOnlyMap);
        return javaOnlyMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca  */
    @com.lynx.jsbridge.LynxMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.lynx.react.bridge.WritableMap getDitoContainerSize(java.lang.String r15) {
        /*
            r14 = this;
            com.bytedance.ies.security.lancet.lynx.LynxBridgeHook r5 = com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.INSTANCE
            android.content.Context r3 = r14.mContext
            java.lang.String r2 = "(Ljava/lang/String;)Lcom/lynx/react/bridge/WritableMap;"
            java.lang.String r1 = "com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule"
            java.lang.String r0 = "getDitoContainerSize"
            java.lang.String[] r2 = new java.lang.String[]{r1, r0, r2}
            r10 = 1
            java.lang.Object[] r1 = new java.lang.Object[r10]
            r0 = 0
            r1[r0] = r15
            boolean r0 = r5.hookParams(r3, r2, r1)
            if (r0 == 0) goto L20
            com.lynx.react.bridge.JavaOnlyMap r0 = new com.lynx.react.bridge.JavaOnlyMap
            r0.<init>()
            return r0
        L20:
            java.lang.String r0 = "containerType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.lynx.react.bridge.JavaOnlyMap r4 = new com.lynx.react.bridge.JavaOnlyMap
            r4.<init>()
            java.lang.String r12 = "width"
            r0 = -1
            r4.putInt(r12, r0)
            java.lang.String r1 = "height"
            r4.putInt(r1, r0)
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r9 = r14.getDitoViewModel()
            java.lang.String r3 = "msg"
            java.lang.String r8 = " no match view container"
            java.lang.String r7 = "getDitoContainerSize: "
            java.lang.String r6 = "DitoLynxContextModel"
            java.lang.String r2 = "code"
            if (r9 == 0) goto Lca
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r9.a
            kotlin.Lazy r0 = r0.I
            java.lang.Object r13 = r0.getValue()
            java.util.Map r13 = (java.util.Map) r13
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r9.a
            android.view.View r11 = r0.getView()
            java.lang.String r0 = "page"
            r13.put(r0, r11)
            java.lang.Object r11 = r13.get(r15)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L87
            int r0 = r11.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C566190M2k.LIZ(r0, r10)
            r4.putInt(r12, r0)
            int r0 = r11.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C566190M2k.LIZ(r0, r10)
            r4.putInt(r1, r0)
            r4.putInt(r2, r10)
        L83:
            r5.hookReturn(r4)
            return r4
        L87:
            X.0zrq r1 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r7)
            r0.append(r15)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r1.e(r6, r0)
            r0 = 0
            r4.putInt(r2, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "not contains this container:"
            r1.<init>(r0)
            r1.append(r15)
            java.lang.String r0 = ",only contains:"
            r1.append(r0)
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r9.a
            kotlin.Lazy r0 = r0.I
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.keySet()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.putString(r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L83
        Lca:
            X.0zrq r1 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r7)
            r0.append(r15)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r1.e(r6, r0)
            r0 = 0
            r4.putInt(r2, r0)
            java.lang.String r0 = "not attach to dito target"
            r4.putString(r3, r0)
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxNativeModule.getDitoContainerSize(java.lang.String):com.lynx.react.bridge.WritableMap");
    }

    @LynxMethod
    public final void getParentNodeDataWithKey(ReadableArray readableArray, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "getParentNodeDataWithKey", "(Lcom/lynx/react/bridge/ReadableArray;Lcom/lynx/react/bridge/Callback;)V"}, readableArray, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS311S0300000_37(readableArray, this, callback, 6));
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public final void changeLynxThreadMode(boolean z, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/dito/lynx/DitoLynxNativeModule", "changeLynxThreadMode", "(ZLcom/lynx/react/bridge/Callback;)V"}, Boolean.valueOf(z), callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        LynxView lynxView = this.mLynxContext.getLynxView();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (lynxView == null) {
            javaOnlyMap.putInt("code", 0);
            javaOnlyMap.putString("msg", "lynxview is null");
            callback.invoke(javaOnlyMap);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS48S0310000_37(z, lynxView, javaOnlyMap, callback, 1));
        lynxBridgeHook.hookReturn(null);
    }

    private final void getRelativePosition(View view, View view2, int[] iArr) {
        View view3;
        if (view != null && !Intrinsics.areEqual(view, view2)) {
            iArr[0] = iArr[0] + view.getLeft();
            iArr[1] = iArr[1] + view.getTop();
            if (view2 != null && view.getParent() != null && !Intrinsics.areEqual(view.getParent(), view2)) {
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view3 = (View) parent;
                } else {
                    view3 = null;
                }
                getRelativePosition(view3, view2, iArr);
            }
        }
    }

    private final WritableMap getContainerBoundingRectOnParent(View view, View view2, boolean z) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        int[] iArr = new int[2];
        getRelativePosition(view, view2, iArr);
        javaOnlyMap.putInt("width", C566190M2k.LIZ(Integer.valueOf(view.getWidth()), z));
        javaOnlyMap.putInt("height", C566190M2k.LIZ(Integer.valueOf(view.getHeight()), z));
        javaOnlyMap.putInt("left", C566190M2k.LIZ(Integer.valueOf(iArr[0]), z));
        javaOnlyMap.putInt("top", C566190M2k.LIZ(Integer.valueOf(iArr[1]), z));
        javaOnlyMap.putInt("code", 1);
        return javaOnlyMap;
    }

    private final WritableMap getContainerBoundingRectOnScreen(String str, Map<String, ? extends View> map, JavaOnlyMap javaOnlyMap, boolean z) {
        if (getDitoViewModel() != null) {
            View view = map.get(str);
            if (view != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                javaOnlyMap.putInt("width", C566190M2k.LIZ(Integer.valueOf(view.getWidth()), z));
                javaOnlyMap.putInt("height", C566190M2k.LIZ(Integer.valueOf(view.getHeight()), z));
                javaOnlyMap.putInt("left", C566190M2k.LIZ(Integer.valueOf(iArr[0]), z));
                javaOnlyMap.putInt("top", C566190M2k.LIZ(Integer.valueOf(iArr[1]), z));
                javaOnlyMap.putInt("code", 1);
                return javaOnlyMap;
            }
            javaOnlyMap.putInt("code", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not contains this container:");
            sb.append(str);
            sb.append(",only contains:");
            sb.append(map.keySet());
            javaOnlyMap.putString("msg", StringBuilderCache.release(sb));
            return javaOnlyMap;
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.putInt("code", 0);
        javaOnlyMap2.putString("msg", "not attach to dito target");
        return javaOnlyMap2;
    }

    public static /* synthetic */ WritableMap getContainerBoundingRectOnParent$default(DitoLynxNativeModule ditoLynxNativeModule, View view, View view2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return ditoLynxNativeModule.getContainerBoundingRectOnParent(view, view2, z);
    }

    public static /* synthetic */ WritableMap getContainerBoundingRectOnScreen$default(DitoLynxNativeModule ditoLynxNativeModule, String str, Map map, JavaOnlyMap javaOnlyMap, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            javaOnlyMap = new JavaOnlyMap();
        }
        if ((i & 8) != 0) {
            z = true;
        }
        return ditoLynxNativeModule.getContainerBoundingRectOnScreen(str, map, javaOnlyMap, z);
    }
}
