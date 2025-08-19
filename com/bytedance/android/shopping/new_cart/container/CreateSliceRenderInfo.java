package com.bytedance.android.shopping.new_cart.container;

import X.C345070DXy;
import X.InterfaceC1896310zL0;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import com.facebook.common.executors.HandlerExecutorServiceImpl;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class CreateSliceRenderInfo {
    public YataSliceRenderInfo LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C345070DXy LIZLLL;
    public final Lazy LJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DXy] */
    public CreateSliceRenderInfo() {
        ECSettingKeys eCSettingKeys = ECSettingKeys.INSTANCE;
        this.LIZIZ = eCSettingKeys.getCART_ENTER_PERF_OPT_V1().LIZIZ();
        this.LIZJ = eCSettingKeys.getCART_ENTER_PERF_OPT_V1().LJ();
        Lazy lazy = UIUtils.LIZ;
        final Handler handlerLIZIZ = UIUtils.LIZIZ();
        this.LIZLLL = new HandlerExecutorServiceImpl(handlerLIZIZ) { // from class: X.0DXy
            @Override // com.facebook.common.executors.HandlerExecutorServiceImpl, java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (runnable != null) {
                    Lazy lazy2 = UIUtils.LIZ;
                    if (UIUtils.LIZJ()) {
                        runnable.run();
                    } else {
                        AsyncStackHandler.postAtFrontOfQueue(UIUtils.LIZIZ(), runnable);
                    }
                }
            }
        };
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(429));
    }

    public final void LIZ(Context context) {
        Float fValueOf;
        float fFloatValue;
        float fFloatValue2;
        Float currentFontScale;
        Float currentFontScale2;
        if (context != null) {
            YataSliceRenderInfo yataSliceRenderInfoCreate = YataSliceRenderInfo.Companion.create(context, "yata_cart");
            SlcRenderContext slcRenderContext = yataSliceRenderInfoCreate.getSlcRenderContext();
            if (slcRenderContext != null) {
                SlcDisplayMetrics.Companion companion = SlcDisplayMetrics.Companion;
                if (CartSettingUtils.LIZIZ() && (currentFontScale2 = ECAppInfoService.INSTANCE.getCurrentFontScale()) != null) {
                    fFloatValue = currentFontScale2.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                if (CartSettingUtils.LIZIZ() && (currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale()) != null) {
                    fFloatValue2 = currentFontScale.floatValue();
                } else {
                    fFloatValue2 = 1.0f;
                }
                slcRenderContext.setDisplayMetrics(companion.getSlcDisplayMetricsOnWidthAndScale(375.0f, fFloatValue2, fFloatValue));
                slcRenderContext.setScaleProvider(new InterfaceC1896310zL0() { // from class: X.0D5m
                    @Override // X.InterfaceC1896310zL0
                    public final float LIZ(String customScaleKey) {
                        Intrinsics.checkNotNullParameter(customScaleKey, "customScaleKey");
                        if (CartSettingUtils.LIZIZ() && Intrinsics.areEqual(customScaleKey, "view_only_with_1.15_large")) {
                            return RangesKt___RangesKt.coerceAtMost(1.15f, LargeFontModeUtil.LIZ());
                        }
                        return 0.0f;
                    }

                    @Override // X.InterfaceC1896310zL0
                    public final float LIZIZ(String customScaleKey) {
                        Intrinsics.checkNotNullParameter(customScaleKey, "customScaleKey");
                        if (CartSettingUtils.LIZIZ() && Intrinsics.areEqual(customScaleKey, "view_only_with_1.15_large")) {
                            return RangesKt___RangesKt.coerceAtMost(1.15f, LargeFontModeUtil.LIZ());
                        }
                        return 0.0f;
                    }
                });
                slcRenderContext.setEnableLynxTypeface(ECSettingKeys.getEC_CART_CONFIG().LJIIJ());
                slcRenderContext.setEnableHitSlop(ECSettingKeys.getEC_CART_CONFIG().LJIIIZ());
                slcRenderContext.setClickDebounceDefaultValue(ECSettingKeys.getEC_CART_CONFIG().LJFF());
                slcRenderContext.setClickInterval(ECSettingKeys.getEC_CART_CONFIG().LJ());
            }
            if (!this.LIZIZ && slcRenderContext != null) {
                slcRenderContext.setFrescoFadeDuration(0);
            }
            if (this.LIZJ && slcRenderContext != null) {
                slcRenderContext.setImageLoaderHook(new ISlcImageLoaderHook() { // from class: X.0D4m
                    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
                    public final ImageRequest LIZIZ(Uri uri) {
                        return null;
                    }

                    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
                    public final void LIZJ(Object controller) throws IllegalAccessException, IllegalArgumentException {
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        if (controller instanceof SlcPipelineDraweeController) {
                            ((SlcPipelineDraweeController) controller).setUiThreadImmediateExecutor(this.LIZ.LIZLLL);
                            return;
                        }
                        Field field = (Field) this.LIZ.LJ.getValue();
                        if (field == null) {
                            return;
                        }
                        field.set(controller, this.LIZ.LIZLLL);
                    }

                    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
                    public final boolean LIZ(Uri uri, SlcAsyncImageElementView imageView, C1884660z2D imageFetchCancelTag, Object obj, C1884610z28 callback) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(imageView, "imageView");
                        Intrinsics.checkNotNullParameter(imageFetchCancelTag, "imageFetchCancelTag");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        return C337050D3c.LIZ.LIZ(uri, imageView, imageFetchCancelTag, obj, callback);
                    }
                });
            }
            if (CartSettingUtils.LIZIZ()) {
                fValueOf = ECAppInfoService.INSTANCE.getCurrentFontScale();
            } else {
                fValueOf = Float.valueOf(1.0f);
            }
            if (slcRenderContext != null) {
                slcRenderContext.setCustomGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("large_font_scale", fValueOf)));
            }
            this.LIZ = yataSliceRenderInfoCreate;
        }
    }
}
