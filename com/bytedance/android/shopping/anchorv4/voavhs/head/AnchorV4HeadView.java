package com.bytedance.android.shopping.anchorv4.voavhs.head;

import X.C0XNL;
import X.C321160Cbf;
import X.C321940Ccv;
import X.InterfaceC317990CRu;
import X.InterfaceC321650CcS;
import X.InterfaceC321690CcW;
import X.InterfaceC321930Ccu;
import X.InterfaceC322350Cda;
import X.InterfaceC322360Cdb;
import X.InterfaceC330310CqQ;
import Y.ACallableS17S1200000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsData;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchItemData;
import com.bytedance.android.shopping.anchorv4.dto.business.ProductInfo;
import com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.android.shopping.anchorv4.voavhs.head.vo.CommentVideoInfo;
import com.bytedance.android.shopping.anchorv4.voavhs.headbottom.AnchorV4HeadBottomView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4HeadView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public AnchorV4HeadVO g;
    public AnchorV4VM h;
    public LinkedTreeMap<String, Object> i;
    public List<C321160Cbf> j;
    public SlcRenderContext k;
    public final Lazy l;

    public final SlcRenderContext getSlcRenderContext() {
        return this.k;
    }

    static {
        new Object() { // from class: X.0CR3
        };
    }

    private final View getFlBack() {
        return (View) this.e.getValue();
    }

    private final AnchorV4HeadBottomView getHeadBottomView() {
        return (AnchorV4HeadBottomView) this.f.getValue();
    }

    public final FrameLayout getDownTabIndicatorContainer() {
        return (FrameLayout) this.c.getValue();
    }

    public final FrameLayout getIndicatorsContainer() {
        return (FrameLayout) this.b.getValue();
    }

    public final LinearLayout getLlFloatButtonElements() {
        return (LinearLayout) this.d.getValue();
    }

    public final C321940Ccv getSlidesAndIndicatorComponent() {
        return (C321940Ccv) this.l.getValue();
    }

    public final FrameLayout getSlidesContainer() {
        return (FrameLayout) this.a.getValue();
    }

    public final void setSlcRenderContext(SlcRenderContext slcRenderContext) {
        this.k = slcRenderContext;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.AnchorV4HeadView", "com_bytedance_android_shopping_anchorv4_voavhs_head_AnchorV4HeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4HeadView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView$slidesContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.au_);
            }
        });
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView$indicatorsContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.atk);
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView$downTabIndicatorContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.r9s);
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView$llFloatButtonElements$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinearLayout invoke() {
                return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.i___res_0x7f0a3f89);
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView$flBack$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.bj5);
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 438));
        this.j = CollectionsKt__CollectionsKt.emptyList();
        this.l = LazyKt__LazyJVMKt.lazy(new Function0<C321940Ccv>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView$slidesAndIndicatorComponent$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r10v0, types: [X.0CdM] */
            /* JADX WARN: Type inference failed for: r11v0, types: [X.0CeE] */
            /* JADX WARN: Type inference failed for: r12v0, types: [X.0CcH] */
            /* JADX WARN: Type inference failed for: r13v0, types: [X.0CdN] */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0Crx] */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.0CRQ] */
            /* JADX WARN: Type inference failed for: r9v0, types: [X.0CdL] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C321940Ccv invoke() {
                FrameLayout slidesContainer = this.this$0.getSlidesContainer();
                Intrinsics.checkNotNullExpressionValue(slidesContainer, "access$getSlidesContainer(...)");
                FrameLayout indicatorsContainer = this.this$0.getIndicatorsContainer();
                Intrinsics.checkNotNullExpressionValue(indicatorsContainer, "access$getIndicatorsContainer(...)");
                FrameLayout downTabIndicatorContainer = this.this$0.getDownTabIndicatorContainer();
                Intrinsics.checkNotNullExpressionValue(downTabIndicatorContainer, "access$getDownTabIndicatorContainer(...)");
                final AnchorV4HeadView anchorV4HeadView = this.this$0;
                final Context context2 = context;
                ?? r7 = new InterfaceC321930Ccu() { // from class: X.0Crx
                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJIIIIZZ(String str) {
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LIZ() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_group_type", UGCMonitor.TYPE_VIDEO));
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIJLIJ() {
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        if (anchorV4VM != null) {
                            C0D3C.LIZ.getClass();
                            C0D3C.LIZLLL("click_main_img", anchorV4VM, new HashMap());
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIILJJIL() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", UGCMonitor.EVENT_COMMENT));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_images_tab_more_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIIZILJ() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_location", "header_area"));
                            anchorV4TrackerImplLIZIZ.LIZ("click_store_entrance", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIL() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", "buyers_show"));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_images_tab_more_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIJL() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_location", "header_area"));
                            anchorV4TrackerImplLIZIZ.LIZ("show_store_entrance", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIILL() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("source_page", "product_detail"), TuplesKt.to("ecom_entrance_form", "matching_product_icon"), TuplesKt.to("page_name", "product_detail"));
                            anchorV4TrackerImplLIZIZ.LIZ("show_product", false, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIIJ() {
                        CommonMeta commonMetaBl1;
                        String strLIZIZ;
                        Map<String, Object> mapLIZ;
                        CommonMeta commonMetaBl12;
                        CommonMeta commonMetaBl13;
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZ("click_product_main_picture", true, "", false, null);
                        }
                        AnchorV4VM anchorV4VM2 = anchorV4HeadView.h;
                        if (anchorV4VM2 != null && (commonMetaBl1 = anchorV4VM2.bl1()) != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl1)) != null) {
                            AnchorV4HeadView anchorV4HeadView2 = anchorV4HeadView;
                            AdLogUtils adLogUtils = AdLogUtils.LIZ;
                            AnchorV4VM anchorV4VM3 = anchorV4HeadView2.h;
                            String strLIZJ = null;
                            if (anchorV4VM3 != null && (commonMetaBl13 = anchorV4VM3.bl1()) != null) {
                                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
                            } else {
                                mapLIZ = null;
                            }
                            AnchorV4VM anchorV4VM4 = anchorV4HeadView2.h;
                            if (anchorV4VM4 != null && (commonMetaBl12 = anchorV4VM4.bl1()) != null) {
                                strLIZJ = C328180Cmz.LIZJ(commonMetaBl12);
                            }
                            adLogUtils.getClass();
                            AdLogUtils.LJI(strLIZIZ, strLIZJ, mapLIZ);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIJ(boolean z) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZ("main_picture_sound_icon_show", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJFF(String fromEntrance) {
                        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_entrance", fromEntrance));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_pause", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIIIZ(String str) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("source_page", "product_detail"), TuplesKt.to("ecom_entrance_form", "matching_product_icon"), TuplesKt.to("product_id", str));
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJIIJJI(boolean z) {
                        String str;
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            if (z) {
                                str = "mute";
                            } else {
                                str = "unmute";
                            }
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", str));
                            anchorV4TrackerImplLIZIZ.LIZ("main_picture_sound_icon_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIJ(Integer num) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_order", num));
                            anchorV4TrackerImplLIZIZ.LIZ("slide_product_main_picture", true, "", true, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIIZI(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (Intrinsics.areEqual(type, "3d")) {
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZLLL = anchorV4HeadView.i;
                                anchorV4TrackerImplLIZIZ.LIZ("3dmodel_entrance_show", false, "", false, null);
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual(type, "ar")) {
                            return;
                        }
                        C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = anchorV4HeadView.h;
                        c326810Ckm2.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ2 == null) {
                            return;
                        }
                        anchorV4TrackerImplLIZIZ2.LIZ("armodel_entrance_show", false, "", false, null);
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIJIL(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (Intrinsics.areEqual(type, "3d")) {
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZLLL = anchorV4HeadView.i;
                                anchorV4TrackerImplLIZIZ.LIZ("3dmodel_entrance_click", true, "", false, null);
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual(type, "ar")) {
                            return;
                        }
                        C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = anchorV4HeadView.h;
                        c326810Ckm2.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ2 == null) {
                            return;
                        }
                        anchorV4TrackerImplLIZIZ2.LIZ("armodel_entrance_click", true, "", false, null);
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJ(long j, String fromEntrance) {
                        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("from_entrance", fromEntrance), TuplesKt.to("duration", Long.valueOf(j)));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_play_duration", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIJI(String videoType, String str) {
                        Intrinsics.checkNotNullParameter(videoType, "videoType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("video_id", str), TuplesKt.to("video_type", videoType));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_show", false, str, false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJI(String str, String str2) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("video_source", str), TuplesKt.to("video_id", str2));
                            anchorV4TrackerImplLIZIZ.LIZ("first_video_show", false, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJII(String str, String str2) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("video_source", str), TuplesKt.to("video_id", str2));
                            anchorV4TrackerImplLIZIZ.LIZ("first_video_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIII(boolean z, String type) {
                        String str;
                        Intrinsics.checkNotNullParameter(type, "type");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            if (z) {
                                str = UGCMonitor.TYPE_VIDEO;
                            } else {
                                str = "picture";
                            }
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("change_tab_to", str));
                            anchorV4TrackerImplLIZIZ.LIZ("main_picture_click_tab", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIFFI(int i, String str) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("item_order", Integer.valueOf(i));
                            pairArr[1] = TuplesKt.to("enter_method_pic", "main_picture");
                            if (str == null) {
                                str = "";
                            }
                            pairArr[2] = TuplesKt.to("type", str);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("slide_product_big_picture", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LIZIZ(C329630CpK c329630CpK, String str) {
                        String strLJ;
                        String strLJ2;
                        String str2;
                        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                        Context context3 = context2;
                        c335400Cyd.getClass();
                        Intrinsics.checkNotNullParameter(context3, "context");
                        if (str != null) {
                            C335740CzB.LIZ.getClass();
                            if (!C335740CzB.LIZ()) {
                                C331290Cs0 c331290Cs0 = new C331290Cs0();
                                c331290Cs0.a = str;
                                if (c329630CpK != null) {
                                    strLJ = c329630CpK.LJ();
                                } else {
                                    strLJ = null;
                                }
                                c331290Cs0.b = strLJ;
                                if (c329630CpK != null) {
                                    strLJ2 = c329630CpK.LJ();
                                } else {
                                    strLJ2 = null;
                                }
                                c331290Cs0.c = strLJ2;
                                c331290Cs0.e = true;
                                if (NetworkUtils.isWifi(context3)) {
                                    str2 = "wifi";
                                } else {
                                    str2 = "mobile";
                                }
                                c331290Cs0.d = str2;
                                c331290Cs0.post(null, null);
                                return;
                            }
                            Single.fromCallable(new ACallableS17S1200000_7(c329630CpK, str, context3, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LIZJ(C329630CpK c329630CpK, String str) {
                        String strLJ;
                        String strLJ2;
                        String str2;
                        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                        Context context3 = context2;
                        c335400Cyd.getClass();
                        Intrinsics.checkNotNullParameter(context3, "context");
                        if (str != null) {
                            C335740CzB.LIZ.getClass();
                            if (!C335740CzB.LIZ()) {
                                C331290Cs0 c331290Cs0 = new C331290Cs0();
                                c331290Cs0.a = str;
                                if (c329630CpK != null) {
                                    strLJ = c329630CpK.LJ();
                                } else {
                                    strLJ = null;
                                }
                                c331290Cs0.b = strLJ;
                                if (c329630CpK != null) {
                                    strLJ2 = c329630CpK.LJ();
                                } else {
                                    strLJ2 = null;
                                }
                                c331290Cs0.c = strLJ2;
                                c331290Cs0.e = false;
                                if (NetworkUtils.isWifi(context3)) {
                                    str2 = "wifi";
                                } else {
                                    str2 = "mobile";
                                }
                                c331290Cs0.d = str2;
                                c331290Cs0.post(null, null);
                                return;
                            }
                            Single.fromCallable(new ACallableS17S1200000_7(c329630CpK, str, context3, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LIZLLL(String fromEntrance, String videoType, String str) {
                        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                        Intrinsics.checkNotNullParameter(videoType, "videoType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("from_entrance", fromEntrance), TuplesKt.to("click_type", "slide"), TuplesKt.to("video_type", videoType), TuplesKt.to("video_id", str));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_progress_bar", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJIIJ(String str, String str2, Integer num) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("type", str), TuplesKt.to("pd_headvideo_size", str2), TuplesKt.to("video_source_type", String.valueOf(num)));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_main_video_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIIL(boolean z, String videoType, String str) {
                        String str2;
                        Intrinsics.checkNotNullParameter(videoType, "videoType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[3];
                            if (z) {
                                str2 = "play";
                            } else {
                                str2 = "pause";
                            }
                            pairArr[0] = TuplesKt.to("click_type", str2);
                            pairArr[1] = TuplesKt.to("video_type", videoType);
                            pairArr[2] = TuplesKt.to("video_id", str);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_pause_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIJJLI(int i, String str, Integer num) {
                        String str2;
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[7];
                            pairArr[0] = TuplesKt.to("product_location", Integer.valueOf(i));
                            pairArr[1] = TuplesKt.to("ecom_entrance_form", "pic_sim_recommend");
                            pairArr[2] = TuplesKt.to("module_label", "pic_sim_recommend");
                            pairArr[3] = TuplesKt.to("product_source_page", "product_detail");
                            pairArr[4] = TuplesKt.to("ecom_group_type", "product_card");
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            pairArr[5] = TuplesKt.to("product_id", str2);
                            pairArr[6] = TuplesKt.to("product_source_type", num);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("show_product", false, str, false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJ(boolean z, String videoType, String str) {
                        String str2;
                        Intrinsics.checkNotNullParameter(videoType, "videoType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[3];
                            if (z) {
                                str2 = "play";
                            } else {
                                str2 = "pause";
                            }
                            pairArr[0] = TuplesKt.to("icon_status", str2);
                            pairArr[1] = TuplesKt.to("video_type", videoType);
                            pairArr[2] = TuplesKt.to("video_id", str);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_pause_show", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIIJZLJL(int i, Integer num, Integer num2) {
                        String str;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    str = "";
                                } else {
                                    str = "a1.b8094.c86220.d09040";
                                }
                            } else {
                                str = "a1.b8094.c86220.d5841";
                            }
                        } else {
                            str = "a1.b8094.c86220.d28012";
                        }
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
                        btmItemBuilder.withView(anchorV4HeadView);
                        String strCreateBtmId = btmItemBuilder.createBtmId();
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_location", Integer.valueOf(i)), TuplesKt.to("btm_id", strCreateBtmId), TuplesKt.to("subsequent_page_type", num2));
                            if (num != null) {
                                mapHashMapOf.put("is_abnormal", Integer.valueOf(num.intValue()));
                            }
                            anchorV4TrackerImplLIZIZ.LIZLLL = mapHashMapOf;
                            anchorV4TrackerImplLIZIZ.LIZ("pd_find_similar_entrance_click", false, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIIZ(int i, String str, Integer num) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[7];
                            pairArr[0] = TuplesKt.to("product_location", Integer.valueOf(i));
                            pairArr[1] = TuplesKt.to("ecom_entrance_form", "pic_sim_recommend");
                            pairArr[2] = TuplesKt.to("module_label", "pic_sim_recommend");
                            pairArr[3] = TuplesKt.to("product_source_page", "product_detail");
                            pairArr[4] = TuplesKt.to("ecom_group_type", "product_card");
                            if (str == null) {
                                str = "";
                            }
                            pairArr[5] = TuplesKt.to("product_id", str);
                            pairArr[6] = TuplesKt.to("product_source_type", num);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("click_product", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIJIIJI(boolean z, String videoType, String str) {
                        String str2;
                        Intrinsics.checkNotNullParameter(videoType, "videoType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[3];
                            if (z) {
                                str2 = "open";
                            } else {
                                str2 = "close";
                            }
                            pairArr[0] = TuplesKt.to("icon_status", str2);
                            pairArr[1] = TuplesKt.to("video_type", videoType);
                            pairArr[2] = TuplesKt.to("video_id", str);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("pd_sound_icon_show", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIL(int i, Integer num, Integer num2) {
                        String str;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    str = "";
                                } else {
                                    str = "a1.b8094.c86220.d09040";
                                }
                            } else {
                                str = "a1.b8094.c86220.d5841";
                            }
                        } else {
                            str = "a1.b8094.c86220.d28012";
                        }
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
                        btmItemBuilder.withView(anchorV4HeadView);
                        String strCreateBtmId = btmItemBuilder.createBtmId();
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("entrance_location", Integer.valueOf(i)), TuplesKt.to("btm_id", strCreateBtmId), TuplesKt.to("subsequent_page_type", num2));
                            if (num != null) {
                                mapHashMapOf.put("is_abnormal", Integer.valueOf(num.intValue()));
                            }
                            anchorV4TrackerImplLIZIZ.LIZLLL = mapHashMapOf;
                            anchorV4TrackerImplLIZIZ.LIZ("pd_find_similar_entrance_show", false, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIZ(boolean z, String videoType, String str) {
                        String str2;
                        Intrinsics.checkNotNullParameter(videoType, "videoType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[3];
                            if (z) {
                                str2 = "open";
                            } else {
                                str2 = "close";
                            }
                            pairArr[0] = TuplesKt.to("click_type", str2);
                            pairArr[1] = TuplesKt.to("video_type", videoType);
                            pairArr[2] = TuplesKt.to("video_id", str);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("pd_sound_icon_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIJJ(int i, String str, String str2) {
                        CommonMeta commonMetaBl1;
                        String productId = null;
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c86220.d94403", null);
                        btmItemBuilder.withView(anchorV4HeadView);
                        String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[7];
                            pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                            pairArr[1] = TuplesKt.to("page_name", "product_detail");
                            AnchorV4VM anchorV4VM2 = anchorV4HeadView.h;
                            if (anchorV4VM2 != null && (commonMetaBl1 = anchorV4VM2.bl1()) != null) {
                                productId = commonMetaBl1.getProductId();
                            }
                            pairArr[2] = TuplesKt.to("product_id", productId);
                            pairArr[3] = TuplesKt.to("tab_type", "pic_recommend");
                            pairArr[4] = TuplesKt.to("pic_type", Integer.valueOf(i));
                            pairArr[5] = TuplesKt.to("media_type", str);
                            pairArr[6] = TuplesKt.to("btm_id", strObtainEventBtmParams);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("find_similar_tab_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJJIJIIJIL(int i, String str, String str2) {
                        CommonMeta commonMetaBl1;
                        String productId = null;
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c86220.d94403", null);
                        btmItemBuilder.withView(anchorV4HeadView);
                        String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[7];
                            pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                            pairArr[1] = TuplesKt.to("page_name", "product_detail");
                            AnchorV4VM anchorV4VM2 = anchorV4HeadView.h;
                            if (anchorV4VM2 != null && (commonMetaBl1 = anchorV4VM2.bl1()) != null) {
                                productId = commonMetaBl1.getProductId();
                            }
                            pairArr[2] = TuplesKt.to("product_id", productId);
                            pairArr[3] = TuplesKt.to("tab_type", "pic_recommend");
                            pairArr[4] = TuplesKt.to("pic_type", Integer.valueOf(i));
                            pairArr[5] = TuplesKt.to("media_type", str);
                            pairArr[6] = TuplesKt.to("btm_id", strObtainEventBtmParams);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("find_similar_tab_show", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIILLIIL(String actionType, String type, Integer num, Integer num2) {
                        Object next;
                        C318170CSm c318170CSm;
                        CommentVideoInfo commentVideoInfo;
                        Object obj;
                        Intrinsics.checkNotNullParameter(actionType, "actionType");
                        Intrinsics.checkNotNullParameter(type, "type");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        AnchorV4HeadView anchorV4HeadView2 = anchorV4HeadView;
                        linkedHashMap.put("action_type", actionType);
                        linkedHashMap.put("type", type);
                        LinkedTreeMap<String, Object> linkedTreeMap = anchorV4HeadView2.i;
                        if (linkedTreeMap != null && (obj = linkedTreeMap.get("content_source")) != null) {
                            linkedHashMap.put("content_source", obj.toString());
                        }
                        String videoSizeByEventGroupType = PlayInfo.Companion.getVideoSizeByEventGroupType(type);
                        if (videoSizeByEventGroupType != null) {
                            linkedHashMap.put("pd_headvideo_size", videoSizeByEventGroupType);
                        }
                        if (Intrinsics.areEqual(type, "test")) {
                            C321550CcI.b.getClass();
                            Iterator it = C321550CcI.LIZ().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((C320660Car) next).LIZ, HeadViewType.GOOD_COMMENT.getType())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C320660Car c320660Car = (C320660Car) next;
                            if (c320660Car != null && (c318170CSm = c320660Car.LJJIII) != null && (commentVideoInfo = c318170CSm.LIZ) != null && commentVideoInfo.getMoreText() != null) {
                                type = "more_test";
                            }
                        }
                        linkedHashMap.put("images_tab_name", type);
                        if (num != null) {
                            linkedHashMap.put("video_source_type", String.valueOf(num.intValue()));
                        }
                        if (num2 != null && num2.intValue() >= 0) {
                            linkedHashMap.put("tab_rank", String.valueOf(num2.intValue() + 1));
                        }
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                            anchorV4TrackerImplLIZIZ.LIZ("pd_images_tab_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJII(String fromEntrance, String entranceMethod, String str, Integer num, String str2, String str3) {
                        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                        Intrinsics.checkNotNullParameter(entranceMethod, "entranceMethod");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("from_entrance", fromEntrance), TuplesKt.to("entrance_method", entranceMethod), TuplesKt.to("pd_headvideo_size", str), TuplesKt.to("video_source_type", String.valueOf(num)), TuplesKt.to("type", str2), TuplesKt.to("video_id", str3));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_play", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu
                    public void LJIILIIL(String str, String str2, String str3, String str4, Integer num, Integer num2) {
                        Object obj;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        AnchorV4HeadView anchorV4HeadView2 = anchorV4HeadView;
                        if (str != null) {
                            linkedHashMap.put("images_tab_name", str);
                        }
                        if (str2 != null) {
                            linkedHashMap.put("images_tab_status", str2);
                        }
                        if (str3 != null) {
                            linkedHashMap.put("images_show_name", str3);
                        }
                        LinkedTreeMap<String, Object> linkedTreeMap = anchorV4HeadView2.i;
                        if (linkedTreeMap != null && (obj = linkedTreeMap.get("content_source")) != null) {
                            linkedHashMap.put("content_source", obj.toString());
                        }
                        if (str4 != null) {
                            linkedHashMap.put("pd_headvideo_size", str4);
                        }
                        if (num != null) {
                            linkedHashMap.put("video_source_type", String.valueOf(num.intValue()));
                        }
                        if (num2 != null && num2.intValue() >= 0) {
                            linkedHashMap.put("tab_rank", String.valueOf(num2.intValue() + 1));
                        }
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                            anchorV4TrackerImplLIZIZ.LIZ("pd_images_tab_show", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC321930Ccu, X.InterfaceC329470Cp4
                    public void LJI(String playMethod, String type, long j, String stopType, Integer num, String str, String str2, boolean z, String str3) {
                        String str4;
                        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(stopType, "stopType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[8];
                            pairArr[0] = TuplesKt.to("entrance_method", playMethod);
                            pairArr[1] = TuplesKt.to("type", type);
                            pairArr[2] = TuplesKt.to("duration", Long.valueOf(j));
                            pairArr[3] = TuplesKt.to("stop_type", stopType);
                            pairArr[4] = TuplesKt.to("video_source_type", String.valueOf(num));
                            pairArr[5] = TuplesKt.to("video_id", str2);
                            pairArr[6] = TuplesKt.to("video_type", str);
                            if (z) {
                                str4 = ProfileManager.VERSION;
                            } else {
                                str4 = "0";
                            }
                            pairArr[7] = TuplesKt.to("is_play_over", str4);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("pd_video_play_time", true, "", false, null);
                        }
                    }
                };
                ?? r8 = new InterfaceC317990CRu() { // from class: X.0CRQ
                };
                ?? r9 = new InterfaceC322360Cdb() { // from class: X.0CdL
                    @Override // X.InterfaceC322360Cdb
                    public final boolean LIZ() {
                        C328220Cn3 c328220Cn3Pl1;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        if (anchorV4VM == null || (c328220Cn3Pl1 = anchorV4VM.pl1()) == null || !c328220Cn3Pl1.LJFF) {
                            return false;
                        }
                        return true;
                    }
                };
                ?? r10 = new InterfaceC322350Cda() { // from class: X.0CdM
                    @Override // X.InterfaceC322350Cda
                    public final void LIZ(boolean z) {
                        CommonMeta commonMetaBl1;
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        if (anchorV4VM != null && (commonMetaBl1 = anchorV4VM.bl1()) != null) {
                            commonMetaBl1.setGalleryOpen(z);
                        }
                    }
                };
                ?? r11 = new InterfaceC321650CcS() { // from class: X.0CeE
                    @Override // X.InterfaceC321650CcS
                    public final void LJI(C327290ClY req, FindSameSource source) {
                        Intrinsics.checkNotNullParameter(req, "req");
                        Intrinsics.checkNotNullParameter(source, "source");
                        AnchorV4VM anchorV4VM = anchorV4HeadView.h;
                        if (anchorV4VM != null) {
                            anchorV4VM.gl1(req, source);
                        }
                    }

                    @Override // X.InterfaceC321650CcS
                    public final void LJ(String str, InterfaceC321780Ccf interfaceC321780Ccf, Integer num) throws JSONException {
                        List<PicSearchGoodsData> businessDataStruct;
                        String gid;
                        PicSearchItemData data;
                        ProductInfo productInfo;
                        List<SameGoodsItem> feedStruct;
                        String string;
                        String id;
                        Integer type;
                        String string2 = str;
                        if (num != null) {
                            if (num.intValue() == 0) {
                                if (string2 != null) {
                                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(string2);
                                    if (strTakeIfNotEmpty != null && interfaceC321780Ccf != null && (feedStruct = interfaceC321780Ccf.getFeedStruct()) != null && feedStruct.size() == 3) {
                                        ArrayList arrayList = new ArrayList();
                                        for (SameGoodsItem sameGoodsItem : feedStruct) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            if (sameGoodsItem != null && (type = sameGoodsItem.getType()) != null) {
                                                string = type.toString();
                                            } else {
                                                string = null;
                                            }
                                            String str2 = "";
                                            if (string == null) {
                                                string = "";
                                            }
                                            sb.append(string);
                                            sb.append('_');
                                            if (sameGoodsItem != null && (id = sameGoodsItem.getId()) != null) {
                                                str2 = id;
                                            }
                                            sb.append(str2);
                                            String strRelease = StringBuilderCache.release(sb);
                                            if (strRelease != null) {
                                                arrayList.add(strRelease);
                                            }
                                        }
                                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
                                        if (strJoinToString$default != null) {
                                            string2 = Uri.parse(strTakeIfNotEmpty).buildUpon().appendQueryParameter("entrances", strJoinToString$default).appendQueryParameter("product_block_name", "product_info_v2").appendQueryParameter("list_block_name", "product_list_v2").build().toString();
                                        }
                                    }
                                } else {
                                    return;
                                }
                            } else if (num.intValue() == 1) {
                                if (string2 != null) {
                                    String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(string2);
                                    if (strTakeIfNotEmpty2 != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        if (interfaceC321780Ccf != null && (businessDataStruct = interfaceC321780Ccf.getBusinessDataStruct()) != null && businessDataStruct.size() == 3) {
                                            for (PicSearchGoodsData picSearchGoodsData : businessDataStruct) {
                                                if (picSearchGoodsData != null && (data = picSearchGoodsData.getData()) != null && (productInfo = data.getProductInfo()) != null) {
                                                    gid = productInfo.getGid();
                                                } else {
                                                    gid = null;
                                                }
                                                arrayList2.add(gid);
                                            }
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("similar_product_ids", arrayList2.toArray(new String[0]).toString());
                                        string2 = Uri.parse(strTakeIfNotEmpty2).buildUpon().appendQueryParameter("client_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                                    }
                                } else {
                                    return;
                                }
                            }
                        }
                        if (string2 != null) {
                            ECRouterService.INSTANCE.openSchema(context2, string2);
                        }
                    }
                };
                ?? r12 = new InterfaceC330310CqQ() { // from class: X.0CcH
                    @Override // X.InterfaceC330310CqQ
                    public final void LIZIZ(boolean z) {
                    }
                };
                final AnchorV4HeadView anchorV4HeadView2 = this.this$0;
                return new C321940Ccv(slidesContainer, indicatorsContainer, downTabIndicatorContainer, r7, r8, r9, r10, r11, r12, new InterfaceC321690CcW() { // from class: X.0CdN
                    @Override // X.InterfaceC321690CcW
                    public final void LIZ(Integer num, Integer num2, boolean z) {
                        AnchorV4VM anchorV4VM = anchorV4HeadView2.h;
                        if (anchorV4VM != null) {
                            anchorV4VM.Ll1(z, false, num, num2);
                        }
                    }
                }, new ALambdaS838S0100000_7(anchorV4HeadView2, 439), new ALambdaS838S0100000_7(this.this$0, 440), this.this$0);
            }
        });
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d53, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFlBack(), new View.OnClickListener() { // from class: X.08PD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08PD.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08PD c08pd, View view) {
                String simpleName;
                InterfaceC327280ClX interfaceC327280ClX;
                AnchorV4VM anchorV4VM = c08pd.a.h;
                if (anchorV4VM != null && (interfaceC327280ClX = anchorV4VM.l) != null) {
                    interfaceC327280ClX.closeAnchorV4(true, true);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08pd.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.AnchorV4HeadView$initActions$1", "com_bytedance_android_shopping_anchorv4_voavhs_head_AnchorV4HeadView$initActions$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x027e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(float r17) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView.LIZIZ(float):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:273:0x05cf, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0153, code lost:
    
        r8 = X.C326810Ckm.LIZ;
        r6 = r27.h;
        r8.getClass();
        r15 = X.C326810Ckm.LIZIZ(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015e, code lost:
    
        if (r15 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0160, code lost:
    
        r8 = new kotlin.Pair[1];
        r6 = r27.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0164, code lost:
    
        if (r6 == null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0166, code lost:
    
        r6 = r6.bl1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016a, code lost:
    
        if (r6 == null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x016c, code lost:
    
        r7 = r6.getProductId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0170, code lost:
    
        r8[0] = kotlin.TuplesKt.to("product_id", r7);
        r15.LIZLLL = kotlin.collections.MapsKt__MapsKt.hashMapOf(r8);
        r15.LIZ("product_preview_dismatch", true, "", false, null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Type inference failed for: r8v36, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$injectAndConfigPossibleViewPager$4] */
    /* JADX WARN: Type inference failed for: r9v11, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$injectAndConfigPossibleViewPager$3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO r28, final java.util.List<X.C321160Cbf> r29, com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent r30, final com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r31, X.C322320CdX r32, X.C329450Cp2 r33, com.google.gson.internal.LinkedTreeMap<java.lang.String, java.lang.Object> r34, final com.bytedance.android.shopping.anchorv4.voavhs.head.HeadBusinessMeta r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView.LIZ(com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO, java.util.List, com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM, X.0CdX, X.0Cp2, com.google.gson.internal.LinkedTreeMap, com.bytedance.android.shopping.anchorv4.voavhs.head.HeadBusinessMeta):void");
    }
}
