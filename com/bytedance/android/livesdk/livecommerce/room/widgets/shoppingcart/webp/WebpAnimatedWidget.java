package com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp;

import X.AbstractC20528215Ef;
import X.C0OV6;
import X.C0XNL;
import X.C15FM;
import X.C1800306uc;
import X.C1902490zUy;
import X.C1GFL;
import X.C2347201Gnb;
import X.InterfaceC2347251Gng;
import X.InterfaceC2347291Gnk;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS115S0110000_51;
import kotlin.jvm.internal.ALambdaS21S0120000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class WebpAnimatedWidget extends FrameLayout implements InterfaceC2347291Gnk {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f6871m;
    public Map<Integer, View> a;
    public boolean b;
    public AbstractC20528215Ef c;
    public InterfaceC2347251Gng d;
    public final C0OV6 e;
    public final CartCardLinkedAnimController f;
    public final Lazy g;
    public final Map<String, DraweeController> h;
    public final Map<String, DraweeController> i;
    public boolean j;
    public boolean k;
    public boolean l;

    @Override // X.InterfaceC2347291Gnk
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2347291Gnk
    public final boolean LIZ() {
        return this.l;
    }

    @Override // X.InterfaceC2347241Gnf
    public InterfaceC2347251Gng getController() {
        return this.d;
    }

    public final AbstractC20528215Ef getDefaultImageAdapter() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2347201Gnb.LIZ = false;
        ECLiveEntranceMonitor.trace("onDetachedFromWindow", "WebpAnimatedWidget", false);
    }

    private final AbstractC20528215Ef getCustomImageAdapter() {
        Lazy lazy = EnterRequestHandler.LIZ;
        String strLIZIZ = EnterRequestHandler.LIZIZ();
        if (strLIZIZ != null) {
            return new C15FM(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ));
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2347201Gnb.LIZ = true;
        if (this.e.LJIL()) {
            this.e.LJJIIJ().LJJIIJZLJL().LLFZ();
        } else {
            boolean z = EntryController.T1;
            ControllerCenter.LJ(null, null).LLFZ();
        }
        ECLiveEntranceMonitor.trace("onAttachedToWindow", "WebpAnimatedWidget", false);
        f6871m = true;
    }

    @Override // X.InterfaceC2347241Gnf
    public void setController(InterfaceC2347251Gng interfaceC2347251Gng) {
        this.d = interfaceC2347251Gng;
    }

    public final void setD3Room(boolean z) {
        this.k = z;
    }

    public final void setDefaultImageAdapter(AbstractC20528215Ef abstractC20528215Ef) {
        this.c = abstractC20528215Ef;
    }

    public final void setEnableLinkedAnimation(boolean z) {
        this.l = z;
    }

    @Override // X.InterfaceC2347241Gnf
    public final void LIZLLL(AbstractC20528215Ef abstractC20528215Ef) {
        if (LJ(R.id.kd5).getVisibility() != 0) {
            return;
        }
        if (abstractC20528215Ef == null && (abstractC20528215Ef = getCustomImageAdapter()) == null && (abstractC20528215Ef = this.c) == null) {
            return;
        }
        LJII(abstractC20528215Ef, false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.b) {
            System.out.println((Object) "Django: WebpAnimatedWidget:onDrawEnd");
        }
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.shoppingcart.webp.WebpAnimatedWidget", "com_bytedance_android_livesdk_livecommerce_room_widgets_shoppingcart_webp_WebpAnimatedWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2347291Gnk
    public final void LIZJ(C15FM cartImageAdapter, boolean z) {
        Intrinsics.checkNotNullParameter(cartImageAdapter, "cartImageAdapter");
        LJII(cartImageAdapter, true, z);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (f6871m) {
            f6871m = false;
            ECLiveEntranceMonitor.trace("onMeasure", "WebpAnimatedWidget", false);
        }
    }

    public final void LJFF(float f, String str) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ((TextView) LJ(R.id._2_y_res_0x7f0abe06)).setText(str);
        ViewGroup.LayoutParams layoutParams = LJ(R.id._2_y_res_0x7f0abe06).getLayoutParams();
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, C1800306uc.LIZ(f));
        }
    }

    public final void LJI(int i, boolean z) {
        boolean z2;
        if (!z) {
            this.j = false;
            LJ(R.id._2_y_res_0x7f0abe06).setVisibility(8);
            return;
        }
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        LJ(R.id._2_y_res_0x7f0abe06).setVisibility(0);
        if (i <= 0) {
            LJ(R.id._2_y_res_0x7f0abe06).setVisibility(8);
            return;
        }
        if (i < 10) {
            LJFF(-2.0f, String.valueOf(i));
        } else if (i < 100) {
            LJFF(-4.0f, String.valueOf(i));
        } else {
            LJFF(-6.0f, "99+");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WebpAnimatedWidget(android.content.Context r6, com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r7, X.C0OV6 r8) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "entryController"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "roomContextController"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r1 = 0
            r3 = 0
            r5.<init>(r6, r1, r3)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.a = r0
            r5.e = r8
            boolean r0 = r8.LJIL()
            if (r0 == 0) goto Lb6
            X.1GmK r0 = r8.LJIILLIIL()
            if (r0 == 0) goto Lce
            X.06eo r0 = r0.nl1()
            if (r0 == 0) goto Lce
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController r4 = (com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController) r4
        L35:
            r5.f = r4
            r0 = 41
            kotlin.jvm.internal.AFLambdaS349S0000000_51 r0 = kotlin.jvm.internal.AFLambdaS349S0000000_51.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS349S0000000_51 r0 = (kotlin.jvm.internal.AFLambdaS349S0000000_51) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r5.g = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.h = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.i = r0
            r2 = 2131562223(0x7f0d0eef, float:1.8749869E38)
            r0 = 1
            com.bytedance.android.ec.core.plugin.PluginResourcesKt.inflate(r6, r2, r5, r0)
            r0 = 2131371181(0x7f0a24ad, float:1.836239E38)
            android.view.View r0 = r5.LJ(r0)
            com.facebook.drawee.view.DraweeView r0 = (com.facebook.drawee.view.DraweeView) r0
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            r0.setFadeDuration(r3)
            r5.setClipChildren(r3)
            if (r4 == 0) goto L7c
            r4.LJFF = r5
            r0 = 2131383695(0x7f0a558f, float:1.838777E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r4.LJI = r0
        L7c:
            r0 = 2131386298(0x7f0a5fba, float:1.839305E38)
            android.view.View r0 = r5.LJ(r0)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto Lb5
            boolean r0 = r8.LJIL()
            if (r0 != 0) goto L93
            X.0OV6 r8 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r1, r1)
        L93:
            boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.isUseNewCartIconStyle()
            if (r0 == 0) goto Ld1
            boolean r0 = r8.LJJL()
            if (r0 != 0) goto Ld1
            r1 = 38
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            r2.width = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            r2.height = r0
        Lb5:
            return
        Lb6:
            X.0OV6 r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r1, r1)
            X.1GmK r0 = r0.LJIILLIIL()
            if (r0 == 0) goto Lce
            X.06eo r0 = r0.nl1()
            if (r0 == 0) goto Lce
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController r4 = (com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController) r4
            goto L35
        Lce:
            r4 = r1
            goto L35
        Ld1:
            r1 = 36
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            r2.width = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            r2.height = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp.WebpAnimatedWidget.<init>(android.content.Context, com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController, X.0OV6):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2347291Gnk
    public final void LIZIZ(boolean z, C15FM smallCardImageAdapter, C15FM cartImageAdapter) {
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(smallCardImageAdapter, "smallCardImageAdapter");
        Intrinsics.checkNotNullParameter(cartImageAdapter, "cartImageAdapter");
        LJII(cartImageAdapter, true, z);
        if (!this.e.LJIL()) {
            ((ImageView) LJ(R.id.hdh)).setVisibility(0);
            if (((Boolean) this.g.getValue()).booleanValue()) {
                List<String> listLIZIZ = smallCardImageAdapter.LIZIZ();
                if (listLIZIZ == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZIZ)) == null) {
                    objFirstOrNull = "";
                }
                DraweeController draweeControllerBuild = (DraweeController) ((LinkedHashMap) this.i).get(objFirstOrNull);
                if (draweeControllerBuild == null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests((Object[]) smallCardImageAdapter.LIZ());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(C1902490zUy.LIZ(AFLambdaS349S0000000_51.get$arr$(42), new ALambdaS882S0100000_51(this, 138), new ALambdaS115S0110000_51(this, z, 2), null, 8));
                    draweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    this.h.put(objFirstOrNull, draweeControllerBuild);
                }
                ((DraweeView) LJ(R.id.hdh)).setController(draweeControllerBuild);
                return;
            }
            DraweeView draweeView = (DraweeView) LJ(R.id.hdh);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests((Object[]) smallCardImageAdapter.LIZ());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(C1902490zUy.LIZ(AFLambdaS349S0000000_51.get$arr$(43), new ALambdaS882S0100000_51(this, 139), new ALambdaS115S0110000_51(this, z, 3), null, 8));
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(AbstractC20528215Ef abstractC20528215Ef, boolean z, boolean z2) {
        Object objFirstOrNull;
        if (!ViewCompat.isAttachedToWindow(this)) {
            CartCardLinkedAnimController cartCardLinkedAnimController = this.f;
            if (cartCardLinkedAnimController != null) {
                cartCardLinkedAnimController.LIZJ = false;
                C1GFL c1gfl = cartCardLinkedAnimController.LJ;
                if (c1gfl != null) {
                    c1gfl.onAnimEnd();
                }
                cartCardLinkedAnimController.LJ = null;
                return;
            }
            return;
        }
        int iLIZIZ = (int) UtilityKotlinExtentionsKt.LIZIZ(66);
        int iLIZIZ2 = (int) UtilityKotlinExtentionsKt.LIZIZ(130);
        if (this.k) {
            ViewGroup.LayoutParams layoutParams = LJ(R.id.e09).getLayoutParams();
            if (layoutParams.width != iLIZIZ) {
                layoutParams.width = iLIZIZ;
                layoutParams.height = iLIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.e09), layoutParams);
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = LJ(R.id.e09).getLayoutParams();
            if (layoutParams2.width != iLIZIZ2) {
                layoutParams2.width = iLIZIZ2;
                layoutParams2.height = iLIZIZ2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.e09), layoutParams2);
            }
        }
        if (((Boolean) this.g.getValue()).booleanValue()) {
            List<String> listLIZIZ = abstractC20528215Ef.LIZIZ();
            if (listLIZIZ == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZIZ)) == null) {
                objFirstOrNull = "";
            }
            DraweeController draweeControllerBuild = (DraweeController) ((LinkedHashMap) this.h).get(objFirstOrNull);
            if (draweeControllerBuild == null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests((Object[]) abstractC20528215Ef.LIZ());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(C1902490zUy.LIZ(new ALambdaS21S0120000_51(this, z, z2, 0), new ALambdaS21S0120000_51(this, z, z2, 1), new ALambdaS115S0110000_51(this, z2, 0), null, 8));
                draweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                this.h.put(objFirstOrNull, draweeControllerBuild);
            }
            ((DraweeView) LJ(R.id.e09)).setController(draweeControllerBuild);
            return;
        }
        DraweeView draweeView = (DraweeView) LJ(R.id.e09);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests((Object[]) abstractC20528215Ef.LIZ());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(C1902490zUy.LIZ(new ALambdaS21S0120000_51(this, z, z2, 2), new ALambdaS21S0120000_51(this, z, z2, 3), new ALambdaS115S0110000_51(this, z2, 1), null, 8));
        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
    }
}
