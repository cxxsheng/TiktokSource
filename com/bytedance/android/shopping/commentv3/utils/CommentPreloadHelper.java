package com.bytedance.android.shopping.commentv3.utils;

import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;

/* loaded from: classes53.dex */
public final class CommentPreloadHelper {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        SliceRender.INSTANCE.registerCustomElement("ECCommentVideo", AFLambdaS359S0000000_7.get$arr$(162));
    }

    public static void LIZIZ(Context context) {
        if (context == null && (context = ECAppInfoService.INSTANCE.getApplicationContext()) == null) {
            ECLogService.INSTANCE.tag("CommentPreloadHelper_v3").i("preloadSliceTemplate, ctx is null");
        } else {
            SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "ec_comment", "ecommerce_comment_slice", C599240NVn.LIZIZ(context), AFLambdaS303S0000000_7.get$arr$(366), null, 16, null);
        }
    }
}
