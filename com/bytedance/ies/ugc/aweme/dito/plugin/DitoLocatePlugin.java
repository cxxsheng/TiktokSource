package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C1909810zgm;
import X.C1911510zjW;
import X.C1911930zkC;
import X.C1911940zkD;
import X.C1911970zkG;
import X.C1915920zqd;
import X.C1917470zt8;
import X.C1917650ztQ;
import X.InterfaceC1912050zkO;
import Y.AObjectS18S0200100_4;
import Y.AObjectS6S1210000_37;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes32.dex */
public class DitoLocatePlugin extends AbsDitoLifeCyclePlugin implements InterfaceC1912050zkO {
    public float d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "dito_locate_plugin";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) {
        Map mutableMap;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.name(), "top_model")) {
            Map<String, Object> mapParams = event.params();
            if (mapParams != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(mapParams);
            } else {
                mutableMap = null;
            }
            C1911940zkD action = C1911930zkC.LIZ("top_model", mutableMap);
            DitoViewModel ditoViewModelLJ = LJ();
            ditoViewModelLJ.getClass();
            Intrinsics.checkNotNullParameter(action, "action");
            ditoViewModelLJ.i.LIZJ(action);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().i.LIZIZ("dito_ak_locate", this);
        LJ().i.LIZIZ("dito_ak_monitor_move_top", this);
        LJ().i.LIZIZ("dito_ak_monitor_move_top_sub_view", this);
        LJ().i.LIZIZ("dito_ak_open_monitor_navbar_change", this);
        LJ().i.LIZIZ("dito_ak_add_shadow_in_header", this);
        LJ().i.LIZIZ("nav_bar_alpha_change", this);
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().i.LIZ("dito_ak_locate", this);
        LJ().i.LIZ("dito_ak_monitor_move_top", this);
        LJ().i.LIZ("dito_ak_monitor_move_top_sub_view", this);
        LJ().i.LIZ("dito_ak_open_monitor_navbar_change", this);
        LJ().i.LIZ("dito_ak_add_shadow_in_header", this);
        LJ().i.LIZ("nav_bar_alpha_change", this);
        EventBus.getDefault().register(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1912050zkO
    public final boolean LJJIIZ(final DitoViewModel viewModel, final C1911940zkD ditoAction) {
        BaseDitoView baseDitoViewLJII;
        Number number;
        Object obj;
        Object obj2;
        boolean zBooleanValue;
        long jLongValue;
        Long l;
        Boolean bool;
        Boolean bool2;
        boolean zBooleanValue2;
        Boolean bool3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        String type = ditoAction.LIZ.getType();
        if (type != null) {
            final String str = null;
            Object obj3 = null;
            Object obj4 = null;
            Object obj5 = null;
            switch (type.hashCode()) {
                case -1422960164:
                    if (type.equals("dito_ak_add_shadow_in_header")) {
                        viewModel.i.LIZJ(new C1911940zkD(new DitoActionModel("add_shadow_below_head", null, null), null, null));
                        return true;
                    }
                    break;
                case -1168394936:
                    if (type.equals("dito_ak_locate")) {
                        Map<String, Object> params = ditoAction.LIZ.getParams();
                        if (params != null) {
                            obj = params.get("anchorToPageTop");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof Boolean) && (bool2 = (Boolean) obj) != null && bool2.booleanValue()) {
                            LJ().g.LJJJJLL().observe(LJ().a, new AObjectS6S1210000_37(ditoAction.LJ, "", this, 0));
                            C1915920zqd<C1911510zjW> c1915920zqdLIZLLL = LJ().g.LIZLLL();
                            Map<String, Object> params2 = ditoAction.LIZ.getParams();
                            if (params2 != null) {
                                obj3 = params2.get("animated");
                            }
                            if ((obj3 instanceof Boolean) && (bool3 = (Boolean) obj3) != null) {
                                zBooleanValue2 = bool3.booleanValue();
                            } else {
                                zBooleanValue2 = true;
                            }
                            c1915920zqdLIZLLL.setValue(new C1911510zjW(zBooleanValue2, 1));
                            return true;
                        }
                        Map<String, Object> params3 = ditoAction.LIZ.getParams();
                        if (params3 != null) {
                            obj2 = params3.get("needToExpandedState");
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (params3 != null) {
                            obj4 = params3.get("delayLocateMillisecond");
                        }
                        if ((obj4 instanceof Long) && (l = (Long) obj4) != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 20;
                        }
                        DitoViewModel ditoViewModelLJ = LJ();
                        ALambdaS311S0300000_37 aLambdaS311S0300000_37 = new ALambdaS311S0300000_37((Map) params3, (Map<String, Object>) this, (DitoLocatePlugin) ditoAction, (C1911940zkD) 7);
                        if (ditoViewModelLJ.a.ZV().LJ.LIZ == 1) {
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ditoViewModelLJ.a.dW();
                            if (abstractInteractBehaviorDW != null) {
                                int i = abstractInteractBehaviorDW.c;
                                if (i == 7) {
                                    aLambdaS311S0300000_37.invoke();
                                    return true;
                                }
                                if (i == 1 || i == 3 || i == 6 || (i == 4 && zBooleanValue)) {
                                    ditoViewModelLJ.g.LJJJJ().observe(ditoViewModelLJ.a, new AObjectS18S0200100_4(ditoViewModelLJ, jLongValue, aLambdaS311S0300000_37, 0));
                                    abstractInteractBehaviorDW.LJIIIZ();
                                    return true;
                                }
                            }
                        } else if (ditoViewModelLJ.a.ZV().LJ.LIZ == 2) {
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW2 = ditoViewModelLJ.a.dW();
                            if (abstractInteractBehaviorDW2 != null) {
                                abstractInteractBehaviorDW2.LJIIIZ();
                                aLambdaS311S0300000_37.invoke();
                                return true;
                            }
                        } else {
                            aLambdaS311S0300000_37.invoke();
                            return true;
                        }
                    }
                    break;
                case -289348287:
                    if (type.equals("dito_ak_monitor_move_top_sub_view")) {
                        viewModel.g.LJJJJLI().observe(viewModel.a, new Observer<C1909810zgm>(viewModel, ditoAction) { // from class: X.0zji
                            public static final List<String> e = CollectionsKt__CollectionsKt.emptyList();
                            public final DitoViewModel a;
                            public final C1911940zkD b;
                            public C1911650zjk c;
                            public final Map<C1910320zhb, List<String>> d;

                            /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
                            @Override // androidx.lifecycle.Observer
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onChanged(java.lang.Object r15) {
                                /*
                                    Method dump skipped, instructions count: 482
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1911630zji.onChanged(java.lang.Object):void");
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                Map map;
                                Object obj6;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                Intrinsics.checkNotNullParameter(ditoAction, "params");
                                this.a = viewModel;
                                this.b = ditoAction;
                                this.c = new C1911650zjk("", null);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                this.d = linkedHashMap;
                                linkedHashMap.clear();
                                Map<String, Object> params4 = ditoAction.LIZ.getParams();
                                Object obj7 = params4 != null ? params4.get("subViewIdMap") : null;
                                if ((obj7 instanceof Map) && (map = (Map) obj7) != null) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        if ((key instanceof String) && (value instanceof List) && (obj6 = ((LinkedHashMap) this.a.q).get(key)) != null) {
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj8 : (Iterable) value) {
                                                if (obj8 instanceof String) {
                                                    arrayList.add(obj8);
                                                }
                                            }
                                            this.d.put(obj6, arrayList);
                                        }
                                    }
                                }
                            }

                            public final void LIZ(String str2, List list, String str3, Function1 function1) {
                                if (Intrinsics.areEqual(this.c.LIZ, str3) && Intrinsics.areEqual(this.c.LIZIZ, list)) {
                                    return;
                                }
                                this.c = new C1911650zjk(str3, list);
                                int iHashCode = 0;
                                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("nodeTag", str3), TuplesKt.to("subViewIdList", list));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("notifyMoveTop nodeTag = ");
                                sb.append(str3);
                                sb.append(", subViewIdList = ");
                                sb.append(list);
                                sb.append(", callBack:");
                                if (function1 != null) {
                                    iHashCode = function1.hashCode();
                                }
                                sb.append(iHashCode);
                                StringBuilderCache.release(sb);
                                if (function1 != null) {
                                    function1.invoke(C1917470zt8.LIZIZ(str2, mapMutableMapOf));
                                }
                            }
                        });
                        return true;
                    }
                    break;
                case -95035486:
                    if (type.equals("dito_ak_monitor_move_top")) {
                        viewModel.g.LJJJJLI().observe(viewModel.a, new Observer<C1909810zgm>(viewModel, ditoAction) { // from class: X.0zjg
                            public final DitoViewModel a;
                            public final C1911940zkD b;
                            public String c;
                            public String d;
                            public final List<C1910320zhb> e;

                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Object obj6) {
                                int iFindFirstVisibleItemPosition;
                                int iMax;
                                String type2;
                                FrameLayout frameLayoutRV;
                                RecyclerView recyclerViewLIZ = C1911460zjR.LIZ(this.a.a);
                                if (recyclerViewLIZ != null) {
                                    RecyclerView.LayoutManager layoutManager = recyclerViewLIZ.getLayoutManager();
                                    if (layoutManager instanceof LinearLayoutManager) {
                                        iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                                    } else {
                                        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                                            return;
                                        }
                                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                                        int spanCount = staggeredGridLayoutManager.getSpanCount();
                                        int[] iArr = new int[spanCount];
                                        staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                                        iFindFirstVisibleItemPosition = iArr[0];
                                        for (int i2 = 0; i2 < spanCount; i2++) {
                                            int i3 = iArr[i2];
                                            if (i3 < iFindFirstVisibleItemPosition) {
                                                iFindFirstVisibleItemPosition = i3;
                                            }
                                        }
                                    }
                                    if (iFindFirstVisibleItemPosition >= 0) {
                                        DitoFragment ditoFragment = this.a.a;
                                        if (ditoFragment.h && (frameLayoutRV = ditoFragment.RV()) != null && frameLayoutRV.getChildCount() > 0) {
                                            View childAt = frameLayoutRV.getChildAt(0);
                                            iMax = childAt.getHeight();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("headFloatContainer.height = ");
                                            sb.append(childAt.getHeight());
                                            StringBuilderCache.release(sb);
                                        } else {
                                            iMax = 0;
                                        }
                                        DitoStickLayout ditoStickLayoutLIZIZ = C1911460zjR.LIZIZ(this.a.a);
                                        if (ditoStickLayoutLIZIZ != null && ditoStickLayoutLIZIZ.getChildCount() > 0) {
                                            int alwaysVisibleRectBottom = ditoStickLayoutLIZIZ.getAlwaysVisibleRectBottom();
                                            iMax = Math.max(iMax, alwaysVisibleRectBottom);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("stickContainerVisibleBottom = ");
                                            sb2.append(alwaysVisibleRectBottom);
                                            StringBuilderCache.release(sb2);
                                        }
                                        if (iMax > 0 && layoutManager != null) {
                                            int childCount = layoutManager.getChildCount();
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 >= childCount) {
                                                    break;
                                                }
                                                int i5 = iFindFirstVisibleItemPosition + i4;
                                                View viewFindViewByPosition = layoutManager.findViewByPosition(i5);
                                                if (viewFindViewByPosition != null && viewFindViewByPosition.getBottom() > iMax) {
                                                    iFindFirstVisibleItemPosition = i5;
                                                    break;
                                                }
                                                i4++;
                                            }
                                        }
                                        List<BaseDitoModel<?>> list = this.a.a.JV().c;
                                        if (iFindFirstVisibleItemPosition >= 0) {
                                            ArrayList arrayList = (ArrayList) list;
                                            if (iFindFirstVisibleItemPosition < arrayList.size()) {
                                                BaseDitoModel baseDitoModel = (BaseDitoModel) arrayList.get(iFindFirstVisibleItemPosition);
                                                if (!Intrinsics.areEqual(baseDitoModel.LIZIZ.LIZIZ, this.c)) {
                                                    this.c = baseDitoModel.LIZIZ.LIZIZ;
                                                    Iterator it = ((ArrayList) this.e).iterator();
                                                    while (it.hasNext()) {
                                                        C1910320zhb c1910320zhb = (C1910320zhb) it.next();
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("it.nodeTag: ");
                                                        sb3.append(c1910320zhb.LIZIZ);
                                                        sb3.append(",type:");
                                                        DitoNode ditoNode = c1910320zhb.LIZ;
                                                        if (ditoNode != null) {
                                                            type2 = ditoNode.getType();
                                                        } else {
                                                            type2 = null;
                                                        }
                                                        sb3.append(type2);
                                                        StringBuilderCache.release(sb3);
                                                        String str2 = "";
                                                        if (Intrinsics.areEqual(c1910320zhb.LIZIZ, baseDitoModel.LIZIZ.LIZIZ)) {
                                                            String str3 = c1910320zhb.LIZIZ;
                                                            C1911940zkD c1911940zkD = this.b;
                                                            String str4 = c1911940zkD.LIZIZ;
                                                            if (str4 != null) {
                                                                str2 = str4;
                                                            }
                                                            LIZ(str3, str2, c1911940zkD.LJ);
                                                            return;
                                                        }
                                                        if (!c1910320zhb.LJIJI()) {
                                                            C1910320zhb c1910320zhb2 = (C1910320zhb) ((LinkedHashMap) this.a.q).get(baseDitoModel.LIZIZ.LIZIZ);
                                                            if (c1910320zhb2 != null && c1910320zhb2.LIZ(c1910320zhb)) {
                                                                String str5 = c1910320zhb.LIZIZ;
                                                                C1911940zkD c1911940zkD2 = this.b;
                                                                String str6 = c1911940zkD2.LIZIZ;
                                                                if (str6 != null) {
                                                                    str2 = str6;
                                                                }
                                                                LIZ(str5, str2, c1911940zkD2.LJ);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    this.d = null;
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        this.d = null;
                                    }
                                }
                            }

                            {
                                List list;
                                Object obj6;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                Intrinsics.checkNotNullParameter(ditoAction, "params");
                                this.a = viewModel;
                                this.b = ditoAction;
                                ArrayList arrayList = new ArrayList();
                                this.e = arrayList;
                                arrayList.clear();
                                Map<String, Object> params4 = ditoAction.LIZ.getParams();
                                Object obj7 = params4 != null ? params4.get("nodeTagList") : null;
                                if ((obj7 instanceof List) && (list = (List) obj7) != null) {
                                    int size = list.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        Object obj8 = list.get(i2);
                                        if ((obj8 instanceof String) && obj8 != null && (obj6 = ((LinkedHashMap) this.a.q).get(obj8)) != null) {
                                            ((ArrayList) this.e).add(obj6);
                                        }
                                    }
                                }
                            }

                            public final void LIZ(String str2, String str3, Function1<? super C1917650ztQ<Object>, Unit> function1) {
                                int iHashCode;
                                if (Intrinsics.areEqual(this.d, str2)) {
                                    return;
                                }
                                this.d = str2;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("nodeTagList", CollectionsKt__CollectionsJVMKt.listOf(str2));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("handleMonitorMoveTop do callBack:");
                                if (function1 != null) {
                                    iHashCode = function1.hashCode();
                                } else {
                                    iHashCode = 0;
                                }
                                sb.append(iHashCode);
                                StringBuilderCache.release(sb);
                                if (function1 != null) {
                                    function1.invoke(C1917470zt8.LIZIZ(str3, linkedHashMap));
                                }
                            }
                        });
                        return true;
                    }
                    break;
                case 1106425:
                    if (type.equals("nav_bar_alpha_change")) {
                        Map<String, Object> params4 = ditoAction.LIZ.getParams();
                        if (params4 != null) {
                            obj5 = params4.get("alpha");
                        }
                        if (!(obj5 instanceof Number) || (number = (Number) obj5) == null) {
                            number = 0;
                        }
                        this.d = number.floatValue();
                        return true;
                    }
                    break;
                case 1016704859:
                    if (type.equals("dito_ak_open_monitor_navbar_change")) {
                        BaseDitoModel<?> baseDitoModel = ditoAction.LIZJ;
                        if (baseDitoModel != null) {
                            str = baseDitoModel.LIZIZ.LIZIZ;
                        }
                        final Function1<C1917650ztQ<Object>, Unit> function1 = ditoAction.LJ;
                        viewModel.i.LIZ("nav_bar_alpha_change", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.plugin.DitoLocatePlugin$handleNavbarAlphaSubscribe$1
                            public boolean a;

                            @Override // X.InterfaceC1912050zkO
                            public final String getName() {
                                return C1911970zkG.LIZ(this);
                            }

                            @Override // X.InterfaceC1912050zkO
                            public final boolean LJJIIZ(DitoViewModel viewModel2, C1911940zkD actionParams) {
                                Object obj6;
                                Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                                Map<String, Object> params5 = actionParams.LIZ.getParams();
                                Number number2 = null;
                                if (params5 != null) {
                                    obj6 = params5.get("alpha");
                                } else {
                                    obj6 = null;
                                }
                                if (obj6 instanceof Number) {
                                    number2 = (Number) obj6;
                                }
                                if (number2 == null) {
                                    number2 = 0;
                                }
                                float fFloatValue = number2.floatValue();
                                String str2 = str;
                                if (str2 != null) {
                                    Function1<C1917650ztQ<Object>, Unit> function12 = function1;
                                    BaseDitoView baseDitoViewLJII2 = DitoViewModel.LJII(viewModel2.a.gW(), str2);
                                    if (fFloatValue <= 0.0f) {
                                        if (baseDitoViewLJII2 != null) {
                                            baseDitoViewLJII2.setAlpha(0.0f);
                                            baseDitoViewLJII2.setVisibility(4);
                                        }
                                    } else if (baseDitoViewLJII2 != null) {
                                        baseDitoViewLJII2.setAlpha(fFloatValue);
                                        baseDitoViewLJII2.setVisibility(0);
                                    }
                                    if (!this.a && fFloatValue > 0.0f) {
                                        if (function12 != null) {
                                            String str3 = actionParams.LIZIZ;
                                            Map<String, Object> params6 = actionParams.LIZ.getParams();
                                            if (params6 == null) {
                                                params6 = new LinkedHashMap<>();
                                            }
                                            function12.invoke(C1917470zt8.LIZIZ(str3, params6));
                                        }
                                        this.a = true;
                                    }
                                }
                                return true;
                            }
                        });
                        if (str != null && (baseDitoViewLJII = DitoViewModel.LJII(viewModel.a.gW(), str)) != null) {
                            baseDitoViewLJII.setAlpha(this.d);
                            baseDitoViewLJII.setVisibility(4);
                            return true;
                        }
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
