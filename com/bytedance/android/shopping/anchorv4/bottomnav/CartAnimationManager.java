package com.bytedance.android.shopping.anchorv4.bottomnav;

import X.C0D1T;
import X.C0D1U;
import X.C328220Cn3;
import X.C331740Csj;
import X.C336150Czq;
import X.C336220Czx;
import X.InterfaceC327280ClX;
import X.InterfaceC336240Czz;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS60S0400000_6;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.ICartAnimationListener;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonMeta;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation;
import com.bytedance.android.shopping.anchorv4.helper.PdpAddCartAnimationV1;
import com.bytedance.android.shopping.anchorv4.helper.PdpAddCartAnimationV2;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS3S0501000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CartAnimationManager {
    public final InterfaceC336240Czz LIZ;
    public final AnchorV4VM LIZIZ;
    public boolean LIZJ;

    public final void LIZ(String str) {
        SlcContext slcContextLIZLLL;
        C328220Cn3 c328220Cn3Pl1;
        int i;
        String strAppendOrReplaceParamsToSchema;
        if (str != null && str.length() != 0) {
            AnchorV4VM anchorV4VM = this.LIZIZ;
            if (anchorV4VM != null && (c328220Cn3Pl1 = anchorV4VM.pl1()) != null && (((i = c328220Cn3Pl1.LJJIIJZLJL) != 0 && i >= 0 && (strAppendOrReplaceParamsToSchema = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("height_percent", String.valueOf(this.LIZIZ.pl1().LJJIIJZLJL))))) != null) || (strAppendOrReplaceParamsToSchema = str) != null)) {
                str = strAppendOrReplaceParamsToSchema;
            }
            SlcCommonAction slcCommonActionLIZ = C336150Czq.LIZ(str);
            View viewLIZ = this.LIZ.LIZ();
            if (viewLIZ != null && (slcContextLIZLLL = this.LIZ.LIZLLL()) != null) {
                SlcBaseViewHolderKt.handleAction(slcContextLIZLLL, null, slcCommonActionLIZ, viewLIZ, null);
            }
        }
    }

    public final void LJ(String str) throws JSONException {
        String pdpEventTransparentId;
        PdContext pdContext;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cart_id", str);
                AnchorV4VM anchorV4VM = this.LIZIZ;
                if (anchorV4VM != null && (pdContext = anchorV4VM.L) != null && (anchorV4Param = pdContext.LIZLLL) != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                    pdpEventTransparentId = nativeParams.getPdpEventTransparentId();
                } else {
                    pdpEventTransparentId = null;
                }
                jSONObject.put("pdp_event_transparent_id", String.valueOf(pdpEventTransparentId));
                ECLiveHybridUtil.enqueueEvent("ecom.pdp.add_cart", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot28.CartAnimationManager", "pube", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void addShopCartSuccessEvent(AddShopCartSuccessEvent event) throws JSONException {
        Integer sceneType;
        AddCartMeta addCartMeta;
        int addCartAnimationStyle;
        int iIntValue;
        AnchorV4VM anchorV4VM;
        BottomButtonMeta bottomButtonMeta;
        AddCartMeta addCartMeta2;
        Integer num;
        BottomButtonMeta bottomButtonMeta2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZJ && !event.isFromPdpActionChain()) {
            Integer sceneType2 = event.getSceneType();
            if ((sceneType2 == null || sceneType2.intValue() != 101) && ((sceneType = event.getSceneType()) == null || sceneType.intValue() != 102)) {
                return;
            }
            AnchorV4VM anchorV4VM2 = this.LIZIZ;
            if (anchorV4VM2 != null && (bottomButtonMeta2 = anchorV4VM2.R) != null) {
                addCartMeta = bottomButtonMeta2.getAddCartMeta();
            } else {
                addCartMeta = null;
            }
            String skuImage = event.getSkuImage();
            if (skuImage == null) {
                if (addCartMeta != null) {
                    skuImage = addCartMeta.getAddCartCover();
                    addCartAnimationStyle = addCartMeta.getAddCartAnimationStyle();
                } else {
                    skuImage = null;
                    addCartAnimationStyle = 0;
                }
            } else if (addCartMeta != null) {
                addCartAnimationStyle = addCartMeta.getAddCartAnimationStyle();
            } else {
                addCartAnimationStyle = 0;
            }
            int count = event.getCount();
            List<CartNumWithBusinessLine> cartNumWithBusinessLine = event.getCartNumWithBusinessLine();
            if (cartNumWithBusinessLine != null) {
                for (CartNumWithBusinessLine cartNumWithBusinessLine2 : cartNumWithBusinessLine) {
                    Integer cartBusinessLineId = cartNumWithBusinessLine2.getCartBusinessLineId();
                    if (cartBusinessLineId != null && (iIntValue = cartBusinessLineId.intValue()) > 0 && (anchorV4VM = this.LIZIZ) != null && (bottomButtonMeta = anchorV4VM.R) != null && (addCartMeta2 = bottomButtonMeta.getAddCartMeta()) != null && iIntValue == addCartMeta2.getCartBusinessLineId() && (num = cartNumWithBusinessLine2.getNum()) != null) {
                        count = num.intValue();
                    }
                }
            }
            if (addCartAnimationStyle != 0 && skuImage != null) {
                LIZIZ(skuImage, count, null);
            } else {
                this.LIZ.LJ(count);
            }
            LIZ(event.getAddCartNextSchema());
            LJ(event.getCartId());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pdpAddShopCartSuccessEvent(com.bytedance.android.ec.model.event.PdpAddShopCartSuccessEvent r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.LJIIJ
            r6.LJ(r0)
            boolean r0 = r6.LIZJ
            if (r0 == 0) goto Lf
            return
        Lf:
            java.lang.String r2 = r7.getSkuImage()
            java.util.List r0 = r7.getCartNumWithBusinessLine()
            if (r0 == 0) goto L9b
            java.util.Iterator r5 = r0.iterator()
        L1d:
            boolean r0 = r5.hasNext()
            r4 = 0
            if (r0 == 0) goto L58
            java.lang.Object r3 = r5.next()
            r1 = r3
            com.bytedance.android.ec.model.sku.CartNumWithBusinessLine r1 = (com.bytedance.android.ec.model.sku.CartNumWithBusinessLine) r1
            java.lang.Integer r0 = r1.getCartBusinessLineId()
            if (r0 == 0) goto L1d
            int r0 = r0.intValue()
            if (r0 <= 0) goto L1d
            java.lang.Integer r1 = r1.getCartBusinessLineId()
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r6.LIZIZ
            if (r0 == 0) goto L51
            com.bytedance.android.shopping.anchorv4.bottom.BottomButtonMeta r0 = r0.R
            if (r0 == 0) goto L51
            com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta r0 = r0.getAddCartMeta()
            if (r0 == 0) goto L51
            int r0 = r0.getCartBusinessLineId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L51:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r0 == 0) goto L1d
            r4 = r3
        L58:
            com.bytedance.android.ec.model.sku.CartNumWithBusinessLine r4 = (com.bytedance.android.ec.model.sku.CartNumWithBusinessLine) r4
            if (r4 == 0) goto L9b
            java.lang.Integer r0 = r4.getNum()
            if (r0 == 0) goto L9b
            int r1 = r0.intValue()
        L66:
            boolean r0 = r7.getEnableAnimation()
            if (r0 == 0) goto L81
            if (r2 == 0) goto L81
            com.bytedance.android.ec.model.event.ICartAnimationListener r0 = r7.getCartAnimListener()
            r6.LIZIZ(r2, r1, r0)
        L75:
            boolean r0 = r7.isAutoAddCart()
            if (r0 != 0) goto L80
            java.lang.String r0 = r7.LJIIIZ
            r6.LIZ(r0)
        L80:
            return
        L81:
            boolean r0 = r7.getEnableCartNumAnimation()
            if (r0 == 0) goto L8c
            X.0Czz r0 = r6.LIZ
            r0.LJFF()
        L8c:
            X.0Czz r0 = r6.LIZ
            r0.LJ(r1)
            com.bytedance.android.ec.model.event.ICartAnimationListener r0 = r7.getCartAnimListener()
            if (r0 == 0) goto L75
            r0.onAnimationEnd()
            goto L75
        L9b:
            int r1 = r7.getCount()
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.bottomnav.CartAnimationManager.pdpAddShopCartSuccessEvent(com.bytedance.android.ec.model.event.PdpAddShopCartSuccessEvent):void");
    }

    public CartAnimationManager(InterfaceC336240Czz bottomComponent, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(bottomComponent, "bottomComponent");
        this.LIZ = bottomComponent;
        this.LIZIZ = anchorV4VM;
        EventBusWrapper.register(this);
    }

    public final void LIZLLL(int i, final Context context) {
        if (this.LIZIZ == null) {
            return;
        }
        this.LIZ.LJFF();
        this.LIZ.LJ(i);
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZIZ().postDelayed(new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.bottomnav.CartAnimationManager$executeTaskAfterAddCartAnimation$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AddCartMeta addCartMeta;
                BottomButtonMeta bottomButtonMeta = this.LIZIZ.R;
                String addCartPopupSchema = null;
                if (bottomButtonMeta != null) {
                    addCartMeta = bottomButtonMeta.getAddCartMeta();
                    if (addCartMeta != null && addCartMeta.getAddCartAnimationStyle() == 1) {
                        ToastElement addCartToast = addCartMeta.getAddCartToast();
                        if (addCartToast != null) {
                            Context context2 = context;
                            CartAnimationManager cartAnimationManager = this;
                            AnchorV4ToastUtil.LIZ(AnchorV4ToastUtil.LIZ, context2, addCartToast, cartAnimationManager.LIZIZ, new ALambdaS532S0200000_7(context2, cartAnimationManager, 41), 8);
                            return;
                        }
                        return;
                    }
                } else {
                    addCartMeta = null;
                }
                AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
                Context context3 = context;
                AnchorV4VM anchorV4VM = this.LIZIZ;
                if (addCartMeta != null) {
                    addCartPopupSchema = addCartMeta.getAddCartPopupSchema();
                }
                anchorV4ToastUtil.getClass();
                AnchorV4ToastUtil.LIZJ(context3, anchorV4VM, addCartPopupSchema, 0L);
            }
        }, 200L);
    }

    public final void LIZIZ(String str, int i, ICartAnimationListener iCartAnimationListener) {
        View viewLIZ;
        RecyclerView recyclerView;
        Object systemService;
        BottomButtonMeta bottomButtonMeta;
        AddCartMeta addCartMeta;
        AnchorV4VM anchorV4VM = this.LIZIZ;
        if (anchorV4VM != null && (bottomButtonMeta = anchorV4VM.R) != null && (addCartMeta = bottomButtonMeta.getAddCartMeta()) != null && addCartMeta.getAddCartAnimationV2()) {
            LIZJ(str, i, iCartAnimationListener, true);
            return;
        }
        if (ECSettingKeys.getPDP_ENABLE_OPT_ADD_CART_ANIMATION()) {
            LIZJ(str, i, iCartAnimationListener, false);
            return;
        }
        AnchorV4VM anchorV4VM2 = this.LIZIZ;
        if (anchorV4VM2 == null || (viewLIZ = this.LIZ.LIZ()) == null) {
            return;
        }
        InterfaceC327280ClX interfaceC327280ClX = anchorV4VM2.l;
        WindowManager windowManager = null;
        if (interfaceC327280ClX == null || (recyclerView = interfaceC327280ClX.getRecyclerView()) == null) {
            return;
        }
        Context context = viewLIZ.getContext();
        if (context != null) {
            systemService = context.getSystemService("window");
        } else {
            systemService = null;
        }
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLIZ, iArr2);
        Context context2 = viewLIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
        ECFrescoHelper.bindImageResize(eCDraweeView, str, recyclerView.getWidth(), recyclerView.getWidth());
        eCDraweeView.setCornerRadius(recyclerView.getWidth() / 2);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(viewLIZ.getContext());
        iArr[1] = iArr[1] - statusBarHeight;
        iArr2[1] = iArr2[1] - statusBarHeight;
        iArr2[0] = iArr2[0] + (viewLIZ.getWidth() / 2);
        iArr2[1] = iArr2[1] + (viewLIZ.getHeight() / 2);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = recyclerView.getWidth();
        layoutParams.height = recyclerView.getWidth();
        layoutParams.flags = 664;
        layoutParams.format = -3;
        layoutParams.type = 99;
        layoutParams.y = iArr[1];
        layoutParams.gravity = 8388659;
        if (windowManager != null) {
            WindowViewHook.onWindowViewAdded(new Object[]{eCDraweeView, layoutParams});
            windowManager.addView(eCDraweeView, layoutParams);
        }
        Float[] fArr = {Float.valueOf(0.24f), Float.valueOf(0.3f)};
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C0D1U(), new PointF(1.0f, 0.0f), new PointF(fArr[0].floatValue(), 1.0f), new PointF(fArr[1].floatValue(), 1.0f));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1((Object) eCDraweeView, 55));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(layoutParams.x), Integer.valueOf(layoutParams.y)});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(((-layoutParams.width) / 2) + iArr2[0]), Integer.valueOf(iArr2[1] - (layoutParams.height / 2))});
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new C0D1T(new Point(((Number) listListOf2.get(0)).intValue(), (((Number) listListOf.get(1)).intValue() + ((Number) listListOf2.get(1)).intValue()) / 2)), new Point(((Number) listListOf.get(0)).intValue(), ((Number) listListOf.get(1)).intValue()), new Point(((Number) listListOf2.get(0)).intValue(), ((Number) listListOf2.get(1)).intValue()));
        valueAnimatorOfObject2.addUpdateListener(new AUListenerS60S0400000_6(valueAnimatorOfObject2, windowManager, eCDraweeView, layoutParams, 1));
        valueAnimatorOfObject2.setDuration(400L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2);
        AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS3S0501000_7(eCDraweeView, windowManager, iCartAnimationListener, this, i, viewLIZ, 1));
        animatorSet.start();
    }

    public final void LIZJ(String str, int i, ICartAnimationListener iCartAnimationListener, boolean z) {
        AnchorV4VM anchorV4VM;
        InterfaceC327280ClX interfaceC327280ClX;
        View recyclerView;
        BasePdpAddCartAnimation pdpAddCartAnimationV1;
        PdContext pdContext;
        C331740Csj c331740Csj;
        View viewLIZ = this.LIZ.LIZ();
        if (viewLIZ == null) {
            return;
        }
        AnchorV4VM anchorV4VM2 = this.LIZIZ;
        if ((anchorV4VM2 != null && (pdContext = anchorV4VM2.L) != null && (c331740Csj = pdContext.LJFF) != null && (recyclerView = c331740Csj.LIZ()) != null) || ((anchorV4VM = this.LIZIZ) != null && (interfaceC327280ClX = anchorV4VM.l) != null && (recyclerView = interfaceC327280ClX.getRecyclerView()) != null)) {
            Context context = viewLIZ.getContext();
            if (z) {
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(context, "context");
                pdpAddCartAnimationV1 = new PdpAddCartAnimationV2(context);
            } else {
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(context, "context");
                pdpAddCartAnimationV1 = new PdpAddCartAnimationV1(context);
            }
            pdpAddCartAnimationV1.LIZLLL = str;
            int width = recyclerView.getWidth() / 2;
            Point pointLIZ = C336220Czx.LIZ(width, width, recyclerView);
            Point pointLIZ2 = C336220Czx.LIZ(viewLIZ.getWidth() / 2, viewLIZ.getHeight() / 2, viewLIZ);
            pdpAddCartAnimationV1.LIZIZ = pointLIZ;
            pdpAddCartAnimationV1.LIZJ = pointLIZ2;
            pdpAddCartAnimationV1.LIZJ(new ALambdaS57S0301000_7(iCartAnimationListener, this, i, context, 1));
        }
    }
}
