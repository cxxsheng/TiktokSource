package com.ss.android.ugc.aweme.commerce.sdk.assistant.util;

import android.content.Context;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.slice.api.ISliceInitService;
import com.bytedance.forest.Forest;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class SliceHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public static boolean LIZIZ;

    public static void LIZIZ() {
        ISliceInitService iSliceInitService = (ISliceInitService) ECSdk.INSTANCE.getService(ISliceInitService.class);
        if (iSliceInitService != null) {
            iSliceInitService.initSlice();
        }
        if (!LIZIZ) {
            LIZIZ = true;
        }
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "shopping_guide", "ecom_llm_shopping_guide_slice_template", (Forest) LIZ.getValue(), new ALambdaS845S0100000_14(new SlcGeckoChannelPreloadInfo(null, null, false), 851), null, 16, null);
    }

    public static Pair LIZ(Context context) {
        if (context == null) {
            return null;
        }
        ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(context, "shopping_guide");
        SlcExprCacheManager exprCache = pageLoader.getExprCache();
        if (exprCache == null) {
            exprCache = new SlcExprCacheManager(1000);
        }
        SlcRenderContext slcRenderContext = new SlcRenderContext(context, "shopping_guide", new SlcExprContext(exprCache));
        slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
        pageLoader.preCreateTemplateView(slcRenderContext);
        return TuplesKt.to(slcRenderContext, pageLoader);
    }
}
