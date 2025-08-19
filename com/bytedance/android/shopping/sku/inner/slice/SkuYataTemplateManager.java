package com.bytedance.android.shopping.sku.inner.slice;

import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataTemplateManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "yata_sku", "ecom_sku_pannel_template", C599240NVn.LIZIZ(context), AFLambdaS303S0000000_7.get$arr$(692), null, 16, null);
    }
}
