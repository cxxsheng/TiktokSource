package com.bytedance.android.shopping.store.home.presenter;

import X.C0NMO;
import X.C0NRZ;
import X.C0NU4;
import X.C0NXQ;
import X.C0NYQ;
import X.C0O0X;
import X.C337620D5h;
import X.C357840Dtj;
import X.C363000E4x;
import X.C600060NYr;
import X.C600760NaZ;
import X.C600840Nah;
import X.C601270NbO;
import X.C601290NbQ;
import X.C601300NbR;
import X.C601320NbT;
import X.C617710O4o;
import X.InterfaceC589760Mxv;
import X.ViewOnClickListenerC601260NbN;
import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.model.GoodShareParam;
import com.bytedance.android.shopping.store.home.entity.CouponRedPackEntryInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopToolsInfo;
import com.bytedance.android.shopping.store.home.entity.MoreEntryInfo;
import com.bytedance.android.shopping.store.home.entity.ShopCommitIMResponse;
import com.bytedance.android.shopping.store.home.entity.ToolEntryInfo;
import com.bytedance.android.shopping.store.home.entity.ToolType;
import com.bytedance.android.shopping.store.home.view.ECShopToolDialog;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.bytedance.android.shopping.store.utils.ECImageHelper;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopTopBarBackPresenterV2 extends ECShopBasePresenter implements View.OnClickListener {
    public ShopCommitIMResponse A;
    public C600840Nah B;
    public ECShopToolDialog C;
    public boolean D;
    public final C601290NbQ E;
    public final C601270NbO F;
    public final IECShareHostService r;
    public ViewOnClickListenerC601260NbN s;

    /* renamed from: t, reason: collision with root package name */
    public View f7234t;
    public ImageView u;
    public SimpleDraweeView v;
    public ViewGroup w;
    public SimpleDraweeView x;
    public SimpleDraweeView y;
    public final Pair<Integer, Integer> z;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        if (d0().f.getInterceptBackProcessType() != null) {
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.shop.close_shop", this.E);
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.shop.open_toolbar", this.F);
        }
    }

    public final void openSharePanel() {
        C600760NaZ c600760NaZ;
        ShopCommitIMResponse shopCommitIMResponse = this.A;
        if (shopCommitIMResponse == null || this.B == null) {
            return;
        }
        Integer num = null;
        this.A = null;
        C0NXQ value = d0().f7288m.getValue();
        if (value != null && (c600760NaZ = value.LJIIIZ) != null) {
            num = c600760NaZ.LJ;
        }
        boolean z = false;
        if (C337620D5h.LJFF(0, num) > 0) {
            z = true;
        }
        S0(true, z, shopCommitIMResponse);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0() {
        /*
            r6 = this;
            boolean r5 = r6.V()
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r6.d0()
            X.0NdG<X.0NXQ> r0 = r0.f7288m
            java.lang.Object r0 = r0.getValue()
            X.0NXQ r0 = (X.C0NXQ) r0
            r4 = 0
            if (r0 == 0) goto L57
            X.0NYQ r0 = r0.LJII
            if (r0 == 0) goto L57
            java.lang.Integer r2 = r0.LJ()
        L1b:
            r3 = 0
            if (r2 == 0) goto L3a
            com.bytedance.android.shopping.store.home.entity.StoreUITheme r0 = com.bytedance.android.shopping.store.home.entity.StoreUITheme.OLD
            int r1 = r0.ordinal()
            int r0 = r2.intValue()
            if (r0 == r1) goto L3a
            r2 = r4
        L2b:
            android.view.View r0 = r6.f7234t
            if (r0 != 0) goto L38
            java.lang.String r0 = "topBarWithoutTipsContainer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L34:
            X.C363000E4x.LJ(r4, r2)
            return
        L38:
            r4 = r0
            goto L34
        L3a:
            if (r5 == 0) goto L51
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            r2.setColor(r3)
            float r1 = r6.q0()
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = (int) r1
            r2.setAlpha(r0)
            goto L2b
        L51:
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r2.<init>(r3)
            goto L2b
        L57:
            r2 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2.U0():void");
    }

    public final void onCouponAnimationEvent() {
        C600060NYr c600060NYr;
        MoreEntryInfo moreEntryInfo;
        SimpleDraweeView simpleDraweeView = this.x;
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.setVisibility(0);
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        C0NXQ value = d0().f7288m.getValue();
        if (value != null && (c600060NYr = value.LJ) != null && (moreEntryInfo = c600060NYr.LJIILL) != null) {
            ShopStatus value2 = d0().V1.getValue();
            if (value2 == null) {
                value2 = ShopStatus.NORMAL;
            }
            if (value2 == ShopStatus.PREVIEW_EXPANDED && moreEntryInfo.getImmerceIcon() != null) {
                Lazy lazy = ECImageHelper.LIZ;
                SimpleDraweeView simpleDraweeView2 = this.x;
                Intrinsics.checkNotNull(simpleDraweeView2);
                ECImageHelper.LIZ(simpleDraweeView2, moreEntryInfo.getImmerceIcon());
            } else if (value2.getValue() <= ShopStatus.PREVIEW_COLLAPSE.getValue() && moreEntryInfo.getNormalIcon() != null) {
                Lazy lazy2 = ECImageHelper.LIZ;
                SimpleDraweeView simpleDraweeView3 = this.x;
                Intrinsics.checkNotNull(simpleDraweeView3);
                ECImageHelper.LIZ(simpleDraweeView3, moreEntryInfo.getNormalIcon());
            }
            SimpleDraweeView simpleDraweeView4 = this.x;
            if (simpleDraweeView4 != null) {
                TimonTransmit.android_view_View_postDelayed(simpleDraweeView4, new Runnable() { // from class: X.0NbA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SimpleDraweeView simpleDraweeView5 = this.a.x;
                        if (simpleDraweeView5 != null) {
                            simpleDraweeView5.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = this.a.w;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                    }
                }, 2700L);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Q0(this, view);
        } else {
            OperateMonitor.onClick(view, ECShopTopBarBackPresenterV2.class.getName());
            Q0(this, view);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0NbQ] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0NbO] */
    public ECShopTopBarBackPresenterV2(Fragment fragment) {
        IECShareHostService iECHostShareService;
        super(fragment);
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iECHostShareService = iEShoppingHostService.getIECHostShareService();
        } else {
            iECHostShareService = null;
        }
        this.r = iECHostShareService;
        this.z = new Pair<>(-15329245, -1);
        this.E = new IECJsEventSubscriber() { // from class: X.0NbQ
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(params.optString("shop_id"), this.LIZ.d0().f.getShopId())) {
                    this.LIZ.a0();
                }
            }
        };
        this.F = new IECJsEventSubscriber() { // from class: X.0NbO
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(params.optString("sec_shop_id"), this.LIZ.d0().f.getSecShopId())) {
                    SimpleDraweeView simpleDraweeView = this.LIZ.v;
                    SimpleDraweeView simpleDraweeView2 = null;
                    if (simpleDraweeView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
                        simpleDraweeView = null;
                    }
                    if (simpleDraweeView.getVisibility() == 0) {
                        SimpleDraweeView simpleDraweeView3 = this.LIZ.v;
                        if (simpleDraweeView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
                        } else {
                            simpleDraweeView2 = simpleDraweeView3;
                        }
                        simpleDraweeView2.performClick();
                        return;
                    }
                    SimpleDraweeView simpleDraweeView4 = this.LIZ.y;
                    if (simpleDraweeView4 == null) {
                        return;
                    }
                    simpleDraweeView4.performClick();
                }
            }
        };
    }

    public final void R0(ToolType toolType) {
        if (ECShopABSettings.LIZ() == 0) {
            return;
        }
        d0().doEventAction("shop_tools_panel_entrance_click", "a1.b6269.c25145.d289907", PageFinder.via(getView()), TuplesKt.to("entry_name", C601300NbR.LIZ(toolType)));
    }

    public final List<C617710O4o> M0(boolean z) {
        ECShopToolsInfo eCShopToolsInfo;
        boolean z2;
        boolean z3;
        ToolEntryInfo orderEntry;
        String entryText;
        ECShopToolsInfo eCShopToolsInfo2;
        ToolEntryInfo cartEntry;
        String schema;
        String entryText2;
        ToolEntryInfo cartEntry2;
        ECShopToolsInfo eCShopToolsInfo3;
        CouponRedPackEntryInfo couponRedPackEntry;
        String schema2;
        String entryText3;
        CouponRedPackEntryInfo couponRedPackEntry2;
        String entryText4;
        ToolEntryInfo shareEntry;
        String entryText5;
        ToolEntryInfo customServiceEntry;
        ECShopToolsInfo eCShopToolsInfo4;
        ToolEntryInfo customServiceEntry2;
        String schema3;
        C600840Nah c600840Nah = this.B;
        if (c600840Nah != null) {
            eCShopToolsInfo = c600840Nah.LIZIZ;
        } else {
            eCShopToolsInfo = null;
        }
        ArrayList arrayList = new ArrayList();
        C600840Nah c600840Nah2 = this.B;
        if (c600840Nah2 != null && (eCShopToolsInfo4 = c600840Nah2.LIZIZ) != null && (customServiceEntry2 = eCShopToolsInfo4.getCustomServiceEntry()) != null && (schema3 = customServiceEntry2.getSchema()) != null && C337620D5h.LIZJ(schema3)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            d0().doEventAction("show_consultation", TuplesKt.to("click_area", "share_panel"));
            z3 = true;
        } else {
            z3 = false;
        }
        String str = "";
        if (z3) {
            ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 405);
            if (eCShopToolsInfo == null || (customServiceEntry = eCShopToolsInfo.getCustomServiceEntry()) == null || (entryText5 = customServiceEntry.getEntryText()) == null) {
                entryText5 = "";
            }
            arrayList.add(new C617710O4o(aLambdaS845S0100000_14, R.drawable.__res_0x7f0830d6, "shop_custom_service", entryText5, ToolType.CUSTOM_SERVICE.getType()));
        }
        if (!z) {
            ALambdaS845S0100000_14 aLambdaS845S0100000_142 = new ALambdaS845S0100000_14(this, 406);
            if (eCShopToolsInfo == null || (shareEntry = eCShopToolsInfo.getShareEntry()) == null || (entryText4 = shareEntry.getEntryText()) == null) {
                entryText4 = "";
            }
            arrayList.add(new C617710O4o(aLambdaS845S0100000_142, R.drawable.__res_0x7f081a95, "shop_share", entryText4, ToolType.SHARE.getType()));
        }
        C600840Nah c600840Nah3 = this.B;
        if (c600840Nah3 != null && (eCShopToolsInfo3 = c600840Nah3.LIZIZ) != null && (couponRedPackEntry = eCShopToolsInfo3.getCouponRedPackEntry()) != null && (schema2 = couponRedPackEntry.getSchema()) != null && C337620D5h.LIZJ(schema2) && ECShopABSettings.LIZ() > 0) {
            if (z) {
                d0().doEventAction("shop_tools_panel_entrance_show", "a1.b6269.c25145.d289907", PageFinder.via(getView()), TuplesKt.to("entry_name", C601300NbR.LIZ(ToolType.COUPON_RED_PACK)));
            }
            ALambdaS845S0100000_14 aLambdaS845S0100000_143 = new ALambdaS845S0100000_14(this, 407);
            if (eCShopToolsInfo == null || (couponRedPackEntry2 = eCShopToolsInfo.getCouponRedPackEntry()) == null || (entryText3 = couponRedPackEntry2.getEntryText()) == null) {
                entryText3 = "";
            }
            arrayList.add(new C617710O4o(aLambdaS845S0100000_143, R.drawable.__res_0x7f0830ee, "shop_coupon_red_pack", entryText3, ToolType.COUPON_RED_PACK.getType()));
        }
        C600840Nah c600840Nah4 = this.B;
        if (c600840Nah4 != null && (eCShopToolsInfo2 = c600840Nah4.LIZIZ) != null && (cartEntry = eCShopToolsInfo2.getCartEntry()) != null && (schema = cartEntry.getSchema()) != null && C337620D5h.LIZJ(schema)) {
            d0().doEventAction("show_cart_entrance", TuplesKt.to("click_area", "share_panel"));
            ALambdaS845S0100000_14 aLambdaS845S0100000_144 = new ALambdaS845S0100000_14(this, 408);
            if (eCShopToolsInfo == null || (cartEntry2 = eCShopToolsInfo.getCartEntry()) == null || (entryText2 = cartEntry2.getEntryText()) == null) {
                entryText2 = "";
            }
            arrayList.add(new C617710O4o(aLambdaS845S0100000_144, R.drawable.__res_0x7f0830d5, "shop_cart", entryText2, ToolType.CART.getType()));
        }
        if (!ECAppInfoService.INSTANCE.isHuoshan()) {
            d0().doEventAction("show_order_entrance", TuplesKt.to("click_area", "share_panel"));
            ALambdaS845S0100000_14 aLambdaS845S0100000_145 = new ALambdaS845S0100000_14(this, 409);
            if (eCShopToolsInfo != null && (orderEntry = eCShopToolsInfo.getOrderEntry()) != null && (entryText = orderEntry.getEntryText()) != null) {
                str = entryText;
            }
            arrayList.add(new C617710O4o(aLambdaS845S0100000_145, R.drawable.__res_0x7f0830d7, "shop_order", str, ToolType.ORDER.getType()));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        float f;
        int i;
        int i2;
        boolean zE0 = e0();
        View view = getView();
        if (zE0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        view.setAlpha(f);
        View view2 = getView();
        if (zE0) {
            i = 4;
        } else {
            i = 0;
        }
        view2.setVisibility(i);
        View view3 = getQuery().find(R.id.g_0).view();
        C363000E4x.LJ(view3, new ColorDrawable(0));
        this.f7234t = view3;
        ImageView imageView = (ImageView) getQuery().find(R.id.g_l).view();
        if (zE0) {
            i2 = R.drawable.__res_0x7f085b28;
        } else {
            i2 = R.drawable.__res_0x7f085b27;
        }
        imageView.setImageResource(i2);
        this.u = imageView;
        this.v = (SimpleDraweeView) getQuery().find(R.id.g_q).view();
        this.x = (SimpleDraweeView) C0NMO.LIZ(getQuery().find(R.id.g_z));
        this.w = (ViewGroup) C0NMO.LIZ(getQuery().find(R.id.g_8));
        this.y = (SimpleDraweeView) C0NMO.LIZ(getQuery().find(R.id.g_x));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_v_res_0x7f0a32c4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iLIZIZ = C357840Dtj.LIZIZ(8);
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().setColor(0);
        linearLayout.setShowDividers(2);
        shapeDrawable.setIntrinsicWidth(iLIZIZ);
        linearLayout.setDividerDrawable(shapeDrawable);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type android.view.View.OnClickListener");
        ImageView imageView2 = this.u;
        SimpleDraweeView simpleDraweeView = null;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        SimpleDraweeView simpleDraweeView2 = this.v;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
            simpleDraweeView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView2, this);
        SimpleDraweeView simpleDraweeView3 = this.x;
        if (simpleDraweeView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView3, this);
        }
        SimpleDraweeView simpleDraweeView4 = this.y;
        if (simpleDraweeView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView4, this);
        }
        if (ECAppInfoService.INSTANCE.isSaas()) {
            ImageView imageView3 = this.u;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backBtn");
                imageView3 = null;
            }
            imageView3.setImageResource(R.drawable.__res_0x7f085f5e);
            SimpleDraweeView simpleDraweeView5 = this.v;
            if (simpleDraweeView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
            } else {
                simpleDraweeView = simpleDraweeView5;
            }
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f085f5f);
        } else {
            SimpleDraweeView simpleDraweeView6 = this.v;
            if (simpleDraweeView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
            } else {
                simpleDraweeView = simpleDraweeView6;
            }
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f085b29);
        }
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 60), false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 61), false);
        if (d0().f.getInterceptBackProcessType() != null) {
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.shop.close_shop", this.E);
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.shop.open_toolbar", this.F);
        }
        d0().C.LIZIZ(i0(), new AObjectS152S0100000_14(this, 62), false);
        d0().H3.LIZIZ(i0(), new AObjectS152S0100000_14(this, 63), false);
        d0().P3.LIZIZ(i0(), new AObjectS152S0100000_14(this, 64), false);
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        C0NRZ.LIZ().LIZ(d0().f.getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(this, 410));
    }

    public static void Y0(ECShopTopBarBackPresenterV2 eCShopTopBarBackPresenterV2, float f) {
        String strLJI;
        int iIntValue;
        int iBlendARGB;
        SimpleDraweeView simpleDraweeView;
        GradientDrawable gradientDrawable;
        C0NYQ c0nyq;
        eCShopTopBarBackPresenterV2.getClass();
        float f2 = 1.0f - f;
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        C0NXQ value = eCShopTopBarBackPresenterV2.d0().f7288m.getValue();
        if (value != null && (c0nyq = value.LJII) != null) {
            strLJI = c0nyq.LJI();
        } else {
            strLJI = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(strLJI);
        if (numLIZIZ != null && eCShopTopBarBackPresenterV2.Y()) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = eCShopTopBarBackPresenterV2.z.getFirst().intValue();
        }
        if (Intrinsics.areEqual(eCShopTopBarBackPresenterV2.d0().n.getValue(), Boolean.TRUE)) {
            iBlendARGB = eCShopTopBarBackPresenterV2.z.getSecond().intValue();
        } else {
            iBlendARGB = ColorUtils.blendARGB(iIntValue, eCShopTopBarBackPresenterV2.z.getSecond().intValue(), f);
        }
        ImageView imageView = eCShopTopBarBackPresenterV2.u;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView = null;
        }
        imageView.setColorFilter(iBlendARGB);
        SimpleDraweeView simpleDraweeView2 = eCShopTopBarBackPresenterV2.v;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
            simpleDraweeView2 = null;
        }
        simpleDraweeView2.setColorFilter(iBlendARGB);
        SimpleDraweeView simpleDraweeView3 = eCShopTopBarBackPresenterV2.y;
        if (simpleDraweeView3 != null) {
            simpleDraweeView3.setColorFilter(iBlendARGB);
        }
        if (!eCShopTopBarBackPresenterV2.e0()) {
            eCShopTopBarBackPresenterV2.getQuery().find(R.id.g_n).view().setAlpha(1.0f);
            View view = eCShopTopBarBackPresenterV2.f7234t;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topBarWithoutTipsContainer");
                view = null;
            }
            Drawable background = view.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setAlpha((int) (f2 * 255));
                return;
            }
            return;
        }
        eCShopTopBarBackPresenterV2.getView().setVisibility(0);
        eCShopTopBarBackPresenterV2.getView().setAlpha(f2);
        if (f2 <= 0.5f || (simpleDraweeView = eCShopTopBarBackPresenterV2.y) == null) {
            return;
        }
        simpleDraweeView.getVisibility();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Q0(com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2 r8, android.view.View r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2.Q0(com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2, android.view.View):void");
    }

    public final void S0(boolean z, boolean z2, ShopCommitIMResponse shopCommitIMResponse) {
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo;
        C601320NbT c601320NbT;
        Activity activityO0;
        String str;
        InterfaceC589760Mxv iHybridHostAppInfo;
        if (z) {
            C600840Nah c600840Nah = this.B;
            if (c600840Nah != null) {
                eCShopShareQrCodeInfo = c600840Nah.LIZ;
            } else {
                eCShopShareQrCodeInfo = null;
            }
            c601320NbT = new C601320NbT();
            c601320NbT.LIZ = M0(z);
        } else {
            eCShopShareQrCodeInfo = null;
            c601320NbT = null;
        }
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService == null || (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) == null || (activityO0 = iHybridHostAppInfo.LIZJ()) == null) {
            activityO0 = o0();
        }
        IECShareHostService iECShareHostService = this.r;
        if (iECShareHostService != null) {
            View view = getView();
            String shopId = d0().f.getShopId();
            if (shopId == null) {
                shopId = "";
            }
            iECShareHostService.openShopSharePanel(z, z2, activityO0, view, shopId, d0().f.getSecShopId(), d0().f.getShareInfo().getShopLogo(), d0().f.getShareInfo().getShopName(), shopCommitIMResponse.getMsgType(), shopCommitIMResponse.getContent(), eCShopShareQrCodeInfo, c601320NbT);
        }
        d0().doEventAction("share_store", new Pair[0]);
        if (z) {
            str = "new";
        } else {
            str = "old";
        }
        d0().doEventAction("show_shop_qr_code", TuplesKt.to("panel_style", str));
        IECShareHostService iECShareHostService2 = this.r;
        if (iECShareHostService2 != null) {
            iECShareHostService2.reportECShareClick(new GoodShareParam(null, d0().f.getShopId()), "click", d0().f.getPageName());
        }
        C0O0X.LIZJ("shop_share_shop", PostActionType.DO);
        C0NU4.LJ("share", "share_sign", "shop_window_ad", d0().ll1(), d0().F4);
    }
}
