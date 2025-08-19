package com.bytedance.android.shopping.slice.elements.autolocationview;

import android.view.View;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpAutoLocationView extends SlcFlexElementViewManager {
    public int M4;
    public int N4;
    public int O4;
    public final Lazy P4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpAutoLocationView(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.M4 = 3;
        this.P4 = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(705));
        setEnableBeforeBindData(true);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (props.get("max_child") != null) {
            this.M4 = ExtensionsKt.asInt(props.get("max_child"), 3);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> dataCtx) {
        BaseSlcViewManager baseSlcViewManager;
        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
        super.onAfterBindSelf(dataCtx);
        try {
            int iAsInt = ExtensionsKt.asInt(getTemplateContext().getRenderContext().getExprContext().evaluate("len(data.coupon.item_list)", getDataCtx(), null), 0);
            this.O4 = iAsInt;
            for (int i = 0; i < iAsInt; i++) {
                SlcRenderContext renderContext = getTemplateContext().getRenderContext();
                View view = getView();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pd_price_show_one_line_unique_key");
                sb.append(i);
                View viewFindViewBySliceKey = renderContext.findViewBySliceKey(view, StringBuilderCache.release(sb));
                if (viewFindViewBySliceKey != null) {
                    Object tag = viewFindViewBySliceKey.getTag(R.id.t1y);
                    if ((tag instanceof BaseSlcViewManager) && (baseSlcViewManager = (BaseSlcViewManager) tag) != null) {
                        baseSlcViewManager.unregisterExposure();
                    }
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.aut23.pdp10", "oafbisel2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> dataCtx) {
        Map map;
        HashMap map2;
        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
        Object obj = getDataCtx().get("data");
        if ((obj instanceof Map) && (map = (Map) obj) != null && map.get("should_sec_line") != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj2 = dataCtx.get("data");
            if ((obj2 instanceof HashMap) && (map2 = (HashMap) obj2) != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                linkedHashMap.put("should_sec_line", map.get("should_sec_line"));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("data", linkedHashMap);
            return linkedHashMap2;
        }
        return dataCtx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f8  */
    /* JADX WARN: Type inference failed for: r0v29, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v26, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyLayout(int r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.slice.elements.autolocationview.PdpAutoLocationView.applyLayout(int, int, int, int):void");
    }
}
