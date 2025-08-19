package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1911940zkD;
import X.C1917650ztQ;
import X.C1917700ztV;
import X.C1CYR;
import X.C1ICT;
import X.InterfaceC1912050zkO;
import X.InterfaceC1917710ztW;
import X.InterfaceC1917760ztb;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoVirtualRefreshPagePlugin extends AbsDitoLifeCyclePlugin implements InterfaceC1912050zkO {
    public static final /* synthetic */ int f = 0;
    public final InterfaceC1917760ztb d;
    public VirtualRefreshPageTask e;

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().i.LIZ("dito_ak_virtual_refresh_page", this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        String name = DitoVirtualRefreshPagePlugin.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public DitoVirtualRefreshPagePlugin(InterfaceC1917760ztb ditoRouteInterceptor) {
        Intrinsics.checkNotNullParameter(ditoRouteInterceptor, "ditoRouteInterceptor");
        this.d = ditoRouteInterceptor;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ztU] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ztY] */
    @Override // X.InterfaceC1912050zkO
    public final boolean LJJIIZ(DitoViewModel viewModel, final C1911940zkD ditoAction) {
        boolean zIsRunning;
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        boolean zBooleanValue;
        Object obj4;
        boolean zBooleanValue2;
        Object obj5;
        long jLongValue;
        Object obj6;
        boolean zBooleanValue3;
        Object obj7;
        boolean zBooleanValue4;
        Boolean bool;
        Boolean bool2;
        Number number;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        VirtualRefreshPageTask virtualRefreshPageTask = this.e;
        boolean zBooleanValue5 = false;
        if (virtualRefreshPageTask != null) {
            zIsRunning = virtualRefreshPageTask.isRunning();
        } else {
            zIsRunning = false;
        }
        String string = null;
        if (zIsRunning) {
            Function1<C1917650ztQ<Object>, Unit> function1 = ditoAction.LJ;
            if (function1 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("already has one refresh task,schema:");
                VirtualRefreshPageTask virtualRefreshPageTask2 = this.e;
                if (virtualRefreshPageTask2 != null) {
                    string = virtualRefreshPageTask2.k;
                }
                sb.append(string);
                C1917700ztV c1917700ztV = new C1917700ztV(0, StringBuilderCache.release(sb));
                c1917700ztV.LJFF = 2;
                Map<String, Object> mapLIZJ = c1917700ztV.LIZJ();
                if (mapLIZJ != null) {
                    mapLIZJ.put("result_from", 2);
                }
                function1.invoke(c1917700ztV);
            }
            return true;
        }
        DitoActionModel ditoActionModel = ditoAction.LIZ;
        Map<String, Object> params = ditoActionModel.getParams();
        if (params != null) {
            obj = params.get("page_url");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Map<String, Object> params2 = ditoActionModel.getParams();
        if (params2 != null) {
            obj2 = params2.get("cancellable_on_touch");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Boolean) && (bool5 = (Boolean) obj2) != null) {
            zBooleanValue5 = bool5.booleanValue();
        }
        Map<String, Object> params3 = ditoActionModel.getParams();
        if (params3 != null) {
            obj3 = params3.get("cancellable_on_back_pressed");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof Boolean) && (bool4 = (Boolean) obj3) != null) {
            zBooleanValue = bool4.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Map<String, Object> params4 = ditoActionModel.getParams();
        if (params4 != null) {
            obj4 = params4.get("finish_current_page_on_back_pressed");
        } else {
            obj4 = null;
        }
        if ((obj4 instanceof Boolean) && (bool3 = (Boolean) obj4) != null) {
            zBooleanValue2 = bool3.booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        Map<String, Object> params5 = ditoActionModel.getParams();
        if (params5 != null) {
            obj5 = params5.get("time_out_duration");
        } else {
            obj5 = null;
        }
        if ((obj5 instanceof Number) && (number = (Number) obj5) != null) {
            jLongValue = number.longValue();
        } else {
            jLongValue = -1;
        }
        Map<String, Object> params6 = ditoActionModel.getParams();
        if (params6 != null) {
            obj6 = params6.get("show_loading_view");
        } else {
            obj6 = null;
        }
        if ((obj6 instanceof Boolean) && (bool2 = (Boolean) obj6) != null) {
            zBooleanValue3 = bool2.booleanValue();
        } else {
            zBooleanValue3 = true;
        }
        Map<String, Object> params7 = ditoActionModel.getParams();
        if (params7 != null) {
            obj7 = params7.get("refresh_page_when_time_out");
        } else {
            obj7 = null;
        }
        if ((obj7 instanceof Boolean) && (bool = (Boolean) obj7) != null) {
            zBooleanValue4 = bool.booleanValue();
        } else {
            zBooleanValue4 = true;
        }
        if (StringUtilKt.isNotNullOrEmpty(str) && str != null) {
            VirtualRefreshPageTask virtualRefreshPageTask3 = new VirtualRefreshPageTask(viewModel.a, new C1CYR(str, zBooleanValue3, jLongValue, zBooleanValue4, zBooleanValue2, zBooleanValue, zBooleanValue5), new C1ICT() { // from class: X.0ztY
                @Override // X.C1ICT
                public final void hm() {
                }

                @Override // X.C1ICT
                public final void onCancel() {
                }

                @Override // X.InterfaceC1917760ztb
                public final boolean Yu(DitoFragment targetFra, C1908530zei c1908530zei) {
                    Intrinsics.checkNotNullParameter(targetFra, "targetFra");
                    return this.a.d.Yu(targetFra, c1908530zei);
                }

                @Override // X.InterfaceC1917760ztb
                public final void fN(DitoFragment targetFra, boolean z) {
                    Intrinsics.checkNotNullParameter(targetFra, "targetFra");
                    this.a.d.fN(targetFra, z);
                }

                @Override // X.InterfaceC1917760ztb
                public final void hk(DitoFragment targetFra, int i) {
                    Intrinsics.checkNotNullParameter(targetFra, "targetFra");
                    this.a.d.hk(targetFra, i);
                }

                @Override // X.InterfaceC1917760ztb
                public final void q1(Uri.Builder schema, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    this.a.d.q1(schema, bundle);
                }

                @Override // X.InterfaceC1917760ztb
                public final void b0(int i, String str2, Throwable th) {
                    this.a.d.b0(i, str2, th);
                }

                @Override // X.InterfaceC1917760ztb
                public final boolean zE(DitoFragment oldFra, DitoFragment targetFra, int i, Function0<Unit> onTargetReady) {
                    Intrinsics.checkNotNullParameter(oldFra, "oldFra");
                    Intrinsics.checkNotNullParameter(targetFra, "targetFra");
                    Intrinsics.checkNotNullParameter(onTargetReady, "onTargetReady");
                    return this.a.d.zE(oldFra, targetFra, i, onTargetReady);
                }
            }, new InterfaceC1917710ztW() { // from class: X.0ztU
                @Override // X.InterfaceC1917710ztW
                public final void LIZ(C1917700ztV result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Function1<C1917650ztQ<Object>, Unit> function12 = ditoAction.LJ;
                    if (function12 != null) {
                        function12.invoke(result);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C2383511ICc c2383511ICc = result.LJI;
                    if (c2383511ICc != null) {
                        linkedHashMap.putAll(C488301oU.LIZLLL(c2383511ICc));
                    }
                    linkedHashMap.put("msg", result.LIZLLL());
                    linkedHashMap.put("code", Integer.valueOf(result.LIZIZ()));
                    linkedHashMap.put("page_url", result.LJII);
                    linkedHashMap.put("result_from", String.valueOf(result.LJFF));
                    C1002310c54.LIZLLL("dito_virtual_refresh_page", FormatExtensionKtKt.toJSONObject(linkedHashMap));
                }
            });
            this.e = virtualRefreshPageTask3;
            virtualRefreshPageTask3.run();
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("action page_url is empty,params:");
        Map<String, Object> params8 = ditoActionModel.getParams();
        if (params8 != null) {
            string = params8.toString();
        }
        sb2.append(string);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
