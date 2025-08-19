package com.bytedance.android.shopping.sku.inner.controller;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataEventController {
    public final SkuYataFragment LIZ;
    public final CloseHalfSkuSubscriber LIZIZ;

    public final class CloseHalfSkuSubscriber implements IECJsEventSubscriber {
        public CloseHalfSkuSubscriber() {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            Lazy lazy = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataEventCenter", AFLambdaS303S0000000_7.get$arr$(685));
            SkuYataEventController.this.LIZ.getViewModel().c.LJ.updateCloseType(2);
            SkuYataEventController.this.LIZ.dismissAllowingStateLoss();
        }
    }

    public SkuYataEventController(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = new CloseHalfSkuSubscriber();
    }
}
