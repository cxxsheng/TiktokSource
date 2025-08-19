package com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple;

import X.C1008860cFd;
import X.C1014910cPO;
import X.C964270b5i;
import X.C970500bFl;
import X.C970510bFm;
import X.C970520bFn;
import X.InterfaceC961690b1Y;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class SimpleTrace {
    public static final Map<String, InterfaceC961690b1Y> LIZ = new LinkedHashMap();
    public static final Map<Integer, WeakReference<Function0<Map<String, Object>>>> LIZIZ = new LinkedHashMap();
    public static InterfaceC961690b1Y LIZJ;
    public static C970510bFm LIZLLL;

    public static Map LIZ() {
        LinkedHashMap linkedHashMap;
        Map<String, Object> mapLIZ;
        boolean z;
        Map mapAsMutableMap = null;
        try {
            InterfaceC961690b1Y interfaceC961690b1Y = LIZJ;
            if (interfaceC961690b1Y != null && (mapLIZ = interfaceC961690b1Y.LIZ()) != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    if (entry.getValue() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = null;
            }
            mapAsMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap);
            return mapAsMutableMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.tracer.sim62.SimpleTrace", "getCommonTraceData", "java/lang/Exception", ProfileManager.VERSION);
            return mapAsMutableMap;
        }
    }

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null));
    }

    public static InterfaceC961690b1Y LIZJ(Object obj) {
        BcmRawChain bcmRawChainLJII;
        List<BcmRawChain.Item> list;
        if ((obj != null || (obj = BtmSDK.INSTANCE.getCurrentResumedPage()) != null || (obj = ActivityStack.getTopActivity()) != null) && (bcmRawChainLJII = C1008860cFd.LJII(5, 4, obj)) != null && (list = bcmRawChainLJII.getList()) != null) {
            if (list.size() >= 1) {
                list.remove(0);
            }
            BcmRawChain.Item item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (item != null) {
                return (InterfaceC961690b1Y) ((LinkedHashMap) LIZ).get(LIZIZ(item.getBtmShowId()));
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0bFm, com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback] */
    public static void LJ(Object obj, Function0 function0) {
        try {
            if (!C1014910cPO.LIZJ() || obj == null) {
                return;
            }
            if (function0 != null) {
                LIZIZ.put(Integer.valueOf(obj.hashCode()), new WeakReference<>(function0));
            }
            if (LIZLLL == null) {
                ?? r1 = new AbsBtmPageCallback() { // from class: X.0bFm
                    @Override // com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback, com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
                    public final void onPageCreated(Object obj2) {
                        super.onPageCreated(obj2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[开始创建新页面] ");
                        sb.append(obj2);
                        C970500bFl.LIZ(StringBuilderCache.release(sb));
                        SimpleTrace.LIZLLL(obj2, null);
                    }

                    @Override // com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback, com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
                    public final void onPageDestroyed(Object obj2) {
                        C964270b5i c964270b5i;
                        Map<String, Object> map;
                        InterfaceC961690b1Y interfaceC961690b1YLIZJ = SimpleTrace.LIZJ(obj2);
                        SimpleTrace.LIZJ = interfaceC961690b1YLIZJ;
                        if ((interfaceC961690b1YLIZJ instanceof C964270b5i) && (c964270b5i = (C964270b5i) interfaceC961690b1YLIZJ) != null && (map = c964270b5i.LIZLLL) != null) {
                            ((LinkedHashMap) map).clear();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[页面关闭] topStack: ");
                        sb.append(SimpleTrace.LIZJ);
                        sb.append(" ==> page: ");
                        sb.append(obj2);
                        C970500bFl.LIZ(StringBuilderCache.release(sb));
                        ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.0bFk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C964270b5i c964270b5i2;
                                WeakReference<Object> weakReference;
                                Iterator it = ((LinkedHashMap) SimpleTrace.LIZ).entrySet().iterator();
                                while (it.hasNext()) {
                                    Object value = ((Map.Entry) it.next()).getValue();
                                    if (!(value instanceof C964270b5i) || (c964270b5i2 = (C964270b5i) value) == null || (weakReference = c964270b5i2.LIZ) == null || weakReference.get() == null) {
                                        it.remove();
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[缓存清理] 页面销毁，刷新缓存 ===> iSourceManager: ");
                                sb2.append(SimpleTrace.LIZ);
                                C970500bFl.LIZ(StringBuilderCache.release(sb2));
                            }
                        });
                    }
                };
                LIZLLL = r1;
                BtmSDK.INSTANCE.registerBtmPageCallback(r1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.tracer.sim62.SimpleTrace", "reg", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(Activity activity, C970520bFn params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1014910cPO.LIZJ()) {
            try {
                LJI(activity, new ALambdaS854S0100000_23(activity, 24), params, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.tracer.sim62.SimpleTrace", "updateTraceParams", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateTraceParams error: ");
                sb.append(e.getMessage());
                C970500bFl.LIZ(StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJIIIIZZ(Fragment fragment, C970520bFn params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1014910cPO.LIZJ()) {
            try {
                LJI(fragment, new ALambdaS854S0100000_23(fragment, 23), params, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.tracer.sim62.SimpleTrace", "updateTraceParams", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateTraceParams error: ");
                sb.append(e.getMessage());
                C970500bFl.LIZ(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r5 == null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C964270b5i LIZLLL(java.lang.Object r4, java.lang.String r5) {
        /*
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            if (r5 != 0) goto L53
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto L21
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r0 = X.C1008860cFd.LJIIJ(r4)
            com.bytedance.android.btm.api.model.BtmPageInfo r0 = r1.getBtmPageInfo(r0)
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getBtmShowId()
            java.lang.String r5 = LIZIZ(r0)
        L1e:
            if (r5 != 0) goto L53
        L20:
            return r2
        L21:
            boolean r0 = r4 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L3a
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r0 = X.C1008860cFd.LJIIJ(r4)
            com.bytedance.android.btm.api.model.BtmPageInfo r0 = r1.getBtmPageInfo(r0)
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getBtmShowId()
            java.lang.String r5 = LIZIZ(r0)
            goto L1e
        L3a:
            boolean r0 = r4 instanceof android.view.View
            if (r0 == 0) goto L20
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r0 = X.C1008860cFd.LJIIJ(r4)
            com.bytedance.android.btm.api.model.BtmPageInfo r0 = r1.getBtmPageInfo(r0)
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getBtmShowId()
            java.lang.String r5 = LIZIZ(r0)
            goto L1e
        L53:
            java.util.Map<java.lang.String, X.0b1Y> r3 = com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace.LIZ
            boolean r0 = r3.containsKey(r5)
            if (r0 != 0) goto Lc2
            java.util.Map<java.lang.Integer, java.lang.ref.WeakReference<kotlin.jvm.functions.Function0<java.util.Map<java.lang.String, java.lang.Object>>>> r1 = com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace.LIZIZ
            int r0 = r4.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r1.remove(r0)
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            X.0b5i r2 = new X.0b5i
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            r2.<init>(r0, r1)
            X.0b1Y r0 = LIZJ(r4)
            if (r0 == 0) goto L81
            java.util.Map r0 = r0.LIZ()
            if (r0 != 0) goto L86
        L81:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L86:
            r2.LIZJ = r0
            r3.put(r5, r2)
            com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace.LIZJ = r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[缓存插入] 页面注册 ===> topStackSourceCache: "
            r1.append(r0)
            X.0b1Y r0 = com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace.LIZJ
            r1.append(r0)
            java.lang.String r0 = "。===> last: "
            r1.append(r0)
            X.0b1Y r0 = LIZJ(r4)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C970500bFl.LIZ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[缓存插入] 页面注册结果 ===> iSourceManager: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C970500bFl.LIZ(r0)
            return r2
        Lc2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace.LIZLLL(java.lang.Object, java.lang.String):X.0b5i");
    }

    public static void LJFF(View view, C970520bFn c970520bFn, int i) {
        if (!C1014910cPO.LIZJ()) {
            return;
        }
        try {
            LJI(view, new ALambdaS854S0100000_23(view, 22), c970520bFn, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.tracer.sim62.SimpleTrace", "updateTraceParams", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTraceParams error: ");
            sb.append(e.getMessage());
            C970500bFl.LIZ(StringBuilderCache.release(sb));
        }
    }

    public static void LJI(Object obj, Function0 function0, C970520bFn c970520bFn, int i) {
        String str;
        C964270b5i c964270b5i;
        String string;
        Map<String, Object> mapLIZ;
        if ((!c970520bFn.LIZ.isEmpty() || !c970520bFn.LIZIZ.isEmpty()) && (str = (String) function0.invoke()) != null && str.length() != 0) {
            Map<String, InterfaceC961690b1Y> map = LIZ;
            Object objLIZLLL = (InterfaceC961690b1Y) ((LinkedHashMap) map).get(str);
            if (objLIZLLL == null) {
                objLIZLLL = LIZLLL(obj, str);
            }
            String string2 = null;
            if (objLIZLLL instanceof C964270b5i) {
                c964270b5i = (C964270b5i) objLIZLLL;
                if (c964270b5i != null) {
                    if (i != 0) {
                        if (i == 1) {
                            c964270b5i.LIZLLL.putAll(c970520bFn.LIZ);
                            c964270b5i.LIZLLL.putAll(c970520bFn.LIZIZ);
                        }
                    } else {
                        c964270b5i.LJ.putAll(c970520bFn.LIZ);
                        c964270b5i.LJ.putAll(c970520bFn.LIZIZ);
                    }
                }
            } else {
                c964270b5i = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[数据更新] uuid: ");
            sb.append(str);
            sb.append(" ===> iSourceManager: ");
            sb.append(map);
            sb.append(" === ");
            sb.append(c970520bFn);
            C970500bFl.LIZ(StringBuilderCache.release(sb));
            Pair[] pairArr = new Pair[2];
            if (c964270b5i != null) {
                string = c964270b5i.LIZ().toString();
            } else {
                string = null;
            }
            pairArr[0] = TuplesKt.to("current_update_host", string);
            InterfaceC961690b1Y interfaceC961690b1Y = LIZJ;
            if (interfaceC961690b1Y != null && (mapLIZ = interfaceC961690b1Y.LIZ()) != null) {
                string2 = mapLIZ.toString();
            }
            pairArr[1] = TuplesKt.to("top_host_params", string2);
            final Map extra = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(extra, "extra");
            ThreadUtils.LIZJ(0L, new Runnable() { // from class: X.01ah
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "update_trace_params";

                @Override // java.lang.Runnable
                public final void run() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("node_info", this.a);
                    linkedHashMap.putAll(extra);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("life_btm_trace_log", linkedHashMap, "com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.TraceLogger", "com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.TraceLogger$mob$1", "run", "()V", "0");
                }
            });
        }
    }
}
