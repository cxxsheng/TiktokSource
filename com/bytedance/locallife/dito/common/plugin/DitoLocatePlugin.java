package com.bytedance.locallife.dito.common.plugin;

import X.C1906380zbF;
import X.C1907990zdq;
import X.C1911520zjX;
import X.C1911950zkE;
import X.C1911960zkF;
import X.C1911980zkH;
import X.C1915930zqe;
import X.C1917460zt7;
import X.C1917600ztL;
import X.InterfaceC1912060zkP;
import Y.AObjectS18S0200100_4;
import Y.AObjectS6S1210000_37;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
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
public class DitoLocatePlugin extends AbsDitoLifeCyclePlugin implements InterfaceC1912060zkP {
    public float d;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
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
            LJI().LJIJJLI(C1911950zkE.LIZ("top_model", mutableMap));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().i.LIZJ("dito_ak_locate", this);
        LJI().i.LIZJ("dito_ak_monitor_move_top", this);
        LJI().i.LIZJ("dito_ak_monitor_move_top_sub_view", this);
        LJI().i.LIZJ("dito_ak_open_monitor_navbar_change", this);
        LJI().i.LIZJ("dito_ak_add_shadow_in_header", this);
        LJI().i.LIZJ("nav_bar_alpha_change", this);
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().i.LIZ("dito_ak_locate", this);
        LJI().i.LIZ("dito_ak_monitor_move_top", this);
        LJI().i.LIZ("dito_ak_monitor_move_top_sub_view", this);
        LJI().i.LIZ("dito_ak_open_monitor_navbar_change", this);
        LJI().i.LIZ("dito_ak_add_shadow_in_header", this);
        LJI().i.LIZ("nav_bar_alpha_change", this);
        EventBus.getDefault().register(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1912060zkP
    public final boolean LJJIFFI(final DitoViewModel viewModel, final C1911960zkF ditoAction) {
        BaseDitoView baseDitoViewLJIIIZ;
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
                        viewModel.i.LIZLLL(new C1911960zkF(new DitoActionModel("add_shadow_below_head", null, null), (String) null, (BaseDitoModel) null, (Map) null, 24));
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
                            LJI().g.LJJJJZ().observe(LJI().a, new AObjectS6S1210000_37(ditoAction.LJ, "", this, 1));
                            C1915930zqe<C1911520zjX> c1915930zqeLIZLLL = LJI().g.LIZLLL();
                            Map<String, Object> params2 = ditoAction.LIZ.getParams();
                            if (params2 != null) {
                                obj3 = params2.get("animated");
                            }
                            if ((obj3 instanceof Boolean) && (bool3 = (Boolean) obj3) != null) {
                                zBooleanValue2 = bool3.booleanValue();
                            } else {
                                zBooleanValue2 = true;
                            }
                            c1915930zqeLIZLLL.setValue(new C1911520zjX(zBooleanValue2, 1));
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
                        DitoViewModel ditoViewModelLJI = LJI();
                        ALambdaS311S0300000_37 aLambdaS311S0300000_37 = new ALambdaS311S0300000_37((Map) params3, (Map<String, Object>) this, (DitoLocatePlugin) ditoAction, (C1911960zkF) 12);
                        if (ditoViewModelLJI.a.cW().LJ.LIZ == 1) {
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ditoViewModelLJI.a.gW();
                            if (abstractInteractBehaviorGW != null) {
                                int i = abstractInteractBehaviorGW.c;
                                if (i == 7) {
                                    aLambdaS311S0300000_37.invoke();
                                    return true;
                                }
                                if (i == 1 || i == 3 || i == 6 || (i == 4 && zBooleanValue)) {
                                    ditoViewModelLJI.g.LJJJJI().observe(ditoViewModelLJI.a, new AObjectS18S0200100_4(ditoViewModelLJI, jLongValue, aLambdaS311S0300000_37, 1));
                                    abstractInteractBehaviorGW.LJIIIZ();
                                    return true;
                                }
                            }
                        } else if (ditoViewModelLJI.a.cW().LJ.LIZ == 2) {
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = ditoViewModelLJI.a.gW();
                            if (abstractInteractBehaviorGW2 != null) {
                                abstractInteractBehaviorGW2.LJIIIZ();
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
                        viewModel.g.LJJJJLL().observe(viewModel.a, new Observer<C1907990zdq>(viewModel, ditoAction) { // from class: X.0zjj
                            public static final List<String> e = CollectionsKt__CollectionsKt.emptyList();
                            public final DitoViewModel a;
                            public final C1911960zkF b;
                            public C1911660zjl c;
                            public final Map<C1910330zhc, List<String>> d;

                            /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
                            @Override // androidx.lifecycle.Observer
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onChanged(java.lang.Object r15) {
                                /*
                                    Method dump skipped, instructions count: 489
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1911640zjj.onChanged(java.lang.Object):void");
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                Map map;
                                Object obj6;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                Intrinsics.checkNotNullParameter(ditoAction, "params");
                                this.a = viewModel;
                                this.b = ditoAction;
                                this.c = new C1911660zjl("", null);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                this.d = linkedHashMap;
                                linkedHashMap.clear();
                                Map<String, Object> params4 = ditoAction.LIZ.getParams();
                                Object obj7 = params4 != null ? params4.get("subViewIdMap") : null;
                                if ((obj7 instanceof Map) && (map = (Map) obj7) != null) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        if ((key instanceof String) && (value instanceof List) && (obj6 = ((LinkedHashMap) this.a.p).get(key)) != null) {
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
                                this.c = new C1911660zjl(str3, list);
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
                                    function1.invoke(C1917460zt7.LIZIZ(str2, mapMutableMapOf));
                                }
                            }
                        });
                        return true;
                    }
                    break;
                case -95035486:
                    if (type.equals("dito_ak_monitor_move_top")) {
                        viewModel.g.LJJJJLL().observe(viewModel.a, new Observer<C1907990zdq>(viewModel, ditoAction) { // from class: X.0zjh
                            public final DitoViewModel a;
                            public final C1911960zkF b;
                            public String c;
                            public String d;
                            public final List<C1910330zhc> e;

                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Object obj6) {
                                int iFindFirstVisibleItemPosition;
                                int iMax;
                                String type2;
                                FrameLayout frameLayoutSV;
                                RecyclerView recyclerViewLIZ = C1911360zjH.LIZ(this.a.a);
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
                                        if (ditoFragment.h && (frameLayoutSV = ditoFragment.SV()) != null && frameLayoutSV.getChildCount() > 0) {
                                            iMax = frameLayoutSV.getChildAt(0).getHeight();
                                        } else {
                                            iMax = 0;
                                        }
                                        DitoStickLayout ditoStickLayoutLIZIZ = C1911360zjH.LIZIZ(this.a.a);
                                        if (ditoStickLayoutLIZIZ != null && ditoStickLayoutLIZIZ.getChildCount() > 0) {
                                            int alwaysVisibleRectBottom = ditoStickLayoutLIZIZ.getAlwaysVisibleRectBottom();
                                            iMax = Math.max(iMax, alwaysVisibleRectBottom);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("stickContainerVisibleBottom = ");
                                            sb.append(alwaysVisibleRectBottom);
                                            StringBuilderCache.release(sb);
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
                                        List<BaseDitoModel<?>> list = this.a.a.KV().c;
                                        if (iFindFirstVisibleItemPosition >= 0) {
                                            ArrayList arrayList = (ArrayList) list;
                                            if (iFindFirstVisibleItemPosition < arrayList.size()) {
                                                BaseDitoModel baseDitoModel = (BaseDitoModel) arrayList.get(iFindFirstVisibleItemPosition);
                                                if (!Intrinsics.areEqual(baseDitoModel.LIZIZ.LIZIZ, this.c)) {
                                                    this.c = baseDitoModel.LIZIZ.LIZIZ;
                                                    Iterator it = ((ArrayList) this.e).iterator();
                                                    while (it.hasNext()) {
                                                        C1910330zhc c1910330zhc = (C1910330zhc) it.next();
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("it.nodeTag: ");
                                                        sb2.append(c1910330zhc.LIZIZ);
                                                        sb2.append(",type:");
                                                        DitoNode ditoNode = c1910330zhc.LIZ;
                                                        if (ditoNode != null) {
                                                            type2 = ditoNode.getType();
                                                        } else {
                                                            type2 = null;
                                                        }
                                                        sb2.append(type2);
                                                        StringBuilderCache.release(sb2);
                                                        String str2 = "";
                                                        if (Intrinsics.areEqual(c1910330zhc.LIZIZ, baseDitoModel.LIZIZ.LIZIZ)) {
                                                            String str3 = c1910330zhc.LIZIZ;
                                                            C1911960zkF c1911960zkF = this.b;
                                                            String str4 = c1911960zkF.LIZIZ;
                                                            if (str4 != null) {
                                                                str2 = str4;
                                                            }
                                                            LIZ(str3, str2, c1911960zkF.LJ);
                                                            return;
                                                        }
                                                        if (!c1910330zhc.LJIIZILJ()) {
                                                            C1910330zhc c1910330zhc2 = (C1910330zhc) ((LinkedHashMap) this.a.p).get(baseDitoModel.LIZIZ.LIZIZ);
                                                            if (c1910330zhc2 != null && c1910330zhc2.LIZ(c1910330zhc)) {
                                                                String str5 = c1910330zhc.LIZIZ;
                                                                C1911960zkF c1911960zkF2 = this.b;
                                                                String str6 = c1911960zkF2.LIZIZ;
                                                                if (str6 != null) {
                                                                    str2 = str6;
                                                                }
                                                                LIZ(str5, str2, c1911960zkF2.LJ);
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
                                    for (Object obj8 : list) {
                                        if ((obj8 instanceof String) && obj8 != null && (obj6 = ((LinkedHashMap) this.a.p).get(obj8)) != null) {
                                            ((ArrayList) this.e).add(obj6);
                                        }
                                    }
                                }
                            }

                            public final void LIZ(String str2, String str3, Function1<? super C1917600ztL<Object>, Unit> function1) {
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
                                    function1.invoke(C1917460zt7.LIZIZ(str3, linkedHashMap));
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
                        final Function1<C1917600ztL<Object>, Unit> function1 = ditoAction.LJ;
                        viewModel.i.LIZ("nav_bar_alpha_change", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.plugin.DitoLocatePlugin$handleNavbarAlphaSubscribe$1
                            public boolean a;

                            @Override // X.InterfaceC1912060zkP
                            public final String getName() {
                                return C1911980zkH.LIZ(this);
                            }

                            @Override // X.InterfaceC1912060zkP
                            public final boolean LJJIFFI(DitoViewModel viewModel2, C1911960zkF actionParams) {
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
                                    Function1<C1917600ztL<Object>, Unit> function12 = function1;
                                    BaseDitoView baseDitoViewLJIIIZ2 = DitoViewModel.LJIIIZ(viewModel2.a.kW(), str2);
                                    if (fFloatValue <= 0.0f) {
                                        if (baseDitoViewLJIIIZ2 != null) {
                                            baseDitoViewLJIIIZ2.setAlpha(0.0f);
                                            baseDitoViewLJIIIZ2.setVisibility(4);
                                        }
                                    } else if (baseDitoViewLJIIIZ2 != null) {
                                        baseDitoViewLJIIIZ2.setAlpha(fFloatValue);
                                        baseDitoViewLJIIIZ2.setVisibility(0);
                                    }
                                    if (!this.a && fFloatValue > 0.0f) {
                                        if (function12 != null) {
                                            String str3 = actionParams.LIZIZ;
                                            Map<String, Object> params6 = actionParams.LIZ.getParams();
                                            if (params6 == null) {
                                                params6 = new LinkedHashMap<>();
                                            }
                                            function12.invoke(C1917460zt7.LIZIZ(str3, params6));
                                        }
                                        this.a = true;
                                    }
                                }
                                return true;
                            }
                        });
                        if (str != null && (baseDitoViewLJIIIZ = DitoViewModel.LJIIIZ(viewModel.a.kW(), str)) != null) {
                            baseDitoViewLJIIIZ.setAlpha(this.d);
                            baseDitoViewLJIIIZ.setVisibility(4);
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
