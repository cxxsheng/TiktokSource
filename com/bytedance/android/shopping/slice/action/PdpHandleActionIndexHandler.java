package com.bytedance.android.shopping.slice.action;

import X.C328860Co5;
import android.view.View;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.shopping.anchorv4.perf.PdpPerfOptManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS25S1110000_7;
import kotlin.jvm.internal.ALambdaS47S0500000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpHandleActionIndexHandler extends CommonActionHandler<C328860Co5> {
    public final AnchorV4VM a;

    public PdpHandleActionIndexHandler(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C328860Co5> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        String str;
        String strTakeIfNotEmpty;
        Intrinsics.checkNotNullParameter(action, "action");
        Object obj = null;
        if (map != null) {
            obj = map.get("index_name");
        }
        if ((obj instanceof String) && (str = (String) obj) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) != null) {
            return CheckParamResult.Companion.normalResult(new C328860Co5(strTakeIfNotEmpty));
        }
        return CheckParamResult.Companion.errorResult("index_name is nil");
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C328860Co5 c328860Co5, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ(actionContext, action, c328860Co5, actionUIContext, false);
    }

    public final void LIZ(ActionContext actionContext, SlcCommonAction slcCommonAction, C328860Co5 c328860Co5, ActionUIContext actionUIContext, boolean z) {
        String str;
        IAction iAction;
        View view;
        ISlcViewManager slcViewManager;
        SlcTemplateContext templateContext;
        if (c328860Co5 == null || (str = c328860Co5.LIZ) == null) {
            str = "";
        }
        Map<String, ? extends IAction> map = this.a.G;
        if (map != null && (iAction = map.get(str)) != null) {
            if (actionUIContext != null && (view = actionUIContext.getView()) != null && (slcViewManager = SlcViewExtensionsKt.getSlcViewManager(view)) != null && (templateContext = slcViewManager.getTemplateContext()) != null) {
                templateContext.dispatchAction(iAction, view, null, null);
                return;
            }
            return;
        }
        if (!z) {
            PdpPerfOptManager pdpPerfOptManager = this.a.T2;
            ALambdaS47S0500000_7 aLambdaS47S0500000_7 = new ALambdaS47S0500000_7(this, actionContext, slcCommonAction, c328860Co5, actionUIContext, 4);
            pdpPerfOptManager.getClass();
            pdpPerfOptManager.LIZJ = aLambdaS47S0500000_7;
        }
        ThreadUtilKt.LIZIZ(new ALambdaS25S1110000_7(str, this, z, 4));
    }
}
