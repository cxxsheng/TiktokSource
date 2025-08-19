package com.bytedance.android.shopping.mall.homepage.card.flexible.component;

import X.C0N1O;
import X.C0N1P;
import X.C0N2Y;
import X.C589700Mxp;
import X.C590980Mzt;
import X.C590990Mzu;
import X.C591000Mzv;
import X.C591010Mzw;
import X.C591020Mzx;
import X.C592000N3r;
import X.C626502Ps;
import Y.ACListenerS15S0300000_14;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.Schema;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.SchemaExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public abstract class BaseComponent implements C0N1O {
    public final C0N1P LIZ;
    public String LIZIZ;
    public final C591020Mzx LIZJ;
    public final Lazy LIZLLL;
    public Schema LJ;
    public List<String> LJFF;
    public String LJI;
    public final Lazy LJII;

    @Override // X.C0N1O
    public void LJ() {
    }

    @Override // X.C0N1O
    public void onRelease() {
    }

    @Override // X.C0N1O
    public final String LJI() {
        return this.LIZIZ;
    }

    public void LJIIJ() {
        this.LIZ.LJJJJIZL(CollectionsKt__CollectionsKt.mutableListOf("feed_ad_realtime_click_card"));
    }

    @Override // X.C0N1O
    public final void onComponentClick() {
        String link;
        String btm;
        Map<String, Object> linkedHashMap;
        String scene;
        View viewLJJJIL;
        SchemaExtra extra;
        C0N1P c0n1p = this.LIZ;
        c0n1p.LJJJ(this.LJFF, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("recommend_info", c0n1p.LJJJJJL()), TuplesKt.to("click_area", this.LJI)));
        LJIIJ();
        Schema schema = this.LJ;
        if (schema != null && (link = schema.getLink()) != null) {
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(link, "__product_index_product__", String.valueOf(this.LIZ.index()), false, 4, (Object) null);
            String strLJJJJJL = this.LIZ.LJJJJJL();
            JSONObject jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(Uri.parse(strReplace$default).getQueryParameter("meta_params"));
            if (jSONObjectOrNull != null) {
                try {
                    JSONObject jSONObjectOrNull2 = ECHybridGsonUtilKt.toJSONObjectOrNull(jSONObjectOrNull.optString("entrance_info", "{}"));
                    if (jSONObjectOrNull2 != null) {
                        jSONObjectOrNull2.put("recommend_info", strLJJJJJL);
                    }
                    jSONObjectOrNull.put("entrance_info", jSONObjectOrNull2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.flexible.com3.BaseComponent", "addRecommendInfo", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            String strLIZLLL = C626502Ps.LIZLLL(strReplace$default, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("meta_params", String.valueOf(jSONObjectOrNull))));
            StringBuilder sb = StringBuilderCache.get();
            Schema schema2 = this.LJ;
            if (schema2 == null || (btm = schema2.getBtm()) == null) {
                btm = "c9582.d6555";
            }
            sb.append(btm);
            sb.append("_i");
            sb.append(this.LIZ.index() + 1);
            String strRelease = StringBuilderCache.release(sb);
            Schema schema3 = this.LJ;
            if (schema3 == null || (linkedHashMap = schema3.getBcm()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            Schema schema4 = this.LJ;
            Context context = null;
            if (schema4 == null || (extra = schema4.getExtra()) == null || (scene = extra.getScene()) == null) {
                scene = "";
            }
            C0N2Y c0n2y = C0N2Y.LIZ;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", strRelease), TuplesKt.to("bcm", linkedHashMap), TuplesKt.to(Scene.SCENE_SERVICE, scene));
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            View view = getView();
            if (view != null) {
                context = view.getContext();
            }
            c0n2y.getClass();
            String strLIZ = C0N2Y.LIZ(strLIZLLL, mapMapOf, pageFinderVia, context, false);
            if (Intrinsics.areEqual(C589700Mxp.LJIIIZ("use_design_x_version", this.LIZ.LJJJJ()), "2") && (viewLJJJIL = this.LIZ.LJJJIL()) != null) {
                Uri uri = Uri.parse(strLIZ);
                if (Intrinsics.areEqual(uri.getHost(), "ec_goods_detail")) {
                    if (viewLJJJIL.getId() == -1) {
                        viewLJJJIL.setId(View.generateViewId());
                        SceneContextHookUtil.setViewInvokePoint(viewLJJJIL, "com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent.onComponentClick()");
                    }
                    strLIZ = uri.buildUpon().appendQueryParameter("share_element_view_id", String.valueOf(viewLJJJIL.getId())).build().toString();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "toString(...)");
                    Lazy lazy = TransitionAnimationHelper.LIZ;
                    TransitionAnimationHelper.LJII(viewLJJJIL, "product");
                }
            }
            this.LIZ.LJJIL(strLIZ, scene);
        }
    }

    public BaseComponent(C0N1P config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = new C591020Mzx();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(286));
        this.LJI = "product";
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(287));
    }

    @Override // X.C0N1O
    public void updateData(Object obj) {
        boolean z;
        Lazy lazy = ECMallLogUtil.LIZ;
        C592000N3r c592000N3r = C592000N3r.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update ");
        sb.append(getComponentName());
        sb.append(" data is null? : ");
        if (obj == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ECMallLogUtil.LIZLLL(c592000N3r, StringBuilderCache.release(sb));
    }

    @Override // X.C0N1O
    public final void LJII(final ECMallFlexibleNativeCard holder, List<C590980Mzt> list, List<C590990Mzu> list2) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C591020Mzx c591020Mzx = this.LIZJ;
        C591000Mzv c591000Mzv = c591020Mzx.LIZ;
        ((ArrayList) c591000Mzv.LIZ).clear();
        ((ArrayList) c591000Mzv.LIZIZ).clear();
        C591000Mzv c591000Mzv2 = c591020Mzx.LIZIZ;
        ((ArrayList) c591000Mzv2.LIZ).clear();
        ((ArrayList) c591000Mzv2.LIZIZ).clear();
        final C591020Mzx c591020Mzx2 = this.LIZJ;
        c591020Mzx2.getClass();
        if (list != null) {
            for (C590980Mzt c590980Mzt : list) {
                int i = C591010Mzw.LIZ[c590980Mzt.LIZJ().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        C591000Mzv c591000Mzv3 = c591020Mzx2.LIZIZ;
                        c591000Mzv3.getClass();
                        ((ArrayList) c591000Mzv3.LIZ).add(c590980Mzt);
                    }
                } else {
                    C591000Mzv c591000Mzv4 = c591020Mzx2.LIZ;
                    c591000Mzv4.getClass();
                    ((ArrayList) c591000Mzv4.LIZ).add(c590980Mzt);
                }
            }
        }
        if (list2 != null) {
            for (C590990Mzu c590990Mzu : list2) {
                int i2 = C591010Mzw.LIZ[c590990Mzu.LIZJ().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        C591000Mzv c591000Mzv5 = c591020Mzx2.LIZIZ;
                        c591000Mzv5.getClass();
                        ((ArrayList) c591000Mzv5.LIZIZ).add(c590990Mzu);
                    }
                } else {
                    C591000Mzv c591000Mzv6 = c591020Mzx2.LIZ;
                    c591000Mzv6.getClass();
                    ((ArrayList) c591000Mzv6.LIZIZ).add(c590990Mzu);
                }
            }
        }
        View view = getView();
        if (view != null) {
            C591000Mzv c591000Mzv7 = c591020Mzx2.LIZ;
            if (((ArrayList) c591000Mzv7.LIZ).isEmpty() && ((ArrayList) c591000Mzv7.LIZIZ).isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z && !LIZIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS15S0300000_14(this, c591020Mzx2, holder, 1));
            }
            C591000Mzv c591000Mzv8 = c591020Mzx2.LIZIZ;
            if (((ArrayList) c591000Mzv8.LIZ).isEmpty() && ((ArrayList) c591000Mzv8.LIZIZ).isEmpty()) {
                LJFF();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, null);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0Mzy
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view2);
                        }
                        OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC591030Mzy.class.getName());
                        return LIZ(this, view2);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC591030Mzy viewOnLongClickListenerC591030Mzy, View view2) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC591030Mzy.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.flexible.ev.EventBinder$bindEvents$4", "com_bytedance_android_shopping_mall_homepage_card_flexible_event_EventBinder$bindEvents$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        this.LJ();
                        c591020Mzx2.LIZIZ.LIZ(holder);
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
    }

    public final void LJIIIZ(ViewGroup parent, final View child, BaseComponentParams baseComponentParams, String str) {
        int iIntValue;
        int iIntValue2;
        ViewGroup.LayoutParams layoutParams;
        int iIntValue3;
        int size;
        int iLIZJ;
        int iLIZJ2;
        int iLIZJ3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZJ4;
        int iLIZJ5;
        int iLIZJ6;
        int iLIZJ7;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        this.LIZIZ = str;
        if (baseComponentParams == null) {
            return;
        }
        Integer height = baseComponentParams.getHeight();
        int iIntValue4 = -2;
        if (height != null) {
            iIntValue = height.intValue();
        } else {
            iIntValue = -2;
        }
        Integer width = baseComponentParams.getWidth();
        if (width != null) {
            iIntValue2 = width.intValue();
        } else {
            iIntValue2 = -2;
        }
        if (parent instanceof LinearLayout) {
            layoutParams = new LinearLayout.LayoutParams(iIntValue, iIntValue2);
        } else if (parent instanceof FrameLayout) {
            layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue2);
        } else {
            layoutParams = new ViewGroup.LayoutParams(iIntValue, iIntValue2);
        }
        Integer height2 = baseComponentParams.getHeight();
        if (height2 != null) {
            iIntValue3 = height2.intValue();
        } else {
            iIntValue3 = -2;
        }
        layoutParams.height = iIntValue3;
        Integer width2 = baseComponentParams.getWidth();
        if (width2 != null) {
            iIntValue4 = width2.intValue();
        }
        layoutParams.width = iIntValue4;
        List<Integer> margin = baseComponentParams.getMargin();
        int iLIZJ8 = 0;
        if (margin != null) {
            size = margin.size();
        } else {
            size = 0;
        }
        if (size >= 4 && (layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            List<Integer> margin2 = baseComponentParams.getMargin();
            if (margin2 != null) {
                int iIntValue5 = margin2.get(0).intValue();
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                Integer numValueOf = Integer.valueOf(iIntValue5);
                Context context = parent.getContext();
                eCDensityUtil.getClass();
                iLIZJ4 = ECDensityUtil.LIZJ(numValueOf, context, true);
            } else {
                iLIZJ4 = 0;
            }
            List<Integer> margin3 = baseComponentParams.getMargin();
            if (margin3 != null) {
                int iIntValue6 = margin3.get(1).intValue();
                ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
                Integer numValueOf2 = Integer.valueOf(iIntValue6);
                Context context2 = parent.getContext();
                eCDensityUtil2.getClass();
                iLIZJ5 = ECDensityUtil.LIZJ(numValueOf2, context2, true);
            } else {
                iLIZJ5 = 0;
            }
            List<Integer> margin4 = baseComponentParams.getMargin();
            if (margin4 != null) {
                int iIntValue7 = margin4.get(2).intValue();
                ECDensityUtil eCDensityUtil3 = ECDensityUtil.INSTANCE;
                Integer numValueOf3 = Integer.valueOf(iIntValue7);
                Context context3 = parent.getContext();
                eCDensityUtil3.getClass();
                iLIZJ6 = ECDensityUtil.LIZJ(numValueOf3, context3, true);
            } else {
                iLIZJ6 = 0;
            }
            List<Integer> margin5 = baseComponentParams.getMargin();
            if (margin5 != null) {
                int iIntValue8 = margin5.get(3).intValue();
                ECDensityUtil eCDensityUtil4 = ECDensityUtil.INSTANCE;
                Integer numValueOf4 = Integer.valueOf(iIntValue8);
                Context context4 = parent.getContext();
                eCDensityUtil4.getClass();
                iLIZJ7 = ECDensityUtil.LIZJ(numValueOf4, context4, true);
            } else {
                iLIZJ7 = 0;
            }
            marginLayoutParams.setMargins(iLIZJ4, iLIZJ5, iLIZJ6, iLIZJ7);
        }
        List<Integer> padding = baseComponentParams.getPadding();
        if (padding != null && padding.size() >= 4) {
            List<Integer> padding2 = baseComponentParams.getPadding();
            if (padding2 != null) {
                int iIntValue9 = padding2.get(0).intValue();
                ECDensityUtil eCDensityUtil5 = ECDensityUtil.INSTANCE;
                Integer numValueOf5 = Integer.valueOf(iIntValue9);
                Context context5 = parent.getContext();
                eCDensityUtil5.getClass();
                iLIZJ = ECDensityUtil.LIZJ(numValueOf5, context5, true);
            } else {
                iLIZJ = 0;
            }
            List<Integer> padding3 = baseComponentParams.getPadding();
            if (padding3 != null) {
                int iIntValue10 = padding3.get(1).intValue();
                ECDensityUtil eCDensityUtil6 = ECDensityUtil.INSTANCE;
                Integer numValueOf6 = Integer.valueOf(iIntValue10);
                Context context6 = parent.getContext();
                eCDensityUtil6.getClass();
                iLIZJ2 = ECDensityUtil.LIZJ(numValueOf6, context6, true);
            } else {
                iLIZJ2 = 0;
            }
            List<Integer> padding4 = baseComponentParams.getPadding();
            if (padding4 != null) {
                int iIntValue11 = padding4.get(2).intValue();
                ECDensityUtil eCDensityUtil7 = ECDensityUtil.INSTANCE;
                Integer numValueOf7 = Integer.valueOf(iIntValue11);
                Context context7 = parent.getContext();
                eCDensityUtil7.getClass();
                iLIZJ3 = ECDensityUtil.LIZJ(numValueOf7, context7, true);
            } else {
                iLIZJ3 = 0;
            }
            List<Integer> padding5 = baseComponentParams.getPadding();
            if (padding5 != null) {
                int iIntValue12 = padding5.get(3).intValue();
                ECDensityUtil eCDensityUtil8 = ECDensityUtil.INSTANCE;
                Integer numValueOf8 = Integer.valueOf(iIntValue12);
                Context context8 = parent.getContext();
                eCDensityUtil8.getClass();
                iLIZJ8 = ECDensityUtil.LIZJ(numValueOf8, context8, true);
            }
            child.setPadding(iLIZJ, iLIZJ2, iLIZJ3, iLIZJ8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(child, layoutParams);
        final List<Integer> margin6 = baseComponentParams.getMargin();
        if (margin6 != null && ((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            try {
                if (margin6.size() >= 4) {
                    Result.m1866constructorimpl(Boolean.valueOf(TimonTransmit.android_view_View_post(child, new Runnable() { // from class: X.04Ew
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view;
                            Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(child, rect);
                            int i = rect.left;
                            ECDensityUtil eCDensityUtil9 = ECDensityUtil.INSTANCE;
                            Integer num = margin6.get(0);
                            Context context9 = child.getContext();
                            eCDensityUtil9.getClass();
                            rect.left = i - ECDensityUtil.LIZJ(num, context9, true);
                            rect.top -= ECDensityUtil.LIZJ(margin6.get(1), child.getContext(), true);
                            rect.right += ECDensityUtil.LIZJ(margin6.get(2), child.getContext(), true);
                            rect.bottom += ECDensityUtil.LIZJ(margin6.get(3), child.getContext(), true);
                            if (rect.left < 0) {
                                rect.left = 0;
                            }
                            if (rect.top < 0) {
                                rect.top = 0;
                            }
                            Object parent2 = child.getParent();
                            if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                                view.setTouchDelegate(new TouchDelegate(rect, child));
                            }
                        }
                    })));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.flexible.com3.BaseComponent", "exp12toare", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
