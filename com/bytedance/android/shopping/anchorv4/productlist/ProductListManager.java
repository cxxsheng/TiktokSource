package com.bytedance.android.shopping.anchorv4.productlist;

import X.C04E8;
import X.C04FT;
import X.C08TU;
import X.C0DV5;
import X.C331390CsA;
import X.C335110CyA;
import X.C357840Dtj;
import X.C362400E2p;
import X.C362800E4d;
import X.C363000E4x;
import X.InterfaceC333750Cvy;
import X.InterfaceC334240Cwl;
import X.InterfaceC362410E2q;
import X.RunnableC362950E4s;
import X.ViewOnLayoutChangeListenerC362910E4o;
import Y.ACListenerS44S0100000_7;
import Y.AConsumerS95S0100000_7;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IExplainChangeListener;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.PromotionParams;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.data.api.AnchorV4Api;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.productlist.api.ProductListParams;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductListResponse;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductExplainView;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListDragHandle;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpStarter;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS78S0110000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class ProductListManager implements InterfaceC362410E2q, IExplainChangeListener, C04E8 {
    public static final int z = C357840Dtj.LIZ(76);
    public final /* synthetic */ C0DV5 a;
    public final Context b;
    public final InterfaceC333750Cvy c;
    public final AnchorV4Param d;
    public final ViewGroup e;
    public final ProductListRecyclerView f;
    public final ProductExplainView g;
    public final Lazy h;
    public final Lazy i;
    public final RunnableC362950E4s j;
    public final C362800E4d k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public ProductItem f7050m;
    public final List<InterfaceC334240Cwl> n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ValueAnimator r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public ProductListDragHandle f7051t;
    public boolean u;
    public final Lazy v;
    public boolean w;
    public ProductListResponse x;
    public boolean y;

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.C04E8
    public final void LIZJ() {
        LJIIIIZZ(!this.q);
    }

    public final C331390CsA LJI() {
        return (C331390CsA) this.v.getValue();
    }

    @Override // X.C04E8
    public final void LIZ() {
        boolean z2;
        if (this.e.getTranslationX() > z / 2.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIIIZZ(z2);
    }

    public final void LJFF() {
        ProductListDragHandle productListDragHandle;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i = z;
        int translationX = (int) (i - this.e.getTranslationX());
        if (translationX == 0) {
            ProductListDragHandle productListDragHandle2 = this.f7051t;
            if (productListDragHandle2 != null) {
                productListDragHandle2.setHandlePosition(true);
            }
        } else if (translationX == i && (productListDragHandle = this.f7051t) != null) {
            productListDragHandle.setHandlePosition(false);
        }
        ProductListDragHandle productListDragHandle3 = this.f7051t;
        if (productListDragHandle3 != null) {
            ViewGroup.LayoutParams layoutParams = productListDragHandle3.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.rightMargin = ((int) (i - this.e.getTranslationX())) - C357840Dtj.LIZ(15);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productListDragHandle3, marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.LJIILJJIL():void");
    }

    @Override // X.C04E8
    public final void LIZIZ(float f) {
        LIZLLL(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(z, this.e.getTranslationX() + f)), 2);
    }

    public final void LJIIIIZZ(boolean z2) {
        this.y = true;
        if (this.o && this.s <= 0.0f) {
            if (!z2) {
                this.q = false;
                LJIILIIL(2, true);
            } else {
                this.q = true;
                LJIILIIL(2, false);
            }
        }
    }

    public final void LJII(boolean z2) {
        V4NativeParams nativeParams;
        ProductListParams productListParams;
        AnchorV4Param anchorV4Param = this.d;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && (productListParams = nativeParams.getProductListParams()) != null) {
            LJIIIZ(productListParams.copy(productListParams.authorId, productListParams.secAuthorId, productListParams.roomId, productListParams.scene, null, null, productListParams.ecomSceneId, productListParams.entranceInfo, productListParams.v3EventsAdditions, productListParams.extraParams), new ALambdaS78S0110000_7(z2, this, 1));
        }
    }

    public final void LJIILL(ProductItem productItem) {
        boolean z2;
        String promotionId;
        int iLLLLIL;
        if (productItem != null) {
            if (this.g.getVisibility() == 8) {
                z2 = true;
            } else {
                z2 = false;
            }
            ProductItem productItem2 = this.f7050m;
            if (productItem2 != null) {
                promotionId = productItem2.getPromotionId();
            } else {
                promotionId = null;
            }
            boolean z3 = !Intrinsics.areEqual(promotionId, productItem.getPromotionId());
            this.f7050m = productItem;
            this.g.setVisibility(0);
            ImageHelper.LJ(this.g.e, productItem.getCover(), C04FT.f, null, null, 120);
            this.g.setHighlight(Intrinsics.areEqual(productItem.getPromotionId(), this.l));
            if (z2 && ((iLLLLIL = this.k.LLLLIL(this.l)) == 0 || iLLLLIL == 1)) {
                Lazy lazy = UIUtils.LIZ;
                UIUtils.LIZIZ().post(new Runnable() { // from class: X.0DcP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ProductListManager productListManager = this.a;
                        int i = ProductListManager.z;
                        productListManager.LJIIJ(true);
                    }
                });
            }
            if (z3) {
                C331390CsA c331390CsALJI = LJI();
                String productId = productItem.getProductId();
                ProductExplainView productExplainView = this.g;
                Intrinsics.checkNotNull(productExplainView, "null cannot be cast to non-null type android.view.View");
                c331390CsALJI.LJ(1, productId, productExplainView);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(boolean r10) {
        /*
            r9 = this;
            r8 = 2
            if (r10 == 0) goto L9b
            X.0E4d r1 = r9.k
            java.lang.String r0 = r9.l
            int r2 = r1.LLLLIL(r0)
            if (r2 < 0) goto L4d
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r0 = r9.f
            int r6 = r0.getChildCount()
            if (r6 == 0) goto L4d
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r0 = r9.f
            r5 = 0
            android.view.View r3 = X.C363000E4x.LIZJ(r5, r0)
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r1 = r9.f
            int r0 = r1.getChildCount()
            r7 = 1
            int r0 = r0 - r7
            android.view.View r1 = X.C363000E4x.LIZJ(r0, r1)
            if (r3 == 0) goto L4d
            if (r1 == 0) goto L4d
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r0 = r9.f
            int r4 = r0.getChildAdapterPosition(r3)
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r0 = r9.f
            int r3 = r0.getChildAdapterPosition(r1)
            r0 = -1
            if (r4 == r0) goto L4d
            if (r3 == r0) goto L4d
            int r6 = r6 / r8
            int r0 = r4 - r6
            if (r2 < r0) goto L4e
            int r0 = r3 + r6
            if (r2 > r0) goto L4e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            LJIIJJI(r9, r0, r7)
        L4d:
            return
        L4e:
            if (r4 <= r2) goto L8a
            int r0 = r6 + 1
            if (r2 >= r0) goto L87
            int r6 = r6 + r2
        L55:
            if (r4 <= r2) goto L81
            if (r6 <= r4) goto L85
        L59:
            com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView r1 = r9.f
            if (r4 < 0) goto L6d
            X.0E4d r0 = r9.k
            int r0 = r0.getItemCount()
            if (r4 < r0) goto L7f
            X.0E4d r0 = r9.k
            int r0 = r0.getItemCount()
            int r5 = r0 + (-1)
        L6d:
            r1.scrollToPosition(r5)
            kotlin.Lazy r0 = com.bytedance.android.ec.core.utils.UIUtils.LIZ
            android.os.Handler r1 = com.bytedance.android.ec.core.utils.UIUtils.LIZIZ()
            X.0E4n r0 = new X.0E4n
            r0.<init>()
            r1.post(r0)
            return
        L7f:
            r5 = r4
            goto L6d
        L81:
            if (r6 >= r3) goto L85
            r4 = r3
            goto L59
        L85:
            r4 = r6
            goto L59
        L87:
            int r6 = r2 + 1
            goto L55
        L8a:
            X.0E4d r0 = r9.k
            int r1 = r0.getItemCount()
            int r1 = r1 - r2
            int r0 = r6 + 1
            if (r1 >= r0) goto L98
            int r6 = r2 - r6
            goto L55
        L98:
            int r6 = r2 + (-1)
            goto L55
        L9b:
            r0 = 0
            LJIIJJI(r9, r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.LJIIJ(boolean):void");
    }

    @Override // com.bytedance.android.ec.common.api.IExplainChangeListener
    public final void onExplainChange(PromotionParams params) {
        V4NativeParams nativeParams;
        ProductListParams productListParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.isCancel() && this.o) {
            String promotionId = params.getPromotionId();
            ProductItem productItem = this.f7050m;
            String promotionId2 = null;
            if (productItem != null) {
                promotionId2 = productItem.getPromotionId();
            }
            if (Intrinsics.areEqual(promotionId, promotionId2)) {
                return;
            }
            C362800E4d c362800E4d = this.k;
            Integer numValueOf = Integer.valueOf(c362800E4d.LLLLIL(params.getPromotionId()));
            if (numValueOf.intValue() >= 0) {
                ProductItem productItem2 = (ProductItem) ((ArrayList) c362800E4d.c).get(numValueOf.intValue());
                if (productItem2 != null) {
                    LJIILL(productItem2);
                    return;
                }
            }
            String promotionId3 = params.getPromotionId();
            if (promotionId3 != null) {
                String productId = params.getProductId();
                if (productId == null) {
                    productId = "";
                }
                AnchorV4Param anchorV4Param = this.d;
                if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && (productListParams = nativeParams.getProductListParams()) != null) {
                    LJIIIZ(productListParams.copy(productListParams.authorId, productListParams.secAuthorId, productListParams.roomId, productListParams.scene, promotionId3, productId, productListParams.ecomSceneId, productListParams.entranceInfo, productListParams.v3EventsAdditions, productListParams.extraParams), new ALambdaS78S0110000_7(this, true, 0));
                }
            }
        }
    }

    public final void LJIILIIL(final int i, boolean z2) {
        float f;
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float[] fArr = new float[2];
        fArr[0] = this.e.getTranslationX();
        if (z2) {
            f = 0.0f;
        } else {
            f = z;
        }
        fArr[1] = f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0E4i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ProductListManager productListManager = this.a;
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                productListManager.LIZLLL(((Float) animatedValue).floatValue(), i);
            }
        });
        valueAnimatorOfFloat.start();
        this.r = valueAnimatorOfFloat;
    }

    public final void LJIIIZ(ProductListParams productListParams, Function1<? super ProductListResponse, Unit> function1) {
        AnchorV4Api.LIZ.getClass();
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(C335110CyA.LIZIZ.fetchProductList(productListParams.getAuthorId(), productListParams.getSecAuthorId(), productListParams.getRoomId(), productListParams.getPromotionId(), productListParams.getProductId(), productListParams.getScene(), productListParams.getEcomSceneId(), productListParams.getEntranceInfo(), productListParams.getV3EventsAdditions(), productListParams.getExtraParams())).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 173), 34), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 174), 34));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C362400E2p.LIZ(disposableSubscribe, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(float r6, int r7) {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.e
            r0.setTranslationX(r6)
            r5.LJFF()
            java.util.List<X.0Cwl> r0 = r5.n
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        L10:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r2 = r3.next()
            X.0Cwl r2 = (X.InterfaceC334240Cwl) r2
            int r0 = com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.z
            float r1 = (float) r0
            android.view.ViewGroup r0 = r5.e
            float r0 = r0.getTranslationX()
            float r1 = r1 - r0
            int r0 = (int) r1
            r2.LIZ(r0)
            goto L10
        L2b:
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r4 = 1
            r3 = 0
            if (r1 == 0) goto L64
            int r0 = com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.z
            float r0 = (float) r0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L5f
            if (r1 == 0) goto L64
            r2 = 0
        L3c:
            boolean r0 = r5.p
            if (r0 == r2) goto L5f
            r5.p = r2
            r1 = 2
            r0 = 3
            if (r2 == 0) goto L66
            if (r7 == 0) goto L62
            if (r7 == r4) goto L60
            if (r7 != r0) goto L4d
            r1 = 4
        L4d:
            X.0CsA r0 = r5.LJI()
            r0.LIZLLL(r1, r3)
            com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem r0 = r5.f7050m
            if (r0 == 0) goto L5f
            X.0CsA r0 = r5.LJI()
            r0.LIZLLL(r1, r4)
        L5f:
            return
        L60:
            r1 = 3
            goto L4d
        L62:
            r1 = 1
            goto L4d
        L64:
            r2 = 1
            goto L3c
        L66:
            X.0CsA r3 = r5.LJI()
            if (r7 != r0) goto L6d
            r4 = 2
        L6d:
            r3.getClass()
            java.lang.String r1 = "show_type"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            r1 = 28
            java.lang.String r0 = "pro_detail_module_pack"
            X.C331390CsA.LIZJ(r3, r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.productlist.ProductListManager.LIZLLL(float, int):void");
    }

    public final void LJ(float f, final int i) {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ProductListDragHandle productListDragHandle;
        ProductListDragHandle productListDragHandle2;
        final float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(f, 1.0f), 0.0f);
        if (this.o) {
            if (fCoerceAtLeast == 0.0f) {
                ProductListDragHandle productListDragHandle3 = this.f7051t;
                if (productListDragHandle3 != null) {
                    productListDragHandle3.setVisibility(0);
                }
            } else if (fCoerceAtLeast > 0.5f && (productListDragHandle = this.f7051t) != null && productListDragHandle.getVisibility() == 0 && (productListDragHandle2 = this.f7051t) != null) {
                productListDragHandle2.setVisibility(8);
            }
        }
        ProductListDragHandle productListDragHandle4 = this.f7051t;
        Object parent = null;
        if (productListDragHandle4 != null) {
            parent = productListDragHandle4.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            if (ViewCompat.isLaidOut(view) && !view.isLayoutRequested()) {
                if (view.getHeight() > 0) {
                    float height = i + (fCoerceAtLeast * (view.getHeight() - i));
                    ProductListDragHandle productListDragHandle5 = this.f7051t;
                    if (productListDragHandle5 != null) {
                        ViewGroup.LayoutParams layoutParams = productListDragHandle5.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            int i2 = ProductListDragHandle.h;
                            marginLayoutParams.topMargin = (int) ((height - ProductListDragHandle.h) / 2.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productListDragHandle5, marginLayoutParams);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0E4g
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    view2.removeOnLayoutChangeListener(this);
                    if (view2.getHeight() > 0) {
                        float height2 = i + (fCoerceAtLeast * (view2.getHeight() - i));
                        ProductListDragHandle productListDragHandle6 = this.f7051t;
                        if (productListDragHandle6 != null) {
                            ViewGroup.LayoutParams layoutParams2 = productListDragHandle6.getLayoutParams();
                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                int i11 = ProductListDragHandle.h;
                                marginLayoutParams2.topMargin = (int) ((height2 - ProductListDragHandle.h) / 2.0f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productListDragHandle6, marginLayoutParams2);
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0E4s] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0E4e] */
    public ProductListManager(Context context, InterfaceC333750Cvy multiPdManager, AnchorV4Param anchorV4Param) {
        String promotionId;
        V4NativeParams nativeParams;
        ProductListParams productListParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiPdManager, "multiPdManager");
        this.a = new C0DV5();
        this.b = context;
        this.c = multiPdManager;
        this.d = anchorV4Param;
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d55, null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.e = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wpd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ProductListRecyclerView productListRecyclerView = (ProductListRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = productListRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ob1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ProductExplainView productExplainView = (ProductExplainView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = productExplainView;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_title), "findViewById(...)");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 390));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 391));
        this.j = new Runnable() { // from class: X.0E4s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.u = true;
            }
        };
        C362800E4d c362800E4d = new C362800E4d(context, new C08TU() { // from class: X.0E4e
            @Override // X.C08TU
            public final String LIZJ() {
                return this.LIZ.l;
            }

            @Override // X.C08TU
            public final void LIZ(View view, ProductItem item) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.LJI().LJ(0, item.getProductId(), view);
            }

            @Override // X.C08TU
            public final void LIZIZ(ProductItem item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
                ProductListManager productListManager = this.LIZ;
                if (productListManager.u) {
                    productListManager.u = false;
                    productListManager.LJIIL(item, false, Integer.valueOf(i));
                    Lazy lazy = UIUtils.LIZ;
                    QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), this.LIZ.j);
                    UIUtils.LIZIZ().postDelayed(this.LIZ.j, 1000L);
                }
            }
        });
        this.k = c362800E4d;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && (productListParams = nativeParams.getProductListParams()) != null) {
            promotionId = productListParams.getPromotionId();
        } else {
            promotionId = null;
        }
        this.l = promotionId;
        this.n = new ArrayList();
        this.u = true;
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(319));
        viewGroup.setTranslationX(z);
        ViewCompat.setNestedScrollingEnabled(productListRecyclerView, false);
        productListRecyclerView.setItemAnimator(null);
        productListRecyclerView.setLayoutManager(new LinearLayoutManager(productListRecyclerView.getContext()));
        productListRecyclerView.setAdapter(c362800E4d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productExplainView, new ACListenerS44S0100000_7(this, 18));
        productListRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0E4m
            public boolean a;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (i != 0) {
                    if (i == 1) {
                        this.b.y = true;
                        this.a = true;
                        return;
                    }
                    return;
                }
                if (this.a) {
                    C331390CsA c331390CsALJI = this.b.LJI();
                    c331390CsALJI.getClass();
                    C331390CsA.LIZJ(c331390CsALJI, "live_pro_show_module_slide", null, 30);
                }
                this.a = false;
            }
        });
        LJII(true);
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            ILiveCommerceService.DefaultImpls.addExplainChangeListener$default(iLiveCommerceService, this, null, 2, null);
        }
    }

    public static void LJIIJJI(final ProductListManager productListManager, Integer num, int i) {
        boolean z2;
        final int iLLLLIL;
        LinearLayoutManager linearLayoutManager;
        int height = 0;
        if ((i & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 2) == 0 && num != null) {
            productListManager.getClass();
            iLLLLIL = num.intValue();
        } else {
            iLLLLIL = productListManager.k.LLLLIL(productListManager.l);
        }
        if (iLLLLIL >= 0 && iLLLLIL < productListManager.k.getItemCount()) {
            if (z2) {
                final Context context = productListManager.f.getContext();
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0E4u
                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateTimeForDeceleration(int i2) {
                        return 150;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateTimeForScrolling(int i2) {
                        return 50;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                        return (i5 / 2) - (i2 + ((i3 - i2) / 2));
                    }
                };
                linearSmoothScroller.setTargetPosition(iLLLLIL);
                RecyclerView.LayoutManager layoutManager = productListManager.f.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.startSmoothScroll(linearSmoothScroller);
                    return;
                }
                return;
            }
            ProductListRecyclerView productListRecyclerView = productListManager.f;
            if (ViewCompat.isLaidOut(productListRecyclerView) && !productListRecyclerView.isLayoutRequested()) {
                View viewLIZJ = C363000E4x.LIZJ(0, productListManager.f);
                if (viewLIZJ != null) {
                    height = ((productListRecyclerView.getHeight() - viewLIZJ.getHeight()) / 2) - productListRecyclerView.getPaddingTop();
                }
                RecyclerView.LayoutManager layoutManager2 = productListManager.f.getLayoutManager();
                if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iLLLLIL, height);
                }
                productListManager.f.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC362910E4o(productListManager));
                return;
            }
            productListRecyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0E4f
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    LinearLayoutManager linearLayoutManager2;
                    view.removeOnLayoutChangeListener(this);
                    int height2 = 0;
                    View viewLIZJ2 = C363000E4x.LIZJ(0, this.a.f);
                    if (viewLIZJ2 != null) {
                        height2 = ((view.getHeight() - viewLIZJ2.getHeight()) / 2) - view.getPaddingTop();
                    }
                    RecyclerView.LayoutManager layoutManager3 = this.a.f.getLayoutManager();
                    if ((layoutManager3 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager3) != null) {
                        linearLayoutManager2.scrollToPositionWithOffset(iLLLLIL, height2);
                    }
                    ProductListManager productListManager2 = this.a;
                    productListManager2.f.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC362910E4o(productListManager2));
                }
            });
        }
    }

    public final void LJIIL(final ProductItem productItem, boolean z2, Integer num) {
        this.y = true;
        if (Intrinsics.areEqual(this.l, productItem.getPromotionId())) {
            return;
        }
        C331390CsA c331390CsALJI = LJI();
        String productId = productItem.getProductId();
        ViewGroup view = this.e;
        c331390CsALJI.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        c331390CsALJI.LIZIZ(view, C331390CsA.LIZ(z2 ? 1 : 0, num), "click_product", MapsKt__MapsKt.mapOf(TuplesKt.to("product_entrance_style", "pd_live_list_product"), TuplesKt.to("product_id", productId), TuplesKt.to("is_explain", String.valueOf(z2 ? 1 : 0))), 2, null);
        this.l = productItem.getPromotionId();
        C362800E4d c362800E4d = this.k;
        String promotionId = productItem.getPromotionId();
        Integer num2 = c362800E4d.d;
        if (num2 != null && num2.intValue() >= 0) {
            c362800E4d.notifyItemChanged(num2.intValue());
        }
        Integer numValueOf = Integer.valueOf(c362800E4d.LLLLIL(promotionId));
        if (numValueOf.intValue() >= 0) {
            int iIntValue = numValueOf.intValue();
            c362800E4d.notifyItemChanged(iIntValue);
            c362800E4d.d = Integer.valueOf(iIntValue);
        }
        LJIILL(this.f7050m);
        LJIIJ(true);
        LJII(false);
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZIZ().postDelayed(new Runnable() { // from class: X.0D0A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String sourceBtmToken;
                V4NativeParams nativeParams;
                ProductListManager productListManager = this.a;
                ProductItem productItem2 = productItem;
                productListManager.getClass();
                String preDetailImg = productItem2.getPreDetailImg();
                if (preDetailImg != null) {
                    C1886380z4z.LJII.getClass();
                    ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZ("goods_detail_product_list_preload"), preDetailImg, null, Priority.IMMEDIATE, null, null, true);
                }
                ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                String detailUrl = productItem2.getDetailUrl();
                AnchorV4Param anchorV4Param = productListManager.d;
                if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                    sourceBtmToken = nativeParams.getSourceBtmToken();
                } else {
                    sourceBtmToken = null;
                }
                String strAppendOrReplaceParamsToSchema = eCUrlUtil.appendOrReplaceParamsToSchema(detailUrl, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source_btm_token", sourceBtmToken)));
                if (strAppendOrReplaceParamsToSchema != null) {
                    Context context = productListManager.b;
                    Uri uri = Uri.parse(strAppendOrReplaceParamsToSchema);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    new PdpStarter(context, uri, new PdpCustomizableParams(false, null, null, false, null, null, null, null, null, null, null, productItem2.getPreDetailImg(), null, null, null, null, null, new WeakReference(productListManager.c), null)).LJIIIIZZ();
                }
            }
        }, 150L);
    }
}
