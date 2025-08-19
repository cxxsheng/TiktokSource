package com.bytedance.android.shopping.new_cart.container;

import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.core.slice.ectag.ECTagTemplatePreload;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartTemplateMgr {
    public static WeakReference<CartSliceCustomWidgetAdapterComponent> adapterComponent;
    public static final CartTemplateMgr INSTANCE = new CartTemplateMgr();
    public static final AtomicBoolean isInjectWidgets = new AtomicBoolean(false);
    public static final Function0<CartSliceCustomWidgetAdapterComponent> currentAdapterComponentProvider = AFLambdaS303S0000000_7.get$arr$(425);
    public static final Lazy preloadInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(428));

    public final SlcGeckoChannelPreloadInfo getPreloadInfo() {
        return (SlcGeckoChannelPreloadInfo) preloadInfo$delegate.getValue();
    }

    public final void injectCustomWidget() {
        List listListOf;
        if (!isInjectWidgets.compareAndSet(false, true)) {
            return;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        sliceRender.registerCustomElement("ECCartSlideContainer", AFLambdaS359S0000000_7.get$arr$(235));
        sliceRender.registerCustomElement("ECCartCounter", AFLambdaS359S0000000_7.get$arr$(236));
        sliceRender.registerCustomElement("ECCartCountDown", AFLambdaS359S0000000_7.get$arr$(237));
        sliceRender.registerCustomElement("ECCartTabContainer", AFLambdaS359S0000000_7.get$arr$(238));
        sliceRender.registerCustomElement("ECCartLoadingCircle", AFLambdaS359S0000000_7.get$arr$(239));
        sliceRender.registerCustomElement("ECCartLynxPendant", AFLambdaS359S0000000_7.get$arr$(ReportExperiment.MASK_REPORT));
        if (((Boolean) CartSettingUtils.LIZ.getValue()).booleanValue()) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new BaseSlcPoolCreator[]{new BaseSlcPoolCreator() { // from class: X.0DuO
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "ECCartCountDown";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return 6;
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DuP
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "ECCartCounter";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return 6;
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DkL
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "View";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    Lazy lazy = CartSettingUtils.LIZ;
                    return ((Number) CartSettingUtils.LIZLLL.getValue()).intValue();
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DkN
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "Text";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    Lazy lazy = CartSettingUtils.LIZ;
                    return ((Number) CartSettingUtils.LIZIZ.getValue()).intValue();
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DkM
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "Image";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    Lazy lazy = CartSettingUtils.LIZ;
                    return ((Number) CartSettingUtils.LIZJ.getValue()).intValue();
                }
            }});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new BaseSlcPoolCreator[]{new BaseSlcPoolCreator() { // from class: X.0DuO
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "ECCartCountDown";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return 6;
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DuP
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "ECCartCounter";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return 6;
                }
            }});
        }
        SliceRender.LIZLLL("yata_cart", listListOf);
    }

    public final void updateCurrentAdapter(CartSliceCustomWidgetAdapterComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        adapterComponent = new WeakReference<>(component);
    }

    @JvmStatic
    public static final void preload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECTagTemplatePreload.LIZ(context);
        Lazy lazy = CartCommonLog.LIZ;
        CartCommonLog.LIZ("NewCartStarter", AFLambdaS303S0000000_7.get$arr$(426));
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "yata_cart", "ecom_cart_card_template", C599240NVn.LIZIZ(context), AFLambdaS303S0000000_7.get$arr$(427), null, 16, null);
    }
}
