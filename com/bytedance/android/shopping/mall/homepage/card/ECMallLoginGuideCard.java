package com.bytedance.android.shopping.mall.homepage.card;

import X.C585190MqY;
import X.C589700Mxp;
import Y.ACListenerS27S0200000_14;
import android.graphics.drawable.GradientDrawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallLoginGuideCard extends BaseViewHolder {

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy<String> f7167t = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(277));
    public String p;
    public final SimpleDraweeView q;
    public final View r;
    public final View s;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        m2(false);
    }

    public final String l2() {
        Object itemData;
        Object objOpt;
        JSONObject jSONObject;
        ECHybridListItemVO itemData2 = getItemData();
        if (itemData2 != null) {
            itemData = itemData2.getItemData();
        } else {
            itemData = null;
        }
        if ((itemData instanceof JSONObject) && (jSONObject = (JSONObject) itemData) != null) {
            objOpt = jSONObject.opt("theme_id");
        } else {
            objOpt = null;
        }
        if (!(objOpt instanceof String)) {
            return null;
        }
        return (String) objOpt;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        super.onShow();
        m2(true);
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null && !itemData.getFirstBind()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("bcm_description", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "login_guide")));
        String strL2 = l2();
        if (strL2 == null) {
            strL2 = "";
        }
        linkedHashMap.put("login_theme_id", strL2);
        ECHybridListItemVO itemData2 = getItemData();
        if (itemData2 != null) {
            itemData2.I = false;
        }
        ToolsKt.LJIJJLI(this, "show_mall_login_guide_card", "c28255.d0", linkedHashMap, new JSONObject().put("type", "login_guide"));
    }

    public ECMallLoginGuideCard(View view) {
        super(view);
        this.q = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g1b);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g1c);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g1d);
    }

    public final void m2(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.p;
        if (str == null) {
            str = "";
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.mall.loginGuideCardVisibilityChange", str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isVisible", Boolean.valueOf(z))), false, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, android.os.Bundle] */
    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        String value;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        SimpleDraweeView simpleDraweeView;
        String str;
        String strLJIIJJI;
        String str2;
        String strLJIIJJI2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ViewGroup.LayoutParams layoutParams3 = null;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Object objOpt = jSONObject.opt("banner_url");
            if (objOpt instanceof String) {
                value = (String) objOpt;
            } else {
                value = null;
            }
            objectRef.element = new Bundle();
            Object objOpt2 = jSONObject.opt("theme_id");
            if ((objOpt2 instanceof String) && (str2 = (String) objOpt2) != null && (strLJIIJJI2 = C589700Mxp.LJIIJJI(str2)) != null) {
                ((BaseBundle) objectRef.element).putString("themeId", strLJIIJJI2);
            }
            Object objOpt3 = jSONObject.opt("login_desc");
            if ((objOpt3 instanceof String) && (str = (String) objOpt3) != null && (strLJIIJJI = C589700Mxp.LJIIJJI(str)) != null) {
                ((BaseBundle) objectRef.element).putString("loginDesc", strLJIIJJI);
            }
        } else {
            value = null;
        }
        if (value == null || value.length() == 0) {
            value = f7167t.getValue();
        }
        if (this.q != null && value.length() > 0) {
            SimpleDraweeView simpleDraweeView2 = this.q;
            Intrinsics.checkNotNull(simpleDraweeView2);
            if (!C585190MqY.LIZIZ(simpleDraweeView2, value, "ec_na_mall", "ec_mall_login_guide_card") && (simpleDraweeView = this.q) != null) {
                simpleDraweeView.setImageURI(value);
            }
        }
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI()) {
            View view = this.r;
            if (view != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-50350);
                gradientDrawable.setCornerRadius(C589700Mxp.LIZLLL(8));
                view.setBackground(gradientDrawable);
            }
        } else {
            SimpleDraweeView simpleDraweeView3 = this.q;
            if (simpleDraweeView3 != null) {
                layoutParams = simpleDraweeView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = C589700Mxp.LIZLLL(12);
                SimpleDraweeView simpleDraweeView4 = this.q;
                if (simpleDraweeView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView4, marginLayoutParams);
                }
            }
            View view2 = this.r;
            if (view2 != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-50350);
                gradientDrawable2.setCornerRadius(C589700Mxp.LIZLLL(22));
                view2.setBackground(gradientDrawable2);
            }
            View view3 = this.r;
            if (view3 != null) {
                layoutParams2 = view3.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams3.leftMargin = C589700Mxp.LIZLLL(29);
                marginLayoutParams3.rightMargin = C589700Mxp.LIZLLL(29);
                View view4 = this.r;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams3);
                }
            }
            View view5 = this.s;
            if (view5 != null) {
                layoutParams3 = view5.getLayoutParams();
            }
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams2.topMargin = C589700Mxp.LIZLLL(12);
                View view6 = this.s;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, marginLayoutParams2);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS27S0200000_14(this, objectRef, 3));
    }
}
