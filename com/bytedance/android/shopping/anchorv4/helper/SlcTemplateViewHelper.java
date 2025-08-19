package com.bytedance.android.shopping.anchorv4.helper;

import X.C325870CjG;
import X.InterfaceC325880CjH;
import android.view.View;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes53.dex */
public final class SlcTemplateViewHelper {
    public final InterfaceC325880CjH LIZ;
    public SlcContext LIZIZ;
    public SlcTemplateView LIZJ;
    public View LIZLLL;
    public boolean LJ;
    public C325870CjG LJFF;

    public SlcTemplateViewHelper() {
        this(null);
    }

    public SlcTemplateViewHelper(InterfaceC325880CjH interfaceC325880CjH) {
        this.LIZ = interfaceC325880CjH;
    }

    public final void LIZLLL(SlcContext slcContext) {
        if (slcContext == null) {
            return;
        }
        this.LIZIZ = slcContext;
        this.LIZJ = new SlcTemplateView(slcContext.getContext(), null, 0);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0CjG] */
    public final void LIZIZ(ISlice slice, Map<String, ? extends Object> map, String str) {
        Intrinsics.checkNotNullParameter(slice, "slice");
        View slcRootView = null;
        if (!(slice instanceof TemplateSlice)) {
            SlcDebug.assertNotPossible(null, new ALambdaS838S0100000_7(slice, 386));
            return;
        }
        final TemplateSlice templateSlice = (TemplateSlice) slice;
        if (templateSlice.getTemplate() == null) {
            SlcDebug.assertNotPossible(null, new ALambdaS838S0100000_7(slice, 387));
            return;
        }
        SlcTemplateView slcTemplateView = this.LIZJ;
        if (slcTemplateView != null && slcTemplateView.isInit()) {
            LIZ(templateSlice, map, str);
            return;
        }
        SlcContext slcContext = this.LIZIZ;
        if (slcContext == null) {
            return;
        }
        this.LJFF = new ISlcCreateViewNotify() { // from class: X.0CjG
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify
            public final void notifyCreateView(SlcCreateViewResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getSuccess()) {
                    SlcTemplateViewHelper slcTemplateViewHelper = this.LIZ;
                    slcTemplateViewHelper.LJ = true;
                    InterfaceC325880CjH interfaceC325880CjH = slcTemplateViewHelper.LIZ;
                    if (interfaceC325880CjH != null) {
                        interfaceC325880CjH.LIZ(result);
                    }
                }
            }
        };
        SlcTemplateViewInfo slcTemplateViewInfoCreateView = slcContext.createView(templateSlice.transformToMuiltCreateViewInfo(), this.LJFF);
        SlcTemplateView slcTemplateView2 = this.LIZJ;
        if (slcTemplateView2 != null) {
            slcTemplateView2.initTemplateViewInfo(slcContext, slcTemplateViewInfoCreateView);
        }
        SlcTemplateView slcTemplateView3 = this.LIZJ;
        if (slcTemplateView3 != null) {
            slcRootView = slcTemplateView3.getSlcRootView();
        }
        this.LIZLLL = slcRootView;
        SlcTemplateView slcTemplateView4 = this.LIZJ;
        if (slcTemplateView4 != null) {
            slcTemplateView4.setActionHandler(new ISlcActionHandler() { // from class: X.0CjF
                @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
                public final void handleAction(IAction action, View targetView) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    SlcContext slcContext2 = this.a.LIZIZ;
                    if (slcContext2 != null) {
                        SlcBaseViewHolderKt.handleAction(slcContext2, templateSlice, action, targetView, null);
                    }
                }
            });
        }
        LIZ(templateSlice, map, str);
    }

    public final void LIZ(TemplateSlice templateSlice, Map<String, ? extends Object> map, String str) {
        Object map2;
        HashMap map3;
        HashMap map4;
        Map linkedHashMap;
        HashMap map5;
        SlcContext slcContext = this.LIZIZ;
        if (slcContext == null) {
            return;
        }
        Map<String, Object> data = templateSlice.getData();
        HashMap map6 = null;
        Object obj = null;
        map6 = null;
        if (!(data instanceof HashMap) || (map5 = (HashMap) data) == null || (map2 = map5.clone()) == null) {
            map2 = new HashMap();
        }
        if (ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(str)) {
            if ((map2 instanceof HashMap) && (map4 = (HashMap) map2) != null) {
                map4.put("global", slcContext.getGlobalData());
                obj = map4.get(str);
            } else {
                map4 = null;
            }
            if (!TypeIntrinsics.isMutableMap(obj) || (linkedHashMap = (Map) obj) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (str != null && map4 != null) {
                map4.put(str, linkedHashMap);
            }
            Map<String, ? extends Object> mapLIZ = SliceRender.LIZ(map4);
            SlcTemplateView slcTemplateView = this.LIZJ;
            if (slcTemplateView != null) {
                slcTemplateView.bindData(mapLIZ, templateSlice.getSliceId());
                return;
            }
            return;
        }
        if ((map2 instanceof HashMap) && (map3 = (HashMap) map2) != null) {
            map3.put("global", slcContext.getGlobalData());
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry2 : map.entrySet()) {
                    map3.put(entry2.getKey(), entry2.getValue());
                }
            }
            map6 = map3;
        }
        Map<String, ? extends Object> mapBuildDataCtx = JsonTemplate.Companion.buildDataCtx(map6, "data");
        SlcTemplateView slcTemplateView2 = this.LIZJ;
        if (slcTemplateView2 != null) {
            slcTemplateView2.bindData(mapBuildDataCtx, templateSlice.getSliceId());
        }
    }
}
