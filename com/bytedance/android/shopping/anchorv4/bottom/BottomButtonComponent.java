package com.bytedance.android.shopping.anchorv4.bottom;

import X.C048J;
import X.C0CWB;
import X.C0D03;
import X.C0D0B;
import X.C0D1T;
import X.C0D1U;
import X.C0D3C;
import X.C0DDD;
import X.C323860Cg1;
import X.C325330CiO;
import X.C326810Ckm;
import X.C328180Cmz;
import X.C331740Csj;
import X.C332270Cta;
import X.C334620CxN;
import X.C336090Czk;
import X.C336150Czq;
import X.C336210Czw;
import X.C336220Czx;
import X.C337620D5h;
import X.C396401Zf;
import X.InterfaceC319430CXi;
import X.InterfaceC327120ClH;
import X.InterfaceC328310CnC;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS60S0400000_6;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.abilities.AddCartOptional;
import com.bytedance.android.ec.common.api.abilities.AddCartRequired;
import com.bytedance.android.ec.common.api.abilities.AddCartResult;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.ICartAnimationListener;
import com.bytedance.android.ec.model.event.ShowAddCartEntranceEvent;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.response.anchorv3.OrderStatus;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.bytedance.android.ec.model.sku.SkuSceneType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.PdpAddCartAnimationV2;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.GenericDraweeView;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS3S0501000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class BottomButtonComponent implements InterfaceC319430CXi, ILogClickBuyButtonCallback, InterfaceC327120ClH, InterfaceC328310CnC, C0D03 {
    public final AnchorV4VM a;
    public final FragmentManager b;
    public final C325330CiO c;
    public final RecyclerView d;
    public final SlcContext e;
    public BottomButtonVO f;
    public boolean g;
    public C0DDD h;
    public C336210Czw i;
    public boolean j;

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        return null;
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return 0;
    }

    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:77|(4:455|317|(1:319)(1:321)|320)|(2:457|322)|(1:328)(1:329)|451|330|(5:332|(1:336)|337|(1:341)|342)(1:344)|343|347|348) */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0788, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0789, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.sh.anc1.bot.bot5", "hopsc", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = kotlin.ResultKt.createFailure(r0);
        kotlin.Result.m1866constructorimpl(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:328:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0744 A[Catch: all -> 0x0788, TryCatch #2 {all -> 0x0788, blocks: (B:330:0x0737, B:332:0x0744, B:334:0x074f, B:336:0x0755, B:337:0x075c, B:339:0x0762, B:341:0x0768, B:342:0x076f, B:343:0x0782), top: B:451:0x0737 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0786  */
    @Override // X.InterfaceC319430CXi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(final android.view.View r51, com.bytedance.android.shopping.anchorv4.dto.base.Action r52, java.lang.Object r53) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent.h0(android.view.View, com.bytedance.android.shopping.anchorv4.dto.base.Action, java.lang.Object):void");
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null) {
            ExtensionsKt.LIZIZ(c325330CiO, this);
        }
    }

    @Override // X.C0D03
    public final View LIZIZ() {
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null) {
            return c325330CiO.getSuperMarketLynxView();
        }
        return null;
    }

    @Override // X.C0D03
    public final int LIZLLL() {
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null) {
            return c325330CiO.getLynxLocationY();
        }
        return 0;
    }

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
        BottomButtonVO bottomButtonVO;
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null && c325330CiO.getVisibility() == 0 && (bottomButtonVO = this.f) != null) {
            this.c.LIZIZ(bottomButtonVO, this.a);
            ExtensionsKt.LJ(this.c, this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void showAddCartEntrance(ShowAddCartEntranceEvent event) {
        Context context;
        Intrinsics.checkNotNullParameter(event, "event");
        AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null) {
            context = c325330CiO.getContext();
        } else {
            context = null;
        }
        AnchorV4VM anchorV4VM = this.a;
        String schema = event.getSchema();
        long delay = event.getDelay();
        anchorV4ToastUtil.getClass();
        AnchorV4ToastUtil.LIZJ(context, anchorV4VM, schema, delay);
    }

    public final void LIZ(String str) {
        SlcContext slcContext;
        String strAppendOrReplaceParamsToSchema;
        if (str != null && str.length() != 0) {
            if (this.a.pl1().LJJIIJZLJL > 0 && (strAppendOrReplaceParamsToSchema = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("height_percent", String.valueOf(this.a.pl1().LJJIIJZLJL))))) != null) {
                str = strAppendOrReplaceParamsToSchema;
            }
            SlcCommonAction slcCommonActionLIZ = C336150Czq.LIZ(str);
            C325330CiO c325330CiO = this.c;
            if (c325330CiO != null && (slcContext = this.e) != null) {
                SlcBaseViewHolderKt.handleAction(slcContext, null, slcCommonActionLIZ, c325330CiO, null);
            }
        }
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(final Action action) {
        final BuyMeta buyMeta;
        SkuMeta skuMeta;
        String id;
        String id2;
        Boolean boolValueOf;
        JSONObject jSONObjectLJIJI;
        BottomButtonMeta bottomButtonMetaValue;
        BottomButtonMeta bottomButtonMetaValue2;
        BottomButtonVO bottomButtonVO = this.f;
        if (bottomButtonVO != null && (bottomButtonMetaValue2 = bottomButtonVO.getBottomButtonMetaValue()) != null && (buyMeta = bottomButtonMetaValue2.getBuyMeta()) != null) {
            buyMeta.fillCommonMeta(this.a.bl1());
        } else {
            buyMeta = null;
        }
        BottomButtonVO bottomButtonVO2 = this.f;
        if (bottomButtonVO2 != null && (bottomButtonMetaValue = bottomButtonVO2.getBottomButtonMetaValue()) != null && (skuMeta = bottomButtonMetaValue.getSkuMeta()) != null) {
            skuMeta.fillCommonMeta(this.a.bl1());
        } else {
            skuMeta = null;
        }
        if (action != null) {
            id = action.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id, "action_buy") && buyMeta != null) {
            return new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent$getPreAction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String str;
                    HashMap<String, String> mapLJJ;
                    JSONObject jSONObjectLJIJI2;
                    boolean z = true;
                    if (buyMeta.getThirdParty()) {
                        str = "3";
                    } else {
                        if (buyMeta.isVirtual() && buyMeta.getOrderStatus() > OrderStatus.UN_BUY.getSTATUS()) {
                            str = "4";
                        } else if (buyMeta.isScarceBuyProduct()) {
                            str = "6";
                        } else if (buyMeta.isMemberSampleProduct() && C337620D5h.LIZJ(buyMeta.getJoinMemberUrl())) {
                            str = "7";
                        } else if (buyMeta.isAuctionProduct()) {
                            str = "8";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        z = false;
                    }
                    BottomButtonComponent bottomButtonComponent = this;
                    String trackMeta = action.getTrackMeta();
                    if (trackMeta != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(trackMeta)) != null) {
                        mapLJJ = C337620D5h.LJJ(jSONObjectLJIJI2);
                    } else {
                        mapLJJ = null;
                    }
                    bottomButtonComponent.logWhenClickBuyButton(str, z, mapLJJ);
                    return Unit.INSTANCE;
                }
            };
        }
        if (action != null) {
            id2 = action.getId();
        } else {
            id2 = null;
        }
        if (!Intrinsics.areEqual(id2, "action_sku") || skuMeta == null) {
            return null;
        }
        String meta = action.getMeta();
        if (meta != null && (jSONObjectLJIJI = C337620D5h.LJIJI(meta)) != null) {
            boolValueOf = Boolean.valueOf(jSONObjectLJIJI.optBoolean("is_add_to_cart"));
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            return null;
        }
        return new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent$getPreAction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                HashMap<String, String> mapLJJ;
                JSONObject jSONObjectLJIJI2;
                BottomButtonComponent bottomButtonComponent = this.this$0;
                String trackMeta = action.getTrackMeta();
                if (trackMeta != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(trackMeta)) != null) {
                    mapLJJ = C337620D5h.LJJ(jSONObjectLJIJI2);
                } else {
                    mapLJJ = null;
                }
                bottomButtonComponent.logWhenClickBuyButton("2", true, mapLJJ);
                return Unit.INSTANCE;
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void addShopCartSuccessEvent(AddShopCartSuccessEvent event) {
        Integer sceneType;
        AddCartMeta addCartMeta;
        int addCartAnimationStyle;
        int iIntValue;
        BottomButtonVO bottomButtonVO;
        BottomButtonMeta bottomButtonMetaValue;
        AddCartMeta addCartMeta2;
        Integer num;
        BottomButtonMeta bottomButtonMetaValue2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.j && !event.isFromPdpActionChain()) {
            Integer sceneType2 = event.getSceneType();
            if ((sceneType2 == null || sceneType2.intValue() != 101) && ((sceneType = event.getSceneType()) == null || sceneType.intValue() != 102)) {
                return;
            }
            BottomButtonVO bottomButtonVO2 = this.f;
            if (bottomButtonVO2 != null && (bottomButtonMetaValue2 = bottomButtonVO2.getBottomButtonMetaValue()) != null) {
                addCartMeta = bottomButtonMetaValue2.getAddCartMeta();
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
                    if (cartBusinessLineId != null && (iIntValue = cartBusinessLineId.intValue()) > 0 && (bottomButtonVO = this.f) != null && (bottomButtonMetaValue = bottomButtonVO.getBottomButtonMetaValue()) != null && (addCartMeta2 = bottomButtonMetaValue.getAddCartMeta()) != null && iIntValue == addCartMeta2.getCartBusinessLineId() && (num = cartNumWithBusinessLine2.getNum()) != null) {
                        count = num.intValue();
                    }
                }
            }
            if (addCartAnimationStyle != 0 && skuImage != null) {
                LJFF(skuImage, count, null);
            } else {
                C325330CiO c325330CiO = this.c;
                if (c325330CiO != null) {
                    c325330CiO.LJI(count);
                }
            }
            LIZ(event.getAddCartNextSchema());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pdpAddShopCartSuccessEvent(com.bytedance.android.ec.model.event.PdpAddShopCartSuccessEvent r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.j
            if (r0 == 0) goto La
            return
        La:
            java.lang.String r4 = r6.getSkuImage()
            java.util.List r0 = r6.getCartNumWithBusinessLine()
            if (r0 == 0) goto L8b
            java.util.Iterator r3 = r0.iterator()
        L18:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.ec.model.sku.CartNumWithBusinessLine r0 = (com.bytedance.android.ec.model.sku.CartNumWithBusinessLine) r0
            java.lang.Integer r1 = r0.getCartBusinessLineId()
            java.lang.Integer r0 = r6.getBusinessLineId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L18
            java.lang.Integer r0 = r6.getBusinessLineId()
            if (r0 == 0) goto L18
        L39:
            com.bytedance.android.ec.model.sku.CartNumWithBusinessLine r2 = (com.bytedance.android.ec.model.sku.CartNumWithBusinessLine) r2
            if (r2 == 0) goto L8b
            java.lang.Integer r0 = r2.getNum()
            if (r0 == 0) goto L8b
            int r2 = r0.intValue()
        L47:
            boolean r0 = r6.getEnableAnimation()
            if (r0 == 0) goto L62
            if (r4 == 0) goto L62
            com.bytedance.android.ec.model.event.ICartAnimationListener r0 = r6.getCartAnimListener()
            r5.LJFF(r4, r2, r0)
        L56:
            boolean r0 = r6.isAutoAddCart()
            if (r0 != 0) goto L61
            java.lang.String r0 = r6.LJIIIZ
            r5.LIZ(r0)
        L61:
            return
        L62:
            boolean r0 = r6.getEnableCartNumAnimation()
            if (r0 == 0) goto L81
            X.0CiO r1 = r5.c
            if (r1 == 0) goto L77
            r0 = 275(0x113, float:3.85E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            r1.LJ(r2, r0)
        L77:
            com.bytedance.android.ec.model.event.ICartAnimationListener r0 = r6.getCartAnimListener()
            if (r0 == 0) goto L56
            r0.onAnimationEnd()
            goto L56
        L81:
            X.0CiO r0 = r5.c
            if (r0 == 0) goto L77
            r0.LJI(r2)
            goto L77
        L89:
            r2 = 0
            goto L39
        L8b:
            int r2 = r6.getCount()
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent.pdpAddShopCartSuccessEvent(com.bytedance.android.ec.model.event.PdpAddShopCartSuccessEvent):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIIIIZZ(String str) {
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        String strOptString;
        Map<String, ? extends Object> mapLIZ;
        String strOptString2;
        String entranceInfo2;
        JSONObject jSONObjectLJIJI2;
        ECAdLogExtra adLogExtra;
        CommonMeta commonMetaBl1 = this.a.bl1();
        if (commonMetaBl1 == null || (adLogExtra = commonMetaBl1.getAdLogExtra()) == null || (strOptString = adLogExtra.getCreativeId()) == null) {
            CommonMeta commonMetaBl12 = this.a.bl1();
            if (commonMetaBl12 != null && (entranceInfo = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                strOptString = jSONObjectLJIJI.optString("creative_id");
            } else {
                return;
            }
        }
        if (strOptString != null) {
            CommonMeta commonMetaBl13 = this.a.bl1();
            if (commonMetaBl13 != null) {
                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
            } else {
                mapLIZ = null;
            }
            CommonMeta commonMetaBl14 = this.a.bl1();
            if (commonMetaBl14 != null && (entranceInfo2 = commonMetaBl14.getEntranceInfo()) != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo2)) != null) {
                strOptString2 = jSONObjectLJIJI2.optString("log_extra");
            } else {
                strOptString2 = null;
            }
            switch (str.hashCode()) {
                case -818891737:
                    if (str.equals("enter_cart")) {
                        AdLogUtils.LIZ.getClass();
                        if (strOptString.length() != 0) {
                            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                            if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
                                IEShoppingHostService iEShoppingHostService = AdLogUtils.LIZIZ;
                                if (iEShoppingHostService != null) {
                                    iEShoppingHostService.postAdEvent("product_detail_ad", "click_cart", "button", strOptString, strOptString2, mapLIZ, null, "umeng");
                                    break;
                                }
                            } else {
                                AdLogUtils.LIZ().logAdTrack("click_cart", null, Long.valueOf(Long.parseLong(strOptString)), strOptString2);
                                break;
                            }
                        }
                    }
                    break;
                case -818408451:
                    if (str.equals("enter_shop")) {
                        AdLogUtils.LIZ.getClass();
                        if (strOptString.length() != 0) {
                            ECAppInfoService eCAppInfoService2 = ECAppInfoService.INSTANCE;
                            if (!eCAppInfoService2.isSaas() && !eCAppInfoService2.isTobSaas()) {
                                IEShoppingHostService iEShoppingHostService2 = AdLogUtils.LIZIZ;
                                if (iEShoppingHostService2 != null) {
                                    iEShoppingHostService2.postAdEvent("product_detail_ad", "otherclick", "shop", strOptString, strOptString2, mapLIZ, null, "umeng");
                                    break;
                                }
                            } else {
                                AdLogUtils.LIZ().logAdTrack("otherclick", null, Long.valueOf(Long.parseLong(strOptString)), strOptString2);
                                break;
                            }
                        }
                    }
                    break;
                case 97926:
                    if (str.equals("buy")) {
                        if (mapLIZ != null) {
                            mapLIZ.put("position", 0);
                        }
                        AdLogUtils.LIZ.getClass();
                        AdLogUtils.LIZLLL(strOptString, strOptString2, mapLIZ);
                        break;
                    }
                    break;
                case 164161734:
                    if (str.equals("add_to_cart")) {
                        AdLogUtils.LIZ.getClass();
                        AdLogUtils.LIZIZ(strOptString, strOptString2, mapLIZ);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0187 A[LOOP:0: B:95:0x0181->B:97:0x0187, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019e  */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.lang.Integer, java.util.Map] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO r41) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent.LJ(com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO):void");
    }

    public final void LJIIIZ(C336210Czw addCartGuideInfo) {
        String str;
        Integer num;
        int i;
        C323860Cg1 firstButtonElementView;
        Object objCreateFailure;
        if (addCartGuideInfo != null && addCartGuideInfo.LJI) {
            C0DDD c0ddd = this.h;
            if (c0ddd != null) {
                c0ddd.LJIJJ = false;
                c0ddd.LJFF();
                return;
            }
            return;
        }
        if (addCartGuideInfo != null && StringUtilsKt.takeIfNotEmpty(addCartGuideInfo.LIZIZ) != null && StringUtilsKt.takeIfNotEmpty(addCartGuideInfo.LIZLLL) != null && (str = addCartGuideInfo.LIZJ) != null && StringUtilsKt.takeIfNotEmpty(str) != null && (num = addCartGuideInfo.LIZ) != null && num.intValue() == 2 && Intrinsics.areEqual(addCartGuideInfo.LJ, Boolean.TRUE)) {
            try {
                String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                ECSPService eCSPService = ECSPService.INSTANCE;
                String string = eCSPService.getString(addCartGuideInfo.LJII, "");
                int i2 = eCSPService.getInt(addCartGuideInfo.LJIIIIZZ, 0);
                if (StringUtilsKt.isNonNullOrEmpty(string) && Intrinsics.areEqual(str2, string)) {
                    i = i2 + 1;
                } else {
                    String str3 = addCartGuideInfo.LJII;
                    Intrinsics.checkNotNull(str2);
                    eCSPService.putString(str3, str2);
                    i = 1;
                }
                eCSPService.setInt(addCartGuideInfo.LJIIIIZZ, i);
                if (ECSettingKeys.getEC_SKU_ADD_CART_GUIDE_CONFIG().contains(String.valueOf(i))) {
                    this.i = addCartGuideInfo;
                    C325330CiO c325330CiO = this.c;
                    if (c325330CiO != null && (firstButtonElementView = c325330CiO.getFirstButtonElementView()) != null) {
                        if (this.h == null) {
                            this.h = new C0DDD(firstButtonElementView);
                        }
                        final C0DDD c0ddd2 = this.h;
                        if (c0ddd2 != null) {
                            ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(this, c0ddd2, 37);
                            Intrinsics.checkNotNullParameter(addCartGuideInfo, "addCartGuideInfo");
                            c0ddd2.setOutsideTouchable(true);
                            c0ddd2.setFocusable(false);
                            LinearLayout linearLayout = new LinearLayout(c0ddd2.LJIJI.getContext());
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(16);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
                            linearLayout.setPadding(0, DimensUtilKt.getDp(6), DimensUtilKt.getDp(6), DimensUtilKt.getDp(6));
                            GenericDraweeView genericDraweeView = new GenericDraweeView(c0ddd2.LJIJI.getContext());
                            ImageHelper.LJ(genericDraweeView, addCartGuideInfo.LIZJ, null, null, null, 120);
                            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(genericDraweeView.getResources());
                            genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadius(DimensUtilKt.getDp(4)));
                            genericDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(DimensUtilKt.getDp(32), DimensUtilKt.getDp(32));
                            marginLayoutParams.rightMargin = DimensUtilKt.getDp(8);
                            linearLayout.addView(genericDraweeView, marginLayoutParams);
                            LinearLayout linearLayout2 = new LinearLayout(c0ddd2.LJIJI.getContext());
                            linearLayout2.setOrientation(1);
                            linearLayout2.setGravity(16);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
                            TextView textView = new TextView(c0ddd2.LJIJI.getContext());
                            textView.setText(addCartGuideInfo.LIZIZ);
                            textView.setGravity(16);
                            textView.setTextSize(13.0f);
                            textView.setTextColor(-1);
                            textView.setMaxLines(1);
                            textView.setMaxWidth(UIUtils.getScreenWidth(textView.getContext()) - DimensUtilKt.getDp(129));
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            C048J.LIZJ(textView, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
                            TextView textView2 = new TextView(c0ddd2.LJIJI.getContext());
                            textView2.setText(addCartGuideInfo.LIZLLL);
                            textView2.setGravity(16);
                            textView2.setTextSize(11.0f);
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                            textView2.setMaxLines(1);
                            textView2.setEllipsize(TextUtils.TruncateAt.END);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new ViewGroup.LayoutParams(-2, -2));
                            textView2.setMaxWidth(UIUtils.getScreenWidth(textView2.getContext()) - DimensUtilKt.getDp(129));
                            linearLayout2.addView(textView);
                            linearLayout2.addView(textView2);
                            linearLayout.addView(linearLayout2);
                            View imageView = new ImageView(c0ddd2.LJIJI.getContext());
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(DimensUtilKt.getDp(12), DimensUtilKt.getDp(12));
                            marginLayoutParams2.leftMargin = DimensUtilKt.getDp(8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams2);
                            imageView.setBackgroundResource(R.drawable.__res_0x7f084b6f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(aLambdaS532S0200000_7, 856));
                            linearLayout.addView(imageView);
                            try {
                                c0ddd2.setBubbleView(linearLayout, Boolean.TRUE);
                                c0ddd2.setArrowVerticalSize(7);
                                c0ddd2.setArrowLongSize(20);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.w.pdp38", "s", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                            c0ddd2.setHorizontalPadding(6);
                            c0ddd2.setShadowLayerYOffset(DimensUtilKt.getDp(8));
                            c0ddd2.setShadowLayerColor(0);
                            c0ddd2.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                            c0ddd2.setNeedPath(false);
                            c0ddd2.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                            c0ddd2.setInAnimTime(100L);
                            c0ddd2.setShowOutAnim(false);
                            c0ddd2.show(firstButtonElementView, 48, true);
                            TimonTransmit.android_view_View_postDelayed(firstButtonElementView, new Runnable() { // from class: X.0D02
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c0ddd2.LJFF();
                                }
                            }, 5000L);
                            c0ddd2.LJIJJ = true;
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM = this.a;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("module_name", "add_cart_guide_popup"));
                                anchorV4TrackerImplLIZIZ.LIZ("pdp_module_show", true, "", true, null);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.add21", "sinpdp", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.C0D03
    public final Boolean LIZJ(String str, JSONObject jSONObject) {
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null) {
            IECLiveHybridComponent iECLiveHybridComponent = c325330CiO.i;
            if (iECLiveHybridComponent != null) {
                iECLiveHybridComponent.sendJsEvent("edit_cart_combo_num", jSONObject);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        String id;
        String trackParamsJStr;
        BottomButtonMeta bottomButtonMetaValue;
        EnterCartMeta enterCartMeta;
        String productId;
        JSONObject jSONObjectLJIJI;
        JSONObject jSONObjectLJIJI2;
        BottomButtonMeta bottomButtonMetaValue2;
        AddCartMeta addCartMeta;
        JSONObject jSONObjectLJIJI3;
        Boolean boolValueOf;
        JSONObject jSONObjectLJIJI4;
        BottomButtonMeta bottomButtonMetaValue3;
        BuyMeta buyMeta;
        JSONObject jSONObjectLJIJI5;
        Boolean boolValueOf2;
        JSONObject jSONObjectLJIJI6;
        BottomButtonMeta bottomButtonMetaValue4;
        AddCartMeta addCartMeta2;
        JSONObject jSONObjectLJIJI7;
        JSONObject jSONObjectLJIJI8;
        Map<String, ? extends Object> mapLIZIZ = null;
        Boolean boolValueOf3 = null;
        Unit unit = null;
        if (action != null && (id = action.getId()) != null) {
            String str = "0";
            String str2 = "";
            switch (id.hashCode()) {
                case -1644511110:
                    if (id.equals("action_find_same_goods")) {
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c7963.d41924", Boolean.FALSE);
                        btmItemBuilder.withView(this.c);
                        String strCreateBtmId = btmItemBuilder.createBtmId();
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.a;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId));
                            anchorV4TrackerImplLIZIZ.LIZ("find_similar_button_show", false, "", false, null);
                            break;
                        }
                    }
                    break;
                case -262296112:
                    if (id.equals("action_enter_cart")) {
                        C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = this.a;
                        c326810Ckm2.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ2 != null) {
                            BottomButtonVO bottomButtonVO = this.f;
                            if (bottomButtonVO != null && (bottomButtonMetaValue = bottomButtonVO.getBottomButtonMetaValue()) != null && (enterCartMeta = bottomButtonMetaValue.getEnterCartMeta()) != null) {
                                trackParamsJStr = enterCartMeta.getTrackParamsJStr();
                            } else {
                                trackParamsJStr = null;
                            }
                            JSONObject jSONObjectLJIJI9 = C337620D5h.LJIJI(trackParamsJStr);
                            if (jSONObjectLJIJI9 != null) {
                                mapLIZIZ = C396401Zf.LIZIZ(jSONObjectLJIJI9);
                            }
                            anchorV4TrackerImplLIZIZ2.LIZLLL = mapLIZIZ;
                            anchorV4TrackerImplLIZIZ2.LIZ("show_cart_entrance", false, "", false, null);
                            break;
                        }
                    }
                    break;
                case -261812826:
                    if (id.equals("action_enter_shop")) {
                        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b8094.c7963.d9242", Boolean.FALSE);
                        btmItemBuilder2.withView(this.c);
                        String strCreateBtmId2 = btmItemBuilder2.createBtmId();
                        C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM3 = this.a;
                        c326810Ckm3.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
                        if (anchorV4TrackerImplLIZIZ3 != null) {
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("entrance_location", "product_detail_tab");
                            pairArr[1] = TuplesKt.to("store_type", "shop");
                            CommonMeta commonMetaBl1 = this.a.bl1();
                            if (commonMetaBl1 != null && (productId = commonMetaBl1.getProductId()) != null) {
                                str2 = productId;
                            }
                            pairArr[2] = TuplesKt.to("pre_product_id", str2);
                            pairArr[3] = TuplesKt.to("btm_id", strCreateBtmId2);
                            anchorV4TrackerImplLIZIZ3.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                            anchorV4TrackerImplLIZIZ3.LIZ("show_store_entrance", false, "", false, null);
                        }
                        if (!this.g) {
                            this.g = true;
                            IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
                            if (iECStoreService != null) {
                                iECStoreService.onStoreEntranceShow();
                                break;
                            }
                        }
                    }
                    break;
                case 13598893:
                    if (id.equals("action_open_schema")) {
                        try {
                            C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM4 = this.a;
                            c326810Ckm4.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM4);
                            if (anchorV4TrackerImplLIZIZ4 != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                String meta = action.getMeta();
                                if (meta != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(meta)) != null) {
                                    linkedHashMap.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI2));
                                }
                                String trackMeta = action.getTrackMeta();
                                if (trackMeta != null && (jSONObjectLJIJI = C337620D5h.LJIJI(trackMeta)) != null) {
                                    linkedHashMap.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI));
                                }
                                anchorV4TrackerImplLIZIZ4.LIZLLL = linkedHashMap;
                                PageFinder pageFinderVia = PageFinder.via((View) this.c);
                                String trackMeta2 = action.getTrackMeta();
                                if (trackMeta2 != null) {
                                    str2 = trackMeta2;
                                }
                                anchorV4TrackerImplLIZIZ4.LIZ("show_buy_now", false, str2, false, pageFinderVia);
                                unit = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(unit);
                            break;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.bot5", "hsthub", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    break;
                case 198295501:
                    if (id.equals("action_im")) {
                        C326810Ckm c326810Ckm5 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM5 = this.a;
                        c326810Ckm5.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM5);
                        if (anchorV4TrackerImplLIZIZ5 != null) {
                            anchorV4TrackerImplLIZIZ5.LIZ("show_consultation", false, "", false, null);
                            break;
                        }
                    }
                    break;
                case 238756925:
                    if (id.equals("action_add_to_cart")) {
                        C326810Ckm c326810Ckm6 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM6 = this.a;
                        c326810Ckm6.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(anchorV4VM6);
                        if (anchorV4TrackerImplLIZIZ6 != null) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            String trackMeta3 = action.getTrackMeta();
                            if (trackMeta3 != null && (jSONObjectLJIJI3 = C337620D5h.LJIJI(trackMeta3)) != null) {
                                linkedHashMap2.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI3));
                            }
                            BottomButtonVO bottomButtonVO2 = this.f;
                            if (bottomButtonVO2 == null || (bottomButtonMetaValue2 = bottomButtonVO2.getBottomButtonMetaValue()) == null || (addCartMeta = bottomButtonMetaValue2.getAddCartMeta()) == null || !addCartMeta.getSetCartGrey()) {
                                str = ProfileManager.VERSION;
                            }
                            linkedHashMap2.put("cart_button_status", str);
                            linkedHashMap2.put("btm", "a1.b8094.c7963.d8736");
                            anchorV4TrackerImplLIZIZ6.LIZLLL = linkedHashMap2;
                            anchorV4TrackerImplLIZIZ6.LIZ("show_add_to_cart", false, "", false, PageFinder.via((View) this.c));
                            break;
                        }
                    }
                    break;
                case 1210086935:
                    if (id.equals("action_deposit_appoint")) {
                        C326810Ckm c326810Ckm7 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM7 = this.a;
                        c326810Ckm7.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM7);
                        if (anchorV4TrackerImplLIZIZ7 != null) {
                            anchorV4TrackerImplLIZIZ7.LIZ("show_buy_now", false, "", false, null);
                            break;
                        }
                    }
                    break;
                case 1586109880:
                    if (id.equals("action_appoint")) {
                        C326810Ckm c326810Ckm8 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM8 = this.a;
                        c326810Ckm8.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ8 = C326810Ckm.LIZIZ(anchorV4VM8);
                        if (anchorV4TrackerImplLIZIZ8 != null) {
                            anchorV4TrackerImplLIZIZ8.LIZ("show_buy_now", false, "", false, null);
                            break;
                        }
                    }
                    break;
                case 1852186877:
                    if (id.equals("action_buy")) {
                        String meta2 = action.getMeta();
                        if (meta2 != null && (jSONObjectLJIJI5 = C337620D5h.LJIJI(meta2)) != null) {
                            boolValueOf = Boolean.valueOf(jSONObjectLJIJI5.optBoolean("is_custombuying"));
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            C326810Ckm c326810Ckm9 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM9 = this.a;
                            c326810Ckm9.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ9 = C326810Ckm.LIZIZ(anchorV4VM9);
                            if (anchorV4TrackerImplLIZIZ9 != null) {
                                anchorV4TrackerImplLIZIZ9.LIZ("send_gift_button_show", false, "", false, null);
                            }
                        } else {
                            C326810Ckm c326810Ckm10 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM10 = this.a;
                            c326810Ckm10.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ10 = C326810Ckm.LIZIZ(anchorV4VM10);
                            if (anchorV4TrackerImplLIZIZ10 != null) {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                String trackMeta4 = action.getTrackMeta();
                                if (trackMeta4 != null && (jSONObjectLJIJI4 = C337620D5h.LJIJI(trackMeta4)) != null) {
                                    linkedHashMap3.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI4));
                                }
                                anchorV4TrackerImplLIZIZ10.LIZLLL = linkedHashMap3;
                                String trackMeta5 = action.getTrackMeta();
                                if (trackMeta5 != null) {
                                    str2 = trackMeta5;
                                }
                                anchorV4TrackerImplLIZIZ10.LIZ("show_buy_now", false, str2, false, null);
                            }
                        }
                        BottomButtonVO bottomButtonVO3 = this.f;
                        if (bottomButtonVO3 != null && (bottomButtonMetaValue3 = bottomButtonVO3.getBottomButtonMetaValue()) != null && (buyMeta = bottomButtonMetaValue3.getBuyMeta()) != null && Intrinsics.areEqual(buyMeta.getJoinMemberType(), "follow")) {
                            C326810Ckm c326810Ckm11 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM11 = this.a;
                            c326810Ckm11.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ11 = C326810Ckm.LIZIZ(anchorV4VM11);
                            if (anchorV4TrackerImplLIZIZ11 != null) {
                                anchorV4TrackerImplLIZIZ11.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_name", buyMeta.getJoinMemberType()));
                                anchorV4TrackerImplLIZIZ11.LIZ("pd_click_button_show", false, "", false, null);
                                break;
                            }
                        }
                    }
                    break;
                case 1852202900:
                    if (id.equals("action_sku")) {
                        String meta3 = action.getMeta();
                        if (meta3 != null && (jSONObjectLJIJI8 = C337620D5h.LJIJI(meta3)) != null) {
                            boolValueOf2 = Boolean.valueOf(jSONObjectLJIJI8.optBoolean("is_add_to_cart"));
                            boolValueOf3 = Boolean.valueOf(jSONObjectLJIJI8.optBoolean("is_custombuying"));
                        } else {
                            boolValueOf2 = null;
                        }
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolValueOf2, bool)) {
                            C326810Ckm c326810Ckm12 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM12 = this.a;
                            c326810Ckm12.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ12 = C326810Ckm.LIZIZ(anchorV4VM12);
                            if (anchorV4TrackerImplLIZIZ12 != null) {
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                String trackMeta6 = action.getTrackMeta();
                                if (trackMeta6 != null && (jSONObjectLJIJI7 = C337620D5h.LJIJI(trackMeta6)) != null) {
                                    linkedHashMap4.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI7));
                                }
                                BottomButtonVO bottomButtonVO4 = this.f;
                                if (bottomButtonVO4 == null || (bottomButtonMetaValue4 = bottomButtonVO4.getBottomButtonMetaValue()) == null || (addCartMeta2 = bottomButtonMetaValue4.getAddCartMeta()) == null || !addCartMeta2.getSetCartGrey()) {
                                    str = ProfileManager.VERSION;
                                }
                                linkedHashMap4.put("cart_button_status", str);
                                linkedHashMap4.put("btm", "a1.b8094.c7963.d8736");
                                anchorV4TrackerImplLIZIZ12.LIZLLL = linkedHashMap4;
                                anchorV4TrackerImplLIZIZ12.LIZ("show_add_to_cart", false, "", false, PageFinder.via((View) this.c));
                                break;
                            }
                        } else if (Intrinsics.areEqual(boolValueOf3, bool)) {
                            C326810Ckm c326810Ckm13 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM13 = this.a;
                            c326810Ckm13.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ13 = C326810Ckm.LIZIZ(anchorV4VM13);
                            if (anchorV4TrackerImplLIZIZ13 != null) {
                                anchorV4TrackerImplLIZIZ13.LIZ("send_gift_button_show", false, "", false, null);
                                break;
                            }
                        } else {
                            C326810Ckm c326810Ckm14 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM14 = this.a;
                            c326810Ckm14.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ14 = C326810Ckm.LIZIZ(anchorV4VM14);
                            if (anchorV4TrackerImplLIZIZ14 != null) {
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                String trackMeta7 = action.getTrackMeta();
                                if (trackMeta7 != null && (jSONObjectLJIJI6 = C337620D5h.LJIJI(trackMeta7)) != null) {
                                    linkedHashMap5.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI6));
                                }
                                anchorV4TrackerImplLIZIZ14.LIZLLL = linkedHashMap5;
                                String trackMeta8 = action.getTrackMeta();
                                if (trackMeta8 != null) {
                                    str2 = trackMeta8;
                                }
                                anchorV4TrackerImplLIZIZ14.LIZ("show_buy_now", false, str2, false, null);
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    public final void LJI(final View view, CommonMeta commonMeta, final AddCartMeta addCartMeta) {
        Long lValueOf;
        if (addCartMeta != null) {
            addCartMeta.fillCommonMeta(commonMeta);
            if (ShoppingAbilitiesAB.getADD_CART_DIRECTLY() == 1) {
                IShoppingAbilities iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class);
                if (iShoppingAbilities != null) {
                    int iTag2SceneType$default = SkuSceneType.tag2SceneType$default(SkuSceneType.INSTANCE, 0L, null, false, null, false, 30, null);
                    String originType = addCartMeta.getOriginType();
                    String str = "";
                    if (originType == null) {
                        originType = "";
                    }
                    String originId = addCartMeta.getOriginId();
                    if (originId == null) {
                        originId = "";
                    }
                    String promotionId = addCartMeta.getPromotionId();
                    if (promotionId == null) {
                        promotionId = "";
                    }
                    String productId = addCartMeta.getProductId();
                    if (productId == null) {
                        productId = "";
                    }
                    String trackExtra = addCartMeta.getTrackExtra();
                    if (trackExtra == null) {
                        trackExtra = "";
                    }
                    AddCartRequired addCartRequired = new AddCartRequired(iTag2SceneType$default, -1, originType, originId, promotionId, productId, trackExtra);
                    if (commonMeta != null && (lValueOf = Long.valueOf(commonMeta.getPromotionSource())) != null) {
                        long jLongValue = lValueOf.longValue();
                        String liveRoomId = addCartMeta.getLiveRoomId();
                        if (liveRoomId == null) {
                            liveRoomId = "";
                        }
                        String shopId = addCartMeta.getShopId();
                        if (shopId == null) {
                            shopId = "";
                        }
                        boolean setCartGrey = addCartMeta.getSetCartGrey();
                        boolean zIsGroupingBuy = addCartMeta.isGroupingBuy();
                        String receiveAddressId = addCartMeta.getReceiveAddressId();
                        String authorId = addCartMeta.getAuthorId();
                        if (authorId != null) {
                            str = authorId;
                        }
                        iShoppingAbilities.addCartDirectly(view, addCartRequired, new AddCartOptional(jLongValue, setCartGrey, str, addCartMeta.getSecAuthorId(), liveRoomId, shopId, null, null, null, addCartMeta.getMarketChannel(), Boolean.valueOf(zIsGroupingBuy), receiveAddressId, addCartMeta.getAddCartListener(), addCartMeta.getComboNum(), BtmSDK.INSTANCE.getPageId(PageFinder.via(view)), 448, null), new AddCartResult() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent$handleAddCartWithMeta$1
                            @Override // com.bytedance.android.ec.common.api.abilities.AddCartResult
                            public final void logCallBack() {
                                IECUserTrackerMarketingService marketingService;
                                IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                                if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                                    marketingService.postAction("product_detail_add_cart", PostActionType.DO, "product_detail");
                                }
                            }

                            @Override // com.bytedance.android.ec.common.api.abilities.AddCartResult
                            public final void clickCallBack() {
                                String skuId;
                                Long productMinPrice;
                                Long discountMinPrice;
                                Long regularPrice;
                                Long subsidyPrice;
                                Object obj;
                                Object obj2;
                                BottomButtonMeta bottomButtonMetaValue;
                                AddCartMeta addCartMeta2;
                                BtmSDK btmSDK = BtmSDK.INSTANCE;
                                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c7963.d8736", Boolean.FALSE);
                                btmItemBuilder.withView(view);
                                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                                AnchorV4VM anchorV4VM = this.a;
                                c326810Ckm.getClass();
                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                                if (anchorV4TrackerImplLIZIZ != null) {
                                    Pair[] pairArr = new Pair[11];
                                    boolean z = false;
                                    pairArr[0] = TuplesKt.to("btm_id", strCreateBtmId);
                                    pairArr[1] = TuplesKt.to("log_id", this.a.vl1().LIZIZ);
                                    CommonMeta commonMetaBl1 = this.a.bl1();
                                    Long subsidyMarketPrice = null;
                                    if (commonMetaBl1 != null) {
                                        skuId = commonMetaBl1.getSkuId();
                                    } else {
                                        skuId = null;
                                    }
                                    pairArr[2] = TuplesKt.to("sku_id", skuId);
                                    CommonMeta commonMetaBl12 = this.a.bl1();
                                    if (commonMetaBl12 != null) {
                                        productMinPrice = commonMetaBl12.getProductMinPrice();
                                    } else {
                                        productMinPrice = null;
                                    }
                                    pairArr[3] = TuplesKt.to("effective_min_price", productMinPrice);
                                    CommonMeta commonMetaBl13 = this.a.bl1();
                                    if (commonMetaBl13 != null) {
                                        discountMinPrice = commonMetaBl13.getDiscountMinPrice();
                                    } else {
                                        discountMinPrice = null;
                                    }
                                    pairArr[4] = TuplesKt.to("discount_min_price", discountMinPrice);
                                    CommonMeta commonMetaBl14 = this.a.bl1();
                                    if (commonMetaBl14 != null) {
                                        regularPrice = commonMetaBl14.getRegularPrice();
                                    } else {
                                        regularPrice = null;
                                    }
                                    pairArr[5] = TuplesKt.to("regular_price", regularPrice);
                                    CommonMeta commonMetaBl15 = this.a.bl1();
                                    if (commonMetaBl15 != null) {
                                        subsidyPrice = commonMetaBl15.getSubsidyPrice();
                                    } else {
                                        subsidyPrice = null;
                                    }
                                    pairArr[6] = TuplesKt.to("subsidy_price", subsidyPrice);
                                    CommonMeta commonMetaBl16 = this.a.bl1();
                                    if (commonMetaBl16 != null) {
                                        subsidyMarketPrice = commonMetaBl16.getSubsidyMarketPrice();
                                    }
                                    pairArr[7] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice);
                                    BottomButtonVO bottomButtonVO = this.f;
                                    if (bottomButtonVO != null && (bottomButtonMetaValue = bottomButtonVO.getBottomButtonMetaValue()) != null && (addCartMeta2 = bottomButtonMetaValue.getAddCartMeta()) != null && addCartMeta2.getSetCartGrey()) {
                                        z = true;
                                    }
                                    String str2 = "0";
                                    if (z) {
                                        obj = "0";
                                    } else {
                                        obj = ProfileManager.VERSION;
                                    }
                                    pairArr[8] = TuplesKt.to("cart_button_status", obj);
                                    if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
                                        obj2 = "0";
                                    } else {
                                        obj2 = ProfileManager.VERSION;
                                    }
                                    pairArr[9] = TuplesKt.to("is_auth", obj2);
                                    if (addCartMeta.getWithAddCartGuide()) {
                                        str2 = ProfileManager.VERSION;
                                    }
                                    pairArr[10] = TuplesKt.to("add_cart_guide_popup_show", str2);
                                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mutableMapOf(pairArr);
                                    anchorV4TrackerImplLIZIZ.LIZ("click_add_to_cart", true, "", true, null);
                                }
                            }

                            @Override // com.bytedance.android.ec.common.api.abilities.AddCartResult
                            public final void onSuccess(int i) {
                                if (addCartMeta.getAddCartAnimationStyle() != 0) {
                                    return;
                                }
                                AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
                                Context context = view.getContext();
                                ToastElement addCartToast = addCartMeta.getAddCartToast();
                                BottomButtonComponent bottomButtonComponent = this;
                                AnchorV4ToastUtil.LIZ(anchorV4ToastUtil, context, addCartToast, bottomButtonComponent.a, new ALambdaS281S0300000_7(view, bottomButtonComponent, addCartMeta, 14), 8);
                            }
                        });
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalStateException("Required value was null.");
                    }
                }
            } else {
                AddCartComponent addCartComponent = new AddCartComponent(view, this.a, addCartMeta);
                Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent$handleAddCartWithMeta$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        num.intValue();
                        if (addCartMeta.getAddCartAnimationStyle() == 0) {
                            AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
                            Context context = view.getContext();
                            ToastElement addCartToast = addCartMeta.getAddCartToast();
                            BottomButtonComponent bottomButtonComponent = this;
                            AnchorV4ToastUtil.LIZ(anchorV4ToastUtil, context, addCartToast, bottomButtonComponent.a, new ALambdaS281S0300000_7(view, bottomButtonComponent, addCartMeta, 15), 8);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (C336090Czk.LIZ()) {
                    AuthUtils authUtils = AuthUtils.LIZ;
                    C332270Cta c332270Cta = C332270Cta.LIZ;
                    View view2 = addCartComponent.LIZ;
                    c332270Cta.getClass();
                    Activity activityLIZIZ = C332270Cta.LIZIZ(view2);
                    long promotionSource = addCartComponent.LIZJ.getPromotionSource();
                    ALambdaS583S0200000_7 aLambdaS583S0200000_7 = new ALambdaS583S0200000_7(addCartComponent, (AddCartComponent) function1, (Function1<? super Integer, Unit>) 7);
                    authUtils.getClass();
                    AuthUtils.LIZ(activityLIZIZ, promotionSource, null, aLambdaS583S0200000_7);
                } else {
                    AddCartMeta addCartMeta2 = addCartComponent.LIZJ;
                    Context context = addCartComponent.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    addCartComponent.LIZ(addCartMeta2, context, function1);
                }
            }
            LJIIIIZZ("add_to_cart");
        }
    }

    @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
    public final void logWhenClickBuyButton(String enterPageType, boolean z, Map<String, String> map) {
        boolean z2;
        ECAdLogExtra adLogExtra;
        String promotionId;
        boolean z3;
        Long lValueOf;
        String skuId;
        Long productMinPrice;
        Long discountMinPrice;
        Long regularPrice;
        Long subsidyPrice;
        Long subsidyMarketPrice;
        String str;
        Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c7963.d2435", Boolean.FALSE);
        C325330CiO c325330CiO = this.c;
        if (c325330CiO != null) {
            btmItemBuilder.withView(c325330CiO);
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.a;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            Long productMinPrice2 = null;
            if (anchorV4TrackerImplLIZIZ != null) {
                Pair[] pairArr = new Pair[12];
                pairArr[0] = TuplesKt.to("carrier_type", "full_screen_card");
                pairArr[1] = TuplesKt.to("click_to_areacode", enterPageType);
                pairArr[2] = TuplesKt.to("btm_id", strCreateBtmId);
                pairArr[3] = TuplesKt.to("log_id", this.a.vl1().LIZIZ);
                CommonMeta commonMetaBl1 = this.a.bl1();
                if (commonMetaBl1 != null) {
                    skuId = commonMetaBl1.getSkuId();
                } else {
                    skuId = null;
                }
                pairArr[4] = TuplesKt.to("sku_id", skuId);
                CommonMeta commonMetaBl12 = this.a.bl1();
                if (commonMetaBl12 != null) {
                    productMinPrice = commonMetaBl12.getProductMinPrice();
                } else {
                    productMinPrice = null;
                }
                pairArr[5] = TuplesKt.to("effective_min_price", productMinPrice);
                CommonMeta commonMetaBl13 = this.a.bl1();
                if (commonMetaBl13 != null) {
                    discountMinPrice = commonMetaBl13.getDiscountMinPrice();
                } else {
                    discountMinPrice = null;
                }
                pairArr[6] = TuplesKt.to("discount_min_price", discountMinPrice);
                CommonMeta commonMetaBl14 = this.a.bl1();
                if (commonMetaBl14 != null) {
                    regularPrice = commonMetaBl14.getRegularPrice();
                } else {
                    regularPrice = null;
                }
                pairArr[7] = TuplesKt.to("regular_price", regularPrice);
                CommonMeta commonMetaBl15 = this.a.bl1();
                if (commonMetaBl15 != null) {
                    subsidyPrice = commonMetaBl15.getSubsidyPrice();
                } else {
                    subsidyPrice = null;
                }
                pairArr[8] = TuplesKt.to("subsidy_price", subsidyPrice);
                CommonMeta commonMetaBl16 = this.a.bl1();
                if (commonMetaBl16 != null) {
                    subsidyMarketPrice = commonMetaBl16.getSubsidyMarketPrice();
                } else {
                    subsidyMarketPrice = null;
                }
                pairArr[9] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice);
                if (((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[10] = TuplesKt.to("is_auth", str);
                pairArr[11] = TuplesKt.to("is_direct_buy", Integer.valueOf(Intrinsics.areEqual(enterPageType, ProfileManager.VERSION) ? 1 : 0));
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (map != null) {
                    mapMutableMapOf.putAll(map);
                }
                anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
                anchorV4TrackerImplLIZIZ.LIZ("click_product", true, "", true, null);
            }
            C0D3C c0d3c = C0D3C.LIZ;
            AnchorV4VM mViewModel = this.a;
            c0d3c.getClass();
            Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
            C0D3C.LIZLLL("click_buy_right_now_btn", mViewModel, new HashMap());
            C334620CxN c334620CxN = C334620CxN.LIZ;
            CommonMeta commonMetaBl17 = this.a.bl1();
            if (commonMetaBl17 != null && commonMetaBl17.isLuban()) {
                z2 = true;
            } else {
                z2 = false;
            }
            CommonMeta commonMetaBl18 = this.a.bl1();
            if (commonMetaBl18 != null) {
                adLogExtra = commonMetaBl18.getAdLogExtra();
            } else {
                adLogExtra = null;
            }
            long jKl1 = this.a.kl1();
            CommonMeta commonMetaBl19 = this.a.bl1();
            if (commonMetaBl19 != null) {
                promotionId = commonMetaBl19.getPromotionId();
            } else {
                promotionId = null;
            }
            CommonMeta commonMetaBl110 = this.a.bl1();
            if (commonMetaBl110 != null && commonMetaBl110.getFromLive()) {
                z3 = true;
            } else {
                z3 = false;
            }
            CommonMeta commonMetaBl111 = this.a.bl1();
            if (commonMetaBl111 != null) {
                lValueOf = Long.valueOf(commonMetaBl111.getPromotionSource());
            } else {
                lValueOf = null;
            }
            CommonMeta commonMetaBl112 = this.a.bl1();
            if (commonMetaBl112 != null) {
                productMinPrice2 = commonMetaBl112.getProductMinPrice();
            }
            c334620CxN.getClass();
            C334620CxN.LIZ(z2, adLogExtra, jKl1, promotionId, z3, lValueOf, productMinPrice2);
            this.a.pl1().LJIIIIZZ = true;
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void LJFF(String str, int i, ICartAnimationListener iCartAnimationListener) {
        RecyclerView recyclerView;
        Context context;
        boolean z;
        View viewLIZ;
        Object systemService;
        WindowManager windowManager;
        C331740Csj c331740Csj;
        View viewLIZ2;
        C331740Csj c331740Csj2;
        AddCartMeta addCartMeta;
        if (this.c != null && (recyclerView = this.d) != null && (context = recyclerView.getContext()) != null) {
            BottomButtonMeta bottomButtonMeta = this.a.R;
            if (bottomButtonMeta != null && (addCartMeta = bottomButtonMeta.getAddCartMeta()) != null && addCartMeta.getAddCartAnimationV2()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                View cartIcon = this.c.getCartIcon();
                if (cartIcon != null) {
                    PdContext pdContext = this.a.L;
                    if ((pdContext != null && (c331740Csj2 = pdContext.LJFF) != null && (viewLIZ2 = c331740Csj2.LIZ()) != null) || (viewLIZ2 = this.d) != null) {
                        PdpAddCartAnimationV2 pdpAddCartAnimationV2 = new PdpAddCartAnimationV2(context);
                        pdpAddCartAnimationV2.LIZLLL = str;
                        int width = viewLIZ2.getWidth() / 2;
                        Point pointLIZ = C336220Czx.LIZ(width, width, viewLIZ2);
                        Point pointLIZ2 = C336220Czx.LIZ(cartIcon.getWidth() / 2, cartIcon.getHeight() / 2, cartIcon);
                        pdpAddCartAnimationV2.LIZIZ = pointLIZ;
                        pdpAddCartAnimationV2.LIZJ = pointLIZ2;
                        pdpAddCartAnimationV2.LIZJ(new ALambdaS57S0301000_7(this, i, context, iCartAnimationListener, 0));
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.c == null) {
                return;
            }
            PdContext pdContext2 = this.a.L;
            if (pdContext2 == null || (c331740Csj = pdContext2.LJFF) == null || (viewLIZ = c331740Csj.LIZ()) == null) {
                viewLIZ = this.d;
            }
            View cartIcon2 = this.c.getCartIcon();
            if (cartIcon2 == null || viewLIZ == null) {
                return;
            }
            Context context2 = this.c.getContext();
            if (context2 != null) {
                systemService = context2.getSystemService("window");
            } else {
                systemService = null;
            }
            if (systemService instanceof WindowManager) {
                windowManager = (WindowManager) systemService;
            } else {
                windowManager = null;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLIZ, iArr);
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(cartIcon2, iArr2);
            Context context3 = this.c.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ECDraweeView eCDraweeView = new ECDraweeView(context3, null, 0);
            ECFrescoHelper.bindImageResize(eCDraweeView, str, viewLIZ.getWidth(), viewLIZ.getWidth());
            eCDraweeView.setCornerRadius(viewLIZ.getWidth() / 2);
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(this.c.getContext());
            iArr[1] = iArr[1] - statusBarHeight;
            iArr2[1] = iArr2[1] - statusBarHeight;
            iArr2[0] = iArr2[0] + (cartIcon2.getWidth() / 2);
            iArr2[1] = iArr2[1] + (cartIcon2.getHeight() / 2);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = viewLIZ.getWidth();
            layoutParams.height = viewLIZ.getWidth();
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
            valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1((Object) eCDraweeView, 54));
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(layoutParams.x), Integer.valueOf(layoutParams.y)});
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(((-layoutParams.width) / 2) + iArr2[0]), Integer.valueOf(iArr2[1] - (layoutParams.height / 2))});
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new C0D1T(new Point(((Number) listListOf2.get(0)).intValue(), (((Number) listListOf.get(1)).intValue() + ((Number) listListOf2.get(1)).intValue()) / 2)), new Point(((Number) listListOf.get(0)).intValue(), ((Number) listListOf.get(1)).intValue()), new Point(((Number) listListOf2.get(0)).intValue(), ((Number) listListOf2.get(1)).intValue()));
            valueAnimatorOfObject2.addUpdateListener(new AUListenerS60S0400000_6(valueAnimatorOfObject2, windowManager, eCDraweeView, layoutParams, 0));
            valueAnimatorOfObject2.setDuration(400L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2);
            AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS3S0501000_7(eCDraweeView, windowManager, this, i, cartIcon2, iCartAnimationListener, 0));
            animatorSet.start();
        }
    }

    public BottomButtonComponent(AnchorV4VM anchorV4VM, FragmentManager fragmentManager, C325330CiO c325330CiO, RecyclerView recyclerView, SlcContext slcContext) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.b = fragmentManager;
        this.c = c325330CiO;
        this.d = recyclerView;
        this.e = slcContext;
        anchorV4VM.vm1(this);
        anchorV4VM.b2 = this;
        EventBusWrapper.register(this);
    }

    public static void LJII(BottomButtonComponent bottomButtonComponent, View view, Activity activity, CommonMeta commonMeta, LinkedTreeMap linkedTreeMap, C0D0B c0d0b, SkuMeta skuMeta, boolean z, BtmModel btmModel, Map map, IChainMonitor iChainMonitor, int i) {
        AddCartMeta addCartMeta;
        String str;
        LinkedTreeMap<String, Object> trackMeta;
        BottomButtonMeta bottomButtonMetaValue;
        IChainMonitor iChainMonitor2 = iChainMonitor;
        Map linkedHashMap = map;
        BtmModel btmModel2 = btmModel;
        LinkedTreeMap<String, Object> linkedTreeMap2 = null;
        if ((i & 128) != 0) {
            btmModel2 = null;
        }
        if ((i & 256) != 0) {
            linkedHashMap = null;
        }
        if ((i & 512) != 0) {
            iChainMonitor2 = null;
        }
        bottomButtonComponent.getClass();
        if (skuMeta != null) {
            skuMeta.fillCommonMeta(commonMeta);
            BottomButtonVO bottomButtonVO = bottomButtonComponent.f;
            if (bottomButtonVO != null && (bottomButtonMetaValue = bottomButtonVO.getBottomButtonMetaValue()) != null) {
                addCartMeta = bottomButtonMetaValue.getAddCartMeta();
            } else {
                addCartMeta = null;
            }
            skuMeta.setAddCartMeta(addCartMeta);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(linkedTreeMap);
            LinkedTreeMap<String, Object> trackMeta2 = skuMeta.getTrackMeta();
            if (trackMeta2 != null) {
                linkedHashMap2.putAll(trackMeta2);
            }
            AddCartMeta addCartMeta2 = skuMeta.getAddCartMeta();
            if (addCartMeta2 != null && (trackMeta = addCartMeta2.getTrackMeta()) != null) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                trackMeta.putAll(linkedHashMap);
                linkedTreeMap2 = trackMeta;
            }
            new SkuComponentComponent(activity, c0d0b, new C0CWB(linkedHashMap2, linkedTreeMap2), skuMeta, bottomButtonComponent.a, btmModel2, bottomButtonComponent.d, iChainMonitor2).LIZJ(view, z);
            if (c0d0b.LJI) {
                str = "add_to_cart";
            } else {
                str = "buy";
            }
            bottomButtonComponent.LJIIIIZZ(str);
            return;
        }
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILJJIL().LJIIIIZZ(-2, null);
    }
}
