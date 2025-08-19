package kotlin.jvm.internal;

import X.C1869920yeR;
import X.C1896230zKs;
import X.C1909560zgN;
import X.C1910320zhb;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcMonitorEvent;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcCreateViewEvent;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcRenderErrorEvent;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickPlugin;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder;
import com.bytedance.locallife.tempo2.tree.TreeStruct;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS20S1500000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS20S1500000_37 aLambdaS20S1500000_37) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        ((StretchTreeBuilder) aLambdaS20S1500000_37.l5).LJFF(aLambdaS20S1500000_37.s0, (TreeStruct) aLambdaS20S1500000_37.l4, (Map) aLambdaS20S1500000_37.l1, (StretchNode) aLambdaS20S1500000_37.l3, (C1869920yeR) aLambdaS20S1500000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS20S1500000_37 aLambdaS20S1500000_37) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        ((StretchTreeBuilder) aLambdaS20S1500000_37.l5).LJFF(aLambdaS20S1500000_37.s0, (TreeStruct) aLambdaS20S1500000_37.l4, (Map) aLambdaS20S1500000_37.l1, (StretchNode) aLambdaS20S1500000_37.l3, (C1869920yeR) aLambdaS20S1500000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1500000_37 aLambdaS20S1500000_37) {
        ViewGroup viewGroupLIZ = ((DitoStickLayout) aLambdaS20S1500000_37.l2).LIZ((View) aLambdaS20S1500000_37.l4, aLambdaS20S1500000_37.s0, 0, ((DitoStickPlugin) aLambdaS20S1500000_37.l5).LJ());
        ViewGroup viewGroup = (ViewGroup) aLambdaS20S1500000_37.l3;
        View view = new View((Context) aLambdaS20S1500000_37.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, ((View) aLambdaS20S1500000_37.l4).getHeight()));
        view.setTag("stick_temp");
        viewGroup.addView(view);
        return viewGroupLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S1500000_37 aLambdaS20S1500000_37) {
        ViewGroup viewGroupLIZ = ((com.bytedance.locallife.dito.baseview.DitoStickLayout) aLambdaS20S1500000_37.l2).LIZ((View) aLambdaS20S1500000_37.l4, aLambdaS20S1500000_37.s0, 0, ((com.bytedance.locallife.dito.plugin.DitoStickPlugin) aLambdaS20S1500000_37.l5).LJI());
        ViewGroup viewGroup = (ViewGroup) aLambdaS20S1500000_37.l3;
        View view = new View((Context) aLambdaS20S1500000_37.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, ((View) aLambdaS20S1500000_37.l4).getHeight()));
        view.setTag("stick_temp");
        viewGroup.addView(view);
        return viewGroupLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS20S1500000_37 r7) {
        /*
            java.lang.Object r0 = r7.l5
            com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin r0 = (com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin) r0
            boolean r0 = r0.e
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r7.l2
            X.0zgN r0 = (X.C1909560zgN) r0
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> r1 = r0.LIZ
            int r0 = r1.getWidth()
            if (r0 <= 0) goto L2e
            int r0 = r1.getHeight()
            if (r0 <= 0) goto L2e
        L1a:
            java.lang.Object r3 = r7.l5
            com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin r3 = (com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin) r3
            java.lang.Object r2 = r7.l1
            java.util.Map r2 = (java.util.Map) r2
            java.lang.String r1 = r7.s0
            java.lang.Object r0 = r7.l4
            X.0zhb r0 = (X.C1910320zhb) r0
            r3.LJIILL(r2, r1, r0)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "componentShow not has MeaningfulSize :nodeTag:"
            r1.append(r0)
            java.lang.Object r0 = r7.l4
            X.0zhb r0 = (X.C1910320zhb) r0
            java.lang.String r0 = r0.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DitoBtmV2Plugin"
            r2.w(r0, r1)
            java.lang.Object r1 = r7.l5
            com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin r1 = (com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin) r1
            java.lang.Object r0 = r7.l2
            X.0zgN r0 = (X.C1909560zgN) r0
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> r2 = r0.LIZ
            java.lang.Object r3 = r7.l1
            java.util.Map r3 = (java.util.Map) r3
            java.lang.String r4 = r7.s0
            java.lang.Object r5 = r7.l4
            X.0zhb r5 = (X.C1910320zhb) r5
            long r6 = java.lang.System.currentTimeMillis()
            r1.LJIILLIIL(r2, r3, r4, r5, r6)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS20S1500000_37.invoke$1(kotlin.jvm.internal.ALambdaS20S1500000_37):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1500000_37 aLambdaS20S1500000_37) {
        long j;
        int i;
        Integer numValueOf;
        String str;
        Long lValueOf;
        SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
        slcRenderErrorEvent.setErrorCode("create_template_view");
        slcRenderErrorEvent.setErrorMsg(aLambdaS20S1500000_37.s0);
        SlcTemplateCreateResult slcTemplateCreateResult = (SlcTemplateCreateResult) aLambdaS20S1500000_37.l4;
        if (slcTemplateCreateResult != null) {
            j = slcTemplateCreateResult.LIZLLL;
        } else {
            j = 0;
        }
        slcRenderErrorEvent.setGeckoVersion(j);
        SlcTemplateCreateResult slcTemplateCreateResult2 = (SlcTemplateCreateResult) aLambdaS20S1500000_37.l4;
        if (slcTemplateCreateResult2 != null) {
            i = slcTemplateCreateResult2.LJ;
        } else {
            i = 0;
        }
        slcRenderErrorEvent.setGeckoErrorCode(i);
        ((SlcRenderContext) aLambdaS20S1500000_37.l5).logEventSync$slice_render_release("slice_render_error", slcRenderErrorEvent.buildParam((SlcTemplateContext) aLambdaS20S1500000_37.l3));
        String str2 = aLambdaS20S1500000_37.s0;
        SlcTemplateCreateResult slcTemplateCreateResult3 = (SlcTemplateCreateResult) aLambdaS20S1500000_37.l4;
        Integer numValueOf2 = null;
        if (slcTemplateCreateResult3 != null) {
            numValueOf = Integer.valueOf(slcTemplateCreateResult3.LJ);
        } else {
            numValueOf = null;
        }
        SlcTemplateCreateResult slcTemplateCreateResult4 = (SlcTemplateCreateResult) aLambdaS20S1500000_37.l4;
        if (slcTemplateCreateResult4 != null) {
            str = slcTemplateCreateResult4.LJFF;
        } else {
            str = null;
        }
        C1896230zKs.LIZ(new C1896230zKs("RENDER_ERROR", "create_view_error", str2, null, numValueOf, str, 8), (SlcTemplateContext) aLambdaS20S1500000_37.l3, (Throwable) aLambdaS20S1500000_37.l2, false, 4);
        SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
        JSONObject jSONObjectBuildCommonCategory = slcEventHelper.buildCommonCategory((SlcTemplateContext) aLambdaS20S1500000_37.l3);
        String errorCode = ((SlcCreateViewEvent) aLambdaS20S1500000_37.l1).getErrorCode();
        SlcTemplateCreateResult slcTemplateCreateResult5 = (SlcTemplateCreateResult) aLambdaS20S1500000_37.l4;
        if (slcTemplateCreateResult5 != null) {
            lValueOf = Long.valueOf(slcTemplateCreateResult5.LIZLLL);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        SlcTemplateCreateResult slcTemplateCreateResult6 = (SlcTemplateCreateResult) aLambdaS20S1500000_37.l4;
        if (slcTemplateCreateResult6 != null) {
            numValueOf2 = Integer.valueOf(slcTemplateCreateResult6.LJ);
        }
        new SlcMonitorEvent(jSONObjectBuildCommonCategory, "create", errorCode, strValueOf, String.valueOf(numValueOf2), slcEventHelper.buildCommonExtraLog((SlcTemplateContext) aLambdaS20S1500000_37.l3), null, aLambdaS20S1500000_37.s0, (Throwable) aLambdaS20S1500000_37.l2, null, null, 1600, null).report();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S1500000_37(StretchTreeBuilder stretchTreeBuilder, StretchTreeBuilder stretchTreeBuilder2, String str, TreeStruct treeStruct, Map<String, Object> map, StretchNode stretchNode, C1869920yeR c1869920yeR) {
        super(0);
        this.$t = c1869920yeR;
        this.l5 = stretchTreeBuilder;
        this.s0 = stretchTreeBuilder2;
        this.l4 = str;
        this.l1 = treeStruct;
        this.l3 = map;
        this.l2 = stretchNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1500000_37(com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayout, View view, String str, com.bytedance.locallife.dito.plugin.DitoStickPlugin ditoStickPlugin, ViewGroup viewGroup, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = ditoStickLayout;
        this.l4 = view;
        this.s0 = str;
        this.l5 = ditoStickPlugin;
        this.l3 = viewGroup;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1500000_37(DitoStickLayout ditoStickLayout, View view, String str, DitoStickPlugin ditoStickPlugin, ViewGroup viewGroup, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = ditoStickLayout;
        this.l4 = view;
        this.s0 = str;
        this.l5 = ditoStickPlugin;
        this.l3 = viewGroup;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1500000_37(SlcRenderContext slcRenderContext, String str, SlcTemplateCreateResult slcTemplateCreateResult, SlcTemplateContext slcTemplateContext, Throwable th, SlcCreateViewEvent slcCreateViewEvent, int i) {
        super(0);
        this.$t = i;
        this.l5 = slcRenderContext;
        this.s0 = str;
        this.l4 = slcTemplateCreateResult;
        this.l3 = slcTemplateContext;
        this.l2 = th;
        this.l1 = slcCreateViewEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1500000_37(View view, DitoBtmV2Plugin ditoBtmV2Plugin, C1909560zgN c1909560zgN, C1910320zhb c1910320zhb, Map map, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = view;
        this.l5 = ditoBtmV2Plugin;
        this.l2 = c1909560zgN;
        this.l4 = c1910320zhb;
        this.l1 = map;
        this.s0 = str;
    }
}
