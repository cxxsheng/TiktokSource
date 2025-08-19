package com.bytedance.android.shopping.slice;

import X.C323870Cg2;
import X.C325170Ci8;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.sku.CommonMarqueeView;
import com.bytedance.android.ecom.arch.SliceContainer;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.slice.elements.scrollx.SlcPDPScrollListViewManager;
import com.bytedance.android.shopping.slice.elements.scrollx.SlcPDPScrollScrollElementViewManager;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class PdpSliceRegister$register$1 extends Lambda implements Function0<Unit> {
    public PdpSliceRegister$register$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        if (!PdpSliceRegister.LIZIZ) {
            PdpSliceRegister.LIZIZ = true;
            SliceRender sliceRender = SliceRender.INSTANCE;
            sliceRender.registerCustomElement("PDPMarqueeView", (AnonymousClass1) new Function1<SlcTemplateContext, BaseSlcViewManager<?>>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$register$1.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ BaseSlcViewManager<?> invoke(SlcTemplateContext slcTemplateContext) {
                    final SlcTemplateContext it = slcTemplateContext;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new BaseSlcViewGroupManager<CommonMarqueeView>(it) { // from class: X.0Dis
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
                        public final void LJIJ() {
                            ((CommonMarqueeView) getView()).LIZ();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(it);
                            Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                            setEnableBeforeBindData(true);
                            this.L4 = true;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final View onCreateView(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            return new CommonMarqueeView(context, null, 6);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void onAfterBindSelf(Map<String, ? extends Object> dataCtx) {
                            Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                            super.onAfterBindSelf(dataCtx);
                            ((CommonMarqueeView) getView()).LIZJ();
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void onAfterCreateView(View view) {
                            final CommonMarqueeView view2 = (CommonMarqueeView) view;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            super.onAfterCreateView(view2);
                            view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Dix
                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewAttachedToWindow(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                    view2.LIZJ();
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewDetachedFromWindow(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                    view2.LIZLLL();
                                }
                            });
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> dataCtx) {
                            Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                            if (((CommonMarqueeView) getView()).g) {
                                setDisableBindDataOnce(true);
                            }
                            super.onBeforeBindData(dataCtx);
                            return dataCtx;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void onAfterInitView(SlcElement slcElement) {
                            super.onAfterInitView(slcElement);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), new FrameLayout.LayoutParams(-1, -2));
                            ((CommonMarqueeView) getView()).setInterval(3000);
                            ((CommonMarqueeView) getView()).setItemSpacing(C357840Dtj.LIZIZ(4));
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void onUpdateProp(Map<String, ? extends Object> props) {
                            Intrinsics.checkNotNullParameter(props, "props");
                            ((CommonMarqueeView) getView()).setInterval((int) (C0DZ4.LJIJ("time_switch_interval", props, 3.0f) * 1000.0f));
                            ((CommonMarqueeView) getView()).setScrollDuration((int) (C0DZ4.LJIJ("time_animation_interval", props, 0.4f) * 1000.0f));
                            boolean z = false;
                            int iLJFF = C0DZ4.LJFF(props.get("scroll_direction"), 0);
                            CommonMarqueeView commonMarqueeView = (CommonMarqueeView) getView();
                            if (iLJFF == 0) {
                                z = true;
                            }
                            commonMarqueeView.setOrientation(z);
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
                        public final void LJIJJ(BaseSlcViewManager<?> childViewManager, int i, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
                            childViewManager.applyLayout(0, 0, childViewManager.getView().getWidth(), childViewManager.getView().getHeight());
                        }
                    };
                }
            });
            sliceRender.registerCustomElement("PdpTitleView", (AnonymousClass2) new Function1<SlcTemplateContext, BaseSlcViewManager<?>>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$register$1.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ BaseSlcViewManager<?> invoke(SlcTemplateContext slcTemplateContext) {
                    final SlcTemplateContext it = slcTemplateContext;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SlcFlexElementViewManager(it) { // from class: X.0Cic
                        public boolean M4;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(it);
                            Intrinsics.checkNotNullParameter(it, "context");
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void onUpdateProp(Map<String, ? extends Object> props) {
                            Intrinsics.checkNotNullParameter(props, "props");
                            this.M4 = ExtensionsKt.getBoolean(props, "can_show_tag", false);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                        /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
                        /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View] */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void applyLayout(int i, int i2, int i3, int i4) {
                            super.applyLayout(i, i2, i3, i4);
                            if (getChildCount() < 2) {
                                return;
                            }
                            View view = ViewKt.getChildren(getView()).get(0);
                            View view2 = ViewKt.getChildren(getView()).get(getChildCount() - 1);
                            if (view.getMeasuredWidth() >= getView().getMeasuredWidth() - 1 && this.M4) {
                                view.layout(view.getLeft(), view.getTop(), view.getRight() - view2.getMeasuredWidth(), view.getBottom());
                            } else {
                                view2.layout(0, 0, 0, 0);
                            }
                        }
                    };
                }
            });
            sliceRender.registerCustomElement("ECDetailActivityCountdown", (AnonymousClass3) new Function1<SlcTemplateContext, BaseSlcViewManager<?>>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$register$1.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ BaseSlcViewManager<?> invoke(SlcTemplateContext slcTemplateContext) {
                    SlcTemplateContext it = slcTemplateContext;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new C325170Ci8(it);
                }
            });
            sliceRender.registerCustomElement("ECDetailSimpleCountdown", (AnonymousClass4) new Function1<SlcTemplateContext, BaseSlcViewManager<?>>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$register$1.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ BaseSlcViewManager<?> invoke(SlcTemplateContext slcTemplateContext) {
                    SlcTemplateContext it = slcTemplateContext;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new C323870Cg2(it);
                }
            });
            sliceRender.registerCustomElement("PDPScroll", (AnonymousClass5) new Function1<SlcTemplateContext, BaseSlcViewManager<?>>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$register$1.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ BaseSlcViewManager<?> invoke(SlcTemplateContext slcTemplateContext) {
                    SlcTemplateContext it = slcTemplateContext;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (ECExperiments.LJIIJ()) {
                        return new SlcPDPScrollListViewManager(it);
                    }
                    return new SlcPDPScrollScrollElementViewManager(it);
                }
            });
            sliceRender.registerCustomElement("PDPFlexWidthView", (AnonymousClass6) new Function1<SlcTemplateContext, BaseSlcViewManager<?>>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$register$1.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ BaseSlcViewManager<?> invoke(SlcTemplateContext slcTemplateContext) {
                    final SlcTemplateContext it = slcTemplateContext;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SlcFlexElementViewManager(it) { // from class: X.0D29
                        public boolean M4;
                        public int N4;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(it);
                            Intrinsics.checkNotNullParameter(it, "context");
                            this.M4 = true;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
                        public final void onUpdateProp(Map<String, ? extends Object> props) {
                            Intrinsics.checkNotNullParameter(props, "props");
                            if (props.get("default_hide") != null && props.get("buffer") != null) {
                                this.M4 = C0DZ4.LIZ(props.get("default_hide"));
                                this.N4 = C0DZ4.LJFF(props.get("buffer"), 0);
                            }
                        }

                        /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
                        /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View] */
                        /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
                        @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
                        public final void LJIJJ(BaseSlcViewManager<?> childViewManager, int i, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
                            if (this.M4) {
                                if (i3 > getView().getWidth()) {
                                    childViewManager.applyLayout(i, i2, i, i4);
                                    return;
                                } else {
                                    childViewManager.applyLayout(i, i2, i3, i4);
                                    return;
                                }
                            }
                            if (this.N4 + i < i3 && i3 < getView().getWidth()) {
                                childViewManager.applyLayout(i, i2, i3, i4);
                            } else if (i >= getView().getWidth()) {
                                childViewManager.applyLayout(i, i2, i, i4);
                            } else {
                                childViewManager.applyLayout(i, i2, i3, i4);
                            }
                        }
                    };
                }
            });
            sliceRender.registerCustomElement("PdpAutoLocationView", AFLambdaS359S0000000_7.get$arr$(302));
            sliceRender.registerCustomElement("PdpSecLineCouponView", AFLambdaS359S0000000_7.get$arr$(303));
            sliceRender.registerCustomElement("PDPShopRecommendScrollView", AFLambdaS359S0000000_7.get$arr$(304));
            sliceRender.registerCustomElement("PDPShopRecommendContainerScrollView", AFLambdaS359S0000000_7.get$arr$(292));
            sliceRender.registerCustomElement("PDPOverLay", AFLambdaS359S0000000_7.get$arr$(293));
            sliceRender.registerCustomElement("PdpLiveView", AFLambdaS359S0000000_7.get$arr$(294));
            sliceRender.registerCustomElement("PdpNavBGLayer", AFLambdaS359S0000000_7.get$arr$(295));
            sliceRender.registerCustomElement("PDPLottieView", AFLambdaS359S0000000_7.get$arr$(296));
            sliceRender.registerCustomElement("PdpTransformView", AFLambdaS359S0000000_7.get$arr$(297));
            sliceRender.registerCustomElement("PDPLiveHotSaleComponent", AFLambdaS359S0000000_7.get$arr$(298));
            SliceContainer sliceContainer = SliceContainer.INSTANCE;
            sliceContainer.registerFallbackParser(AFLambdaS359S0000000_7.get$arr$(299));
            sliceContainer.registerCustomSlice("PdpVO", ComponentDTO.class, AFLambdaS359S0000000_7.get$arr$(300));
            sliceContainer.registerCustomSlice("Lynx", TemplateSlice.class, AFLambdaS359S0000000_7.get$arr$(301));
        }
        return Unit.INSTANCE;
    }
}
