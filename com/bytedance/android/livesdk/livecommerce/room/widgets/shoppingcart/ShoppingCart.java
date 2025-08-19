package com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart;

import X.AbstractC2343871GiE;
import X.C0OV6;
import X.C0OWY;
import X.C15FM;
import X.C2346411GmK;
import X.C2347221Gnd;
import X.C2347231Gne;
import X.C564320Lxz;
import X.InterfaceC2347241Gnf;
import X.InterfaceC2347251Gng;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.sdk.plugin.IClassPreloadService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp.WebpAnimatedWidget;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class ShoppingCart extends AbstractC2343871GiE {
    public static final C2347231Gne Companion = new C2347231Gne();
    public static final Lazy<Boolean> isEnableCartAnimControl$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(40));
    public InterfaceC2347251Gng animatedController;
    public Context context;
    public final C0OV6 contextControllerFromOutside;
    public final Lazy defaultAnimateImageAdapter$delegate;
    public final C2346411GmK ecContext;
    public final EntryController entryController;
    public final EntryController entryControllerFromOutside;
    public boolean hideShoppingNumber;
    public View realView;

    public static void com_bytedance_android_livesdk_livecommerce_room_widgets_shoppingcart_webp_WebpAnimatedWidget_fork_by_sceneContext_setId(WebpAnimatedWidget webpAnimatedWidget, int i) {
        webpAnimatedWidget.setId(i);
        SceneContextHookUtil.setViewInvokePoint(webpAnimatedWidget, "com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart.createShoppingCartView()");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public String getTargetButtonName() {
        return "COMMERCE";
    }

    @Override // X.AbstractC2343871GiE
    public Context getContext() {
        return this.context;
    }

    @Override // X.AbstractC2343871GiE
    public View getRealView() {
        return this.realView;
    }

    public final View getViewSafe() {
        return getRealView();
    }

    @Override // X.AbstractC2343871GiE, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewWillDetach() {
        InterfaceC2347251Gng interfaceC2347251Gng = this.animatedController;
        if (interfaceC2347251Gng != null) {
            interfaceC2347251Gng.stop();
        }
    }

    private final C15FM getDefaultAnimateImageAdapter() {
        return (C15FM) this.defaultAnimateImageAdapter$delegate.getValue();
    }

    @Override // X.AbstractC2343871GiE, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public View getButtonViewInMore() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.__res_0x7f081894);
        return imageView;
    }

    @Override // X.AbstractC2343871GiE, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onUnload() {
        InterfaceC2347251Gng interfaceC2347251Gng = this.animatedController;
        if (interfaceC2347251Gng != null) {
            interfaceC2347251Gng.release();
        }
        this.animatedController = null;
    }

    private final void onViewAttachedInner() throws JSONException {
        InterfaceC2347251Gng interfaceC2347251Gng = this.animatedController;
        if (interfaceC2347251Gng != null) {
            interfaceC2347251Gng.start();
        }
        this.entryController.LLJJ(getView());
        ECLiveEntranceMonitor.trace("onViewAttached", "ShoppingCart", false);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public View getView() {
        View realView = getRealView();
        if (realView != null) {
            return realView;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void hideNumber() {
        WebpAnimatedWidget webpAnimatedWidget;
        this.hideShoppingNumber = true;
        View realView = getRealView();
        if ((realView instanceof WebpAnimatedWidget) && (webpAnimatedWidget = (WebpAnimatedWidget) realView) != null) {
            webpAnimatedWidget.LJI(0, false);
        }
    }

    @Override // X.AbstractC2343871GiE, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onLoad() {
        String str;
        RoomCartIcons roomCartIcons;
        boolean z = this.ecContext.il1().getValue().getBoolean("EXTRA_IS_D_ROOM", false);
        Companion.getClass();
        int iLIZ = C2347231Gne.LIZ(z);
        C2347221Gnd value = this.ecContext.bl1().getValue();
        if (value == null || (roomCartIcons = value.LIZJ) == null || (str = roomCartIcons.staticIconUrl) == null) {
            str = "";
        }
        View viewCreateShoppingCartView = createShoppingCartView(iLIZ, str);
        setRealView(viewCreateShoppingCartView);
        this.entryController.LLJJIJIIJIL();
        EntryController entryController = this.entryController;
        Context context = viewCreateShoppingCartView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        entryController.LLFII(context, viewCreateShoppingCartView);
        configAnimation(viewCreateShoppingCartView);
        Context context2 = viewCreateShoppingCartView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strString = PluginResourcesKt.string(context2, R.string.__res_0x7f11289d);
        if (strString != null) {
            ViewCompat.setAccessibilityDelegate(viewCreateShoppingCartView, new C564320Lxz(strString, true));
        }
        ((IClassPreloadService) ECServiceManager.INSTANCE.getService(IClassPreloadService.class)).tryPreloadClassOnScene();
    }

    @Override // X.AbstractC2343871GiE
    public void setRealView(View view) {
        this.realView = view;
    }

    public void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    private final void configAnimation(Object obj) {
        InterfaceC2347241Gnf interfaceC2347241Gnf;
        if ((obj instanceof InterfaceC2347241Gnf) && (interfaceC2347241Gnf = (InterfaceC2347241Gnf) obj) != null) {
            this.animatedController = interfaceC2347241Gnf.getController();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewAttached(ECRect viewContainerLayoutParam) throws JSONException {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        onViewAttachedInner();
    }

    public final void updateContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setContext(context);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public void onViewAttached(Rect viewContainerLayoutParam) throws JSONException {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        onViewAttachedInner();
    }

    @Override // X.AbstractC2343871GiE, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public boolean onTriggerAnimation(long j) {
        int i;
        InterfaceC2347241Gnf interfaceC2347241Gnf;
        if (ECLiveABUtils.INSTANCE.getENABLE_SHOW_SHOPPING_CART_ANIM()) {
            i = 0;
        } else {
            i = 10;
        }
        if (j % 10 == 0 && j >= i) {
            Companion.getClass();
            if (isEnableCartAnimControl$delegate.getValue().booleanValue()) {
                KeyEvent.Callback realView = getRealView();
                if ((realView instanceof InterfaceC2347241Gnf) && (interfaceC2347241Gnf = (InterfaceC2347241Gnf) realView) != null) {
                    interfaceC2347241Gnf.LIZLLL(null);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.view.View createShoppingCartView(int r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart.createShoppingCartView(int, java.lang.String):android.view.View");
    }

    public final List<String> createImageModel(boolean z, String str, Integer num) {
        C0OV6 c0ov6LIZLLL;
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() || this.contextControllerFromOutside.LJIL()) {
            c0ov6LIZLLL = this.contextControllerFromOutside;
        } else {
            c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
        }
        if (c0ov6LIZLLL.LJJL()) {
            return null;
        }
        if (z) {
            return CollectionsKt__CollectionsJVMKt.listOf("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/d3_store.webp");
        }
        int iOrdinal = ECLiveMode.MEDIA.ordinal();
        if (num == null || num.intValue() != iOrdinal) {
            int iOrdinal2 = ECLiveMode.AUDIO.ordinal();
            if (num == null || num.intValue() != iOrdinal2) {
                if (str.length() > 0) {
                    return CollectionsKt__CollectionsJVMKt.listOf(str);
                }
                if (!C0OWY.LIZJ()) {
                    if (EComABUtils.isUseNewCartIconStyle()) {
                        if (EComABUtils.isToolbarIconOpt()) {
                            Lazy<List<String>> lazy = CartCardLinkedAnimController.LJIIJ;
                            return CartCardLinkedAnimController.LJIIJ.getValue();
                        }
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_v2.4.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_v2.4.webp"});
                    }
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_online_v2.1.webp", "https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/v2/ec_live_cart_has_flower_online_v2.1.webp"});
                }
            }
        }
        return null;
    }

    public ShoppingCart(Context context, C2346411GmK ecContext, EntryController entryControllerFromOutside, C0OV6 contextControllerFromOutside) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(entryControllerFromOutside, "entryControllerFromOutside");
        Intrinsics.checkNotNullParameter(contextControllerFromOutside, "contextControllerFromOutside");
        this.context = context;
        this.ecContext = ecContext;
        this.entryControllerFromOutside = entryControllerFromOutside;
        this.contextControllerFromOutside = contextControllerFromOutside;
        if (!ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() && !entryControllerFromOutside.LJIL()) {
            boolean z = EntryController.T1;
            entryControllerFromOutside = ControllerCenter.LJ(ecContext.pl1().getValue(), entryControllerFromOutside.LJJIIZI());
        }
        this.entryController = entryControllerFromOutside;
        this.defaultAnimateImageAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 137));
    }
}
