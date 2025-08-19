package com.bytedance.ies.ugc.aweme.evil.view.holder;

import X.AbstractC1868520ycB;
import X.C02OR;
import X.C1868540ycD;
import X.C1870720yfj;
import X.C1871300ygf;
import X.InterfaceC1870790yfq;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.annotation.CallFromDsl;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class NodeHolder {
    public String LIZ;
    public C1868540ycD LIZIZ;
    public final YogaNode LIZJ;
    public final Map<String, String> LIZLLL;
    public final HashMap<InterfaceC1870790yfq<?>, MethodType> LJ;
    public NodeHolder LJFF;
    public final List<NodeHolder> LJI;
    public final Map<String, Function0<Unit>> LJII;
    public final Lazy LJIIIIZZ;
    public final Context LJIIIZ;

    public enum MethodType {
        STATIC,
        DYNAMIC
    }

    public void LJ() {
    }

    public void LJI() {
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public void LJIIIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public void LJIIL(NodeHolder childViewHolder, EvilStretchNode stretchNode) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        Intrinsics.checkNotNullParameter(stretchNode, "stretchNode");
    }

    public void LJIILIIL() {
    }

    public Object LJIJJLI() {
        return null;
    }

    public View LJIL() {
        return null;
    }

    public final C1868540ycD LJFF() {
        C1868540ycD c1868540ycD = this.LIZIZ;
        if (c1868540ycD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadContext");
        }
        return c1868540ycD;
    }

    public final void LJIILL() {
        Function0 function0 = (Function0) ((LinkedHashMap) this.LJII).get("onCompleteShow");
        if (function0 != null) {
            function0.invoke();
        }
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            ((NodeHolder) it.next()).LJIILL();
        }
    }

    public final void LJIILLIIL() {
        Function0 function0 = (Function0) ((LinkedHashMap) this.LJII).get("onHide");
        if (function0 != null) {
            function0.invoke();
        }
        LJIIJJI();
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            ((NodeHolder) it.next()).LJIILLIIL();
        }
    }

    public final void LJIIZILJ() {
        Function0 function0 = (Function0) ((LinkedHashMap) this.LJII).get("onShow");
        if (function0 != null) {
            function0.invoke();
        }
        LJIILIIL();
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            ((NodeHolder) it.next()).LJIIZILJ();
        }
    }

    public final void LJJ() {
        LJIIJ();
        ((ArrayList) this.LJI).clear();
        ((LinkedHashMap) this.LJII).clear();
        YogaNode yogaNode = this.LIZJ;
        if (yogaNode != null) {
            while (yogaNode.getChildCount() != 0) {
                yogaNode.removeChildAt(0);
            }
            yogaNode.setMeasureFunction(new C1871300ygf());
        }
    }

    public final Map<String, Method> LIZLLL() {
        Object obj;
        AFLambdaS389S0000000_31 transformMethodName = AFLambdaS389S0000000_31.get$arr$(38);
        Intrinsics.checkNotNullParameter(this, "obj");
        Intrinsics.checkNotNullParameter(transformMethodName, "transformMethodName");
        try {
            Map<Class<Object>, Map<String, Method>> map = C02OR.LIZ;
            Map map2 = (Map) ((LinkedHashMap) map).get(getClass());
            Map map3 = map2;
            if (map2 == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Method[] methods = getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "obj.javaClass.methods");
                linkedHashMap.putAll(C02OR.LIZ(methods, CallFromDsl.class, transformMethodName));
                Method[] declaredMethods = getClass().getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "obj.javaClass.declaredMethods");
                linkedHashMap.putAll(C02OR.LIZ(declaredMethods, CallFromDsl.class, transformMethodName));
                map.put(getClass(), linkedHashMap);
                map3 = linkedHashMap;
            }
            Result.m1866constructorimpl(map3);
            obj = map3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.ut.MethodUtils", "collectMethods", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (Map) obj2;
    }

    @CallFromDsl(methodName = "getBounds")
    public final Map<String, Integer> getBoundsInDsl() {
        View viewLJIL = LJIL();
        if (viewLJIL != null) {
            Context context = viewLJIL.getContext();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            float f = LJII(viewLJIL).left;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            linkedHashMap.put("left", Integer.valueOf(LJIJ(f, context)));
            linkedHashMap.put("top", Integer.valueOf(LJIJ(r4.top, context)));
            linkedHashMap.put("right", Integer.valueOf(LJIJ(r4.right, context)));
            linkedHashMap.put("bottom", Integer.valueOf(LJIJ(r4.bottom, context)));
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    @CallFromDsl(methodName = "getBoundingRectToWindow")
    public final Map<String, Integer> getBoundingRectToWindow() {
        View viewLJIL = LJIL();
        if (viewLJIL != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJIL, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = viewLJIL.getWidth();
            int height = viewLJIL.getHeight();
            int i3 = i + width;
            int i4 = i2 + height;
            Context context = viewLJIL.getContext();
            if (context != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("left", Integer.valueOf(LJIJI(i, context)));
                linkedHashMap.put("top", Integer.valueOf(LJIJI(i2, context)));
                linkedHashMap.put("right", Integer.valueOf(LJIJI(i3, context)));
                linkedHashMap.put("bottom", Integer.valueOf(LJIJI(i4, context)));
                linkedHashMap.put("width", Integer.valueOf(LJIJI(width, context)));
                linkedHashMap.put("height", Integer.valueOf(LJIJI(height, context)));
                return linkedHashMap;
            }
            return new LinkedHashMap();
        }
        return new LinkedHashMap();
    }

    public void LIZJ(C1868540ycD loadContext) {
        Intrinsics.checkNotNullParameter(loadContext, "loadContext");
        this.LIZIZ = loadContext;
    }

    public void LIZIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        childViewHolder.LJFF = this;
        ((ArrayList) this.LJI).add(childViewHolder);
    }

    public void LIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        YogaNode yogaNode = this.LIZJ;
        YogaNode yogaNode2 = childViewHolder.LIZJ;
        if (yogaNode != null && yogaNode2 != null) {
            yogaNode.setMeasureFunction(null);
            yogaNode.addChildAt(yogaNode2, yogaNode.getChildCount());
        }
    }

    public static Rect LJII(View view) {
        int scrollX;
        if (view != null) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
            if (view instanceof EvilView) {
                return new Rect(0, 0, view.getWidth(), view.getHeight());
            }
            Object parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            View view2 = (View) parent;
            Rect rectLJII = LJII(view2);
            int i = rectLJII.left;
            int x = (int) view.getX();
            if (view2 != null) {
                scrollX = view2.getScrollX();
            } else {
                scrollX = 0;
            }
            rectLJII.left = i + (x - scrollX);
            int i2 = rectLJII.top;
            int y = (int) view.getY();
            if (view2 != null) {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2);
            }
            rectLJII.top = i2 + (y - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            rectLJII.right = rectLJII.left + view.getWidth();
            rectLJII.bottom = rectLJII.top + view.getHeight();
            return rectLJII;
        }
        return new Rect();
    }

    public final void LJIJJ(String name, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJII.put(name, action);
    }

    public static int LJIJ(float f, Context context) {
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        return (int) ((f / resources.getDisplayMetrics().density) + 0.5f);
    }

    public static int LJIJI(int i, Context context) {
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        return (int) ((i / resources.getDisplayMetrics().density) + 0.5f);
    }

    public NodeHolder(Context context, AbstractC1868520ycB widget) {
        YogaNode yogaNodeLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIIIZ = context;
        this.LIZ = "";
        if (widget.LIZJ()) {
            yogaNodeLIZ = C1870720yfj.LIZ();
        } else {
            yogaNodeLIZ = null;
        }
        this.LIZJ = yogaNodeLIZ;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new HashMap<>();
        this.LJI = new ArrayList();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(139));
    }

    public void LJIILJJIL(C1868540ycD loadConfig, EvilStretchNode node, Card card) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(card, "card");
        YogaNode yogaNode = this.LIZJ;
        if (yogaNode != null) {
            yogaNode.setData(new WeakReference(this));
        }
    }
}
