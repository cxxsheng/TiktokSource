package com.bytedance.locallife.poi.poidetail.container.plugin.lynx;

import X.C0MF5;
import X.C1906080zal;
import X.C1906190zaw;
import X.C1906380zbF;
import X.C1908380zeT;
import X.C1909830zgo;
import X.C1909860zgr;
import X.C1911360zjH;
import X.C1911500zjV;
import X.C1912090zkS;
import X.C1912220zkf;
import X.C1916390zrO;
import Y.AObjectS174S0100000_37;
import Y.AObserverS267S0100000_37;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.cube.view.CubeContainerView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiLynxTabDitoPlugin extends PoiDetailBizContainerPlugin implements JsEventSubscriber {
    public boolean f;
    public String g;
    public String h;
    public boolean i;
    public final Map<String, Integer> d = new LinkedHashMap();
    public final Map<String, Integer> e = new LinkedHashMap();
    public final AObjectS174S0100000_37 j = new AObjectS174S0100000_37(this, 44);

    public final void LJJIIJZLJL() {
        Integer num;
        int iIntValue;
        int itemCount;
        C1911500zjV c1911500zjV;
        RecyclerView.Adapter adapter;
        Integer num2;
        if (!this.i) {
            return;
        }
        this.i = false;
        if (!this.f) {
            ((LinkedHashMap) this.d).clear();
            ((LinkedHashMap) this.e).clear();
            return;
        }
        String str = this.g;
        if (str != null) {
            num = (Integer) ((LinkedHashMap) this.d).get(str);
        } else {
            num = null;
        }
        String str2 = this.g;
        if (str2 != null && (num2 = (Integer) ((LinkedHashMap) this.e).get(str2)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        RecyclerView recyclerViewLIZ = C1911360zjH.LIZ(LJI().a);
        if (recyclerViewLIZ != null && (adapter = recyclerViewLIZ.getAdapter()) != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (num != null && RangesKt___RangesKt.until(0, itemCount).contains(num.intValue())) {
            c1911500zjV = new C1911500zjV(null, iIntValue, false, 0.0f, num.intValue(), false, false, false, null, 488);
        } else {
            BaseDitoModel baseDitoModelLJFF = DitoViewModel.LJFF(LJI(), this.h);
            if (baseDitoModelLJFF == null) {
                return;
            } else {
                c1911500zjV = new C1911500zjV(baseDitoModelLJFF, C1906080zal.LIZIZ(-8), false, 0.0f, 0, false, false, false, null, 508);
            }
        }
        LJ().LJLJJL().setValue(c1911500zjV);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventCenter.unregisterJsEventSubscriber("lynx_tab_switch", this);
        ((LinkedHashMap) this.d).clear();
        ((LinkedHashMap) this.e).clear();
        this.g = null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventCenter.registerJsEventSubscriber("lynx_tab_switch", this);
        LJ().LJJIJIIJI().observe(LJI().a, this.j);
        LJ().LJLILLLLZI().observe(LJI().a, new AObserverS267S0100000_37(this, 152));
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(final Js2NativeEvent jsEvent) throws JSONException {
        Map<String, Object> map;
        String strOptString;
        String strOptString2;
        Object next;
        XReadableMap params;
        XReadableMap params2;
        String strOptString3;
        boolean z;
        Integer num;
        int iIntValue;
        View childAt;
        CubeContainerView cubeContainerView;
        CubeContainerView cubeContainerView2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "lynx_tab_switch")) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveJsEvent params = ");
            XReadableMap params3 = jsEvent.getParams();
            String containerID = null;
            if (params3 != null) {
                map = params3.toMap();
            } else {
                map = null;
            }
            sb.append(map);
            c1916390zrO.w("PoiLynxTabPlugin", StringBuilderCache.release(sb));
            XReadableMap params4 = jsEvent.getParams();
            if (params4 != null) {
                strOptString = XCollectionsKt.optString(params4, "containerID", "");
            } else {
                strOptString = null;
            }
            XReadableMap params5 = jsEvent.getParams();
            if (params5 != null && (strOptString2 = XCollectionsKt.optString(params5, "node_tag", "")) != null) {
                Iterator<T> it = C1912220zkf.LJ(LJI()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ.LIZIZ, strOptString2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                final BaseDitoModel baseDitoModel = (BaseDitoModel) next;
                if (baseDitoModel != null) {
                    boolean z2 = baseDitoModel instanceof C1906190zaw;
                    if (z2 && (cubeContainerView2 = ((C1906190zaw) baseDitoModel).LJIIL) != null) {
                        containerID = cubeContainerView2.getContainerID();
                    }
                    C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onReceiveJsEvent session id = ");
                    sb2.append(containerID);
                    c1916390zrO2.w("PoiLynxTabPlugin", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(strOptString, containerID) && (params = jsEvent.getParams()) != null) {
                        String strOptString4 = XCollectionsKt.optString(params, "pre_tab_id", "");
                        int top = 0;
                        if (strOptString4 != null && !StringsKt__StringsKt.isBlank(strOptString4) && (params2 = jsEvent.getParams()) != null && (strOptString3 = XCollectionsKt.optString(params2, "target_tab_id", "")) != null && !StringsKt__StringsKt.isBlank(strOptString3) && !Intrinsics.areEqual(strOptString4, strOptString3)) {
                            Pair<String, Integer> value = LJ().LJZI().getValue();
                            if (value != null && value.getSecond().intValue() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z3 = !z;
                            if (z2 && (cubeContainerView = ((C1906190zaw) baseDitoModel).LJIIL) != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("switch_success", z3);
                                jSONObject.put("containerID", strOptString);
                                CubeContainerView.LJIILIIL(cubeContainerView, "poi_lynx_tab_switch_result", jSONObject);
                            }
                            if (z3) {
                                this.h = strOptString2;
                                this.f = LJI().LJIJ(strOptString2);
                                final String strLIZ = C1912090zkS.LIZ(baseDitoModel);
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(PoiLynxTabDitoPlugin.class.getName());
                                sb3.append(strOptString2);
                                sb3.append(strOptString3);
                                String strRelease = StringBuilderCache.release(sb3);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(PoiLynxTabDitoPlugin.class.getName());
                                sb4.append(strOptString2);
                                sb4.append(strOptString4);
                                final String strRelease2 = StringBuilderCache.release(sb4);
                                this.g = strRelease;
                                if (this.f) {
                                    RecyclerView recyclerViewLIZ = C1911360zjH.LIZ(LJI().a);
                                    if (recyclerViewLIZ != null) {
                                        num = C0MF5.LIZ(recyclerViewLIZ).first;
                                    } else {
                                        num = null;
                                    }
                                    if (num == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = num.intValue();
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("onReceiveJsEvent first visible index = ");
                                    sb5.append(iIntValue);
                                    c1916390zrO2.w("PoiLynxTabPlugin", StringBuilderCache.release(sb5));
                                    if (iIntValue != -1) {
                                        RecyclerView recyclerViewLIZ2 = C1911360zjH.LIZ(LJI().a);
                                        if (recyclerViewLIZ2 != null && (childAt = recyclerViewLIZ2.getChildAt(0)) != null) {
                                            top = childAt.getTop();
                                        }
                                        this.d.put(strRelease2, Integer.valueOf(iIntValue));
                                        this.e.put(strRelease2, Integer.valueOf(top));
                                    }
                                } else {
                                    ((LinkedHashMap) this.d).clear();
                                    ((LinkedHashMap) this.e).clear();
                                }
                                this.i = true;
                                LJ().LJJIL().setValue(new C1909860zgr(strRelease, new Function1<DitoPage, Unit>() { // from class: com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxTabDitoPlugin$handleLynxTabSwitch$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(DitoPage ditoPage) {
                                        List<DitoActionModel> actions;
                                        Unit unit;
                                        XReadableMap xReadableMapOptMap;
                                        Map<String, Object> map2;
                                        DitoPage ditoPage2 = ditoPage;
                                        Pair<String, Integer> value2 = this.this$0.LJ().LJZI().getValue();
                                        if (value2 == null || value2.getSecond().intValue() != 2) {
                                            this.this$0.LJ().LJI().setValue(new C1909830zgo(strRelease2, strLIZ));
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        try {
                                            XReadableMap params6 = jsEvent.getParams();
                                            if (params6 != null && (xReadableMapOptMap = XCollectionsKt.optMap(params6, "ext_req_params", null)) != null && (map2 = xReadableMapOptMap.toMap()) != null) {
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                                                    if (entry.getValue() != null) {
                                                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                                linkedHashMap.putAll(linkedHashMap2);
                                                unit = Unit.INSTANCE;
                                            } else {
                                                unit = null;
                                            }
                                            Result.m1866constructorimpl(unit);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.ly.PoiLynxTabDitoPlugin$handleLynxTabSwitch$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                        C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
                                        c1916390zrO3.w("PoiLynxTabPlugin", "onReceiveJsEvent before refresh = " + MapsKt__MapsKt.toMap(linkedHashMap));
                                        if (ditoPage2 == null) {
                                            c1916390zrO3.w("PoiLynxTabPlugin", "onReceiveJsEvent ditoPage is null");
                                            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
                                            if (ditoNode != null) {
                                                actions = ditoNode.getActions("refresh");
                                            } else {
                                                actions = null;
                                            }
                                            DitoViewModel.LIZIZ(this.this$0.LJI(), actions, linkedHashMap, null, null, null, 28);
                                        } else {
                                            c1916390zrO3.w("PoiLynxTabPlugin", "onReceiveJsEvent ditoPage is not null");
                                            DitoViewModel.LJIJJ(this.this$0.LJI(), null, new C1908380zeT(linkedHashMap, 29), C1912090zkS.LIZIZ(baseDitoModel), ditoPage2, 17);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }));
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("onReceiveJsEvent curr first position ");
                                sb6.append(((LinkedHashMap) this.d).get(strRelease));
                                sb6.append(", is sticky = ");
                                sb6.append(this.f);
                                c1916390zrO2.w("PoiLynxTabPlugin", StringBuilderCache.release(sb6));
                                if (((LinkedHashMap) this.d).get(strRelease) == null && this.f) {
                                    LJJIIJZLJL();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
